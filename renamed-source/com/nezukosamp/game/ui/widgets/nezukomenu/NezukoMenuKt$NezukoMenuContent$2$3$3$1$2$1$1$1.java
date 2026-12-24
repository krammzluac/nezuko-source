// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import androidx.compose.runtime.MutableState;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import recovered.v4.DiDalamnyaXLong;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final class NezukoMenuKt$NezukoMenuContent$2$3$3$1$2$1$1$1 extends i implements c {
    final /* synthetic */ j1 $selectedSidebarTab$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NezukoMenuKt$NezukoMenuContent$2$3$3$1$2$1$1$1(j1 j1Var) {
        super(1);
        this.$selectedSidebarTab$delegate = j1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((NezukoSidebarTab) obj);
        return l.f10897a;
    }

    public final void invoke(NezukoSidebarTab nezukoSidebarTab) {
        androidx.appcompat.app.AppCompatDialog(nezukoSidebarTab, "it");
        NezukoMenuKt.NezukoMenuContent$lambda$2(this.$selectedSidebarTab$delegate, nezukoSidebarTab);
    }
}
