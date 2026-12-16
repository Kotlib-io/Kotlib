package io.github.kotlib.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.sp

enum class TypographyLanguage {
    English,
    Persian
}

internal fun createTypography(
    fontFamily: FontFamily,
    language: TypographyLanguage
): Typography {

    val defaults = Typography()

    fun TextStyle.withAppFont(): TextStyle = copy(
        fontFamily = fontFamily,
        letterSpacing = when (language) {
            TypographyLanguage.English -> letterSpacing
            TypographyLanguage.Persian -> 0.sp
        }
    )

    return defaults.copy(
        displayLarge = defaults.displayLarge.withAppFont(),
        displayMedium = defaults.displayMedium.withAppFont(),
        displaySmall = defaults.displaySmall.withAppFont(),

        headlineLarge = defaults.headlineLarge.withAppFont(),
        headlineMedium = defaults.headlineMedium.withAppFont(),
        headlineSmall = defaults.headlineSmall.withAppFont(),

        titleLarge = defaults.titleLarge.withAppFont(),
        titleMedium = defaults.titleMedium.withAppFont(),
        titleSmall = defaults.titleSmall.withAppFont(),

        bodyLarge = defaults.bodyLarge.withAppFont(),
        bodyMedium = defaults.bodyMedium.withAppFont(),
        bodySmall = defaults.bodySmall.withAppFont(),

        labelLarge = defaults.labelLarge.withAppFont(),
        labelMedium = defaults.labelMedium.withAppFont(),
        labelSmall = defaults.labelSmall.withAppFont()
    )
}

@Composable
internal fun rememberAppTypography(
    language: TypographyLanguage
): Typography {

    val fontFamily = when (language) {
        TypographyLanguage.English -> rememberInterFontFamily()
        TypographyLanguage.Persian -> rememberVazirmatnFontFamily()
    }

    return remember(fontFamily, language) {
        createTypography(
            fontFamily = fontFamily,
            language = language
        )
    }
}