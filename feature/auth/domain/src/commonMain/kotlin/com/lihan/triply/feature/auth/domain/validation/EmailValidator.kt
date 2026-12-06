package com.lihan.triply.feature.auth.domain.validation

class EmailValidator {
    fun isValid(email: String): Boolean {
        val trimmed = email.trim()
        if (trimmed.isEmpty() || trimmed.any { it.isWhitespace() }) return false
        return EMAIL_REGEX.matches(trimmed)
    }

    private companion object {
        val EMAIL_REGEX = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
    }
}
