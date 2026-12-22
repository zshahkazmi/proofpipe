# ProofPipe — See where customer enquiries leak, in your room

**PICO Space Program entry (in preparation) — Native Spatial SDK (Kotlin) track + Best Use of Agentic Workflow + Best Use of Frontier Models**

A business owner puts on a headset and watches a customer enquiry travel through their own website pipeline in the room around them: **Form → Submit → Inbox → Reply**. Where the enquiry leaks, the pipe visibly breaks and the token drops. Every stage carries a proof receipt: **Delivered / Uncertain / No Reply** — uncertain is never counted as delivered.

Built from a real operating truth system (formscout): a form saying "sent" is not proof anyone received it. Studies of ready-to-buy enquiries show large shares never get a reply and some forms are simply broken; owners cannot see the leak because it happens silently. ProofPipe makes the invisible leak physical.

## Why spatial (not a flat dashboard)
- The pipeline wraps around the user in an arc: stages are places, leaks are breaks you walk up to.
- Enquiry tokens move through the pipe; a dropped token is understood in one second, no chart reading.
- Evidence panels hang at the exact stage that failed — proof where the problem is.
- Multi-window/passthrough: your real room stays visible; the audit floats in it.

## Demo (under 3 minutes)
1. Pick a seeded business audit (e.g. a garage with a broken form).
2. Press "Send test enquiry" — token travels Form → Submit, then drops at Inbox: pipe breaks red, receipt reads **No Reply — 72h, evidence attached**.
3. Tap the break: evidence panel shows timestamps, form response, and what was checked.
4. Switch to a healthy business: token flows green end-to-end, receipt **Delivered**.
5. AI summary panel explains the leak in plain language and the one fix that matters.

## Status
Scaffold + architecture. Teammate emulator testing required (builder PC GPU below emulator spec). Not yet published.
