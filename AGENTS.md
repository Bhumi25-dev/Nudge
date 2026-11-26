# AGENTS.md

## Project
Cross-platform reminder app (Windows + Android) built with Kotlin Multiplatform
and Compose Multiplatform. Users write short notes with a due time. When the
time arrives (or the app/PC starts after it), a reminder pops up alarm-style
with Snooze and Dismiss. Overdue, undismissed reminders fire on launch.

## Memory file (local, not committed)
`AGENTS_MEMORY.md` holds short-term project state. It is listed in `.gitignore`.

### Session start
1. If `AGENTS_MEMORY.md` exists, read it and do not re-analyze the whole project.
2. If it does NOT exist:
    - Scan the project once: folder structure, Gradle files, and the main source files.
    - Create `AGENTS_MEMORY.md` using the template below, filled in from what you found.
    - Tell me you created it and summarize what you found.
3. Read only the files relevant to the current task.

### Session end
Update `AGENTS_MEMORY.md` before finishing any task. Keep it short. Cap
"Recent changes" at about 10 entries, newest first.

### Template
    # Agent Memory
    ## Current state
    - Task / branch / what runs (Android, Desktop)
    ## Next steps
    ## Recent changes (newest first)
    ## Known issues / TODO
    ## Key files (path: purpose)

Durable decisions and their reasons go in the Decisions section of this file,
not in the memory file.

## Tech stack
- Kotlin, Compose Multiplatform; targets: Android + Desktop (JVM)
- Storage: SQLDelight (update once decided)
- Time: kotlinx-datetime
- Async: Kotlin coroutines + Flow
- Build: Gradle with version catalog (libs.versions.toml)
- AI feature: Groq API (natural-language note input), added later

## Architecture
- commonMain: models, database, repository, view models, shared UI,
  `ReminderScheduler` interface
- desktopMain: tray, always-on-top popup, startup helper, scheduler implementation
- androidMain: AlarmManager, notifications, boot receiver, scheduler implementation
- Platform-specific code goes only in platform source sets. Keep commonMain
  free of platform APIs.

## Code rules
- Idiomatic Kotlin, small functions, meaningful names.
- Use kotlinx-datetime, never java.time, in commonMain.
- UI state lives in view models and is exposed as StateFlow.
- Add dependencies through the version catalog only.
- Do not add a library without stating why.
- Handle errors explicitly. No empty catch blocks.

## Security
- Never hardcode or commit API keys, keystores, or passwords.
- Secrets come from `local.properties` (local) or GitHub Secrets (CI).
- Never write secrets into this file or into AGENTS_MEMORY.md.

## Git
- Work on `dev`. Merge to `main` only when a task is verified working.
- Small commits with clear messages (e.g. `feat: add note repository`).
- Never force-push or rewrite history unless asked.

## How to work with me
- I'm learning. After each change, briefly explain what you did and why.
- Make the smallest change that completes the task. Don't refactor unrelated code.
- If a request is ambiguous, ask before building.
- After changes, tell me how to verify them (which target to run, what to expect).

## Decisions
- Targets: Android + Desktop only (no iOS or web).
- Database: undecided (SQLDelight vs Room). Record the choice and reason here.
- AGENTS_MEMORY.md is gitignored; durable decisions live in this file.