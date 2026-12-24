package x4;

import j.j;
import java.util.concurrent.Executor;
import y3.z;

/* JADX INFO: loaded from: classes.dex */
public final class e implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f10578b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f10580d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10577a = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f10579c = new Object();

    public e(g gVar, z zVar) {
        this.f10578b = gVar;
        this.f10580d = zVar;
    }

    private final void b(h hVar) {
        if (hVar.c()) {
            return;
        }
        synchronized (this.f10579c) {
            try {
                if (((b) this.f10580d) == null) {
                    return;
                }
                this.f10578b.execute(new j(this, 24, hVar));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(h hVar) {
        switch (this.f10577a) {
            case 0:
                hVar.getClass();
                return;
            case 1:
                b(hVar);
                return;
            default:
                if (hVar.c()) {
                    synchronized (this.f10579c) {
                        try {
                            if (((c) this.f10580d) != null) {
                                this.f10578b.execute(new j(this, 25, hVar));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                }
                return;
        }
    }

    public e(g gVar, z zVar, int i9) {
        this.f10578b = gVar;
        this.f10580d = zVar;
    }

    public e(g gVar, z zVar, Object obj) {
        this.f10578b = gVar;
        this.f10580d = zVar;
    }
}
