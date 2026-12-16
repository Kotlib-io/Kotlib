package io.github.kotlib.ui.theme


import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import org.jetbrains.compose.resources.Font

import kotlib.shared.generated.resources.Res
import kotlib.shared.generated.resources.*

@Composable
internal fun rememberInterFontFamily(): FontFamily {
    val fonts = listOf(
        Font(Res.font.inter_thin, FontWeight.Thin),
        Font(Res.font.inter_extra_light, FontWeight.ExtraLight),
        Font(Res.font.inter_light, FontWeight.Light),
        Font(Res.font.inter_regular, FontWeight.Normal),
        Font(Res.font.inter_medium, FontWeight.Medium),
        Font(Res.font.inter_semi_bold, FontWeight.SemiBold),
        Font(Res.font.inter_bold, FontWeight.Bold),
        Font(Res.font.inter_extra_bold, FontWeight.ExtraBold),
        Font(Res.font.inter_black, FontWeight.Black),

        Font(
            Res.font.inter_thin_italic,
            FontWeight.Thin,
            FontStyle.Italic
        ),
        Font(
            Res.font.inter_extra_light_italic,
            FontWeight.ExtraLight,
            FontStyle.Italic
        ),
        Font(
            Res.font.inter_light_italic,
            FontWeight.Light,
            FontStyle.Italic
        ),
        Font(
            Res.font.inter_italic,
            FontWeight.Normal,
            FontStyle.Italic
        ),
        Font(
            Res.font.inter_medium_italic,
            FontWeight.Medium,
            FontStyle.Italic
        ),
        Font(
            Res.font.inter_semi_bold_italic,
            FontWeight.SemiBold,
            FontStyle.Italic
        ),
        Font(
            Res.font.inter_bold_italic,
            FontWeight.Bold,
            FontStyle.Italic
        ),
        Font(
            Res.font.inter_extra_bold_italic,
            FontWeight.ExtraBold,
            FontStyle.Italic
        ),
        Font(
            Res.font.inter_black_italic,
            FontWeight.Black,
            FontStyle.Italic
        )
    )

    return remember(fonts) {
        FontFamily(fonts)
    }
}

@Composable
internal fun rememberVazirmatnFontFamily(): FontFamily {
    val fonts = listOf(
        Font(Res.font.vazirmatn_thin, FontWeight.Thin),
        Font(Res.font.vazirmatn_extra_light, FontWeight.ExtraLight),
        Font(Res.font.vazirmatn_light, FontWeight.Light),
        Font(Res.font.vazirmatn_regular, FontWeight.Normal),
        Font(Res.font.vazirmatn_medium, FontWeight.Medium),
        Font(Res.font.vazirmatn_semi_bold, FontWeight.SemiBold),
        Font(Res.font.vazirmatn_bold, FontWeight.Bold),
        Font(Res.font.vazirmatn_extra_bold, FontWeight.ExtraBold),
        Font(Res.font.vazirmatn_black, FontWeight.Black)
    )

    return remember(fonts) {
        FontFamily(fonts)
    }
}

@Composable
internal fun rememberJetBrainsMonoFontFamily(): FontFamily {
    val fonts = listOf(
        Font(Res.font.jet_brains_mono_thin, FontWeight.Thin),
        Font(Res.font.jet_brains_mono_extra_light, FontWeight.ExtraLight),
        Font(Res.font.jet_brains_mono_light, FontWeight.Light),
        Font(Res.font.jet_brains_mono_regular, FontWeight.Normal),
        Font(Res.font.jet_brains_mono_medium, FontWeight.Medium),
        Font(Res.font.jet_brains_mono_semi_bold, FontWeight.SemiBold),
        Font(Res.font.jet_brains_mono_bold, FontWeight.Bold),
        Font(Res.font.jet_brains_mono_extra_bold, FontWeight.ExtraBold),

        Font(
            Res.font.jet_brains_mono_thin_italic,
            FontWeight.Thin,
            FontStyle.Italic
        ),
        Font(
            Res.font.jet_brains_mono_extra_light_italic,
            FontWeight.ExtraLight,
            FontStyle.Italic
        ),
        Font(
            Res.font.jet_brains_mono_light_italic,
            FontWeight.Light,
            FontStyle.Italic
        ),
        Font(
            Res.font.jet_brains_mono_italic,
            FontWeight.Normal,
            FontStyle.Italic
        ),
        Font(
            Res.font.jet_brains_mono_medium_italic,
            FontWeight.Medium,
            FontStyle.Italic
        ),
        Font(
            Res.font.jet_brains_mono_semi_bold_italic,
            FontWeight.SemiBold,
            FontStyle.Italic
        ),
        Font(
            Res.font.jet_brains_mono_bold_italic,
            FontWeight.Bold,
            FontStyle.Italic
        ),
        Font(
            Res.font.jet_brains_mono_extra_bold_italic,
            FontWeight.ExtraBold,
            FontStyle.Italic
        )
    )

    return remember(fonts) {
        FontFamily(fonts)
    }
}