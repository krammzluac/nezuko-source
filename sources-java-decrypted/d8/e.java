package d8;

import java.util.logging.Level;
import s7.z;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ f f4040s;

    public e(f fVar) {
        this.f4040s = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVarC;
        long jNanoTime;
        while (true) {
            synchronized (this.f4040s) {
                aVarC = this.f4040s.c();
            }
            if (aVarC == null) {
                return;
            }
            c cVar = aVarC.f4027a;
            v4.d.j(cVar);
            boolean zIsLoggable = f.f4042i.isLoggable(Level.FINE);
            if (zIsLoggable) {
                cVar.f4037e.f4050g.getClass();
                jNanoTime = System.nanoTime();
                z.j(aVarC, cVar, "starting");
            } else {
                jNanoTime = -1;
            }
            try {
                f.a(this.f4040s, aVarC);
                if (zIsLoggable) {
                    cVar.f4037e.f4050g.getClass();
                    z.j(aVarC, cVar, "finished run in ".concat(z.z(System.nanoTime() - jNanoTime)));
                }
            } catch (Throwable th) {
                try {
                    d dVar = this.f4040s.f4050g;
                    dVar.getClass();
                    dVar.f4039a.execute(this);
                    throw th;
                } catch (Throwable th2) {
                    if (zIsLoggable) {
                        cVar.f4037e.f4050g.getClass();
                        z.j(aVarC, cVar, "failed a run in ".concat(z.z(System.nanoTime() - jNanoTime)));
                    }
                    throw th2;
                }
            }
        }
    }
}
