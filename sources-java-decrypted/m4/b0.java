package m4;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class b0 extends u4.b implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f6382a = 0;

    @Override // u4.b
    public final boolean t(int i9, Parcel parcel, Parcel parcel2) {
        if (i9 == 1) {
            r4.a aVarA = ((k4.j) this).a();
            parcel2.writeNoException();
            u4.c.c(parcel2, aVarA);
        } else {
            if (i9 != 2) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeInt(((k4.j) this).f6094b);
        }
        return true;
    }
}
