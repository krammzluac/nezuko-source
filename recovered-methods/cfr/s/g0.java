/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  c0.s2
 *  c7.e
 *  d7.a
 *  e7.i
 *  i7.e
 *  j7.s
 *  s.a0
 *  s.a1
 *  s.f0
 *  s.m
 *  s.o
 *  s.p
 *  s.r0
 *  s.x1
 *  s.z0
 *  s7.y
 *  u7.g
 *  v4.d
 *  w4.c6
 *  y6.l
 */
package s;

import c0.s2;
import c7.e;
import d7.a;
import e7.i;
import j7.s;
import j7.v;
import java.util.concurrent.CancellationException;
import s.a0;
import s.a1;
import s.f0;
import s.m;
import s.o;
import s.p;
import s.r0;
import s.x1;
import s.z0;
import s7.y;
import u7.g;
import v4.d;
import w4.c6;
import y6.l;

public final class g0
extends i
implements i7.e {
    public s s;
    public s t;
    public int u;
    public Object v;
    public final g w;
    public final a1 x;
    public final s2 y;
    public final r0 z;

    public g0(g g2, a1 a12, s2 s22, r0 r02, e e2) {
        this.w = g2;
        this.x = a12;
        this.y = s22;
        this.z = r02;
        super(2, e2);
    }

    public final e create(Object object, e object2) {
        object2 = new g0(this.w, this.x, this.y, this.z, (e)object2);
        object2.v = object;
        return object2;
    }

    public final Object invoke(Object object, Object object2) {
        return ((g0)this.create((y)object, (e)object2)).invokeSuspend(l.a);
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
            var3_4 = a.s;
            var2_5 = this.u;
            var10_6 = l.a;
            switch (var2_5) {
                default: {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                case 6: {
                    var4_7 /* !! */  = (y)this.v;
                    c6.w((Object)var1_1 /* !! */ );
                    var5_9 /* !! */  = var3_4;
                    var1_1 /* !! */  = this;
                    break block32;
                }
                case 5: {
                    var4_7 /* !! */  = var5_9 /* !! */  = (y)this.v;
                    try {
                        c6.w((Object)var1_1 /* !! */ );
                        var1_1 /* !! */  = var5_9 /* !! */ ;
                        ** GOTO lbl27
                    }
                    catch (CancellationException var1_2) {
                        var5_9 /* !! */  = this;
                        var1_1 /* !! */  = var3_4;
                        ** GOTO lbl150
                    }
                }
                case 4: {
                    var4_7 /* !! */  = var5_9 /* !! */  = (y)this.v;
                    {
                        c6.w((Object)var1_1 /* !! */ );
                        var1_1 /* !! */  = var5_9 /* !! */ ;
                    }
lbl27:
                    // 2 sources

                    var4_7 /* !! */  = this;
                    var5_9 /* !! */  = var3_4;
                    ** GOTO lbl132
                }
                case 3: {
                    var7_10 /* !! */  = this.s;
                    var5_9 /* !! */  = (y)this.v;
                    try {
                        c6.w((Object)var1_1 /* !! */ );
                        var4_7 /* !! */  = this;
                        var1_1 /* !! */  = var3_4;
                        ** GOTO lbl117
                    }
                    catch (CancellationException var1_3) {
                        var1_1 /* !! */  = var3_4;
                        var4_7 /* !! */  = var5_9 /* !! */ ;
                        var5_9 /* !! */  = this;
                        ** GOTO lbl150
                    }
                }
                case 2: {
                    var7_10 /* !! */  = this.s;
                    var6_11 /* !! */  = (y)this.v;
                    c6.w((Object)var1_1 /* !! */ );
                    var1_1 /* !! */  = var3_4;
                    var5_9 /* !! */  = this;
                    ** GOTO lbl97
                }
                case 1: {
                    var8_13 /* !! */  = this.t;
                    var7_10 /* !! */  = this.s;
                    var6_11 /* !! */  = (y)this.v;
                    c6.w((Object)var1_1 /* !! */ );
                    var4_7 /* !! */  = var3_4;
                    var5_9 /* !! */  = this;
                    var9_14 /* !! */  = var1_1 /* !! */ ;
                    ** GOTO lbl84
                }
                case 0: 
            }
            c6.w((Object)var1_1 /* !! */ );
            var4_7 /* !! */  = (y)this.v;
            var1_1 /* !! */  = this;
            var5_9 /* !! */  = var3_4;
        }
        block18: while (true) {
            block34: {
                block33: {
                    block30: {
                        block31: {
                            if (!j7.v.k(var4_7 /* !! */ )) {
                                return var10_6;
                            }
                            var7_10 /* !! */  = new Object();
                            var1_1 /* !! */ .v = var4_7 /* !! */ ;
                            var1_1 /* !! */ .s = var7_10 /* !! */ ;
                            var1_1 /* !! */ .t = var7_10 /* !! */ ;
                            var1_1 /* !! */ .u = 1;
                            var9_14 /* !! */  = var1_1 /* !! */ .w.d((i)var1_1 /* !! */ );
                            if (var9_14 /* !! */  == var5_9 /* !! */ ) {
                                return var5_9 /* !! */ ;
                            }
                            var6_11 /* !! */  = var5_9 /* !! */ ;
                            var5_9 /* !! */  = var1_1 /* !! */ ;
                            var1_1 /* !! */  = var7_10 /* !! */ ;
                            var8_13 /* !! */  = var4_7 /* !! */ ;
                            var7_10 /* !! */  = var1_1 /* !! */ ;
                            var4_7 /* !! */  = var6_11 /* !! */ ;
                            var6_11 /* !! */  = var8_13 /* !! */ ;
                            var8_13 /* !! */  = var1_1 /* !! */ ;
lbl84:
                            // 2 sources

                            var8_13 /* !! */ .s = var9_14 /* !! */ ;
                            if (!(var7_10 /* !! */ .s instanceof o)) break block33;
                            var1_1 /* !! */  = (a0)var5_9 /* !! */ .y.getValue();
                            var8_13 /* !! */  = var7_10 /* !! */ .s;
                            d.k((Object)var8_13 /* !! */ , (String)"null cannot be cast to non-null type androidx.compose.foundation.gestures.DragEvent.DragStarted");
                            var8_13 /* !! */  = (o)var8_13 /* !! */ ;
                            var5_9 /* !! */ .v = var6_11 /* !! */ ;
                            var5_9 /* !! */ .s = var7_10 /* !! */ ;
                            var5_9 /* !! */ .t = null;
                            var5_9 /* !! */ .u = 2;
                            if (var1_1 /* !! */ .b(var6_11 /* !! */ , (o)var8_13 /* !! */ , (e)var5_9 /* !! */ ) == var4_7 /* !! */ ) {
                                return var4_7 /* !! */ ;
                            }
                            var1_1 /* !! */  = var4_7 /* !! */ ;
lbl97:
                            // 2 sources

                            try {
                                var4_7 /* !! */  = var5_9 /* !! */ .x;
                                var9_14 /* !! */  = new f0(var7_10 /* !! */ , var5_9 /* !! */ .w, var5_9 /* !! */ .z, null);
                                var5_9 /* !! */ .v = var6_11 /* !! */ ;
                                var5_9 /* !! */ .s = var7_10 /* !! */ ;
                                var5_9 /* !! */ .u = 3;
                                var8_13 /* !! */  = ((x1)var4_7 /* !! */ .a.getValue()).d;
                                var11_15 = new z0((a1)var4_7 /* !! */ , (i7.e)var9_14 /* !! */ , null);
                                var4_7 /* !! */  = var8_13 /* !! */ .d(2, (i7.e)var11_15, (e)var5_9 /* !! */ );
                                if (var4_7 /* !! */  != var3_4) {
                                    var4_7 /* !! */  = var10_6;
                                }
                                if (var4_7 /* !! */  == var1_1 /* !! */ ) {
                                    return var1_1 /* !! */ ;
                                }
                                var4_7 /* !! */  = var5_9 /* !! */ ;
                                var5_9 /* !! */  = var6_11 /* !! */ ;
                            }
                            catch (CancellationException var4_8) {
                                var4_7 /* !! */  = var6_11 /* !! */ ;
                                break block30;
                            }
lbl117:
                            // 2 sources

                            try {
                                var6_11 /* !! */  = (a0)var4_7 /* !! */ .y.getValue();
                                var7_10 /* !! */  = var7_10 /* !! */ .s;
                                if (!(var7_10 /* !! */  instanceof p)) break block31;
                                d.k((Object)var7_10 /* !! */ , (String)"null cannot be cast to non-null type androidx.compose.foundation.gestures.DragEvent.DragStopped");
                                var7_10 /* !! */  = (p)var7_10 /* !! */ ;
                                var4_7 /* !! */ .v = var5_9 /* !! */ ;
                                var4_7 /* !! */ .s = null;
                                var4_7 /* !! */ .u = 4;
                                if (var6_11 /* !! */ .c(var5_9 /* !! */ , (p)var7_10 /* !! */ , (e)var4_7 /* !! */ ) == var1_1 /* !! */ ) {
                                    return var1_1 /* !! */ ;
                                }
                                while (true) {
                                    var6_11 /* !! */  = var5_9 /* !! */ ;
                                    var5_9 /* !! */  = var1_1 /* !! */ ;
                                    var1_1 /* !! */  = var6_11 /* !! */ ;
lbl132:
                                    // 2 sources

                                    var6_11 /* !! */  = var4_7 /* !! */ ;
                                    var4_7 /* !! */  = var1_1 /* !! */ ;
                                    var1_1 /* !! */  = var6_11 /* !! */ ;
                                    continue block18;
                                    break;
                                }
                            }
                            catch (CancellationException var6_12) {
                                var6_11 /* !! */  = var5_9 /* !! */ ;
                                var5_9 /* !! */  = var4_7 /* !! */ ;
                                var4_7 /* !! */  = var6_11 /* !! */ ;
                                break block30;
                            }
                        }
                        if (var7_10 /* !! */  instanceof m) {
                            var4_7 /* !! */ .v = var5_9 /* !! */ ;
                            var4_7 /* !! */ .s = null;
                            var4_7 /* !! */ .u = 5;
                            if ((var6_11 /* !! */  = var6_11 /* !! */ .a(var5_9 /* !! */ , (e)var4_7 /* !! */ )) != var1_1 /* !! */ ) ** continue;
                            return var1_1 /* !! */ ;
                        }
                        var6_11 /* !! */  = var5_9 /* !! */ ;
                        break block34;
                    }
                    var6_11 /* !! */  = (a0)var5_9 /* !! */ .y.getValue();
                    var5_9 /* !! */ .v = var4_7 /* !! */ ;
                    var5_9 /* !! */ .s = null;
                    var5_9 /* !! */ .u = 6;
                    if (var6_11 /* !! */ .a(var4_7 /* !! */ , (e)var5_9 /* !! */ ) == var1_1 /* !! */ ) {
                        return var1_1 /* !! */ ;
                    }
                    var6_11 /* !! */  = var4_7 /* !! */ ;
                    var4_7 /* !! */  = var5_9 /* !! */ ;
                    break block34;
                }
                var1_1 /* !! */  = var4_7 /* !! */ ;
                var4_7 /* !! */  = var5_9 /* !! */ ;
            }
            var5_9 /* !! */  = var1_1 /* !! */ ;
            var1_1 /* !! */  = var4_7 /* !! */ ;
            var4_7 /* !! */  = var6_11 /* !! */ ;
        }
    }
}
