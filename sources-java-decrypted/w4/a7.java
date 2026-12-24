package w4;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class a7 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f9688s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ u7 f9689t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ y6 f9690u;

    public /* synthetic */ a7(y6 y6Var, u7 u7Var, int i9) {
        this.f9688s = i9;
        this.f9689t = u7Var;
        this.f9690u = y6Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i9 = this.f9688s;
        y6 y6Var = this.f9690u;
        u7 u7Var = this.f9689t;
        switch (i9) {
            case 0:
                i4 i4Var = y6Var.f10375d;
                if (i4Var != null) {
                    try {
                        q4.a.v(u7Var);
                        i4Var.r(u7Var);
                    } catch (RemoteException e9) {
                        y6Var.e().f10082f.c(e9, "Failed to reset data on the service: remote exception");
                    }
                    y6Var.J();
                } else {
                    y6Var.e().f10082f.d("Failed to reset data on the service: not connected to service");
                }
                break;
            case 1:
                i4 i4Var2 = y6Var.f10375d;
                if (i4Var2 == null) {
                    y6Var.e().f10082f.d("Discarding data. Failed to send app launch");
                } else {
                    try {
                        q4.a.v(u7Var);
                        i4Var2.k(u7Var);
                        y6Var.q().B();
                        y6Var.B(i4Var2, null, u7Var);
                        y6Var.J();
                    } catch (RemoteException e10) {
                        y6Var.e().f10082f.c(e10, "Failed to send app launch to the service");
                        return;
                    }
                }
                break;
            case 2:
                i4 i4Var3 = y6Var.f10375d;
                if (i4Var3 == null) {
                    y6Var.e().f10082f.d("Failed to send measurementEnabled to service");
                } else {
                    try {
                        q4.a.v(u7Var);
                        i4Var3.s(u7Var);
                        y6Var.J();
                    } catch (RemoteException e11) {
                        y6Var.e().f10082f.c(e11, "Failed to send measurementEnabled to the service");
                        return;
                    }
                }
                break;
            default:
                i4 i4Var4 = y6Var.f10375d;
                if (i4Var4 == null) {
                    y6Var.e().f10082f.d("Failed to send consent settings to service");
                } else {
                    try {
                        q4.a.v(u7Var);
                        i4Var4.g(u7Var);
                        y6Var.J();
                    } catch (RemoteException e12) {
                        y6Var.e().f10082f.c(e12, "Failed to send consent settings to the service");
                    }
                }
                break;
        }
    }
}
