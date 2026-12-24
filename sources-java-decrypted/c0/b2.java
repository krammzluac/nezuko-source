package c0;

import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class b2 extends g0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final v7.p0 f2401s = v7.c0.b(h0.b.f4785v);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final AtomicReference f2402t = new AtomicReference(Boolean.FALSE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f2403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public s7.x0 f2405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Throwable f2406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f2407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LinkedHashSet f2408f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f2409g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f2410h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f2411i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashMap f2412j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f2413k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f2414l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public s7.g f2415m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public d.j0 f2416n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final v7.p0 f2417o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final s7.a1 f2418p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final c7.j f2419q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final d.g0 f2420r;

    public b2(c7.j jVar) {
        v4.d.m(jVar, "effectCoroutineContext");
        int i9 = 1;
        g gVar = new g(new p1(i9, this));
        this.f2403a = gVar;
        this.f2404b = new Object();
        this.f2407e = new ArrayList();
        this.f2408f = new LinkedHashSet();
        this.f2409g = new ArrayList();
        this.f2410h = new ArrayList();
        this.f2411i = new ArrayList();
        this.f2412j = new LinkedHashMap();
        this.f2413k = new LinkedHashMap();
        this.f2417o = v7.c0.b(v1.f2640u);
        s7.a1 a1Var = new s7.a1((s7.x0) jVar.f(s7.v.f8670t));
        a1Var.Q(false, true, new p0(i9, this));
        this.f2418p = a1Var;
        this.f2419q = jVar.H(gVar).H(a1Var);
        this.f2420r = new d.g0(7, this);
    }

    public static /* synthetic */ void A(b2 b2Var, Exception exc, boolean z, int i9) throws Exception {
        if ((i9 & 4) != 0) {
            z = false;
        }
        b2Var.z(exc, null, z);
    }

    public static final Object n(b2 b2Var, a2 a2Var) {
        if (!b2Var.w()) {
            s7.h hVar = new s7.h(1, v4.d.N(a2Var));
            hVar.q();
            synchronized (b2Var.f2404b) {
                try {
                    if (b2Var.w()) {
                        hVar.resumeWith(y6.l.f10897a);
                    } else {
                        b2Var.f2415m = hVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Object objP = hVar.p();
            if (objP == d7.a.f4017s) {
                return objP;
            }
        }
        return y6.l.f10897a;
    }

    public static final void o(b2 b2Var) {
        int i9;
        List list;
        synchronized (b2Var.f2404b) {
            try {
                if (!b2Var.f2412j.isEmpty()) {
                    Collection collectionValues = b2Var.f2412j.values();
                    v4.d.m(collectionValues, "<this>");
                    ArrayList arrayList = new ArrayList();
                    Iterator it = collectionValues.iterator();
                    while (it.hasNext()) {
                        z6.m.A0((Iterable) it.next(), arrayList);
                    }
                    b2Var.f2412j.clear();
                    ArrayList arrayList2 = new ArrayList(arrayList.size());
                    int size = arrayList.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        a2.a.v(arrayList.get(i10));
                        arrayList2.add(new y6.e(null, b2Var.f2413k.get(null)));
                    }
                    b2Var.f2413k.clear();
                    list = arrayList2;
                } else {
                    list = z6.q.f11103s;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int size2 = list.size();
        for (i9 = 0; i9 < size2; i9++) {
            y6.e eVar = (y6.e) list.get(i9);
            a2.a.v(eVar.f10885s);
        }
    }

    public static final void p(b2 b2Var) {
        synchronized (b2Var.f2404b) {
        }
    }

    public static final n0 q(b2 b2Var, n0 n0Var, d0.c cVar) {
        l0.c cVarZ;
        j0 j0Var = (j0) n0Var;
        if (j0Var.G.C || j0Var.H) {
            return null;
        }
        p0 p0Var = new p0(2, n0Var);
        r.p pVar = new r.p(n0Var, 13, cVar);
        l0.i iVarI = l0.o.i();
        l0.c cVar2 = iVarI instanceof l0.c ? (l0.c) iVarI : null;
        if (cVar2 == null || (cVarZ = cVar2.z(p0Var, pVar)) == null) {
            throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot".toString());
        }
        try {
            l0.i iVarI2 = cVarZ.i();
            try {
                if (cVar.f3795s > 0) {
                    r.x xVar = new r.x(cVar, 4, n0Var);
                    d0 d0Var = ((j0) n0Var).G;
                    d0Var.getClass();
                    if (!(!d0Var.C)) {
                        e0.q("Preparing a composition while composing is not supported".toString());
                        throw null;
                    }
                    d0Var.C = true;
                    try {
                        xVar.invoke();
                        d0Var.C = false;
                    } catch (Throwable th) {
                        d0Var.C = false;
                        throw th;
                    }
                }
                boolean zU = ((j0) n0Var).u();
                l0.i.o(iVarI2);
                t(cVarZ);
                if (!zU) {
                    n0Var = null;
                }
                return n0Var;
            } catch (Throwable th2) {
                l0.i.o(iVarI2);
                throw th2;
            }
        } catch (Throwable th3) {
            t(cVarZ);
            throw th3;
        }
    }

    public static final void r(b2 b2Var) {
        Object obj;
        Object obj2;
        LinkedHashSet linkedHashSet = b2Var.f2408f;
        if (!linkedHashSet.isEmpty()) {
            ArrayList arrayList = b2Var.f2407e;
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                j0 j0Var = (j0) ((n0) arrayList.get(i9));
                j0Var.getClass();
                while (true) {
                    obj = j0Var.f2519u.get();
                    if (obj == null || v4.d.c(obj, k0.f2528a)) {
                        obj2 = linkedHashSet;
                    } else if (obj instanceof Set) {
                        obj2 = new Set[]{(Set) obj, linkedHashSet};
                    } else {
                        if (!(obj instanceof Object[])) {
                            throw new IllegalStateException(("corrupt pendingModifications: " + j0Var.f2519u).toString());
                        }
                        Set[] setArr = (Set[]) obj;
                        int length = setArr.length;
                        Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                        objArrCopyOf[length] = linkedHashSet;
                        obj2 = objArrCopyOf;
                    }
                    AtomicReference atomicReference = j0Var.f2519u;
                    while (true) {
                        if (atomicReference.compareAndSet(obj, obj2)) {
                            break;
                        } else if (atomicReference.get() != obj) {
                        }
                    }
                }
                if (obj == null) {
                    synchronized (j0Var.f2520v) {
                        j0Var.o();
                    }
                }
                if (((v1) b2Var.f2417o.getValue()).compareTo(v1.f2639t) <= 0) {
                    break;
                }
            }
            b2Var.f2408f = new LinkedHashSet();
            if (b2Var.v() != null) {
                throw new IllegalStateException("called outside of runRecomposeAndApplyChanges".toString());
            }
        }
    }

    public static final void s(b2 b2Var, s7.x0 x0Var) {
        synchronized (b2Var.f2404b) {
            Throwable th = b2Var.f2406d;
            if (th != null) {
                throw th;
            }
            if (((v1) b2Var.f2417o.getValue()).compareTo(v1.f2639t) <= 0) {
                throw new IllegalStateException("Recomposer shut down".toString());
            }
            if (b2Var.f2405c != null) {
                throw new IllegalStateException("Recomposer already running".toString());
            }
            b2Var.f2405c = x0Var;
            b2Var.v();
        }
    }

    public static void t(l0.c cVar) {
        try {
            if (cVar.t() instanceof l0.j) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.".toString());
            }
            cVar.c();
        } catch (Throwable th) {
            cVar.c();
            throw th;
        }
    }

    @Override // c0.g0
    public final void a(n0 n0Var, j0.b bVar) throws Exception {
        l0.c cVarZ;
        v4.d.m(n0Var, "composition");
        boolean z = ((j0) n0Var).G.C;
        try {
            p0 p0Var = new p0(2, n0Var);
            r.p pVar = new r.p(n0Var, 13, null);
            l0.i iVarI = l0.o.i();
            l0.c cVar = iVarI instanceof l0.c ? (l0.c) iVarI : null;
            if (cVar == null || (cVarZ = cVar.z(p0Var, pVar)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot".toString());
            }
            try {
                l0.i iVarI2 = cVarZ.i();
                try {
                    j0 j0Var = (j0) n0Var;
                    j0Var.m(bVar);
                    l0.i.o(iVarI2);
                    t(cVarZ);
                    if (!z) {
                        l0.o.i().l();
                    }
                    synchronized (this.f2404b) {
                        if (((v1) this.f2417o.getValue()).compareTo(v1.f2639t) > 0 && !this.f2407e.contains(n0Var)) {
                            this.f2407e.add(n0Var);
                        }
                    }
                    try {
                        x();
                        try {
                            j0Var.f();
                            j0Var.i();
                            if (z) {
                                return;
                            }
                            l0.o.i().l();
                        } catch (Exception e9) {
                            A(this, e9, false, 6);
                        }
                    } catch (Exception e10) {
                        z(e10, n0Var, true);
                    }
                } catch (Throwable th) {
                    l0.i.o(iVarI2);
                    throw th;
                }
            } catch (Throwable th2) {
                t(cVarZ);
                throw th2;
            }
        } catch (Exception e11) {
            z(e11, n0Var, true);
        }
    }

    @Override // c0.g0
    public final boolean c() {
        return false;
    }

    @Override // c0.g0
    public final int e() {
        return 1000;
    }

    @Override // c0.g0
    public final c7.j f() {
        return this.f2419q;
    }

    @Override // c0.g0
    public final void g(n0 n0Var) {
        s7.g gVarV;
        v4.d.m(n0Var, "composition");
        synchronized (this.f2404b) {
            if (this.f2409g.contains(n0Var)) {
                gVarV = null;
            } else {
                this.f2409g.add(n0Var);
                gVarV = v();
            }
        }
        if (gVarV != null) {
            gVarV.resumeWith(y6.l.f10897a);
        }
    }

    @Override // c0.g0
    public final i1 h() {
        i1 i1Var;
        v4.d.m(null, "reference");
        synchronized (this.f2404b) {
            i1Var = (i1) this.f2413k.remove(null);
        }
        return i1Var;
    }

    @Override // c0.g0
    public final void i(Set set) {
    }

    @Override // c0.g0
    public final void m(n0 n0Var) {
        v4.d.m(n0Var, "composition");
        synchronized (this.f2404b) {
            this.f2407e.remove(n0Var);
            this.f2409g.remove(n0Var);
            this.f2410h.remove(n0Var);
        }
    }

    public final void u() {
        synchronized (this.f2404b) {
            if (((v1) this.f2417o.getValue()).compareTo(v1.f2642w) >= 0) {
                this.f2417o.k(v1.f2639t);
            }
        }
        this.f2418p.a(null);
    }

    public final s7.g v() {
        v7.p0 p0Var = this.f2417o;
        int iCompareTo = ((v1) p0Var.getValue()).compareTo(v1.f2639t);
        ArrayList arrayList = this.f2411i;
        ArrayList arrayList2 = this.f2410h;
        ArrayList arrayList3 = this.f2409g;
        if (iCompareTo <= 0) {
            this.f2407e.clear();
            this.f2408f = new LinkedHashSet();
            arrayList3.clear();
            arrayList2.clear();
            arrayList.clear();
            this.f2414l = null;
            s7.g gVar = this.f2415m;
            if (gVar != null) {
                gVar.w(null);
            }
            this.f2415m = null;
            this.f2416n = null;
            return null;
        }
        d.j0 j0Var = this.f2416n;
        v1 v1Var = v1.f2643x;
        v1 v1Var2 = v1.f2640u;
        if (j0Var == null) {
            s7.x0 x0Var = this.f2405c;
            g gVar2 = this.f2403a;
            if (x0Var == null) {
                this.f2408f = new LinkedHashSet();
                arrayList3.clear();
                if (gVar2.d()) {
                    v1Var2 = v1.f2641v;
                }
            } else {
                v1Var2 = ((arrayList3.isEmpty() ^ true) || (this.f2408f.isEmpty() ^ true) || (arrayList2.isEmpty() ^ true) || (arrayList.isEmpty() ^ true) || gVar2.d()) ? v1Var : v1.f2642w;
            }
        }
        p0Var.k(v1Var2);
        if (v1Var2 != v1Var) {
            return null;
        }
        s7.g gVar3 = this.f2415m;
        this.f2415m = null;
        return gVar3;
    }

    public final boolean w() {
        boolean z;
        synchronized (this.f2404b) {
            z = true;
            if (!(!this.f2408f.isEmpty()) && !(!this.f2409g.isEmpty()) && !this.f2403a.d()) {
                z = false;
            }
        }
        return z;
    }

    public final void x() {
        synchronized (this.f2404b) {
            ArrayList arrayList = this.f2411i;
            if (arrayList.size() > 0) {
                a2.a.v(arrayList.get(0));
                throw null;
            }
        }
    }

    public final List y(List list, d0.c cVar) {
        l0.c cVarZ;
        ArrayList arrayList;
        HashMap map = new HashMap(list.size());
        if (list.size() > 0) {
            a2.a.v(list.get(0));
            throw null;
        }
        for (Map.Entry entry : map.entrySet()) {
            n0 n0Var = (n0) entry.getKey();
            List list2 = (List) entry.getValue();
            e0.E(!((j0) n0Var).G.C);
            p0 p0Var = new p0(2, n0Var);
            r.p pVar = new r.p(n0Var, 13, cVar);
            l0.i iVarI = l0.o.i();
            l0.c cVar2 = iVarI instanceof l0.c ? (l0.c) iVarI : null;
            if (cVar2 == null || (cVarZ = cVar2.z(p0Var, pVar)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot".toString());
            }
            try {
                l0.i iVarI2 = cVarZ.i();
                try {
                    synchronized (this.f2404b) {
                        arrayList = new ArrayList(list2.size());
                        if (list2.size() > 0) {
                            a2.a.v(list2.get(0));
                            throw null;
                        }
                    }
                    ((j0) n0Var).p(arrayList);
                    l0.i.o(iVarI2);
                    t(cVarZ);
                } catch (Throwable th) {
                    l0.i.o(iVarI2);
                    throw th;
                }
            } catch (Throwable th2) {
                t(cVarZ);
                throw th2;
            }
        }
        return z6.o.S0(map.keySet());
    }

    public final void z(Exception exc, n0 n0Var, boolean z) throws Exception {
        Object obj = f2402t.get();
        v4.d.l(obj, "_hotReloadEnabled.get()");
        if (!((Boolean) obj).booleanValue() || (exc instanceof k)) {
            throw exc;
        }
        synchronized (this.f2404b) {
            try {
                int i9 = c.f2421a;
                Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", exc);
                this.f2410h.clear();
                this.f2409g.clear();
                this.f2408f = new LinkedHashSet();
                this.f2411i.clear();
                this.f2412j.clear();
                this.f2413k.clear();
                this.f2416n = new d.j0(z, exc);
                if (n0Var != null) {
                    ArrayList arrayList = this.f2414l;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        this.f2414l = arrayList;
                    }
                    if (!arrayList.contains(n0Var)) {
                        arrayList.add(n0Var);
                    }
                    this.f2407e.remove(n0Var);
                }
                v();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
