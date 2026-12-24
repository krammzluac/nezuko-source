// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import recovered.v4.DiDalamnyaXLong;
import androidx.compose.ui.graphics.vector.ImageVector;

/* JADX INFO: loaded from: classes.dex */
public enum DisplaySubTab {
    GENERAL("General", recovered.a6.OkHttpHeadersComposeText.y()),
    CHAT("Chat Window", d.I()),
    VOICE("Voice Chat", recovered.q4.KBComposeRuntimeAndroidX.R());

    private final e icon;
    private final String title;

    DisplaySubTab(String str, e eVar) {
        this.title = str;
        this.icon = eVar;
    }

    public final e getIcon() {
        return this.icon;
    }

    public final String getTitle() {
        return this.title;
    }
}
