package v5;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j.i3;

/* JADX INFO: loaded from: classes.dex */
public final class z extends y2.b {
    public static final Parcelable.Creator<z> CREATOR = new i3(11);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public CharSequence f9256u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f9257v;

    public z(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f9256u = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f9257v = parcel.readInt() == 1;
    }

    public final String toString() {
        return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f9256u) + "}";
    }

    @Override // y2.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeParcelable(this.f10743s, i9);
        TextUtils.writeToParcel(this.f9256u, parcel, i9);
        parcel.writeInt(this.f9257v ? 1 : 0);
    }
}
