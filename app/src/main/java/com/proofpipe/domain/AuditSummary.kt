package com.proofpipe.domain

data class AuditSummary(
    val total: Int,
    val delivered: Int,
    val uncertain: Int,
    val noReply: Int,
) {
    /** Counts are always separate: uncertain is never merged into delivered. */
    fun headline(): String =
        "$delivered delivered, $uncertain uncertain, $noReply no reply (of $total)"
}

object Summarizer {
    fun summarize(audits: List<Audit>): AuditSummary = AuditSummary(
        total = audits.size,
        delivered = audits.count { it.overall == Verdict.DELIVERED },
        uncertain = audits.count { it.overall == Verdict.UNCERTAIN },
        noReply = audits.count { it.overall == Verdict.NO_REPLY },
    )

    fun plainLanguage(report: LeakReport): String = when (report.overall) {
        Verdict.DELIVERED -> "${report.business}: enquiry delivered end to end."
        Verdict.UNCERTAIN ->
            "${report.business}: claimed sent at ${report.leakStage}, but not proven. Do not count as delivered."
        Verdict.NO_REPLY ->
            "${report.business}: enquiry leaks at ${report.leakStage} (severity ${report.severity}/100). Fix: ${report.oneFix}"
    }
}
