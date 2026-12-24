package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class q0 implements Parcelable {
    public static final Parcelable.Creator<q0> CREATOR = new androidx.activity.result.a(8);
    public final boolean A;
    public final Bundle B;
    public final boolean C;
    public final int D;
    public Bundle E;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f1440s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final String f1441t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f1442u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f1443v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f1444w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final String f1445x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f1446y;
    public final boolean z;

    public q0(Parcel parcel) {
        this.f1440s = parcel.readString();
        this.f1441t = parcel.readString();
        this.f1442u = parcel.readInt() != 0;
        this.f1443v = parcel.readInt();
        this.f1444w = parcel.readInt();
        this.f1445x = parcel.readString();
        this.f1446y = parcel.readInt() != 0;
        this.z = parcel.readInt() != 0;
        this.A = parcel.readInt() != 0;
        this.B = parcel.readBundle();
        this.C = parcel.readInt() != 0;
        this.E = parcel.readBundle();
        this.D = parcel.readInt();
    }

    public final r a(d0 d0Var, ClassLoader classLoader) {
        r rVarA = d0Var.a(this.f1440s);
        Bundle bundle = this.B;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        rVarA.G(bundle);
        rVarA.f1463w = this.f1441t;
        rVarA.F = this.f1442u;
        rVarA.H = true;
        rVarA.O = this.f1443v;
        rVarA.P = this.f1444w;
        rVarA.Q = this.f1445x;
        rVarA.T = this.f1446y;
        rVarA.D = this.z;
        rVarA.S = this.A;
        rVarA.R = this.C;
        rVarA.f1452e0 = androidx.lifecycle.o.values()[this.D];
        Bundle bundle2 = this.E;
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        rVarA.f1460t = bundle2;
        return rVarA;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f1440s);
        sb.append(" (");
        sb.append(this.f1441t);
        sb.append(")}:");
        if (this.f1442u) {
            sb.append(" fromLayout");
        }
        int i9 = this.f1444w;
        if (i9 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i9));
        }
        String str = this.f1445x;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.f1446y) {
            sb.append(" retainInstance");
        }
        if (this.z) {
            sb.append(" removing");
        }
        if (this.A) {
            sb.append(" detached");
        }
        if (this.C) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeString(this.f1440s);
        parcel.writeString(this.f1441t);
        parcel.writeInt(this.f1442u ? 1 : 0);
        parcel.writeInt(this.f1443v);
        parcel.writeInt(this.f1444w);
        parcel.writeString(this.f1445x);
        parcel.writeInt(this.f1446y ? 1 : 0);
        parcel.writeInt(this.z ? 1 : 0);
        parcel.writeInt(this.A ? 1 : 0);
        parcel.writeBundle(this.B);
        parcel.writeInt(this.C ? 1 : 0);
        parcel.writeBundle(this.E);
        parcel.writeInt(this.D);
    }

    public q0(r rVar) {
        this.f1440s = rVar.getClass().getName();
        this.f1441t = rVar.f1463w;
        this.f1442u = rVar.F;
        this.f1443v = rVar.O;
        this.f1444w = rVar.P;
        this.f1445x = rVar.Q;
        this.f1446y = rVar.T;
        this.z = rVar.D;
        this.A = rVar.S;
        this.B = rVar.f1464x;
        this.C = rVar.R;
        this.D = rVar.f1452e0.ordinal();
    }
}
