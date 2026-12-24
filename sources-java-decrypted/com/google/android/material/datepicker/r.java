package com.google.android.material.datepicker;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateUtils;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Comparable, Parcelable {
    public static final Parcelable.Creator<r> CREATOR = new w4.j(9);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Calendar f3366s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f3367t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f3368u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f3369v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f3370w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final long f3371x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f3372y;

    public r(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarB = y.b(calendar);
        this.f3366s = calendarB;
        this.f3367t = calendarB.get(2);
        this.f3368u = calendarB.get(1);
        this.f3369v = calendarB.getMaximum(7);
        this.f3370w = calendarB.getActualMaximum(5);
        this.f3371x = calendarB.getTimeInMillis();
    }

    public static r a(int i9, int i10) {
        Calendar calendarD = y.d(null);
        calendarD.set(1, i9);
        calendarD.set(2, i10);
        return new r(calendarD);
    }

    public static r b(long j5) {
        Calendar calendarD = y.d(null);
        calendarD.setTimeInMillis(j5);
        return new r(calendarD);
    }

    public final String c() {
        if (this.f3372y == null) {
            long timeInMillis = this.f3366s.getTimeInMillis();
            this.f3372y = Build.VERSION.SDK_INT >= 24 ? y.a("yMMMM", Locale.getDefault()).format(new Date(timeInMillis)) : DateUtils.formatDateTime(null, timeInMillis, 8228);
        }
        return this.f3372y;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f3366s.compareTo(((r) obj).f3366s);
    }

    public final int d(r rVar) {
        if (!(this.f3366s instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (rVar.f3367t - this.f3367t) + ((rVar.f3368u - this.f3368u) * 12);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f3367t == rVar.f3367t && this.f3368u == rVar.f3368u;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3367t), Integer.valueOf(this.f3368u)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeInt(this.f3368u);
        parcel.writeInt(this.f3367t);
    }
}
