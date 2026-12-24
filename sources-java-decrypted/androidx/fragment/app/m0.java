package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class m0 implements Parcelable {
    public static final Parcelable.Creator<m0> CREATOR = new androidx.activity.result.a(7);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ArrayList f1410s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ArrayList f1411t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public b[] f1412u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f1413v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f1414w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ArrayList f1415x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ArrayList f1416y;
    public ArrayList z;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeStringList(this.f1410s);
        parcel.writeStringList(this.f1411t);
        parcel.writeTypedArray(this.f1412u, i9);
        parcel.writeInt(this.f1413v);
        parcel.writeString(this.f1414w);
        parcel.writeStringList(this.f1415x);
        parcel.writeTypedList(this.f1416y);
        parcel.writeTypedList(this.z);
    }
}
