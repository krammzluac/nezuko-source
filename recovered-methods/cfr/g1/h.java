/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  b1.v
 *  d0.h
 *  e1.a
 *  e1.b0
 *  e1.c0
 *  e1.e0
 *  e1.k
 *  e1.m
 *  e1.z
 *  f1.d
 *  f1.g
 *  g1.a0
 *  g1.c1
 *  g1.d1
 *  g1.f
 *  g1.g
 *  g1.i
 *  g1.i0
 *  g1.j1
 *  g1.k1
 *  g1.m1
 *  g1.n
 *  g1.n1
 *  g1.o
 *  g1.p
 *  g1.q0
 *  g1.q1
 *  g1.v0
 *  i1.a
 *  i1.f
 *  i1.g
 *  i1.q
 *  i7.a
 *  i7.c
 *  n0.m
 *  n0.n
 *  p0.e
 *  q0.c
 *  q0.g
 *  q0.h
 *  q0.j
 *  q0.q
 *  v4.d
 *  w1.g
 *  y6.a
 */
package g1;

import androidx.compose.ui.platform.AndroidComposeView;
import b1.v;
import e1.b0;
import e1.c0;
import e1.e0;
import e1.k;
import e1.z;
import g1.a0;
import g1.c1;
import g1.d1;
import g1.f;
import g1.g;
import g1.i;
import g1.i0;
import g1.j1;
import g1.k1;
import g1.m1;
import g1.n;
import g1.n1;
import g1.o;
import g1.p;
import g1.q0;
import g1.q1;
import g1.v0;
import i1.q;
import java.util.ArrayList;
import java.util.Set;
import n0.m;
import p0.e;
import q0.c;
import q0.j;
import v4.d;
import y6.a;

public abstract class h {
    public static final f a = new Object();

    public static final long a(float f2, boolean bl) {
        long l = Float.floatToIntBits(f2);
        long l2 = bl ? 1L : 0L;
        return l2 & 0xFFFFFFFFL | l << 32;
    }

    public static final void b(d0.h h2, n0.n objectArray) {
        objectArray = h.q((n)objectArray).m();
        int n2 = objectArray.u;
        if (n2 > 0) {
            int n3;
            --n2;
            objectArray = objectArray.s;
            do {
                h2.b((Object)((i0)objectArray[n2]).P.e);
                n2 = n3 = n2 - 1;
            } while (n3 >= 0);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static final int c(q0 object, e1.a object2) {
        q0 q02 = object.Q();
        if (q02 != null) {
            long l;
            boolean bl = object.U().c().containsKey(object2);
            int n2 = Integer.MIN_VALUE;
            if (bl) {
                if ((object = (Integer)object.U().c().get(object2)) == null) return n2;
                return (Integer)object;
            }
            int n3 = q02.P((e1.a)object2);
            if (n3 == Integer.MIN_VALUE) return n2;
            q02.w = true;
            ((q0)object).x = true;
            object.Y();
            q02.w = false;
            ((q0)object).x = false;
            if (object2 instanceof k) {
                l = q02.W();
                n2 = w1.g.c;
                l &= 0xFFFFFFFFL;
                return n3 + (int)l;
            }
            l = q02.W();
            n2 = w1.g.c;
            l >>= 32;
            return n3 + (int)l;
        }
        object2 = new StringBuilder("Child of ");
        ((StringBuilder)object2).append(object);
        ((StringBuilder)object2).append(" cannot be null when calculating alignment line");
        throw new IllegalStateException(((StringBuilder)object2).toString().toString());
    }

    public static final n0.n d(n n2, int n3) {
        n0.n n4 = ((n0.n)n2).s.w;
        Object var4_3 = null;
        if (n4 == null) {
            n4 = var4_3;
        } else {
            n2 = n4;
            if ((n4.u & n3) == 0) {
                n4 = var4_3;
            } else {
                while (true) {
                    n4 = var4_3;
                    if (n2 == null) break;
                    int n5 = n2.t;
                    if ((n5 & 2) != 0) {
                        n4 = var4_3;
                        break;
                    }
                    if ((n5 & n3) != 0) {
                        n4 = n2;
                        break;
                    }
                    n2 = n2.w;
                }
            }
        }
        return n4;
    }

    public static final void e(i0 i02, d0.h h2, g g2) {
        Object[] objectArray = i02.m();
        int n2 = objectArray.u;
        if (n2 > 0) {
            int n3;
            objectArray = objectArray.s;
            int n4 = 0;
            do {
                Object object = (i0)objectArray[n4];
                n3 = h2.u;
                object = g2.invoke(object);
                if (n3 <= n4) {
                    h2.b(object);
                } else {
                    Object[] objectArray2 = h2.s;
                    Object object2 = objectArray2[n4];
                    objectArray2[n4] = object;
                }
                n4 = n3 = n4 + 1;
            } while (n3 < n2);
        }
        h2.n(i02.i().size(), h2.u);
    }

    public static final ArrayList f(n n2, int n3) {
        Object object = ((n0.n)n2).s;
        if (object.B) {
            object = object.v;
            i0 i02 = h.q(n2);
            n2 = null;
            while (i02 != null) {
                n n4 = n2;
                if ((i02.P.e.u & n3) != 0) {
                    n0.n n5 = object;
                    while (true) {
                        n4 = n2;
                        if (n5 == null) break;
                        object = n2;
                        if ((n5.t & n3) != 0) {
                            object = n2;
                            if (n2 == null) {
                                object = new ArrayList();
                            }
                            object.add(n5);
                        }
                        n5 = n5.v;
                        n2 = object;
                    }
                }
                if ((i02 = i02.k()) != null && (n2 = i02.P) != null) {
                    object = n2.d;
                    n2 = n4;
                    continue;
                }
                object = null;
                n2 = n4;
            }
            return n2;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    /*
     * Unable to fully structure code
     */
    public static final void g(n0.n var0, int var1_1) {
        block20: {
            block21: {
                if (!var0.B) break block20;
                if ((var0.t & 2) != 0 && var0 instanceof a0) {
                    h.q((n)((a0)var0)).s();
                    if (var1_1 == 2) {
                        var2_2 = h.p((n)var0, 2);
                        var2_2.B = true;
                        if (var2_2.Q != null) {
                            var2_2.t0(null, false);
                        }
                    }
                }
                if ((var0.t & 256) != 0 && var0 instanceof p) {
                    h.q((n)var0).s();
                }
                if ((var0.t & 4) != 0 && var0 instanceof o) {
                    h.l((o)var0);
                }
                if ((var0.t & 8) != 0 && var0 instanceof q1) {
                    ((AndroidComposeView)h.r((n)((q1)var0))).y();
                }
                if ((var0.t & 64) != 0 && var0 instanceof m1) {
                    var2_2 = h.q((n)((m1)var0)).Q;
                    var2_2.k.B = true;
                    var2_2 = var2_2.l;
                    if (var2_2 != null) {
                        var2_2.E = true;
                    }
                }
                if ((var0.t & 1024) != 0 && var0 instanceof q0.q) {
                    if (var1_1 == 2) {
                        var0.m();
                    } else {
                        var3_3 = h.r((n)var0).getFocusOwner();
                        var2_2 = (q0.q)var0;
                        var3_3 = (q0.g)var3_3;
                        var3_3.getClass();
                        var3_3 = var3_3.b;
                        var3_3.getClass();
                        var3_3.a((Set)var3_3.t, (Object)var2_2);
                    }
                }
                if ((var0.t & 2048) == 0 || !(var0 instanceof j)) break block21;
                var4_4 = (j)var0;
                i.b = null;
                var4_4.f((q0.h)i.a);
                if (i.b == null) break block21;
                if (var1_1 != 2) ** GOTO lbl73
                var2_2 = ((n0.n)var4_4).s;
                if (var2_2.B) {
                    var3_3 = new n0.n[16];
                    var5_5 = new Object();
                    var5_5.s = var3_3;
                    var5_5.u = 0;
                    var3_3 = var2_2.w;
                    if (var3_3 == null) {
                        while (true) {
                            h.b((d0.h)var5_5, (n0.n)var2_2);
                            break;
                        }
                    } else {
                        var5_5.b((Object)var3_3);
                    }
                    block1: while (var5_5.k()) {
                        var2_2 = (n0.n)var5_5.m(var5_5.u - 1);
                        var3_3 = var2_2;
                        if ((var2_2.u & 1024) == 0) ** continue;
                        while (var3_3 != null) {
                            if ((var3_3.t & 1024) != 0) {
                                if (!(var3_3 instanceof q0.q)) continue block1;
                                var2_2 = (q0.q)var3_3;
                                var3_3 = (q0.g)h.r((n)var4_4).getFocusOwner();
                                var3_3.getClass();
                                var3_3 = var3_3.b;
                                var3_3.getClass();
                                var3_3.a((Set)var3_3.t, (Object)var2_2);
                                continue block1;
                            }
                            var3_3 = var3_3.w;
                        }
                    }
                } else {
                    throw new IllegalStateException("Check failed.".toString());
lbl73:
                    // 1 sources

                    var2_2 = (q0.g)h.r((n)var0).getFocusOwner();
                    var2_2.getClass();
                    var2_2 = var2_2.b;
                    var2_2.getClass();
                    var2_2.a((Set)var2_2.v, (Object)var4_4);
                }
            }
            if ((var0.t & 4096) != 0 && var0 instanceof c && var1_1 != 2) {
                var2_2 = h.r((n)var0).getFocusOwner();
                var0 = (c)var0;
                var2_2 = (q0.g)var2_2;
                var2_2.getClass();
                var2_2 = var2_2.b;
                var2_2.getClass();
                var2_2.a((Set)var2_2.u, (Object)var0);
            }
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public static final int h(m m2) {
        int n2;
        int n3;
        block10: {
            block9: {
                d.m((Object)m2, (String)"element");
                n3 = m2 instanceof e1.m ? 3 : 1;
                n2 = n3;
                if (m2 instanceof e) {
                    n2 = n3 | 4;
                }
                n3 = n2;
                if (m2 instanceof i1.g) {
                    n3 = n2 | 8;
                }
                n2 = n3;
                if (m2 instanceof v) {
                    n2 = n3 | 0x10;
                }
                if (m2 instanceof f1.d) break block9;
                n3 = n2;
                if (!(m2 instanceof f1.g)) break block10;
            }
            n3 = n2 | 0x20;
        }
        n2 = n3;
        if (m2 instanceof z) {
            n2 = n3 | 0x100;
        }
        n3 = n2;
        if (m2 instanceof e0) {
            n3 = n2 | 0x40;
        }
        if (m2 instanceof b0 || m2 instanceof c0) {
            n3 |= 0x80;
        }
        return n3;
    }

    /*
     * Could not resolve type clashes
     * Unable to fully structure code
     */
    public static final i1.f i(q1 var0) {
        block11: {
            d.m((Object)var0 /* !! */ , (String)"<this>");
            var3_1 = ((n0.n)var0 /* !! */ ).s.w;
            var2_2 = null;
            if (var3_1 == null) lbl-1000:
            // 3 sources

            {
                while (true) {
                    var1_3 /* !! */  = null;
                    break block11;
                    break;
                }
            }
            var1_3 /* !! */  = var3_1;
            if ((var3_1.u & 8) == 0) ** GOTO lbl-1000
            while (true) {
                if (var1_3 /* !! */  != null) ** break;
                ** continue;
                if ((var1_3 /* !! */ .t & 8) != 0) break;
                var1_3 /* !! */  = var1_3 /* !! */ .w;
            }
        }
        if (!(var1_3 /* !! */  instanceof q1)) {
            var1_3 /* !! */  = var2_2;
        }
        if ((var1_3 /* !! */  = (q1)var1_3 /* !! */ ) != null && !var0 /* !! */ .h().u) {
            var0 /* !! */  = var0 /* !! */ .h();
            var0 /* !! */ .getClass();
            var4_4 = new i1.f();
            var4_4.t = var0 /* !! */ .t;
            var4_4.u = var0 /* !! */ .u;
            var3_1 = var4_4.s;
            var3_1.putAll(var0 /* !! */ .s);
            var0 /* !! */  = h.i((q1)var1_3 /* !! */ );
            d.m((Object)var0 /* !! */ , (String)"peer");
            if (var0 /* !! */ .t) {
                var4_4.t = true;
            }
            if (var0 /* !! */ .u) {
                var4_4.u = true;
            }
            for (q1 var0 : var0 /* !! */ .s.entrySet()) {
                var6_6 = (q)var0 /* !! */ .getKey();
                var7_7 = var0 /* !! */ .getValue();
                if (!var3_1.containsKey(var6_6)) {
                    var3_1.put(var6_6, var7_7);
                    continue;
                }
                if (!(var7_7 instanceof i1.a)) continue;
                var0 /* !! */  = var3_1.get(var6_6);
                d.k((Object)var0 /* !! */ , (String)"null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                var2_2 = (i1.a)var0 /* !! */ ;
                var1_3 /* !! */  = var2_2.a;
                var0 /* !! */  = var1_3 /* !! */ ;
                if (var1_3 /* !! */  == null) {
                    var0 /* !! */  = ((i1.a)var7_7).a;
                }
                var2_2 = var2_2.b;
                var1_3 /* !! */  = var2_2;
                if (var2_2 == null) {
                    var1_3 /* !! */  = ((i1.a)var7_7).b;
                }
                var3_1.put(var6_6, new i1.a((String)var0 /* !! */ , (a)var1_3 /* !! */ ));
            }
            return var4_4;
        }
        return var0 /* !! */ .h();
    }

    public static final int j(int[] nArray) {
        return Math.min(nArray[2] - nArray[0], nArray[3] - nArray[1]);
    }

    public static final boolean k(int n2) {
        boolean bl = (n2 & 0x80) != 0;
        return bl;
    }

    public static final void l(o o2) {
        d.m((Object)o2, (String)"<this>");
        if (((n0.n)o2).s.B) {
            h.p((n)o2, 1).p0();
        }
    }

    public static final boolean m(n1 n12) {
        d.m((Object)n12, (String)"<this>");
        return ((n0.n)n12).s.B;
    }

    public static final n0.n n(n n2, int n3) {
        d.m((Object)n2, (String)"<this>");
        n0.n n4 = ((n0.n)n2).s;
        if (n4.B) {
            n0.n n5 = n4.v;
            n4 = h.q(n2);
            n2 = n5;
            while (n4 != null) {
                if ((n4.P.e.u & n3) != 0) {
                    while (n2 != null) {
                        if ((n2.t & n3) != 0) {
                            return n2;
                        }
                        n2 = n2.v;
                    }
                }
                if ((n4 = n4.k()) != null && (n2 = n4.P) != null) {
                    n2 = n2.d;
                    continue;
                }
                n2 = null;
            }
            return null;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public static final void o(n0.n n2, i7.a a2) {
        v0 v02;
        d.m((Object)n2, (String)"<this>");
        v0 v03 = v02 = n2.x;
        if (v02 == null) {
            n2.x = v03 = new v0((d1)n2);
        }
        h.r((n)n2).getSnapshotObserver().a((k1)v03, (i7.c)g.D, a2);
    }

    public static final c1 p(n n2, int n3) {
        d.m((Object)n2, (String)"$this$requireCoordinator");
        c1 c12 = ((n0.n)n2).s.y;
        d.j((Object)c12);
        if (c12.l0() != n2) {
            n2 = c12;
        } else {
            n2 = c12;
            if (h.k(n3)) {
                n2 = c12.z;
                d.j((Object)n2);
            }
        }
        return n2;
    }

    public static final i0 q(n n2) {
        d.m((Object)n2, (String)"<this>");
        n2 = ((n0.n)n2).s.y;
        if (n2 != null) {
            return n2.y;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public static final j1 r(n n2) {
        d.m((Object)n2, (String)"<this>");
        n2 = h.q((n)n2).z;
        if (n2 != null) {
            return n2;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public static final j1 s(i0 i02) {
        d.m((Object)i02, (String)"<this>");
        i02 = i02.z;
        if (i02 != null) {
            return i02;
        }
        throw new IllegalStateException("LayoutNode should be attached to an owner".toString());
    }
}
