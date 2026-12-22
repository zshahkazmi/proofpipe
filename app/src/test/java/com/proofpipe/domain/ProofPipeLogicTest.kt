package com.proofpipe.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ProofPipeLogicTest {
    @Test fun uncertainNeverCountsAsDelivered() {
        val audit = SampleData.audits.first { it.business.contains("Agency") }
        assertEquals(Verdict.UNCERTAIN, audit.overall)
        val summary = Summarizer.summarize(SampleData.audits)
        assertEquals(1, summary.delivered)
        assertEquals(1, summary.uncertain)
        assertEquals(1, summary.noReply)
    }

    @Test fun confirmationAloneIsUncertainAtSubmit() {
        val v = ReceiptGrader.grade(Stage.SUBMIT, confirmationShown = true,
            deliveredToInbox = false, replyReceived = false, hoursWaited = 1.0)
        assertEquals(Verdict.UNCERTAIN, v)
    }

    @Test fun silenceAfterWindowIsNoReply() {
        val v = ReceiptGrader.grade(Stage.REPLY, confirmationShown = true,
            deliveredToInbox = true, replyReceived = false, hoursWaited = 80.0)
        assertEquals(Verdict.NO_REPLY, v)
    }

    @Test fun brokenGarageRanksWorst() {
        val ranked = LeakDetector.rank(SampleData.audits)
        assertTrue(ranked.first().business.contains("Garage"))
        assertEquals(Stage.SUBMIT, ranked.first().leakStage)
    }
}
