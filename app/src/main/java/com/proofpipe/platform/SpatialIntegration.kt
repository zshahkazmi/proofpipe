package com.proofpipe.platform

import com.pico.spatial.core.ecs.Entity
import com.pico.spatial.core.ecs.TransformComponent
import com.pico.spatial.core.math.Vector3
import com.proofpipe.domain.Audit
import com.proofpipe.domain.LeakDetector
import com.proofpipe.domain.Pipeline
import com.proofpipe.domain.Stage

/**
 * Spatial integration points for the PICO Spatial SDK.
 *
 * Verified against official docs/samples (SDK 6.2.8):
 * - Entry: Application.onCreate -> launch(SpatialAppScope::mainApp),
 *   containers declared in mainApp (WindowContainer DSL).
 * - Launch activity extends SpatialLaunchActivity.
 * - Theme: com.pico.spatial.ui.design.PicoTheme.
 * - ECS: com.pico.spatial.core.ecs.Entity / TransformComponent,
 *   com.pico.spatial.core.math.Vector3.
 *
 * TODO(teammate, emulator PC): replace the placeholders below with the
 * template-generated Application/LaunchActivity/Main.kt, then wire
 * [stagePositions] to pipe segment entities and [tokenPosition] to the
 * enquiry token. Domain logic in com.proofpipe.domain is already complete
 * and unit-tested; only rendering/input wiring remains.
 */
object SpatialIntegration {
    /** Arc layout: stages wrap around the user, 1.2 m apart, at eye height. */
    fun stagePositions(): Map<Stage, Vector3> =
        Pipeline.stages.mapIndexed { index, stage ->
            stage to Vector3((index - 1.5f) * 1.2f, 1.5f, -2.0f)
        }.toMap()

    /** Where the enquiry token rests: at the leak stage, dropped if leaking. */
    fun tokenPosition(audit: Audit): Vector3 {
        val leak = audit.leakStage ?: Stage.REPLY
        val base = stagePositions().getValue(leak)
        val drop = if (audit.leakStage == null) 0f else -0.6f
        return Vector3(base.x, base.y + drop, base.z)
    }

    fun leakSeverity(audit: Audit): Int = LeakDetector.severity(audit)

    // Type anchors so the SDK surface we depend on is explicit for reviewers.
    // TODO(teammate): construct real entities in mainApp once the template is in.
    val entityType: Class<Entity> = Entity::class.java
    val transformType: Class<TransformComponent> = TransformComponent::class.java
    // PicoTheme / WindowContainer are composable/DSL entry points used in
    // mainApp (template-generated); referenced here as integration imports.
}
