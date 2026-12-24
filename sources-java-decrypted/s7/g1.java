package s7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public class g1 implements x0, m, m1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f8620s = AtomicReferenceFieldUpdater.newUpdater(g1.class, Object.class, "_state");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f8621t = AtomicReferenceFieldUpdater.newUpdater(g1.class, Object.class, "_parentHandle");
    private volatile Object _parentHandle;
    private volatile Object _state;

    public g1(boolean z) {
        this._state = z ? z.f8687j : z.f8686i;
    }

    public static l V(x7.l lVar) {
        while (lVar.j()) {
            x7.l lVarE = lVar.e();
            if (lVarE == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = x7.l.f10662t;
                Object obj = atomicReferenceFieldUpdater.get(lVar);
                while (true) {
                    lVar = (x7.l) obj;
                    if (!lVar.j()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(lVar);
                }
            } else {
                lVar = lVarE;
            }
        }
        while (true) {
            lVar = lVar.h();
            if (!lVar.j()) {
                if (lVar instanceof l) {
                    return (l) lVar;
                }
                if (lVar instanceof j1) {
                    return null;
                }
            }
        }
    }

    public static String b0(Object obj) {
        if (!(obj instanceof e1)) {
            if (obj instanceof u0) {
                return ((u0) obj).b() ? "Active" : "New";
            }
            return obj instanceof p ? "Cancelled" : "Completed";
        }
        e1 e1Var = (e1) obj;
        if (e1Var.e()) {
            return "Cancelling";
        }
        return e1Var.f() ? "Completing" : "Active";
    }

    public boolean A(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return r(th) && J();
    }

    public final void B(u0 u0Var, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8621t;
        k kVar = (k) atomicReferenceFieldUpdater.get(this);
        if (kVar != null) {
            kVar.a();
            atomicReferenceFieldUpdater.set(this, k1.f8634s);
        }
        androidx.fragment.app.q qVar = null;
        p pVar = obj instanceof p ? (p) obj : null;
        Throwable th = pVar != null ? pVar.f8648a : null;
        if (u0Var instanceof b1) {
            try {
                ((b1) u0Var).l(th);
                return;
            } catch (Throwable th2) {
                O(new androidx.fragment.app.q("Exception in completion handler " + u0Var + " for " + this, th2));
                return;
            }
        }
        j1 j1VarD = u0Var.d();
        if (j1VarD != null) {
            Object objG = j1VarD.g();
            v4.d.k(objG, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            for (x7.l lVarH = (x7.l) objG; !v4.d.c(lVarH, j1VarD); lVarH = lVarH.h()) {
                if (lVarH instanceof b1) {
                    b1 b1Var = (b1) lVarH;
                    try {
                        b1Var.l(th);
                    } catch (Throwable th3) {
                        if (qVar != null) {
                            i8.d.b(qVar, th3);
                        } else {
                            qVar = new androidx.fragment.app.q("Exception in completion handler " + b1Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (qVar != null) {
                O(qVar);
            }
        }
    }

    public final Throwable C(Object obj) {
        Throwable thC;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        g1 g1Var = (g1) ((m1) obj);
        Object objM = g1Var.M();
        if (objM instanceof e1) {
            thC = ((e1) objM).c();
        } else if (objM instanceof p) {
            thC = ((p) objM).f8648a;
        } else {
            if (objM instanceof u0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objM).toString());
            }
            thC = null;
        }
        CancellationException y0Var = thC instanceof CancellationException ? (CancellationException) thC : null;
        if (y0Var == null) {
            y0Var = new y0("Parent job is ".concat(b0(objM)), thC, g1Var);
        }
        return y0Var;
    }

    public final Object D(e1 e1Var, Object obj) {
        Throwable thI;
        p pVar = obj instanceof p ? (p) obj : null;
        Throwable th = pVar != null ? pVar.f8648a : null;
        synchronized (e1Var) {
            e1Var.e();
            ArrayList<Throwable> arrayListG = e1Var.g(th);
            thI = I(e1Var, arrayListG);
            if (thI != null && arrayListG.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListG.size()));
                for (Throwable th2 : arrayListG) {
                    if (th2 != thI && th2 != thI && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        i8.d.b(thI, th2);
                    }
                }
            }
        }
        if (thI != null && thI != th) {
            obj = new p(thI, false);
        }
        if (thI != null && (u(thI) || N(thI))) {
            v4.d.k(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            p.f8647b.compareAndSet((p) obj, 0, 1);
        }
        X(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8620s;
        Object v0Var = obj instanceof u0 ? new v0((u0) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, e1Var, v0Var) && atomicReferenceFieldUpdater.get(this) == e1Var) {
        }
        B(e1Var, obj);
        return obj;
    }

    public final CancellationException E() {
        CancellationException cancellationException;
        Object objM = M();
        if (!(objM instanceof e1)) {
            if (objM instanceof u0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(objM instanceof p)) {
                return new y0(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((p) objM).f8648a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new y0(z(), th, this) : cancellationException;
        }
        Throwable thC = ((e1) objM).c();
        if (thC == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = z();
        }
        return new y0(strConcat, thC, this);
    }

    public final Object F() throws Throwable {
        Object objM = M();
        if (!(!(objM instanceof u0))) {
            throw new IllegalStateException("This job has not completed yet".toString());
        }
        if (objM instanceof p) {
            throw ((p) objM).f8648a;
        }
        return z.M(objM);
    }

    @Override // c7.j
    public final c7.j H(c7.j jVar) {
        v4.d.m(jVar, "context");
        return c6.u(this, jVar);
    }

    public final Throwable I(e1 e1Var, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (e1Var.e()) {
                return new y0(z(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(!(((Throwable) next) instanceof CancellationException)));
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof r1) {
            for (Object obj2 : arrayList) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof r1)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean J() {
        return true;
    }

    public boolean K() {
        return this instanceof n;
    }

    public final j1 L(u0 u0Var) {
        j1 j1VarD = u0Var.d();
        if (j1VarD != null) {
            return j1VarD;
        }
        if (u0Var instanceof k0) {
            return new j1();
        }
        if (u0Var instanceof b1) {
            Z((b1) u0Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + u0Var).toString());
    }

    public final Object M() {
        while (true) {
            Object obj = f8620s.get(this);
            if (!(obj instanceof x7.r)) {
                return obj;
            }
            ((x7.r) obj).a(this);
        }
    }

    public boolean N(Throwable th) {
        return false;
    }

    public void O(androidx.fragment.app.q qVar) {
        throw qVar;
    }

    public final void P(x0 x0Var) {
        int iA0;
        k1 k1Var = k1.f8634s;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8621t;
        if (x0Var == null) {
            atomicReferenceFieldUpdater.set(this, k1Var);
            return;
        }
        g1 g1Var = (g1) x0Var;
        do {
            iA0 = g1Var.a0(g1Var.M());
            if (iA0 == 0) {
                break;
            }
        } while (iA0 != 1);
        k kVar = (k) v4.d.O(g1Var, true, new l(this), 2);
        atomicReferenceFieldUpdater.set(this, kVar);
        if (!(M() instanceof u0)) {
            kVar.a();
            atomicReferenceFieldUpdater.set(this, k1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0028 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:97:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x00c2 A[SYNTHETIC] */
    public final i0 Q(boolean z, boolean z8, i7.c cVar) {
        b1 j0Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Throwable thC;
        if (z) {
            j0Var = cVar instanceof z0 ? (z0) cVar : null;
            if (j0Var == null) {
                j0Var = new w0(cVar);
            }
        } else {
            j0Var = cVar instanceof b1 ? (b1) cVar : null;
            if (j0Var == null) {
                j0Var = new j0(1, cVar);
            }
        }
        j0Var.f8602v = this;
        while (true) {
            Object objM = M();
            if (objM instanceof k0) {
                k0 k0Var = (k0) objM;
                if (k0Var.f8633s) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f8620s;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, objM, j0Var)) {
                        if (atomicReferenceFieldUpdater2.get(this) != objM) {
                        }
                    }
                    return j0Var;
                }
                j1 j1Var = new j1();
                Object t0Var = k0Var.f8633s ? j1Var : new t0(j1Var);
                do {
                    atomicReferenceFieldUpdater = f8620s;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, k0Var, t0Var)) {
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == k0Var);
            } else {
                if (!(objM instanceof u0)) {
                    if (z8) {
                        p pVar = objM instanceof p ? (p) objM : null;
                        cVar.invoke(pVar != null ? pVar.f8648a : null);
                    }
                    return k1.f8634s;
                }
                j1 j1VarD = ((u0) objM).d();
                if (j1VarD == null) {
                    v4.d.k(objM, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    Z((b1) objM);
                } else {
                    i0 i0Var = k1.f8634s;
                    if (z && (objM instanceof e1)) {
                        synchronized (objM) {
                            try {
                                thC = ((e1) objM).c();
                                if (thC == null || ((cVar instanceof l) && !((e1) objM).f())) {
                                    if (m(objM, j1VarD, j0Var)) {
                                        if (thC == null) {
                                            return j0Var;
                                        }
                                        i0Var = j0Var;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (thC != null) {
                            if (z8) {
                                cVar.invoke(thC);
                            }
                            return i0Var;
                        }
                        if (m(objM, j1VarD, j0Var)) {
                            return j0Var;
                        }
                    } else {
                        thC = null;
                        if (thC != null) {
                            if (z8) {
                                cVar.invoke(thC);
                            }
                            return i0Var;
                        }
                        if (m(objM, j1VarD, j0Var)) {
                            return j0Var;
                        }
                    }
                }
            }
        }
    }

    public boolean R() {
        return this instanceof c;
    }

    public final Object S(c7.e eVar) {
        Object objM;
        y6.l lVar;
        do {
            objM = M();
            boolean z = objM instanceof u0;
            lVar = y6.l.f10897a;
            if (!z) {
                z.y(eVar.getContext());
                return lVar;
            }
        } while (a0(objM) < 0);
        h hVar = new h(1, v4.d.N(eVar));
        hVar.q();
        hVar.n(new e(1, Q(false, true, new j0(3, hVar))));
        Object objP = hVar.p();
        d7.a aVar = d7.a.f4017s;
        if (objP != aVar) {
            objP = lVar;
        }
        return objP == aVar ? objP : lVar;
    }

    public final Object T(Object obj) {
        Object objC0;
        do {
            objC0 = c0(M(), obj);
            if (objC0 == z.f8681d) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                p pVar = obj instanceof p ? (p) obj : null;
                throw new IllegalStateException(str, pVar != null ? pVar.f8648a : null);
            }
        } while (objC0 == z.f8683f);
        return objC0;
    }

    public String U() {
        return getClass().getSimpleName();
    }

    public final void W(j1 j1Var, Throwable th) {
        Object objG = j1Var.g();
        v4.d.k(objG, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        androidx.fragment.app.q qVar = null;
        for (x7.l lVarH = (x7.l) objG; !v4.d.c(lVarH, j1Var); lVarH = lVarH.h()) {
            if (lVarH instanceof z0) {
                b1 b1Var = (b1) lVarH;
                try {
                    b1Var.l(th);
                } catch (Throwable th2) {
                    if (qVar != null) {
                        i8.d.b(qVar, th2);
                    } else {
                        qVar = new androidx.fragment.app.q("Exception in completion handler " + b1Var + " for " + this, th2);
                    }
                }
            }
        }
        if (qVar != null) {
            O(qVar);
        }
        u(th);
    }

    public void X(Object obj) {
    }

    public void Y() {
    }

    public final void Z(b1 b1Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        j1 j1Var = new j1();
        b1Var.getClass();
        x7.l.f10662t.lazySet(j1Var, b1Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = x7.l.f10661s;
        atomicReferenceFieldUpdater2.lazySet(j1Var, b1Var);
        loop0: while (b1Var.g() == b1Var) {
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(b1Var, b1Var, j1Var)) {
                    j1Var.f(b1Var);
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater2.get(b1Var) == b1Var);
        }
        x7.l lVarH = b1Var.h();
        do {
            atomicReferenceFieldUpdater = f8620s;
            if (atomicReferenceFieldUpdater.compareAndSet(this, b1Var, lVarH)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == b1Var);
    }

    @Override // s7.x0
    public void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new y0(z(), null, this);
        }
        s(cancellationException);
    }

    public final int a0(Object obj) {
        boolean z = obj instanceof k0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8620s;
        if (z) {
            if (((k0) obj).f8633s) {
                return 0;
            }
            k0 k0Var = z.f8687j;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, k0Var)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            Y();
            return 1;
        }
        if (!(obj instanceof t0)) {
            return 0;
        }
        j1 j1Var = ((t0) obj).f8665s;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, j1Var)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        Y();
        return 1;
    }

    @Override // s7.x0
    public boolean b() {
        Object objM = M();
        return (objM instanceof u0) && ((u0) objM).b();
    }

    public final Object c0(Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (!(obj instanceof u0)) {
            return z.f8681d;
        }
        if (((obj instanceof k0) || (obj instanceof b1)) && !(obj instanceof l) && !(obj2 instanceof p)) {
            u0 u0Var = (u0) obj;
            Object v0Var = obj2 instanceof u0 ? new v0((u0) obj2) : obj2;
            do {
                atomicReferenceFieldUpdater = f8620s;
                if (atomicReferenceFieldUpdater.compareAndSet(this, u0Var, v0Var)) {
                    X(obj2);
                    B(u0Var, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == u0Var);
            return z.f8683f;
        }
        u0 u0Var2 = (u0) obj;
        j1 j1VarL = L(u0Var2);
        if (j1VarL == null) {
            return z.f8683f;
        }
        l lVarV = null;
        e1 e1Var = u0Var2 instanceof e1 ? (e1) u0Var2 : null;
        if (e1Var == null) {
            e1Var = new e1(j1VarL, null);
        }
        synchronized (e1Var) {
            if (e1Var.f()) {
                return z.f8681d;
            }
            e1.f8610t.set(e1Var, 1);
            if (e1Var != u0Var2) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f8620s;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, u0Var2, e1Var)) {
                    if (atomicReferenceFieldUpdater2.get(this) != u0Var2) {
                        return z.f8683f;
                    }
                }
            }
            boolean zE = e1Var.e();
            p pVar = obj2 instanceof p ? (p) obj2 : null;
            if (pVar != null) {
                e1Var.a(pVar.f8648a);
            }
            Throwable thC = e1Var.c();
            if (!Boolean.valueOf(!zE).booleanValue()) {
                thC = null;
            }
            if (thC != null) {
                W(j1VarL, thC);
            }
            l lVar = u0Var2 instanceof l ? (l) u0Var2 : null;
            if (lVar == null) {
                j1 j1VarD = u0Var2.d();
                if (j1VarD != null) {
                    lVarV = V(j1VarD);
                }
            } else {
                lVarV = lVar;
            }
            if (lVarV != null) {
                while (v4.d.O(lVarV.f8635w, false, new d1(this, e1Var, lVarV, obj2), 1) == k1.f8634s) {
                    lVarV = V(lVarV);
                    if (lVarV == null) {
                    }
                }
                return z.f8682e;
            }
            return D(e1Var, obj2);
        }
    }

    @Override // c7.j
    public final c7.h f(c7.i iVar) {
        return i8.d.y(this, iVar);
    }

    public Object g() {
        return F();
    }

    @Override // c7.h
    public final c7.i getKey() {
        return v.f8670t;
    }

    public final boolean m(Object obj, j1 j1Var, b1 b1Var) {
        char c9;
        f1 f1Var = new f1(b1Var, this, obj);
        do {
            x7.l lVarE = j1Var.e();
            if (lVarE == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = x7.l.f10662t;
                Object obj2 = atomicReferenceFieldUpdater.get(j1Var);
                while (true) {
                    lVarE = (x7.l) obj2;
                    if (!lVarE.j()) {
                        break;
                    }
                    obj2 = atomicReferenceFieldUpdater.get(lVarE);
                }
            }
            x7.l.f10662t.lazySet(b1Var, lVarE);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = x7.l.f10661s;
            atomicReferenceFieldUpdater2.lazySet(b1Var, j1Var);
            f1Var.f8616c = j1Var;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(lVarE, j1Var, f1Var)) {
                    if (f1Var.a(lVarE) != null) {
                        c9 = 2;
                        break;
                    }
                    c9 = 1;
                    break;
                }
                if (atomicReferenceFieldUpdater2.get(lVarE) != j1Var) {
                    c9 = 0;
                    break;
                }
            }
            if (c9 == 1) {
                return true;
            }
        } while (c9 != 2);
        return false;
    }

    public void o(Object obj) {
    }

    public void p(Object obj) {
        o(obj);
    }

    @Override // c7.j
    public final c7.j q(c7.i iVar) {
        return i8.d.N(this, iVar);
    }

    public final boolean r(Object obj) {
        androidx.emoji2.text.r rVar;
        Object objC0 = z.f8681d;
        if (K()) {
            do {
                Object objM = M();
                if (!(objM instanceof u0) || ((objM instanceof e1) && ((e1) objM).f())) {
                    objC0 = z.f8681d;
                    break;
                }
                objC0 = c0(objM, new p(C(obj), false));
            } while (objC0 == z.f8683f);
            if (objC0 == z.f8682e) {
                return true;
            }
        }
        if (objC0 == z.f8681d) {
            Throwable thC = null;
            while (true) {
                Object objM2 = M();
                if (objM2 instanceof e1) {
                    synchronized (objM2) {
                        try {
                            if (e1.f8612v.get((e1) objM2) == z.f8685h) {
                                rVar = z.f8684g;
                            } else {
                                boolean zE = ((e1) objM2).e();
                                if (thC == null) {
                                    thC = C(obj);
                                }
                                ((e1) objM2).a(thC);
                                Throwable thC2 = zE ^ true ? ((e1) objM2).c() : null;
                                if (thC2 != null) {
                                    W(((e1) objM2).f8613s, thC2);
                                }
                                rVar = z.f8681d;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    objC0 = rVar;
                } else if (objM2 instanceof u0) {
                    if (thC == null) {
                        thC = C(obj);
                    }
                    u0 u0Var = (u0) objM2;
                    if (u0Var.b()) {
                        j1 j1VarL = L(u0Var);
                        if (j1VarL == null) {
                            continue;
                        } else {
                            e1 e1Var = new e1(j1VarL, thC);
                            while (true) {
                                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8620s;
                                if (atomicReferenceFieldUpdater.compareAndSet(this, u0Var, e1Var)) {
                                    W(j1VarL, thC);
                                    rVar = z.f8681d;
                                    objC0 = rVar;
                                } else if (atomicReferenceFieldUpdater.get(this) != u0Var) {
                                }
                            }
                        }
                    } else {
                        Object objC1 = c0(objM2, new p(thC, false));
                        if (objC1 == z.f8681d) {
                            throw new IllegalStateException(("Cannot happen in " + objM2).toString());
                        }
                        if (objC1 != z.f8683f) {
                            objC0 = objC1;
                        }
                    }
                } else {
                    rVar = z.f8684g;
                    objC0 = rVar;
                }
            }
        }
        if (objC0 != z.f8681d && objC0 != z.f8682e) {
            if (objC0 == z.f8684g) {
                return false;
            }
            o(objC0);
        }
        return true;
    }

    public void s(CancellationException cancellationException) {
        r(cancellationException);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(U() + '{' + b0(M()) + '}');
        sb.append('@');
        sb.append(z.B(this));
        return sb.toString();
    }

    public final boolean u(Throwable th) {
        if (R()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        k kVar = (k) f8621t.get(this);
        if (kVar == null || kVar == k1.f8634s) {
            return z;
        }
        return kVar.c(th) || z;
    }

    @Override // c7.j
    public final Object y(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }

    public String z() {
        return "Job was cancelled";
    }
}
