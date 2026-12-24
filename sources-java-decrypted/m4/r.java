package m4;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final class r implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f6439b;

    public r(c cVar, int i9) {
        this.f6439b = cVar;
        this.f6438a = i9;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        c cVar = this.f6439b;
        if (iBinder == null) {
            c.e(cVar);
            return;
        }
        synchronized (cVar.f6390g) {
            try {
                c cVar2 = this.f6439b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                cVar2.f6391h = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof k)) ? new k(iBinder) : (k) iInterfaceQueryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        c cVar3 = this.f6439b;
        int i9 = this.f6438a;
        cVar3.getClass();
        t tVar = new t(cVar3, 0);
        p pVar = cVar3.f6388e;
        pVar.sendMessage(pVar.obtainMessage(7, i9, -1, tVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        c cVar;
        synchronized (this.f6439b.f6390g) {
            cVar = this.f6439b;
            cVar.f6391h = null;
        }
        int i9 = this.f6438a;
        p pVar = cVar.f6388e;
        pVar.sendMessage(pVar.obtainMessage(6, i9, 1));
    }
}
