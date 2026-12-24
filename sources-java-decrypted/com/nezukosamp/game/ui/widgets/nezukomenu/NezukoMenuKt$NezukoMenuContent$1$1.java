package com.nezukosamp.game.ui.widgets.nezukomenu;

import c0.j1;
import i7.e;
import j7.i;
import v4.d;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
public final class NezukoMenuKt$NezukoMenuContent$1$1 extends i implements e {
    final /* synthetic */ j1 $activeDraggingSlider$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NezukoMenuKt$NezukoMenuContent$1$1(j1 j1Var) {
        super(2);
        this.$activeDraggingSlider$delegate = j1Var;
    }

    @Override // i7.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((String) obj, ((Boolean) obj2).booleanValue());
        return l.f10897a;
    }

    public final void invoke(String str, boolean z) {
        d.m(str, "label");
        j1 j1Var = this.$activeDraggingSlider$delegate;
        if (!z) {
            str = null;
        }
        NezukoMenuKt.NezukoMenuContent$lambda$5(j1Var, str);
    }
}
