package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o1 implements Parcelable {
    public static final Parcelable.Creator<o1> CREATOR = new androidx.activity.result.a(12);
    public boolean A;
    public boolean B;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1831s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1832t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1833u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int[] f1834v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f1835w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int[] f1836x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public List f1837y;
    public boolean z;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeInt(this.f1831s);
        parcel.writeInt(this.f1832t);
        parcel.writeInt(this.f1833u);
        if (this.f1833u > 0) {
            parcel.writeIntArray(this.f1834v);
        }
        parcel.writeInt(this.f1835w);
        if (this.f1835w > 0) {
            parcel.writeIntArray(this.f1836x);
        }
        parcel.writeInt(this.z ? 1 : 0);
        parcel.writeInt(this.A ? 1 : 0);
        parcel.writeInt(this.B ? 1 : 0);
        parcel.writeList(this.f1837y);
    }
}
