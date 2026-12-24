package b4;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2321b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i f2322c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f2323d = new b(this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f2324e = new c(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f2325f = new d(0, this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2326g = 6;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Handler f2327h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f2328i = null;

    public e(Context context) {
        this.f2320a = context;
    }

    public final void a() {
        e(null, null);
        i iVar = this.f2322c;
        if (iVar != null) {
            try {
                ((g) iVar).y(this.f2324e, this.f2326g);
            } catch (RemoteException unused) {
            }
        }
        if (this.f2321b) {
            this.f2320a.unbindService(this.f2325f);
            this.f2321b = false;
        }
    }

    public final void b() {
        if (this.f2321b) {
            return;
        }
        Intent intent = new Intent(i.class.getName());
        Context context = this.f2320a;
        context.startService(intent);
        context.bindService(intent, this.f2325f, 1);
        this.f2321b = true;
    }

    public final void c() {
        i iVar;
        b bVar = this.f2323d;
        if (this.f2328i == null || (iVar = this.f2322c) == null) {
            return;
        }
        try {
            try {
                ((g) iVar).v(bVar, this.f2326g);
            } catch (RemoteException unused) {
                ((g) this.f2322c).u(bVar, this.f2326g);
            }
        } catch (RemoteException unused2) {
        }
    }

    public final void d(int i9) {
        i iVar = this.f2322c;
        if (iVar != null) {
            try {
                ((g) iVar).w(i9);
            } catch (RemoteException unused) {
            }
        }
    }

    public final void e(f fVar, Handler handler) {
        i iVar = this.f2322c;
        if (iVar != null) {
            try {
                ((g) iVar).x(this.f2323d, this.f2326g);
            } catch (RemoteException unused) {
            }
        }
        this.f2328i = fVar;
        this.f2327h = handler;
        c();
    }
}
