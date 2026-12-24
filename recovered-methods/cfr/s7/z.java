/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a0.e
 *  a2.a
 *  androidx.compose.material3.e
 *  androidx.compose.material3.h
 *  androidx.compose.material3.i
 *  androidx.compose.ui.platform.f1
 *  androidx.compose.ui.platform.h2
 *  androidx.compose.ui.platform.t
 *  androidx.emoji2.text.r
 *  androidx.fragment.app.q
 *  b0.c
 *  b1.c0
 *  b1.d0
 *  b1.i
 *  b1.j
 *  b1.q
 *  b1.w
 *  c0.e
 *  c0.e0
 *  c0.j1
 *  c0.l
 *  c0.m
 *  c0.s1
 *  c0.t2
 *  c0.u1
 *  c7.e
 *  c7.f
 *  c7.i
 *  c7.j
 *  d7.a
 *  d8.a
 *  d8.c
 *  d8.f
 *  e7.a
 *  e7.c
 *  g1.k
 *  g1.l
 *  g1.m
 *  i1.c
 *  i7.a
 *  i7.c
 *  i7.e
 *  i7.f
 *  i8.d
 *  k1.c
 *  k1.z
 *  m8.r
 *  n0.l
 *  n0.o
 *  o.l
 *  o.m
 *  p.v
 *  p1.d
 *  q4.a
 *  r.b0
 *  r.e0
 *  r.m
 *  r.n1
 *  r.p
 *  r.u
 *  r.v
 *  r0.a
 *  r0.c
 *  r0.f
 *  s.n0
 *  s0.d0
 *  s0.g0
 *  s0.h0
 *  s0.i0
 *  s0.n
 *  s0.y
 *  s0.z
 *  s7.b0
 *  s7.e0
 *  s7.g1
 *  s7.h
 *  s7.k0
 *  s7.p
 *  s7.v
 *  s7.v0
 *  s7.w
 *  s7.x0
 *  t.m
 *  u.e0
 *  u.k0
 *  u.o
 *  u7.a
 *  u7.c
 *  u7.f
 *  u7.g
 *  u7.m
 *  v4.d
 *  w.e
 *  w0.a0
 *  w0.b0
 *  w0.b1
 *  w0.c0
 *  w0.d0
 *  w0.e0
 *  w0.f0
 *  w0.g0
 *  w0.h0
 *  w0.i0
 *  w0.j0
 *  w0.k0
 *  w0.l0
 *  w0.m0
 *  w0.n0
 *  w0.o0
 *  w0.p0
 *  w0.q0
 *  w0.r0
 *  w0.s0
 *  w0.t0
 *  w0.u0
 *  w0.v0
 *  w0.w
 *  w0.w0
 *  w0.x0
 *  w0.y
 *  w0.y0
 *  w0.z
 *  w1.b
 *  w1.d
 *  w1.i
 *  w4.c6
 *  x.a
 *  x.b
 *  x.c
 *  x.f
 *  x.i
 *  x.j
 *  x.l
 *  x7.f
 *  x7.g
 *  x7.h
 *  x7.u
 *  y.b
 *  y6.g
 *  y6.l
 *  z6.q
 */
package s7;

import androidx.compose.ui.platform.f1;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.platform.t;
import androidx.emoji2.text.r;
import b1.j;
import c0.e;
import c0.j1;
import c0.l;
import c0.s1;
import c0.t2;
import c0.u1;
import e7.c;
import g1.k;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.logging.Logger;
import n0.o;
import q4.a;
import r.m;
import r.n1;
import s.n0;
import s.o0;
import s0.g0;
import s0.h0;
import s0.i0;
import s0.n;
import s0.y;
import s7.b0;
import s7.e0;
import s7.g1;
import s7.h;
import s7.k0;
import s7.p;
import s7.v;
import s7.v0;
import s7.w;
import s7.x0;
import w0.a0;
import w0.b1;
import w0.c0;
import w0.d0;
import w0.f0;
import w0.j0;
import w0.l0;
import w0.m0;
import w0.p0;
import w0.q0;
import w0.r0;
import w0.s0;
import w0.t0;
import w0.u0;
import w0.w0;
import w0.y0;
import w1.b;
import w1.d;
import w1.i;
import w4.c6;
import x7.f;
import x7.g;
import x7.u;
import z6.q;

public abstract class z {
    public static final r a = new r(1, "RESUME_TOKEN");
    public static final r b = new r(1, "REMOVED_TASK");
    public static final r c = new r(1, "CLOSED_EMPTY");
    public static final r d = new r(1, "COMPLETING_ALREADY");
    public static final r e = new r(1, "COMPLETING_WAITING_CHILDREN");
    public static final r f = new r(1, "COMPLETING_RETRY");
    public static final r g = new r(1, "TOO_LATE_TO_CANCEL");
    public static final r h = new r(1, "SEALED");
    public static final k0 i = new k0(false);
    public static final k0 j = new k0(true);

    public static final e0 A(c7.j object) {
        object = (object = object.f((c7.i)c7.f.s)) instanceof e0 ? (e0)object : null;
        c7.j j2 = object;
        if (object == null) {
            j2 = b0.a;
        }
        return j2;
    }

    public static final String B(Object object) {
        return Integer.toHexString(System.identityHashCode(object));
    }

    public static final x0 C(c7.j j2) {
        Object object = (x0)j2.f((c7.i)v.t);
        if (object != null) {
            return object;
        }
        object = new StringBuilder("Current context doesn't contain Job in it: ");
        ((StringBuilder)object).append(j2);
        throw new IllegalStateException(((StringBuilder)object).toString().toString());
    }

    public static final void D(c7.j j2, Throwable throwable) {
        Throwable throwable22;
        block5: {
            block4: {
                w w2;
                try {
                    w2 = (w)j2.f((c7.i)v.s);
                    if (w2 == null) break block4;
                }
                catch (Throwable throwable22) {}
                w2.e(j2, throwable);
                return;
                break block5;
            }
            z.E(j2, throwable);
            return;
        }
        if (throwable != throwable22) {
            RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", throwable22);
            i8.d.b((Throwable)runtimeException, (Throwable)throwable);
            throwable = runtimeException;
        }
        z.E(j2, throwable);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void E(c7.j object, Throwable throwable) {
        for (w w2 : x7.f.a) {
            try {
                w2.e((c7.j)object, throwable);
            }
            catch (Throwable throwable2) {
                void var2_9;
                if (throwable == throwable2) {
                    Throwable throwable3 = throwable;
                } else {
                    RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", throwable2);
                    i8.d.b((Throwable)runtimeException, (Throwable)throwable);
                }
                Thread thread = Thread.currentThread();
                thread.getUncaughtExceptionHandler().uncaughtException(thread, (Throwable)var2_9);
            }
        }
        try {
            g g2 = new g((c7.j)object);
            i8.d.b((Throwable)throwable, (Throwable)g2);
        }
        catch (Throwable throwable4) {}
        object = Thread.currentThread();
        ((Thread)object).getUncaughtExceptionHandler().uncaughtException((Thread)object, throwable);
    }

    public static final boolean F(c7.j j2) {
        boolean bl = (j2 = (x0)j2.f((c7.i)v.t)) != null ? j2.b() : true;
        return bl;
    }

    public static final o G(o o2, float f2) {
        v4.d.m((Object)o2, (String)"$this$padding");
        return o2.c((o)new u.e0(f2, f2, f2, f2));
    }

    public static final o H(o o2, float f2, float f3) {
        v4.d.m((Object)o2, (String)"$this$padding");
        return o2.c((o)new u.e0(f2, f3, f2, f3));
    }

    public static final int I(m8.r object, int n2) {
        block4: {
            v4.d.m((Object)object, (String)"$this$segment");
            int n3 = n2 + 1;
            n2 = object.w.length;
            object = object.x;
            v4.d.m((Object)object, (String)"$this$binarySearch");
            --n2;
            int n4 = 0;
            while (n4 <= n2) {
                int n5 = n4 + n2 >>> 1;
                m8.r r2 = object[n5];
                if (r2 < n3) {
                    n4 = n5 + 1;
                    continue;
                }
                n2 = n5;
                if (r2 > n3) {
                    n2 = n5 - 1;
                    continue;
                }
                break block4;
            }
            n2 = -n4 - 1;
        }
        if (n2 < 0) {
            n2 ^= 0xFFFFFFFF;
        }
        return n2;
    }

    public static final long J(float f2, long l2) {
        return z.c(Math.max(0.0f, r0.a.b((long)l2) - f2), Math.max(0.0f, r0.a.c((long)l2) - f2));
    }

    public static final Object K(u object, u object2, i7.e e2) {
        block7: {
            block5: {
                block6: {
                    block4: {
                        try {
                            j7.v.e(2, e2);
                            object2 = e2.invoke(object2, object);
                        }
                        catch (Throwable throwable) {
                            object2 = new p(throwable, false);
                        }
                        e2 = d7.a.s;
                        if (object2 != e2) break block4;
                        object = e2;
                        break block5;
                    }
                    if ((object = object.T(object2)) != e) break block6;
                    object = e2;
                    break block5;
                }
                if (object instanceof p) break block7;
                object = z.M(object);
            }
            return object;
        }
        throw ((p)object).a;
    }

    public static final String L(c7.e object) {
        if (object instanceof x7.h) {
            object = object.toString();
        } else {
            CharSequence charSequence;
            try {
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append(object);
                ((StringBuilder)charSequence).append('@');
                ((StringBuilder)charSequence).append(z.B(object));
                charSequence = ((StringBuilder)charSequence).toString();
            }
            catch (Throwable throwable) {
                charSequence = c6.i((Throwable)throwable);
            }
            if (y6.g.a((Object)charSequence) != null) {
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append(object.getClass().getName());
                ((StringBuilder)charSequence).append('@');
                ((StringBuilder)charSequence).append(z.B(object));
                charSequence = ((StringBuilder)charSequence).toString();
            }
            object = (String)charSequence;
        }
        return object;
    }

    public static final Object M(Object object) {
        Object object2;
        block0: {
            v0 v02 = object instanceof v0 ? (v0)object : null;
            object2 = object;
            if (v02 == null || (object2 = v02.a) != null) break block0;
            object2 = object;
        }
        return object2;
    }

    public static final o.m N(o.l object) {
        if (object != null) {
            return new o.m(0, object);
        }
        object = new IllegalArgumentException(v4.d.A((String)"receiver$0"));
        v4.d.i0((String)v4.d.class.getName(), (RuntimeException)object);
        throw object;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public static final void a(String string, o o2, k1.z z2, i7.c c2, int n3, boolean bl, int n4, int n5, c0.m object, int n6, int n7) {
        void var9_23;
        void var10_24;
        c0.d0 d02;
        block44: {
            x.j j2;
            x.l l3;
            x.i i3;
            p1.d d2;
            t2 t22;
            n0.l l4;
            int n8;
            block45: {
                void var8_16;
                block47: {
                    b b2;
                    block46: {
                        void var8_12;
                        int n9;
                        int n10;
                        int n11;
                        int n12;
                        int n13;
                        int n14;
                        int n15;
                        block43: {
                            int n16;
                            block42: {
                                block41: {
                                    block40: {
                                        block39: {
                                            v4.d.m((Object)string, (String)"text");
                                            d02 = (c0.d0)object;
                                            d02.V(1542716361);
                                            if ((var10_24 & 1) != 0) {
                                                n8 = var9_23 | 6;
                                            } else if ((var9_23 & 0xE) == 0) {
                                                n8 = d02.e(string) ? 4 : 2;
                                                n8 |= var9_23;
                                            } else {
                                                n8 = var9_23;
                                            }
                                            n15 = var10_24 & 2;
                                            if (n15 != 0) {
                                                n16 = n8 | 0x30;
                                            } else {
                                                n16 = n8;
                                                if ((var9_23 & 0x70) == 0) {
                                                    n16 = d02.e(o2) ? 32 : 16;
                                                }
                                            }
                                            n8 = n16;
                                            break block39;
                                            n8 |= n16;
                                        }
                                        n14 = var10_24 & 4;
                                        if (n14 != 0) {
                                            n16 = n8 | 0x180;
                                        } else {
                                            n16 = n8;
                                            if ((var9_23 & 0x380) == 0) {
                                                n16 = d02.e(z2) ? 256 : 128;
                                            }
                                        }
                                        n8 = n16;
                                        break block40;
                                        n8 |= n16;
                                    }
                                    n13 = var10_24 & 8;
                                    if (n13 != 0) {
                                        n16 = n8 | 0xC00;
                                    } else {
                                        n16 = n8;
                                        if ((var9_23 & 0x1C00) == 0) {
                                            n16 = d02.g(c2) ? 2048 : 1024;
                                        }
                                    }
                                    n8 = n16;
                                    break block41;
                                    n8 |= n16;
                                }
                                n12 = var10_24 & 0x10;
                                if (n12 != 0) {
                                    n16 = n8 | 0x6000;
                                } else {
                                    n16 = n8;
                                    if ((0xE000 & var9_23) == 0) {
                                        n16 = d02.c(n3) ? 16384 : 8192;
                                        n16 = n8 | n16;
                                    }
                                }
                                n8 = n3;
                                n11 = var10_24 & 0x20;
                                if (n11 != 0) {
                                    n3 = n16 | 0x30000;
                                } else {
                                    n3 = n16;
                                    if ((0x70000 & var9_23) == 0) {
                                        n3 = d02.f(bl) ? 131072 : 65536;
                                    }
                                }
                                n16 = n3;
                                break block42;
                                n16 |= n3;
                            }
                            n10 = var10_24 & 0x40;
                            if (n10 != 0) {
                                n3 = n16 | 0x180000;
                            } else {
                                n3 = n16;
                                if ((var9_23 & 0x380000) == 0) {
                                    n3 = d02.c(n4) ? 0x100000 : 524288;
                                    n3 = n16 | n3;
                                }
                            }
                            n9 = var10_24 & 0x80;
                            if (n9 != 0) {
                                n16 = n3 | 0xC00000;
                            } else {
                                n16 = n3;
                                if ((var9_23 & 0x1C00000) == 0) {
                                    n16 = d02.c(n5) ? 0x800000 : 0x400000;
                                    n16 = n3 | n16;
                                }
                            }
                            if ((n16 & 0x16DB6DB) != 0x492492 || !d02.x()) break block43;
                            d02.P();
                            i7.c c3 = c2;
                            n3 = n8;
                            n8 = n5;
                            c2 = z2;
                            z2 = c3;
                            n5 = n4;
                            n4 = n8;
                            break block44;
                        }
                        l4 = n0.l.s;
                        if (n15 != 0) {
                            o2 = l4;
                        }
                        if (n14 != 0) {
                            z2 = k1.z.d;
                        }
                        if (n13 != 0) {
                            c2 = x.a.s;
                        }
                        if (n12 != 0) {
                            n8 = 1;
                        }
                        if (n11 != 0) {
                            bl = true;
                        }
                        n3 = n10 != 0 ? Integer.MAX_VALUE : n4;
                        n4 = n9 != 0 ? 1 : n5;
                        q4.a.J0((int)n4, (int)n3);
                        a2.a.v((Object)d02.k((s1)y.b.a));
                        t22 = f1.e;
                        b2 = (b)d02.k((s1)t22);
                        d2 = (p1.d)d02.k((s1)f1.h);
                        d02.U(959238681);
                        d02.q(false);
                        d02.U(-492369756);
                        Object object2 = d02.A();
                        if (object2 == l.s) {
                            x.i i4 = new x.i(new x.l(new x.j(new k1.c(string), z2, n3, n4, bl, n8, b2, d2)));
                            d02.e0(i4);
                        }
                        d02.q(false);
                        i3 = (x.i)var8_12;
                        l3 = i3.a;
                        if (d02.L) break block45;
                        j2 = l3.b;
                        v4.d.m((Object)j2, (String)"current");
                        v4.d.m((Object)z2, (String)"style");
                        v4.d.m((Object)b2, (String)"density");
                        v4.d.m((Object)d2, (String)"fontFamilyResolver");
                        if (!v4.d.c((Object)j2.a.s, (Object)string) || !v4.d.c((Object)j2.b, (Object)z2) || j2.e != bl || !s4.h.y(j2.f, n8) || j2.c != n3 || j2.d != n4 || !v4.d.c((Object)j2.g, (Object)b2)) break block46;
                        x.j j3 = j2;
                        if (j2.h == d2) break block47;
                    }
                    x.j j4 = new x.j(new k1.c(string), z2, n3, n4, bl, n8, b2, d2);
                }
                if (l3.b != var8_16) {
                    j2 = y6.l.a;
                    l3.e.a((Object)j2);
                    l3.b = var8_16;
                    i3.d = q4.a.v0((o)l4, (boolean)false, (i7.c)new r.p((Object)var8_16.a, 8, (Object)i3));
                }
            }
            l3.getClass();
            v4.d.m((Object)c2, (String)"<set-?>");
            l3.a = c2;
            i3.e = l4;
            d02.U(959240076);
            d02.q(false);
            x.j j5 = l3.b;
            j2 = j5.b;
            l4 = i3.c;
            v4.d.m((Object)l4, (String)"<this>");
            v4.d.m((Object)j2, (String)"textStyle");
            d2 = o2.c(j7.h.m((o)l4, (i7.c)t.M, (i7.f)new x.f(j5.d, Integer.MAX_VALUE, (k1.z)j2)).c(i3.d).c(i3.e));
            d02.U(544976794);
            b b3 = (b)d02.k((s1)t22);
            j2 = (i)d02.k((s1)f1.k);
            l4 = (h2)d02.k((s1)f1.p);
            t22 = j7.h.r(d02, (o)d2);
            g1.m.k.getClass();
            d2 = g1.l.b;
            d02.U(1405779621);
            if (!(d02.a instanceof e)) {
                c0.e0.w();
                throw null;
            }
            d02.W();
            if (d02.L) {
                d02.l((i7.a)new x.c((k)d2));
            } else {
                d02.g0();
            }
            d2 = g1.l.e;
            c0.e0.G((c0.m)d02, (Object)i3.b, (i7.e)d2);
            c0.e0.G((c0.m)d02, (Object)b3, (i7.e)g1.l.d);
            c0.e0.G((c0.m)d02, (Object)j2, (i7.e)g1.l.f);
            c0.e0.G((c0.m)d02, (Object)l4, (i7.e)g1.l.g);
            c0.e0.G((c0.m)d02, (Object)t22, (i7.e)g1.l.c);
            d02.q(true);
            d02.q(false);
            d02.q(false);
            k1.z z3 = z2;
            z2 = c2;
            n5 = n3;
            n3 = n8;
            c2 = z3;
        }
        u1 u12 = d02.s();
        if (u12 == null) {
            return;
        }
        u12.d = new x.b(string, o2, (k1.z)c2, (i7.c)z2, n3, bl, n5, n4, (int)var9_23, (int)var10_24);
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static u7.c b(int n3, u7.a object, int n4) {
        void var1_13;
        void var1_3;
        void var2_14;
        if ((var2_14 & 1) != 0) {
            n3 = 0;
        }
        u7.a a2 = u7.a.s;
        if ((var2_14 & 2) != 0) {
            u7.a a3 = a2;
        }
        if (n3 != -2) {
            if (n3 != -1) {
                if (n3 != 0) {
                    if (n3 != Integer.MAX_VALUE) {
                        if (var1_3 == a2) {
                            u7.c c2 = new u7.c(null, n3);
                            return var1_13;
                        } else {
                            u7.m m2 = new u7.m(n3, (u7.a)var1_3, null);
                        }
                        return var1_13;
                    } else {
                        u7.c c3 = new u7.c(null, Integer.MAX_VALUE);
                    }
                    return var1_13;
                } else if (var1_3 == a2) {
                    u7.c c4 = new u7.c(null, 0);
                    return var1_13;
                } else {
                    u7.m m3 = new u7.m(1, (u7.a)var1_3, null);
                }
                return var1_13;
            } else {
                if (var1_3 != a2) throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
                u7.m m4 = new u7.m(1, u7.a.t, null);
            }
            return var1_13;
        } else if (var1_3 == a2) {
            u7.g.q.getClass();
            u7.c c5 = new u7.c(null, u7.f.b);
            return var1_13;
        } else {
            u7.m m5 = new u7.m(1, (u7.a)var1_3, null);
        }
        return var1_13;
    }

    public static final long c(float f2, float f3) {
        long l3 = Float.floatToIntBits(f2);
        long l4 = Float.floatToIntBits(f3);
        int n3 = r0.a.b;
        return l4 & 0xFFFFFFFFL | l3 << 32;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static final void d(o o2, float f2, long l3, c0.m m2, int n3, int n4) {
        int n5;
        int n6;
        int n7;
        int n8;
        c0.d0 d02;
        block15: {
            d02 = (c0.d0)m2;
            d02.V(1562471785);
            n8 = n4 & 1;
            if (n8 != 0) {
                n7 = n3 | 6;
            } else if ((n3 & 0xE) == 0) {
                n7 = d02.e(o2) ? 4 : 2;
                n7 |= n3;
            } else {
                n7 = n3;
            }
            n6 = n4 & 2;
            if (n6 != 0) {
                n5 = n7 | 0x30;
            } else {
                n5 = n7;
                if ((n3 & 0x70) == 0) {
                    n5 = d02.b(f2) ? 32 : 16;
                }
            }
            n7 = n5;
            break block15;
            n7 |= n5;
        }
        if ((n3 & 0x380) == 0) {
            n5 = (n4 & 4) == 0 && d02.d(l3) ? 256 : 128;
            n7 |= n5;
        }
        if ((n7 & 0x2DB) == 146 && d02.x()) {
            d02.P();
            m2 = o2;
        } else {
            float f3;
            d02.R();
            if ((n3 & 1) != 0 && !d02.w()) {
                d02.P();
                m2 = o2;
            } else {
                if (n8 != 0) {
                    o2 = n0.l.s;
                }
                f3 = n6 != 0 ? androidx.compose.material3.h.a : f2;
                m2 = o2;
                f2 = f3;
                if ((n4 & 4) != 0) {
                    f2 = androidx.compose.material3.h.a;
                    d02.U(77461041);
                    f2 = b0.c.a;
                    l3 = androidx.compose.material3.e.c((int)19, (c0.m)d02);
                    d02.q(false);
                    f2 = f3;
                    m2 = o2;
                }
            }
            d02.r();
            d02.U(1232935509);
            f3 = w1.d.a((float)f2, (float)0.0f) ? 1.0f / ((b)d02.k((s1)f1.e)).getDensity() : f2;
            d02.q(false);
            u.o.a((o)j7.h.l(u.k0.c((o)u.k0.b((o)m2, (float)1.0f), (float)f3), l3, (s0.d0)s0.z.a), (c0.m)d02, (int)0);
        }
        o2 = d02.s();
        if (o2 == null) {
            return;
        }
        o2.d = new androidx.compose.material3.i((o)m2, f2, l3, n3, n4);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static final void e(String var0, float var1_1, float var2_2, float var3_3, float var4_4, float var5_5, float var6_6, float var7_7, List var8_8, i7.e var9_9, c0.m var10_10, int var11_11, int var12_12) {
        block49: {
            block48: {
                block47: {
                    block45: {
                        block46: {
                            v4.d.m((Object)var9_9, (String)"content");
                            var32_13 = (c0.d0)var10_10 /* !! */ ;
                            var32_13.V(-213417674);
                            var23_14 = var12_12 & 1;
                            if (var23_14 != 0) {
                                var20_15 = var11_11 | 6;
                            } else if ((var11_11 & 14) == 0) {
                                var20_15 = var32_13.e(var0) != false ? 4 : 2;
                                var20_15 |= var11_11;
                            } else {
                                var20_15 = var11_11;
                            }
                            var24_16 = var12_12 & 2;
                            if (var24_16 != 0) {
                                var21_17 = var20_15 | 48;
                                while (true) {
                                    var20_15 = var21_17;
                                    break;
                                }
                            } else {
                                var21_17 = var20_15;
                                if ((var11_11 & 112) != 0) ** continue;
                                var21_17 = var32_13.b(var1_1) != false ? 32 : 16;
                                var20_15 |= var21_17;
                            }
                            var25_18 = var12_12 & 4;
                            if (var25_18 != 0) {
                                var21_17 = var20_15 | 384;
                                while (true) {
                                    var20_15 = var21_17;
                                    break;
                                }
                            } else {
                                var21_17 = var20_15;
                                if ((var11_11 & 896) != 0) ** continue;
                                var21_17 = var32_13.b(var2_2) != false ? 256 : 128;
                                var20_15 |= var21_17;
                            }
                            var26_19 = var12_12 & 8;
                            if (var26_19 != 0) {
                                var21_17 = var20_15 | 3072;
                                while (true) {
                                    var20_15 = var21_17;
                                    break;
                                }
                            } else {
                                var21_17 = var20_15;
                                if ((var11_11 & 7168) != 0) ** continue;
                                var21_17 = var32_13.b(var3_3) != false ? 2048 : 1024;
                                var20_15 |= var21_17;
                            }
                            var27_20 = var12_12 & 16;
                            if (var27_20 != 0) {
                                var21_17 = var20_15 | 24576;
                                while (true) {
                                    var20_15 = var21_17;
                                    break;
                                }
                            } else {
                                var21_17 = var20_15;
                                if ((57344 & var11_11) != 0) ** continue;
                                var21_17 = var32_13.b(var4_4) != false ? 16384 : 8192;
                                var20_15 |= var21_17;
                            }
                            var28_21 = var12_12 & 32;
                            if (var28_21 != 0) {
                                var21_17 = var20_15 | 196608;
                            } else {
                                var21_17 = var20_15;
                                if ((var11_11 & 458752) == 0) {
                                    var21_17 = var32_13.b(var5_5) != false ? 131072 : 65536;
                                    var21_17 = var20_15 | var21_17;
                                }
                            }
                            var29_22 = var12_12 & 64;
                            if (var29_22 != 0) {
                                var20_15 = var21_17 | 0x180000;
                            } else {
                                var20_15 = var21_17;
                                if ((var11_11 & 0x380000) == 0) {
                                    var20_15 = var32_13.b(var6_6) != false ? 0x100000 : 524288;
                                    var20_15 = var21_17 | var20_15;
                                }
                            }
                            var30_23 = var12_12 & 128;
                            if (var30_23 != 0) {
                                var21_17 = var20_15 | 0xC00000;
                            } else {
                                var21_17 = var20_15;
                                if ((var11_11 & 0x1C00000) == 0) {
                                    var21_17 = var32_13.b(var7_7) != false ? 0x800000 : 0x400000;
                                    var21_17 = var20_15 | var21_17;
                                }
                            }
                            var31_24 = var12_12 & 256;
                            var22_25 = var21_17;
                            if (var31_24 != 0) {
                                var22_25 = var21_17 | 0x2000000;
                            }
                            if ((var12_12 & 512) != 0) {
                                var20_15 = 0x30000000;
lbl84:
                                // 3 sources

                                while (true) {
                                    var20_15 = var22_25 | var20_15;
                                    break block45;
                                    break;
                                }
                            }
                            var20_15 = var22_25;
                            if ((0x70000000 & var11_11) != 0) break block45;
                            if (!var32_13.g(var9_9)) break block46;
                            var20_15 = 0x20000000;
                            ** GOTO lbl84
                        }
                        var20_15 = 0x10000000;
                        ** while (true)
                    }
                    if (var31_24 != 256 || (1533916891 & var20_15) != 306783378 || !var32_13.x()) break block47;
                    var32_13.P();
                    break block48;
                }
                var32_13.R();
                if ((var11_11 & 1) != 0 && !var32_13.w()) {
                    var32_13.P();
                    var21_17 = var20_15;
                    if (var31_24 != 0) {
                        var21_17 = var20_15 & -234881025;
                    }
                    var17_26 = var7_7;
                    var7_7 = var4_4;
                    var14_27 = var6_6;
                    var15_28 = var3_3;
                    var16_29 = var5_5;
                    var18_30 = var2_2;
                    var19_31 = var1_1;
                    var10_10 /* !! */  = var0;
                    while (true) {
                        var0 = var10_10 /* !! */ ;
                        var1_1 = var19_31;
                        var2_2 = var18_30;
                        var5_5 = var17_26;
                        var4_4 = var16_29;
                        var3_3 = var15_28;
                        var6_6 = var14_27;
                        break;
                    }
                } else {
                    if (var23_14 != 0) {
                        var0 = "";
                    }
                    var14_27 = 0.0f;
                    if (var24_16 != 0) {
                        var1_1 = 0.0f;
                    }
                    if (var25_18 != 0) {
                        var2_2 = 0.0f;
                    }
                    if (var26_19 != 0) {
                        var3_3 = 0.0f;
                    }
                    var15_28 = 1.0f;
                    var13_32 = var4_4;
                    if (var27_20 != 0) {
                        var13_32 = 1.0f;
                    }
                    var4_4 = var28_21 != 0 ? var15_28 : var5_5;
                    if (var29_22 != 0) {
                        var6_6 = 0.0f;
                    }
                    var5_5 = var30_23 != 0 ? var14_27 : var7_7;
                    var10_10 /* !! */  = var0;
                    var21_17 = var20_15;
                    var19_31 = var1_1;
                    var18_30 = var2_2;
                    var17_26 = var5_5;
                    var16_29 = var4_4;
                    var15_28 = var3_3;
                    var14_27 = var6_6;
                    var7_7 = var13_32;
                    if (var31_24 == 0) ** continue;
                    var21_17 = b1.a;
                    var8_8 = q.s;
                    var21_17 = var20_15 & -234881025;
                    var7_7 = var13_32;
                }
                var32_13.r();
                var10_10 /* !! */  = w0.y.s;
                var32_13.U(-548224868);
                if (!(var32_13.a instanceof w0.w)) break block49;
                var32_13.Q(125, 1, null, null);
                var32_13.q = true;
                if (var32_13.L) {
                    var32_13.l((i7.a)var10_10 /* !! */ );
                } else {
                    var32_13.g0();
                }
                c0.e0.G((c0.m)var32_13, (Object)var0, (i7.e)w0.z.s);
                c0.e0.G((c0.m)var32_13, (Object)Float.valueOf(var1_1), (i7.e)a0.s);
                c0.e0.G((c0.m)var32_13, (Object)Float.valueOf(var2_2), (i7.e)w0.b0.s);
                c0.e0.G((c0.m)var32_13, (Object)Float.valueOf(var3_3), (i7.e)c0.s);
                c0.e0.G((c0.m)var32_13, (Object)Float.valueOf(var7_7), (i7.e)d0.s);
                c0.e0.G((c0.m)var32_13, (Object)Float.valueOf(var4_4), (i7.e)w0.e0.s);
                c0.e0.G((c0.m)var32_13, (Object)Float.valueOf(var6_6), (i7.e)f0.s);
                c0.e0.G((c0.m)var32_13, (Object)Float.valueOf(var5_5), (i7.e)w0.g0.s);
                c0.e0.G((c0.m)var32_13, (Object)var8_8, (i7.e)w0.h0.s);
                var9_9.invoke((Object)var32_13, (Object)(var21_17 >> 27 & 14));
                var32_13.q(true);
                var32_13.q(false);
                var13_32 = var7_7;
                var7_7 = var5_5;
                var5_5 = var4_4;
                var4_4 = var13_32;
            }
            var10_10 /* !! */  = var32_13.s();
            if (var10_10 /* !! */  != null) {
                var10_10 /* !! */ .d = new w0.i0(var0, var1_1, var2_2, var3_3, var4_4, var5_5, var6_6, var7_7, var8_8, var9_9, var11_11, var12_12);
            }
            return;
        }
        c0.e0.w();
        throw null;
    }

    public static final long f(float f2, float f3) {
        long l3 = Float.floatToIntBits(f2);
        long l4 = Float.floatToIntBits(f3);
        int n3 = r0.c.e;
        return l4 & 0xFFFFFFFFL | l3 << 32;
    }

    public static final void g(List list, int n3, String string, n n4, float f2, n n5, float f3, float f4, int n6, int n7, float f5, float f6, float f7, float f8, c0.m m2, int n8, int n9, int n10) {
        v4.d.m((Object)list, (String)"pathData");
        m2 = (c0.d0)m2;
        m2.V(-1478270750);
        if ((n10 & 2) != 0) {
            n3 = b1.a;
            n3 = 0;
        }
        if ((n10 & 4) != 0) {
            string = "";
        }
        if ((n10 & 8) != 0) {
            n4 = null;
        }
        if ((n10 & 0x10) != 0) {
            f2 = 1.0f;
        }
        if ((n10 & 0x20) != 0) {
            n5 = null;
        }
        if ((n10 & 0x40) != 0) {
            f3 = 1.0f;
        }
        if ((n10 & 0x80) != 0) {
            f4 = 0.0f;
        }
        if ((n10 & 0x100) != 0) {
            n6 = b1.a;
            n6 = 0;
        }
        if ((n10 & 0x200) != 0) {
            n7 = b1.a;
            n7 = 0;
        }
        if ((n10 & 0x400) != 0) {
            f5 = 4.0f;
        }
        if ((n10 & 0x800) != 0) {
            f6 = 0.0f;
        }
        if ((n10 & 0x1000) != 0) {
            f7 = 1.0f;
        }
        if ((n10 & 0x2000) != 0) {
            f8 = 0.0f;
        }
        j0 j02 = j0.s;
        m2.U(1886828752);
        if (m2.a instanceof w0.w) {
            m2.Q(125, 1, null, null);
            m2.q = true;
            if (m2.L) {
                m2.l((i7.a)new r.e0((i7.a)j02, 2));
            } else {
                m2.g0();
            }
            c0.e0.G((c0.m)m2, (Object)string, (i7.e)p0.s);
            c0.e0.G((c0.m)m2, (Object)list, (i7.e)q0.s);
            c0.e0.G((c0.m)m2, (Object)new y(n3), (i7.e)r0.s);
            c0.e0.G((c0.m)m2, (Object)n4, (i7.e)s0.s);
            c0.e0.G((c0.m)m2, (Object)Float.valueOf(f2), (i7.e)t0.s);
            c0.e0.G((c0.m)m2, (Object)n5, (i7.e)u0.s);
            c0.e0.G((c0.m)m2, (Object)Float.valueOf(f3), (i7.e)w0.v0.s);
            c0.e0.G((c0.m)m2, (Object)Float.valueOf(f4), (i7.e)w0.s);
            c0.e0.G((c0.m)m2, (Object)new i0(n7), (i7.e)w0.x0.s);
            c0.e0.G((c0.m)m2, (Object)new h0(n6), (i7.e)w0.k0.s);
            c0.e0.G((c0.m)m2, (Object)Float.valueOf(f5), (i7.e)l0.s);
            c0.e0.G((c0.m)m2, (Object)Float.valueOf(f6), (i7.e)m0.s);
            c0.e0.G((c0.m)m2, (Object)Float.valueOf(f7), (i7.e)w0.n0.s);
            c0.e0.G((c0.m)m2, (Object)Float.valueOf(f8), (i7.e)w0.o0.s);
            m2.q(true);
            m2.q(false);
            m2 = m2.s();
            if (m2 != null) {
                m2.d = new y0(list, n3, string, n4, f2, n5, f3, f4, n6, n7, f5, f6, f7, f8, n8, n9, n10);
            }
            return;
        }
        c0.e0.w();
        throw null;
    }

    public static final void h(t.m m2, j1 j12, Map map, c0.m m3, int n3) {
        v4.d.m((Object)m2, (String)"interactionSource");
        v4.d.m((Object)j12, (String)"pressedInteraction");
        v4.d.m((Object)map, (String)"currentKeyPressInteractions");
        m3 = (c0.d0)m3;
        m3.V(1297229208);
        c0.e0.b((Object)m2, (i7.c)new p.v((Object)j12, (Object)map, (Object)m2, 1), (c0.m)m3);
        m3 = m3.s();
        if (m3 != null) {
            m3.d = new r.u((Object)m2, (Object)j12, (Object)map, n3, 0);
        }
    }

    public static final long i(float f2, float f3) {
        long l3 = Float.floatToIntBits(f2);
        long l4 = Float.floatToIntBits(f3);
        int n3 = r0.f.d;
        return l4 & 0xFFFFFFFFL | l3 << 32;
    }

    public static final void j(d8.a a2, d8.c object, String string) {
        d8.f.j.getClass();
        Logger logger = d8.f.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(object.f);
        stringBuilder.append(' ');
        object = String.format("%-22s", Arrays.copyOf(new Object[]{string}, 1));
        v4.d.l((Object)object, (String)"java.lang.String.format(format, *args)");
        stringBuilder.append((String)object);
        stringBuilder.append(": ");
        stringBuilder.append(a2.c);
        logger.fine(stringBuilder.toString());
    }

    public static final int k(long l3) {
        int n3;
        if ((0xFFFFFFFFL & l3) == 0L) {
            n3 = 32;
            l3 >>= 32;
        } else {
            n3 = 0;
        }
        int n4 = n3;
        long l4 = l3;
        if ((0xFFFFL & l3) == 0L) {
            n4 = n3 + 16;
            l4 = l3 >> 16;
        }
        n3 = n4;
        l3 = l4;
        if ((0xFFL & l4) == 0L) {
            n3 = n4 + 8;
            l3 = l4 >> 8;
        }
        n4 = n3;
        l4 = l3;
        if ((0xFL & l3) == 0L) {
            n4 = n3 + 4;
            l4 = l3 >> 4;
        }
        if ((1L & l4) == 0L) {
            n4 = (2L & l4) != 0L ? ++n4 : ((4L & l4) != 0L ? (n4 += 2) : ((l4 & 8L) != 0L ? (n4 += 3) : -1));
        }
        return n4;
    }

    public static final boolean l(int n3, int n4, int n5, byte[] byArray, byte[] byArray2) {
        v4.d.m((Object)byArray, (String)"a");
        v4.d.m((Object)byArray2, (String)"b");
        for (int i3 = 0; i3 < n5; ++i3) {
            if (byArray[i3 + n3] == byArray2[i3 + n4]) continue;
            return false;
        }
        return true;
    }

    /*
     * Unable to fully structure code
     */
    public static final Object m(b1.c0 var0, c7.e var1_1) {
        block10: {
            block7: {
                block8: {
                    block9: {
                        if (!(var1_1 instanceof n0)) ** GOTO lbl-1000
                        var4_2 = (n0)var1_1;
                        var2_3 = var4_2.u;
                        if ((var2_3 & -2147483648) != 0) {
                            var4_2.u = var2_3 + -2147483648;
                            var1_1 = var4_2;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var1_1 = new c(var1_1);
                        }
                        var4_2 = var1_1.t;
                        var6_4 = d7.a.s;
                        var2_3 = var1_1.u;
                        if (var2_3 == 0) break block8;
                        if (var2_3 != 1) break block9;
                        var0 = var1_1.s;
                        c6.w((Object)var4_2);
                        ** GOTO lbl-1000
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6.w((Object)var4_2);
                v4.d.m((Object)var0, (String)"<this>");
                var4_2 = var0.x.v.a;
                var3_5 = var4_2.size();
                for (var2_3 = 0; var2_3 < var3_5; ++var2_3) {
                    if (!((b1.q)var4_2.get((int)var2_3)).d) continue;
                    var2_3 = 1;
                    break block7;
                }
                var2_3 = 0;
            }
            if ((var2_3 ^ 1) == 0) {
                block1: while (true) {
                    var4_2 = b1.j.u;
                    var1_1.s = var0;
                    var1_1.u = 1;
                    var4_2 = var5_6 = var0.a((j)var4_2, (e7.a)var1_1);
                    if (var5_6 == var6_4) {
                        return var6_4;
                    } else {
                        ** GOTO lbl-1000
                    }
                    break;
                }
            }
            break block10;
lbl-1000:
            // 3 sources

            {
                var4_2 = ((b1.i)var4_2).a;
                var3_5 = var4_2.size();
                for (var2_3 = 0; var2_3 < var3_5; ++var2_3) {
                    if (((b1.q)var4_2.get((int)var2_3)).d) continue block1;
                }
            }
        }
        return y6.l.a;
    }

    public static final Object n(b1.w object, i7.e e2, c7.e e3) {
        e2 = new o0(e3.getContext(), e2, null);
        if ((object = ((b1.d0)object).i(e2, e3)) == d7.a.s) {
            return object;
        }
        return y6.l.a;
    }

    public static final int o(int[] nArray, int n3) {
        int n4 = nArray.length - 1;
        int n5 = 0;
        while (n5 <= n4) {
            int n6 = n5 + n4 >>> 1;
            int n7 = nArray[n6];
            if (n3 > n7) {
                n5 = n6 + 1;
                continue;
            }
            if (n3 < n7) {
                n4 = n6 - 1;
                continue;
            }
            return n6;
        }
        return -(n5 + 1);
    }

    public static final p.v p(i7.c c2, Object object, c7.j j2) {
        return new p.v((Object)c2, object, (Object)j2, 10);
    }

    public static final o q(o o2, float f2, long l3, w.e e2) {
        v4.d.m((Object)o2, (String)"$this$border");
        g0 g02 = new g0(l3);
        return j7.h.m(o2, (i7.c)t.M, (i7.f)new m(f2, (n)g02, (s0.d0)e2));
    }

    public static final androidx.fragment.app.q r(i7.c c2, Object object, androidx.fragment.app.q object2) {
        Throwable throwable2;
        block2: {
            try {
                c2.invoke(object);
            }
            catch (Throwable throwable2) {
                if (object2 == null || ((Throwable)object2).getCause() == throwable2) break block2;
                i8.d.b((Throwable)object2, (Throwable)throwable2);
            }
            return object2;
        }
        object2 = new StringBuilder("Exception in undelivered element handler for ");
        ((StringBuilder)object2).append(object);
        return new RuntimeException(((StringBuilder)object2).toString(), throwable2);
    }

    public static final void s(c7.j j2, CancellationException cancellationException) {
        if ((j2 = (x0)j2.f((c7.i)v.t)) != null) {
            j2.a(cancellationException);
        }
    }

    public static final int t(float f2) {
        return i8.d.X((float)((float)Math.ceil(f2)));
    }

    public static final void u(long l3, long l4, long l5) {
        if ((l4 | l5) >= 0L && l4 <= l3 && l3 - l4 >= l5) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder("size=");
        stringBuilder.append(l3);
        stringBuilder.append(" offset=");
        stringBuilder.append(l4);
        stringBuilder.append(" byteCount=");
        stringBuilder.append(l5);
        throw new ArrayIndexOutOfBoundsException(stringBuilder.toString());
    }

    public static o v(o o2, t.m m2, a0.e e2, boolean bl, i1.c c2, i7.a a2, int n3) {
        if ((n3 & 4) != 0) {
            bl = true;
        }
        if ((n3 & 0x10) != 0) {
            c2 = null;
        }
        v4.d.m((Object)o2, (String)"$this$clickable");
        v4.d.m((Object)m2, (String)"interactionSource");
        v4.d.m((Object)a2, (String)"onClick");
        return j7.h.m(o2, (i7.c)t.M, (i7.f)new r.b0((n1)e2, m2, c2, null, a2, bl));
    }

    public static o w(o o2, i7.a a2) {
        v4.d.m((Object)o2, (String)"$this$clickable");
        v4.d.m((Object)a2, (String)"onClick");
        return j7.h.m(o2, (i7.c)t.M, (i7.f)new r.v(true, null, null, a2));
    }

    public static final Object x(long l3, c7.e object) {
        y6.l l4 = y6.l.a;
        if (l3 <= 0L) {
            return l4;
        }
        object = new h(1, v4.d.N((c7.e)object));
        object.q();
        if (l3 < Long.MAX_VALUE) {
            z.A(object.w).k(l3, (h)object);
        }
        if ((object = object.p()) == d7.a.s) {
            return object;
        }
        return l4;
    }

    public static final void y(c7.j j2) {
        if ((j2 = (x0)j2.f((c7.i)v.t)) != null && !j2.b()) {
            throw ((g1)j2).E();
        }
    }

    /*
     * Unable to fully structure code
     */
    public static final String z(long var0) {
        block8: {
            if (var0 <= (long)-999500000) {
                var4_1 = new StringBuilder();
                var0 -= (long)500000000;
lbl4:
                // 2 sources

                while (true) {
                    var4_1.append(var0 / (long)1000000000);
                    var4_1.append(" s ");
lbl9:
                    // 3 sources

                    while (true) {
                        continue;
                        break;
                    }
                    break;
                }
            }
            if (var0 > (long)-999500) break block8;
            var4_1 = new StringBuilder();
            var0 -= (long)500000;
lbl14:
            // 2 sources

            while (true) {
                var4_1.append(var0 / (long)1000000);
                var4_1.append(" ms");
                ** GOTO lbl9
                break;
            }
        }
        if (var0 <= 0L) {
            var4_1 = new StringBuilder();
            var0 -= (long)500;
lbl24:
            // 2 sources

            while (true) {
                var4_1.append(var0 / (long)1000);
                var4_1.append(" \u00b5s");
                ** continue;
                break;
            }
        }
        if (var0 < (long)999500) {
            var4_1 = new StringBuilder();
            var0 += (long)500;
            ** continue;
        }
        var2_2 = 999500000;
        if (var0 < var2_2) {
            var4_1 = new StringBuilder();
            var0 += (long)500000;
            ** continue;
        }
        var4_1 = new StringBuilder();
        var0 += (long)500000000;
        ** while (true)
        var4_1 = var4_1.toString();
        var4_1 = String.format("%6s", Arrays.copyOf(new Object[]{var4_1}, 1));
        v4.d.l((Object)var4_1, (String)"java.lang.String.format(format, *args)");
        return var4_1;
    }
}
