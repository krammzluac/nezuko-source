package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import i8.l;
import n4.a;

/* JADX INFO: loaded from: classes.dex */
public final class Scope extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new androidx.activity.result.a(19);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f2749s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final String f2750t;

    public Scope(int i9, String str) {
        q4.a.s("scopeUri must not be null or empty", str);
        this.f2749s = i9;
        this.f2750t = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f2750t.equals(((Scope) obj).f2750t);
    }

    public final int hashCode() {
        return this.f2750t.hashCode();
    }

    public final String toString() {
        return this.f2750t;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iQ = l.Q(parcel, 20293);
        l.U(parcel, 1, 4);
        parcel.writeInt(this.f2749s);
        l.M(parcel, 2, this.f2750t);
        l.T(parcel, iQ);
    }
}
