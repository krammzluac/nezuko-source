package m4;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: loaded from: classes.dex */
public final class e extends n4.a {
    public static final Parcelable.Creator<e> CREATOR = new androidx.activity.result.a(23);
    public static final Scope[] G = new Scope[0];
    public static final k4.c[] H = new k4.c[0];
    public k4.c[] A;
    public k4.c[] B;
    public final boolean C;
    public final int D;
    public final boolean E;
    public final String F;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f6410s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f6411t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f6412u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f6413v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final IBinder f6414w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Scope[] f6415x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Bundle f6416y;
    public final Account z;

    public e(int i9, int i10, int i11, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, k4.c[] cVarArr, k4.c[] cVarArr2, boolean z, int i12, boolean z8, String str2) {
        Account account2;
        Scope[] scopeArr2 = scopeArr == null ? G : scopeArr;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        k4.c[] cVarArr3 = H;
        k4.c[] cVarArr4 = cVarArr == null ? cVarArr3 : cVarArr;
        cVarArr3 = cVarArr2 != null ? cVarArr2 : cVarArr3;
        this.f6410s = i9;
        this.f6411t = i10;
        this.f6412u = i11;
        if ("com.google.android.gms".equals(str)) {
            this.f6413v = "com.google.android.gms";
        } else {
            this.f6413v = str;
        }
        if (i9 < 2) {
            account2 = null;
            if (iBinder != null) {
                int i13 = a.f6381a;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                IInterface zVar = iInterfaceQueryLocalInterface instanceof f ? (f) iInterfaceQueryLocalInterface : new z(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 0);
                if (zVar != null) {
                    long jClearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        try {
                            z zVar2 = (z) zVar;
                            Parcel parcelU = zVar2.u(zVar2.v(), 2);
                            Account account3 = (Account) u4.c.a(parcelU, Account.CREATOR);
                            parcelU.recycle();
                            Binder.restoreCallingIdentity(jClearCallingIdentity);
                            account2 = account3;
                        } catch (RemoteException unused) {
                            Log.w("AccountAccessor", "Remote account accessor probably died");
                            Binder.restoreCallingIdentity(jClearCallingIdentity);
                        }
                    } catch (Throwable th) {
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        throw th;
                    }
                }
            }
        } else {
            this.f6414w = iBinder;
            account2 = account;
        }
        this.z = account2;
        this.f6415x = scopeArr2;
        this.f6416y = bundle2;
        this.A = cVarArr4;
        this.B = cVarArr3;
        this.C = z;
        this.D = i12;
        this.E = z8;
        this.F = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        androidx.activity.result.a.a(this, parcel, i9);
    }
}
