package s7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends x7.u {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f8614w = AtomicIntegerFieldUpdater.newUpdater(f0.class, "_decision");
    private volatile int _decision;

    @Override // x7.u, s7.g1
    public final void o(Object obj) {
        p(obj);
    }

    @Override // x7.u, s7.g1
    public final void p(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f8614w;
            int i9 = atomicIntegerFieldUpdater.get(this);
            if (i9 != 0) {
                if (i9 != 1) {
                    throw new IllegalStateException("Already resumed".toString());
                }
                x7.a.c(v4.d.N(this.f10675v), j7.v.q(obj), null);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
