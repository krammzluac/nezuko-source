package v7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class q0 extends w7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f9376a = AtomicReferenceFieldUpdater.newUpdater(q0.class, Object.class, "_state");
    private volatile Object _state;

    @Override // w7.d
    public final boolean a(w7.b bVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9376a;
        if (atomicReferenceFieldUpdater.get(this) != null) {
            return false;
        }
        atomicReferenceFieldUpdater.set(this, c0.f9308b);
        return true;
    }

    @Override // w7.d
    public final c7.e[] b(w7.b bVar) {
        f9376a.set(this, null);
        return w7.c.f10452a;
    }
}
