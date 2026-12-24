// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final class NezukoComponentsKt$PrecisionSliderItem$2$1$1 extends i implements c {
    final /* synthetic */ e $draggingChanged;
    final /* synthetic */ String $label;
    final /* synthetic */ c $onDragStateChange;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NezukoComponentsKt$PrecisionSliderItem$2$1$1(e eVar, String str, c cVar) {
        super(1);
        this.$draggingChanged = eVar;
        this.$label = str;
        this.$onDragStateChange = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Boolean) obj).booleanValue());
        return l.f10897a;
    }

    public final void invoke(boolean z) {
        this.$draggingChangerecovered.d.AndroidxAppcompatAppAlertDialognvoke(this.$label, Boolean.valueOf(z));
        this.$onDragStateChange.invoke(Boolean.valueOf(z));
    }
}
