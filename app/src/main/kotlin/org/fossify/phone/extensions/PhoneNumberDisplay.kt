package org.fossify.phone.extensions

import java.util.Locale

/**
 * Converts ASCII digits to Persian digits for presentation in Persian UI only.
 * Keep the original phone number unchanged for dialing, matching, and storage.
 */
fun String.toPersianDigitsIfNeeded(locale: Locale = Locale.getDefault()): String {
    if (locale.language != "fa") return this

    return buildString(length) {
        this@toPersianDigitsIfNeeded.forEach { character ->
            append(
                if (character in '0'..'9') {
                    ('۰'.code + (character.code - '0'.code)).toChar()
                } else {
                    character
                }
            )
        }
    }
}
