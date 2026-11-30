package com.colman.lostfound

import android.app.Application
import androidx.activity.ComponentActivity
import com.colman.lostfound.model.LostFoundRepository

class LostFoundApplication : Application() {
    val repository: LostFoundRepository by lazy { LostFoundRepository() }
}

val ComponentActivity.lostFoundRepository: LostFoundRepository
    get() = (application as? LostFoundApplication)?.repository
        ?: error("LostFoundApplication must be registered in AndroidManifest.xml")
