package g5;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import w4.j;

/* JADX INFO: loaded from: classes.dex */
public final class a extends View.BaseSavedState {
    public static final Parcelable.Creator<a> CREATOR = new j(6);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4656s;

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("MaterialCheckBox.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" CheckedState=");
        int i9 = this.f4656s;
        if (i9 != 1) {
            str = i9 != 2 ? "unchecked" : "indeterminate";
        } else {
            str = "checked";
        }
        return a2.a.q(sb, str, "}");
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        super.writeToParcel(parcel, i9);
        parcel.writeValue(Integer.valueOf(this.f4656s));
    }
}
