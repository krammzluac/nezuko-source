// [reconstructed] Original obfuscated name: c0.d0
// [reconstructed] Recovered name: androidx.compose.runtime.ComposerImpl (confidence: Tinggi)
// [reconstructed] Evidence: string `null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl`, `createNode()/emitNode()/useNode()`, `Compose:recompose`, `Invalid restart scope`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package androidx.compose.runtime;

import android.os.Trace;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ComposerImpl implements m {
    public int A;
    public final r2 B;
    public boolean C;
    public h2 D;
    public i2 E;
    public l2 F;
    public boolean G;
    public e0.e H;
    public ArrayList I;
    public d J;
    public final ArrayList K;
    public boolean L;
    public int M;
    public int N;
    public final r2 O;
    public int P;
    public boolean Q;
    public final boolean R;
    public final a1 S;
    public final r2 T;
    public int U;
    public int V;
    public int W;
    public int X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f2429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g0 f2430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i2 f2431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f2432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f2433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f2434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n0 f2435g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r2 f2436h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public q1 f2437i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2438j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a1 f2439k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2440l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a1 f2441m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f2442n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public HashMap f2443o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f2444p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2445q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList f2446r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final a1 f2447s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public e0.e f2448t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final d.g0 f2449u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f2450v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final a1 f2451w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f2452x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f2453y;
    public int z;

    public ComposerImpl(a aVar, g0 g0Var, i2 i2Var, HashSet hashSet, ArrayList arrayList, ArrayList arrayList2, n0 n0Var) {
        recovered.v4.DiDalamnyaXLong.m(n0Var, "composition");
        this.f2429a = aVar;
        this.f2430b = g0Var;
        this.f2431c = i2Var;
        this.f2432d = hashSet;
        this.f2433e = arrayList;
        this.f2434f = arrayList2;
        this.f2435g = n0Var;
        this.f2436h = new r2();
        this.f2439k = new a1();
        this.f2441m = new a1();
        this.f2446r = new ArrayList();
        this.f2447s = new a1();
        g0.c cVar = g0.c.f4432u;
        this.f2448t = j6.d.f();
        this.f2449u = new d.g0();
        this.f2451w = new a1();
        this.f2453y = -1;
        l0.o.i();
        this.B = new r2();
        h2 h2VarF = i2Var.f();
        h2VarF.c();
        this.D = h2VarF;
        i2 i2Var2 = new i2();
        this.E = i2Var2;
        l2 l2VarG = i2Var2.g();
        l2VarG.f();
        this.F = l2VarG;
        h2 h2VarF2 = this.E.f();
        try {
            d dVarA = h2VarF2.a(0);
            h2VarF2.c();
            this.J = dVarA;
            this.K = new ArrayList();
            this.O = new r2();
            this.R = true;
            this.S = new a1();
            this.T = new r2();
            this.U = -1;
            this.V = -1;
            this.W = -1;
        } catch (Throwable th) {
            h2VarF2.c();
            throw th;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0094 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int N(d0 d0Var, int i9, boolean z, int i10) {
        h2 h2Var = d0Var.D;
        int[] iArr = h2Var.f2492b;
        int i11 = i9 * 5;
        if (!((iArr[i11 + 1] & 134217728) != 0)) {
            if (!e0.e(iArr, i9)) {
                return e0.k(d0Var.D.f2492b, i9);
            }
            int iF = e0.f(d0Var.D.f2492b, i9) + i9;
            int iF2 = i9 + 1;
            int iN = 0;
            while (iF2 < iF) {
                boolean zI = e0.i(d0Var.D.f2492b, iF2);
                if (zI) {
                    d0Var.C();
                    d0Var.O.b(d0Var.D.h(iF2));
                }
                iN += N(d0Var, iF2, zI || z, zI ? 0 : i10 + iN);
                if (zI) {
                    d0Var.C();
                    d0Var.K();
                }
                iF2 += e0.f(d0Var.D.f2492b, iF2);
            }
            return iN;
        }
        int i12 = iArr[i11];
        Object objI = h2Var.i(iArr, i9);
        if (i12 != 206 || !recovered.v4.DiDalamnyaXLong.c(objI, e0.f2463f)) {
            return e0.k(d0Var.D.f2492b, i9);
        }
        Object objG = d0Var.D.g(i9, 0);
        n nVar = objG instanceof n ? (n) objG : null;
        if (nVar != null) {
            for (d0 d0Var2 : nVar.f2560a.f2571d) {
                i2 i2Var = d0Var2.f2431c;
                if (i2Var.f2511t > 0 && e0.e(i2Var.f2510s, 0)) {
                    ArrayList arrayList = new ArrayList();
                    d0Var2.I = arrayList;
                    h2 h2VarF = i2Var.f();
                    d0Var2.D = h2VarF;
                    List list = d0Var2.f2433e;
                    try {
                        d0Var2.f2433e = arrayList;
                        d0Var2.M(0);
                        d0Var2.E();
                        if (d0Var2.Q) {
                            d0Var2.H(recovered.w.RoundedCornerShapeFactory2651y);
                            if (d0Var2.Q) {
                                w wVar = recovered.w.RoundedCornerShapeFactory2648v;
                                d0Var2.D(false);
                                d0Var2.H(wVar);
                                d0Var2.Q = false;
                            }
                        }
                        d0Var2.f2433e = list;
                        h2VarF.c();
                    } catch (Throwable th) {
                        d0Var2.f2433e = list;
                        throw th;
                    }
                }
            }
        }
        return e0.k(d0Var.D.f2492b, i9);
    }

    public static final void z(l2 l2Var, e eVar, int i9) {
        while (true) {
            int i10 = l2Var.f2555s;
            if (i9 > i10 && i9 < l2Var.f2543g) {
                return;
            }
            if (i10 == 0 && i9 == 0) {
                return;
            }
            l2Var.F();
            if (e0.i(l2Var.f2538b, l2Var.p(l2Var.f2555s))) {
                eVar.e();
            }
            l2Var.j();
        }
    }

    public final Object A() {
        Object obj;
        int i9;
        boolean z = this.L;
        recovered.s5.CaseComposerEmptySentinel eVar = l.f2533s;
        if (z) {
            if (!this.f2445q) {
                return eVar;
            }
            e0.q("A call to createNode(), emitNode() or useNode() expected".toString());
            throw null;
        }
        h2 h2Var = this.D;
        if (h2Var.f2500j > 0 || (i9 = h2Var.f2501k) >= h2Var.f2502l) {
            obj = eVar;
        } else {
            h2Var.f2501k = i9 + 1;
            obj = h2Var.f2494d[i9];
        }
        return this.f2452x ? eVar : obj;
    }

    public final void B() {
        r2 r2Var = this.O;
        int i9 = 1;
        if (!r2Var.f2608a.isEmpty()) {
            ArrayList arrayList = r2Var.f2608a;
            int size = arrayList.size();
            Object[] objArr = new Object[size];
            for (int i10 = 0; i10 < size; i10++) {
                objArr[i10] = arrayList.get(i10);
            }
            H(new b0(i9, objArr));
            arrayList.clear();
        }
    }

    public final void C() {
        kotlin.jvm.functions.Function3 yVar;
        int i9 = this.X;
        this.X = 0;
        if (i9 > 0) {
            int i10 = this.U;
            if (i10 >= 0) {
                this.U = -1;
                yVar = new x(i10, i9);
            } else {
                int i11 = this.V;
                this.V = -1;
                int i12 = this.W;
                this.W = -1;
                yVar = new y(i11, i12, i9);
            }
            E();
            B();
            H(yVar);
        }
    }

    public final void D(boolean z) {
        int i9 = z ? this.D.f2499i : this.D.f2497g;
        int i10 = i9 - this.P;
        if (i10 < 0) {
            e0.q("Tried to seek backward".toString());
            throw null;
        }
        if (i10 > 0) {
            H(new z(i10, 0));
            this.P = i9;
        }
    }

    public final void E() {
        int i9 = this.N;
        if (i9 > 0) {
            this.N = 0;
            H(new z(i9, 1));
        }
    }

    public final boolean F(d0.b bVar) {
        recovered.v4.DiDalamnyaXLong.m(bVar, "invalidationsRequested");
        if (!this.f2433e.isEmpty()) {
            e0.q("Expected applyChanges() to have been called".toString());
            throw null;
        }
        if (bVar.f3792a <= 0 && !(!this.f2446r.isEmpty())) {
            return false;
        }
        n(bVar, null);
        return !this.f2433e.isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0038  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0191  */
    /* JADX WARN: Code duplicated, block: B:88:0x019a  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a5  */
    public final void G() {
        b1 b1Var;
        boolean z;
        d0.a aVar;
        int iU;
        b1 b1Var2;
        kotlin.Unit lVar;
        boolean z8 = this.C;
        this.C = true;
        h2 h2Var = this.D;
        int i9 = h2Var.f2499i;
        int iF = e0.f(h2Var.f2492b, i9) + i9;
        int i10 = this.f2438j;
        int i11 = this.M;
        int i12 = this.f2440l;
        ArrayList arrayList = this.f2446r;
        int iU2 = e0.u(this.D.f2497g, arrayList);
        if (iU2 < 0) {
            iU2 = -(iU2 + 1);
        }
        if (iU2 < arrayList.size()) {
            b1Var = (b1) arrayList.get(iU2);
            if (b1Var.f2399b >= iF) {
                b1Var = null;
            }
        } else {
            b1Var = null;
        }
        int i13 = i9;
        boolean z9 = false;
        while (b1Var != null) {
            int i14 = b1Var.f2399b;
            int iU3 = e0.u(i14, arrayList);
            if (iU3 >= 0) {
            }
            d0.c cVar = b1Var.f2400c;
            u1 u1Var = b1Var.f2398a;
            if (cVar == null) {
                u1Var.getClass();
            } else {
                d0.b bVar = u1Var.f2635g;
                if (bVar != null && cVar.f3795s > 0) {
                    if (!cVar.isEmpty()) {
                        Iterator it = cVar.iterator();
                        while (true) {
                            o.m mVar = (o.m) it;
                            if (mVar.hasNext()) {
                                Object next = mVar.next();
                                if (next instanceof t0) {
                                    t0 t0Var = (t0) next;
                                    o2 o2Var = t0Var.f2620t;
                                    if (o2Var == null) {
                                        o2Var = v2.f2645a;
                                    }
                                    Iterator it2 = it;
                                    if (o2Var.a(t0Var.c(), bVar.c(t0Var))) {
                                        it = it2;
                                    }
                                }
                            }
                        }
                    }
                    r2 r2Var = this.B;
                    r2Var.b(u1Var);
                    j0 j0Var = u1Var.f2630b;
                    if (j0Var == null || (aVar = u1Var.f2634f) == null) {
                        z = z8;
                    } else {
                        u1Var.a(true);
                        try {
                            int i15 = aVar.f3789a;
                            int i16 = 0;
                            while (i16 < i15) {
                                int i17 = i15;
                                Object obj = aVar.f3790b[i16];
                                boolean z10 = z8;
                                recovered.v4.DiDalamnyaXLong.k(obj, "null cannot be cast to non-null type kotlin.Any");
                                int i18 = aVar.f3791c[i16];
                                j0Var.v(obj);
                                i16++;
                                i15 = i17;
                                z8 = z10;
                            }
                            z = z8;
                            u1Var.a(false);
                        } catch (Throwable th) {
                            u1Var.a(false);
                            throw th;
                        }
                    }
                    r2Var.a();
                }
                iU = e0.u(this.D.f2497g, arrayList);
                if (iU < 0) {
                    iU = -(iU + 1);
                }
                if (iU < arrayList.size()) {
                    b1Var2 = (b1) arrayList.get(iU);
                    if (b1Var2.f2399b < iF) {
                        b1Var2 = null;
                    }
                } else {
                    b1Var2 = null;
                }
                b1Var = b1Var2;
                z8 = z;
            }
            z = z8;
            this.D.j(i14);
            int i19 = this.D.f2497g;
            L(i13, i19, i9);
            int iL = e0.l(this.D.f2492b, i19);
            while (iL != i9 && !e0.i(this.D.f2492b, iL)) {
                iL = e0.l(this.D.f2492b, iL);
            }
            int iF0 = e0.i(this.D.f2492b, iL) ? 0 : i10;
            if (iL != i19) {
                int iF1 = (f0(iL) - e0.k(this.D.f2492b, i19)) + iF0;
                while (iF0 < iF1 && iL != i14) {
                    iL++;
                    while (true) {
                        if (iL >= i14) {
                            break;
                        }
                        int iF2 = e0.f(this.D.f2492b, iL) + iL;
                        if (i14 >= iF2) {
                            iF0 += f0(iL);
                            iL = iF2;
                        }
                    }
                }
            }
            this.f2438j = iF0;
            this.M = j(e0.l(this.D.f2492b, i19), i9, i11);
            this.H = null;
            u1Var.getClass();
            kotlin.jvm.functions.Function2 eVar = u1Var.f2632d;
            if (eVar != null) {
                eVar.invoke(this, 1);
                lVar = kotlin.Unit.f10897a;
            } else {
                lVar = null;
            }
            if (lVar == null) {
                throw new IllegalStateException("Invalid restart scope".toString());
            }
            this.H = null;
            h2 h2Var2 = this.D;
            int iF3 = e0.f(h2Var2.f2492b, i9) + i9;
            int i20 = h2Var2.f2497g;
            if (i20 < i9 || i20 > iF3) {
                e0.q(("Index " + i9 + " is not a parent of " + i20).toString());
                throw null;
            }
            h2Var2.f2499i = i9;
            h2Var2.f2498h = iF3;
            h2Var2.f2501k = 0;
            h2Var2.f2502l = 0;
            i13 = i19;
            z9 = true;
            iU = e0.u(this.D.f2497g, arrayList);
            if (iU < 0) {
                iU = -(iU + 1);
            }
            if (iU < arrayList.size()) {
                b1Var2 = (b1) arrayList.get(iU);
                if (b1Var2.f2399b < iF) {
                    b1Var2 = null;
                }
            } else {
                b1Var2 = null;
            }
            b1Var = b1Var2;
            z8 = z;
        }
        boolean z11 = z8;
        if (z9) {
            L(i13, i9, i9);
            this.D.l();
            int iF4 = f0(i9);
            this.f2438j = i10 + iF4;
            this.f2440l = i12 + iF4;
        } else {
            O();
        }
        this.M = i11;
        this.C = z11;
    }

    public final void H(kotlin.jvm.functions.Function3 fVar) {
        this.f2433e.add(fVar);
    }

    public final void I() {
        M(this.D.f2497g);
        w wVar = recovered.w.RoundedCornerShapeFactory2649w;
        D(false);
        h2 h2Var = this.D;
        if (h2Var.f2493c > 0) {
            int i9 = h2Var.f2499i;
            a1 a1Var = this.S;
            int i10 = a1Var.f2387c;
            if ((i10 > 0 ? a1Var.f2386b[i10 - 1] : -2) != i9) {
                if (!this.Q && this.R) {
                    w wVar2 = w.z;
                    D(false);
                    H(wVar2);
                    this.Q = true;
                }
                if (i9 > 0) {
                    d dVarA = h2Var.a(i9);
                    a1Var.b(i9);
                    b0 b0Var = new b0(2, dVarA);
                    D(false);
                    H(b0Var);
                }
            }
        }
        H(wVar);
        int i11 = this.P;
        h2 h2Var2 = this.D;
        this.P = e0.f(h2Var2.f2492b, h2Var2.f2497g) + i11;
    }

    public final void J(int i9, int i10) {
        if (i10 > 0) {
            if (i9 < 0) {
                e0.q(("Invalid remove index " + i9).toString());
                throw null;
            }
            if (this.U == i9) {
                this.X += i10;
                return;
            }
            C();
            this.U = i9;
            this.X = i10;
        }
    }

    public final void K() {
        r2 r2Var = this.O;
        if (!r2Var.f2608a.isEmpty()) {
            r2Var.a();
        } else {
            this.N++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0004  */
    public final void L(int i9, int i10, int i11) {
        h2 h2Var = this.D;
        if (i9 == i10) {
            i11 = i9;
        } else if (i9 != i11 && i10 != i11) {
            if (e0.l(h2Var.f2492b, i9) == i10) {
                i11 = i10;
            } else {
                int[] iArr = h2Var.f2492b;
                if (e0.l(iArr, i10) == i9) {
                    i11 = i9;
                } else {
                    int i12 = iArr[(i9 * 5) + 2];
                    if (i12 == iArr[(i10 * 5) + 2]) {
                        i11 = i12;
                    } else {
                        int iL = i9;
                        int i13 = 0;
                        while (iL > 0 && iL != i11) {
                            iL = e0.l(iArr, iL);
                            i13++;
                        }
                        int iL2 = i10;
                        int i14 = 0;
                        while (iL2 > 0 && iL2 != i11) {
                            iL2 = e0.l(iArr, iL2);
                            i14++;
                        }
                        int i15 = i13 - i14;
                        int i16 = i9;
                        for (int i17 = 0; i17 < i15; i17++) {
                            i16 = iArr[(i16 * 5) + 2];
                        }
                        int i18 = i14 - i13;
                        int i19 = i10;
                        for (int i20 = 0; i20 < i18; i20++) {
                            i19 = iArr[(i19 * 5) + 2];
                        }
                        i11 = i16;
                        for (int i21 = i19; i11 != i21; i21 = iArr[(i21 * 5) + 2]) {
                            i11 = iArr[(i11 * 5) + 2];
                        }
                    }
                }
            }
        }
        while (i9 > 0 && i9 != i11) {
            if (e0.i(h2Var.f2492b, i9)) {
                K();
            }
            i9 = e0.l(h2Var.f2492b, i9);
        }
        o(i10, i11);
    }

    public final void M(int i9) {
        N(this, i9, false, 0);
        C();
    }

    public final void O() {
        h2 h2Var = this.D;
        int i9 = h2Var.f2499i;
        this.f2440l = i9 >= 0 ? e0.k(h2Var.f2492b, i9) : 0;
        this.D.l();
    }

    public final void P() {
        if (this.f2440l != 0) {
            e0.q("No nodes can be emitted before calling skipAndEndGroup".toString());
            throw null;
        }
        u1 u1VarV = v();
        if (u1VarV != null) {
            u1VarV.f2629a |= 16;
        }
        if (this.f2446r.isEmpty()) {
            O();
        } else {
            G();
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:46:0x00af  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:66:0x0116  */
    /* JADX WARN: Code duplicated, block: B:78:0x0144  */
    public final void Q(int i9, int i10, Object obj, Object obj2) {
        q1 q1Var;
        Object next;
        h2 h2Var;
        ArrayList arrayList;
        int i11;
        int[] iArr;
        int iK;
        Object obj3 = obj;
        if (!(!this.f2445q)) {
            e0.q("A call to createNode(), emitNode() or useNode() expected".toString());
            throw null;
        }
        Z(obj3, i9, obj2);
        boolean z = i10 != 0;
        boolean z8 = this.L;
        recovered.s5.CaseComposerEmptySentinel eVar = l.f2533s;
        if (z8) {
            this.D.f2500j++;
            l2 l2Var = this.F;
            int i12 = l2Var.f2554r;
            if (z) {
                l2Var.J(i9, eVar, true, eVar);
            } else if (obj2 != null) {
                if (obj3 == null) {
                    obj3 = eVar;
                }
                l2Var.J(i9, obj3, false, obj2);
            } else {
                if (obj3 == null) {
                    obj3 = eVar;
                }
                l2Var.J(i9, obj3, false, eVar);
            }
            q1 q1Var2 = this.f2437i;
            if (q1Var2 != null) {
                int i13 = (-2) - i12;
                d1 d1Var = new d1(i9, i13, -1, -1);
                q1Var2.f2594e.put(Integer.valueOf(i13), new y0(-1, this.f2438j - q1Var2.f2591b, 0));
                q1Var2.f2593d.add(d1Var);
            }
            u(z, null);
            return;
        }
        boolean z9 = i10 == 1 && this.f2452x;
        if (this.f2437i == null) {
            int iF = this.D.f();
            if (z9 || iF != i9) {
                h2Var = this.D;
                h2Var.getClass();
                arrayList = new ArrayList();
                if (h2Var.f2500j <= 0) {
                    i11 = h2Var.f2497g;
                    while (i11 < h2Var.f2498h) {
                        int i14 = i11 * 5;
                        iArr = h2Var.f2492b;
                        int i15 = iArr[i14];
                        Object objI = h2Var.i(iArr, i11);
                        if (e0.i(iArr, i11)) {
                            iK = 1;
                        } else {
                            iK = e0.k(iArr, i11);
                        }
                        arrayList.add(new d1(i15, i11, iK, objI));
                        i11 += iArr[i14 + 3];
                    }
                }
                this.f2437i = new q1(this.f2438j, arrayList);
            } else {
                h2 h2Var2 = this.D;
                int i16 = h2Var2.f2497g;
                if (recovered.v4.DiDalamnyaXLong.c(obj3, i16 < h2Var2.f2498h ? h2Var2.i(h2Var2.f2492b, i16) : null)) {
                    T(obj2, z);
                } else {
                    h2Var = this.D;
                    h2Var.getClass();
                    arrayList = new ArrayList();
                    if (h2Var.f2500j <= 0) {
                        i11 = h2Var.f2497g;
                        while (i11 < h2Var.f2498h) {
                            int i17 = i11 * 5;
                            iArr = h2Var.f2492b;
                            int i18 = iArr[i17];
                            Object objI2 = h2Var.i(iArr, i11);
                            if (e0.i(iArr, i11)) {
                                iK = 1;
                            } else {
                                iK = e0.k(iArr, i11);
                            }
                            arrayList.add(new d1(i18, i11, iK, objI2));
                            i11 += iArr[i17 + 3];
                        }
                    }
                    this.f2437i = new q1(this.f2438j, arrayList);
                }
            }
        }
        q1 q1Var3 = this.f2437i;
        if (q1Var3 == null) {
            q1Var = null;
        } else {
            Object c1Var = obj3 != null ? new c1(Integer.valueOf(i9), obj3) : Integer.valueOf(i9);
            HashMap map = (HashMap) q1Var3.f2595f.getValue();
            Collection collection = (LinkedHashSet) map.get(c1Var);
            if (collection == null) {
                next = null;
            } else {
                if (collection instanceof List) {
                    List list = (List) collection;
                    if (list.isEmpty()) {
                        next = null;
                    } else {
                        next = list.get(0);
                    }
                } else {
                    Iterator it = collection.iterator();
                    if (it.hasNext()) {
                        next = it.next();
                    } else {
                        next = null;
                    }
                }
                if (next != null) {
                    LinkedHashSet linkedHashSet = (LinkedHashSet) map.get(c1Var);
                    if (linkedHashSet != null) {
                        linkedHashSet.remove(next);
                        if (linkedHashSet.isEmpty()) {
                            map.remove(c1Var);
                        }
                    }
                } else {
                    next = null;
                }
            }
            d1 d1Var2 = (d1) next;
            HashMap map2 = q1Var3.f2594e;
            ArrayList arrayList2 = q1Var3.f2593d;
            int i19 = q1Var3.f2591b;
            if (z9 || d1Var2 == null) {
                this.D.f2500j++;
                this.L = true;
                this.H = null;
                if (this.F.f2556t) {
                    l2 l2VarG = this.E.g();
                    this.F = l2VarG;
                    l2VarG.F();
                    this.G = false;
                    this.H = null;
                }
                this.F.e();
                l2 l2Var2 = this.F;
                int i20 = l2Var2.f2554r;
                if (z) {
                    l2Var2.J(i9, eVar, true, eVar);
                } else if (obj2 != null) {
                    if (obj3 == null) {
                        obj3 = eVar;
                    }
                    l2Var2.J(i9, obj3, false, obj2);
                } else {
                    if (obj3 == null) {
                        obj3 = eVar;
                    }
                    l2Var2.J(i9, obj3, false, eVar);
                }
                this.J = this.F.b(i20);
                int i21 = (-2) - i20;
                d1 d1Var3 = new d1(i9, i21, -1, -1);
                map2.put(Integer.valueOf(i21), new y0(-1, this.f2438j - i19, 0));
                arrayList2.add(d1Var3);
                q1Var = new q1(z ? 0 : this.f2438j, new ArrayList());
            } else {
                arrayList2.add(d1Var2);
                this.f2438j = q1Var3.a(d1Var2) + i19;
                int i22 = d1Var2.f2456c;
                y0 y0Var = (y0) map2.get(Integer.valueOf(i22));
                int i23 = y0Var != null ? y0Var.f2664a : -1;
                int i24 = q1Var3.f2592c;
                int i25 = i23 - i24;
                if (i23 > i24) {
                    Collection<y0> collectionValues = map2.values();
                    recovered.v4.DiDalamnyaXLong.l(collectionValues, "groupInfos.values");
                    for (y0 y0Var2 : collectionValues) {
                        int i26 = y0Var2.f2664a;
                        if (i26 == i23) {
                            y0Var2.f2664a = i24;
                        } else if (i24 <= i26 && i26 < i23) {
                            y0Var2.f2664a = i26 + 1;
                        }
                    }
                } else if (i24 > i23) {
                    Collection<y0> collectionValues2 = map2.values();
                    recovered.v4.DiDalamnyaXLong.l(collectionValues2, "groupInfos.values");
                    for (y0 y0Var3 : collectionValues2) {
                        int i27 = y0Var3.f2664a;
                        if (i27 == i23) {
                            y0Var3.f2664a = i24;
                        } else if (i23 + 1 <= i27 && i27 < i24) {
                            y0Var3.f2664a = i27 - 1;
                        }
                    }
                }
                h2 h2Var3 = this.D;
                this.P = i22 - (h2Var3.f2497g - this.P);
                h2Var3.j(i22);
                if (i25 > 0) {
                    int i28 = 2;
                    z zVar = new z(i25, i28);
                    D(false);
                    h2 h2Var4 = this.D;
                    if (h2Var4.f2493c > 0) {
                        int i29 = h2Var4.f2499i;
                        a1 a1Var = this.S;
                        int i30 = a1Var.f2387c;
                        if ((i30 > 0 ? a1Var.f2386b[i30 - 1] : -2) != i29) {
                            if (!this.Q && this.R) {
                                w wVar = w.z;
                                D(false);
                                H(wVar);
                                this.Q = true;
                            }
                            if (i29 > 0) {
                                d dVarA = h2Var4.a(i29);
                                a1Var.b(i29);
                                b0 b0Var = new b0(i28, dVarA);
                                D(false);
                                H(b0Var);
                            }
                        }
                    }
                    H(zVar);
                }
                T(obj2, z);
                q1Var = null;
            }
        }
        u(z, q1Var);
    }

    public final void R() {
        Q(-127, 0, null, null);
    }

    public final void S(int i9, l1 l1Var) {
        Q(i9, 0, l1Var, null);
    }

    public final void T(Object obj, boolean z) {
        if (z) {
            h2 h2Var = this.D;
            if (h2Var.f2500j <= 0) {
                if (!e0.i(h2Var.f2492b, h2Var.f2497g)) {
                    throw new IllegalArgumentException("Expected a node group".toString());
                }
                h2Var.m();
                return;
            }
            return;
        }
        if (obj != null && this.D.e() != obj) {
            r rVar = new r(2, obj);
            D(false);
            H(rVar);
        }
        this.D.m();
    }

    public final void U(int i9) {
        Q(i9, 0, null, null);
    }

    public final d0 V(int i9) {
        Object obj;
        u1 u1Var;
        int i10;
        int i11;
        Q(i9, 0, null, null);
        boolean z = this.L;
        r2 r2Var = this.B;
        n0 n0Var = this.f2435g;
        if (z) {
            recovered.v4.DiDalamnyaXLong.k(n0Var, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            u1Var = new u1((j0) n0Var);
            r2Var.b(u1Var);
            e0(u1Var);
            i10 = this.A;
        } else {
            ArrayList arrayList = this.f2446r;
            int iU = e0.u(this.D.f2499i, arrayList);
            b1 b1Var = iU >= 0 ? (b1) arrayList.remove(iU) : null;
            h2 h2Var = this.D;
            int i12 = h2Var.f2500j;
            recovered.s5.CaseComposerEmptySentinel eVar = l.f2533s;
            if (i12 > 0 || (i11 = h2Var.f2501k) >= h2Var.f2502l) {
                obj = eVar;
            } else {
                h2Var.f2501k = i11 + 1;
                obj = h2Var.f2494d[i11];
            }
            if (recovered.v4.DiDalamnyaXLong.c(obj, eVar)) {
                recovered.v4.DiDalamnyaXLong.k(n0Var, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
                u1Var = new u1((j0) n0Var);
                e0(u1Var);
            } else {
                recovered.v4.DiDalamnyaXLong.k(obj, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                u1Var = (u1) obj;
            }
            u1Var.f2629a = b1Var != null ? u1Var.f2629a | 8 : u1Var.f2629a & (-9);
            r2Var.b(u1Var);
            i10 = this.A;
        }
        u1Var.f2633e = i10;
        u1Var.f2629a &= -17;
        return this;
    }

    public final void W() {
        Q(125, 2, null, null);
        this.f2445q = true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.noderecovered.s.CoroutineGestureSlider2tils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void X() {
        Object value;
        i2 i2Var = this.f2431c;
        this.D = i2Var.f();
        Q(100, 0, null, null);
        g0 g0Var = this.f2430b;
        g0Var.k();
        this.f2448t = g0Var.d();
        this.f2451w.b(this.f2450v ? 1 : 0);
        this.f2450v = e(this.f2448t);
        this.H = null;
        if (!this.f2444p) {
            this.f2444p = g0Var.c();
        }
        t2 t2Var = m0.b.f6368a;
        e0.e eVar = this.f2448t;
        recovered.v4.DiDalamnyaXLong.m(eVar, "<this>");
        recovered.v4.DiDalamnyaXLong.m(t2Var, "key");
        if (eVar.containsKey(t2Var)) {
            s2 s2Var = (s2) eVar.get(t2Var);
            value = s2Var != null ? s2Var.getValue() : null;
        } else {
            value = t2Var.f2535a.f2484s.getValue();
        }
        Set set = (Set) value;
        if (set != null) {
            set.add(i2Var);
            g0Var.i(set);
        }
        Q(g0Var.e(), 0, null, null);
    }

    public final boolean Y(u1 u1Var, Object obj) {
        recovered.v4.DiDalamnyaXLong.m(u1Var, "scope");
        d dVar = u1Var.f2631c;
        if (dVar == null) {
            return false;
        }
        i2 i2Var = this.f2431c;
        recovered.v4.DiDalamnyaXLong.m(i2Var, "slots");
        int iB = i2Var.b(dVar);
        if (!this.C || iB < this.D.f2497g) {
            return false;
        }
        ArrayList arrayList = this.f2446r;
        int iU = e0.u(iB, arrayList);
        d0.c cVar = null;
        if (iU < 0) {
            int i9 = -(iU + 1);
            if (obj != null) {
                cVar = new d0.c();
                cVar.add(obj);
            }
            arrayList.add(i9, new b1(u1Var, iB, cVar));
        } else if (obj == null) {
            ((b1) arrayList.get(iU)).f2400c = null;
        } else {
            d0.c cVar2 = ((b1) arrayList.get(iU)).f2400c;
            if (cVar2 != null) {
                cVar2.add(obj);
            }
        }
        return true;
    }

    public final void Z(Object obj, int i9, Object obj2) {
        int iOrdinal;
        int iRotateLeft;
        if (obj == null) {
            if (obj2 == null || i9 != 207 || recovered.v4.DiDalamnyaXLong.c(obj2, l.f2533s)) {
                iRotateLeft = Integer.rotateLeft(this.M, 3) ^ i9;
            } else {
                iOrdinal = obj2.hashCode();
            }
            this.M = iRotateLeft;
        }
        iOrdinal = obj instanceof Enum ? ((Enum) obj).ordinal() : obj.hashCode();
        iRotateLeft = iOrdinal ^ Integer.rotateLeft(this.M, 3);
        this.M = iRotateLeft;
    }

    public final void a() {
        h();
        this.f2436h.f2608a.clear();
        this.f2439k.f2387c = 0;
        this.f2441m.f2387c = 0;
        this.f2447s.f2387c = 0;
        this.f2451recovered.w.RoundedCornerShapeFactory2387c = 0;
        ((SparseArray) this.f2449u.f3661t).clear();
        h2 h2Var = this.D;
        if (!h2Var.f2496f) {
            h2Var.c();
        }
        l2 l2Var = this.F;
        if (!l2Var.f2556t) {
            l2Var.f();
        }
        e0.E(this.F.f2556t);
        i2 i2Var = new i2();
        this.E = i2Var;
        l2 l2VarG = i2Var.g();
        l2VarG.f();
        this.F = l2VarG;
        this.M = 0;
        this.z = 0;
        this.f2445q = false;
        this.L = false;
        this.f2452x = false;
        this.C = false;
    }

    public final void a0(Object obj, int i9, Object obj2) {
        int iOrdinal;
        int i10;
        if (obj == null) {
            if (obj2 == null || i9 != 207 || recovered.v4.DiDalamnyaXLong.c(obj2, l.f2533s)) {
                i10 = this.M ^ i9;
            } else {
                iOrdinal = obj2.hashCode();
            }
            this.M = Integer.rotateRight(i10, 3);
        }
        iOrdinal = obj instanceof Enum ? ((Enum) obj).ordinal() : obj.hashCode();
        i10 = iOrdinal ^ this.M;
        this.M = Integer.rotateRight(i10, 3);
    }

    public final boolean b(float f9) {
        Object objA = A();
        if ((objA instanceof Float) && f9 == ((Number) objA).floatValue()) {
            return false;
        }
        e0(Float.valueOf(f9));
        return true;
    }

    public final void b0(int i9, int i10) {
        if (f0(i9) != i10) {
            if (i9 < 0) {
                HashMap map = this.f2443o;
                if (map == null) {
                    map = new HashMap();
                    this.f2443o = map;
                }
                map.put(Integer.valueOf(i9), Integer.valueOf(i10));
                return;
            }
            int[] iArr = this.f2442n;
            if (iArr == null) {
                int i11 = this.D.f2493c;
                int[] iArr2 = new int[i11];
                Arrays.fill(iArr2, 0, i11, -1);
                this.f2442n = iArr2;
                iArr = iArr2;
            }
            iArr[i9] = i10;
        }
    }

    public final boolean c(int i9) {
        Object objA = A();
        if ((objA instanceof Integer) && i9 == ((Number) objA).intValue()) {
            return false;
        }
        e0(Integer.valueOf(i9));
        return true;
    }

    public final void c0(int i9, int i10) {
        int iF0 = f0(i9);
        if (iF0 != i10) {
            int i11 = i10 - iF0;
            r2 r2Var = this.f2436h;
            int size = r2Var.f2608a.size() - 1;
            while (i9 != -1) {
                int iF1 = f0(i9) + i11;
                b0(i9, iF1);
                for (int i12 = size; -1 < i12; i12--) {
                    q1 q1Var = (q1) r2Var.f2608a.get(i12);
                    if (q1Var != null && q1Var.b(i9, iF1)) {
                        size = i12 - 1;
                        break;
                    }
                }
                if (i9 < 0) {
                    i9 = this.D.f2499i;
                } else if (e0.i(this.D.f2492b, i9)) {
                    return;
                } else {
                    i9 = e0.l(this.D.f2492b, i9);
                }
            }
        }
    }

    public final boolean d(long j5) {
        Object objA = A();
        if ((objA instanceof Long) && j5 == ((Number) objA).longValue()) {
            return false;
        }
        e0(Long.valueOf(j5));
        return true;
    }

    public final g0.c ComposerImpl(e0.e eVar, e0.e eVar2) {
        g0.c cVar = (g0.c) eVar;
        cVar.getClass();
        g0.e eVar3 = new g0.e(cVar);
        eVar3.putAll(eVar2);
        g0.c cVarA = eVar3.a();
        S(204, e0.f2462e);
        e(cVarA);
        e(eVar2);
        q(false);
        return cVarA;
    }

    public final boolean e(Object obj) {
        if (recovered.v4.DiDalamnyaXLong.c(A(), obj)) {
            return false;
        }
        e0(obj);
        return true;
    }

    public final void e0(Object obj) {
        boolean z = this.L;
        Set set = this.f2432d;
        int i9 = 1;
        if (z) {
            this.F.K(obj);
            if (obj instanceof d2) {
                H(new r(i9, obj));
                set.add(obj);
                return;
            }
            return;
        }
        h2 h2Var = this.D;
        int iN = (h2Var.f2501k - e0.n(h2Var.f2492b, h2Var.f2499i)) - 1;
        if (obj instanceof d2) {
            set.add(obj);
        }
        c0 c0Var = new c0(iN, 0, obj);
        D(true);
        H(c0Var);
    }

    public final boolean f(boolean z) {
        Object objA = A();
        if ((objA instanceof Boolean) && z == ((Boolean) objA).booleanValue()) {
            return false;
        }
        e0(Boolean.valueOf(z));
        return true;
    }

    public final int f0(int i9) {
        int i10;
        Integer num;
        if (i9 >= 0) {
            int[] iArr = this.f2442n;
            return (iArr == null || (i10 = iArr[i9]) < 0) ? e0.k(this.D.f2492b, i9) : i10;
        }
        HashMap map = this.f2443o;
        if (map == null || (num = (Integer) map.get(Integer.valueOf(i9))) == null) {
            return 0;
        }
        return num.intValue();
    }

    public final boolean g(Object obj) {
        if (A() == obj) {
            return false;
        }
        e0(obj);
        return true;
    }

    public final void g0() {
        if (!this.f2445q) {
            e0.q("A call to createNode(), emitNode() or useNode() expected was not expected".toString());
            throw null;
        }
        this.f2445q = false;
        if (!(!this.L)) {
            e0.q("useNode() called while inserting".toString());
            throw null;
        }
        h2 h2Var = this.D;
        Object objH = h2Var.h(h2Var.f2499i);
        this.O.b(objH);
        if (this.f2452x && (objH instanceof j)) {
            w wVar = recovered.w.RoundedCornerShapeFactory2647u;
            E();
            B();
            H(wVar);
        }
    }

    public final void h() {
        this.f2437i = null;
        this.f2438j = 0;
        this.f2440l = 0;
        this.P = 0;
        this.M = 0;
        this.f2445q = false;
        this.Q = false;
        this.S.f2387c = 0;
        this.B.f2608a.clear();
        this.f2442n = null;
        this.f2443o = null;
    }

    public final void i(d0.b bVar, androidx.compose.runtime.internal.ComposableLambdaImpl bVar2) {
        recovered.v4.DiDalamnyaXLong.m(bVar, "invalidationsRequested");
        if (this.f2433e.isEmpty()) {
            n(bVar, bVar2);
        } else {
            e0.q("Expected applyChanges() to have been called".toString());
            throw null;
        }
    }

    public final int j(int i9, int i10, int i11) {
        int iOrdinal;
        Object objB;
        if (i9 == i10) {
            return i11;
        }
        h2 h2Var = this.D;
        boolean zH = e0.h(h2Var.f2492b, i9);
        int[] iArr = h2Var.f2492b;
        if (zH) {
            Object objI = h2Var.i(iArr, i9);
            if (objI != null) {
                iOrdinal = objI instanceof Enum ? ((Enum) objI).ordinal() : objI.hashCode();
            } else {
                iOrdinal = 0;
            }
        } else {
            int iHashCode = iArr[i9 * 5];
            if (iHashCode == 207 && (objB = h2Var.b(iArr, i9)) != null && !recovered.v4.DiDalamnyaXLong.c(objB, l.f2533s)) {
                iHashCode = objB.hashCode();
            }
            iOrdinal = iHashCode;
        }
        return iOrdinal == 126665345 ? iOrdinal : Integer.rotateLeft(j(e0.l(this.D.f2492b, i9), i10, i11), 3) ^ iOrdinal;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0091 A[DONT_INVERT, LOOP:1: B:28:0x0091->B:37:0x00c7, LOOP_START, PHI: r0
      0x0091: PHI (r0v6 int) = (r0v4 int), (r0v7 int) binds: [B:27:0x008f, B:37:0x00c7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d0 A[SYNTHETIC] */
    public final Object k(s1 s1Var) {
        int[] iArr;
        Object obj;
        recovered.v4.DiDalamnyaXLong.m(s1Var, "key");
        e0.e eVar = this.H;
        if (eVar == null) {
            int iL = this.D.f2499i;
            boolean z = this.L;
            l1 l1Var = e0.f2460c;
            if (z && this.G) {
                int iY = this.F.f2555s;
                while (true) {
                    if (iY > 0) {
                        l2 l2Var = this.F;
                        if (l2Var.f2538b[l2Var.p(iY) * 5] == 202) {
                            l2 l2Var2 = this.F;
                            int iP = l2Var2.p(iY);
                            if (e0.h(l2Var2.f2538b, iP)) {
                                Object[] objArr = l2Var2.f2539c;
                                int[] iArr2 = l2Var2.f2538b;
                                int i9 = iP * 5;
                                obj = objArr[e0.s(iArr2[i9 + 1] >> 30) + iArr2[i9 + 4]];
                            } else {
                                obj = null;
                            }
                            if (recovered.v4.DiDalamnyaXLong.c(obj, l1Var)) {
                                l2 l2Var3 = this.F;
                                int iP2 = l2Var3.p(iY);
                                Object obj2 = e0.g(l2Var3.f2538b, iP2) ? l2Var3.f2539c[l2Var3.d(l2Var3.f2538b, iP2)] : l.f2533s;
                                recovered.v4.DiDalamnyaXLong.k(obj2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.State<kotlin.Any?>>{ androidx.compose.runtime.ComposerKt.CompositionLocalMap }");
                                eVar = (e0.e) obj2;
                            }
                        }
                        l2 l2Var4 = this.F;
                        iY = l2Var4.y(l2Var4.f2538b, iY);
                    } else {
                        if (this.D.f2493c > 0) {
                            while (true) {
                                if (iL > 0) {
                                    h2 h2Var = this.D;
                                    iArr = h2Var.f2492b;
                                    if (iArr[iL * 5] == 202) {
                                    }
                                    iL = e0.l(this.D.f2492b, iL);
                                }
                            }
                        }
                        eVar = this.f2448t;
                    }
                    this.H = eVar;
                }
            } else {
                if (this.D.f2493c > 0) {
                    while (true) {
                        if (iL > 0) {
                            h2 h2Var2 = this.D;
                            iArr = h2Var2.f2492b;
                            if (iArr[iL * 5] == 202 || !recovered.v4.DiDalamnyaXLong.c(h2Var2.i(iArr, iL), l1Var)) {
                                iL = e0.l(this.D.f2492b, iL);
                            } else {
                                e0.e eVar2 = (e0.e) ((SparseArray) this.f2449u.f3661t).get(iL);
                                if (eVar2 == null) {
                                    h2 h2Var3 = this.D;
                                    Object objB = h2Var3.b(h2Var3.f2492b, iL);
                                    recovered.v4.DiDalamnyaXLong.k(objB, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.State<kotlin.Any?>>{ androidx.compose.runtime.ComposerKt.CompositionLocalMap }");
                                    eVar2 = (e0.e) objB;
                                }
                                this.H = eVar2;
                                eVar = eVar2;
                            }
                        }
                    }
                }
                eVar = this.f2448t;
                this.H = eVar;
            }
        }
        recovered.v4.DiDalamnyaXLong.m(eVar, "<this>");
        if (!eVar.containsKey(s1Var)) {
            return s1Var.f2535a.f2484s.getValue();
        }
        s2 s2Var = (s2) eVar.get(s1Var);
        if (s2Var != null) {
            return s2Var.getValue();
        }
        return null;
    }

    public final void l(kotlin.jvm.functions.Function0 aVar) {
        recovered.v4.DiDalamnyaXLong.m(aVar, "factory");
        if (!this.f2445q) {
            e0.q("A call to createNode(), emitNode() or useNode() expected was not expected".toString());
            throw null;
        }
        this.f2445q = false;
        if (!this.L) {
            e0.q("createNode() can only be called when inserting".toString());
            throw null;
        }
        a1 a1Var = this.f2439k;
        int i9 = a1Var.f2386b[a1Var.f2387c - 1];
        l2 l2Var = this.F;
        d dVarB = l2Var.b(l2Var.f2555s);
        this.f2440l++;
        this.K.add(new q(aVar, dVarB, i9));
        this.T.b(new c0(i9, 1, dVarB));
    }

    public final void m() {
        Trace.beginSection("Compose:Composer.dispose");
        try {
            this.f2430b.l(this);
            this.B.f2608a.clear();
            this.f2446r.clear();
            this.f2433e.clear();
            ((SparseArray) this.f2449u.f3661t).clear();
            this.f2429a.clear();
        } finally {
            Trace.endSection();
        }
    }

    public final void n(d0.b bVar, androidx.compose.runtime.internal.ComposableLambdaImpl bVar2) {
        int i9 = 1;
        if (!(!this.C)) {
            e0.q("Reentrant composition is not supported".toString());
            throw null;
        }
        Trace.beginSection("Compose:recompose");
        try {
            this.A = l0.o.i().d();
            ((SparseArray) this.f2449u.f3661t).clear();
            int i10 = bVar.f3792a;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                ArrayList arrayList = this.f2446r;
                if (i12 >= i10) {
                    if (arrayList.size() > 1) {
                        z6.l.z0(arrayList, new v(i11));
                    }
                    this.f2438j = 0;
                    this.C = true;
                    try {
                        X();
                        Object objA = A();
                        if (objA != bVar2 && bVar2 != null) {
                            e0(bVar2);
                        }
                        e0.A(new u(this, i11), new u(this, i9), new v.o(bVar2, this, objA, i9));
                        t();
                        this.C = false;
                        arrayList.clear();
                        Trace.endSection();
                        return;
                    } catch (Throwable th) {
                        this.C = false;
                        arrayList.clear();
                        a();
                        throw th;
                    }
                }
                Object obj = ((Object[]) bVar.f3793b)[i12];
                recovered.v4.DiDalamnyaXLong.k(obj, "null cannot be cast to non-null type Key of androidx.compose.runtime.collection.IdentityArrayMap");
                d0.c cVar = (d0.c) ((Object[]) bVar.f3794c)[i12];
                u1 u1Var = (u1) obj;
                d dVar = u1Var.f2631c;
                if (dVar == null) {
                    Trace.endSection();
                    return;
                } else {
                    arrayList.add(new b1(u1Var, dVar.f2428a, cVar));
                    i12++;
                }
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final void o(int i9, int i10) {
        if (i9 <= 0 || i9 == i10) {
            return;
        }
        o(e0.l(this.D.f2492b, i9), i10);
        if (e0.i(this.D.f2492b, i9)) {
            this.O.b(this.D.h(i9));
        }
    }

    public final void p() {
        this.f2452x = this.f2453y >= 0;
    }

    /* JADX WARN: Code duplicated, block: B:137:0x0310  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v24, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v54 */
    public final void q(boolean z) {
        boolean z8;
        ?? r8;
        int i9;
        HashSet hashSet;
        q1 q1Var;
        ArrayList arrayList;
        LinkedHashSet linkedHashSet;
        int i10;
        int i11;
        int i12;
        int i13;
        Object obj;
        if (this.L) {
            l2 l2Var = this.F;
            int i14 = l2Var.f2555s;
            int i15 = l2Var.f2538b[l2Var.p(i14) * 5];
            l2 l2Var2 = this.F;
            int iP = l2Var2.p(i14);
            if (e0.h(l2Var2.f2538b, iP)) {
                Object[] objArr = l2Var2.f2539c;
                int[] iArr = l2Var2.f2538b;
                int i16 = iP * 5;
                obj = objArr[e0.s(iArr[i16 + 1] >> 30) + iArr[i16 + 4]];
            } else {
                obj = null;
            }
            l2 l2Var3 = this.F;
            int iP2 = l2Var3.p(i14);
            a0(obj, i15, e0.g(l2Var3.f2538b, iP2) ? l2Var3.f2539c[l2Var3.d(l2Var3.f2538b, iP2)] : l.f2533s);
        } else {
            h2 h2Var = this.D;
            int i17 = h2Var.f2499i;
            int[] iArr2 = h2Var.f2492b;
            int i18 = iArr2[i17 * 5];
            Object objI = h2Var.i(iArr2, i17);
            h2 h2Var2 = this.D;
            a0(objI, i18, h2Var2.b(h2Var2.f2492b, i17));
        }
        int i19 = this.f2440l;
        q1 q1Var2 = this.f2437i;
        ArrayList arrayList2 = this.f2446r;
        if (q1Var2 != null) {
            List list = q1Var2.f2590a;
            if (list.size() > 0) {
                ArrayList arrayList3 = q1Var2.f2593d;
                recovered.v4.DiDalamnyaXLong.m(arrayList3, "<this>");
                HashSet hashSet2 = new HashSet(arrayList3.size());
                int size = arrayList3.size();
                for (int i20 = 0; i20 < size; i20++) {
                    hashSet2.add(arrayList3.get(i20));
                }
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                int size2 = arrayList3.size();
                int size3 = list.size();
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                while (i21 < size3) {
                    d1 d1Var = (d1) list.get(i21);
                    boolean zContains = hashSet2.contains(d1Var);
                    int i24 = q1Var2.f2591b;
                    if (zContains) {
                        hashSet = hashSet2;
                        if (!linkedHashSet2.contains(d1Var)) {
                            if (i22 < size2) {
                                d1 d1Var2 = (d1) arrayList3.get(i22);
                                HashMap map = q1Var2.f2594e;
                                if (d1Var2 != d1Var) {
                                    int iA = q1Var2.a(d1Var2);
                                    linkedHashSet2.add(d1Var2);
                                    q1Var = q1Var2;
                                    if (iA != i23) {
                                        y0 y0Var = (y0) map.get(Integer.valueOf(d1Var2.f2456c));
                                        int i25 = y0Var != null ? y0Var.f2666c : d1Var2.f2457d;
                                        arrayList = arrayList3;
                                        int i26 = iA + i24;
                                        int i27 = i24 + i23;
                                        linkedHashSet = linkedHashSet2;
                                        if (i25 > 0) {
                                            int i28 = this.X;
                                            i10 = size2;
                                            if (i28 > 0) {
                                                i11 = size3;
                                                if (this.V == i26 - i28 && this.W == i27 - i28) {
                                                    this.X = i28 + i25;
                                                }
                                            } else {
                                                i11 = size3;
                                            }
                                            C();
                                            this.V = i26;
                                            this.W = i27;
                                            this.X = i25;
                                        } else {
                                            i10 = size2;
                                            i11 = size3;
                                        }
                                        if (iA > i23) {
                                            Collection<y0> collectionValues = map.values();
                                            recovered.v4.DiDalamnyaXLong.l(collectionValues, "groupInfos.values");
                                            for (y0 y0Var2 : collectionValues) {
                                                int i29 = y0Var2.f2665b;
                                                if (iA <= i29 && i29 < iA + i25) {
                                                    i13 = (i29 - iA) + i23;
                                                } else if (i23 <= i29 && i29 < iA) {
                                                    i13 = i29 + i25;
                                                }
                                                y0Var2.f2665b = i13;
                                            }
                                        } else if (i23 > iA) {
                                            Collection<y0> collectionValues2 = map.values();
                                            recovered.v4.DiDalamnyaXLong.l(collectionValues2, "groupInfos.values");
                                            for (y0 y0Var3 : collectionValues2) {
                                                int i30 = y0Var3.f2665b;
                                                if (iA <= i30 && i30 < iA + i25) {
                                                    i12 = (i30 - iA) + i23;
                                                } else if (iA + 1 <= i30 && i30 < i23) {
                                                    i12 = i30 - i25;
                                                }
                                                y0Var3.f2665b = i12;
                                            }
                                        }
                                    } else {
                                        arrayList = arrayList3;
                                        linkedHashSet = linkedHashSet2;
                                        i10 = size2;
                                        i11 = size3;
                                    }
                                } else {
                                    q1Var = q1Var2;
                                    arrayList = arrayList3;
                                    linkedHashSet = linkedHashSet2;
                                    i10 = size2;
                                    i11 = size3;
                                    i21++;
                                }
                                i22++;
                                recovered.v4.DiDalamnyaXLong.m(d1Var2, "keyInfo");
                                y0 y0Var4 = (y0) map.get(Integer.valueOf(d1Var2.f2456c));
                                i23 += y0Var4 != null ? y0Var4.f2666c : d1Var2.f2457d;
                                hashSet2 = hashSet;
                                q1Var2 = q1Var;
                                arrayList3 = arrayList;
                                linkedHashSet2 = linkedHashSet;
                                size2 = i10;
                                size3 = i11;
                            }
                        }
                        hashSet2 = hashSet;
                    } else {
                        J(q1Var2.a(d1Var) + i24, d1Var.f2457d);
                        int i31 = d1Var.f2456c;
                        q1Var2.b(i31, 0);
                        h2 h2Var3 = this.D;
                        hashSet = hashSet2;
                        this.P = i31 - (h2Var3.f2497g - this.P);
                        h2Var3.j(i31);
                        I();
                        this.D.k();
                        e0.m(i31, e0.f(this.D.f2492b, i31) + i31, arrayList2);
                    }
                    i21++;
                    hashSet2 = hashSet;
                }
                C();
                if (list.size() > 0) {
                    h2 h2Var4 = this.D;
                    this.P = h2Var4.f2498h - (h2Var4.f2497g - this.P);
                    h2Var4.l();
                }
            }
        }
        int i32 = this.f2438j;
        while (true) {
            h2 h2Var5 = this.D;
            if (h2Var5.f2500j > 0 || (i9 = h2Var5.f2497g) == h2Var5.f2498h) {
                break;
            }
            I();
            J(i32, this.D.k());
            e0.m(i9, this.D.f2497g, arrayList2);
        }
        boolean z9 = this.L;
        a1 a1Var = this.S;
        if (z9) {
            ArrayList arrayList4 = this.K;
            if (z) {
                arrayList4.add(this.T.a());
                i19 = 1;
            }
            h2 h2Var6 = this.D;
            int i33 = h2Var6.f2500j;
            if (i33 <= 0) {
                throw new IllegalArgumentException("Unbalanced begin/end empty".toString());
            }
            h2Var6.f2500j = i33 - 1;
            l2 l2Var4 = this.F;
            int i34 = l2Var4.f2555s;
            l2Var4.j();
            if (this.D.f2500j <= 0) {
                int i35 = (-2) - i34;
                this.F.k();
                this.F.f();
                d dVar = this.J;
                boolean zIsEmpty = arrayList4.isEmpty();
                int i36 = 2;
                w wVar = w.z;
                if (zIsEmpty) {
                    r.p1 p1Var = new r.p1(this.E, 3, dVar);
                    D(false);
                    h2 h2Var7 = this.D;
                    if (h2Var7.f2493c > 0) {
                        int i37 = h2Var7.f2499i;
                        int i38 = a1Var.f2387c;
                        if ((i38 > 0 ? a1Var.f2386b[i38 - 1] : -2) != i37) {
                            if (!this.Q && this.R) {
                                D(false);
                                H(wVar);
                                this.Q = true;
                            }
                            if (i37 > 0) {
                                d dVarA = h2Var7.a(i37);
                                a1Var.b(i37);
                                b0 b0Var = new b0(i36, dVarA);
                                D(false);
                                H(b0Var);
                            }
                        }
                    }
                    H(p1Var);
                    r8 = 0;
                } else {
                    ArrayList arrayListT0 = z6.o.T0(arrayList4);
                    arrayList4.clear();
                    E();
                    B();
                    a0 a0Var = new a0(this.E, dVar, arrayListT0, 0);
                    D(false);
                    h2 h2Var8 = this.D;
                    if (h2Var8.f2493c > 0) {
                        int i39 = h2Var8.f2499i;
                        int i40 = a1Var.f2387c;
                        if ((i40 > 0 ? a1Var.f2386b[i40 - 1] : -2) == i39) {
                            z8 = false;
                        } else {
                            if (!this.Q && this.R) {
                                D(false);
                                H(wVar);
                                this.Q = true;
                            }
                            if (i39 > 0) {
                                d dVarA2 = h2Var8.a(i39);
                                a1Var.b(i39);
                                b0 b0Var2 = new b0(i36, dVarA2);
                                z8 = false;
                                D(false);
                                H(b0Var2);
                            } else {
                                z8 = false;
                            }
                        }
                    } else {
                        z8 = false;
                    }
                    H(a0Var);
                    r8 = z8;
                }
                this.L = r8;
                if (this.f2431c.f2511t != 0) {
                    b0(i35, r8);
                    c0(i35, i19);
                }
            }
        } else {
            if (z) {
                K();
            }
            int i41 = this.D.f2499i;
            int i42 = a1Var.f2387c;
            if (!((i42 > 0 ? a1Var.f2386b[i42 + (-1)] : -1) <= i41)) {
                e0.q("Missed recording an endGroup".toString());
                throw null;
            }
            if ((i42 > 0 ? a1Var.f2386b[i42 - 1] : -1) == i41) {
                a1Var.a();
                w wVar2 = recovered.w.RoundedCornerShapeFactory2648v;
                D(false);
                H(wVar2);
            }
            int i43 = this.D.f2499i;
            if (i19 != f0(i43)) {
                c0(i43, i19);
            }
            if (z) {
                i19 = 1;
            }
            this.D.d();
            C();
        }
        q1 q1Var3 = (q1) this.f2436h.a();
        if (q1Var3 != null && !z9) {
            q1Var3.f2592c++;
        }
        this.f2437i = q1Var3;
        this.f2438j = this.f2439k.a() + i19;
        this.f2440l = this.f2441m.a() + i19;
    }

    public final void r() {
        q(false);
        u1 u1VarV = v();
        if (u1VarV != null) {
            int i9 = u1VarV.f2629a;
            if ((i9 & 1) != 0) {
                u1VarV.f2629a = i9 | 2;
            }
        }
    }

    public final u1 s() {
        d dVarA;
        r.k2 k2Var;
        r2 r2Var = this.B;
        int i9 = 1;
        u1 u1Var = null;
        u1 u1Var2 = r2Var.f2608a.isEmpty() ^ true ? (u1) r2Var.a() : null;
        if (u1Var2 != null) {
            u1Var2.f2629a &= -9;
        }
        if (u1Var2 != null) {
            int i10 = this.A;
            d0.a aVar = u1Var2.f2634f;
            if (aVar != null && (u1Var2.f2629a & 16) == 0) {
                int i11 = aVar.f3789a;
                int i12 = 0;
                while (true) {
                    if (i12 >= i11) {
                        k2Var = null;
                        break;
                    }
                    recovered.v4.DiDalamnyaXLong.k(aVar.f3790b[i12], "null cannot be cast to non-null type kotlin.Any");
                    if (aVar.f3791c[i12] != i10) {
                        k2Var = new r.k2(i10, 3, u1Var2, aVar);
                        break;
                    }
                    i12++;
                }
            } else {
                k2Var = null;
                break;
            }
            if (k2Var != null) {
                H(new r.p1(k2Var, i9, this));
            }
        }
        if (u1Var2 != null) {
            int i13 = u1Var2.f2629a;
            if ((i13 & 16) == 0 && ((1 & i13) != 0 || this.f2444p)) {
                if (u1Var2.f2631c == null) {
                    if (this.L) {
                        l2 l2Var = this.F;
                        dVarA = l2Var.b(l2Var.f2555s);
                    } else {
                        h2 h2Var = this.D;
                        dVarA = h2Var.a(h2Var.f2499i);
                    }
                    u1Var2.f2631c = dVarA;
                }
                u1Var2.f2629a &= -5;
                u1Var = u1Var2;
            }
        }
        q(false);
        return u1Var;
    }

    public final void t() {
        q(false);
        this.f2430b.b();
        q(false);
        if (this.Q) {
            w wVar = recovered.w.RoundedCornerShapeFactory2648v;
            D(false);
            H(wVar);
            this.Q = false;
        }
        E();
        if (!this.f2436h.f2608a.isEmpty()) {
            e0.q("Start/end imbalance".toString());
            throw null;
        }
        if (this.S.f2387c != 0) {
            e0.q("Missed recording an endGroup()".toString());
            throw null;
        }
        h();
        this.D.c();
    }

    public final void u(boolean z, q1 q1Var) {
        this.f2436h.b(this.f2437i);
        this.f2437i = q1Var;
        this.f2439k.b(this.f2438j);
        if (z) {
            this.f2438j = 0;
        }
        this.f2441m.b(this.f2440l);
        this.f2440l = 0;
    }

    public final u1 v() {
        if (this.z == 0) {
            r2 r2Var = this.B;
            if (!r2Var.f2608a.isEmpty()) {
                ArrayList arrayList = r2Var.f2608a;
                return (u1) arrayList.get(arrayList.size() - 1);
            }
        }
        return null;
    }

    public final boolean w() {
        u1 u1VarV;
        return this.f2450v || !((u1VarV = v()) == null || (u1VarV.f2629a & 4) == 0);
    }

    public final boolean x() {
        u1 u1VarV;
        return (this.L || this.f2452x || this.f2450v || (u1VarV = v()) == null || (u1VarV.f2629a & 8) != 0) ? false : true;
    }

    public final void y(ArrayList arrayList) {
        List list = this.f2434f;
        List list2 = this.f2433e;
        try {
            this.f2433e = list;
            H(recovered.w.RoundedCornerShapeFactory2650x);
            if (arrayList.size() <= 0) {
                H(recovered.w.RoundedCornerShapeFactory2646t);
                this.P = 0;
                this.f2433e = list2;
            } else {
                y6.e eVar = (y6.e) arrayList.get(0);
                recovered.a2.StringBuilderConstraintLayoutCompose.v(eVar.f10885s);
                recovered.a2.StringBuilderConstraintLayoutCompose.v(eVar.f10886t);
                throw null;
            }
        } catch (Throwable th) {
            this.f2433e = list2;
            throw th;
        }
    }
}
