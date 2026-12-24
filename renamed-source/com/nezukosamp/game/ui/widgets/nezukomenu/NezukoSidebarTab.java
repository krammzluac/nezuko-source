// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial;
import recovererecovered.d.AndroidxAppcompatAppAlertDialog8.DatabindingParcelZipOkHttp;
import androidx.compose.ui.graphics.vector.ImageVector;

/* JADX INFO: loaded from: classes.dex */
public enum NezukoSidebarTab {
    DISPLAY("Display", d.B()),
    CONTROL("Control", l.m());

    private final e icon;
    private final String title;

    NezukoSidebarTab(String str, e eVar) {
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
