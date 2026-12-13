package io.github.kotlib

import android.os.Bundle
import android.view.animation.PathInterpolator
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowCompat

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        val splashScreen = installSplashScreen()

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        val insetsController = WindowCompat.getInsetsController(
            window,
            window.decorView
        )

        // آیکون‌های تیره برای پس‌زمینه روشن
        insetsController.isAppearanceLightStatusBars = true
        insetsController.isAppearanceLightNavigationBars = true

        splashScreen.setOnExitAnimationListener { provider ->

            provider.iconView.animate()
                .rotationBy(360f)
                .setDuration(750L)
                .setInterpolator(
                    PathInterpolator(0.4f, 0f, 0.2f, 1f)
                )
                .withEndAction {

                    provider.view.animate()
                        .alpha(0f)
                        .setDuration(220L)
                        .withEndAction {

                            provider.remove()

                            // تنظیم مجدد بعد از خروج اسپلش
                            insetsController
                                .isAppearanceLightStatusBars = true

                            insetsController
                                .isAppearanceLightNavigationBars = true
                        }
                        .start()
                }
                .start()
        }

        setContent {
            App()
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}