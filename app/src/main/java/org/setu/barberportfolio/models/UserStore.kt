package org.setu.barberportfolio.models

import com.google.gson.GsonBuilder
import com.google.gson.reflect.TypeToken
import java.io.File
import java.security.MessageDigest
import java.security.SecureRandom

class UserStore(private val file: File) {

    private val users = ArrayList<User>()
    private val gson = GsonBuilder().setPrettyPrinting().create()

    init {
        load()
    }

    private fun load() {
        if (!file.exists()) return
        val type = object : TypeToken<ArrayList<User>>() {}.type
        val loaded: ArrayList<User> = gson.fromJson(file.readText(), type) ?: arrayListOf()
        users.clear()
        users.addAll(loaded)
    }

    private fun save() {
        file.parentFile?.mkdirs()
        file.writeText(gson.toJson(users))
    }

    private fun newSalt(): String {
        val bytes = ByteArray(16)
        SecureRandom().nextBytes(bytes)
        return bytes.joinToString("") { "%02x".format(it) }
    }

    private fun hash(salt: String, password: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        return digest.digest((salt + password).toByteArray())
            .joinToString("") { "%02x".format(it) }
    }

    // Returns the new user, or null if the email is already registered
    fun register(email: String, password: String): User? {
        val clean = email.trim().lowercase()
        if (users.any { it.email == clean }) return null
        val salt = newSalt()
        val user = User(
            id = (users.maxOfOrNull { it.id } ?: 0L) + 1,
            email = clean,
            salt = salt,
            passwordHash = hash(salt, password)
        )
        users.add(user)
        save()
        return user
    }

    // Returns the user if the email and password match, otherwise null
    fun login(email: String, password: String): User? {
        val clean = email.trim().lowercase()
        val user = users.find { it.email == clean } ?: return null
        return if (user.passwordHash == hash(user.salt, password)) user else null
    }
}