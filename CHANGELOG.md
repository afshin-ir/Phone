# Changelog
All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

## [1.15.0] - 2026-12-22

### Fixed
- Show a neutral person icon for callers who are not saved in contacts instead of using the first digit of their phone number as an avatar.
- Use the app's selected language when converting phone numbers in call-confirmation dialogs, while preserving the original number for dialing.
- Refresh and regroup call history immediately after deleting an individual call from grouped call details.

## [1.14.0] - 2026-12-22

### Added
- Allow deleting an individual call record from grouped call details without removing other calls from the same number and day.

### Fixed
- Display phone numbers with Persian digits in the call-confirmation dialog when the app language is Persian, without changing the number used for dialing.
- Correct the Persian call-confirmation wording to «تأیید تماس با %s».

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
- Updated translations

### Fixed
- Fixed invisible status bar icons in calls ([#628])

## [1.8.0] - 2025-10-29
### Changed
- Compatibility updates for Android 15 & 16
- Updated translations

### Fixed
- Fixed incoming call screen hidden by lock screen ([#165])

## [1.7.3] - 2025-10-16
### Changed
- Updated translations

### Fixed
- Fixed crash in call history
- Fixed custom sorting in favorites not taking effect until app restart ([#389])

## [1.7.2] - 2025-10-01
### Changed
- Updated translations

### Fixed
- Fixed wrong contact photo in call history for some contacts ([#585])
- Fixed hidden/private number detection in call history ([#594])
- Fixed search not matching full phone numbers

## [1.7.1] - 2025-09-12
### Changed
- Updated translations

### Fixed
- Fixed USSD code handling in speed dial ([#565])
- Fixed contact number selection on the dial pad screen

## [1.7.0] - 2025-09-01
### Added
- Option to launch system Calling accounts screen ([#67])

### Changed
- Tapping a contact now starts a call; tap the photo for details ([#80])
- Improved speed dial management UX for contacts with multiple numbers
- Updated translations

### Fixed
- Fixed speed dial not showing contact name ([#543])

## [1.6.2] - 2025-08-23
### Changed
- Renamed notification channels to be more user-friendly ([#196])
- Updated translations

### Fixed
- Fixed missing phone number in call history details ([#526])
- Fixed incorrect sorting in call history search results ([#535])
- Fixed frequent crashes in call history ([#378])

## [1.6.1] - 2025-07-31
### Changed
- Updated translations

### Fixed
- It's now possible to unset custom SIM preferences ([#293])

## [1.6.0] - 2025-07-11
### Changed
- Dialpad screen now respects the default SIM preference ([#50])
- Updated translations

## [1.5.1] - 2025-06-17
### Changed
- Updated translations

### Fixed
- Fixed crash when searching in call history ([#378])

## [1.5.0] - 2025-06-06
### Added
- Backspace button on call screen dialpad

### Changed
- SIM indicators now use system-defined colors
- Search query is now preserved when switching tabs ([#94])
- Updated translations

### Fixed
- Calling from the favorites grid view now works as expected ([#357])
- Fixed phone number text direction in RTL layout ([#307])
- Fixed incorrect colors on conference call screen ([#359])

## [1.4.0] - 2025-04-01
### Added
- Added support for caller location (state/country) in call history ([#39])
- Added option to open contact details when contact photo is tapped ([#35])

### Changed
- Other minor bug fixes and improvements
- Added more translations

### Removed
- Removed storage permission requirement

## [1.3.1] - 2025-01-14
### Changed
- Other minor bug fixes and improvements
- Added more translations

### Fixed
- Fixed an issue where call history wasn't refreshing ([#183])
- Fixed index letter sorting in the contacts list ([#186])
- Fixed dialpad search for some characters ([#139])
- Fixed an issue where call hangs up immediately after back press ([#237])

## [1.3.0] - 2024-10-30
### Changed
- Replaced checkboxes with switches
- Other minor bug fixes and improvements
- Added more translations

### Removed
- Removed support for Android 7 and older versions

### Fixed
- Fixed issue with contacts not displaying on Android 14 and above

## [1.2.0] - 2024-05-08
### Added
- Grouped call history entries by date ([#96])
- Added an option to format phone numbers in the call log

### Changed
- Missed call notifications are now automatically dismissed when you view your call history ([#88])
- Moved some actions back into the popup menu to reduce visual clutter
- Updated menu design for better UI/UX
- Disabled call action buttons after a call ends for better UI/UX ([#181])
- Always show the date in the call details dialog ([#133])
- Updated call direction icons and colors in the call history for better clarity ([#81])
- Restructured the in-call UI to be more responsive to different screen sizes ([#147])
- Added some translations

### Fixed
- Fixed an issue where call history wasn't refreshing ([#146])
- Fixed a problem where search items would disappear ([#98])
- Fixed UI freeze that happened when loading call history
- Fixed a bug that caused search not to find older call logs ([#97])
- Fixed a crash that occurred when using the dialpad quick callback feature

## [1.1.1] - 2024-03-21
### Added
- Added quick dial-back feature ([#60])
- Added placeholder avatar for unknown numbers and contacts without photo
- Added a progress indicator to indicate call history retrieval
- Added bottom padding in lists to allow scrolling above the floating action button

### Changed
- The hang-up button is now always visible in the call UI ([#9])
- Enhanced the size of caller avatar and buttons in the call UI ([#118])
- Reorganized dialpad preferences into their own dedicated section ([#116])
- Added some translations

### Removed
- Removed call history limit ([#125])

## [1.1.0] - 2024-03-21
### Added
- Added quick dial-back feature ([#60])
- Added placeholder avatar for unknown numbers and contacts without photo
- Added a progress indicator to indicate call history retrieval
- Added bottom padding in lists to allow scrolling above the floating action button

### Changed
- The hang-up button is now always visible in the call UI ([#9])
- Enhanced the size of caller avatar and buttons in the call UI ([#118])
- Reorganized dialpad preferences into their own dedicated section ([#116])
- Added some translations

### Removed
- Removed call history limit ([#125])

## [1.0.0] - 2024-01-15
### Added
- Initial release

[#9]: https://github.com/FossifyOrg/Phone/issues/9
[#35]: https://github.com/FossifyOrg/Phone/issues/35
[#39]: https://github.com/FossifyOrg/Phone/issues/39
[#50]: https://github.com/FossifyOrg/Phone/issues/50
[#60]: https://github.com/FossifyOrg/Phone/issues/60
[#67]: https://github.com/FossifyOrg/Phone/issues/67
[#80]: https://github.com/FossifyOrg/Phone/issues/80
[#81]: https://github.com/FossifyOrg/Phone/issues/81
[#88]: https://github.com/FossifyOrg/Phone/issues/88
[#94]: https://github.com/FossifyOrg/Phone/issues/94
[#96]: https://github.com/FossifyOrg/Phone/issues/96
[#97]: https://github.com/FossifyOrg/Phone/issues/97
[#98]: https://github.com/FossifyOrg/Phone/issues/98
[#116]: https://github.com/FossifyOrg/Phone/issues/116
[#118]: https://github.com/FossifyOrg/Phone/issues/118
[#125]: https://github.com/FossifyOrg/Phone/issues/125
[#133]: https://github.com/FossifyOrg/Phone/issues/133
[#139]: https://github.com/FossifyOrg/Phone/issues/139
[#146]: https://github.com/FossifyOrg/Phone/issues/146
[#147]: https://github.com/FossifyOrg/Phone/issues/147
[#157]: https://github.com/FossifyOrg/Phone/issues/157
[#165]: https://github.com/FossifyOrg/Phone/issues/165
[#181]: https://github.com/FossifyOrg/Phone/issues/181
[#183]: https://github.com/FossifyOrg/Phone/issues/183
[#186]: https://github.com/FossifyOrg/Phone/issues/186
[#196]: https://github.com/FossifyOrg/Phone/issues/196
[#237]: https://github.com/FossifyOrg/Phone/issues/237
[#286]: https://github.com/FossifyOrg/Phone/issues/286
[#293]: https://github.com/FossifyOrg/Phone/issues/293
[#307]: https://github.com/FossifyOrg/Phone/issues/307
[#357]: https://github.com/FossifyOrg/Phone/issues/357
[#359]: https://github.com/FossifyOrg/Phone/issues/359
[#378]: https://github.com/FossifyOrg/Phone/issues/378
[#389]: https://github.com/FossifyOrg/Phone/issues/389
[#526]: https://github.com/FossifyOrg/Phone/issues/526
[#535]: https://github.com/FossifyOrg/Phone/issues/535
[#543]: https://github.com/FossifyOrg/Phone/issues/543
[#561]: https://github.com/FossifyOrg/Phone/issues/561
[#565]: https://github.com/FossifyOrg/Phone/issues/565
[#585]: https://github.com/FossifyOrg/Phone/issues/585
[#594]: https://github.com/FossifyOrg/Phone/issues/594
[#628]: https://github.com/FossifyOrg/Phone/issues/628
[#631]: https://github.com/FossifyOrg/Phone/issues/631
[#645]: https://github.com/FossifyOrg/Phone/issues/645
[#696]: https://github.com/FossifyOrg/Phone/issues/696

[Unreleased]: https://github.com/afshin-ir/Phone/compare/1.13.0...HEAD
[1.13.0]: https://github.com/afshin-ir/Phone/compare/1.12.9...1.13.0
[1.12.7]: https://github.com/afshin-ir/Phone/compare/1.12.6...1.12.7
[1.12.6]: https://github.com/afshin-ir/Phone/compare/1.12.5...1.12.6
[1.12.2]: https://github.com/afshin-ir/Phone/compare/1.12.1...1.12.2
[1.12.1]: https://github.com/afshin-ir/Phone/compare/1.12.0...1.12.1
[1.12.0]: https://github.com/FossifyOrg/Phone/compare/1.11.1...1.12.0
[1.11.1]: https://github.com/FossifyOrg/Phone/compare/1.11.0...1.11.1
[1.11.0]: https://github.com/FossifyOrg/Phone/compare/1.10.0...1.11.0
[1.10.0]: https://github.com/FossifyOrg/Phone/compare/1.9.0...1.10.0
[1.9.0]: https://github.com/FossifyOrg/Phone/compare/1.8.0...1.9.0
[1.8.0]: https://github.com/FossifyOrg/Phone/compare/1.7.3...1.8.0
[1.7.3]: https://github.com/FossifyOrg/Phone/compare/1.7.2...1.7.3
[1.7.2]: https://github.com/FossifyOrg/Phone/compare/1.7.1...1.7.2
[1.7.1]: https://github.com/FossifyOrg/Phone/compare/1.7.0...1.7.1
[1.7.0]: https://github.com/FossifyOrg/Phone/compare/1.6.2...1.7.0
[1.6.2]: https://github.com/FossifyOrg/Phone/compare/1.6.1...1.6.2
[1.6.1]: https://github.com/FossifyOrg/Phone/compare/1.6.0...1.6.1
[1.6.0]: https://github.com/FossifyOrg/Phone/compare/1.5.1...1.6.0
[1.5.1]: https://github.com/FossifyOrg/Phone/compare/1.5.0...1.5.1
[1.5.0]: https://github.com/FossifyOrg/Phone/compare/1.4.0...1.5.0
[1.4.0]: https://github.com/FossifyOrg/Phone/compare/1.3.1...1.4.0
[1.3.1]: https://github.com/FossifyOrg/Phone/compare/1.3.0...1.3.1
[1.3.0]: https://github.com/FossifyOrg/Phone/compare/1.2.0...1.3.0
[1.2.0]: https://github.com/FossifyOrg/Phone/compare/1.1.1...1.2.0
[1.1.1]: https://github.com/FossifyOrg/Phone/compare/1.1.0...1.1.1
[1.1.0]: https://github.com/FossifyOrg/Phone/compare/1.0.0...1.1.0
[1.0.0]: https://github.com/FossifyOrg/Phone/releases/tag/1.0.0
