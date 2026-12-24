/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a2.a
 *  android.os.Trace
 *  android.util.SparseArray
 *  c0.a
 *  c0.a0
 *  c0.a1
 *  c0.b0
 *  c0.b1
 *  c0.c0
 *  c0.c1
 *  c0.d
 *  c0.d1
 *  c0.d2
 *  c0.e
 *  c0.e0
 *  c0.g0
 *  c0.h2
 *  c0.i2
 *  c0.j
 *  c0.j0
 *  c0.l
 *  c0.l1
 *  c0.l2
 *  c0.m
 *  c0.n
 *  c0.n0
 *  c0.q
 *  c0.q1
 *  c0.r
 *  c0.r2
 *  c0.s1
 *  c0.s2
 *  c0.t0
 *  c0.t2
 *  c0.u
 *  c0.u1
 *  c0.v
 *  c0.v2
 *  c0.w
 *  c0.x
 *  c0.y
 *  c0.y0
 *  c0.z
 *  d.g0
 *  d0.a
 *  d0.b
 *  d0.c
 *  e0.e
 *  g0.c
 *  g0.e
 *  i7.a
 *  i7.c
 *  i7.f
 *  j0.b
 *  j6.d
 *  m0.b
 *  o.m
 *  r.k2
 *  r.p1
 *  s5.e
 *  v.o
 *  v4.d
 *  y6.e
 *  y6.l
 *  z6.l
 *  z6.o
 */
package c0;

import android.os.Trace;
import android.util.SparseArray;
import c0.a;
import c0.a0;
import c0.a1;
import c0.b0;
import c0.b1;
import c0.c0;
import c0.c1;
import c0.d;
import c0.d1;
import c0.d2;
import c0.e;
import c0.e0;
import c0.g0;
import c0.h2;
import c0.i2;
import c0.j;
import c0.j0;
import c0.l;
import c0.l1;
import c0.l2;
import c0.m;
import c0.n;
import c0.n0;
import c0.q;
import c0.q1;
import c0.r;
import c0.r2;
import c0.s1;
import c0.s2;
import c0.t0;
import c0.t2;
import c0.u;
import c0.u1;
import c0.v;
import c0.v2;
import c0.w;
import c0.x;
import c0.y;
import c0.y0;
import c0.z;
import i7.c;
import i7.f;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import m0.b;
import r.k2;
import r.p1;
import v.o;

public final class d0
implements m {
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
    public final e a;
    public final g0 b;
    public final i2 c;
    public final Set d;
    public List e;
    public final List f;
    public final n0 g;
    public final r2 h;
    public q1 i;
    public int j;
    public final a1 k;
    public int l;
    public final a1 m;
    public int[] n;
    public HashMap o;
    public boolean p;
    public boolean q;
    public final ArrayList r;
    public final a1 s;
    public e0.e t;
    public final d.g0 u;
    public boolean v;
    public final a1 w;
    public boolean x;
    public int y;
    public int z;

    public d0(a a2, g0 g02, i2 i22, HashSet hashSet, ArrayList arrayList, ArrayList arrayList2, n0 n02) {
        v4.d.m((Object)n02, (String)"composition");
        this.a = a2;
        this.b = g02;
        this.c = i22;
        this.d = hashSet;
        this.e = arrayList;
        this.f = arrayList2;
        this.g = n02;
        this.h = new r2();
        this.k = new a1();
        this.m = new a1();
        this.r = new ArrayList();
        this.s = new a1();
        a2 = g0.c.u;
        this.t = j6.d.f();
        this.u = new d.g0();
        this.w = new a1();
        this.y = -1;
        l0.o.i();
        this.B = new r2();
        a2 = i22.f();
        a2.c();
        this.D = a2;
        a2 = new i2();
        this.E = a2;
        a2 = a2.g();
        a2.f();
        this.F = a2;
        a2 = this.E.f();
        g02 = a2.a(0);
        this.J = g02;
        this.K = new ArrayList();
        this.O = new r2();
        this.R = true;
        this.S = new a1();
        this.T = new r2();
        this.U = -1;
        this.V = -1;
        this.W = -1;
        return;
        finally {
            a2.c();
        }
    }

    public static final int N(d0 d02, int n2, boolean bl, int n3) {
        Object object = d02.D;
        Object object2 = object.b;
        int n4 = n2 * 5;
        int n5 = (object2[n4 + 1] & 0x8000000) != 0 ? 1 : 0;
        if (n5 != 0) {
            n3 = object2[n4];
            object = object.i(object2, n2);
            if (n3 == 206 && v4.d.c((Object)object, (Object)e0.f)) {
                object = d02.D.g(n2, 0);
                object = object instanceof n ? (n)object : null;
                if (object != null) {
                    Iterator iterator = object.a.d.iterator();
                    while (iterator.hasNext()) {
                        Throwable throwable2;
                        List list;
                        block18: {
                            block17: {
                                w w2;
                                object2 = (d0)iterator.next();
                                object = object2.c;
                                if (object.t <= 0 || !e0.e((int[])object.s, (int)0)) continue;
                                object2.I = w2 = new ArrayList();
                                object = object.f();
                                object2.D = object;
                                list = object2.e;
                                try {
                                    object2.e = w2;
                                    object2.M(0);
                                    object2.E();
                                    if (!object2.Q) break block17;
                                    object2.H((f)c0.w.y);
                                    if (!object2.Q) break block17;
                                    w2 = c0.w.v;
                                    object2.D(false);
                                    object2.H((f)w2);
                                    object2.Q = false;
                                }
                                catch (Throwable throwable2) {
                                    break block18;
                                }
                            }
                            object2.e = list;
                            continue;
                        }
                        try {
                            object2.e = list;
                            throw throwable2;
                        }
                        finally {
                            object.c();
                        }
                    }
                }
                n2 = e0.k((int[])d02.D.b, (int)n2);
            } else {
                n2 = e0.k((int[])d02.D.b, (int)n2);
            }
        } else if (e0.e((int[])object2, (int)n2)) {
            int n6 = e0.f((int[])d02.D.b, (int)n2);
            n5 = 0;
            for (n4 = n2 + 1; n4 < n6 + n2; n4 += e0.f((int[])d02.D.b, (int)n4)) {
                boolean bl2 = e0.i((int[])d02.D.b, (int)n4);
                if (bl2) {
                    d02.C();
                    object = d02.D.h(n4);
                    d02.O.b(object);
                }
                boolean bl3 = bl2 || bl;
                int n7 = bl2 ? 0 : n3 + n5;
                n5 += d0.N(d02, n4, bl3, n7);
                if (!bl2) continue;
                d02.C();
                d02.K();
            }
            n2 = n5;
        } else {
            n2 = e0.k((int[])d02.D.b, (int)n2);
        }
        return n2;
    }

    public static final void z(l2 l22, e e2, int n2) {
        int n3;
        while (!(n2 > (n3 = l22.s) && n2 < l22.g || n3 == 0 && n2 == 0)) {
            l22.F();
            n3 = l22.s;
            if (e0.i((int[])l22.b, (int)l22.p(n3))) {
                e2.e();
            }
            l22.j();
        }
        return;
    }

    public final Object A() {
        boolean bl = this.L;
        s5.e e2 = c0.l.s;
        if (bl) {
            if (!(this.q ^ true)) {
                e0.q((String)"A call to createNode(), emitNode() or useNode() expected".toString());
                throw null;
            }
        } else {
            int n2;
            Object object = this.D;
            if (object.j <= 0 && (n2 = object.k) < object.l) {
                object.k = n2 + 1;
                object = object.d[n2];
            } else {
                object = e2;
            }
            if (!this.x) {
                e2 = object;
            }
        }
        return e2;
    }

    public final void B() {
        Object[] objectArray = this.O;
        if (objectArray.a.isEmpty() ^ true) {
            ArrayList arrayList = objectArray.a;
            int n2 = arrayList.size();
            objectArray = new Object[n2];
            for (int j = 0; j < n2; ++j) {
                objectArray[j] = arrayList.get(j);
            }
            this.H((f)new b0(1, (Object)objectArray));
            arrayList.clear();
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void C() {
        x x2;
        int n2 = this.X;
        this.X = 0;
        if (n2 <= 0) return;
        int n3 = this.U;
        if (n3 >= 0) {
            this.U = -1;
            x2 = new x(n3, n2);
        } else {
            int n4 = this.V;
            this.V = -1;
            n3 = this.W;
            this.W = -1;
            x2 = new y(n4, n3, n2);
        }
        this.E();
        this.B();
        this.H((f)x2);
    }

    public final void D(boolean bl) {
        int n2 = bl ? this.D.i : this.D.g;
        int n3 = n2 - this.P;
        if (n3 >= 0) {
            if (n3 > 0) {
                this.H((f)new z(n3, 0));
                this.P = n2;
            }
            return;
        }
        e0.q((String)"Tried to seek backward".toString());
        throw null;
    }

    public final void E() {
        int n2 = this.N;
        if (n2 > 0) {
            this.N = 0;
            this.H((f)new z(n2, 1));
        }
    }

    public final boolean F(d0.b b2) {
        v4.d.m((Object)b2, (String)"invalidationsRequested");
        if (this.e.isEmpty()) {
            if (b2.a <= 0 && !(this.r.isEmpty() ^ true)) {
                return false;
            }
            this.n(b2, null);
            return ((Collection)this.e).isEmpty() ^ true;
        }
        e0.q((String)"Expected applyChanges() to have been called".toString());
        throw null;
    }

    public final void G() {
        int n2;
        int n3;
        ArrayList arrayList;
        int n4;
        int n5;
        int n6;
        int n7;
        int n8;
        Object object;
        boolean bl;
        block37: {
            block36: {
                bl = this.C;
                this.C = true;
                object = this.D;
                n8 = ((h2)object).i;
                n7 = e0.f((int[])((h2)object).b, (int)n8) + n8;
                n6 = this.j;
                n5 = this.M;
                n4 = this.l;
                arrayList = this.r;
                n2 = n3 = e0.u((int)this.D.g, (ArrayList)arrayList);
                if (n3 < 0) {
                    n2 = -(n3 + 1);
                }
                if (n2 >= arrayList.size()) break block36;
                object = (b1)arrayList.get(n2);
                if (((b1)object).b < n7) break block37;
            }
            object = null;
        }
        n2 = n8;
        n3 = 0;
        while (object != null) {
            block41: {
                block42: {
                    int n9;
                    int n10;
                    block40: {
                        int n11;
                        u1 u12;
                        int n12;
                        block34: {
                            d0.b b2;
                            block39: {
                                d0.a a2;
                                Object object2;
                                block38: {
                                    n12 = ((b1)object).b;
                                    n10 = e0.u((int)n12, (ArrayList)arrayList);
                                    if (n10 >= 0) {
                                        object2 = (b1)arrayList.remove(n10);
                                    }
                                    object2 = ((b1)object).c;
                                    u12 = ((b1)object).a;
                                    if (object2 != null) break block38;
                                    u12.getClass();
                                    break block34;
                                }
                                b2 = u12.g;
                                if (b2 == null || object2.s <= 0) break block34;
                                if (!object2.isEmpty()) {
                                    object = object2.iterator();
                                    while ((object2 = (o.m)object).hasNext()) {
                                        if ((object2 = object2.next()) instanceof t0) {
                                            t0 t02 = (t0)object2;
                                            a2 = t02.t;
                                            object2 = a2;
                                            if (a2 == null) {
                                                object2 = v2.a;
                                            }
                                            if (object2.a(t02.c(), b2.c((Object)t02))) {
                                                continue;
                                            }
                                        }
                                        break block34;
                                    }
                                }
                                b2 = this.B;
                                b2.b((Object)u12);
                                object2 = u12.b;
                                if (object2 != null && (a2 = u12.f) != null) {
                                    Throwable throwable2;
                                    block35: {
                                        u12.a(true);
                                        n10 = a2.a;
                                        for (n9 = 0; n9 < n10; ++n9) {
                                            try {
                                                object = a2.b[n9];
                                                v4.d.k((Object)object, (String)"null cannot be cast to non-null type kotlin.Any");
                                                n11 = a2.c[n9];
                                                object2.v(object);
                                                continue;
                                            }
                                            catch (Throwable throwable2) {
                                                break block35;
                                            }
                                        }
                                        u12.a(false);
                                        break block39;
                                    }
                                    u12.a(false);
                                    throw throwable2;
                                }
                            }
                            b2.a();
                            break block40;
                        }
                        this.D.j(n12);
                        int n13 = this.D.g;
                        this.L(n2, n13, n8);
                        n3 = e0.l((int[])this.D.b, (int)n13);
                        while (n3 != n8 && !e0.i((int[])this.D.b, (int)n3)) {
                            n3 = e0.l((int[])this.D.b, (int)n3);
                        }
                        n2 = e0.i((int[])this.D.b, (int)n3) ? 0 : n6;
                        if (n3 == n13) {
                            n9 = n2;
                        } else {
                            int n14 = this.f0(n3);
                            int n15 = e0.k((int[])this.D.b, (int)n13);
                            n9 = n2;
                            n11 = n3;
                            block7: while (true) {
                                n9 = n3 = n9;
                                if (n3 >= n14 - n15 + n2) break;
                                n9 = n3;
                                if (n11 == n12) break;
                                n10 = n11 + 1;
                                while (true) {
                                    n9 = n3;
                                    if (n10 >= n12) break block7;
                                    int n16 = e0.f((int[])this.D.b, (int)n10) + n10;
                                    n11 = n10;
                                    n9 = n3;
                                    if (n12 < n16) continue block7;
                                    n3 += this.f0(n10);
                                    n10 = n16;
                                }
                                break;
                            }
                        }
                        this.j = n9;
                        this.M = this.j(e0.l((int[])this.D.b, (int)n13), n8, n5);
                        this.H = null;
                        u12.getClass();
                        object = u12.d;
                        if (object != null) {
                            object.invoke((Object)this, (Object)1);
                            object = y6.l.a;
                        } else {
                            object = null;
                        }
                        if (object == null) break block41;
                        this.H = null;
                        object = this.D;
                        n3 = e0.f((int[])((h2)object).b, (int)n8) + n8;
                        n2 = ((h2)object).g;
                        if (n2 < n8 || n2 > n3) break block42;
                        ((h2)object).i = n8;
                        ((h2)object).h = n3;
                        ((h2)object).k = 0;
                        ((h2)object).l = 0;
                        n2 = n13;
                        n3 = 1;
                    }
                    n10 = n9 = e0.u((int)this.D.g, (ArrayList)arrayList);
                    if (n9 < 0) {
                        n10 = -(n9 + 1);
                    }
                    if (n10 < arrayList.size()) {
                        object = (b1)arrayList.get(n10);
                        if (((b1)object).b < n7) continue;
                    }
                    object = null;
                    continue;
                }
                object = new StringBuilder("Index ");
                ((StringBuilder)object).append(n8);
                ((StringBuilder)object).append(" is not a parent of ");
                ((StringBuilder)object).append(n2);
                e0.q((String)((StringBuilder)object).toString().toString());
                throw null;
            }
            throw new IllegalStateException("Invalid restart scope".toString());
        }
        if (n3 != 0) {
            this.L(n2, n8, n8);
            this.D.l();
            n2 = this.f0(n8);
            this.j = n6 + n2;
            this.l = n4 + n2;
        } else {
            this.O();
        }
        this.M = n5;
        this.C = bl;
    }

    public final void H(f f2) {
        this.e.add(f2);
    }

    public final void I() {
        int n2;
        this.M(this.D.g);
        w w2 = c0.w.w;
        this.D(false);
        h2 h22 = this.D;
        if (h22.c > 0) {
            int n3 = h22.i;
            a1 a12 = this.S;
            n2 = a12.c;
            n2 = n2 > 0 ? a12.b[n2 - 1] : -2;
            if (n2 != n3) {
                if (!this.Q && this.R) {
                    w w3 = c0.w.z;
                    this.D(false);
                    this.H((f)w3);
                    this.Q = true;
                }
                if (n3 > 0) {
                    h22 = h22.a(n3);
                    a12.b(n3);
                    a12 = new b0(2, (Object)h22);
                    this.D(false);
                    this.H((f)a12);
                }
            }
        }
        this.H((f)w2);
        n2 = this.P;
        w2 = this.D;
        this.P = e0.f((int[])w2.b, (int)w2.g) + n2;
    }

    public final void J(int n2, int n3) {
        if (n3 > 0) {
            if (n2 >= 0) {
                if (this.U == n2) {
                    this.X += n3;
                } else {
                    this.C();
                    this.U = n2;
                    this.X = n3;
                }
            } else {
                StringBuilder stringBuilder = new StringBuilder("Invalid remove index ");
                stringBuilder.append(n2);
                e0.q((String)stringBuilder.toString().toString());
                throw null;
            }
        }
    }

    public final void K() {
        r2 r22 = this.O;
        if (r22.a.isEmpty() ^ true) {
            r22.a();
        } else {
            ++this.N;
        }
    }

    /*
     * Unable to fully structure code
     */
    public final void L(int var1_1, int var2_2, int var3_3) {
        var9_4 = this.D;
        if (var1_1 == var2_2) {
            while (true) {
                var4_5 = var1_1;
                var5_6 = var1_1;
                break;
            }
        } else {
            var5_6 = var1_1;
            var4_5 = var3_3;
            if (var1_1 != var3_3) {
                if (var2_2 == var3_3) {
                    var5_6 = var1_1;
                    var4_5 = var3_3;
                } else if (e0.l((int[])var9_4.b, (int)var1_1) == var2_2) {
                    var4_5 = var2_2;
                    var5_6 = var1_1;
                } else {
                    if (e0.l((int[])(var8_7 = var9_4.b), (int)var2_2) == var1_1) ** continue;
                    var4_5 = var8_7[var1_1 * 5 + 2];
                    if (var4_5 == var8_7[var2_2 * 5 + 2]) {
                        var5_6 = var1_1;
                    } else {
                        var7_8 = 0;
                        var4_5 = var1_1;
                        var5_6 = 0;
                        while (var4_5 > 0 && var4_5 != var3_3) {
                            var4_5 = e0.l((int[])var8_7, (int)var4_5);
                            ++var5_6;
                        }
                        var4_5 = var2_2;
                        var6_9 = 0;
                        while (var4_5 > 0 && var4_5 != var3_3) {
                            var4_5 = e0.l((int[])var8_7, (int)var4_5);
                            ++var6_9;
                        }
                        var3_3 = var1_1;
                        for (var4_5 = 0; var4_5 < var5_6 - var6_9; ++var4_5) {
                            var3_3 = var8_7[var3_3 * 5 + 2];
                        }
                        var4_5 = var2_2;
                        while (var7_8 < var6_9 - var5_6) {
                            var4_5 = var8_7[var4_5 * 5 + 2];
                            ++var7_8;
                        }
                        var6_9 = var4_5;
                        while (true) {
                            var5_6 = var1_1;
                            var4_5 = var3_3;
                            if (var3_3 == var6_9) break;
                            var3_3 = var8_7[var3_3 * 5 + 2];
                            var6_9 = var8_7[var6_9 * 5 + 2];
                        }
                    }
                }
            }
        }
        while (var5_6 > 0 && var5_6 != var4_5) {
            if (e0.i((int[])var9_4.b, (int)var5_6)) {
                this.K();
            }
            var5_6 = e0.l((int[])var9_4.b, (int)var5_6);
        }
        this.o(var2_2, var4_5);
    }

    public final void M(int n2) {
        d0.N(this, n2, false, 0);
        this.C();
    }

    public final void O() {
        h2 h22 = this.D;
        int n2 = h22.i;
        n2 = n2 >= 0 ? e0.k((int[])h22.b, (int)n2) : 0;
        this.l = n2;
        this.D.l();
    }

    public final void P() {
        if (this.l == 0) {
            u1 u12 = this.v();
            if (u12 != null) {
                u12.a |= 0x10;
            }
            if (this.r.isEmpty()) {
                this.O();
            } else {
                this.G();
            }
            return;
        }
        e0.q((String)"No nodes can be emitted before calling skipAndEndGroup".toString());
        throw null;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final void Q(int var1_1, int var2_2, Object var3_3, Object var4_4) {
        block42: {
            block43: {
                if (!(this.q ^ true)) break block42;
                this.Z(var3_3, var1_1, var4_4);
                var9_5 = var2_2 != 0;
                var10_6 = this.L;
                var11_7 = c0.l.s;
                if (var10_6) {
                    var12_8 /* !! */  = this.D;
                    ++var12_8 /* !! */ .j;
                    var13_10 = this.F;
                    var2_2 = var13_10.r;
                    if (var9_5) {
                        var13_10.J(var1_1, var11_7, true, var11_7);
                    } else if (var4_4 != null) {
                        var12_8 /* !! */  = var3_3;
                        if (var3_3 == null) {
                            var12_8 /* !! */  = var11_7;
                        }
                        var13_10.J(var1_1, (Object)var12_8 /* !! */ , false, var4_4);
                    } else {
                        var4_4 = var3_3;
                        if (var3_3 == null) {
                            var4_4 = var11_7;
                        }
                        var13_10.J(var1_1, var4_4, false, var11_7);
                    }
                    var3_3 = this.i;
                    if (var3_3 != null) {
                        var2_2 = -2 - var2_2;
                        var4_4 = new d1(var1_1, var2_2, -1, (Object)-1);
                        var5_12 = this.j;
                        var1_1 = var3_3.b;
                        var3_3.e.put(var2_2, new y0(-1, var5_12 - var1_1, 0));
                        var3_3.d.add(var4_4);
                    }
                    this.u(var9_5, null);
                    return;
                }
                var2_2 = var2_2 == 1 && this.x != false ? 1 : 0;
                if (this.i != null) break block43;
                var5_13 = this.D.f();
                if (var2_2 != 0 || var5_13 != var1_1) ** GOTO lbl-1000
                var12_9 /* !! */  = this.D;
                var5_13 = var12_9 /* !! */ .g;
                var12_9 /* !! */  = var5_13 < var12_9 /* !! */ .h ? var12_9 /* !! */ .i(var12_9 /* !! */ .b, var5_13) : null;
                if (v4.d.c((Object)var3_3, (Object)var12_9 /* !! */ )) {
                    this.T(var4_4, var9_5);
                } else lbl-1000:
                // 2 sources

                {
                    var14_14 = this.D;
                    var14_14.getClass();
                    var15_15 = new ArrayList<E>();
                    if (var14_14.j <= 0) {
                        for (var5_13 = var14_14.g; var5_13 < var14_14.h; var5_13 += var12_9 /* !! */ [var7_17 + 3]) {
                            var7_17 = var5_13 * 5;
                            var12_9 /* !! */  = (h2)var14_14.b;
                            var8_18 = var12_9 /* !! */ [var7_17];
                            var13_11 = var14_14.i((int[])var12_9 /* !! */ , var5_13);
                            var6_16 = e0.i((int[])var12_9 /* !! */ , (int)var5_13) != false ? 1 : e0.k((int[])var12_9 /* !! */ , (int)var5_13);
                            var15_15.add(new d1((int)var8_18, var5_13, var6_16, var13_11));
                        }
                    }
                    this.i = new q1(this.j, (ArrayList)var15_15);
                }
            }
            if ((var15_15 = this.i) == null) ** GOTO lbl188
            var13_11 = var3_3 != null ? new c1(Integer.valueOf(var1_1), var3_3) : Integer.valueOf(var1_1);
            var16_19 = (HashMap)var15_15.f.getValue();
            var12_9 /* !! */  = (LinkedHashSet)var16_19.get(var13_11);
            if (var12_9 /* !! */  == null) ** GOTO lbl-1000
            if (var12_9 /* !! */  instanceof List) {
                if ((var12_9 /* !! */  = (List)var12_9 /* !! */ ).isEmpty()) {
                    while (true) {
                        var12_9 /* !! */  = null;
                        break;
                    }
                } else {
                    var12_9 /* !! */  = var12_9 /* !! */ .get(0);
                }
            } else {
                if (!(var12_9 /* !! */  = var12_9 /* !! */ .iterator()).hasNext()) ** continue;
                var12_9 /* !! */  = var12_9 /* !! */ .next();
            }
            if (var12_9 /* !! */  != null) {
                var17_20 = (LinkedHashSet)var16_19.get(var13_11);
                var14_14 = var12_9 /* !! */ ;
                if (var17_20 != null) {
                    var17_20.remove(var12_9 /* !! */ );
                    var14_14 = var12_9 /* !! */ ;
                    if (var17_20.isEmpty()) {
                        var16_19.remove(var13_11);
                        var14_14 = var12_9 /* !! */ ;
                    }
                }
            } else lbl-1000:
            // 2 sources

            {
                var14_14 = null;
            }
            var12_9 /* !! */  = (d1)var14_14;
            var13_11 = var15_15.e;
            var14_14 = var15_15.d;
            var5_13 = var15_15.b;
            if (var2_2 != 0 || var12_9 /* !! */  == null) {
                var12_9 /* !! */  = this.D;
                ++var12_9 /* !! */ .j;
                this.L = true;
                this.H = null;
                if (this.F.t) {
                    var12_9 /* !! */  = this.E.g();
                    this.F = var12_9 /* !! */ ;
                    var12_9 /* !! */ .F();
                    this.G = false;
                    this.H = null;
                }
                this.F.e();
                var15_15 = this.F;
                var2_2 = var15_15.r;
                if (var9_5) {
                    var15_15.J(var1_1, var11_7, true, var11_7);
                } else if (var4_4 != null) {
                    var12_9 /* !! */  = var3_3;
                    if (var3_3 == null) {
                        var12_9 /* !! */  = var11_7;
                    }
                    var15_15.J(var1_1, (Object)var12_9 /* !! */ , false, var4_4);
                } else {
                    var4_4 = var3_3;
                    if (var3_3 == null) {
                        var4_4 = var11_7;
                    }
                    var15_15.J(var1_1, var4_4, false, var11_7);
                }
                this.J = this.F.b(var2_2);
                var2_2 = -2 - var2_2;
                var3_3 = new d1(var1_1, var2_2, -1, (Object)-1);
                var13_11.put(var2_2, new y0(-1, this.j - var5_13, 0));
                var14_14.add(var3_3);
                var3_3 = new ArrayList<E>();
                var1_1 = var9_5 != false ? 0 : this.j;
                var3_3 = new q1(var1_1, (ArrayList)var3_3);
            } else {
                var14_14.add(var12_9 /* !! */ );
                this.j = var15_15.a((d1)var12_9 /* !! */ ) + var5_13;
                var2_2 = var12_9 /* !! */ .c;
                var3_3 = (y0)var13_11.get(var2_2);
                var1_1 = var3_3 != null ? var3_3.a : -1;
                var6_16 = var15_15.c;
                var5_13 = var1_1 - var6_16;
                if (var1_1 > var6_16) {
                    var3_3 = var13_11.values();
                    v4.d.l(var3_3, (String)"groupInfos.values");
                    for (Object var11_7 : (Iterable)var3_3) {
                        var7_17 = var11_7.a;
                        if (var7_17 == var1_1) {
                            var11_7.a = var6_16;
                            continue;
                        }
                        if (var6_16 > var7_17 || var7_17 >= var1_1) continue;
                        var11_7.a = var7_17 + 1;
                    }
                } else if (var6_16 > var1_1) {
                    var3_3 = var13_11.values();
                    v4.d.l((Object)var3_3, (String)"groupInfos.values");
                    for (Object var3_3 : (Iterable)var3_3) {
                        var7_17 = var3_3.a;
                        if (var7_17 == var1_1) {
                            var3_3.a = var6_16;
                            continue;
                        }
                        if (var1_1 + 1 > var7_17 || var7_17 >= var6_16) continue;
                        var3_3.a = var7_17 - 1;
                    }
                }
                var3_3 = this.D;
                this.P = var2_2 - (var3_3.g - this.P);
                var3_3.j(var2_2);
                if (var5_13 > 0) {
                    var3_3 = new z(var5_13, 2);
                    this.D(false);
                    var12_9 /* !! */  = this.D;
                    if (var12_9 /* !! */ .c > 0) {
                        var2_2 = var12_9 /* !! */ .i;
                        var11_7 = this.S;
                        var1_1 = var11_7.c;
                        var1_1 = var1_1 > 0 ? var11_7.b[var1_1 - 1] : -2;
                        if (var1_1 != var2_2) {
                            if (!this.Q && this.R) {
                                var13_11 = c0.w.z;
                                this.D(false);
                                this.H((f)var13_11);
                                this.Q = true;
                            }
                            if (var2_2 > 0) {
                                var12_9 /* !! */  = var12_9 /* !! */ .a(var2_2);
                                var11_7.b(var2_2);
                                var11_7 = new b0(2, (Object)var12_9 /* !! */ );
                                this.D(false);
                                this.H((f)var11_7);
                            }
                        }
                    }
                    this.H((f)var3_3);
                }
                this.T(var4_4, var9_5);
lbl188:
                // 2 sources

                var3_3 = null;
            }
            this.u(var9_5, (q1)var3_3);
            return;
        }
        e0.q((String)"A call to createNode(), emitNode() or useNode() expected".toString());
        throw null;
    }

    public final void R() {
        this.Q(-127, 0, null, null);
    }

    public final void S(int n2, l1 l12) {
        this.Q(n2, 0, l12, null);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void T(Object object, boolean bl) {
        if (bl) {
            object = this.D;
            if (((h2)object).j > 0) return;
            if (!e0.i((int[])((h2)object).b, (int)((h2)object).g)) throw new IllegalArgumentException("Expected a node group".toString());
            object.m();
            return;
        } else {
            if (object != null && this.D.e() != object) {
                object = new r(2, object);
                this.D(false);
                this.H((f)object);
            }
            this.D.m();
        }
    }

    public final void U(int n2) {
        this.Q(n2, 0, null, null);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final d0 V(int n2) {
        Object object;
        b1 b12 = null;
        this.Q(n2, 0, null, null);
        boolean bl = this.L;
        r2 r22 = this.B;
        n0 n02 = this.g;
        if (bl) {
            v4.d.k((Object)n02, (String)"null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            object = new u1((j0)n02);
            r22.b(object);
            this.e0(object);
            n2 = this.A;
        } else {
            object = this.r;
            n2 = e0.u((int)this.D.i, (ArrayList)object);
            if (n2 >= 0) {
                b12 = (b1)((ArrayList)object).remove(n2);
            }
            object = this.D;
            n2 = ((h2)object).j;
            s5.e e2 = c0.l.s;
            if (n2 <= 0 && (n2 = ((h2)object).k) < ((h2)object).l) {
                ((h2)object).k = n2 + 1;
                object = ((h2)object).d[n2];
            } else {
                object = e2;
            }
            if (v4.d.c((Object)object, (Object)e2)) {
                v4.d.k((Object)n02, (String)"null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
                object = new u1((j0)n02);
                this.e0(object);
            } else {
                v4.d.k((Object)object, (String)"null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                object = (u1)object;
            }
            n2 = b12 != null ? ((u1)object).a | 8 : ((u1)object).a & 0xFFFFFFF7;
            ((u1)object).a = n2;
            r22.b(object);
            n2 = this.A;
        }
        ((u1)object).e = n2;
        ((u1)object).a &= 0xFFFFFFEF;
        return this;
    }

    public final void W() {
        this.Q(125, 2, null, null);
        this.q = true;
    }

    public final void X() {
        i2 i22 = this.c;
        this.D = i22.f();
        this.Q(100, 0, null, null);
        g0 g02 = this.b;
        g02.k();
        this.t = g02.d();
        int n2 = this.v;
        this.w.b(n2);
        this.v = this.e(this.t);
        this.H = null;
        if (!this.p) {
            this.p = g02.c();
        }
        t2 t22 = m0.b.a;
        Object object = this.t;
        v4.d.m((Object)object, (String)"<this>");
        v4.d.m((Object)t22, (String)"key");
        object = object.containsKey(t22) ? ((object = (s2)object.get(t22)) != null ? object.getValue() : null) : t22.a.s.getValue();
        object = (Set)object;
        if (object != null) {
            object.add(i22);
            g02.i((Set)object);
        }
        this.Q(g02.e(), 0, null, null);
    }

    public final boolean Y(u1 u12, Object object) {
        v4.d.m((Object)u12, (String)"scope");
        Object object2 = u12.c;
        if (object2 == null) {
            return false;
        }
        i2 i22 = this.c;
        v4.d.m((Object)i22, (String)"slots");
        int n2 = i22.b((d)object2);
        if (this.C && n2 >= this.D.g) {
            object2 = this.r;
            int n3 = e0.u((int)n2, (ArrayList)object2);
            i22 = null;
            if (n3 < 0) {
                n3 = -(n3 + 1);
                if (object != null) {
                    i22 = new d0.c();
                    i22.add(object);
                }
                ((ArrayList)object2).add(n3, new b1(u12, n2, (d0.c)i22));
            } else if (object == null) {
                ((b1)((ArrayList)object2).get((int)n3)).c = null;
            } else {
                u12 = ((b1)((ArrayList)object2).get((int)n3)).c;
                if (u12 != null) {
                    u12.add(object);
                }
            }
            return true;
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void Z(Object object, int n2, Object object2) {
        block3: {
            block2: {
                block0: {
                    block1: {
                        if (object != null) break block0;
                        if (object2 == null || n2 != 207 || v4.d.c((Object)object2, (Object)c0.l.s)) break block1;
                        n2 = object2.hashCode();
                        break block2;
                    }
                    n2 = Integer.rotateLeft(this.M, 3) ^ n2;
                    break block3;
                }
                n2 = object instanceof Enum ? ((Enum)object).ordinal() : object.hashCode();
            }
            n2 ^= Integer.rotateLeft(this.M, 3);
        }
        this.M = n2;
    }

    public final void a() {
        this.h();
        this.h.a.clear();
        this.k.c = 0;
        this.m.c = 0;
        this.s.c = 0;
        this.w.c = 0;
        ((SparseArray)this.u.t).clear();
        h2 h22 = this.D;
        if (!h22.f) {
            h22.c();
        }
        h22 = this.F;
        if (!h22.t) {
            h22.f();
        }
        e0.E((boolean)this.F.t);
        h22 = new i2();
        this.E = h22;
        h22 = h22.g();
        h22.f();
        this.F = h22;
        this.M = 0;
        this.z = 0;
        this.q = false;
        this.L = false;
        this.x = false;
        this.C = false;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void a0(Object object, int n2, Object object2) {
        block3: {
            block2: {
                block0: {
                    block1: {
                        if (object != null) break block0;
                        if (object2 == null || n2 != 207 || v4.d.c((Object)object2, (Object)c0.l.s)) break block1;
                        n2 = object2.hashCode();
                        break block2;
                    }
                    n2 = this.M ^ n2;
                    break block3;
                }
                n2 = object instanceof Enum ? ((Enum)object).ordinal() : object.hashCode();
            }
            n2 ^= this.M;
        }
        this.M = Integer.rotateRight(n2, 3);
    }

    public final boolean b(float f2) {
        Object object = this.A();
        if (object instanceof Float && f2 == ((Number)object).floatValue()) {
            return false;
        }
        this.e0(Float.valueOf(f2));
        return true;
    }

    public final void b0(int n2, int n3) {
        if (this.f0(n2) != n3) {
            if (n2 < 0) {
                HashMap<Integer, Integer> hashMap;
                HashMap<Integer, Integer> hashMap2 = hashMap = this.o;
                if (hashMap == null) {
                    this.o = hashMap2 = new HashMap<Integer, Integer>();
                }
                hashMap2.put(n2, n3);
            } else {
                int[] nArray;
                int[] nArray2 = nArray = this.n;
                if (nArray == null) {
                    int n4 = this.D.c;
                    nArray2 = new int[n4];
                    Arrays.fill(nArray2, 0, n4, -1);
                    this.n = nArray2;
                }
                nArray2[n2] = n3;
            }
        }
    }

    public final boolean c(int n2) {
        Object object = this.A();
        if (object instanceof Integer && n2 == ((Number)object).intValue()) {
            return false;
        }
        this.e0(n2);
        return true;
    }

    public final void c0(int n2, int n3) {
        int n4 = this.f0(n2);
        if (n4 != n3) {
            r2 r22 = this.h;
            int n5 = r22.a.size() - 1;
            int n6 = n2;
            n2 = n5;
            while (n6 != -1) {
                int n7 = this.f0(n6) + (n3 - n4);
                this.b0(n6, n7);
                int n8 = n2;
                while (true) {
                    n5 = n2;
                    if (-1 >= n8) break;
                    q1 q12 = (q1)r22.a.get(n8);
                    if (q12 != null && q12.b(n6, n7)) {
                        n5 = n8 - 1;
                        break;
                    }
                    --n8;
                }
                if (n6 < 0) {
                    n6 = this.D.i;
                    n2 = n5;
                    continue;
                }
                if (e0.i((int[])this.D.b, (int)n6)) break;
                n6 = e0.l((int[])this.D.b, (int)n6);
                n2 = n5;
            }
        }
    }

    public final boolean d(long l3) {
        Object object = this.A();
        if (object instanceof Long && l3 == ((Number)object).longValue()) {
            return false;
        }
        this.e0(l3);
        return true;
    }

    public final g0.c d0(e0.e e2, e0.e e3) {
        e2 = (g0.c)e2;
        e2.getClass();
        e2 = new g0.e((g0.c)e2);
        e2.putAll((Map)e3);
        e2 = e2.a();
        this.S(204, e0.e);
        this.e(e2);
        this.e(e3);
        this.q(false);
        return e2;
    }

    public final boolean e(Object object) {
        boolean bl;
        if (!v4.d.c((Object)this.A(), (Object)object)) {
            this.e0(object);
            bl = true;
        } else {
            bl = false;
        }
        return bl;
    }

    public final void e0(Object object) {
        boolean bl = this.L;
        Set set = this.d;
        if (bl) {
            this.F.K(object);
            if (object instanceof d2) {
                this.H((f)new r(1, object));
                set.add(object);
            }
        } else {
            h2 h22 = this.D;
            int n2 = h22.k;
            int n3 = e0.n((int[])h22.b, (int)h22.i);
            if (object instanceof d2) {
                set.add(object);
            }
            object = new c0(n2 - n3 - 1, 0, object);
            this.D(true);
            this.H((f)object);
        }
    }

    public final boolean f(boolean bl) {
        Object object = this.A();
        if (object instanceof Boolean && bl == (Boolean)object) {
            return false;
        }
        this.e0(bl);
        return true;
    }

    public final int f0(int n2) {
        int n3;
        if (n2 < 0) {
            Serializable serializable = this.o;
            n2 = serializable != null && (serializable = (Integer)((HashMap)serializable).get(n2)) != null ? (Integer)serializable : 0;
            return n2;
        }
        int[] nArray = this.n;
        if (nArray != null && (n3 = nArray[n2]) >= 0) {
            return n3;
        }
        return e0.k((int[])this.D.b, (int)n2);
    }

    public final boolean g(Object object) {
        boolean bl;
        if (this.A() != object) {
            this.e0(object);
            bl = true;
        } else {
            bl = false;
        }
        return bl;
    }

    public final void g0() {
        if (this.q) {
            this.q = false;
            if (this.L ^ true) {
                Object object = this.D;
                object = object.h(object.i);
                this.O.b(object);
                if (this.x && object instanceof j) {
                    object = c0.w.u;
                    this.E();
                    this.B();
                    this.H((f)object);
                }
                return;
            }
            e0.q((String)"useNode() called while inserting".toString());
            throw null;
        }
        e0.q((String)"A call to createNode(), emitNode() or useNode() expected was not expected".toString());
        throw null;
    }

    public final void h() {
        this.i = null;
        this.j = 0;
        this.l = 0;
        this.P = 0;
        this.M = 0;
        this.q = false;
        this.Q = false;
        this.S.c = 0;
        this.B.a.clear();
        this.n = null;
        this.o = null;
    }

    public final void i(d0.b b2, j0.b b3) {
        v4.d.m((Object)b2, (String)"invalidationsRequested");
        if (this.e.isEmpty()) {
            this.n(b2, b3);
            return;
        }
        e0.q((String)"Expected applyChanges() to have been called".toString());
        throw null;
    }

    public final int j(int n2, int n3, int n4) {
        if (n2 != n3) {
            int n5;
            Object object = this.D;
            boolean bl = e0.h((int[])((h2)object).b, (int)n2);
            int[] nArray = ((h2)object).b;
            if (bl) {
                n5 = (object = object.i(nArray, n2)) != null ? (object instanceof Enum ? ((Enum)object).ordinal() : object.hashCode()) : 0;
            } else {
                int n6;
                n5 = n6 = nArray[n2 * 5];
                if (n6 == 207) {
                    object = object.b(nArray, n2);
                    n5 = n6;
                    if (object != null) {
                        n5 = v4.d.c((Object)object, (Object)c0.l.s) ? n6 : object.hashCode();
                    }
                }
            }
            n4 = n5 == 126665345 ? n5 : Integer.rotateLeft(this.j(e0.l((int[])this.D.b, (int)n2), n3, n4), 3) ^ n5;
        }
        return n4;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object k(s1 var1_1) {
        block15: {
            v4.d.m((Object)var1_1 /* !! */ , (String)"key");
            var7_2 /* !! */  = this.H;
            var8_3 = null;
            if (var7_2 /* !! */  == null) {
                var3_4 = this.D.i;
                var6_5 = this.L;
                var9_6 = e0.c;
                if (var6_5 && this.G) {
                    var2_7 = this.F.s;
                    while (var2_7 > 0) {
                        var7_2 /* !! */  = this.F;
                        if (var7_2 /* !! */ .b[var7_2 /* !! */ .p(var2_7) * 5] == 202) {
                            var10_10 /* !! */  = this.F;
                            var4_8 /* !! */  = var10_10 /* !! */ .p(var2_7);
                            if (e0.h((int[])var10_10 /* !! */ .b, (int)var4_8 /* !! */ )) {
                                var7_2 /* !! */  = var10_10 /* !! */ .c;
                                var10_10 /* !! */  = (h2)var10_10 /* !! */ .b;
                                var5_9 = var4_8 /* !! */  * 5;
                                var4_8 /* !! */  = (int)var10_10 /* !! */ [var5_9 + 4];
                                var7_2 /* !! */  = var7_2 /* !! */ [e0.s((int)(var10_10 /* !! */ [var5_9 + 1] >> 30)) + var4_8 /* !! */ ];
                            } else {
                                var7_2 /* !! */  = null;
                            }
                            if (v4.d.c((Object)var7_2 /* !! */ , (Object)var9_6)) {
                                var7_2 /* !! */  = this.F;
                                var7_2 /* !! */  = e0.g((int[])var7_2 /* !! */ .b, (int)(var2_7 = var7_2 /* !! */ .p(var2_7))) != false ? var7_2 /* !! */ .c[var7_2 /* !! */ .d(var7_2 /* !! */ .b, var2_7)] : c0.l.s;
                                v4.d.k((Object)var7_2 /* !! */ , (String)"null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.State<kotlin.Any?>>{ androidx.compose.runtime.ComposerKt.CompositionLocalMap }");
                                var7_2 /* !! */  = (e0.e)var7_2 /* !! */ ;
lbl28:
                                // 2 sources

                                while (true) {
                                    this.H = var7_2 /* !! */ ;
                                    break block15;
                                    break;
                                }
                            }
                        }
                        var7_2 /* !! */  = this.F;
                        var2_7 = var7_2 /* !! */ .y(var7_2 /* !! */ .b, var2_7);
                    }
                }
                if (this.D.c > 0) {
                    var2_7 = var3_4;
                    while (var2_7 > 0) {
                        var10_10 /* !! */  = this.D;
                        var7_2 /* !! */  = (l1)var10_10 /* !! */ .b;
                        if (var7_2 /* !! */ [var2_7 * 5] == 202 && v4.d.c((Object)var10_10 /* !! */ .i((int[])var7_2 /* !! */ , var2_7), (Object)var9_6)) {
                            var7_2 /* !! */  = var9_6 = (e0.e)((SparseArray)this.u.t).get(var2_7);
                            if (var9_6 == null) {
                                var7_2 /* !! */  = this.D;
                                var7_2 /* !! */  = var7_2 /* !! */ .b(var7_2 /* !! */ .b, var2_7);
                                v4.d.k((Object)var7_2 /* !! */ , (String)"null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.State<kotlin.Any?>>{ androidx.compose.runtime.ComposerKt.CompositionLocalMap }");
                                var7_2 /* !! */  = (e0.e)var7_2 /* !! */ ;
                            }
                            this.H = var7_2 /* !! */ ;
                            break block15;
                        }
                        var2_7 = e0.l((int[])this.D.b, (int)var2_7);
                    }
                }
                var7_2 /* !! */  = this.t;
                ** continue;
            }
        }
        v4.d.m((Object)var7_2 /* !! */ , (String)"<this>");
        if (var7_2 /* !! */ .containsKey(var1_1 /* !! */ )) {
            var7_2 /* !! */  = (s2)var7_2 /* !! */ .get(var1_1 /* !! */ );
            var1_1 /* !! */  = var8_3;
            if (var7_2 /* !! */  != null) {
                var1_1 /* !! */  = var7_2 /* !! */ .getValue();
            }
        } else {
            var1_1 /* !! */  = var1_1 /* !! */ .a.s.getValue();
        }
        return var1_1 /* !! */ ;
    }

    public final void l(i7.a a2) {
        v4.d.m((Object)a2, (String)"factory");
        if (this.q) {
            this.q = false;
            if (this.L) {
                a1 a12 = this.k;
                int n2 = a12.b[a12.c - 1];
                a12 = this.F;
                a12 = a12.b(a12.s);
                ++this.l;
                a2 = new q(a2, (d)a12, n2);
                this.K.add(a2);
                a2 = new c0(n2, 1, (Object)a12);
                this.T.b((Object)a2);
                return;
            }
            e0.q((String)"createNode() can only be called when inserting".toString());
            throw null;
        }
        e0.q((String)"A call to createNode(), emitNode() or useNode() expected was not expected".toString());
        throw null;
    }

    public final void m() {
        Trace.beginSection((String)"Compose:Composer.dispose");
        try {
            this.b.l((m)this);
            this.B.a.clear();
            this.r.clear();
            this.e.clear();
            ((SparseArray)this.u.t).clear();
            this.a.clear();
            return;
        }
        finally {
            Trace.endSection();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void n(d0.b object, j0.b b2) {
        Throwable throwable3;
        Throwable throwable22;
        ArrayList arrayList;
        block14: {
            d d3;
            d0.c c2;
            Object object2;
            block13: {
                block12: {
                    if (!(this.C ^ true)) {
                        e0.q((String)"Reentrant composition is not supported".toString());
                        throw null;
                    }
                    Trace.beginSection((String)"Compose:recompose");
                    this.A = l0.o.i().d();
                    ((SparseArray)this.u.t).clear();
                    int n2 = object.a;
                    int n3 = 0;
                    while (true) {
                        arrayList = this.r;
                        if (n3 >= n2) break block12;
                        object2 = ((Object[])object.b)[n3];
                        v4.d.k((Object)object2, (String)"null cannot be cast to non-null type Key of androidx.compose.runtime.collection.IdentityArrayMap");
                        c2 = (d0.c)((Object[])object.c)[n3];
                        object2 = (u1)object2;
                        d3 = ((u1)object2).c;
                        if (d3 == null) break;
                        int n4 = d3.a;
                        d3 = new b1((u1)object2, n4, c2);
                        arrayList.add(d3);
                        ++n3;
                        continue;
                        break;
                    }
                    Trace.endSection();
                    return;
                }
                try {
                    if (arrayList.size() > 1) {
                        object = new v(0);
                        z6.l.z0((List)arrayList, (Comparator)object);
                    }
                    this.j = 0;
                    this.C = true;
                }
                catch (Throwable throwable22) {}
                try {
                    this.X();
                    object = this.A();
                    if (object == b2 || b2 == null) break block13;
                    this.e0(b2);
                }
                catch (Throwable throwable3) {
                    break block14;
                }
            }
            c2 = new u(this, 0);
            object2 = new u(this, 1);
            d3 = new o((Object)b2, (Object)this, object, 1);
            e0.A((c)c2, (c)object2, (i7.a)d3);
            this.t();
            this.C = false;
            arrayList.clear();
            Trace.endSection();
            return;
        }
        this.C = false;
        arrayList.clear();
        this.a();
        throw throwable3;
        Trace.endSection();
        throw throwable22;
    }

    public final void o(int n2, int n3) {
        if (n2 > 0 && n2 != n3) {
            this.o(e0.l((int[])this.D.b, (int)n2), n3);
            if (e0.i((int[])this.D.b, (int)n2)) {
                Object object = this.D.h(n2);
                this.O.b(object);
            }
        }
    }

    public final void p() {
        boolean bl = this.y >= 0;
        this.x = bl;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void q(boolean bl) {
        Object object;
        boolean bl2;
        ArrayList arrayList;
        ArrayList arrayList2;
        q1 q12;
        int n2;
        int n3;
        int n4;
        Object object2;
        int n5;
        int n6;
        Object object3;
        block43: {
            List list;
            if (this.L) {
                object3 = this.F;
                n6 = ((l2)object3).s;
                n5 = ((l2)object3).b[object3.p(n6) * 5];
                object2 = this.F;
                n4 = object2.p(n6);
                if (e0.h((int[])((l2)object2).b, (int)n4)) {
                    object3 = ((l2)object2).c;
                    object2 = ((l2)object2).b;
                    n3 = object2[(n4 *= 5) + 4];
                    object3 = object3[e0.s((int)(object2[n4 + 1] >> 30)) + n3];
                } else {
                    object3 = null;
                }
                object2 = this.F;
                n6 = object2.p(n6);
                object2 = e0.g((int[])((l2)object2).b, (int)n6) ? (Object)((l2)object2).c[object2.d(((l2)object2).b, n6)] : (Object)c0.l.s;
                this.a0(object3, n5, object2);
            } else {
                object3 = this.D;
                n5 = ((h2)object3).i;
                object2 = ((h2)object3).b;
                n6 = object2[n5 * 5];
                object2 = object3.i((int[])object2, n5);
                object3 = this.D;
                this.a0(object2, n6, object3.b(((h2)object3).b, n5));
            }
            n2 = this.l;
            q12 = this.i;
            arrayList2 = this.r;
            if (q12 == null || (list = q12.a).size() <= 0) break block43;
            arrayList = q12.d;
            v4.d.m((Object)arrayList, (String)"<this>");
            object3 = new HashSet(arrayList.size());
            n6 = arrayList.size();
            for (n5 = 0; n5 < n6; ++n5) {
                ((HashSet)object3).add(arrayList.get(n5));
            }
            object2 = new LinkedHashSet();
            n4 = arrayList.size();
            n6 = list.size();
            n5 = 0;
            int n7 = 0;
            int n8 = 0;
            while (true) {
                HashMap hashMap;
                block42: {
                    y0 y02;
                    int n9;
                    int n10;
                    Object object4;
                    block52: {
                        block51: {
                            block44: {
                                block49: {
                                    block50: {
                                        int n11;
                                        block48: {
                                            block47: {
                                                block46: {
                                                    block45: {
                                                        if (n5 >= n6) break block44;
                                                        object4 = (d1)list.get(n5);
                                                        bl2 = ((HashSet)object3).contains(object4);
                                                        n11 = q12.b;
                                                        if (bl2) break block45;
                                                        this.J(q12.a((d1)object4) + n11, ((d1)object4).d);
                                                        n3 = ((d1)object4).c;
                                                        q12.b(n3, 0);
                                                        object = this.D;
                                                        this.P = n3 - (((h2)object).g - this.P);
                                                        object.j(n3);
                                                        this.I();
                                                        this.D.k();
                                                        e0.m((int)n3, (int)(e0.f((int[])this.D.b, (int)n3) + n3), (ArrayList)arrayList2);
                                                        break block46;
                                                    }
                                                    if (!object2.contains(object4)) break block47;
                                                }
                                                n3 = n5 + 1;
                                                break block48;
                                            }
                                            n3 = n5;
                                            if (n7 >= n4) break block48;
                                            object = (d1)arrayList.get(n7);
                                            hashMap = q12.e;
                                            if (object == object4) break block49;
                                            n10 = q12.a((d1)object);
                                            object2.add(object);
                                            if (n10 != n8) {
                                                object4 = (y0)hashMap.get(((d1)object).c);
                                                n9 = object4 != null ? ((y0)object4).c : ((d1)object).d;
                                            }
                                            break block50;
                                        }
                                        object = object3;
                                        n5 = n3;
                                        continue;
                                        n3 = n10 + n11;
                                        int n12 = n11 + n8;
                                        if (n9 > 0) {
                                            n11 = this.X;
                                            if (n11 > 0 && this.V == n3 - n11 && this.W == n12 - n11) {
                                                this.X = n11 + n9;
                                            } else {
                                                this.C();
                                                this.V = n3;
                                                this.W = n12;
                                                this.X = n9;
                                            }
                                        }
                                        if (n10 > n8) break block51;
                                        n3 = n5;
                                        if (n8 <= n10) break block42;
                                        break block52;
                                    }
                                    n3 = n5;
                                    break block42;
                                }
                                n3 = n5 + 1;
                                break block42;
                            }
                            this.C();
                            if (list.size() > 0) {
                                object3 = this.D;
                                this.P = ((h2)object3).h - (((h2)object3).g - this.P);
                                object3.l();
                            }
                            break;
                        }
                        object4 = hashMap.values();
                        v4.d.l((Object)object4, (String)"groupInfos.values");
                        y02 = ((Iterable)object4).iterator();
                        while (true) {
                            n3 = n5;
                            if (y02.hasNext()) {
                                object4 = (y0)y02.next();
                                n3 = ((y0)object4).b;
                                if (n10 <= n3 && n3 < n10 + n9) {
                                    n3 = n3 - n10 + n8;
                                } else {
                                    if (n8 > n3 || n3 >= n10) continue;
                                    n3 += n9;
                                }
                                ((y0)object4).b = n3;
                                continue;
                            }
                            break block42;
                            break;
                        }
                    }
                    object4 = hashMap.values();
                    v4.d.l((Object)object4, (String)"groupInfos.values");
                    object4 = ((Iterable)object4).iterator();
                    while (true) {
                        n3 = n5;
                        if (!object4.hasNext()) break;
                        y02 = (y0)object4.next();
                        n3 = y02.b;
                        if (n10 <= n3 && n3 < n10 + n9) {
                            n3 = n3 - n10 + n8;
                        } else {
                            if (n10 + 1 > n3 || n3 >= n8) continue;
                            n3 -= n9;
                        }
                        y02.b = n3;
                    }
                }
                ++n7;
                v4.d.m((Object)object, (String)"keyInfo");
                hashMap = (y0)hashMap.get(((d1)object).c);
                n5 = hashMap != null ? ((y0)hashMap).c : ((d1)object).d;
                n8 += n5;
                object = object3;
                n5 = n3;
            }
        }
        n5 = this.j;
        while (true) {
            block53: {
                block55: {
                    block54: {
                        object3 = this.D;
                        if (((h2)object3).j <= 0 && (n6 = ((h2)object3).g) != ((h2)object3).h) break block53;
                        bl2 = this.L;
                        object3 = this.S;
                        n6 = -1;
                        if (!bl2) break block54;
                        arrayList = this.K;
                        n5 = n2;
                        if (bl) {
                            arrayList.add(this.T.a());
                            n5 = 1;
                        }
                        object2 = this.D;
                        n6 = ((h2)object2).j;
                        if (n6 <= 0) {
                            throw new IllegalArgumentException("Unbalanced begin/end empty".toString());
                        }
                        ((h2)object2).j = n6 - 1;
                        object2 = this.F;
                        n4 = ((l2)object2).s;
                        object2.j();
                        if (this.D.j <= 0) {
                            n6 = -2;
                            n4 = -2 - n4;
                            this.F.k();
                            this.F.f();
                            q12 = this.J;
                            bl = arrayList.isEmpty();
                            object2 = c0.w.z;
                            if (bl) {
                                arrayList = new p1((Object)this.E, 3, (Object)q12);
                                this.D(false);
                                q12 = this.D;
                                if (q12.c > 0) {
                                    n3 = q12.i;
                                    n2 = ((a1)object3).c;
                                    if (n2 > 0) {
                                        n6 = ((a1)object3).b[n2 - 1];
                                    }
                                    if (n6 != n3) {
                                        if (!this.Q && this.R) {
                                            this.D(false);
                                            this.H((f)object2);
                                            this.Q = true;
                                        }
                                        if (n3 > 0) {
                                            object2 = q12.a(n3);
                                            object3.b(n3);
                                            object3 = new b0(2, object2);
                                            this.D(false);
                                            this.H((f)object3);
                                        }
                                    }
                                }
                                this.H((f)arrayList);
                            } else {
                                object = z6.o.T0((Collection)arrayList);
                                arrayList.clear();
                                this.E();
                                this.B();
                                arrayList = new a0((Object)this.E, (Object)q12, object, 0);
                                this.D(false);
                                q12 = this.D;
                                if (q12.c > 0) {
                                    n3 = q12.i;
                                    n2 = ((a1)object3).c;
                                    if (n2 > 0) {
                                        n6 = ((a1)object3).b[n2 - 1];
                                    }
                                    if (n6 != n3) {
                                        if (!this.Q && this.R) {
                                            this.D(false);
                                            this.H((f)object2);
                                            this.Q = true;
                                        }
                                        if (n3 > 0) {
                                            object2 = q12.a(n3);
                                            object3.b(n3);
                                            object3 = new b0(2, object2);
                                            this.D(false);
                                            this.H((f)object3);
                                        }
                                    }
                                }
                                this.H((f)arrayList);
                            }
                            this.L = false;
                            if (this.c.t != 0) {
                                this.b0(n4, 0);
                                this.c0(n4, n5);
                            }
                        }
                        break block55;
                    }
                    if (bl) {
                        this.K();
                    }
                    n4 = this.D.i;
                    n3 = ((a1)object3).c;
                    n5 = n3 > 0 ? ((a1)object3).b[n3 - 1] : -1;
                    if ((n5 = n5 <= n4 ? 1 : 0) == 0) {
                        e0.q((String)"Missed recording an endGroup".toString());
                        throw null;
                    }
                    n5 = n6;
                    if (n3 > 0) {
                        n5 = ((a1)object3).b[n3 - 1];
                    }
                    if (n5 == n4) {
                        object3.a();
                        object3 = c0.w.v;
                        this.D(false);
                        this.H((f)object3);
                    }
                    if (n2 != this.f0(n5 = this.D.i)) {
                        this.c0(n5, n2);
                    }
                    n5 = n2;
                    if (bl) {
                        n5 = 1;
                    }
                    this.D.d();
                    this.C();
                }
                object3 = (q1)this.h.a();
                if (object3 != null && !bl2) {
                    ++((q1)object3).c;
                }
                this.i = object3;
                this.j = this.k.a() + n5;
                this.l = this.m.a() + n5;
                return;
            }
            this.I();
            this.J(n5, this.D.k());
            e0.m((int)n6, (int)this.D.g, (ArrayList)arrayList2);
        }
    }

    public final void r() {
        int n2;
        this.q(false);
        u1 u12 = this.v();
        if (u12 != null && ((n2 = u12.a) & 1) != 0) {
            u12.a = n2 | 2;
        }
    }

    public final u1 s() {
        d0.a a2;
        block12: {
            Object object;
            block14: {
                int n2;
                d0.a a3;
                block13: {
                    object = this.B;
                    boolean bl = object.a.isEmpty();
                    a3 = null;
                    object = bl ^ true ? (u1)object.a() : null;
                    if (object != null) {
                        object.a &= 0xFFFFFFF7;
                    }
                    if (object != null) {
                        int n3 = this.A;
                        a2 = object.f;
                        if (a2 != null && (object.a & 0x10) == 0) {
                            int n4 = a2.a;
                            for (n2 = 0; n2 < n4; ++n2) {
                                v4.d.k((Object)a2.b[n2], (String)"null cannot be cast to non-null type kotlin.Any");
                                if (a2.c[n2] == n3) continue;
                                a2 = new k2(n3, 3, object, (Object)a2);
                                break;
                            }
                        } else {
                            a2 = null;
                        }
                        if (a2 != null) {
                            this.H((f)new p1((Object)a2, 1, (Object)this));
                        }
                    }
                    a2 = a3;
                    if (object == null) break block12;
                    n2 = object.a;
                    if ((n2 & 0x10) == 0) break block13;
                    a2 = a3;
                    break block12;
                }
                if ((1 & n2) != 0) break block14;
                a2 = a3;
                if (!this.p) break block12;
            }
            if (object.c == null) {
                if (this.L) {
                    a2 = this.F;
                    a2 = a2.b(a2.s);
                } else {
                    a2 = this.D;
                    a2 = a2.a(a2.i);
                }
                object.c = a2;
            }
            object.a &= 0xFFFFFFFB;
            a2 = object;
        }
        this.q(false);
        return a2;
    }

    public final void t() {
        this.q(false);
        this.b.b();
        this.q(false);
        if (this.Q) {
            w w2 = c0.w.v;
            this.D(false);
            this.H((f)w2);
            this.Q = false;
        }
        this.E();
        if (this.h.a.isEmpty()) {
            if (this.S.c == 0) {
                this.h();
                this.D.c();
                return;
            }
            e0.q((String)"Missed recording an endGroup()".toString());
            throw null;
        }
        e0.q((String)"Start/end imbalance".toString());
        throw null;
    }

    public final void u(boolean bl, q1 q12) {
        this.h.b((Object)this.i);
        this.i = q12;
        this.k.b(this.j);
        if (bl) {
            this.j = 0;
        }
        this.m.b(this.l);
        this.l = 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final u1 v() {
        if (this.z != 0) return null;
        Object object = this.B;
        if (!(((r2)object).a.isEmpty() ^ true)) return null;
        object = ((r2)object).a;
        return (u1)((ArrayList)object).get(((ArrayList)object).size() - 1);
    }

    public final boolean w() {
        u1 u12;
        boolean bl = this.v || (u12 = this.v()) != null && (u12.a & 4) != 0;
        return bl;
    }

    public final boolean x() {
        u1 u12;
        boolean bl = !(this.L || this.x || this.v || (u12 = this.v()) == null || (u12.a & 8) != 0);
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void y(ArrayList arrayList) {
        Throwable throwable2;
        List list;
        block4: {
            List list2 = this.f;
            list = this.e;
            try {
                this.e = list2;
                this.H((f)c0.w.x);
                if (arrayList.size() <= 0) {
                    this.H((f)c0.w.t);
                    this.P = 0;
                    this.e = list;
                    return;
                }
            }
            catch (Throwable throwable2) {
                break block4;
            }
            {
                arrayList = (y6.e)arrayList.get(0);
                a2.a.v((Object)((y6.e)arrayList).s);
                a2.a.v((Object)((y6.e)arrayList).t);
                throw null;
            }
        }
        this.e = list;
        throw throwable2;
    }
}
