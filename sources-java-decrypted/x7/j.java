package x7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import s7.b0;
import s7.e0;

/* JADX INFO: loaded from: classes.dex */
public final class j extends s7.u implements e0 {
    public static final AtomicIntegerFieldUpdater z = AtomicIntegerFieldUpdater.newUpdater(j.class, "runningWorkers");
    private volatile int runningWorkers;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final s7.u f10656u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f10657v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ e0 f10658w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final m f10659x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Object f10660y;

    /* JADX WARN: Multi-variable type inference failed */
    public j(y7.k kVar, int i9) {
        this.f10656u = kVar;
        this.f10657v = i9;
        e0 e0Var = kVar instanceof e0 ? (e0) kVar : null;
        this.f10658w = e0Var == null ? b0.f8601a : e0Var;
        this.f10659x = new m();
        this.f10660y = new Object();
    }

    @Override // s7.u
    public final void I(c7.j jVar, Runnable runnable) {
        Runnable runnableK;
        this.f10659x.a(runnable);
        if (z.get(this) >= this.f10657v || !L() || (runnableK = K()) == null) {
            return;
        }
        this.f10656u.I(this, new i(this, runnableK));
    }

    public final Runnable K() {
        while (true) {
            Runnable runnable = (Runnable) this.f10659x.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f10660y) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = z;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f10659x.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public final boolean L() {
        synchronized (this.f10660y) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = z;
            if (atomicIntegerFieldUpdater.get(this) >= this.f10657v) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // s7.e0
    public final void k(long j5, s7.h hVar) {
        this.f10658w.k(j5, hVar);
    }
}
