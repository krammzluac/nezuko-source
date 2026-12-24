package c7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class l implements e, e7.d {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2745t = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "result");
    private volatile Object result;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final e f2746s;

    public l(e eVar) {
        d7.a aVar = d7.a.f4017s;
        this.f2746s = eVar;
        this.result = aVar;
    }

    @Override // e7.d
    public final e7.d getCallerFrame() {
        e eVar = this.f2746s;
        if (eVar instanceof e7.d) {
            return (e7.d) eVar;
        }
        return null;
    }

    @Override // c7.e
    public final j getContext() {
        return this.f2746s.getContext();
    }

    @Override // c7.e
    public final void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this.result;
            d7.a aVar = d7.a.f4018t;
            if (obj2 == aVar) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2745t;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, aVar, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != aVar) {
                    }
                }
                return;
            }
            d7.a aVar2 = d7.a.f4017s;
            if (obj2 != aVar2) {
                throw new IllegalStateException("Already resumed");
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2745t;
            d7.a aVar3 = d7.a.f4019u;
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(this, aVar2, aVar3)) {
                    this.f2746s.resumeWith(obj);
                    return;
                }
            } while (atomicReferenceFieldUpdater2.get(this) == aVar2);
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.f2746s;
    }
}
