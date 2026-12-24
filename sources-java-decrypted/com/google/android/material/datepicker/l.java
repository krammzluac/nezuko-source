package com.google.android.material.datepicker;

import android.os.Build;
import android.text.format.DateUtils;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r0;
import androidx.recyclerview.widget.v0;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class l extends v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f3347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialButton f3348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f3349c;

    public l(m mVar, v vVar, MaterialButton materialButton) {
        this.f3349c = mVar;
        this.f3347a = vVar;
        this.f3348b = materialButton;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void a(RecyclerView recyclerView, int i9) {
        if (i9 == 0) {
            recyclerView.announceForAccessibility(this.f3348b.getText());
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final void b(RecyclerView recyclerView, int i9, int i10) {
        int iH0;
        m mVar = this.f3349c;
        if (i9 < 0) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) mVar.f3357t0.getLayoutManager();
            View viewJ0 = linearLayoutManager.J0(0, linearLayoutManager.v(), false);
            iH0 = viewJ0 == null ? -1 : r0.F(viewJ0);
        } else {
            iH0 = ((LinearLayoutManager) mVar.f3357t0.getLayoutManager()).H0();
        }
        v vVar = this.f3347a;
        Calendar calendarB = y.b(vVar.f3382s.f3325s.f3366s);
        calendarB.add(2, iH0);
        mVar.f3353p0 = new r(calendarB);
        Calendar calendarB2 = y.b(vVar.f3382s.f3325s.f3366s);
        calendarB2.add(2, iH0);
        calendarB2.set(5, 1);
        Calendar calendarB3 = y.b(calendarB2);
        calendarB3.get(2);
        calendarB3.get(1);
        calendarB3.getMaximum(7);
        calendarB3.getActualMaximum(5);
        calendarB3.getTimeInMillis();
        long timeInMillis = calendarB3.getTimeInMillis();
        this.f3348b.setText(Build.VERSION.SDK_INT >= 24 ? y.a("yMMMM", Locale.getDefault()).format(new Date(timeInMillis)) : DateUtils.formatDateTime(null, timeInMillis, 8228));
    }
}
