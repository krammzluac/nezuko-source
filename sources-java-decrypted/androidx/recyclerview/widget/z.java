package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class z implements Parcelable {
    public static final Parcelable.Creator<z> CREATOR = new androidx.activity.result.a(10);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1968s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1969t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1970u;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeInt(this.f1968s);
        parcel.writeInt(this.f1969t);
        parcel.writeInt(this.f1970u ? 1 : 0);
    }
}
