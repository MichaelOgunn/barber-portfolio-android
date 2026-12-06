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
        if (::cutStyle.isInitialized) return
        cutStyle = CutJSONStore(File(context.filesDir, "cuts.json"))
    }
}