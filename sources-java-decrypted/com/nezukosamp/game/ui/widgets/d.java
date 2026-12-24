package com.nezukosamp.game.ui.widgets;

import com.nezukosamp.game.ui.widgets.adapter.DialogAdapter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements DialogAdapter.OnClickListener, DialogAdapter.OnDoubleClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Dialog f3524a;

    public /* synthetic */ d(Dialog dialog) {
        this.f3524a = dialog;
    }

    @Override // com.nezukosamp.game.ui.widgets.adapter.DialogAdapter.OnClickListener
    public final void onClick(int i9, String str) {
        this.f3524a.lambda$show$4(i9, str);
    }

    @Override // com.nezukosamp.game.ui.widgets.adapter.DialogAdapter.OnDoubleClickListener
    public final void onDoubleClick() {
        this.f3524a.lambda$show$5();
    }
}
