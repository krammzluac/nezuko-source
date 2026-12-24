// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final class NezukoComponentsKt$CompactSwitch$1$1 extends i implements kotlin.jvm.functions.Function0 {
    final /* synthetic */ boolean $checked;
    final /* synthetic */ c $onCheckedChange;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NezukoComponentsKt$CompactSwitch$1$1(c cVar, boolean z) {
        super(0);
        this.$onCheckedChange = cVar;
        this.$checked = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m40invoke();
        return l.f10897a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m40invoke() {
        this.$onCheckedChange.invoke(Boolean.valueOf(!this.$checked));
    }
}
