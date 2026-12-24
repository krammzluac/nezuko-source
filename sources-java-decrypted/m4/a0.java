package m4;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends u4.a implements j {
    @Override // m4.j
    public final r4.a a() {
        Parcel parcelU = u(v(), 1);
        r4.a aVarU = r4.b.u(parcelU.readStrongBinder());
        parcelU.recycle();
        return aVarU;
    }

    @Override // m4.j
    public final int h() {
        Parcel parcelU = u(v(), 2);
        int i9 = parcelU.readInt();
        parcelU.recycle();
        return i9;
    }
}
