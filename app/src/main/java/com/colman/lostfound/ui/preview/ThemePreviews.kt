package com.colman.lostfound.ui.preview

import android.content.res.Configuration
import androidx.compose.ui.tooling.preview.Preview

@Preview(name = "Light", showBackground = true)
@Preview(
    name = "Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL,
)
@Preview(name = "Hebrew", showBackground = true, locale = "he")
@Preview(name = "Font 200%", showBackground = true, fontScale = 2f)
@Preview(name = "Small phone", showBackground = true, widthDp = 320)
@Preview(
    name = "Tablet",
    showBackground = true,
    device = "spec:width=1280dp,height=800dp,dpi=240",
)
annotation class ThemePreviews
