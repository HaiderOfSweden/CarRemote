package com.carremote.app

import androidx.car.app.CarContext
import androidx.car.app.Screen
import androidx.car.app.model.Action
import androidx.car.app.model.ListTemplate
import androidx.car.app.model.ItemList
import androidx.car.app.model.Row
import androidx.car.app.model.Template

class RemoteScreen(carContext: CarContext) : Screen(carContext) {
    private val eventLogger = EventLogger(carContext)
    private val commandEngine = CommandEngine(AppLauncher(carContext), eventLogger)

    init {
        eventLogger.log("ANDROID_AUTO_SESSION_CREATED")
    }

    override fun onGetTemplate(): Template {
        val testRow = Row.Builder()
            .setTitle("Test Connection")
            .setOnClickListener {
                execute(commandEngine.testConnection)
            }
            .build()

        val chatGptRow = Row.Builder()
            .setTitle("Launch ChatGPT")
            .setOnClickListener {
                execute(commandEngine.launchChatGpt)
            }
            .build()

        return ListTemplate.Builder()
            .setTitle("CarRemote")
            .setHeaderAction(Action.APP_ICON)
            .setSingleList(
                ItemList.Builder()
                    .addItem(testRow)
                    .addItem(chatGptRow)
                    .build()
            )
            .build()
    }

    private fun execute(command: RemoteCommand) {
        val result = commandEngine.execute(command)
        eventLogger.log(
            "ANDROID_AUTO_COMMAND result=${result.status} " +
                "command=${command.id} error=${result.errorMessage ?: ""}"
        )
        invalidate()
    }
}
