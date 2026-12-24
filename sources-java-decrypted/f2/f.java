package f2;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import j.i3;

/* JADX INFO: loaded from: classes.dex */
public final class f extends y2.b {
    public static final Parcelable.Creator<f> CREATOR = new i3(3);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public SparseArray f4351u;

    public f(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int i9 = parcel.readInt();
        int[] iArr = new int[i9];
        parcel.readIntArray(iArr);
        Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
        this.f4351u = new SparseArray(i9);
        for (int i10 = 0; i10 < i9; i10++) {
            this.f4351u.append(iArr[i10], parcelableArray[i10]);
        }
    }

    @Override // y2.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeParcelable(this.f10743s, i9);
        SparseArray sparseArray = this.f4351u;
        int size = sparseArray != null ? sparseArray.size() : 0;
        parcel.writeInt(size);
        int[] iArr = new int[size];
        Parcelable[] parcelableArr = new Parcelable[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = this.f4351u.keyAt(i10);
            parcelableArr[i10] = (Parcelable) this.f4351u.valueAt(i10);
        }
        parcel.writeIntArray(iArr);
        parcel.writeParcelableArray(parcelableArr, i9);
    }
}
