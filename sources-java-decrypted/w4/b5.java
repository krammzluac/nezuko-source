package w4;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final class b5 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c5 f9701b;

    public b5(c5 c5Var, String str) {
        this.f9701b = c5Var;
        this.f9700a = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        c5 c5Var = this.f9701b;
        if (iBinder == null) {
            p4 p4Var = c5Var.f9718a.f10049i;
            o5.i(p4Var);
            p4Var.f10085i.d("Install Referrer connection returned with null binder");
            return;
        }
        try {
            int i9 = com.google.android.gms.internal.measurement.l0.f2998a;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            Object k0Var = iInterfaceQueryLocalInterface instanceof com.google.android.gms.internal.measurement.i0 ? (com.google.android.gms.internal.measurement.i0) iInterfaceQueryLocalInterface : new com.google.android.gms.internal.measurement.k0(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService", 1);
            if (k0Var == null) {
                p4 p4Var2 = c5Var.f9718a.f10049i;
                o5.i(p4Var2);
                p4Var2.f10085i.d("Install Referrer Service implementation was not found");
            } else {
                p4 p4Var3 = c5Var.f9718a.f10049i;
                o5.i(p4Var3);
                p4Var3.f10090n.d("Install Referrer Service connected");
                j5 j5Var = c5Var.f9718a.f10050j;
                o5.i(j5Var);
                j5Var.x(new o2.a(this, k0Var, this, 5));
            }
        } catch (RuntimeException e9) {
            p4 p4Var4 = c5Var.f9718a.f10049i;
            o5.i(p4Var4);
            p4Var4.f10085i.c(e9, "Exception occurred while calling Install Referrer API");
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        p4 p4Var = this.f9701b.f9718a.f10049i;
        o5.i(p4Var);
        p4Var.f10090n.d("Install Referrer Service disconnected");
    }
}
