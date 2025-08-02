package com.example.gallery

import android.app.Application
import com.yandex.mapkit.MapKitFactory

class MyApp : Application() {
    override fun onCreate() {
        super.onCreate()
        MapKitFactory.setApiKey("562775b7-5fd0-45ff-b9cd-debe23d9e4ab")
        MapKitFactory.initialize(this)
    }
}
