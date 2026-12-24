/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  c0.m2
 *  g4.b
 *  i7.c
 *  i7.e
 *  l0.a
 *  l0.b
 *  l0.c
 *  l0.e0
 *  l0.f0
 *  l0.i
 *  l0.i0
 *  l0.j0
 *  l0.m
 *  l0.n
 *  r2.f
 *  v4.d
 *  z6.o
 */
package l0;

import c0.m2;
import i7.e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import l0.a;
import l0.b;
import l0.c;
import l0.e0;
import l0.f0;
import l0.i;
import l0.i0;
import l0.j0;
import l0.m;
import l0.n;
import r2.f;
import v4.d;

public abstract class o {
    public static final g4.b a;
    public static final Object b;
    public static m c;
    public static int d;
    public static final f e;
    public static final ArrayList f;
    public static final ArrayList g;
    public static final AtomicReference h;
    public static final i i;

    static {
        Object object;
        a = new g4.b(3);
        b = new Object();
        c = object = m.w;
        d = 1;
        e = new f();
        f = new ArrayList();
        g = new ArrayList();
        int n = d;
        d = n + 1;
        object = new b(n, object);
        c = c.h(object.b);
        object = new AtomicReference<m>((m)object);
        h = object;
        object = object.get();
        v4.d.l((Object)object, (String)"currentGlobalSnapshot.get()");
        i = (i)object;
    }

    public static final void a() {
        o.f((i7.c)n.t);
    }

    public static final i7.c b(i7.c c2, i7.c c3) {
        i7.c c4;
        if (c2 != null && c3 != null && !v4.d.c((Object)c2, (Object)c3)) {
            c4 = new a(c2, c3, 3);
        } else {
            c4 = c2;
            if (c2 == null) {
                c4 = c3;
            }
        }
        return c4;
    }

    public static final HashMap c(c object, c c2, m m3) {
        Object object2;
        block6: {
            object2 = c2.u();
            int n2 = object.d();
            Object var5_5 = null;
            if (object2 == null) {
                object2 = var5_5;
            } else {
                m m4 = c2.e().h(c2.d()).g(c2.h);
                Iterator iterator = object2.iterator();
                object = null;
                while (iterator.hasNext()) {
                    e0 e02 = (e0)iterator.next();
                    f0 f02 = e02.b();
                    f0 f03 = o.q(f02, n2, m3);
                    if (f03 == null || (object2 = o.q(f02, n2, m4)) == null || v4.d.c((Object)f03, (Object)object2)) continue;
                    if ((f02 = o.q(f02, c2.d(), c2.e())) != null) {
                        e02 = e02.f((f0)object2, f03, f02);
                        object2 = var5_5;
                        if (e02 != null) {
                            object2 = object;
                            if (object == null) {
                                object2 = new HashMap();
                            }
                            object2.put(f03, e02);
                            object = object2;
                            continue;
                        }
                        break block6;
                    }
                    o.p();
                    throw null;
                }
                object2 = object;
            }
        }
        return object2;
    }

    public static final void d(i i2) {
        if (c.f(i2.d())) {
            return;
        }
        throw new IllegalStateException("Snapshot is not open".toString());
    }

    public static final m e(int n2, int n3, m m3) {
        v4.d.m((Object)m3, (String)"<this>");
        while (n2 < n3) {
            m3 = m3.h(n2);
            ++n2;
        }
        return m3;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final Object f(i7.c object) {
        Object v;
        Object object2 = i;
        v4.d.k((Object)object2, (String)"null cannot be cast to non-null type androidx.compose.runtime.snapshots.GlobalSnapshot");
        object2 = (b)object2;
        object2 = b;
        synchronized (object2) {
            v = h.get();
            v4.d.l(v, (String)"currentGlobalSnapshot.get()");
            object = o.t((i)v, (i7.c)object);
        }
        Object object3 = ((b)v).g;
        if (object3 != null) {
            ArrayList arrayList;
            synchronized (object2) {
                arrayList = z6.o.T0((Collection)f);
            }
            int n2 = arrayList.size();
            for (int j = 0; j < n2; ++j) {
                ((e)arrayList.get(j)).invoke(object3, v);
            }
        }
        object2 = b;
        synchronized (object2) {
            if (object3 != null) {
                object3 = object3.iterator();
                while (object3.hasNext()) {
                    o.o((e0)object3.next());
                }
            }
            return object;
        }
    }

    public static final i g(i object, i7.c c2, boolean bl) {
        boolean bl2 = object instanceof c;
        if (!bl2 && object != null) {
            object = new j0(object, c2, bl);
        } else {
            object = bl2 ? (c)object : null;
            object = new i0((c)object, c2, null, false, bl);
        }
        return object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public static final f0 h(f0 f02) {
        v4.d.m((Object)f02, (String)"r");
        i i2 = o.i();
        Object object = o.q(f02, i2.d(), i2.e());
        i2 = object;
        if (object != null) return i2;
        object = b;
        // MONITORENTER : object
        i2 = o.i();
        i2 = o.q(f02, i2.d(), i2.e());
        // MONITOREXIT : object
        if (i2 != null) {
            return i2;
        }
        o.p();
        throw null;
    }

    public static final i i() {
        i i2;
        Object object = i2 = (i)a.s();
        if (i2 == null) {
            object = h.get();
            v4.d.l((Object)object, (String)"currentGlobalSnapshot.get()");
        }
        return object;
    }

    public static final i7.c j(i7.c c2, i7.c c3, boolean bl) {
        Object object = bl ? c3 : null;
        if (c2 != null && object != null && !v4.d.c((Object)c2, (Object)object)) {
            c3 = new a(c2, object, 2);
        } else {
            c3 = c2;
            if (c2 == null) {
                c3 = object;
            }
        }
        return c3;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static final f0 k(f0 f02, e0 e02) {
        v4.d.m((Object)f02, (String)"<this>");
        v4.d.m((Object)e02, (String)"state");
        f0 f03 = e02.b();
        int n2 = d;
        f f2 = e;
        if (f2.u > 0) {
            n2 = ((int[])f2.t)[0];
        }
        Object var7_5 = null;
        f f3 = null;
        while (true) {
            block7: {
                block9: {
                    block6: {
                        block8: {
                            f2 = var7_5;
                            if (f03 == null) break;
                            int n3 = f03.a;
                            if (n3 == 0) break block6;
                            f2 = f3;
                            if (n3 == 0) break block7;
                            f2 = f3;
                            if (n3 > n2 - 1) break block7;
                            n3 = ((n3 += 0) >= 0 && n3 < 64 ? (1L << n3 & 0L) != 0L : n3 >= 64 && n3 < 128 && (1L << n3 - 64 & 0L) != 0L) ? 1 : 0;
                            f2 = f3;
                            if (n3 != 0) break block7;
                            if (f3 != null) break block8;
                            f2 = f03;
                            break block7;
                        }
                        if (f03.a >= f3.a) break block9;
                    }
                    f2 = f03;
                    break;
                }
                f2 = f3;
                break;
            }
            f03 = f03.b;
            f3 = f2;
        }
        if (f2 != null) {
            f2.a = Integer.MAX_VALUE;
            return f2;
        }
        f2 = f02.b();
        f2.a = Integer.MAX_VALUE;
        f2.b = e02.b();
        e02.d((f0)f2);
        return f2;
    }

    public static final f0 l(f0 f02, e0 e02, i i2) {
        v4.d.m((Object)f02, (String)"<this>");
        v4.d.m((Object)e02, (String)"state");
        Object object = b;
        synchronized (object) {
            e02 = o.k(f02, e02);
            e02.a(f02);
            e02.a = i2.d();
            return e02;
        }
    }

    public static final void m(i i2, e0 e02) {
        v4.d.m((Object)e02, (String)"state");
        i2 = i2.h();
        if (i2 != null) {
            i2.invoke((Object)e02);
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final f0 n(m2 m22, e0 e02, i i2, m2 object) {
        int n2;
        Object object2;
        void var2_2;
        void var1_1;
        v4.d.m((Object)m22, (String)"<this>");
        v4.d.m((Object)var1_1, (String)"state");
        if (var2_2.g()) {
            var2_2.m((e0)var1_1);
        }
        if (((f0)object2).a == (n2 = var2_2.d())) {
            return object2;
        }
        object2 = b;
        synchronized (object2) {
            m22 = o.k((f0)m22, (e0)var1_1);
        }
        m22.a = n2;
        var2_2.m((e0)var1_1);
        return m22;
    }

    public static final boolean o(e0 e02) {
        e02 = e02.b();
        int n2 = d;
        f f2 = e;
        int n3 = f2.u;
        boolean bl = false;
        if (n3 > 0) {
            n2 = ((int[])f2.t)[0];
        }
        f2 = null;
        int n4 = 0;
        while (e02 != null) {
            int n5 = e02.a;
            f f3 = f2;
            n3 = n4;
            if (n5 != 0) {
                if (n5 <= n2 - 1) {
                    if (f2 == null) {
                        f3 = e02;
                        n3 = n4;
                    } else {
                        if (n5 < f2.a) {
                            f3 = f2;
                            f2 = e02;
                        } else {
                            f3 = e02;
                        }
                        f2.a = 0;
                        f2.a((f0)f3);
                        n3 = n4;
                    }
                } else {
                    n3 = n4 + 1;
                    f3 = f2;
                }
            }
            e02 = e02.b;
            f2 = f3;
            n4 = n3;
        }
        if (n4 < 1) {
            bl = true;
        }
        return bl;
    }

    public static final void p() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied".toString());
    }

    public static final f0 q(f0 f02, int n2, m m3) {
        f0 f03 = null;
        while (f02 != null) {
            f0 f04;
            block5: {
                block6: {
                    int n3 = f02.a;
                    f04 = f03;
                    if (n3 == 0) break block5;
                    f04 = f03;
                    if (n3 > n2) break block5;
                    f04 = f03;
                    if (m3.f(n3)) break block5;
                    if (f03 == null) break block6;
                    f04 = f03;
                    if (f03.a >= f02.a) break block5;
                }
                f04 = f02;
            }
            f02 = f02.b;
            f03 = f04;
        }
        if (f03 != null) {
            return f03;
        }
        return null;
    }

    public static final f0 r(f0 f02, e0 e02) {
        block7: {
            v4.d.m((Object)f02, (String)"<this>");
            v4.d.m((Object)e02, (String)"state");
            Object object = o.i();
            i7.c c2 = object.f();
            if (c2 != null) {
                c2.invoke((Object)e02);
            }
            object = o.q(f02, object.d(), object.e());
            f02 = object;
            if (object == null) {
                object = b;
                synchronized (object) {
                    block6: {
                        f02 = o.i();
                        e02 = e02.b();
                        v4.d.k((Object)e02, (String)"null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable$lambda$7");
                        f02 = o.q((f0)e02, f02.d(), f02.e());
                        if (f02 == null) break block6;
                        break block7;
                    }
                    o.p();
                    throw null;
                }
            }
        }
        return f02;
    }

    public static final void s(int n2) {
        int n3;
        f f2 = e;
        int n4 = ((int[])f2.x)[n2];
        f2.h(n4, f2.u - 1);
        --f2.u;
        int[] nArray = (int[])f2.t;
        int n5 = nArray[n4];
        int n6 = n4;
        while (n6 > 0 && nArray[n3 = (n6 + 1 >> 1) - 1] > n5) {
            f2.h(n3, n6);
            n6 = n3;
        }
        nArray = (int[])f2.t;
        n5 = f2.u;
        while (n4 < n5 >> 1) {
            int n7;
            n3 = n4 + 1 << 1;
            n6 = n3 - 1;
            if (n3 < f2.u && (n7 = nArray[n3]) < nArray[n6]) {
                if (n7 >= nArray[n4]) break;
                f2.h(n3, n4);
                n4 = n3;
                continue;
            }
            if (nArray[n6] >= nArray[n4]) break;
            f2.h(n6, n4);
            n4 = n6;
        }
        ((int[])f2.x)[n2] = f2.v;
        f2.v = n2;
    }

    public static final Object t(i i2, i7.c object) {
        Object object2 = object.invoke((Object)c.d(i2.d()));
        object = b;
        synchronized (object) {
            m m3;
            int n2 = d;
            d = n2 + 1;
            c = m3 = c.d(i2.d());
            AtomicReference atomicReference = h;
            b b2 = new b(n2, m3);
            atomicReference.set(b2);
            i2.c();
            c = c.h(n2);
            return object2;
        }
    }

    public static final f0 u(f0 f02, e0 e02, i i2) {
        v4.d.m((Object)e02, (String)"state");
        if (i2.g()) {
            i2.m(e02);
        }
        if ((f02 = o.q(f02, i2.d(), i2.e())) != null) {
            if (f02.a == i2.d()) {
                return f02;
            }
            f02 = o.l(f02, e02, i2);
            i2.m(e02);
            return f02;
        }
        o.p();
        throw null;
    }
}
