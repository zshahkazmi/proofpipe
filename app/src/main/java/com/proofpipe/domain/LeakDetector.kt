package com.proofpipe.domain

data class LeakReport(
    val business: String,
    val overall: Verdict,
    val leakStage: Stage?,
    val severity: Int, // 0..100, deterministic
    val reasons: List<String>,
    val oneFix: String,
)

object LeakDetector {
    /** Deterministic severity: earlier leak + harder verdict = worse. */
    fun severity(audit: Audit): Int {
        val leak = audit.leakStage ?: return 0
        val stageWeight = when (leak) {
            Stage.FORM -> 40
            Stage.SUBMIT -> 35
            Stage.INBOX -> 30
            Stage.REPLY -> 25
        }
        val verdictWeight = when (audit.overall) {
            Verdict.NO_REPLY -> 60
            Verdict.UNCERTAIN -> 30
            Verdict.DELIVERED -> 0
        }
        return (stageWeight + verdictWeight).coerceIn(0, 100)
    }

    fun analyze(audit: Audit): LeakReport {
        val reasons = audit.stages
            .filter { it.verdict != Verdict.DELIVERED }
            .map { "${it.stage.name}: ${it.verdict.name} — ${it.note}" }
        return LeakReport(
            business = audit.business,
            overall = audit.overall,
            leakStage = audit.leakStage,
            severity = severity(audit),
            reasons = reasons,
            oneFix = audit.oneFix,
        )
    }

    fun rank(audits: List<Audit>): List<LeakReport> =
        audits.map(::analyze).sortedByDescending { it.severity }
}
