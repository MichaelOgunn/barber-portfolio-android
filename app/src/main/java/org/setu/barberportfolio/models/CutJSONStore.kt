package org.setu.barberportfolio.models

import com.google.gson.GsonBuilder
import com.google.gson.reflect.TypeToken
import java.io.File
import java.util.concurrent.atomic.AtomicLong

class CutJSONStore(private val file: File) : CutStore {

    private val cuts = ArrayList<CutStyle>()
    private val lastId = AtomicLong(0L)

    private val gson = GsonBuilder()
        .setPrettyPrinting()
        .setDateFormat("yyyy-MM-dd'T'HH:mm:ss")
        .create()

    init {
        load()
    }

    private fun load() {
        if (!file.exists()) return
        val type = object : TypeToken<ArrayList<CutStyle>>() {}.type
        val loaded: ArrayList<CutStyle> =
            gson.fromJson(file.readText(), type) ?: arrayListOf()
        cuts.clear()
        cuts.addAll(loaded)
        lastId.set(cuts.maxOfOrNull { it.id } ?: 0L)
    }

    private fun save() {
        file.parentFile?.mkdirs()
        file.writeText(gson.toJson(cuts))
    }

    override fun findAll(): List<CutStyle> = cuts

    override fun findOne(id: Long): CutStyle? = cuts.find { it.id == id }

    override fun create(cut: CutStyle) {
        cut.id = lastId.incrementAndGet()
        cuts.add(cut)
        save()
    }

    override fun update(cut: CutStyle): Boolean {
        val found = findOne(cut.id) ?: return false
        found.styleName = cut.styleName
        found.notes = cut.notes
        found.date = cut.date
        found.imageUri = cut.imageUri
        found.latitude = cut.latitude
        found.longitude = cut.longitude
        save()
        return true
    }

    override fun delete(id: Long): Boolean {
        val removed = cuts.removeIf { it.id == id }
        if (removed) save()
        return removed
    }
    override fun deleteALl() {
        cuts.clear()
        lastId.set(0L)
        save()
    }
}