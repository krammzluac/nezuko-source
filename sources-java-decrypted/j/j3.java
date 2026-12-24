package j;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class j3 extends y2.b {
    public static final Parcelable.Creator<j3> CREATOR = new i3(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f5378u;

    public j3(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f5378u = ((Boolean) parcel.readValue(null)).booleanValue();
    }

    public final String toString() {
        return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f5378u + "}";
    }

    @Override // y2.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeParcelable(this.f10743s, i9);
        parcel.writeValue(Boolean.valueOf(this.f5378u));
    }
}
