package com.google.android.material.datepicker;

import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.g0;
import androidx.recyclerview.widget.h1;
import androidx.recyclerview.widget.s0;
import com.nezukosamp.game.R;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class v extends g0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final c f3382s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final y3.z f3383t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f3384u;

    public v(ContextThemeWrapper contextThemeWrapper, c cVar, y3.z zVar) {
        r rVar = cVar.f3325s;
        r rVar2 = cVar.f3328v;
        if (rVar.f3366s.compareTo(rVar2.f3366s) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (rVar2.f3366s.compareTo(cVar.f3326t.f3366s) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        int i9 = s.f3373v;
        int i10 = m.f3350y0;
        this.f3384u = (contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * i9) + (p.N(contextThemeWrapper, android.R.attr.windowFullscreen) ? contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) : 0);
        this.f3382s = cVar;
        this.f3383t = zVar;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.g0
    public final int getItemCount() {
        return this.f3382s.f3331y;
    }

    @Override // androidx.recyclerview.widget.g0
    public final long getItemId(int i9) {
        Calendar calendarB = y.b(this.f3382s.f3325s.f3366s);
        calendarB.add(2, i9);
        return new r(calendarB).f3366s.getTimeInMillis();
    }

    @Override // androidx.recyclerview.widget.g0
    public final void onBindViewHolder(h1 h1Var, int i9) {
        u uVar = (u) h1Var;
        c cVar = this.f3382s;
        Calendar calendarB = y.b(cVar.f3325s.f3366s);
        calendarB.add(2, i9);
        r rVar = new r(calendarB);
        uVar.f3380a.setText(rVar.c());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) uVar.f3381b.findViewById(R.id.month_grid);
        if (materialCalendarGridView.a() == null || !rVar.equals(materialCalendarGridView.a().f3375s)) {
            new s(rVar, cVar);
            throw null;
        }
        materialCalendarGridView.invalidate();
        materialCalendarGridView.a().getClass();
        throw null;
    }

    @Override // androidx.recyclerview.widget.g0
    public final h1 onCreateViewHolder(ViewGroup viewGroup, int i9) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!p.N(viewGroup.getContext(), android.R.attr.windowFullscreen)) {
            return new u(linearLayout, false);
        }
        linearLayout.setLayoutParams(new s0(-1, this.f3384u));
        return new u(linearLayout, true);
    }
}
