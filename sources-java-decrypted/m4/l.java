package m4;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class l extends u4.a implements n {
    public final boolean y() {
        Parcel parcelU = u(v(), 7);
        int i9 = u4.c.f8974a;
        boolean z = parcelU.readInt() != 0;
        parcelU.recycle();
        return z;
    }
}
