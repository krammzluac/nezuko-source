package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.r0;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class g implements View.OnClickListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f3339s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ v f3340t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ m f3341u;

    public /* synthetic */ g(m mVar, v vVar, int i9) {
        this.f3339s = i9;
        this.f3341u = mVar;
        this.f3340t = vVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i9 = this.f3339s;
        v vVar = this.f3340t;
        m mVar = this.f3341u;
        switch (i9) {
            case 0:
                int iH0 = ((LinearLayoutManager) mVar.f3357t0.getLayoutManager()).H0() - 1;
                if (iH0 >= 0) {
                    Calendar calendarB = y.b(vVar.f3382s.f3325s.f3366s);
                    calendarB.add(2, iH0);
                    mVar.I(new r(calendarB));
                }
                break;
            default:
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) mVar.f3357t0.getLayoutManager();
                View viewJ0 = linearLayoutManager.J0(0, linearLayoutManager.v(), false);
                int iF = (viewJ0 == null ? -1 : r0.F(viewJ0)) + 1;
                if (iF < mVar.f3357t0.getAdapter().getItemCount()) {
                    Calendar calendarB2 = y.b(vVar.f3382s.f3325s.f3366s);
                    calendarB2.add(2, iF);
                    mVar.I(new r(calendarB2));
                }
                break;
        }
    }
}
