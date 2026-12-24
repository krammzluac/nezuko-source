package com.google.android.material.datepicker;

import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r0;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f3342s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ m f3343t;

    public h(m mVar, int i9) {
        this.f3343t = mVar;
        this.f3342s = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.f3343t.f3357t0;
        if (recyclerView.N) {
            return;
        }
        r0 r0Var = recyclerView.E;
        if (r0Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            r0Var.u0(recyclerView, this.f3342s);
        }
    }
}
