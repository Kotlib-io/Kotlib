package io.github.kotlib.ui.theme


import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Immutable
data class ExtendedTypography(
    val codeLarge: TextStyle,
    val codeMedium: TextStyle,
    val codeSmall: TextStyle
)

internal val LocalExtendedTypography =
    staticCompositionLocalOf<ExtendedTypography> {
        error("ExtendedTypography is not provided")
    }

@Composable
internal fun rememberExtendedTypography(): ExtendedTypography {

    val monoFontFamily = rememberJetBrainsMonoFontFamily()

    return remember(monoFontFamily) {

        val baseStyle = TextStyle(
            fontFamily = monoFontFamily,
            fontWeight = FontWeight.Normal,
            letterSpacing = 0.sp
        )

        ExtendedTypography(
            codeLarge = baseStyle.copy(
                fontSize = 16.sp,
                lineHeight = 24.sp
            ),
            codeMedium = baseStyle.copy(
                fontSize = 14.sp,
                lineHeight = 20.sp
            ),
            codeSmall = baseStyle.copy(
                fontSize = 12.sp,
                lineHeight = 18.sp
            )
        )
    }
}

object AppTextStyles {

    val extended: ExtendedTypography
        @Composable
        @ReadOnlyComposable
        get() = LocalExtendedTypography.current
}