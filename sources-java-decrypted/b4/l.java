package b4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class l extends a {
    public static final Parcelable.Creator<l> CREATOR = new androidx.activity.result.a(18);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f2335u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f2336v;

    public l(Parcel parcel) {
        super(parcel);
        this.f2335u = parcel.readInt();
        this.f2336v = parcel.readInt();
    }

    @Override // b4.a, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // b4.a, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        super.writeToParcel(parcel, i9);
        parcel.writeInt(this.f2335u);
        parcel.writeInt(this.f2336v);
    }
}
