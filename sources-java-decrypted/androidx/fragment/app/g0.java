package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class g0 implements Parcelable {
    public static final Parcelable.Creator<g0> CREATOR = new androidx.activity.result.a(6);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f1357s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1358t;

    public g0(int i9, String str) {
        this.f1357s = str;
        this.f1358t = i9;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeString(this.f1357s);
        parcel.writeInt(this.f1358t);
    }
}
