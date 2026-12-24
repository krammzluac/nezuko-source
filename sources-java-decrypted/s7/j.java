package s7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class j extends z0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final h f8630w;

    public j(h hVar) {
        this.f8630w = hVar;
    }

    @Override // i7.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        l((Throwable) obj);
        return y6.l.f10897a;
    }

    @Override // s7.b1
    public final void l(Throwable th) {
        g1 g1VarK = k();
        h hVar = this.f8630w;
        Throwable thO = hVar.o(g1VarK);
        if (hVar.t()) {
            c7.e eVar = hVar.f8624v;
            v4.d.k(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            x7.h hVar2 = (x7.h) eVar;
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = x7.h.z;
                Object obj = atomicReferenceFieldUpdater.get(hVar2);
                androidx.emoji2.text.r rVar = x7.a.f10637d;
                if (v4.d.c(obj, rVar)) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(hVar2, rVar, thO)) {
                        if (atomicReferenceFieldUpdater.get(hVar2) != rVar) {
                        }
                    }
                    return;
                } else {
                    if (obj instanceof Throwable) {
                        return;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(hVar2, obj, null)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(hVar2) == obj);
                }
            }
        }
        hVar.w(thO);
        if (hVar.t()) {
            return;
        }
        hVar.l();
    }
}
