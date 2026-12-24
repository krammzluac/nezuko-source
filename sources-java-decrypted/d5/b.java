package d5;

import android.os.Parcel;
import android.os.Parcelable;
import j.i3;

/* JADX INFO: loaded from: classes.dex */
public final class b extends y2.b {
    public static final Parcelable.Creator<b> CREATOR = new i3(8);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3988u;

    public b(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        if (classLoader == null) {
            b.class.getClassLoader();
        }
        this.f3988u = parcel.readInt() == 1;
    }

    @Override // y2.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeParcelable(this.f10743s, i9);
        parcel.writeInt(this.f3988u ? 1 : 0);
    }
}
