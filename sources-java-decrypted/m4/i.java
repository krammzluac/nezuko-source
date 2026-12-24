package m4;

import android.app.PendingIntent;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f6424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f6426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f6428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f6429f;

    public i(c cVar, int i9, Bundle bundle) {
        this.f6429f = cVar;
        Boolean bool = Boolean.TRUE;
        this.f6426c = cVar;
        this.f6424a = bool;
        this.f6425b = false;
        this.f6427d = i9;
        this.f6428e = bundle;
    }

    public final /* bridge */ void a() {
        k4.b bVar;
        c cVar = this.f6429f;
        int i9 = this.f6427d;
        if (i9 != 0) {
            cVar.g(1, null);
            Bundle bundle = this.f6428e;
            bVar = new k4.b(i9, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null);
        } else {
            if (c()) {
                return;
            }
            cVar.g(1, null);
            bVar = new k4.b(8, null);
        }
        b(bVar);
    }

    public abstract void b(k4.b bVar);

    public abstract boolean c();

    public final void d() {
        synchronized (this) {
            this.f6424a = null;
        }
    }

    public final void e() {
        d();
        synchronized (this.f6426c.f6394k) {
            this.f6426c.f6394k.remove(this);
        }
    }
}
