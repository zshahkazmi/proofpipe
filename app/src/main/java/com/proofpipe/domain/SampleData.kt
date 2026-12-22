package com.proofpipe.domain

/** Seeded demo audits. Fictional businesses; no real customer data. */
object SampleData {
    val audits: List<Audit> = listOf(
        Audit(
            business = "Demo Garage (broken form)",
            niche = "MOT garage",
            city = "Leeds",
            stages = listOf(
                StageEvidence(Stage.FORM, Verdict.DELIVERED, "2026-12-20T09:00:00Z", "Form rendered, fields valid"),
                StageEvidence(Stage.SUBMIT, Verdict.UNCERTAIN, "2026-12-20T09:01:00Z", "Confirmation shown, delivery not observed"),
                StageEvidence(Stage.INBOX, Verdict.NO_REPLY, "2026-12-23T09:01:00Z", "Test enquiry never arrived in inbox"),
                StageEvidence(Stage.REPLY, Verdict.NO_REPLY, "2026-12-23T09:01:00Z", "No reply within 72h"),
            ),
            aiSummary = "The form says sent, but the enquiry never reaches the inbox.",
            oneFix = "Fix the form mail handler / SMTP credentials, then re-test.",
        ),
        Audit(
            business = "Demo Dental (healthy)",
            niche = "Dental clinic",
            city = "Manchester",
            stages = Pipeline.stages.map {
                StageEvidence(it, Verdict.DELIVERED, "2026-12-20T10:00:00Z", "Observed end to end")
            },
            aiSummary = "Enquiry delivered and answered within 2 hours.",
            oneFix = "None. Keep the 72h re-test cadence.",
        ),
        Audit(
            business = "Demo Agency (slow reply)",
            niche = "Marketing agency",
            city = "London",
            stages = listOf(
                StageEvidence(Stage.FORM, Verdict.DELIVERED, "2026-12-20T11:00:00Z", "Form rendered"),
                StageEvidence(Stage.SUBMIT, Verdict.DELIVERED, "2026-12-20T11:01:00Z", "Delivered to inbox"),
                StageEvidence(Stage.INBOX, Verdict.DELIVERED, "2026-12-20T11:01:00Z", "In inbox"),
                StageEvidence(Stage.REPLY, Verdict.UNCERTAIN, "2026-12-21T11:01:00Z", "24h waited, window is 72h"),
            ),
            aiSummary = "Delivered, reply still inside the wait window — uncertain, not delivered.",
            oneFix = "Add an auto-acknowledgement with a response-time promise.",
        ),
    )
}
