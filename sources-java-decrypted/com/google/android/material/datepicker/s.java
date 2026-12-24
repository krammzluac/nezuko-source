package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.nezukosamp.game.R;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class s extends BaseAdapter {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f3373v = y.d(null).getMaximum(4);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f3374w = (y.d(null).getMaximum(7) + y.d(null).getMaximum(5)) - 1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final r f3375s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public d f3376t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final c f3377u;

    public s(r rVar, c cVar) {
        this.f3375s = rVar;
        this.f3377u = cVar;
        throw null;
    }

    public final int a() {
        int firstDayOfWeek = this.f3377u.f3329w;
        r rVar = this.f3375s;
        Calendar calendar = rVar.f3366s;
        int i9 = calendar.get(7);
        if (firstDayOfWeek <= 0) {
            firstDayOfWeek = calendar.getFirstDayOfWeek();
        }
        int i10 = i9 - firstDayOfWeek;
        return i10 < 0 ? i10 + rVar.f3369v : i10;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i9) {
        if (i9 < a() || i9 > c()) {
            return null;
        }
        int iA = (i9 - a()) + 1;
        Calendar calendarB = y.b(this.f3375s.f3366s);
        calendarB.set(5, iA);
        return Long.valueOf(calendarB.getTimeInMillis());
    }

    public final int c() {
        return (a() + this.f3375s.f3370w) - 1;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return f3374w;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i9) {
        return i9 / this.f3375s.f3369v;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005d  */
    @Override // android.widget.Adapter
    public final View getView(int i9, View view, ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        if (this.f3376t == null) {
            this.f3376t = new d(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int iA = i9 - a();
        if (iA >= 0) {
            r rVar = this.f3375s;
            if (iA >= rVar.f3370w) {
                textView.setVisibility(8);
                textView.setEnabled(false);
            } else {
                textView.setTag(rVar);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(iA + 1)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
        }
        Long item = getItem(i9);
        if (item != null) {
            item.longValue();
            if (textView != null) {
                textView.getContext();
                y.c().getTimeInMillis();
                throw null;
            }
        }
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
