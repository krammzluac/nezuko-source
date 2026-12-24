package s4;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class l extends u4.a {
    public final r4.a A(r4.b bVar, String str, int i9) {
        Parcel parcelV = v();
        u4.c.c(parcelV, bVar);
        parcelV.writeString(str);
        parcelV.writeInt(i9);
        Parcel parcelU = u(parcelV, 4);
        r4.a aVarU = r4.b.u(parcelU.readStrongBinder());
        parcelU.recycle();
        return aVarU;
    }

    public final r4.a B(r4.b bVar, String str, boolean z, long j5) {
        Parcel parcelV = v();
        u4.c.c(parcelV, bVar);
        parcelV.writeString(str);
        parcelV.writeInt(z ? 1 : 0);
        parcelV.writeLong(j5);
        Parcel parcelU = u(parcelV, 7);
        r4.a aVarU = r4.b.u(parcelU.readStrongBinder());
        parcelU.recycle();
        return aVarU;
    }

    public final r4.a y(r4.b bVar, String str, int i9) {
        Parcel parcelV = v();
        u4.c.c(parcelV, bVar);
        parcelV.writeString(str);
        parcelV.writeInt(i9);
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
        Parcel parcelU = u(parcelV, 8);
        r4.a aVarU = r4.b.u(parcelU.readStrongBinder());
        parcelU.recycle();
        return aVarU;
    }
}
