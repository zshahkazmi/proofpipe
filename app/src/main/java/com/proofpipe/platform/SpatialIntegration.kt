package com.proofpipe.platform

import com.pico.spatial.core.math.Vector3
import com.proofpipe.domain.Audit
import com.proofpipe.domain.LeakDetector
import com.proofpipe.domain.Pipeline
import com.proofpipe.domain.Stage

/**
 * Spatial layout for the pipeline scene rendered in
 * com.proofpipe.content.PipelineScene (SpatialView + ECS entities).
 *
 * Positions are in metres relative to the SpatialView centre:
 * stages arc left-to-right at eye level, 0.6 m apart, pushed 0.2 m
 * into the window so the boxes have visible depth.
 */
object SpatialIntegration {
    fun stagePositions(): Map<Stage, Vector3> =
        Pipeline.stages.mapIndexed { index, stage ->
            stage to Vector3((index - 1.5f) * 0.6f, 0f, -0.2f)
        }.toMap()

    /** Where the enquiry token rests: at the leak stage, dropped if leaking. */
    fun tokenPosition(audit: Audit): Vector3 {
        val leak = audit.leakStage ?: Stage.REPLY
        val base = stagePositions().getValue(leak)
        val drop = if (audit.leakStage == null) 0.28f else -0.35f
        return Vector3(base.x, base.y + drop, base.z)
    }

    fun leakSeverity(audit: Audit): Int = LeakDetector.severity(audit)
}
