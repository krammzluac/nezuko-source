package m4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class g extends n4.a {
    public static final Parcelable.Creator<g> CREATOR = new androidx.activity.result.a(20);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f6417s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f6418t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f6419u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f6420v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f6421w;

    public g(int i9, int i10, int i11, boolean z, boolean z8) {
        this.f6417s = i9;
        this.f6418t = z;
        this.f6419u = z8;
        this.f6420v = i10;
        this.f6421w = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iQ = i8.l.Q(parcel, 20293);
        i8.l.U(parcel, 1, 4);
        parcel.writeInt(this.f6417s);
        i8.l.U(parcel, 2, 4);
        parcel.writeInt(this.f6418t ? 1 : 0);
        i8.l.U(parcel, 3, 4);
        parcel.writeInt(this.f6419u ? 1 : 0);
        i8.l.U(parcel, 4, 4);
        parcel.writeInt(this.f6420v);
        i8.l.U(parcel, 5, 4);
        parcel.writeInt(this.f6421w);
        i8.l.T(parcel, iQ);
    }
}
