package w4;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class u extends n4.a implements Iterable {
    public static final Parcelable.Creator<u> CREATOR = new j(1);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Bundle f10204s;

    public u(Bundle bundle) {
        this.f10204s = bundle;
    }

    public final Double b() {
        return Double.valueOf(this.f10204s.getDouble("value"));
    }

    public final Bundle d() {
        return new Bundle(this.f10204s);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new com.google.android.gms.internal.measurement.a8(this);
    }

    public final String toString() {
        return this.f10204s.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iQ = i8.l.Q(parcel, 20293);
        i8.l.J(parcel, 2, d());
        i8.l.T(parcel, iQ);
    }
}
