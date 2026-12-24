package w4;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class k extends n4.a {
    public static final Parcelable.Creator<k> CREATOR = new j(0);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Bundle f9934s;

    public k(Bundle bundle) {
        this.f9934s = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iQ = i8.l.Q(parcel, 20293);
        i8.l.J(parcel, 1, this.f9934s);
        i8.l.T(parcel, iQ);
    }
}
