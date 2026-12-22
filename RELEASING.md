# Releasing

This document records the verified release procedure for the **afshin-ir/Phone** fork. The authoritative release build is the GitHub Actions workflow, not a local build on a developer's machine.

## Current release baseline

- Latest verified stable release: `1.13.0`
- `VERSION_CODE`: `33`
- Next version code should normally be `34`; always inspect the current repository state before deciding.
- Release workflow: [`.github/workflows/release.yml`](.github/workflows/release.yml)

## Release checklist

### 1. Prepare the version

1. Inspect the current `main` branch, release tags, `gradle.properties`, `CHANGELOG.md`, and `.fossify/release-marker.txt`. Do not rely on an old conversation or an assumed version.
2. Choose a new, unused semantic version (`MAJOR.MINOR.PATCH`). Never overwrite or reuse an existing release tag.
3. Update `VERSION_NAME` and increment `VERSION_CODE` in `gradle.properties`. Version codes must increase monotonically.
4. Add the release notes to `CHANGELOG.md` immediately below `## [Unreleased]`, using this format:

   ```markdown
   ## [x.y.z] - YYYY-MM-DD

   ### Added
   - ...

   ### Changed
   - ...

   ### Fixed
   - ...
   ```

   Use only the sections that apply. Preserve all existing changelog entries and reference links.
5. Update `.fossify/release-marker.txt` so its version line contains the exact same `VERSION_NAME`. Keep the marker comment accurate.
6. Ensure all source changes, version changes, changelog notes, and the marker update are committed and merged into `main` before starting the release.

### 2. Start the release workflow

The workflow supports two triggers:

- **Manual (preferred):** open GitHub → Actions → **Release** → **Run workflow**, select branch `main`, and run it.
- **Automatic:** push a change to `.fossify/release-marker.txt` on `main`.

Use only one trigger for a given release. Do not manually dispatch a second run while the marker push is already starting the same release.

### 3. Signing requirements

The workflow builds a signed FOSS APK using the repository's existing GitHub Actions secrets:

- `ANDROID_KEYSTORE_BASE64`
- `SIGNING_KEY_ALIAS`
- `SIGNING_KEY_PASSWORD`
- `SIGNING_STORE_PASSWORD`

Important:

- Never print, reveal, copy into source files, or request the values of these secrets.
- Use the existing signing keystore. **Do not generate or substitute a new keystore** for a routine release; doing so can prevent users from installing the update over the existing app.
- The workflow decodes the keystore into `app/release.jks` for the build and removes that temporary file in its cleanup step.

### 4. Verify the build and publication

Do not announce a release as successful until the GitHub Actions run and the published release have both been checked.

Verify that:

1. The workflow run is for the intended commit on `main` and has conclusion `success`.
2. The signing step **Require signing secrets and decode keystore** succeeded.
3. **Build signed release APK** succeeded.
4. **Rename APK with the app version** succeeded.
5. **Extract release notes** succeeded and used the intended version's changelog section.
6. **Publish GitHub Release** succeeded.
7. The GitHub Release exists under the exact new version tag, is not a draft or prerelease for a stable release, and contains the uploaded APK asset named exactly:

   `Phone-x.y.z-FOSS-release.apk`

8. The asset is fully uploaded. Obtain and verify its actual `browser_download_url`; do not construct or guess a download URL and do not provide a link before confirming the asset exists.
9. If possible, record the APK size and SHA-256 checksum in the release handoff.

If any required step fails, inspect the failing job's logs, fix the underlying source or workflow issue, and rerun only after checking whether a release/tag was already created. Never claim a successful build or publication based only on a commit, a queued workflow, or an incomplete run.

## Workflow behavior

The current workflow in `.github/workflows/release.yml`:

- Runs on `workflow_dispatch` or a push to `main` that changes `.fossify/release-marker.txt`.
- Checks that all signing secrets are present, decodes the existing keystore, and configures the signing environment.
- Uses Temurin JDK 17 and runs `./gradlew assembleFossRelease`.
- Reads `VERSION_NAME` from `gradle.properties` and renames the output to `Phone-${VERSION_NAME}-FOSS-release.apk` (with the actual version substituted).
- Extracts release notes from the matching `## [VERSION_NAME]` section in `CHANGELOG.md`.
- Publishes a GitHub Release and uploads the APK.
- Removes the temporary keystore file even if an earlier step fails.

The changelog heading must therefore begin with the exact text `## [VERSION_NAME]`; the date suffix is allowed.

## Guidance for an AI assistant working on this repository

When asked to prepare or publish a new stable release:

1. Work directly in the repository and carry the task through as far as the available tools permit. The user expects the assistant to do the technical work, not merely provide instructions.
2. Inspect the live `main` branch, current workflow, version values, changelog, marker, tags, and recent Actions runs before making changes.
3. Preserve existing project conventions and all historical changelog content. Keep `VERSION_NAME`, `VERSION_CODE`, the changelog heading, and the release marker consistent.
4. Use the existing signing secrets and keystore through the configured workflow. Never ask the user to disclose secret values and never create a new signing key as a workaround.
5. Prefer the GitHub Actions workflow as the authoritative build. A local build may be unavailable because the required Gradle distribution or Android build dependencies cannot be downloaded; do not make the user install or configure Gradle or the Android SDK just to complete a routine release.
6. If the available GitHub integration cannot dispatch a workflow, make all repository changes and checks possible, then ask the user only for the necessary manual **Run workflow** action. Resume verification after the user starts it.
7. Inspect job status and logs. If a run fails, diagnose and repair the issue where possible, then retry safely.
8. Verify the actual GitHub Release and exact APK asset before reporting success. Give the user the direct, verified APK download link.
9. Do not overwrite an existing tag or release, do not report an unverified artifact as ready, and clearly distinguish completed work from any remaining manual step.

## Useful links

- Repository: https://github.com/afshin-ir/Phone
- Actions: https://github.com/afshin-ir/Phone/actions
- Releases: https://github.com/afshin-ir/Phone/releases
