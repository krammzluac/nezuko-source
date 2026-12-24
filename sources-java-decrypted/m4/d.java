package m4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class d extends n4.a {
    public static final Parcelable.Creator<d> CREATOR = new androidx.activity.result.a(22);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final g f6404s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f6405t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f6406u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int[] f6407v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f6408w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int[] f6409x;

    public d(g gVar, boolean z, boolean z8, int[] iArr, int i9, int[] iArr2) {
        this.f6404s = gVar;
        this.f6405t = z;
        this.f6406u = z8;
        this.f6407v = iArr;
        this.f6408w = i9;
        this.f6409x = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iQ = i8.l.Q(parcel, 20293);
        i8.l.L(parcel, 1, this.f6404s, i9);
        i8.l.U(parcel, 2, 4);
        parcel.writeInt(this.f6405t ? 1 : 0);
        i8.l.U(parcel, 3, 4);
        parcel.writeInt(this.f6406u ? 1 : 0);
        int[] iArr = this.f6407v;
        if (iArr != null) {
            int iQ2 = i8.l.Q(parcel, 4);
            parcel.writeIntArray(iArr);
            i8.l.T(parcel, iQ2);
        }
        i8.l.U(parcel, 5, 4);
        parcel.writeInt(this.f6408w);
        int[] iArr2 = this.f6409x;
        if (iArr2 != null) {
            int iQ3 = i8.l.Q(parcel, 6);
            parcel.writeIntArray(iArr2);
            i8.l.T(parcel, iQ3);
        }
        i8.l.T(parcel, iQ);
    }
}
