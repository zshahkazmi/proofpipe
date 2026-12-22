# Architecture

## Stack
- Native PICO Spatial SDK, Kotlin, Jetpack Compose spatial panels, passthrough stage.
- PICO CLI for build/install/capture; AI coding agents for implementation (Agentic Workflow category: keep prompt/build log in docs/AGENT-LOG.md).
- Pure-Kotlin domain layer (no Android deps) so logic is unit-testable without emulator.

## Layers
- `domain/` — Audit, Stage, EnquiryToken, Verdict (DELIVERED/UNCERTAIN/NO_REPLY), LeakDetector, Receipt. Rule: UNCERTAIN never aggregates into DELIVERED.
- `data/` — SeedAudits (3 businesses: broken form, silent inbox, healthy), JSON import of a real audit export later.
- `ui/` — PipelineScene (arc layout math, pure), StagePanel, EvidencePanel, SummaryPanel, token animation state machine.
- Frontier model use: plain-language leak explanation + fix recommendation generated from structured audit evidence (API call optional; seeded explanations ship in APK so demo never depends on network).

## Spatial layout
- 4 stage panels on a 100° arc at 1.6m, eye height; pipe segments between stages; token = sphere entity animated along segment; leak = red break + token drop + receipt panel at stage.
- All layout math in pure Kotlin with unit tests (arc positions, token path, verdict aggregation) — verifiable on any PC, emulator only for visual check.

## Build/test split
- Builder (Pakistan, weak GPU): domain, data, UI code, tests, docs, video script.
- Teammate (eligible country, strong PC): Android Studio + PICO emulator, install APK, capture screenshots/video, report visual bugs with pico-cli capture.
