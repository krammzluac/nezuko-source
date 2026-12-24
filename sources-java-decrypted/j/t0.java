package j;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class t0 extends View.BaseSavedState {
    public static final Parcelable.Creator<t0> CREATOR = new androidx.activity.result.a(2);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f5499s;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        super.writeToParcel(parcel, i9);
        parcel.writeByte(this.f5499s ? (byte) 1 : (byte) 0);
    }
}
