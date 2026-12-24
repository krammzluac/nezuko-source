package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;
import j.i3;

/* JADX INFO: loaded from: classes.dex */
public final class b1 extends y2.b {
    public static final Parcelable.Creator<b1> CREATOR = new i3(5);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Parcelable f1703u;

    public b1(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f1703u = parcel.readParcelable(classLoader == null ? r0.class.getClassLoader() : classLoader);
    }

    @Override // y2.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeParcelable(this.f10743s, i9);
        parcel.writeParcelable(this.f1703u, 0);
    }
}
