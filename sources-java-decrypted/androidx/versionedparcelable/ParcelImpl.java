package androidx.versionedparcelable;

import a4.b;
import a4.c;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.a;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new a(14);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final c f1985s;

    public ParcelImpl(Parcel parcel) {
        this.f1985s = new b(parcel).g();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        new b(parcel).i(this.f1985s);
    }
}
