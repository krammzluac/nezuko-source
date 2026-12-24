package com.nezukosamp.game.ui.widgets.nezukomenu;

import i7.c;
import i7.e;
import j7.i;
import y6.l;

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

    @Override // i7.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Boolean) obj).booleanValue());
        return l.f10897a;
    }

    public final void invoke(boolean z) {
        this.$draggingChanged.invoke(this.$label, Boolean.valueOf(z));
        this.$onDragStateChange.invoke(Boolean.valueOf(z));
    }
}
