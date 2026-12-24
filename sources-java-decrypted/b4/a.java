package b4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new androidx.activity.result.a(15);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f2314s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f2315t;

    public a(Parcel parcel) {
        this.f2314s = parcel.readLong();
        this.f2315t = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i9) {
        parcel.writeLong(this.f2314s);
        parcel.writeInt(this.f2315t);
    }
}
