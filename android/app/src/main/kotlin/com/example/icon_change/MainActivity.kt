package com.example.icon_change

import android.content.ComponentName
import android.content.pm.PackageManager
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.plugin.common.MethodChannel

class MainActivity : FlutterActivity() {

    private val CHANNEL = "app.icon.switch"

    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        super.configureFlutterEngine(flutterEngine)

        MethodChannel(flutterEngine.dartExecutor.binaryMessenger, CHANNEL)
            .setMethodCallHandler { call, result ->
                when (call.method) {
                    "switchIcon" -> {
                        val enable = call.argument<String>("enable")
                        val disable = call.argument<String>("disable")

                        if (enable != null && disable != null) {
                            switchIcon(enable, disable)
                            result.success(true)
                        } else {
                            result.error("INVALID_ARGS", "enable or disable is null", null)
                        }
                    }
                    else -> result.notImplemented()
                }
            }
    }

    private fun switchIcon(enable: String, disable: String) {
        val pm = packageManager

        pm.setComponentEnabledSetting(
            ComponentName(packageName, packageName + enable),
            PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
            PackageManager.DONT_KILL_APP
        )

        pm.setComponentEnabledSetting(
            ComponentName(packageName, packageName + disable),
            PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
            PackageManager.DONT_KILL_APP
        )
    }
}
