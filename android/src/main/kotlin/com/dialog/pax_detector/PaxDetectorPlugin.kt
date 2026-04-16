package com.dialog.pax_detector

import android.content.Context
import android.util.Log
import io.flutter.embedding.engine.plugins.FlutterPlugin
import io.flutter.plugin.common.MethodCall
import io.flutter.plugin.common.MethodChannel
import java.io.File

class PaxDetectorPlugin : FlutterPlugin, MethodChannel.MethodCallHandler {

    private lateinit var channel: MethodChannel
    private lateinit var context: Context

    private companion object {
        const val TAG = "pax_detector"
    }

    override fun onAttachedToEngine(binding: FlutterPlugin.FlutterPluginBinding) {
        context = binding.applicationContext
        channel = MethodChannel(binding.binaryMessenger, "pax_detector")
        channel.setMethodCallHandler(this)
    }

    override fun onMethodCall(call: MethodCall, result: MethodChannel.Result) {
        when (call.method) {
            "isPaxSdkAvailable" -> {
                result.success(isPaxSdkAvailable())
            }
            else -> result.notImplemented()
        }
    }

    override fun onDetachedFromEngine(binding: FlutterPlugin.FlutterPluginBinding) {
        channel.setMethodCallHandler(null)
    }

    // =========================
    // Core logic
    // =========================

    private fun isPaxSdkAvailable(): Boolean {
        return try {

            if (hasPaxClass()) {
                Log.d(TAG, "PAX detected via class")
                return true
            }
            if (hasNativeLibrary("paxapijni")) {
                Log.d(TAG, "PAX detected via native library")
                return true
            }
            Log.d(TAG, "PAX NOT detected")
            false

        } catch (t: Throwable) {
            Log.e(TAG, "Detection failed safely", t)
            false
        }
    }

    // =========================
    // Class detection (safe)
    // =========================

    private fun hasPaxClass(): Boolean {
        return try {
            Class.forName(
                "com.pax.dal.IDAL",
                false, // no initialization
                javaClass.classLoader
            )
            true
        } catch (_: Throwable) {
            false
        }
    }

    // =========================
    // Native detection (no load)
    // =========================

    private fun hasNativeLibrary(libName: String): Boolean {
        val mappedName = System.mapLibraryName(libName)

        val searchPaths = listOfNotNull(
            context.applicationInfo.nativeLibraryDir,
            "/system/lib",
            "/system_ext/lib"
        )

        return searchPaths.any { path ->
            try {
                val file = File(path, mappedName)
                val exists = file.exists()

                if (exists) {
                    Log.d(TAG, "Found native lib at: ${file.absolutePath}")
                }

                exists
            } catch (_: Throwable) {
                false
            }
        }
    }
}