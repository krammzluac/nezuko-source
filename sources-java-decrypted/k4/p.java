package k4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class p extends n4.a {
    public static final Parcelable.Creator<p> CREATOR = new androidx.activity.result.a(27);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f6110s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final String f6111t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f6112u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f6113v;

    public p(int i9, int i10, String str, boolean z) {
        this.f6110s = z;
        this.f6111t = str;
        this.f6112u = s4.h.z0(i9) - 1;
        this.f6113v = s4.h.t0(i10) - 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iQ = i8.l.Q(parcel, 20293);
        i8.l.U(parcel, 1, 4);
        parcel.writeInt(this.f6110s ? 1 : 0);
        i8.l.M(parcel, 2, this.f6111t);
        i8.l.U(parcel, 3, 4);
        parcel.writeInt(this.f6112u);
        i8.l.U(parcel, 4, 4);
        parcel.writeInt(this.f6113v);
        i8.l.T(parcel, iQ);
    }
}
