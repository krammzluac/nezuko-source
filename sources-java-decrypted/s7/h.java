package s7;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class h extends g0 implements g, e7.d, v1 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f8622x = AtomicIntegerFieldUpdater.newUpdater(h.class, "_decisionAndIndex");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f8623y = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_state");
    public static final AtomicReferenceFieldUpdater z = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_parentHandle");
    private volatile int _decisionAndIndex;
    private volatile Object _parentHandle;
    private volatile Object _state;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final c7.e f8624v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final c7.j f8625w;

    public h(int i9, c7.e eVar) {
        super(i9);
        this.f8624v = eVar;
        this.f8625w = eVar.getContext();
        this._decisionAndIndex = 536870911;
        this._state = b.f8600s;
    }

    public static Object C(l1 l1Var, Object obj, int i9, i7.c cVar) {
        if ((obj instanceof p) || !j7.v.m(i9)) {
            return obj;
        }
        if (cVar != null || (l1Var instanceof f)) {
            return new o(obj, l1Var instanceof f ? (f) l1Var : null, cVar, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void u(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public final void A(Object obj, i7.c cVar) {
        B(obj, this.f8619u, cVar);
    }

    public final void B(Object obj, int i9, i7.c cVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8623y;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof l1)) {
                if (obj2 instanceof i) {
                    i iVar = (i) obj2;
                    iVar.getClass();
                    if (i.f8629c.compareAndSet(iVar, 0, 1)) {
                        if (cVar != null) {
                            j(cVar, iVar.f8648a);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
            Object objC = C((l1) obj2, obj, i9, cVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objC)) {
                    if (!t()) {
                        l();
                    }
                    m(i9);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // s7.v1
    public final void a(x7.v vVar, int i9) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        do {
            atomicIntegerFieldUpdater = f8622x;
            i10 = atomicIntegerFieldUpdater.get(this);
            if ((i10 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once".toString());
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, ((i10 >> 29) << 29) + i9));
        s(vVar);
    }

    @Override // s7.g0
    public final void b(Object obj, CancellationException cancellationException) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8623y;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof l1) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj2 instanceof p) {
                return;
            }
            if (!(obj2 instanceof o)) {
                o oVar = new o(obj2, (f) null, (i7.c) null, cancellationException, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, oVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
                return;
            }
            o oVar2 = (o) obj2;
            if (!(!(oVar2.f8645e != null))) {
                throw new IllegalStateException("Must be called at most once".toString());
            }
            o oVarA = o.a(oVar2, null, cancellationException, 15);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, oVarA)) {
                    f fVar = oVar2.f8642b;
                    if (fVar != null) {
                        i(fVar, cancellationException);
                    }
                    i7.c cVar = oVar2.f8643c;
                    if (cVar != null) {
                        j(cVar, cancellationException);
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // s7.g
    public final androidx.emoji2.text.r c(Object obj, i7.c cVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8623y;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z8 = obj2 instanceof l1;
            androidx.emoji2.text.r rVar = z.f8678a;
            if (!z8) {
                boolean z9 = obj2 instanceof o;
                return null;
            }
            Object objC = C((l1) obj2, obj, this.f8619u, cVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objC)) {
                    if (t()) {
                        return rVar;
                    }
                    l();
                    return rVar;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // s7.g0
    public final c7.e d() {
        return this.f8624v;
    }

    @Override // s7.g0
    public final Throwable e(Object obj) {
        Throwable thE = super.e(obj);
        if (thE != null) {
            return thE;
        }
        return null;
    }

    @Override // s7.g0
    public final Object f(Object obj) {
        return obj instanceof o ? ((o) obj).f8641a : obj;
    }

    @Override // e7.d
    public final e7.d getCallerFrame() {
        c7.e eVar = this.f8624v;
        if (eVar instanceof e7.d) {
            return (e7.d) eVar;
        }
        return null;
    }

    @Override // c7.e
    public final c7.j getContext() {
        return this.f8625w;
    }

    @Override // s7.g0
    public final Object h() {
        return f8623y.get(this);
    }

    public final void i(f fVar, Throwable th) {
        try {
            fVar.a(th);
        } catch (Throwable th2) {
            z.D(this.f8625w, new androidx.fragment.app.q("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void j(i7.c cVar, Throwable th) {
        try {
            cVar.invoke(th);
        } catch (Throwable th2) {
            z.D(this.f8625w, new androidx.fragment.app.q("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void k(x7.v vVar, Throwable th) {
        c7.j jVar = this.f8625w;
        int i9 = f8622x.get(this) & 536870911;
        if (i9 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken".toString());
        }
        try {
            vVar.g(i9, jVar);
        } catch (Throwable th2) {
            z.D(jVar, new androidx.fragment.app.q("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void l() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = z;
        i0 i0Var = (i0) atomicReferenceFieldUpdater.get(this);
        if (i0Var == null) {
            return;
        }
        i0Var.a();
        atomicReferenceFieldUpdater.set(this, k1.f8634s);
    }

    public final void m(int i9) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        do {
            atomicIntegerFieldUpdater = f8622x;
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("Already resumed".toString());
                }
                boolean z8 = i9 == 4;
                c7.e eVar = this.f8624v;
                if (z8 || !(eVar instanceof x7.h) || j7.v.m(i9) != j7.v.m(this.f8619u)) {
                    j7.v.r(this, eVar, z8);
                    return;
                }
                u uVar = ((x7.h) eVar).f10649v;
                c7.j context = eVar.getContext();
                if (uVar.J()) {
                    uVar.I(context, this);
                    return;
                }
                p0 p0VarA = q1.a();
                if (p0VarA.O()) {
                    p0VarA.L(this);
                    return;
                }
                p0VarA.N(true);
                try {
                    j7.v.r(this, eVar, true);
                    do {
                    } while (p0VarA.Q());
                } catch (Throwable th) {
                    try {
                        g(th, null);
                    } finally {
                        p0VarA.K(true);
                    }
                }
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, 1073741824 + (536870911 & i10)));
    }

    @Override // s7.g
    public final void n(i7.c cVar) {
        s(cVar instanceof f ? (f) cVar : new e(2, cVar));
    }

    public Throwable o(g1 g1Var) {
        return g1Var.E();
    }

    public final Object p() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i9;
        boolean zT = t();
        do {
            atomicIntegerFieldUpdater = f8622x;
            i9 = atomicIntegerFieldUpdater.get(this);
            int i10 = i9 >> 29;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new IllegalStateException("Already suspended".toString());
                }
                if (zT) {
                    z();
                }
                Object obj = f8623y.get(this);
                if (obj instanceof p) {
                    throw ((p) obj).f8648a;
                }
                if (j7.v.m(this.f8619u)) {
                    x0 x0Var = (x0) this.f8625w.f(v.f8670t);
                    if (x0Var != null && !x0Var.b()) {
                        CancellationException cancellationExceptionE = ((g1) x0Var).E();
                        b(obj, cancellationExceptionE);
                        throw cancellationExceptionE;
                    }
                }
                return f(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i9, 536870912 + (536870911 & i9)));
        if (((i0) z.get(this)) == null) {
            r();
        }
        if (zT) {
            z();
        }
        return d7.a.f4017s;
    }

    public final void q() {
        i0 i0VarR = r();
        if (i0VarR != null && (!(f8623y.get(this) instanceof l1))) {
            i0VarR.a();
            z.set(this, k1.f8634s);
        }
    }

    public final i0 r() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        x0 x0Var = (x0) this.f8625w.f(v.f8670t);
        if (x0Var == null) {
            return null;
        }
        i0 i0VarO = v4.d.O(x0Var, true, new j(this), 2);
        do {
            atomicReferenceFieldUpdater = z;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, i0VarO)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return i0VarO;
    }

    @Override // c7.e
    public final void resumeWith(Object obj) {
        Throwable thA = y6.g.a(obj);
        if (thA != null) {
            obj = new p(thA, false);
        }
        B(obj, this.f8619u, null);
    }

    public final void s(Object obj) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8623y;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
                return;
            }
            if ((obj2 instanceof f) || (obj2 instanceof x7.v)) {
                u(obj, obj2);
                throw null;
            }
            boolean z8 = obj2 instanceof p;
            if (z8) {
                p pVar = (p) obj2;
                pVar.getClass();
                if (!p.f8647b.compareAndSet(pVar, 0, 1)) {
                    u(obj, obj2);
                    throw null;
                }
                if (obj2 instanceof i) {
                    if (!z8) {
                        pVar = null;
                    }
                    Throwable th = pVar != null ? pVar.f8648a : null;
                    if (obj instanceof f) {
                        i((f) obj, th);
                        return;
                    } else {
                        v4.d.k(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                        k((x7.v) obj, th);
                        return;
                    }
                }
                return;
            }
            if (!(obj2 instanceof o)) {
                if (obj instanceof x7.v) {
                    return;
                }
                v4.d.k(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                o oVar = new o(obj2, (f) obj, (i7.c) null, (CancellationException) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, oVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
                return;
            }
            o oVar2 = (o) obj2;
            if (oVar2.f8642b != null) {
                u(obj, obj2);
                throw null;
            }
            if (obj instanceof x7.v) {
                return;
            }
            v4.d.k(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
            f fVar = (f) obj;
            Throwable th2 = oVar2.f8645e;
            if (th2 != null) {
                i(fVar, th2);
                return;
            }
            o oVarA = o.a(oVar2, fVar, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, oVarA)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                }
            }
            return;
        }
    }

    public final boolean t() {
        if (this.f8619u == 2) {
            c7.e eVar = this.f8624v;
            v4.d.k(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (x7.h.z.get((x7.h) eVar) != null) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(y());
        sb.append('(');
        sb.append(z.L(this.f8624v));
        sb.append("){");
        Object obj = f8623y.get(this);
        if (obj instanceof l1) {
            str = "Active";
        } else {
            str = obj instanceof i ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(z.B(this));
        return sb.toString();
    }

    @Override // s7.g
    public final void v(Object obj) {
        m(this.f8619u);
    }

    @Override // s7.g
    public final boolean w(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8623y;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof l1)) {
                return false;
            }
            i iVar = new i(this, th, (obj instanceof f) || (obj instanceof x7.v));
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, iVar)) {
                    l1 l1Var = (l1) obj;
                    if (l1Var instanceof f) {
                        i((f) obj, th);
                    } else if (l1Var instanceof x7.v) {
                        k((x7.v) obj, th);
                    }
                    if (!t()) {
                        l();
                    }
                    m(this.f8619u);
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    @Override // s7.g
    public final void x(u uVar) {
        y6.l lVar = y6.l.f10897a;
        c7.e eVar = this.f8624v;
        x7.h hVar = eVar instanceof x7.h ? (x7.h) eVar : null;
        B(lVar, (hVar != null ? hVar.f10649v : null) == uVar ? 4 : this.f8619u, null);
    }

    public String y() {
        return "CancellableContinuation";
    }

    public final void z() {
        c7.e eVar = this.f8624v;
        Throwable th = null;
        x7.h hVar = eVar instanceof x7.h ? (x7.h) eVar : null;
        if (hVar != null) {
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = x7.h.z;
                Object obj = atomicReferenceFieldUpdater.get(hVar);
                androidx.emoji2.text.r rVar = x7.a.f10637d;
                if (obj != rVar) {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(hVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(hVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                    }
                    th = (Throwable) obj;
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(hVar, rVar, this)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(hVar) == rVar);
            }
            if (th == null) {
                return;
            }
            l();
            w(th);
        }
    }
}
