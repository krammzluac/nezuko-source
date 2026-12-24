package k4;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class o extends n4.a {
    public static final Parcelable.Creator<o> CREATOR = new androidx.activity.result.a(26);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f6104s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f6105t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f6106u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Context f6107v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f6108w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f6109x;

    public o(String str, boolean z, boolean z8, IBinder iBinder, boolean z9, boolean z10) {
        this.f6104s = str;
        this.f6105t = z;
        this.f6106u = z8;
        this.f6107v = (Context) r4.b.v(r4.b.u(iBinder));
        this.f6108w = z9;
        this.f6109x = z10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iQ = i8.l.Q(parcel, 20293);
        i8.l.M(parcel, 1, this.f6104s);
        i8.l.U(parcel, 2, 4);
        parcel.writeInt(this.f6105t ? 1 : 0);
        i8.l.U(parcel, 3, 4);
        parcel.writeInt(this.f6106u ? 1 : 0);
        i8.l.K(parcel, 4, new r4.b(this.f6107v));
        i8.l.U(parcel, 5, 4);
        parcel.writeInt(this.f6108w ? 1 : 0);
        i8.l.U(parcel, 6, 4);
        parcel.writeInt(this.f6109x ? 1 : 0);
        i8.l.T(parcel, iQ);
    }
}
