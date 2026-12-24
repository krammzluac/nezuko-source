package w4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class w extends n4.a {
    public static final Parcelable.Creator<w> CREATOR = new j(2);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f10253s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final u f10254t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f10255u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final long f10256v;

    public w(String str, u uVar, String str2, long j5) {
        this.f10253s = str;
        this.f10254t = uVar;
        this.f10255u = str2;
        this.f10256v = j5;
    }

    public final String toString() {
        return "origin=" + this.f10255u + ",name=" + this.f10253s + ",params=" + String.valueOf(this.f10254t);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iQ = i8.l.Q(parcel, 20293);
        i8.l.M(parcel, 2, this.f10253s);
        i8.l.L(parcel, 3, this.f10254t, i9);
        i8.l.M(parcel, 4, this.f10255u);
        i8.l.U(parcel, 5, 8);
        parcel.writeLong(this.f10256v);
        i8.l.T(parcel, iQ);
    }

    public w(w wVar, long j5) {
        q4.a.v(wVar);
        this.f10253s = wVar.f10253s;
        this.f10254t = wVar.f10254t;
        this.f10255u = wVar.f10255u;
        this.f10256v = j5;
    }
}
