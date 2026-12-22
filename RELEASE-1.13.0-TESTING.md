# Phone 1.13.0 – Persian phone-number display

## Implemented
- Persian-language call screen displays phone-number digits as Persian digits.
- Unknown callers whose displayed name is the phone number also use Persian digits.
- The held-call banner uses Persian digits when it displays a phone number.
- Call history and grouped-call details display phone numbers with Persian digits.
- Non-Persian locales retain their existing digit display.
- Conversion is presentation-only; original phone-number strings remain unchanged for dialing, matching, copying, blocking, and storage.

## Manual device verification
1. Set the app language to Persian and place or receive a call to/from `05138516725`.
2. Confirm the in-call screen displays `۰۵۱۳۸۵۱۶۷۲۵` in left-to-right order.
3. Confirm the same number appears in Recents with Persian digits.
4. Open grouped-call details and check the specific phone number.
5. Copy the number from Recents and confirm the clipboard contains ASCII digits.
6. Call back from Recents and confirm the original number is dialed.
7. Repeat with an English app locale and confirm Latin-digit display remains unchanged.

A stable release should be prepared only after the automated build and these device checks pass.
