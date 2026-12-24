package w3;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class k extends View.BaseSavedState {
    public static final Parcelable.Creator<k> CREATOR = new androidx.activity.result.a(13);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f9672s;

    public k(Parcel parcel) {
        super(parcel);
        this.f9672s = parcel.readByte() != 0;
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        super.writeToParcel(parcel, i9);
        parcel.writeByte(this.f9672s ? (byte) 1 : (byte) 0);
    }

    public k(Parcelable parcelable, boolean z) {
        super(parcelable);
        this.f9672s = z;
    }
}
