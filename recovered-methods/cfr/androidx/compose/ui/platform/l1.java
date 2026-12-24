/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  c7.e
 *  d7.a
 *  e7.c
 *  e7.i
 *  i7.e
 *  l0.b
 *  s7.y
 *  u7.b
 *  u7.g
 *  u7.p
 *  w4.c6
 *  y6.l
 */
package androidx.compose.ui.platform;

import c7.e;
import d7.a;
import e7.c;
import e7.i;
import j7.v;
import l0.o;
import s7.y;
import u7.b;
import u7.g;
import u7.p;
import w4.c6;
import y6.l;

public final class l1
extends i
implements i7.e {
    public p s;
    public b t;
    public int u;
    public final g v;

    public l1(g g2, e e2) {
        this.v = g2;
        super(2, e2);
    }

    public final e create(Object object, e e2) {
        return new l1(this.v, e2);
    }

    public final Object invoke(Object object, Object object2) {
        return ((l1)this.create((y)object, (e)object2)).invokeSuspend(l.a);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final Object invokeSuspend(Object var1_1) {
        block15: {
            block16: {
                block18: {
                    var6_5 = a.s;
                    var2_8 = this.u;
                    if (var2_8 == 0) break block18;
                    if (var2_8 != 1) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    var9_9 = this.t;
                    var7_10 /* !! */  = this.s;
                    var5_11 = var7_10 /* !! */ ;
                    try {
                        c6.w((Object)var1_1);
                        var5_11 = var7_10 /* !! */ ;
                        var8_12 = this;
                        var7_10 /* !! */  = var6_5;
                        var6_5 = var9_9;
                        ** GOTO lbl41
                    }
                    catch (Throwable var1_2) {
                        break block15;
                    }
                }
                c6.w((Object)var1_1);
                var5_11 = var1_1 = this.v;
                var7_10 /* !! */  = var1_1.iterator();
                var8_12 = this;
                while (true) {
                    var5_11 = var1_1;
                    var8_12.s = var1_1;
                    var5_11 = var1_1;
                    var8_12.t = var7_10 /* !! */ ;
                    var5_11 = var1_1;
                    var8_12.u = 1;
                    var5_11 = var1_1;
                    var10_15 = var7_10 /* !! */ .b((c)var8_12);
                    if (var10_15 == var6_5) {
                        return var6_5;
                    }
                    var5_11 = var1_1;
                    var9_9 = var7_10 /* !! */ ;
                    var7_10 /* !! */  = var6_5;
                    var1_1 = var10_15;
                    var6_5 = var9_9;
lbl41:
                    // 3 sources

                    if (!((Boolean)var1_1).booleanValue()) break block16;
                    var1_1 = (l)var6_5.c();
                    var1_1 = o.b;
                    // MONITORENTER : var1_1
                    break;
                }
                catch (Throwable var1_3) {
                    break block15;
                }
                {
                    block17: {
                        var9_9 = ((l0.b)o.h.get()).g;
                        var2_8 = var3_13 = 0;
                        if (var9_9 == null) break block17;
                        var4_14 = var9_9.isEmpty();
                        var2_8 = var3_13;
                        if (var4_14 ^ true) {
                            var2_8 = 1;
                        }
                    }
                    // MONITOREXIT : var1_1
                    if (var2_8 != 0) {
                        o.a();
                    }
                    var1_1 = var6_5;
                    var6_5 = var7_10 /* !! */ ;
                    var7_10 /* !! */  = var1_1;
                    var1_1 = var5_11;
                    continue;
                }
            }
            j7.v.g((p)var5_11, null);
            return l.a;
        }
        try {
            throw var1_4;
        }
        catch (Throwable var6_7) {
            j7.v.g((p)var5_11, (Throwable)var1_4);
            throw var6_7;
        }
    }
}
