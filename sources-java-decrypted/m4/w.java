package m4;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class w implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f6451a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6452b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public IBinder f6454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v f6455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ComponentName f6456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y f6457g;

    public w(y yVar, v vVar) {
        this.f6457g = yVar;
        this.f6455e = vVar;
    }

    public final void a(String str, Executor executor) {
        this.f6452b = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (Build.VERSION.SDK_INT >= 31) {
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch().build());
        }
        try {
            y yVar = this.f6457g;
            o4.a aVar = yVar.f6465d;
            Context context = yVar.f6463b;
            boolean zC = aVar.c(context, str, this.f6455e.a(context), this, 4225, executor);
            this.f6453c = zC;
            if (zC) {
                this.f6457g.f6464c.sendMessageDelayed(this.f6457g.f6464c.obtainMessage(1, this.f6455e), this.f6457g.f6467f);
            } else {
                this.f6452b = 2;
                try {
                    y yVar2 = this.f6457g;
                    yVar2.f6465d.b(yVar2.f6463b, this);
                } catch (IllegalArgumentException unused) {
                }
            }
        } finally {
            StrictMode.setVmPolicy(vmPolicy);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f6457g.f6462a) {
            try {
                this.f6457g.f6464c.removeMessages(1, this.f6455e);
                this.f6454d = iBinder;
                this.f6456f = componentName;
                Iterator it = this.f6451a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f6452b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f6457g.f6462a) {
            try {
                this.f6457g.f6464c.removeMessages(1, this.f6455e);
                this.f6454d = null;
                this.f6456f = componentName;
                Iterator it = this.f6451a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f6452b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
