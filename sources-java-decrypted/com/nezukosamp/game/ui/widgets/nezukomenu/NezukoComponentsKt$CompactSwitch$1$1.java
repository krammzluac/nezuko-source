package com.nezukosamp.game.ui.widgets.nezukomenu;

import i7.c;
import j7.i;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
public final class NezukoComponentsKt$CompactSwitch$1$1 extends i implements i7.a {
    final /* synthetic */ boolean $checked;
    final /* synthetic */ c $onCheckedChange;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NezukoComponentsKt$CompactSwitch$1$1(c cVar, boolean z) {
        super(0);
        this.$onCheckedChange = cVar;
        this.$checked = z;
    }

    @Override // i7.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m40invoke();
        return l.f10897a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m40invoke() {
        this.$onCheckedChange.invoke(Boolean.valueOf(!this.$checked));
    }
}
