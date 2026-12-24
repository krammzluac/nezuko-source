/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.emoji2.text.r
 *  c7.e
 *  c7.i
 *  c7.j
 *  d7.a
 *  s7.g1
 *  s7.h
 *  s7.v
 *  s7.x0
 *  u7.a
 *  v4.d
 *  v7.c0
 *  v7.e
 *  v7.f
 *  v7.o0
 *  v7.q0
 *  v7.w
 *  v7.y
 *  w4.c6
 *  w7.b
 *  w7.c
 *  w7.d
 *  w7.q
 *  y6.l
 */
package v7;

import androidx.emoji2.text.r;
import c7.i;
import c7.j;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s7.g1;
import s7.h;
import s7.v;
import s7.x0;
import u7.a;
import v7.c0;
import v7.e;
import v7.f;
import v7.o0;
import v7.q0;
import v7.w;
import v7.y;
import w4.c6;
import w7.b;
import w7.c;
import w7.d;
import w7.q;
import y6.l;

public final class p0
extends b
implements w,
e,
q {
    public static final AtomicReferenceFieldUpdater x = AtomicReferenceFieldUpdater.newUpdater(p0.class, Object.class, "_state");
    private volatile Object _state;
    public int w;

    public p0(Object object) {
        this._state = object;
    }

    public final void a() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    public final boolean b(Object object) {
        this.k(object);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object c(f var1_1, c7.e var2_2) {
        block18: {
            block19: {
                block21: {
                    block22: {
                        block23: {
                            if (!(var2_2 /* !! */  instanceof o0)) ** GOTO lbl-1000
                            var5_3 /* !! */  = (o0)var2_2 /* !! */ ;
                            var3_5 = var5_3 /* !! */ .z;
                            if ((var3_5 & -2147483648) != 0) {
                                var5_3 /* !! */ .z = var3_5 + -2147483648;
                            } else lbl-1000:
                            // 2 sources

                            {
                                var5_3 /* !! */  = new o0(this, var2_2 /* !! */ );
                            }
                            var12_6 = var5_3 /* !! */ .x;
                            var13_7 = d7.a.s;
                            var3_5 = var5_3 /* !! */ .z;
                            if (var3_5 == 0) break block21;
                            if (var3_5 == 1) break block22;
                            if (var3_5 == 2) break block23;
                            if (var3_5 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            var8_8 = var5_3 /* !! */ .w;
                            var9_9 = var5_3 /* !! */ .v;
                            var7_10 /* !! */  = var5_3 /* !! */ .u;
                            var11_11 = var5_3 /* !! */ .t;
                            var6_12 /* !! */  = var5_3 /* !! */ .s;
                            var2_2 /* !! */  = var7_10 /* !! */ ;
                            var1_1 /* !! */  = var6_12 /* !! */ ;
                            try {
                                c6.w((Object)var12_6);
                                var1_1 /* !! */  = var8_8;
                                var2_2 /* !! */  = var6_12 /* !! */ ;
                                ** GOTO lbl65
                            }
                            catch (Throwable var5_4) {
                                break block18;
                            }
                        }
                        var10_13 /* !! */  = var5_3 /* !! */ .w;
                        var9_9 = var5_3 /* !! */ .v;
                        var7_10 /* !! */  = var5_3 /* !! */ .u;
                        var11_11 = var5_3 /* !! */ .t;
                        var6_12 /* !! */  = var5_3 /* !! */ .s;
                        var2_2 /* !! */  = var7_10 /* !! */ ;
                        var1_1 /* !! */  = var6_12 /* !! */ ;
                        {
                            c6.w((Object)var12_6);
                            var2_2 /* !! */  = var13_7;
                            var8_8 = var5_3 /* !! */ ;
                            var1_1 /* !! */  = var10_13 /* !! */ ;
                            var5_3 /* !! */  = var6_12 /* !! */ ;
                            ** GOTO lbl120
                        }
                    }
                    var6_12 /* !! */  = var5_3 /* !! */ .u;
                    var8_8 = var5_3 /* !! */ .t;
                    var7_10 /* !! */  = var5_3 /* !! */ .s;
                    var2_2 /* !! */  = var6_12 /* !! */ ;
                    var1_1 /* !! */  = var7_10 /* !! */ ;
                    {
                        c6.w((Object)var12_6);
                        break block19;
                    }
                }
                c6.w((Object)var12_6);
                var6_12 /* !! */  = (q0)this.f();
                var7_10 /* !! */  = this;
                var8_8 = var1_1 /* !! */ ;
            }
            var2_2 /* !! */  = var6_12 /* !! */ ;
            var1_1 /* !! */  = var7_10 /* !! */ ;
            {
                var9_9 = (x0)var5_3 /* !! */ .getContext().f((i)v.t);
                var1_1 /* !! */  = null;
                var2_2 /* !! */  = var7_10 /* !! */ ;
                var11_11 = var8_8;
                var7_10 /* !! */  = var6_12 /* !! */ ;
lbl65:
                // 2 sources

                var12_6 = var13_7;
                var6_12 /* !! */  = var2_2 /* !! */ ;
                var8_8 = var5_3 /* !! */ ;
                var20_14 /* !! */  = var1_1 /* !! */ ;
                while (true) {
                    block20: {
                        block25: {
                            block24: {
                                var2_2 /* !! */  = var7_10 /* !! */ ;
                                var1_1 /* !! */  = var6_12 /* !! */ ;
                                var19_21 = p0.x.get(var6_12 /* !! */ );
                                if (var9_9 != null) {
                                    var2_2 /* !! */  = var7_10 /* !! */ ;
                                    var1_1 /* !! */  = var6_12 /* !! */ ;
                                    if (!var9_9.b()) {
                                        var2_2 /* !! */  = var7_10 /* !! */ ;
                                        var1_1 /* !! */  = var6_12 /* !! */ ;
                                        throw ((g1)var9_9).E();
                                    }
                                }
                                if (var20_14 /* !! */  == null) break block24;
                                var2_2 /* !! */  = var7_10 /* !! */ ;
                                var1_1 /* !! */  = var6_12 /* !! */ ;
                                var18_20 /* !! */  = var20_14 /* !! */ ;
                                var17_19 /* !! */  = var8_8;
                                var16_18 /* !! */  = var12_6;
                                var15_17 = var9_9;
                                var10_13 /* !! */  = var7_10 /* !! */ ;
                                var14_16 = var11_11;
                                var5_3 /* !! */  = var6_12 /* !! */ ;
                                if (v4.d.c((Object)var20_14 /* !! */ , var19_21)) break block25;
                            }
                            var2_2 /* !! */  = var7_10 /* !! */ ;
                            var1_1 /* !! */  = var6_12 /* !! */ ;
                            var5_3 /* !! */  = var19_21 == c.b ? null : var19_21;
                            var2_2 /* !! */  = var7_10 /* !! */ ;
                            var1_1 /* !! */  = var6_12 /* !! */ ;
                            var8_8.s = var6_12 /* !! */ ;
                            var2_2 /* !! */  = var7_10 /* !! */ ;
                            var1_1 /* !! */  = var6_12 /* !! */ ;
                            var8_8.t = var11_11;
                            var2_2 /* !! */  = var7_10 /* !! */ ;
                            var1_1 /* !! */  = var6_12 /* !! */ ;
                            var8_8.u = var7_10 /* !! */ ;
                            var2_2 /* !! */  = var7_10 /* !! */ ;
                            var1_1 /* !! */  = var6_12 /* !! */ ;
                            var8_8.v = var9_9;
                            var2_2 /* !! */  = var7_10 /* !! */ ;
                            var1_1 /* !! */  = var6_12 /* !! */ ;
                            var8_8.w = var19_21;
                            var2_2 /* !! */  = var7_10 /* !! */ ;
                            var1_1 /* !! */  = var6_12 /* !! */ ;
                            var8_8.z = 2;
                            var2_2 /* !! */  = var7_10 /* !! */ ;
                            var1_1 /* !! */  = var6_12 /* !! */ ;
                            if (var11_11.e((Object)var5_3 /* !! */ , (c7.e)var8_8) == var12_6) {
                                return var12_6;
                            }
                            var2_2 /* !! */  = var12_6;
                            var1_1 /* !! */  = var19_21;
                            var5_3 /* !! */  = var6_12 /* !! */ ;
lbl120:
                            // 2 sources

                            var14_16 = var11_11;
                            var10_13 /* !! */  = var7_10 /* !! */ ;
                            var15_17 = var9_9;
                            var16_18 /* !! */  = var2_2 /* !! */ ;
                            var17_19 /* !! */  = var8_8;
                            var18_20 /* !! */  = var1_1 /* !! */ ;
                        }
                        var2_2 /* !! */  = var10_13 /* !! */ ;
                        var1_1 /* !! */  = var5_3 /* !! */ ;
                        var10_13 /* !! */ .getClass();
                        var2_2 /* !! */  = var10_13 /* !! */ ;
                        var1_1 /* !! */  = var5_3 /* !! */ ;
                        var7_10 /* !! */  = c0.b;
                        var2_2 /* !! */  = var10_13 /* !! */ ;
                        var1_1 /* !! */  = var5_3 /* !! */ ;
                        var6_12 /* !! */  = q0.a.getAndSet(var10_13 /* !! */ , var7_10 /* !! */ );
                        var2_2 /* !! */  = var10_13 /* !! */ ;
                        var1_1 /* !! */  = var5_3 /* !! */ ;
                        v4.d.j((Object)var6_12 /* !! */ );
                        var2_2 /* !! */  = var10_13 /* !! */ ;
                        var1_1 /* !! */  = var5_3 /* !! */ ;
                        if (var6_12 /* !! */  == c0.c) {
                            var20_14 /* !! */  = var18_20 /* !! */ ;
                            var8_8 = var17_19 /* !! */ ;
                            var12_6 = var16_18 /* !! */ ;
                            var9_9 = var15_17;
                            var7_10 /* !! */  = var10_13 /* !! */ ;
                            var11_11 = var14_16;
                            var6_12 /* !! */  = var5_3 /* !! */ ;
                            continue;
                        }
                        var2_2 /* !! */  = var10_13 /* !! */ ;
                        var1_1 /* !! */  = var5_3 /* !! */ ;
                        var17_19 /* !! */ .s = var5_3 /* !! */ ;
                        var2_2 /* !! */  = var10_13 /* !! */ ;
                        var1_1 /* !! */  = var5_3 /* !! */ ;
                        var17_19 /* !! */ .t = var14_16;
                        var2_2 /* !! */  = var10_13 /* !! */ ;
                        var1_1 /* !! */  = var5_3 /* !! */ ;
                        var17_19 /* !! */ .u = var10_13 /* !! */ ;
                        var2_2 /* !! */  = var10_13 /* !! */ ;
                        var1_1 /* !! */  = var5_3 /* !! */ ;
                        var17_19 /* !! */ .v = var15_17;
                        var2_2 /* !! */  = var10_13 /* !! */ ;
                        var1_1 /* !! */  = var5_3 /* !! */ ;
                        var17_19 /* !! */ .w = var18_20 /* !! */ ;
                        var2_2 /* !! */  = var10_13 /* !! */ ;
                        var1_1 /* !! */  = var5_3 /* !! */ ;
                        var17_19 /* !! */ .z = 3;
                        var2_2 /* !! */  = var10_13 /* !! */ ;
                        var1_1 /* !! */  = var5_3 /* !! */ ;
                        var2_2 /* !! */  = var10_13 /* !! */ ;
                        var1_1 /* !! */  = var5_3 /* !! */ ;
                        var9_9 = new h(1, v4.d.N((c7.e)var17_19 /* !! */ ));
                        var2_2 /* !! */  = var10_13 /* !! */ ;
                        var1_1 /* !! */  = var5_3 /* !! */ ;
                        var9_9.q();
                        do {
                            var2_2 /* !! */  = var10_13 /* !! */ ;
                            var1_1 /* !! */  = var5_3 /* !! */ ;
                            var8_8 = q0.a;
                            var2_2 /* !! */  = var10_13 /* !! */ ;
                            var1_1 /* !! */  = var5_3 /* !! */ ;
                            var4_15 = var8_8.compareAndSet(var10_13 /* !! */ , var7_10 /* !! */ , var9_9);
                            var2_2 /* !! */  = var10_13 /* !! */ ;
                            var1_1 /* !! */  = var5_3 /* !! */ ;
                            var6_12 /* !! */  = l.a;
                            if (var4_15) break block20;
                            var2_2 /* !! */  = var10_13 /* !! */ ;
                            var1_1 /* !! */  = var5_3 /* !! */ ;
                        } while (var8_8.get(var10_13 /* !! */ ) == var7_10 /* !! */ );
                        var2_2 /* !! */  = var10_13 /* !! */ ;
                        var1_1 /* !! */  = var5_3 /* !! */ ;
                        var9_9.resumeWith((Object)var6_12 /* !! */ );
                    }
                    var2_2 /* !! */  = var10_13 /* !! */ ;
                    var1_1 /* !! */  = var5_3 /* !! */ ;
                    var7_10 /* !! */  = var9_9.p();
                    var1_1 /* !! */  = var6_12 /* !! */ ;
                    if (var7_10 /* !! */  == var13_7) {
                        var1_1 /* !! */  = var7_10 /* !! */ ;
                    }
                    var20_14 /* !! */  = var18_20 /* !! */ ;
                    var8_8 = var17_19 /* !! */ ;
                    var12_6 = var16_18 /* !! */ ;
                    var9_9 = var15_17;
                    var7_10 /* !! */  = var10_13 /* !! */ ;
                    var11_11 = var14_16;
                    var6_12 /* !! */  = var5_3 /* !! */ ;
                    if (var1_1 /* !! */  == var16_18 /* !! */ ) break;
                }
                return var16_18 /* !! */ ;
            }
        }
        var1_1 /* !! */ .i((d)var2_2 /* !! */ );
        throw var5_4;
    }

    public final e d(j object, int n, a a2) {
        object = (n >= 0 && n < 2 || n == -2) && a2 == a.t ? this : c0.d((y)this, (j)object, (int)n, (a)a2);
        return object;
    }

    public final Object e(Object object, c7.e e2) {
        this.k(object);
        return l.a;
    }

    public final d g() {
        return new Object();
    }

    public final Object getValue() {
        Object v2;
        r r2 = c.b;
        Object v3 = v2 = x.get(this);
        if (v2 == r2) {
            v3 = null;
        }
        return v3;
    }

    public final d[] h() {
        return new q0[2];
    }

    public final void k(Object object) {
        Object object2 = object;
        if (object == null) {
            object2 = c.b;
        }
        this.l(null, object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean l(Object object, Object object2) {
        Throwable throwable3;
        int n;
        Object object3;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        block21: {
            synchronized (this) {
                Throwable throwable22;
                block20: {
                    block19: {
                        boolean bl;
                        block18: {
                            try {
                                atomicReferenceFieldUpdater = x;
                                object3 = atomicReferenceFieldUpdater.get(this);
                                if (object == null || (bl = v4.d.c(object3, (Object)object))) break block18;
                            }
                            catch (Throwable throwable22) {}
                            return false;
                        }
                        bl = v4.d.c(object3, (Object)object2);
                        if (!bl) break block19;
                        return true;
                    }
                    atomicReferenceFieldUpdater.set(this, object2);
                    n = this.w;
                    if ((n & 1) != 0) break block20;
                    ++n;
                    this.w = n;
                    object = this.s;
                    break block21;
                }
                this.w = n + 2;
                return true;
                throw throwable22;
            }
        }
        while (true) {
            int n2;
            q0[] q0Array;
            if ((q0Array = (q0[])object) != null) {
                block11: for (q0 q02 : q0Array) {
                    if (q02 == null) continue;
                    block12: while ((object = ((AtomicReferenceFieldUpdater)(object2 = q0.a)).get(q02)) != null && object != (atomicReferenceFieldUpdater = c0.c)) {
                        object3 = c0.b;
                        if (object == object3) {
                            while (!((AtomicReferenceFieldUpdater)object2).compareAndSet(q02, object, atomicReferenceFieldUpdater)) {
                                if (((AtomicReferenceFieldUpdater)object2).get(q02) == object) continue;
                                continue block12;
                            }
                            continue block11;
                        }
                        do {
                            if (!((AtomicReferenceFieldUpdater)object2).compareAndSet(q02, object, object3)) continue;
                            ((h)object).resumeWith((Object)l.a);
                            continue block11;
                        } while (((AtomicReferenceFieldUpdater)object2).get(q02) == object);
                    }
                }
            }
            synchronized (this) {
                try {
                    n2 = this.w;
                    if (n2 == n) {
                        this.w = n + 1;
                        return true;
                    }
                }
                catch (Throwable throwable3) {
                    break;
                }
                object = this.s;
            }
            n = n2;
        }
        {
            throw throwable3;
        }
    }
}
