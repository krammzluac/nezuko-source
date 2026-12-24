/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a6.b
 *  b1.c0
 *  b1.q
 *  c0.s2
 *  c1.c
 *  c7.e
 *  d7.a
 *  e7.h
 *  i7.e
 *  r0.c
 *  s.m
 *  s.p
 *  s.r0
 *  s7.y
 *  u7.g
 *  w1.l
 *  w4.c6
 *  y6.e
 *  y6.l
 */
package s;

import a6.b;
import b1.c0;
import b1.q;
import c0.s2;
import d7.a;
import j7.h;
import j7.v;
import java.util.concurrent.CancellationException;
import r0.c;
import s.m;
import s.p;
import s.r0;
import s7.y;
import u7.g;
import w1.l;
import w4.c6;
import y6.e;

public final class h0
extends e7.h
implements i7.e {
    public final s2 A;
    public final s2 B;
    public final r0 C;
    public final g D;
    public final boolean E;
    public c1.c t;
    public g u;
    public y v;
    public boolean w;
    public int x;
    public Object y;
    public final y z;

    public h0(y y2, s2 s22, s2 s23, r0 r02, g g2, boolean bl, c7.e e2) {
        this.z = y2;
        this.A = s22;
        this.B = s23;
        this.C = r02;
        this.D = g2;
        this.E = bl;
        super(e2);
    }

    public final c7.e create(Object object, c7.e object2) {
        object2 = new h0(this.z, this.A, this.B, this.C, this.D, this.E, (c7.e)object2);
        object2.y = object;
        return object2;
    }

    public final Object invoke(Object object, Object object2) {
        return ((h0)this.create((c0)object, (c7.e)object2)).invokeSuspend(y6.l.a);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object var1_1) {
        block32: {
            block33: {
                var8_7 = a.s;
                var3_8 = this.x;
                var16_9 = m.c;
                if (var3_8 == 0) break block32;
                if (var3_8 == 1) break block33;
                if (var3_8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                var6_10 = this.w;
                var12_11 /* !! */  = this.v;
                var9_14 /* !! */  = this.u;
                var15_15 /* !! */  = this.t;
                var10_16 /* !! */  = (c0)this.y;
                var13_17 /* !! */  = var9_14 /* !! */ ;
                try {
                    c6.w((Object)var1_1 /* !! */ );
                    var11_18 /* !! */  = this;
                    var14_21 /* !! */  = var1_1 /* !! */ ;
                    var1_1 /* !! */  = var11_18 /* !! */ ;
                    ** GOTO lbl91
                }
                catch (Throwable var1_2) {
                    ** GOTO lbl142
                }
                catch (CancellationException var11_19) {
                    var1_1 /* !! */  = this;
                    ** GOTO lbl129
                }
            }
            var12_11 /* !! */  = this.t;
            var9_14 /* !! */  = (c0)this.y;
            c6.w((Object)var1_1 /* !! */ );
            var10_16 /* !! */  = this;
            var11_18 /* !! */  = var1_1 /* !! */ ;
            var1_1 /* !! */  = var10_16 /* !! */ ;
            ** GOTO lbl54
        }
        c6.w((Object)var1_1 /* !! */ );
        var1_1 /* !! */  = (c0)this.y;
        var9_14 /* !! */  = this;
        while (true) {
            block34: {
                block29: {
                    block31: {
                        block36: {
                            block30: {
                                block35: {
                                    block28: {
                                        if (!j7.v.k(var9_14 /* !! */ .z)) {
                                            return y6.l.a;
                                        }
                                        var12_11 /* !! */  = new c1.c();
                                        var11_18 /* !! */  = var9_14 /* !! */ .A;
                                        var13_17 /* !! */  = var9_14 /* !! */ .B;
                                        var10_16 /* !! */  = var9_14 /* !! */ .C;
                                        var9_14 /* !! */ .y = var1_1 /* !! */ ;
                                        var9_14 /* !! */ .t = var12_11 /* !! */ ;
                                        var9_14 /* !! */ .u = null;
                                        var9_14 /* !! */ .v = null;
                                        var9_14 /* !! */ .x = 1;
                                        if ((var11_18 /* !! */  = h.e((c0)var1_1 /* !! */ , (s2)var11_18 /* !! */ , (s2)var13_17 /* !! */ , var12_11 /* !! */ , (r0)var10_16 /* !! */ , (c7.e)var9_14 /* !! */ )) == var8_7) {
                                            return var8_7;
                                        }
                                        var10_16 /* !! */  = var9_14 /* !! */ ;
                                        var9_14 /* !! */  = var1_1 /* !! */ ;
                                        var1_1 /* !! */  = var10_16 /* !! */ ;
lbl54:
                                        // 2 sources

                                        var13_17 /* !! */  = (e)var11_18 /* !! */ ;
                                        if (var13_17 /* !! */  == null) break block34;
                                        var10_16 /* !! */  = var1_1 /* !! */ .D;
                                        var6_10 = var1_1 /* !! */ .E;
                                        var14_21 /* !! */  = var1_1 /* !! */ .C;
                                        var11_18 /* !! */  = var1_1 /* !! */ .z;
                                        try {
                                            var15_15 /* !! */  = var13_17 /* !! */ .s;
                                            var15_15 /* !! */  = (q)var15_15 /* !! */ ;
                                            var13_17 /* !! */  = var13_17 /* !! */ .t;
                                            var13_17 /* !! */  = (c)var13_17 /* !! */ ;
                                            var4_24 = var13_17 /* !! */ .a;
                                            var1_1 /* !! */ .y = var9_14 /* !! */ ;
                                            var1_1 /* !! */ .t = var12_11 /* !! */ ;
                                            var1_1 /* !! */ .u = var10_16 /* !! */ ;
                                            var1_1 /* !! */ .v = var11_18 /* !! */ ;
                                            var1_1 /* !! */ .w = var6_10;
                                            var1_1 /* !! */ .x = 2;
                                            var13_17 /* !! */  = var11_18 /* !! */ ;
                                        }
                                        catch (Throwable var1_6) {}
                                        var14_21 /* !! */  = h.f((c0)var9_14 /* !! */ , (q)var15_15 /* !! */ , var4_24, var12_11 /* !! */ , (g)var10_16 /* !! */ , var6_10, (r0)var14_21 /* !! */ , (h0)var1_1 /* !! */ );
                                        if (var14_21 /* !! */  == var8_7) {
                                            return var8_7;
                                        }
                                        var11_18 /* !! */  = var9_14 /* !! */ ;
                                        var9_14 /* !! */  = var10_16 /* !! */ ;
                                        var10_16 /* !! */  = var11_18 /* !! */ ;
                                        var15_15 /* !! */  = var12_11 /* !! */ ;
                                        var12_11 /* !! */  = var13_17 /* !! */ ;
lbl91:
                                        // 2 sources

                                        try {
                                            var7_25 = (Boolean)var14_21 /* !! */ ;
                                            if (!var7_25) break block28;
                                        }
                                        catch (Throwable var1_3) {
                                            var13_17 /* !! */  = var9_14 /* !! */ ;
                                            break block29;
                                        }
                                        catch (CancellationException var11_20) {
                                            break block30;
                                        }
                                        var4_24 = b.d((float)var15_15 /* !! */ .a.b(), (float)var15_15 /* !! */ .b.b());
                                        var2_23 = var6_10 != false ? -1.0f : 1.0f;
                                        var11_18 /* !! */  = new p(b.d((float)(l.b((long)var4_24) * var2_23), (float)(l.c((long)var4_24) * var2_23)));
                                        break block35;
                                    }
                                    var11_18 /* !! */  = var16_9;
                                }
                                var9_14 /* !! */ .k(var11_18 /* !! */ );
                                break block36;
                                catch (Throwable var1_4) {}
                                ** GOTO lbl-1000
                                catch (CancellationException var12_12) {}
                                ** GOTO lbl-1000
lbl-1000:
                                // 2 sources

                                {
                                    var13_17 /* !! */  = var10_16 /* !! */ ;
                                    break block29;
                                }
                                catch (CancellationException var14_22) {
                                    var12_11 /* !! */  = var11_18 /* !! */ ;
                                    var13_17 /* !! */  = var9_14 /* !! */ ;
                                    var9_14 /* !! */  = var10_16 /* !! */ ;
                                    var11_18 /* !! */  = var14_22;
                                    var10_16 /* !! */  = var13_17 /* !! */ ;
                                    break block30;
                                }
                                catch (CancellationException var12_13) {}
lbl-1000:
                                // 2 sources

                                {
                                    var14_21 /* !! */  = var11_18 /* !! */ ;
                                    var13_17 /* !! */  = var9_14 /* !! */ ;
                                    var9_14 /* !! */  = var10_16 /* !! */ ;
                                    var11_18 /* !! */  = var12_11 /* !! */ ;
                                    var12_11 /* !! */  = var14_21 /* !! */ ;
                                    var10_16 /* !! */  = var13_17 /* !! */ ;
                                }
                            }
                            var13_17 /* !! */  = var9_14 /* !! */ ;
                            {
                                var6_10 = j7.v.k((y)var12_11 /* !! */ );
                                if (!var6_10) break block31;
                            }
                            var9_14 /* !! */ .k(var16_9);
                        }
                        var9_14 /* !! */  = var1_1 /* !! */ ;
                        var1_1 /* !! */  = var10_16 /* !! */ ;
                        continue;
                    }
                    var13_17 /* !! */  = var9_14 /* !! */ ;
                    {
                        throw var11_18 /* !! */ ;
                    }
                }
                var13_17 /* !! */ .k((Object)var16_9);
                throw var1_5;
            }
            var10_16 /* !! */  = var1_1 /* !! */ ;
            var1_1 /* !! */  = var9_14 /* !! */ ;
            var9_14 /* !! */  = var10_16 /* !! */ ;
        }
    }
}
