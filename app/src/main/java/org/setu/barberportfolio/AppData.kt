package org.setu.barberportfolio

import android.content.Context
import org.setu.barberportfolio.models.CutJSONStore
import org.setu.barberportfolio.models.CutStore
import org.setu.barberportfolio.models.UserStore
import java.io.File

object AppData {

    lateinit var cutStyle: CutStore
        private set

    lateinit var users: UserStore
        private set

    fun initialize(context: Context) {
        if (!::users.isInitialized) {
            users = UserStore(File(context.filesDir, "users.json"))
        }
        // If someone is already logged in (app reopened), open their cuts
        val userId = context
            .getSharedPreferences("session", Context.MODE_PRIVATE)
            .getLong("userId", -1L)
        if (userId != -1L && !::cutStyle.isInitialized) {
            openCuts(context, userId)
        }
    }

    // Open the cuts file that belongs to this user
    fun openCuts(context: Context, userId: Long) {
        val file = File(context.filesDir, "cuts_$userId.json")
        // Move cuts saved before accounts existed to the first user who logs in
        val old = File(context.filesDir, "cuts.json")
        if (!file.exists() && old.exists()) {
            old.renameTo(file)
        }
        cutStyle = CutJSONStore(file)
    }
}