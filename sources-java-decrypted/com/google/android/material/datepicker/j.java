package com.google.android.material.datepicker;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d0;
import androidx.recyclerview.widget.e1;

/* JADX INFO: loaded from: classes.dex */
public final class j extends LinearLayoutManager {
    public final /* synthetic */ int E;
    public final /* synthetic */ m F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(m mVar, int i9, int i10) {
        super(i9);
        this.F = mVar;
        this.E = i10;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r0
    public final void u0(RecyclerView recyclerView, int i9) {
        d0 d0Var = new d0(this, recyclerView.getContext(), 2);
        d0Var.f1679a = i9;
        v0(d0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void x0(e1 e1Var, int[] iArr) {
        int i9 = this.E;
        m mVar = this.F;
        if (i9 == 0) {
            iArr[0] = mVar.f3357t0.getWidth();
            iArr[1] = mVar.f3357t0.getWidth();
        } else {
            iArr[0] = mVar.f3357t0.getHeight();
            iArr[1] = mVar.f3357t0.getHeight();
        }
    }
}
