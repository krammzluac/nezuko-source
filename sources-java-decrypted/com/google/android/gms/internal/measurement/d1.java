package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class d1 extends n4.a {
    public static final Parcelable.Creator<d1> CREATOR = new c1();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f2788s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f2789t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f2790u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f2791v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f2792w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final String f2793x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Bundle f2794y;
    public final String z;

    public d1(long j5, long j9, boolean z, String str, String str2, String str3, Bundle bundle, String str4) {
        this.f2788s = j5;
        this.f2789t = j9;
        this.f2790u = z;
        this.f2791v = str;
        this.f2792w = str2;
        this.f2793x = str3;
        this.f2794y = bundle;
        this.z = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iQ = i8.l.Q(parcel, 20293);
        i8.l.U(parcel, 1, 8);
        parcel.writeLong(this.f2788s);
        i8.l.U(parcel, 2, 8);
        parcel.writeLong(this.f2789t);
        i8.l.U(parcel, 3, 4);
        parcel.writeInt(this.f2790u ? 1 : 0);
        i8.l.M(parcel, 4, this.f2791v);
        i8.l.M(parcel, 5, this.f2792w);
        i8.l.M(parcel, 6, this.f2793x);
        i8.l.J(parcel, 7, this.f2794y);
        i8.l.M(parcel, 8, this.z);
        i8.l.T(parcel, iQ);
    }
}
