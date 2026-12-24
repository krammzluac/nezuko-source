package t5;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import com.google.android.material.sidesheet.SideSheetBehavior;
import j.i3;

/* JADX INFO: loaded from: classes.dex */
public final class c extends y2.b {
    public static final Parcelable.Creator<c> CREATOR = new i3(10);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f8804u;

    public c(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f8804u = parcel.readInt();
    }

    @Override // y2.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeParcelable(this.f10743s, i9);
        parcel.writeInt(this.f8804u);
    }

    public c(AbsSavedState absSavedState, SideSheetBehavior sideSheetBehavior) {
        super(absSavedState);
        this.f8804u = sideSheetBehavior.f3423h;
    }
}
