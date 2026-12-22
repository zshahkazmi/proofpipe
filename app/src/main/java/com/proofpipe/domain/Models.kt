package com.proofpipe.domain

enum class Verdict { DELIVERED, UNCERTAIN, NO_REPLY }
enum class Stage { FORM, SUBMIT, INBOX, REPLY }

data class StageEvidence(
    val stage: Stage,
    val verdict: Verdict,
    val checkedAt: String,
    val note: String,
)

data class Audit(
    val business: String,
    val niche: String,
    val city: String,
    val stages: List<StageEvidence>,
    val aiSummary: String,
    val oneFix: String,
) {
    /** Truth rule: uncertain is never counted as delivered. */
    val overall: Verdict
        get() = when {
            stages.any { it.verdict == Verdict.NO_REPLY } -> Verdict.NO_REPLY
            stages.any { it.verdict == Verdict.UNCERTAIN } -> Verdict.UNCERTAIN
            else -> Verdict.DELIVERED
        }
    val leakStage: Stage? get() = stages.firstOrNull { it.verdict != Verdict.DELIVERED }?.stage
}
