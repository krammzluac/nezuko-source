package com.google.android.material.datepicker;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.nezukosamp.game.R;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class f extends BaseAdapter {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f3335v;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Calendar f3336s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f3337t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f3338u;

    static {
        f3335v = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public f() {
        Calendar calendarD = y.d(null);
        this.f3336s = calendarD;
        this.f3337t = calendarD.getMaximum(7);
        this.f3338u = calendarD.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f3337t;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i9) {
        int i10 = this.f3337t;
        if (i9 >= i10) {
            return null;
        }
        int i11 = i9 + this.f3338u;
        if (i11 > i10) {
            i11 -= i10;
        }
        return Integer.valueOf(i11);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i9) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public final View getView(int i9, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        int i10 = i9 + this.f3338u;
        int i11 = this.f3337t;
        if (i10 > i11) {
            i10 -= i11;
        }
        Calendar calendar = this.f3336s;
        calendar.set(7, i10);
        textView.setText(calendar.getDisplayName(7, f3335v, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R.string.mtrl_picker_day_of_week_column_header), calendar.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public f(int i9) {
        Calendar calendarD = y.d(null);
        this.f3336s = calendarD;
        this.f3337t = calendarD.getMaximum(7);
        this.f3338u = i9;
    }
}
