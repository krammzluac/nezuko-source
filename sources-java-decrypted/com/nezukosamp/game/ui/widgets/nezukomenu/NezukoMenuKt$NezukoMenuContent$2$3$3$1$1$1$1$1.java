package com.nezukosamp.game.ui.widgets.nezukomenu;

import i7.c;
import j7.i;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
public final class NezukoMenuKt$NezukoMenuContent$2$3$3$1$1$1$1$1 extends i implements i7.a {
    final /* synthetic */ c $onSave;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NezukoMenuKt$NezukoMenuContent$2$3$3$1$1$1$1$1(c cVar) {
        super(0);
        this.$onSave = cVar;
    }

    @Override // i7.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m51invoke();
        return l.f10897a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m51invoke() {
        this.$onSave.invoke(new NezukoSettingsState(0, false, false, false, false, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 4095, null));
    }
}
