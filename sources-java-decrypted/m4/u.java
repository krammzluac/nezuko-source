package m4;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class u extends n4.a {
    public static final Parcelable.Creator<u> CREATOR = new androidx.activity.result.a(21);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Bundle f6443s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public k4.c[] f6444t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f6445u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public d f6446v;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iQ = i8.l.Q(parcel, 20293);
        i8.l.J(parcel, 1, this.f6443s);
        i8.l.N(parcel, 2, this.f6444t, i9);
        i8.l.U(parcel, 3, 4);
        parcel.writeInt(this.f6445u);
        i8.l.L(parcel, 4, this.f6446v, i9);
        i8.l.T(parcel, iQ);
    }
}
