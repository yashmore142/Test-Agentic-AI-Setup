package com.example.testagenticaisteup.core.ui

import com.example.testagenticaisteup.core.common.result.DataError
import com.google.common.truth.Truth.assertThat
import org.junit.Test

class DataErrorUiTextTest {

    private val allErrors: List<DataError> = DataError.Network.entries + DataError.Local.entries

    @Test
    fun `given every DataError when asUiText then returns StringResource with a valid id`() {
        allErrors.forEach { error ->
            val text = error.asUiText()
            assertThat(text).isInstanceOf(UiText.StringResource::class.java)
            assertThat((text as UiText.StringResource).id).isNotEqualTo(0)
        }
    }

    @Test
    fun `given specific errors when asUiText then each maps to its own message`() {
        val specific = allErrors - DataError.Network.UNKNOWN - DataError.Local.UNKNOWN
        val ids = specific.map { (it.asUiText() as UiText.StringResource).id }
        assertThat(ids).containsNoDuplicates()
    }

    @Test
    fun `given known mappings when asUiText then uses expected resources`() {
        assertThat(DataError.Network.NO_INTERNET.asUiText())
            .isEqualTo(UiText.StringResource(R.string.error_no_internet))
        assertThat(DataError.Local.DISK_FULL.asUiText())
            .isEqualTo(UiText.StringResource(R.string.error_disk_full))
        assertThat(DataError.Network.UNKNOWN.asUiText())
            .isEqualTo(DataError.Local.UNKNOWN.asUiText())
    }

    @Test
    fun `given equal args when comparing StringResource then equal and same hashCode`() {
        val a = UiText.StringResource(R.string.error_unknown, arrayOf("x", 1))
        val b = UiText.StringResource(R.string.error_unknown, arrayOf("x", 1))
        assertThat(a).isEqualTo(b)
        assertThat(a.hashCode()).isEqualTo(b.hashCode())
        assertThat(a).isNotEqualTo(UiText.StringResource(R.string.error_unknown, arrayOf("y")))
    }
}
