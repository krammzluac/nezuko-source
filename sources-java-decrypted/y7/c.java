package y7;

import java.util.concurrent.Executor;
import s7.q0;
import s7.u;
import x7.x;

/* JADX INFO: loaded from: classes.dex */
public final class c extends q0 implements Executor {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final c f10914u = new c();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final u f10915v;

    static {
        u jVar;
        k kVar = k.f10930u;
        int i9 = x.f10679a;
        if (64 >= i9) {
            i9 = 64;
        }
        int iO0 = v4.d.o0("kotlinx.coroutines.io.parallelism", i9, 0, 0, 12);
        kVar.getClass();
        if (iO0 < 1) {
            throw new IllegalArgumentException(a2.a.k("Expected positive parallelism level, but got ", iO0).toString());
        }
        if (iO0 < j.f10925d) {
            if (iO0 < 1) {
                throw new IllegalArgumentException(a2.a.k("Expected positive parallelism level, but got ", iO0).toString());
            }
            jVar = new x7.j(kVar, iO0);
        }
        jVar = kVar;
        f10915v = jVar;
    }

    @Override // s7.u
    public final void I(c7.j jVar, Runnable runnable) {
        f10915v.I(jVar, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        I(c7.k.f2744s, runnable);
    }

    @Override // s7.u
    public final String toString() {
        return "Dispatchers.IO";
    }
}
