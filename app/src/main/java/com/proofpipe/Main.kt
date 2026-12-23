package com.proofpipe

import com.pico.spatial.ui.design.PicoTheme
import com.pico.spatial.ui.foundation.dsl.DefaultWindowContainer
import com.pico.spatial.ui.foundation.dsl.SpatialAppScope
import com.proofpipe.content.PipelineScene

/**
 * Declares ProofPipe's spatial containers (PICO Spatial SDK DSL).
 * The default window hosts the pipeline scene: four stage entities
 * (Form -> Submit -> Inbox -> Reply) plus the enquiry token, rendered
 * spatially by SpatialView inside PipelineScene.
 */
fun mainApp(scope: SpatialAppScope) = with(scope) {
    DefaultWindowContainer {
        PicoTheme {
            PipelineScene()
        }
    }
}
