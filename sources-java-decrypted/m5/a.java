package m5;

import android.os.Parcel;
import android.os.Parcelable;
import j.i3;

/* JADX INFO: loaded from: classes.dex */
public final class a extends y2.b {
    public static final Parcelable.Creator<a> CREATOR = new i3(9);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f6469u;

    public a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f6469u = parcel.readInt() == 1;
    }

    @Override // y2.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeParcelable(this.f10743s, i9);
        parcel.writeInt(this.f6469u ? 1 : 0);
    }
}
