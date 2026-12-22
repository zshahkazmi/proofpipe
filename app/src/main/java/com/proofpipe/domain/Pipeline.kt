package com.proofpipe.domain

/** Ordered enquiry pipeline. A token may only move forward. */
object Pipeline {
    val stages: List<Stage> = listOf(Stage.FORM, Stage.SUBMIT, Stage.INBOX, Stage.REPLY)

    fun indexOf(stage: Stage): Int = stages.indexOf(stage)

    fun next(stage: Stage): Stage? = stages.getOrNull(indexOf(stage) + 1)

    fun isComplete(audit: Audit): Boolean =
        stages.all { stage -> audit.stages.any { it.stage == stage && it.verdict == Verdict.DELIVERED } }

    /** Stages after the leak were never reached, so they must not be graded delivered. */
    fun reachableStages(audit: Audit): List<Stage> {
        val leak = audit.leakStage ?: return stages
        return stages.take(indexOf(leak) + 1)
    }
}

data class TokenState(
    val auditBusiness: String,
    val currentStage: Stage,
    val dropped: Boolean,
    val verdict: Verdict,
)

fun Audit.toTokenState(): TokenState {
    val leak = leakStage
    return if (leak == null) {
        TokenState(business, Stage.REPLY, dropped = false, verdict = Verdict.DELIVERED)
    } else {
        TokenState(business, leak, dropped = true, verdict = overall)
    }
}
