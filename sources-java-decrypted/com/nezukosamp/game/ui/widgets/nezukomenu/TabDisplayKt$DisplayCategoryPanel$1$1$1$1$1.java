package com.nezukosamp.game.ui.widgets.nezukomenu;

import c0.j1;
import j7.i;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
public final class TabDisplayKt$DisplayCategoryPanel$1$1$1$1$1 extends i implements i7.a {
    final /* synthetic */ j1 $selectedSubTab$delegate;
    final /* synthetic */ DisplaySubTab $subTab;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabDisplayKt$DisplayCategoryPanel$1$1$1$1$1(DisplaySubTab displaySubTab, j1 j1Var) {
        super(0);
        this.$subTab = displaySubTab;
        this.$selectedSubTab$delegate = j1Var;
    }

    @Override // i7.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m53invoke();
        return l.f10897a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m53invoke() {
        TabDisplayKt.DisplayCategoryPanel$lambda$2(this.$selectedSubTab$delegate, this.$subTab);
    }
}
