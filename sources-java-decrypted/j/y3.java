package j;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class y3 extends y2.b {
    public static final Parcelable.Creator<y3> CREATOR = new i3(1);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5586u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f5587v;

    public y3(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f5586u = parcel.readInt();
        this.f5587v = parcel.readInt() != 0;
    }

    @Override // y2.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeParcelable(this.f10743s, i9);
        parcel.writeInt(this.f5586u);
        parcel.writeInt(this.f5587v ? 1 : 0);
    }
}
