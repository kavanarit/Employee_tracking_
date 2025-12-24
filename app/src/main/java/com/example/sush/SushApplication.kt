package com.example.sush

import android.app.Application
import com.example.sush.data.Graph

class SushApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        Graph.provide(this)
    }
}
