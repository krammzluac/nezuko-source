package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class n1 implements Parcelable {
    public static final Parcelable.Creator<n1> CREATOR = new androidx.activity.result.a(11);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1824s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1825t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int[] f1826u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1827v;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f1824s + ", mGapDir=" + this.f1825t + ", mHasUnwantedGapAfter=" + this.f1827v + ", mGapPerSpan=" + Arrays.toString(this.f1826u) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeInt(this.f1824s);
        parcel.writeInt(this.f1825t);
        parcel.writeInt(this.f1827v ? 1 : 0);
        int[] iArr = this.f1826u;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f1826u);
        }
    }
}
