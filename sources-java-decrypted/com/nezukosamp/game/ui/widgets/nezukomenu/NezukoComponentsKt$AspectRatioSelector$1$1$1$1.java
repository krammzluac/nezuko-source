package com.nezukosamp.game.ui.widgets.nezukomenu;

import i7.c;
import j7.i;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
public final class NezukoComponentsKt$AspectRatioSelector$1$1$1$1 extends i implements i7.a {
    final /* synthetic */ int $index;
    final /* synthetic */ c $onSelect;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NezukoComponentsKt$AspectRatioSelector$1$1$1$1(c cVar, int i9) {
        super(0);
        this.$onSelect = cVar;
        this.$index = i9;
    }

    @Override // i7.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m39invoke();
        return l.f10897a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m39invoke() {
        this.$onSelect.invoke(Integer.valueOf(this.$index));
    }
}
