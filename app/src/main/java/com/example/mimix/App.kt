package com.example.mimix

import android.app.Application
import com.example.mimix.data.HightScoreDB


class App: Application() {
    val database by lazy { HightScoreDB.createDB(this)}
}