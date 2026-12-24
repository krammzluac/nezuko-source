package c0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class l2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i2 f2537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f2538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f2539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f2540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2543g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2544h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2545i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2546j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2547k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2548l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2549m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2550n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final a1 f2551o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final a1 f2552p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final a1 f2553q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2554r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2555s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f2556t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public r1 f2557u;

    public l2(i2 i2Var) {
        v4.d.m(i2Var, "table");
        this.f2537a = i2Var;
        int[] iArr = i2Var.f2510s;
        this.f2538b = iArr;
        Object[] objArr = i2Var.f2512u;
        this.f2539c = objArr;
        this.f2540d = i2Var.z;
        int i9 = i2Var.f2511t;
        this.f2541e = i9;
        this.f2542f = (iArr.length / 5) - i9;
        this.f2543g = i9;
        int i10 = i2Var.f2513v;
        this.f2546j = i10;
        this.f2547k = objArr.length - i10;
        this.f2548l = i9;
        this.f2551o = new a1();
        this.f2552p = new a1();
        this.f2553q = new a1();
        this.f2555s = -1;
    }

    public static int i(int i9, int i10, int i11, int i12) {
        return i9 > i10 ? -(((i12 - i11) - i9) + 1) : i9;
    }

    public static void u(l2 l2Var) {
        int i9 = l2Var.f2555s;
        int iP = l2Var.p(i9);
        int[] iArr = l2Var.f2538b;
        int i10 = (iP * 5) + 1;
        int i11 = iArr[i10];
        if ((i11 & 134217728) != 0) {
            return;
        }
        iArr[i10] = i11 | 134217728;
        if (e0.e(iArr, iP)) {
            return;
        }
        l2Var.M(l2Var.y(l2Var.f2538b, i9));
    }

    public final boolean A() {
        if (this.f2549m != 0) {
            e0.q("Cannot remove group while inserting".toString());
            throw null;
        }
        int i9 = this.f2554r;
        int i10 = this.f2544h;
        int iE = E();
        r1 r1Var = this.f2557u;
        if (r1Var != null) {
            while (true) {
                List list = r1Var.f2607a;
                if (!(!list.isEmpty()) || ((Number) z6.o.E0(list)).intValue() < i9) {
                    break;
                }
                r1Var.k();
            }
        }
        boolean zB = B(i9, this.f2554r - i9);
        C(i10, this.f2544h - i10, i9 - 1);
        this.f2554r = i9;
        this.f2544h = i10;
        this.f2550n -= iE;
        return zB;
    }

    public final boolean B(int i9, int i10) {
        boolean z = false;
        if (i10 > 0) {
            ArrayList arrayList = this.f2540d;
            w(i9);
            if (!arrayList.isEmpty()) {
                int i11 = i9 + i10;
                int iJ = e0.j(this.f2540d, i11, n() - this.f2542f);
                if (iJ >= this.f2540d.size()) {
                    iJ--;
                }
                int i12 = iJ + 1;
                int i13 = 0;
                while (iJ >= 0) {
                    Object obj = this.f2540d.get(iJ);
                    v4.d.l(obj, "anchors[index]");
                    d dVar = (d) obj;
                    int iC = c(dVar);
                    if (iC < i9) {
                        break;
                    }
                    if (iC < i11) {
                        dVar.f2428a = Integer.MIN_VALUE;
                        if (i13 == 0) {
                            i13 = iJ + 1;
                        }
                        i12 = iJ;
                    }
                    iJ--;
                }
                z = i12 < i13;
                if (z) {
                    this.f2540d.subList(i12, i13).clear();
                }
            }
            this.f2541e = i9;
            this.f2542f += i10;
            int i14 = this.f2548l;
            if (i14 > i9) {
                this.f2548l = Math.max(i9, i14 - i10);
            }
            int i15 = this.f2543g;
            if (i15 >= this.f2541e) {
                this.f2543g = i15 - i10;
            }
            int i16 = this.f2555s;
            if (i16 >= 0 && e0.e(this.f2538b, p(i16))) {
                M(this.f2555s);
            }
        }
        return z;
    }

    public final void C(int i9, int i10, int i11) {
        if (i10 > 0) {
            int i12 = this.f2547k;
            int i13 = i9 + i10;
            x(i13, i11);
            this.f2546j = i9;
            this.f2547k = i12 + i10;
            z6.k.G(i9, i13, this.f2539c);
            int i14 = this.f2545i;
            if (i14 >= i9) {
                this.f2545i = i14 - i10;
            }
        }
    }

    public final Object D(int i9, Object obj) {
        int iH = H(this.f2538b, p(this.f2554r));
        int iG = g(this.f2538b, p(this.f2554r + 1));
        int i10 = iH + i9;
        if (i10 >= iH && i10 < iG) {
            int iH2 = h(i10);
            Object[] objArr = this.f2539c;
            Object obj2 = objArr[iH2];
            objArr[iH2] = obj;
            return obj2;
        }
        e0.q(("Write to an invalid slot index " + i9 + " for group " + this.f2554r).toString());
        throw null;
    }

    public final int E() {
        int iP = p(this.f2554r);
        int iF = e0.f(this.f2538b, iP) + this.f2554r;
        this.f2554r = iF;
        this.f2544h = g(this.f2538b, p(iF));
        if (e0.i(this.f2538b, iP)) {
            return 1;
        }
        return e0.k(this.f2538b, iP);
    }

    public final void F() {
        int i9 = this.f2543g;
        this.f2554r = i9;
        this.f2544h = g(this.f2538b, p(i9));
    }

    public final Object G(int i9, int i10) {
        int iH = H(this.f2538b, p(i9));
        int iG = g(this.f2538b, p(i9 + 1));
        int i11 = i10 + iH;
        if (iH > i11 || i11 >= iG) {
            return l.f2533s;
        }
        return this.f2539c[h(i11)];
    }

    public final int H(int[] iArr, int i9) {
        if (i9 >= n()) {
            return this.f2539c.length - this.f2547k;
        }
        int iN = e0.n(iArr, i9);
        return iN < 0 ? (this.f2539c.length - this.f2547k) + iN + 1 : iN;
    }

    public final void I() {
        if (this.f2549m != 0) {
            e0.q("Key must be supplied when inserting".toString());
            throw null;
        }
        s5.e eVar = l.f2533s;
        J(0, eVar, false, eVar);
    }

    public final void J(int i9, Object obj, boolean z, Object obj2) {
        int iF;
        boolean z8 = this.f2549m > 0;
        this.f2553q.b(this.f2550n);
        s5.e eVar = l.f2533s;
        if (z8) {
            s(1);
            int i10 = this.f2554r;
            int iP = p(i10);
            int i11 = obj != eVar ? 1 : 0;
            int i12 = (z || obj2 == eVar) ? 0 : 1;
            int[] iArr = this.f2538b;
            int i13 = this.f2555s;
            int i14 = this.f2544h;
            int i15 = z ? 1073741824 : 0;
            int i16 = i11 != 0 ? 536870912 : 0;
            int i17 = i12 != 0 ? 268435456 : 0;
            int i18 = iP * 5;
            iArr[i18] = i9;
            iArr[i18 + 1] = i15 | i16 | i17;
            iArr[i18 + 2] = i13;
            iArr[i18 + 3] = 0;
            iArr[i18 + 4] = i14;
            this.f2545i = i14;
            int i19 = (z ? 1 : 0) + i11 + i12;
            if (i19 > 0) {
                t(i19, i10);
                Object[] objArr = this.f2539c;
                int i20 = this.f2544h;
                if (z) {
                    objArr[i20] = obj2;
                    i20++;
                }
                if (i11 != 0) {
                    objArr[i20] = obj;
                    i20++;
                }
                if (i12 != 0) {
                    objArr[i20] = obj2;
                    i20++;
                }
                this.f2544h = i20;
            }
            this.f2550n = 0;
            iF = i10 + 1;
            this.f2555s = i10;
            this.f2554r = iF;
        } else {
            this.f2551o.b(this.f2555s);
            this.f2552p.b((n() - this.f2542f) - this.f2543g);
            int i21 = this.f2554r;
            int iP2 = p(i21);
            if (!v4.d.c(obj2, eVar)) {
                if (z) {
                    N(this.f2554r, obj2);
                } else {
                    L(obj2);
                }
            }
            this.f2544h = H(this.f2538b, iP2);
            this.f2545i = g(this.f2538b, p(this.f2554r + 1));
            this.f2550n = e0.k(this.f2538b, iP2);
            this.f2555s = i21;
            this.f2554r = i21 + 1;
            iF = i21 + e0.f(this.f2538b, iP2);
        }
        this.f2543g = iF;
    }

    public final void K(Object obj) {
        if (this.f2549m > 0) {
            t(1, this.f2555s);
        }
        Object[] objArr = this.f2539c;
        int i9 = this.f2544h;
        this.f2544h = i9 + 1;
        Object obj2 = objArr[h(i9)];
        int i10 = this.f2544h;
        if (i10 <= this.f2545i) {
            this.f2539c[h(i10 - 1)] = obj;
        } else {
            e0.q("Writing to an invalid slot".toString());
            throw null;
        }
    }

    public final void L(Object obj) {
        int iP = p(this.f2554r);
        if (e0.g(this.f2538b, iP)) {
            this.f2539c[h(d(this.f2538b, iP))] = obj;
        } else {
            e0.q("Updating the data of a group that was not created with a data slot".toString());
            throw null;
        }
    }

    public final void M(int i9) {
        if (i9 >= 0) {
            r1 r1Var = this.f2557u;
            if (r1Var == null) {
                r1Var = new r1();
                this.f2557u = r1Var;
            }
            r1Var.a(i9);
        }
    }

    public final void N(int i9, Object obj) {
        int iP = p(i9);
        int[] iArr = this.f2538b;
        if (iP < iArr.length && e0.i(iArr, iP)) {
            this.f2539c[h(g(this.f2538b, iP))] = obj;
            return;
        }
        e0.q(("Updating the node of a group at " + i9 + " that was not created with as a node group").toString());
        throw null;
    }

    public final void a(int i9) {
        if (!(i9 >= 0)) {
            e0.q("Cannot seek backwards".toString());
            throw null;
        }
        if (this.f2549m > 0) {
            throw new IllegalStateException("Cannot call seek() while inserting".toString());
        }
        if (i9 == 0) {
            return;
        }
        int i10 = this.f2554r + i9;
        if (i10 >= this.f2555s && i10 <= this.f2543g) {
            this.f2554r = i10;
            int iG = g(this.f2538b, p(i10));
            this.f2544h = iG;
            this.f2545i = iG;
            return;
        }
        e0.q(("Cannot seek outside the current group (" + this.f2555s + '-' + this.f2543g + ')').toString());
        throw null;
    }

    public final d b(int i9) {
        ArrayList arrayList = this.f2540d;
        int iF = e0.F(arrayList, i9, o());
        if (iF >= 0) {
            Object obj = arrayList.get(iF);
            v4.d.l(obj, "get(location)");
            return (d) obj;
        }
        if (i9 > this.f2541e) {
            i9 = -(o() - i9);
        }
        d dVar = new d(i9);
        arrayList.add(-(iF + 1), dVar);
        return dVar;
    }

    public final int c(d dVar) {
        v4.d.m(dVar, "anchor");
        int i9 = dVar.f2428a;
        return i9 < 0 ? i9 + o() : i9;
    }

    public final int d(int[] iArr, int i9) {
        return e0.s(iArr[(i9 * 5) + 1] >> 29) + g(iArr, i9);
    }

    public final void e() {
        int i9 = this.f2549m;
        this.f2549m = i9 + 1;
        if (i9 == 0) {
            this.f2552p.b((n() - this.f2542f) - this.f2543g);
        }
    }

    public final void f() {
        this.f2556t = true;
        if (this.f2551o.f2387c == 0) {
            w(o());
            x(this.f2539c.length - this.f2547k, this.f2541e);
            z();
        }
        int[] iArr = this.f2538b;
        int i9 = this.f2541e;
        Object[] objArr = this.f2539c;
        int i10 = this.f2546j;
        ArrayList arrayList = this.f2540d;
        i2 i2Var = this.f2537a;
        i2Var.getClass();
        v4.d.m(iArr, "groups");
        v4.d.m(objArr, "slots");
        v4.d.m(arrayList, "anchors");
        if (!i2Var.f2515x) {
            throw new IllegalArgumentException("Unexpected writer close()".toString());
        }
        i2Var.f2515x = false;
        i2Var.f2510s = iArr;
        i2Var.f2511t = i9;
        i2Var.f2512u = objArr;
        i2Var.f2513v = i10;
        i2Var.z = arrayList;
    }

    public final int g(int[] iArr, int i9) {
        if (i9 >= n()) {
            return this.f2539c.length - this.f2547k;
        }
        int i10 = iArr[(i9 * 5) + 4];
        return i10 < 0 ? (this.f2539c.length - this.f2547k) + i10 + 1 : i10;
    }

    public final int h(int i9) {
        return i9 < this.f2546j ? i9 : i9 + this.f2547k;
    }

    public final void j() {
        boolean z = this.f2549m > 0;
        int i9 = this.f2554r;
        int i10 = this.f2543g;
        int i11 = this.f2555s;
        int iP = p(i11);
        int i12 = this.f2550n;
        int i13 = i9 - i11;
        boolean zI = e0.i(this.f2538b, iP);
        a1 a1Var = this.f2553q;
        if (z) {
            e0.o(iP, i13, this.f2538b);
            e0.p(iP, i12, this.f2538b);
            this.f2550n = a1Var.a() + (zI ? 1 : i12);
            this.f2555s = y(this.f2538b, i11);
            return;
        }
        if (i9 != i10) {
            e0.q("Expected to be at the end of a group".toString());
            throw null;
        }
        int iF = e0.f(this.f2538b, iP);
        int iK = e0.k(this.f2538b, iP);
        e0.o(iP, i13, this.f2538b);
        e0.p(iP, i12, this.f2538b);
        int iA = this.f2551o.a();
        this.f2543g = (n() - this.f2542f) - this.f2552p.a();
        this.f2555s = iA;
        int iY = y(this.f2538b, i11);
        int iA2 = a1Var.a();
        this.f2550n = iA2;
        if (iY == iA) {
            this.f2550n = iA2 + (zI ? 0 : i12 - iK);
            return;
        }
        int i14 = i13 - iF;
        int i15 = zI ? 0 : i12 - iK;
        if (i14 != 0 || i15 != 0) {
            while (iY != 0 && iY != iA && (i15 != 0 || i14 != 0)) {
                int iP2 = p(iY);
                if (i14 != 0) {
                    e0.o(iP2, e0.f(this.f2538b, iP2) + i14, this.f2538b);
                }
                if (i15 != 0) {
                    int[] iArr = this.f2538b;
                    e0.p(iP2, e0.k(iArr, iP2) + i15, iArr);
                }
                if (e0.i(this.f2538b, iP2)) {
                    i15 = 0;
                }
                iY = y(this.f2538b, iY);
            }
        }
        this.f2550n += i15;
    }

    public final void k() {
        int i9 = this.f2549m;
        if (i9 <= 0) {
            throw new IllegalStateException("Unbalanced begin/end insert".toString());
        }
        int i10 = i9 - 1;
        this.f2549m = i10;
        if (i10 == 0) {
            if (this.f2553q.f2387c == this.f2551o.f2387c) {
                this.f2543g = (n() - this.f2542f) - this.f2552p.a();
            } else {
                e0.q("startGroup/endGroup mismatch while inserting".toString());
                throw null;
            }
        }
    }

    public final void l(int i9) {
        if (!(this.f2549m <= 0)) {
            e0.q("Cannot call ensureStarted() while inserting".toString());
            throw null;
        }
        int i10 = this.f2555s;
        if (i10 != i9) {
            if (i9 < i10 || i9 >= this.f2543g) {
                e0.q(("Started group at " + i9 + " must be a subgroup of the group at " + i10).toString());
                throw null;
            }
            int i11 = this.f2554r;
            int i12 = this.f2544h;
            int i13 = this.f2545i;
            this.f2554r = i9;
            I();
            this.f2554r = i11;
            this.f2544h = i12;
            this.f2545i = i13;
        }
    }

    public final void m(int i9, int i10, int i11) {
        if (i9 >= this.f2541e) {
            i9 = -((o() - i9) + 2);
        }
        while (i11 < i10) {
            this.f2538b[(p(i11) * 5) + 2] = i9;
            int iF = e0.f(this.f2538b, p(i11)) + i11;
            m(i11, iF, i11 + 1);
            i11 = iF;
        }
    }

    public final int n() {
        return this.f2538b.length / 5;
    }

    public final int o() {
        return n() - this.f2542f;
    }

    public final int p(int i9) {
        return i9 < this.f2541e ? i9 : i9 + this.f2542f;
    }

    public final int q(int i9) {
        return e0.f(this.f2538b, p(i9));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    public final boolean r(int i9, int i10) {
        int iN;
        if (i10 == this.f2555s) {
            iN = this.f2543g;
        } else {
            a1 a1Var = this.f2551o;
            int i11 = a1Var.f2387c;
            if (i10 > (i11 > 0 ? a1Var.f2386b[i11 - 1] : 0)) {
                iN = q(i10) + i10;
            } else {
                int i12 = 0;
                while (true) {
                    if (i12 >= i11) {
                        i12 = -1;
                        break;
                    }
                    if (a1Var.f2386b[i12] == i10) {
                        break;
                    }
                    i12++;
                }
                if (i12 < 0) {
                    iN = q(i10) + i10;
                } else {
                    iN = (n() - this.f2542f) - this.f2552p.f2386b[i12];
                }
            }
        }
        return i9 > i10 && i9 < iN;
    }

    public final void s(int i9) {
        if (i9 > 0) {
            int i10 = this.f2554r;
            w(i10);
            int i11 = this.f2541e;
            int i12 = this.f2542f;
            int[] iArr = this.f2538b;
            int length = iArr.length / 5;
            int i13 = length - i12;
            if (i12 < i9) {
                int iMax = Math.max(Math.max(length * 2, i13 + i9), 32);
                int[] iArr2 = new int[iMax * 5];
                int i14 = iMax - i13;
                z6.k.C(0, 0, i11 * 5, iArr, iArr2);
                z6.k.C((i11 + i14) * 5, (i12 + i11) * 5, length * 5, iArr, iArr2);
                this.f2538b = iArr2;
                i12 = i14;
            }
            int i15 = this.f2543g;
            if (i15 >= i11) {
                this.f2543g = i15 + i9;
            }
            int i16 = i11 + i9;
            this.f2541e = i16;
            this.f2542f = i12 - i9;
            int i17 = i(i13 > 0 ? g(this.f2538b, p(i10 + i9)) : 0, this.f2548l >= i11 ? this.f2546j : 0, this.f2547k, this.f2539c.length);
            for (int i18 = i11; i18 < i16; i18++) {
                this.f2538b[(i18 * 5) + 4] = i17;
            }
            int i19 = this.f2548l;
            if (i19 >= i11) {
                this.f2548l = i19 + i9;
            }
        }
    }

    public final void t(int i9, int i10) {
        if (i9 > 0) {
            x(this.f2544h, i10);
            int i11 = this.f2546j;
            int i12 = this.f2547k;
            if (i12 < i9) {
                Object[] objArr = this.f2539c;
                int length = objArr.length;
                int i13 = length - i12;
                int iMax = Math.max(Math.max(length * 2, i13 + i9), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i14 = 0; i14 < iMax; i14++) {
                    objArr2[i14] = null;
                }
                int i15 = iMax - i13;
                z6.k.D(0, 0, i11, objArr, objArr2);
                z6.k.D(i11 + i15, i12 + i11, length, objArr, objArr2);
                this.f2539c = objArr2;
                i12 = i15;
            }
            int i16 = this.f2545i;
            if (i16 >= i11) {
                this.f2545i = i16 + i9;
            }
            this.f2546j = i11 + i9;
            this.f2547k = i12 - i9;
        }
    }

    public final String toString() {
        return "SlotWriter(current = " + this.f2554r + " end=" + this.f2543g + " size = " + o() + " gap=" + this.f2541e + '-' + (this.f2541e + this.f2542f) + ')';
    }

    public final void v(i2 i2Var, int i9) {
        v4.d.m(i2Var, "table");
        e0.E(this.f2549m > 0);
        if (i9 != 0 || this.f2554r != 0 || this.f2537a.f2511t != 0) {
            l2 l2VarG = i2Var.g();
            try {
                j6.d.c(l2VarG, i9, this, true, true);
                return;
            } finally {
                l2VarG.f();
            }
        }
        int[] iArr = this.f2538b;
        Object[] objArr = this.f2539c;
        ArrayList arrayList = this.f2540d;
        int[] iArr2 = i2Var.f2510s;
        int i10 = i2Var.f2511t;
        Object[] objArr2 = i2Var.f2512u;
        int i11 = i2Var.f2513v;
        this.f2538b = iArr2;
        this.f2539c = objArr2;
        this.f2540d = i2Var.z;
        this.f2541e = i10;
        this.f2542f = (iArr2.length / 5) - i10;
        this.f2546j = i11;
        this.f2547k = objArr2.length - i11;
        this.f2548l = i10;
        v4.d.m(iArr, "groups");
        v4.d.m(objArr, "slots");
        v4.d.m(arrayList, "anchors");
        i2Var.f2510s = iArr;
        i2Var.f2511t = 0;
        i2Var.f2512u = objArr;
        i2Var.f2513v = 0;
        i2Var.z = arrayList;
    }

    public final void w(int i9) {
        int i10;
        int i11 = this.f2542f;
        int i12 = this.f2541e;
        if (i12 != i9) {
            if (!this.f2540d.isEmpty()) {
                int iN = n() - this.f2542f;
                if (i12 >= i9) {
                    for (int iJ = e0.j(this.f2540d, i9, iN); iJ < this.f2540d.size(); iJ++) {
                        Object obj = this.f2540d.get(iJ);
                        v4.d.l(obj, "anchors[index]");
                        d dVar = (d) obj;
                        int i13 = dVar.f2428a;
                        if (i13 < 0) {
                            break;
                        }
                        dVar.f2428a = -(iN - i13);
                    }
                } else {
                    for (int iJ2 = e0.j(this.f2540d, i12, iN); iJ2 < this.f2540d.size(); iJ2++) {
                        Object obj2 = this.f2540d.get(iJ2);
                        v4.d.l(obj2, "anchors[index]");
                        d dVar2 = (d) obj2;
                        int i14 = dVar2.f2428a;
                        if (i14 >= 0 || (i10 = i14 + iN) >= i9) {
                            break;
                        }
                        dVar2.f2428a = i10;
                    }
                }
            }
            if (i11 > 0) {
                int[] iArr = this.f2538b;
                int i15 = i9 * 5;
                int i16 = i11 * 5;
                int i17 = i12 * 5;
                if (i9 < i12) {
                    z6.k.C(i16 + i15, i15, i17, iArr, iArr);
                } else {
                    z6.k.C(i17, i17 + i16, i15 + i16, iArr, iArr);
                }
            }
            if (i9 < i12) {
                i12 = i9 + i11;
            }
            int iN2 = n();
            e0.E(i12 < iN2);
            while (i12 < iN2) {
                int iL = e0.l(this.f2538b, i12);
                int iO = iL > -2 ? iL : (o() + iL) - (-2);
                if (iO >= i9) {
                    iO = -((o() - iO) - (-2));
                }
                if (iO != iL) {
                    this.f2538b[(i12 * 5) + 2] = iO;
                }
                i12++;
                if (i12 == i9) {
                    i12 += i11;
                }
            }
        }
        this.f2541e = i9;
    }

    public final void x(int i9, int i10) {
        int i11 = this.f2547k;
        int i12 = this.f2546j;
        int i13 = this.f2548l;
        if (i12 != i9) {
            Object[] objArr = this.f2539c;
            if (i9 < i12) {
                z6.k.D(i9 + i11, i9, i12, objArr, objArr);
            } else {
                z6.k.D(i12, i12 + i11, i9 + i11, objArr, objArr);
            }
            z6.k.G(i9, i9 + i11, objArr);
        }
        int iMin = Math.min(i10 + 1, o());
        if (i13 != iMin) {
            int length = this.f2539c.length - i11;
            if (iMin < i13) {
                int iP = p(iMin);
                int iP2 = p(i13);
                int i14 = this.f2541e;
                while (iP < iP2) {
                    int[] iArr = this.f2538b;
                    int i15 = (iP * 5) + 4;
                    int i16 = iArr[i15];
                    if (i16 < 0) {
                        e0.q("Unexpected anchor value, expected a positive anchor".toString());
                        throw null;
                    }
                    iArr[i15] = -((length - i16) + 1);
                    iP++;
                    if (iP == i14) {
                        iP += this.f2542f;
                    }
                }
            } else {
                int iP3 = p(i13);
                int iP4 = p(iMin);
                while (iP3 < iP4) {
                    int[] iArr2 = this.f2538b;
                    int i17 = (iP3 * 5) + 4;
                    int i18 = iArr2[i17];
                    if (i18 >= 0) {
                        e0.q("Unexpected anchor value, expected a negative anchor".toString());
                        throw null;
                    }
                    iArr2[i17] = i18 + length + 1;
                    iP3++;
                    if (iP3 == this.f2541e) {
                        iP3 += this.f2542f;
                    }
                }
            }
            this.f2548l = iMin;
        }
        this.f2546j = i9;
    }

    public final int y(int[] iArr, int i9) {
        int i10 = iArr[(p(i9) * 5) + 2];
        return i10 > -2 ? i10 : o() + i10 + 2;
    }

    public final void z() {
        boolean z;
        r1 r1Var = this.f2557u;
        if (r1Var != null) {
            while (!r1Var.f2607a.isEmpty()) {
                int iK = r1Var.k();
                int iP = p(iK);
                int iQ = iK + 1;
                int iQ2 = q(iK) + iK;
                while (true) {
                    if (iQ >= iQ2) {
                        z = false;
                        break;
                    } else {
                        if ((this.f2538b[(p(iQ) * 5) + 1] & 201326592) != 0) {
                            z = true;
                            break;
                        }
                        iQ += q(iQ);
                    }
                }
                if (e0.e(this.f2538b, iP) != z) {
                    int[] iArr = this.f2538b;
                    int i9 = (iP * 5) + 1;
                    if (z) {
                        iArr[i9] = iArr[i9] | 67108864;
                    } else {
                        iArr[i9] = iArr[i9] & (-67108865);
                    }
                    int iY = y(iArr, iK);
                    if (iY >= 0) {
                        r1Var.a(iY);
                    }
                }
            }
        }
    }
}
