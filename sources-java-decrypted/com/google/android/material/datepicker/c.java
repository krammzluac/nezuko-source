package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new w4.j(7);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final r f3325s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final r f3326t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final b f3327u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final r f3328v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f3329w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f3330x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f3331y;

    public c(r rVar, r rVar2, b bVar, r rVar3, int i9) {
        Objects.requireNonNull(rVar, "start cannot be null");
        Objects.requireNonNull(rVar2, "end cannot be null");
        Objects.requireNonNull(bVar, "validator cannot be null");
        this.f3325s = rVar;
        this.f3326t = rVar2;
        this.f3328v = rVar3;
        this.f3329w = i9;
        this.f3327u = bVar;
        if (rVar3 != null && rVar.f3366s.compareTo(rVar3.f3366s) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (rVar3 != null && rVar3.f3366s.compareTo(rVar2.f3366s) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i9 < 0 || i9 > y.d(null).getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f3331y = rVar.d(rVar2) + 1;
        this.f3330x = (rVar2.f3368u - rVar.f3368u) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f3325s.equals(cVar.f3325s) && this.f3326t.equals(cVar.f3326t) && q2.b.a(this.f3328v, cVar.f3328v) && this.f3329w == cVar.f3329w && this.f3327u.equals(cVar.f3327u);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3325s, this.f3326t, this.f3328v, Integer.valueOf(this.f3329w), this.f3327u});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeParcelable(this.f3325s, 0);
        parcel.writeParcelable(this.f3326t, 0);
        parcel.writeParcelable(this.f3328v, 0);
        parcel.writeParcelable(this.f3327u, 0);
        parcel.writeInt(this.f3329w);
    }
}
