package s4;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class m extends u4.a {
    public final r4.a y(r4.b bVar, String str, int i9, r4.b bVar2) {
        Parcel parcelV = v();
        u4.c.c(parcelV, bVar);
        parcelV.writeString(str);
        parcelV.writeInt(i9);
        u4.c.c(parcelV, bVar2);
        Parcel parcelU = u(parcelV, 2);
        r4.a aVarU = r4.b.u(parcelU.readStrongBinder());
        parcelU.recycle();
        return aVarU;
    }

    public final r4.a z(r4.b bVar, String str, int i9, r4.b bVar2) {
        Parcel parcelV = v();
        u4.c.c(parcelV, bVar);
        parcelV.writeString(str);
        parcelV.writeInt(i9);
        u4.c.c(parcelV, bVar2);
        Parcel parcelU = u(parcelV, 3);
        r4.a aVarU = r4.b.u(parcelU.readStrongBinder());
        parcelU.recycle();
        return aVarU;
    }
}
