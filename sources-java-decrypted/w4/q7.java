package w4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class q7 extends n4.a {
    public static final Parcelable.Creator<q7> CREATOR = new j(3);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f10113s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f10114t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f10115u;

    public q7(int i9, long j5, String str) {
        this.f10113s = str;
        this.f10114t = j5;
        this.f10115u = i9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iQ = i8.l.Q(parcel, 20293);
        i8.l.M(parcel, 1, this.f10113s);
        i8.l.U(parcel, 2, 8);
        parcel.writeLong(this.f10114t);
        i8.l.U(parcel, 3, 4);
        parcel.writeInt(this.f10115u);
        i8.l.T(parcel, iQ);
    }
}
