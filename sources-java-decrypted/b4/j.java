package b4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class j extends a {
    public static final Parcelable.Creator<j> CREATOR = new androidx.activity.result.a(16);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f2331u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f2332v;

    public j(Parcel parcel) {
        super(parcel);
        this.f2331u = parcel.readInt();
        this.f2332v = parcel.readInt();
    }

    @Override // b4.a, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // b4.a, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        super.writeToParcel(parcel, i9);
        parcel.writeInt(this.f2331u);
        parcel.writeInt(this.f2332v);
    }
}
