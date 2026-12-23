package com.proofpipe.content

import androidx.compose.runtime.Composable
import com.pico.spatial.core.ecs.Entity
import com.pico.spatial.core.ecs.ModelEntity
import com.pico.spatial.core.ecs.TransformComponent
import com.pico.spatial.core.ecs.resource.MeshResource
import com.pico.spatial.core.ecs.resource.PhysicallyBasedMaterial
import com.pico.spatial.core.math.Color4
import com.pico.spatial.core.math.Vector3
import com.pico.spatial.ui.foundation.content.SpatialView
import com.proofpipe.domain.Audit
import com.proofpipe.domain.Pipeline
import com.proofpipe.domain.SampleData
import com.proofpipe.domain.Stage
import com.proofpipe.domain.Verdict
import com.proofpipe.platform.SpatialIntegration

/**
 * Spatial rendering of the enquiry pipeline.
 *
 * A SpatialView hosts the 3D scene inside the default window. On init we
 * build a root Entity and add one ModelEntity box per pipeline stage,
 * positioned along an arc and coloured by that stage's verdict for the
 * selected audit (green = delivered, amber = uncertain, red = no reply).
 * A sphere token rests at the leak stage, dropped below the pipe when the
 * enquiry leaked. Uncertain is never coloured as delivered.
 */
@Composable
fun PipelineScene(audit: Audit = SampleData.audits.first()) {
    SpatialView(
        initial = { content, _ ->
            val root = Entity().apply { setName("ProofPipePipeline") }
            content.addEntity(root)

            val positions = SpatialIntegration.stagePositions()
            for (stage in Pipeline.stages) {
                val verdict = audit.stages.firstOrNull { it.stage == stage }?.verdict
                    ?: Verdict.UNCERTAIN
                val node = stageNode(stage, verdict)
                node.components[TransformComponent::class.java]?.setPosition(
                    positions.getValue(stage),
                )
                root.addChild(node)
            }

            // Pipe segments between neighbouring stages.
            for (i in 0 until Pipeline.stages.size - 1) {
                val from = positions.getValue(Pipeline.stages[i])
                val to = positions.getValue(Pipeline.stages[i + 1])
                val segment = pipeSegment(audit, Pipeline.stages[i + 1])
                segment.components[TransformComponent::class.java]?.setPosition(
                    Vector3((from.x + to.x) / 2f, from.y, from.z),
                )
                root.addChild(segment)
            }

            // Enquiry token: rests at the leak stage, dropped if leaking.
            val token = ModelEntity(
                mesh = MeshResource.createSphere(0.07f),
                material = PhysicallyBasedMaterial.create().apply {
                    setBaseColor(colorFor(audit.overall))
                },
            ).apply { setName("EnquiryToken") }
            token.components[TransformComponent::class.java]?.setPosition(
                SpatialIntegration.tokenPosition(audit),
            )
            root.addChild(token)
        },
    )
}

private fun stageNode(stage: Stage, verdict: Verdict): ModelEntity =
    ModelEntity(
        mesh = MeshResource.createBox(size = Vector3(0.34f, 0.34f, 0.12f), cornerRadius = 0.04f),
        material = PhysicallyBasedMaterial.create().apply {
            setBaseColor(colorFor(verdict))
        },
    ).apply { setName("Stage-${stage.name}") }

private fun pipeSegment(audit: Audit, intoStage: Stage): ModelEntity {
    val verdict = audit.stages.firstOrNull { it.stage == intoStage }?.verdict
        ?: Verdict.UNCERTAIN
    return ModelEntity(
        mesh = MeshResource.createBox(size = Vector3(0.26f, 0.06f, 0.06f), cornerRadius = 0.03f),
        material = PhysicallyBasedMaterial.create().apply {
            setBaseColor(colorFor(verdict))
        },
    ).apply { setName("Pipe-into-${intoStage.name}") }
}

private fun colorFor(verdict: Verdict): Color4 = when (verdict) {
    Verdict.DELIVERED -> Color4(0.16f, 0.72f, 0.38f, 1f)
    Verdict.UNCERTAIN -> Color4(0.95f, 0.65f, 0.12f, 1f)
    Verdict.NO_REPLY -> Color4(0.85f, 0.20f, 0.20f, 1f)
}
