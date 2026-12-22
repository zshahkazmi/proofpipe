package com.proofpipe.domain

/**
 * A proof receipt is the evidence record shown at a pipeline stage.
 * Grading rule (from formscout): "sent" text alone is never proof of delivery.
 */
data class ProofReceipt(
    val business: String,
    val stage: Stage,
    val verdict: Verdict,
    val checkedAt: String,
    val evidence: List<String>,
    val headline: String,
)

object ReceiptGrader {
    /**
     * Grade one stage from raw signals.
     * @param confirmationShown form showed a success/confirmation message
     * @param deliveredToInbox test enquiry was observed in the owner's inbox
     * @param replyReceived a human reply was observed within the wait window
     * @param hoursWaited hours since the test enquiry was sent
     * @param replyWindowHours hours after which silence counts as No Reply
     */
    fun grade(
        stage: Stage,
        confirmationShown: Boolean,
        deliveredToInbox: Boolean,
        replyReceived: Boolean,
        hoursWaited: Double,
        replyWindowHours: Double = 72.0,
    ): Verdict = when (stage) {
        Stage.FORM -> if (confirmationShown) Verdict.DELIVERED else Verdict.NO_REPLY
        Stage.SUBMIT -> when {
            deliveredToInbox -> Verdict.DELIVERED
            confirmationShown -> Verdict.UNCERTAIN // claimed sent, not observed
            else -> Verdict.NO_REPLY
        }
        Stage.INBOX -> when {
            deliveredToInbox -> Verdict.DELIVERED
            hoursWaited >= replyWindowHours -> Verdict.NO_REPLY
            else -> Verdict.UNCERTAIN
        }
        Stage.REPLY -> when {
            replyReceived -> Verdict.DELIVERED
            hoursWaited >= replyWindowHours -> Verdict.NO_REPLY
            else -> Verdict.UNCERTAIN
        }
    }

    fun headline(verdict: Verdict, stage: Stage): String = when (verdict) {
        Verdict.DELIVERED -> "Delivered — evidence attached"
        Verdict.UNCERTAIN -> "Uncertain — claimed, not proven at ${stage.name.lowercase()}"
        Verdict.NO_REPLY -> "No Reply — leak at ${stage.name.lowercase()}"
    }

    fun receipt(audit: Audit, evidence: StageEvidence): ProofReceipt = ProofReceipt(
        business = audit.business,
        stage = evidence.stage,
        verdict = evidence.verdict,
        checkedAt = evidence.checkedAt,
        evidence = listOf(evidence.note),
        headline = headline(evidence.verdict, evidence.stage),
    )
}
