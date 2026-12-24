package k4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import m4.a0;
import m4.b0;

/* JADX INFO: loaded from: classes.dex */
public final class q extends n4.a {
    public static final Parcelable.Creator<q> CREATOR = new androidx.activity.result.a(28);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f6114s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final j f6115t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f6116u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f6117v;

    public q(String str, IBinder iBinder, boolean z, boolean z8) {
        this.f6114s = str;
        k kVar = null;
        if (iBinder != null) {
            try {
                int i9 = b0.f6382a;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
                r4.a aVarA = (iInterfaceQueryLocalInterface instanceof m4.j ? (m4.j) iInterfaceQueryLocalInterface : new a0(iBinder, "com.google.android.gms.common.internal.ICertData", 0)).a();
                byte[] bArr = aVarA == null ? null : (byte[]) r4.b.v(aVarA);
                if (bArr != null) {
                    kVar = new k(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e9) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e9);
            }
        }
        this.f6115t = kVar;
        this.f6116u = z;
        this.f6117v = z8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iQ = i8.l.Q(parcel, 20293);
        i8.l.M(parcel, 1, this.f6114s);
        j jVar = this.f6115t;
        if (jVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            jVar = null;
        }
        i8.l.K(parcel, 2, jVar);
        i8.l.U(parcel, 3, 4);
        parcel.writeInt(this.f6116u ? 1 : 0);
        i8.l.U(parcel, 4, 4);
        parcel.writeInt(this.f6117v ? 1 : 0);
        i8.l.T(parcel, iQ);
    }
}
