package c0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i2 f2491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f2492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object[] f2494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2497g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2498h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2499i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2500j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2501k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2502l;

    public h2(i2 i2Var) {
        v4.d.m(i2Var, "table");
        this.f2491a = i2Var;
        this.f2492b = i2Var.f2510s;
        int i9 = i2Var.f2511t;
        this.f2493c = i9;
        this.f2494d = i2Var.f2512u;
        this.f2495e = i2Var.f2513v;
        this.f2498h = i9;
        this.f2499i = -1;
    }

    public final d a(int i9) {
        ArrayList arrayList = this.f2491a.z;
        int iF = e0.F(arrayList, i9, this.f2493c);
        if (iF < 0) {
            d dVar = new d(i9);
            arrayList.add(-(iF + 1), dVar);
            return dVar;
        }
        Object obj = arrayList.get(iF);
        v4.d.l(obj, "get(location)");
        return (d) obj;
    }

    public final Object b(int[] iArr, int i9) {
        int iS;
        if (!e0.g(iArr, i9)) {
            return l.f2533s;
        }
        int i10 = i9 * 5;
        if (i10 >= iArr.length) {
            iS = iArr.length;
        } else {
            iS = e0.s(iArr[i10 + 1] >> 29) + iArr[i10 + 4];
        }
        return this.f2494d[iS];
    }

    public final void c() {
        this.f2496f = true;
        i2 i2Var = this.f2491a;
        i2Var.getClass();
        int i9 = i2Var.f2514w;
        if (i9 > 0) {
            i2Var.f2514w = i9 - 1;
        } else {
            e0.q("Unexpected reader close()".toString());
            throw null;
        }
    }

    public final void d() {
        if (this.f2500j == 0) {
            if (this.f2497g != this.f2498h) {
                e0.q("endGroup() not called at the end of a group".toString());
                throw null;
            }
            int i9 = this.f2499i;
            int[] iArr = this.f2492b;
            int iL = e0.l(iArr, i9);
            this.f2499i = iL;
            this.f2498h = iL < 0 ? this.f2493c : iL + iArr[(iL * 5) + 3];
        }
    }

    public final Object e() {
        int i9 = this.f2497g;
        if (i9 < this.f2498h) {
            return b(this.f2492b, i9);
        }
        return 0;
    }

    public final int f() {
        int i9 = this.f2497g;
        if (i9 >= this.f2498h) {
            return 0;
        }
        return this.f2492b[i9 * 5];
    }

    public final Object g(int i9, int i10) {
        int[] iArr = this.f2492b;
        int iN = e0.n(iArr, i9);
        int i11 = i9 + 1;
        int i12 = iN + i10;
        return i12 < (i11 < this.f2493c ? iArr[(i11 * 5) + 4] : this.f2495e) ? this.f2494d[i12] : l.f2533s;
    }

    public final Object h(int i9) {
        int[] iArr = this.f2492b;
        if (!e0.i(iArr, i9)) {
            return null;
        }
        if (!e0.i(iArr, i9)) {
            return l.f2533s;
        }
        return this.f2494d[iArr[(i9 * 5) + 4]];
    }

    public final Object i(int[] iArr, int i9) {
        if (!e0.h(iArr, i9)) {
            return null;
        }
        int i10 = i9 * 5;
        return this.f2494d[e0.s(iArr[i10 + 1] >> 30) + iArr[i10 + 4]];
    }

    public final void j(int i9) {
        if (this.f2500j != 0) {
            e0.q("Cannot reposition while in an empty region".toString());
            throw null;
        }
        this.f2497g = i9;
        int[] iArr = this.f2492b;
        int i10 = this.f2493c;
        int iL = i9 < i10 ? e0.l(iArr, i9) : -1;
        this.f2499i = iL;
        if (iL < 0) {
            this.f2498h = i10;
        } else {
            this.f2498h = e0.f(iArr, iL) + iL;
        }
        this.f2501k = 0;
        this.f2502l = 0;
    }

    public final int k() {
        if (this.f2500j != 0) {
            e0.q("Cannot skip while in an empty region".toString());
            throw null;
        }
        int i9 = this.f2497g;
        int[] iArr = this.f2492b;
        int iK = e0.i(iArr, i9) ? 1 : e0.k(iArr, this.f2497g);
        int i10 = this.f2497g;
        this.f2497g = iArr[(i10 * 5) + 3] + i10;
        return iK;
    }

    public final void l() {
        if (this.f2500j == 0) {
            this.f2497g = this.f2498h;
        } else {
            e0.q("Cannot skip the enclosing group while in an empty region".toString());
            throw null;
        }
    }

    public final void m() {
        if (this.f2500j <= 0) {
            int i9 = this.f2497g;
            int[] iArr = this.f2492b;
            if (e0.l(iArr, i9) != this.f2499i) {
                throw new IllegalArgumentException("Invalid slot table detected".toString());
            }
            int i10 = this.f2497g;
            this.f2499i = i10;
            this.f2498h = iArr[(i10 * 5) + 3] + i10;
            int i11 = i10 + 1;
            this.f2497g = i11;
            this.f2501k = e0.n(iArr, i10);
            this.f2502l = i10 >= this.f2493c + (-1) ? this.f2495e : iArr[(i11 * 5) + 4];
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SlotReader(current=");
        sb.append(this.f2497g);
        sb.append(", key=");
        sb.append(f());
        sb.append(", parent=");
        sb.append(this.f2499i);
        sb.append(", end=");
        return r.y1.i(sb, this.f2498h, ')');
    }
}
