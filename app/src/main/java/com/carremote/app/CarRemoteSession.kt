package com.carremote.app

import android.content.Intent
import androidx.car.app.Screen
import androidx.car.app.Session

class CarRemoteSession : Session() {
    override fun onCreateScreen(intent: Intent): Screen =
        RemoteScreen(carContext)
}
