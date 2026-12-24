package w4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class e extends n4.a {
    public static final Parcelable.Creator<e> CREATOR = new androidx.activity.result.a(29);
    public w A;
    public final long B;
    public final w C;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f9771s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f9772t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public d8 f9773u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f9774v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f9775w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f9776x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final w f9777y;
    public long z;

    public e(String str, String str2, d8 d8Var, long j5, boolean z, String str3, w wVar, long j9, w wVar2, long j10, w wVar3) {
        this.f9771s = str;
        this.f9772t = str2;
        this.f9773u = d8Var;
        this.f9774v = j5;
        this.f9775w = z;
        this.f9776x = str3;
        this.f9777y = wVar;
        this.z = j9;
        this.A = wVar2;
        this.B = j10;
        this.C = wVar3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iQ = i8.l.Q(parcel, 20293);
        i8.l.M(parcel, 2, this.f9771s);
        i8.l.M(parcel, 3, this.f9772t);
        i8.l.L(parcel, 4, this.f9773u, i9);
        long j5 = this.f9774v;
        i8.l.U(parcel, 5, 8);
        parcel.writeLong(j5);
        boolean z = this.f9775w;
        i8.l.U(parcel, 6, 4);
        parcel.writeInt(z ? 1 : 0);
        i8.l.M(parcel, 7, this.f9776x);
        i8.l.L(parcel, 8, this.f9777y, i9);
        long j9 = this.z;
        i8.l.U(parcel, 9, 8);
        parcel.writeLong(j9);
        i8.l.L(parcel, 10, this.A, i9);
        i8.l.U(parcel, 11, 8);
        parcel.writeLong(this.B);
        i8.l.L(parcel, 12, this.C, i9);
        i8.l.T(parcel, iQ);
    }

    public e(e eVar) {
        q4.a.v(eVar);
        this.f9771s = eVar.f9771s;
        this.f9772t = eVar.f9772t;
        this.f9773u = eVar.f9773u;
        this.f9774v = eVar.f9774v;
        this.f9775w = eVar.f9775w;
        this.f9776x = eVar.f9776x;
        this.f9777y = eVar.f9777y;
        this.z = eVar.z;
        this.A = eVar.A;
        this.B = eVar.B;
        this.C = eVar.C;
    }
}
