# IJPL-216039 — Repro project for “Services tool window steals focus when service state changes”

This minimal IntelliJ IDEA project demonstrates how the Services tool window may auto‑activate (grab keyboard focus) when multiple services change state while starting in the background.

Tested environment the project targets: IntelliJ IDEA 2023.3+ (should also reproduce on newer builds). Created: October 31, 2025.

## What’s inside

- Two tiny Java apps:
  - `service-a` — simulates a slow start (prints logs for ~8–12 seconds), then runs.
  - `service-b` — can be run normally or via a build script that takes ~10s and then fails (for repro/testing focus changes).
- Optional run configurations in `.run/`:
  - `Service A`, `Service B` (Application)

You can also create the run configurations manually using the steps below if the XML is not imported automatically by your IDE.

Additionally, a Shell Script run configuration is provided for `service-b/build.sh` so you can use the script directly from the Run/Debug UI.

## Reproduce steps (in IntelliJ IDEA)

1. Open this project folder in IntelliJ IDEA.
2. Ensure a Project SDK (e.g., Temurin/Oracle/OpenJDK 17+) is configured: File → Project Structure → SDKs.
3. Verify or create run configurations:
   - If the `.run` configs appear automatically, you should see:
     - `Service A` (Application)
     - `Service B` (Application)
     - `Service B - build.sh` (Shell Script)
   - Otherwise, create them manually:
     - Run → Edit Configurations… → + → Application
       - Name: `Service A`
       - Main class: `com.example.servicea.Main`
       - Working directory: project root
       - Enable: Allow parallel run
       - Enable: Show in Services tool window (a.k.a. “Add to Services”)
     - Repeat for `Service B` with `com.example.serviceb.Main`.
     - To add the script-based build:
       - Run → Edit Configurations… → + → Shell Script (requires the built-in Shell Script support)
         - Name: `Service B - build.sh`
         - Script path: `$PROJECT_DIR$/service-b/build.sh`
         - Interpreter path: `/bin/bash`
         - Working directory: `$PROJECT_DIR$/service-b`
         - Enable: Allow parallel run
         - Enable: Show in Services tool window (Add to Services)
4. Open the Services tool window (View → Tool Windows → Services) but set keyboard focus back to an editor tab (e.g., open this `README.md`).
5. Start both services manually (no compound configuration):
   - From the main toolbar (Run menu or gutter icons), start `Service A`, then immediately start `Service B`.
   - OR from the Services tool window, Cmd/Ctrl‑click to multi‑select `Service A` and `Service B`, then press the green Start button (or Enter) to launch both.
   - Keep your focus in the editor while the services are starting.
6. Observe the behavior as service states change:
   - `Service A` transitions: Starting → Running
   - `Service B - build.sh` transitions: Starting → Failed after ~10 seconds (non‑zero exit from the script)

Actual result (current behavior being reproduced):
- When a service state changes (starts, fails), the Services window may auto‑activate and steal focus from the editor, interrupting your typing — similar to auto‑jumping to a breakpoint.

Desired result:
- Services should not grab focus automatically; there should be an option to disable auto‑activation and use a non‑intrusive notification instead.

## Tuning the scenario

- To make `service-b` NOT fail at runtime (when using the Application config), set environment variable `SERVICEB_FAIL=false` in its run configuration.
- To have a guaranteed 10‑second delay and failure regardless of app code, use the `Service B - build.sh` Shell Script run configuration.
- To make state changes more frequent, you can start/stop services repeatedly from the Services tool window while you keep typing in the editor.

## Notes / Workarounds to try while reproducing

- In each Application run configuration, uncheck options like “Activate tool window” (if present) to see if it affects focus grabbing during your test.
- You can set the Run/Debug Tool Window behavior (Preferences → Advanced Settings / Appearance & Behavior in newer builds) and experiment with related toggles — the repro project helps verify if the Services window still steals focus regardless of these settings.

## Project layout

```
.
├── .run/
│   └── Service B - build.sh.run.xml
├── service-a/src/main/java/com/example/servicea/Main.java
├── service-b/src/main/java/com/example/serviceb/Main.java
├── IJPL-216039.iml
└── service-b/build.sh
```

No external build is required; IntelliJ can run the apps directly from sources.
