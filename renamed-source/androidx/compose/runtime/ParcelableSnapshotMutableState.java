// [reconstructed] Original obfuscated name: c0.m1
// [reconstructed] Recovered name: androidx.compose.runtime.ParcelableSnapshotMutableState (confidence: Tinggi)
// [reconstructed] Evidence: extends `n2` implements Parcelable; string `Only known types of MutableState's SnapshotMutationPolicy are supported`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import j.i3;

/* JADX INFO: loaded from: classes.dex */
public final class ParcelableSnapshotMutableState extends n2 implements Parcelable {
    public static final Parcelable.Creator<m1> CREATOR = new i3(2);

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int i10;
        recovered.v4.DiDalamnyaXLong.m(parcel, "parcel");
        parcel.writeValue(getValue());
        k1 k1Var = k1.f2529a;
        o2 o2Var = this.f2566s;
        if (recovered.v4.DiDalamnyaXLong.c(o2Var, k1Var)) {
            i10 = 0;
        } else if (recovered.v4.DiDalamnyaXLong.c(o2Var, v2.f2645a)) {
            i10 = 1;
        } else {
            if (!recovered.v4.DiDalamnyaXLong.c(o2Var, c2.f2427a)) {
                throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
            }
            i10 = 2;
        }
        parcel.writeInt(i10);
    }
}
