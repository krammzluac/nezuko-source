// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import androidx.compose.runtime.MutableState;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import recovered.v4.DiDalamnyaXLong;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final class NezukoMenuKt$NezukoMenuContent$1$1 extends i implements e {
    final /* synthetic */ j1 $activeDraggingSlider$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NezukoMenuKt$NezukoMenuContent$1$1(j1 j1Var) {
        super(2);
        this.$activeDraggingSlider$delegate = j1Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((String) obj, ((Boolean) obj2).booleanValue());
        return l.f10897a;
    }

    public final void invoke(String str, boolean z) {
        androidx.appcompat.app.AppCompatDialog(str, "label");
        j1 j1Var = this.$activeDraggingSlider$delegate;
        if (!z) {
            str = null;
        }
        NezukoMenuKt.NezukoMenuContent$lambda$5(j1Var, str);
    }
}
