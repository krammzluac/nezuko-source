/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  c7.e
 *  c7.f
 *  c7.g
 *  c7.h
 *  c7.i
 *  c7.j
 *  c7.k
 *  d7.a
 *  e7.c
 *  e8.h
 *  i7.a
 *  i7.c
 *  i7.e
 *  i7.f
 *  i7.g
 *  i7.h
 *  j0.a
 *  j7.f
 *  k7.a
 *  k7.b
 *  k7.d
 *  m8.b
 *  m8.c
 *  m8.l
 *  m8.v
 *  r7.i
 *  s7.a
 *  s7.a1
 *  s7.c
 *  s7.d0
 *  s7.f0
 *  s7.g0
 *  s7.h0
 *  s7.h1
 *  s7.i1
 *  s7.n1
 *  s7.p
 *  s7.p0
 *  s7.q1
 *  s7.r
 *  s7.t1
 *  s7.u0
 *  s7.v
 *  s7.x0
 *  s7.y
 *  t7.c
 *  u7.n
 *  u7.p
 *  v4.d
 *  v7.f
 *  v7.h
 *  w4.c6
 *  x7.a
 *  x7.e
 *  x7.h
 *  x7.u
 *  x7.v
 *  y6.a
 *  y6.l
 *  y7.d
 */
package j7;

import c7.i;
import c7.j;
import c7.k;
import i7.g;
import j7.f;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Logger;
import m8.b;
import s7.a;
import s7.a1;
import s7.c;
import s7.d0;
import s7.f0;
import s7.g0;
import s7.h0;
import s7.h1;
import s7.i1;
import s7.n1;
import s7.p0;
import s7.q1;
import s7.r;
import s7.t1;
import s7.u0;
import s7.x0;
import s7.y;
import s7.z;
import u7.n;
import u7.p;
import v4.d;
import w4.c6;
import x7.e;
import x7.h;
import x7.u;
import y6.l;

public abstract class v {
    public static final e a(j j2) {
        if (j2.f((i)s7.v.t) == null) {
            j2 = j2.H((j)new a1(null));
        }
        return new e(j2);
    }

    public static Collection b(AbstractCollection abstractCollection) {
        if (abstractCollection instanceof k7.a && !(abstractCollection instanceof k7.b)) {
            v.v(abstractCollection, "kotlin.collections.MutableCollection");
            throw null;
        }
        return abstractCollection;
    }

    public static Map c(AbstractMap abstractMap) {
        if (abstractMap instanceof k7.a && !(abstractMap instanceof k7.d)) {
            v.v(abstractMap, "kotlin.collections.MutableMap");
            throw null;
        }
        return abstractMap;
    }

    public static d0 d(e e2, i7.e e3) {
        e2 = new a(d.W((y)e2, (j)k.s), true);
        e2.f0(1, (a)e2, e3);
        return e2;
    }

    public static void e(int n2, Object object) {
        boolean bl;
        int n3;
        if (!(object == null || object instanceof y6.a && (n3 = object instanceof f ? ((f)object).getArity() : (object instanceof i7.a ? 0 : (object instanceof i7.c ? 1 : (object instanceof i7.e ? 2 : (object instanceof i7.f ? 3 : (object instanceof g ? 4 : (object instanceof i7.h ? 5 : ((bl = object instanceof j0.a) ? 6 : (bl ? 7 : (bl ? 8 : (bl ? 9 : (bl ? 10 : (bl ? 11 : (bl ? 13 : (bl ? 14 : (bl ? 15 : (bl ? 16 : (bl ? 17 : (bl ? 18 : (bl ? 19 : (bl ? 20 : (bl ? 21 : -1)))))))))))))))))))))) == n2)) {
            StringBuilder stringBuilder = new StringBuilder("kotlin.jvm.functions.Function");
            stringBuilder.append(n2);
            v.v(object, stringBuilder.toString());
            throw null;
        }
    }

    public static void f(y y2) {
        Object object = (x0)y2.l().f((i)s7.v.t);
        if (object != null) {
            object.a(null);
            return;
        }
        object = new StringBuilder("Scope cannot be cancelled because it does not have a job: ");
        ((StringBuilder)object).append(y2);
        throw new IllegalStateException(((StringBuilder)object).toString().toString());
    }

    public static final void g(p p2, Throwable throwable) {
        CancellationException cancellationException = null;
        CancellationException cancellationException2 = null;
        if (throwable != null) {
            if (throwable instanceof CancellationException) {
                cancellationException2 = (CancellationException)throwable;
            }
            cancellationException = cancellationException2;
            if (cancellationException2 == null) {
                cancellationException = new CancellationException("Channel was consumed, consumer had failed");
                cancellationException.initCause(throwable);
            }
        }
        p2.a(cancellationException);
    }

    public static final Object h(i7.e e2, c7.e e3) {
        e3 = new u(e3, e3.getContext());
        return z.K((u)e3, (u)e3, e2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final Object i(v7.f var0, n var1_2, boolean var2_4, c7.e var3_5) {
        block16: {
            block18: {
                block17: {
                    block19: {
                        if (!(var3_5 /* !! */  instanceof v7.h)) ** GOTO lbl-1000
                        var6_6 = (v7.h)var3_5 /* !! */ ;
                        var4_7 = var6_6.x;
                        if ((var4_7 & -2147483648) != 0) {
                            var6_6.x = var4_7 + -2147483648;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var6_6 = new e7.c(var3_5 /* !! */ );
                        }
                        var8_8 = var6_6.w;
                        var9_9 = d7.a.s;
                        var4_7 = var6_6.x;
                        if (var4_7 == 0) break block19;
                        if (var4_7 != 1) {
                            if (var4_7 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            var2_4 = var6_6.v;
                            var1_2 = var6_6.u;
                            var0 /* !! */  = var6_6.t;
                            var7_10 = var6_6.s;
                            var3_5 /* !! */  = var0 /* !! */ ;
                            var5_11 = var2_4;
                            try {
                                c6.w((Object)var8_8);
                            }
                            catch (Throwable var0_1) {
                                break block16;
                            }
                            while (true) {
                                var3_5 /* !! */  = var1_2;
                                var8_8 = var7_10;
                                var1_2 = var0 /* !! */ ;
                                var7_10 = var3_5 /* !! */ ;
                                ** GOTO lbl46
                                break;
                            }
                        } else {
                            var2_4 = var6_6.v;
                            var1_2 = var6_6.u;
                            var0 /* !! */  = var6_6.t;
                            var7_10 = var6_6.s;
                            var3_5 /* !! */  = var0 /* !! */ ;
                            var5_11 = var2_4;
                            {
                                c6.w((Object)var8_8);
                                break block17;
                            }
                        }
                    }
                    c6.w((Object)var8_8);
                    var3_5 /* !! */  = var1_2;
                    var5_11 = var2_4;
                    {
                        var7_10 = var1_2.v.iterator();
                        var8_8 = var0 /* !! */ ;
lbl46:
                        // 2 sources

                        var3_5 /* !! */  = var1_2;
                        var5_11 = var2_4;
                        var6_6.s = var8_8;
                        var3_5 /* !! */  = var1_2;
                        var5_11 = var2_4;
                        var6_6.t = var1_2;
                        var3_5 /* !! */  = var1_2;
                        var5_11 = var2_4;
                        var6_6.u = var7_10;
                        var3_5 /* !! */  = var1_2;
                        var5_11 = var2_4;
                        var6_6.v = var2_4;
                        var3_5 /* !! */  = var1_2;
                        var5_11 = var2_4;
                        var6_6.x = 1;
                        var3_5 /* !! */  = var1_2;
                        var5_11 = var2_4;
                        var0 /* !! */  = var7_10.b((e7.c)var6_6);
                        if (var0 /* !! */  == var9_9) {
                            return var9_9;
                        }
                        var3_5 /* !! */  = var8_8;
                        var8_8 = var0 /* !! */ ;
                        var0 /* !! */  = var1_2;
                        var1_2 = var7_10;
                        var7_10 = var3_5 /* !! */ ;
                    }
                }
                var3_5 /* !! */  = var0 /* !! */ ;
                var5_11 = var2_4;
                {
                    if (((Boolean)var8_8).booleanValue()) {
                        var3_5 /* !! */  = var0 /* !! */ ;
                        var5_11 = var2_4;
                        var8_8 = var1_2.c();
                        var3_5 /* !! */  = var0 /* !! */ ;
                        var5_11 = var2_4;
                        var6_6.s = var7_10;
                        var3_5 /* !! */  = var0 /* !! */ ;
                        var5_11 = var2_4;
                        var6_6.t = var0 /* !! */ ;
                        var3_5 /* !! */  = var0 /* !! */ ;
                        var5_11 = var2_4;
                        var6_6.u = var1_2;
                        var3_5 /* !! */  = var0 /* !! */ ;
                        var5_11 = var2_4;
                        var6_6.v = var2_4;
                        var3_5 /* !! */  = var0 /* !! */ ;
                        var5_11 = var2_4;
                        var6_6.x = 2;
                        var3_5 /* !! */  = var0 /* !! */ ;
                        var5_11 = var2_4;
                        if ((var8_8 = var7_10.e(var8_8, (c7.e)var6_6)) != var9_9) ** continue;
                        return var9_9;
                    }
                    if (!var2_4) break block18;
                }
                v.g((p)var0 /* !! */ , null);
            }
            return l.a;
        }
        try {
            throw var0_1;
        }
        catch (Throwable var1_3) {
            if (var5_11) {
                v.g((p)var3_5 /* !! */ , var0_1);
            }
            throw var1_3;
        }
    }

    public static final x7.v j(Object object) {
        if (object != x7.a.b) {
            return (x7.v)object;
        }
        throw new IllegalStateException("Does not contain segment".toString());
    }

    public static final boolean k(y y2) {
        boolean bl = (y2 = (x0)y2.l().f((i)s7.v.t)) != null ? y2.b() : true;
        return bl;
    }

    public static final boolean l(AssertionError object) {
        Logger logger = m8.l.a;
        boolean bl = ((Throwable)object).getCause() != null && (object = ((Throwable)object).getMessage()) != null && r7.i.A0((CharSequence)object, (String)"getsockname failed");
        return bl;
    }

    public static final boolean m(int n2) {
        boolean bl;
        boolean bl2 = bl = true;
        if (n2 != 1) {
            bl2 = n2 == 2 ? bl : false;
        }
        return bl2;
    }

    public static final boolean n(Object object) {
        boolean bl = object == x7.a.b;
        return bl;
    }

    public static n1 o(y object, t7.c c2, int n2, i7.e e2, int n3) {
        if ((n3 & 1) != 0) {
            c2 = k.s;
        }
        if ((n3 & 2) != 0) {
            n2 = 1;
        }
        object = d.W((y)object, (j)c2);
        object = n2 == 2 ? new h1((j)object, e2) : new a((j)object, true);
        object.f0(n2, (a)object, e2);
        return object;
    }

    public static final Object p(Object arrayList, Object object) {
        if (arrayList == null) {
            arrayList = object;
        } else if (arrayList instanceof ArrayList) {
            ((ArrayList)arrayList).add(object);
        } else {
            ArrayList<Object> arrayList2 = new ArrayList<Object>(4);
            arrayList2.add(arrayList);
            arrayList2.add(object);
            arrayList = arrayList2;
        }
        return arrayList;
    }

    public static final Object q(Object object) {
        Object object2 = object;
        if (object instanceof s7.p) {
            object2 = c6.i((Throwable)((s7.p)object).a);
        }
        return object2;
    }

    public static final void r(g0 object, c7.e object2, boolean bl) {
        Object object3 = object.h();
        Object object4 = object.e(object3);
        object = object4 != null ? c6.i((Throwable)object4) : object.f(object3);
        if (bl) {
            d.k((Object)object2, (String)"null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
            object2 = (h)object2;
            c7.e e2 = object2.w;
            object3 = e2.getContext();
            object4 = x7.a.e((j)object3, (Object)object2.y);
            object2 = object4 != x7.a.f ? d.w0((c7.e)e2, (j)object3, (Object)object4) : null;
            try {
                e2.resumeWith(object);
            }
            finally {
                if (object2 == null || object2.g0()) {
                    x7.a.b((j)object3, (Object)object4);
                }
            }
        } else {
            object2.resumeWith(object);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final Object s(i1 object, i7.e object2) {
        int n2;
        Object object3;
        Thread thread;
        block14: {
            p0 p02;
            block15: {
                y7.d d2;
                c7.g g2;
                c7.f f2;
                block13: {
                    thread = Thread.currentThread();
                    f2 = c7.f.s;
                    g2 = (c7.g)object.f((i)f2);
                    object3 = k.s;
                    if (g2 != null) break block13;
                    g2 = q1.a();
                    p02 = d.G((j)object3, (j)c6.u((j)object, (j)g2), (boolean)true);
                    d2 = h0.a;
                    object = g2;
                    object3 = p02;
                    if (p02 == d2) break block14;
                    object = g2;
                    object3 = p02;
                    if (p02.f((i)f2) != null) break block14;
                    object3 = d2;
                    object = g2;
                    break block15;
                }
                if (g2 instanceof p0) {
                    g2 = (p0)g2;
                }
                p02 = (p0)q1.a.get();
                g2 = d.G((j)object3, (j)object, (boolean)true);
                d2 = h0.a;
                object = p02;
                object3 = g2;
                if (g2 == d2) break block14;
                object = p02;
                object3 = g2;
                if (g2.f((i)f2) != null) break block14;
                object = p02;
                object3 = d2;
                p02 = g2;
            }
            object3 = p02.H((j)object3);
        }
        object = new c((j)object3, thread, (p0)object);
        object.f0(1, (a)object, object2);
        object2 = object.w;
        if (object2 != null) {
            n2 = p0.x;
            object2.N(false);
        }
        try {
            while (!Thread.interrupted()) {
                long l2 = object2 != null ? object2.P() : Long.MAX_VALUE;
                if (!(object.M() instanceof u0 ^ true)) {
                    LockSupport.parkNanos(object, l2);
                    continue;
                }
                if (object2 == null) break block12;
                n2 = p0.x;
            }
        }
        catch (Throwable throwable) {}
        {
            block12: {
                object2.K(false);
            }
            if ((object = (object2 = z.M(object.M())) instanceof s7.p ? (s7.p)object2 : null) == null) {
                return object2;
            }
            throw object.a;
        }
        object3 = new InterruptedException();
        object.r(object3);
        throw object3;
        if (object2 != null) {
            n2 = p0.x;
            object2.K(false);
        }
        throw throwable;
    }

    public static final b t(Socket closeable) {
        Logger logger = m8.l.a;
        logger = new e8.h(closeable);
        closeable = closeable.getOutputStream();
        d.l((Object)closeable, (String)"getOutputStream()");
        return new b((e8.h)logger, new b((OutputStream)closeable, (e8.h)logger));
    }

    public static final m8.c u(Socket closeable) {
        Logger logger = m8.l.a;
        logger = new e8.h(closeable);
        closeable = closeable.getInputStream();
        d.l((Object)closeable, (String)"getInputStream()");
        return new m8.c((e8.h)logger, new m8.c((InputStream)closeable, (m8.v)logger));
    }

    public static void v(Object object, String string) {
        object = object == null ? "null" : object.getClass().getName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" cannot be cast to ");
        stringBuilder.append(string);
        object = new ClassCastException(stringBuilder.toString());
        d.i0((String)v.class.getName(), (RuntimeException)object);
        throw object;
    }

    public static final Object w(c7.h object, i7.e object2, c7.e e2) {
        block9: {
            Object object3 = e2.getContext();
            object = (Boolean)object.y((Object)Boolean.FALSE, (i7.e)r.u) == false ? object3.H((j)object) : d.G((j)object3, (j)object, (boolean)false);
            z.y((j)object);
            if (object == object3) {
                object = new u(e2, (j)object);
                object = z.K((u)object, (u)object, (i7.e)object2);
            } else {
                c7.f f2 = c7.f.s;
                if (d.c((Object)object.f((i)f2), (Object)object3.f((i)f2))) {
                    object = new t1(e2, (j)object);
                    e2 = object.u;
                    object3 = x7.a.e((j)e2, null);
                    try {
                        object = z.K((u)object, (u)object, (i7.e)object2);
                    }
                    finally {
                        x7.a.b((j)e2, (Object)object3);
                    }
                }
                object = new u(e2, (j)object);
                d.k0((i7.e)object2, (a)object, (a)object);
                do {
                    int n2;
                    if ((n2 = ((AtomicIntegerFieldUpdater)(object2 = f0.w)).get(object)) == 0) continue;
                    if (n2 == 2) {
                        if ((object = z.M(object.M())) instanceof s7.p) {
                            throw ((s7.p)object).a;
                        }
                        break block9;
                    }
                    throw new IllegalStateException("Already suspended".toString());
                } while (!((AtomicIntegerFieldUpdater)object2).compareAndSet(object, 0, 1));
                object = d7.a.s;
            }
        }
        return object;
    }
}
