package com.example.dagp_reproducer_runtime_graph

class DebugApplication : android.app.Application() {
    override fun onCreate() {
        super.onCreate()
        com.github.venom.Venom.createInstance(this)
    }
}
