package w4;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class f7 implements ServiceConnection, m4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f9831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile n4 f9832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y6 f9833c;

    public f7(y6 y6Var) {
        this.f9833c = y6Var;
    }

    public final void a(k4.b bVar) {
        int i9;
        q4.a.p("MeasurementServiceConnection.onConnectionFailed");
        p4 p4Var = ((o5) this.f9833c.f7062a).f10049i;
        if (p4Var == null || !p4Var.f10264b) {
            p4Var = null;
        }
        if (p4Var != null) {
            p4Var.f10085i.c(bVar, "Service connection failed");
        }
        synchronized (this) {
            i9 = 0;
            this.f9831a = false;
            this.f9832b = null;
        }
        this.f9833c.f().x(new g7(this, i9));
    }

    public final void b(Intent intent) {
        this.f9833c.o();
        Context contextB = this.f9833c.b();
        o4.a aVarA = o4.a.a();
        synchronized (this) {
            try {
                if (this.f9831a) {
                    this.f9833c.e().f10090n.d("Connection attempt already in progress");
                    return;
                }
                this.f9833c.e().f10090n.d("Using local app measurement service");
                this.f9831a = true;
                aVarA.c(contextB, contextB.getClass().getName(), intent, this.f9833c.f10374c, 129, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        q4.a.p("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            int i9 = 0;
            if (iBinder == null) {
                this.f9831a = false;
                this.f9833c.e().f10082f.d("Service connected with null binder");
                return;
            }
            i4 j4Var = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    j4Var = iInterfaceQueryLocalInterface instanceof i4 ? (i4) iInterfaceQueryLocalInterface : new j4(iBinder);
                    this.f9833c.e().f10090n.d("Bound to IMeasurementService interface");
                } else {
                    this.f9833c.e().f10082f.c(interfaceDescriptor, "Got binder with a wrong descriptor");
                }
            } catch (RemoteException unused) {
                this.f9833c.e().f10082f.d("Service connect failed to get IMeasurementService");
            }
            if (j4Var == null) {
                this.f9831a = false;
                try {
                    o4.a.a().b(this.f9833c.b(), this.f9833c.f10374c);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.f9833c.f().x(new e7(this, j4Var, i9));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        q4.a.p("MeasurementServiceConnection.onServiceDisconnected");
        y6 y6Var = this.f9833c;
        y6Var.e().f10089m.d("Service disconnected");
        y6Var.f().x(new j.j(this, 21, componentName));
    }
}
