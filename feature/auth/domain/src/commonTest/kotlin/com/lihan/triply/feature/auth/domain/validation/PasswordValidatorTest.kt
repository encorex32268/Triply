package com.lihan.triply.feature.auth.domain.validation

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class PasswordValidatorTest {
    private val validator = PasswordValidator()

    @Test
    fun `8 characters fails min length even when all character classes are present`() {
        val state = validator.validate("Abcd1234")
        assertFalse(state.hasMinLength)
        assertTrue(state.hasUppercase)
        assertTrue(state.hasLowercase)
        assertTrue(state.hasDigit)
        assertFalse(state.isValid)
    }

    @Test
    fun `9 characters with upper lower and digit is valid`() {
        val state = validator.validate("Triply202")
        assertEquals(
            PasswordValidationState(
                hasMinLength = true,
                hasUppercase = true,
                hasLowercase = true,
                hasDigit = true,
            ),
            state,
        )
        assertTrue(state.isValid)
    }

    @Test
    fun `missing uppercase lowercase or digit fails respective rule`() {
        assertFalse(validator.validate("triply2026").hasUppercase)
        assertFalse(validator.validate("TRIPLY2026").hasLowercase)
        assertFalse(validator.validate("TriplyPass").hasDigit)
    }

    @Test
    fun `empty or whitespace only password fails all rules`() {
        val state = validator.validate("         ")
        assertTrue(state.hasMinLength)
        assertFalse(state.hasUppercase)
        assertFalse(state.hasLowercase)
        assertFalse(state.hasDigit)
        assertFalse(state.isValid)
    }
}
