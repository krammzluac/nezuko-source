package c5;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import j.i3;

/* JADX INFO: loaded from: classes.dex */
public final class c extends y2.b {
    public static final Parcelable.Creator<c> CREATOR = new i3(7);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f2716u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f2717v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f2718w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f2719x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f2720y;

    public c(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f2716u = parcel.readInt();
        this.f2717v = parcel.readInt();
        this.f2718w = parcel.readInt() == 1;
        this.f2719x = parcel.readInt() == 1;
        this.f2720y = parcel.readInt() == 1;
    }

    @Override // y2.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeParcelable(this.f10743s, i9);
        parcel.writeInt(this.f2716u);
        parcel.writeInt(this.f2717v);
        parcel.writeInt(this.f2718w ? 1 : 0);
        parcel.writeInt(this.f2719x ? 1 : 0);
        parcel.writeInt(this.f2720y ? 1 : 0);
    }

    public c(AbsSavedState absSavedState, BottomSheetBehavior bottomSheetBehavior) {
        super(absSavedState);
        this.f2716u = bottomSheetBehavior.L;
        this.f2717v = bottomSheetBehavior.f3285e;
        this.f2718w = bottomSheetBehavior.f3279b;
        this.f2719x = bottomSheetBehavior.I;
        this.f2720y = bottomSheetBehavior.J;
    }
}
