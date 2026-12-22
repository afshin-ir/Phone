# Changelog
All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

## [1.13.0] - 2026-12-22

### Improved
- Display phone numbers with Persian digits and an explicit left-to-right direction on the in-call screen and in call history when the app language is Persian. The underlying numbers remain unchanged for dialing, matching, copying, blocking, and storage.

## [1.12.9] - 2026-11-29

### Fixed
- Show a notification with an app icon badge for unread missed calls, and clear it when call history is opened.

## [1.12.8] - 2026-11-29

### Fixed
- Keep the display awake while an incoming call is ringing, and prevent proximity-based blanking until the call is answered.

## [1.12.7] - 2026-11-28

### Fixed
- Re-check the default dialer role whenever the app resumes, so returning from Android settings restores the required role before loading call data.
- Keep in-call DTMF tones active longer and stop any previous tone before sending the next digit, improving compatibility with automated phone menus.

## [1.12.6] - 2026-11-28

### Fixed
- Added a clear recovery path when the app is no longer the default dialer, including a direct link to Android's default apps settings.


## [1.12.5] - 2026-11-22

### Improved
- Persian call history now uses Persian numerals for grouped call counts.
- Replaced the dot between call time and duration with a clearer vertical separator.


## [1.12.4] - 2026-11-22

### Improved
- Persian call durations are now shown with full unit names, such as “1 minute and 19 seconds”.


## [1.12.3] - 2026-11-22

### Improved
- Contacts and favorites now share one address-book load instead of each re-reading contacts whenever the app resumes.
- Contact data refreshes when the address book changes; the call history continues to refresh when returning to the app.

## [1.12.2] - 2026-11-22

### Changed
- Persian-language dialpads now display Persian numerals; tapping them still enters standard phone digits for dialing.

## [1.12.1] - 2026-11-22

### Improved
- Reduced repeated address book loading while preparing call history.
- Removed the extra delayed call history refresh after opening the app.

## [1.12.0] - 2026-11-21

### Added
- Added Jalali calendar support for call history and date format choices
- Added Persian translations for customization, font selection, and blocked number management

### Changed
- Exported call history filenames now use `Call-History yyyy-MM-dd` without a time
- Improved Persian wording and spelling across the interface

## [1.11.1] - 2026-02-01
### Changed
- Updated translations

### Fixed
- Fixed truncated long names in call history ([#157])
- Fixed truncated long names on call screen ([#286])

## [1.11.0] - 2026-01-30
### Added
- Added support for custom fonts
- Option to choose contact click action ([#561])

### Changed
- Updated translations

### Fixed
- Fixed incorrect spacing between prefix and last name
- Fixed issues with unknown number blocking in some cases ([#696])

## [1.10.0] - 2025-12-16
### Changed
- Updated translations

### Fixed
- Fixed overlap between the call screen avatar and the camera notch ([#645])
- Fixed overlap between the call-on-hold banner and the status bar
- Fixed search highlighting for characters with accents and diacritics

## [1.9.0] - 2025-11-03
### Added
- Ability to create contact by clicking thumbnail in call history ([#631])

### Changed
- Tapping a contact now starts a call; tap the photo for details ([#80])
- Improved speed dial management UX for contacts with multiple numbers

### Fixed
- Fixed invisible status bar icons in calls ([#628])
- Fixed incoming call screen hidden by lock screen ([#165])
