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


## Features (implemented in code)
1. **Enquiry pipeline model** — Form → Submit → Inbox → Reply as ordered stages with forward-only token movement (`Pipeline.kt`).
2. **Proof-receipt grading** — Delivered / Uncertain / No Reply from raw signals; a "sent" confirmation alone grades Uncertain, never Delivered (`ProofReceipt.kt`).
3. **Leak detection + severity** — deterministic 0–100 severity with reasons and the one fix that matters (`LeakDetector.kt`).
4. **Separate counts, always** — delivered/uncertain/no-reply are never merged in summaries (`AuditSummary.kt`).
5. **Seeded demo audits** — broken-form garage, healthy dental, slow-reply agency (`SampleData.kt`), covered by unit tests (`ProofPipeLogicTest.kt`).
6. **Spatial rendering (PICO Spatial SDK 6.2.8)** — `ProofPipeApplication` registers the app with `launch(::mainApp)`, `MainActivity` extends `SpatialLaunchActivity`, `mainApp` declares the `DefaultWindowContainer`, and `content/PipelineScene.kt` renders the pipeline spatially in a `SpatialView`: one `ModelEntity` box per stage coloured by verdict, pipe segments between stages, and a sphere enquiry token that drops at the leak stage. Manifest declares the default window (id `Main`, 1600x900, `@style/Theme.SpatialApp`).

## Build
Kotlin + PICO Spatial SDK (Native Spatial SDK track). Gradle skeleton in `settings.gradle.kts`, `app/build.gradle.kts`, `gradle/libs.versions.toml`. First build on the teammate emulator PC: generate the Spatial WindowContainer template with the PICO Spatial Plugin, align plugin/SDK versions marked TODO, then `./gradlew assembleDebug` and install on the PICO emulator.

## Status
Domain logic implemented and unit-tested; spatial launch classes and scene rendering implemented against the official SDK 6.2.8 APIs. Not yet run in the PICO Emulator — teammate emulator build/testing still required (builder PC GPU below emulator spec), so on-device rendering is unverified until that step.
