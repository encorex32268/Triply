package com.lihan.triply.feature.auth.domain.validation

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class EmailValidatorTest {
    private val validator = EmailValidator()

    @Test
    fun `valid emails pass including trimmed whitespace`() {
        listOf(
            "traveler@triply.app",
            "  traveler+tag@sub.example.com  ",
            "user_1.name-2@domain.co",
        ).forEach { email ->
            assertTrue(validator.isValid(email), "Expected valid email: '$email'")
        }
    }

    @Test
    fun `malformed or empty or emoji emails are rejected`() {
        listOf(
            "",
            "   ",
            "no-at-sign",
            "@no-local.com",
            "user@",
            "user@domain",
            "user@domain.c",
            "user name@domain.com",
            "user@@domain.com",
            "😀@domain.com",
        ).forEach { email ->
            assertFalse(validator.isValid(email), "Expected invalid email: '$email'")
        }
    }
}
