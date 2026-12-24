// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import androidx.compose.runtime.MutableState;
import kotlin.jvm.internal.Lambda;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final class TabDisplayKt$DisplayCategoryPanel$1$1$1$1$1 extends i implements kotlin.jvm.functions.Function0 {
    final /* synthetic */ j1 $selectedSubTab$delegate;
    final /* synthetic */ DisplaySubTab $subTab;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabDisplayKt$DisplayCategoryPanel$1$1$1$1$1(DisplaySubTab displaySubTab, j1 j1Var) {
        super(0);
        this.$subTab = displaySubTab;
        this.$selectedSubTab$delegate = j1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m53invoke();
        return l.f10897a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m53invoke() {
        TabDisplayKt.DisplayCategoryPanel$lambda$2(this.$selectedSubTab$delegate, this.$subTab);
    }
}
