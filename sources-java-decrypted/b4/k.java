package b4;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class k extends a {
    public static final Parcelable.Creator<k> CREATOR = new androidx.activity.result.a(17);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final SparseArray f2333u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final SparseArray f2334v;

    public k(Parcel parcel) {
        super(parcel);
        int i9 = parcel.readInt();
        this.f2333u = new SparseArray(i9);
        for (int i10 = 0; i10 < i9; i10++) {
            this.f2333u.put(parcel.readInt(), Float.valueOf(parcel.readFloat()));
        }
        this.f2334v = new SparseArray(parcel.readInt());
        for (int i11 = 0; i11 < i9; i11++) {
            this.f2334v.put(parcel.readInt(), Float.valueOf(parcel.readFloat()));
        }
    }

    public final float a(int i9) {
        return ((Float) this.f2333u.get(i9, Float.valueOf(0.0f))).floatValue();
    }

    @Override // b4.a, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // b4.a, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        super.writeToParcel(parcel, i9);
        SparseArray sparseArray = this.f2333u;
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i10 = 0; i10 < size; i10++) {
            parcel.writeInt(sparseArray.keyAt(i10));
            parcel.writeFloat(((Float) sparseArray.valueAt(i10)).floatValue());
        }
        SparseArray sparseArray2 = this.f2334v;
        int size2 = sparseArray2.size();
        parcel.writeInt(size2);
        for (int i11 = 0; i11 < size2; i11++) {
            parcel.writeInt(sparseArray2.keyAt(i11));
            parcel.writeFloat(((Float) sparseArray2.valueAt(i11)).floatValue());
        }
    }
}
