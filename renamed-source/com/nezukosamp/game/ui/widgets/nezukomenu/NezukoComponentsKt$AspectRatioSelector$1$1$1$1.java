// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final class NezukoComponentsKt$AspectRatioSelector$1$1$1$1 extends i implements kotlin.jvm.functions.Function0 {
    final /* synthetic */ int $index;
    final /* synthetic */ c $onSelect;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NezukoComponentsKt$AspectRatioSelector$1$1$1$1(c cVar, int i9) {
        super(0);
        this.$onSelect = cVar;
        this.$index = i9;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m39invoke();
        return l.f10897a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m39invoke() {
        this.$onSelect.invoke(Integer.valueOf(this.$index));
    }
}
