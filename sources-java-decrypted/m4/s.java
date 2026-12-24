package m4;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import w4.e7;
import w4.f7;
import w4.i4;
import w4.j4;
import w4.n4;

/* JADX INFO: loaded from: classes.dex */
public final class s extends i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IBinder f6440g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f6441h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(c cVar, int i9, IBinder iBinder, Bundle bundle) {
        super(cVar, i9, bundle);
        this.f6441h = cVar;
        this.f6440g = iBinder;
    }

    @Override // m4.i
    public final void b(k4.b bVar) {
        f7 f7Var = this.f6441h.f6398o;
        if (f7Var != null) {
            f7Var.a(bVar);
        }
        System.currentTimeMillis();
    }

    @Override // m4.i
    public final boolean c() {
        i4 j4Var;
        try {
            IBinder iBinder = this.f6440g;
            q4.a.v(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            this.f6441h.getClass();
            if (!"com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                this.f6441h.getClass();
                Log.w("GmsClient", "service descriptor mismatch: com.google.android.gms.measurement.internal.IMeasurementService vs. " + interfaceDescriptor);
                return false;
            }
            c cVar = this.f6441h;
            IBinder iBinder2 = this.f6440g;
            ((n4) cVar).getClass();
            if (iBinder2 == null) {
                j4Var = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder2.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                j4Var = iInterfaceQueryLocalInterface instanceof i4 ? (i4) iInterfaceQueryLocalInterface : new j4(iBinder2);
            }
            if (j4Var != null) {
                i4 i4Var = j4Var;
                if (c.f(this.f6441h, 2, 4, i4Var) || c.f(this.f6441h, 3, 4, i4Var)) {
                    c cVar2 = this.f6441h;
                    cVar2.f6401r = null;
                    b bVar = cVar2.f6397n;
                    int i9 = 1;
                    if (bVar != null) {
                        f7 f7Var = (f7) bVar;
                        f7Var.getClass();
                        q4.a.p("MeasurementServiceConnection.onConnected");
                        synchronized (f7Var) {
                            try {
                                q4.a.v(f7Var.f9832b);
                                f7Var.f9833c.f().x(new e7(f7Var, (i4) f7Var.f9832b.b(), i9));
                            } catch (DeadObjectException | IllegalStateException unused) {
                                f7Var.f9832b = null;
                                f7Var.f9831a = false;
                            }
                        }
                    }
                    return true;
                }
            }
            return false;
        } catch (RemoteException unused2) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
