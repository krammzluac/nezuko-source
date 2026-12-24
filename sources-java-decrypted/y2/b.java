package y2;

import android.os.Parcel;
import android.os.Parcelable;
import j.i3;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements Parcelable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Parcelable f10743s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f10742t = new a();
    public static final Parcelable.Creator<b> CREATOR = new i3(4);

    public b() {
        this.f10743s = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i9) {
        parcel.writeParcelable(this.f10743s, i9);
    }

    public b(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.f10743s = parcelable == null ? f10742t : parcelable;
    }

    public b(Parcelable parcelable) {
        if (parcelable == null) {
            throw new IllegalArgumentException("superState must not be null");
        }
        this.f10743s = parcelable == f10742t ? null : parcelable;
    }
}
