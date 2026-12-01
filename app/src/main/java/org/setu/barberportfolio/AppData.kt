package org.setu.barberportfolio

import android.content.Context
import org.setu.barberportfolio.models.CutJSONStore
import org.setu.barberportfolio.models.CutStore
import java.io.File

object AppData {

    lateinit var cutStyle: CutStore
        private set

    fun initialize(context: Context) {
        if (::cutStyle.isInitialized) return
        val file = File(context.filesDir, "cuts.json")
        cutStyle = CutJSONStore(file)
    }
}