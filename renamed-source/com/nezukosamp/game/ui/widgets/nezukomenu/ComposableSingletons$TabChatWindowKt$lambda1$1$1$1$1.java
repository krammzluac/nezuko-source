// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import recovered.v4.DiDalamnyaXLong;
import kotlin.Unit;

/* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.ComposableSingletons$TabChatWindowKt$lambda-1$1$1$1$1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class ComposableSingletons$TabChatWindowKt$lambda1$1$1$1$1 extends i implements c {
    public static final ComposableSingletons$TabChatWindowKt$lambda1$1$1$1$1 INSTANCE = new ComposableSingletons$TabChatWindowKt$lambda1$1$1$1$1();

    public ComposableSingletons$TabChatWindowKt$lambda1$1$1$1$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((NezukoSettingsState) obj);
        return l.f10897a;
    }

    public final void invoke(NezukoSettingsState nezukoSettingsState) {
        androidx.appcompat.app.AppCompatDialog(nezukoSettingsState, "it");
    }
}
