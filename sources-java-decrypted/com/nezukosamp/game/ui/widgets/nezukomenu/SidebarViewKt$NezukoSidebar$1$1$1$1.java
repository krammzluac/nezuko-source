package com.nezukosamp.game.ui.widgets.nezukomenu;

import i7.c;
import j7.i;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
public final class SidebarViewKt$NezukoSidebar$1$1$1$1 extends i implements i7.a {
    final /* synthetic */ c $onTabSelected;
    final /* synthetic */ NezukoSidebarTab $tab;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SidebarViewKt$NezukoSidebar$1$1$1$1(c cVar, NezukoSidebarTab nezukoSidebarTab) {
        super(0);
        this.$onTabSelected = cVar;
        this.$tab = nezukoSidebarTab;
    }

    @Override // i7.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m52invoke();
        return l.f10897a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m52invoke() {
        this.$onTabSelected.invoke(this.$tab);
    }
}
