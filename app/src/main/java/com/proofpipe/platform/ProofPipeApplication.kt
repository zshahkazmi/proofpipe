package com.proofpipe.platform

import android.app.Application
import com.pico.spatial.ui.foundation.dsl.launch
import com.proofpipe.mainApp

/**
 * PICO Spatial SDK entry point.
 * Official pattern (SDK 6.2.8): Application.onCreate registers the
 * spatial app with launch(::mainApp); the launch activity then mounts
 * the DefaultWindowContainer declared in mainApp.
 */
class ProofPipeApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        launch(::mainApp)
    }
}
