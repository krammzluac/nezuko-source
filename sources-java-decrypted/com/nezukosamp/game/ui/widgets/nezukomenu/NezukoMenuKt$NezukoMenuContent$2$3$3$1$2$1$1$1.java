package com.nezukosamp.game.ui.widgets.nezukomenu;

import c0.j1;
import i7.c;
import j7.i;
import v4.d;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
public final class NezukoMenuKt$NezukoMenuContent$2$3$3$1$2$1$1$1 extends i implements c {
    final /* synthetic */ j1 $selectedSidebarTab$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NezukoMenuKt$NezukoMenuContent$2$3$3$1$2$1$1$1(j1 j1Var) {
        super(1);
        this.$selectedSidebarTab$delegate = j1Var;
    }

    @Override // i7.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((NezukoSidebarTab) obj);
        return l.f10897a;
    }

    public final void invoke(NezukoSidebarTab nezukoSidebarTab) {
        d.m(nezukoSidebarTab, "it");
        NezukoMenuKt.NezukoMenuContent$lambda$2(this.$selectedSidebarTab$delegate, nezukoSidebarTab);
    }
}
