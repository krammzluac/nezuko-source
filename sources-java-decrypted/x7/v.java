package x7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import s7.l1;

/* JADX INFO: loaded from: classes.dex */
public abstract class v extends d implements l1 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f10676v = AtomicIntegerFieldUpdater.newUpdater(v.class, "cleanedAndPointers");
    private volatile int cleanedAndPointers;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f10677u;

    public v(long j5, v vVar, int i9) {
        super(vVar);
        this.f10677u = j5;
        this.cleanedAndPointers = i9 << 16;
    }

    @Override // x7.d
    public final boolean c() {
        return f10676v.get(this) == f() && b() != null;
    }

    public final boolean e() {
        return f10676v.addAndGet(this, -65536) == f() && b() != null;
    }

    public abstract int f();

    public abstract void g(int i9, c7.j jVar);

    public final void h() {
        if (f10676v.incrementAndGet(this) == f()) {
            d();
        }
    }

    public final boolean i() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i9;
        do {
            atomicIntegerFieldUpdater = f10676v;
            i9 = atomicIntegerFieldUpdater.get(this);
            if (i9 == f() && b() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i9, 65536 + i9));
        return true;
    }
}
