package x7;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f10653s = 1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Object f10654t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ s7.u f10655u;

    public i(s7.h hVar, t7.c cVar) {
        this.f10654t = hVar;
        this.f10655u = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s7.u uVar = this.f10655u;
        switch (this.f10653s) {
            case 0:
                int i9 = 0;
                while (true) {
                    try {
                        ((Runnable) this.f10654t).run();
                    } catch (Throwable th) {
                        s7.z.D(c7.k.f2744s, th);
                    }
                    j jVar = (j) uVar;
                    Runnable runnableK = jVar.K();
                    if (runnableK == null) {
                        break;
                    } else {
                        this.f10654t = runnableK;
                        i9++;
                        if (i9 >= 16) {
                            s7.u uVar2 = jVar.f10656u;
                            if (uVar2.J()) {
                                uVar2.I(jVar, this);
                                break;
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                ((s7.g) this.f10654t).x((t7.c) uVar);
                break;
        }
    }

    public i(j jVar, Runnable runnable) {
        this.f10655u = jVar;
        this.f10654t = runnable;
    }
}
