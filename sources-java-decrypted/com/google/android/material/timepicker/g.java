package com.google.android.material.timepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Parcelable {
    public static final Parcelable.Creator<g> CREATOR = new w4.j(10);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f3497s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f3498t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f3499u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f3500v;

    public g(Parcel parcel) {
        int i9 = parcel.readInt();
        int i10 = parcel.readInt();
        int i11 = parcel.readInt();
        int i12 = parcel.readInt();
        this.f3498t = i9;
        this.f3499u = i10;
        this.f3500v = i11;
        this.f3497s = i12;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f3498t == gVar.f3498t && this.f3499u == gVar.f3499u && this.f3497s == gVar.f3497s && this.f3500v == gVar.f3500v;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3497s), Integer.valueOf(this.f3498t), Integer.valueOf(this.f3499u), Integer.valueOf(this.f3500v)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeInt(this.f3498t);
        parcel.writeInt(this.f3499u);
        parcel.writeInt(this.f3500v);
        parcel.writeInt(this.f3497s);
    }
}
