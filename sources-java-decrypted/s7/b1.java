package s7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class b1 extends x7.l implements i0, u0, i7.c {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public g1 f8602v;

    @Override // s7.i0
    public final void a() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2;
        g1 g1VarK = k();
        while (true) {
            Object objM = g1VarK.M();
            if (objM instanceof b1) {
                if (objM != this) {
                    return;
                }
                k0 k0Var = z.f8687j;
                do {
                    atomicReferenceFieldUpdater2 = g1.f8620s;
                    if (atomicReferenceFieldUpdater2.compareAndSet(g1VarK, objM, k0Var)) {
                        return;
                    }
                } while (atomicReferenceFieldUpdater2.get(g1VarK) == objM);
            } else {
                if (!(objM instanceof u0) || ((u0) objM).d() == null) {
                    return;
                }
                while (true) {
                    Object objG = g();
                    if (objG instanceof x7.s) {
                        x7.l lVar = ((x7.s) objG).f10674a;
                        return;
                    }
                    if (objG == this) {
                        return;
                    }
                    v4.d.k(objG, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                    x7.l lVar2 = (x7.l) objG;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = x7.l.f10663u;
                    x7.s sVar = (x7.s) atomicReferenceFieldUpdater3.get(lVar2);
                    if (sVar == null) {
                        sVar = new x7.s(lVar2);
                        atomicReferenceFieldUpdater3.lazySet(lVar2, sVar);
                    }
                    do {
                        atomicReferenceFieldUpdater = x7.l.f10661s;
                        if (atomicReferenceFieldUpdater.compareAndSet(this, objG, sVar)) {
                            lVar2.e();
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == objG);
                }
            }
        }
    }

    @Override // s7.u0
    public final boolean b() {
        return true;
    }

    @Override // s7.u0
    public final j1 d() {
        return null;
    }

    public x0 getParent() {
        return k();
    }

    public final g1 k() {
        g1 g1Var = this.f8602v;
        if (g1Var != null) {
            return g1Var;
        }
        v4.d.q0("job");
        throw null;
    }

    public abstract void l(Throwable th);

    @Override // x7.l
    public final String toString() {
        return getClass().getSimpleName() + '@' + z.B(this) + "[job@" + z.B(k()) + ']';
    }
}
