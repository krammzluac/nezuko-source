/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  c7.e
 *  d0.h
 *  d7.a
 *  e1.l
 *  i7.a
 *  r.x
 *  r0.d
 *  v.f
 *  v.g
 *  v.i
 *  w4.c6
 *  y6.l
 */
package v;

import c7.e;
import d7.a;
import e1.l;
import r.x;
import r0.d;
import v.f;
import v.g;
import v.i;
import w4.c6;

public final class h
implements f {
    public final d0.h a;

    public h() {
        i[] iArray = new i[16];
        Object object = new Object();
        ((d0.h)object).s = iArray;
        ((d0.h)object).u = 0;
        this.a = object;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object a(d var1_1, e var2_2) {
        block11: {
            block9: {
                block10: {
                    if (!(var2_2 instanceof g)) ** GOTO lbl-1000
                    var7_3 = (g)var2_2;
                    var3_4 = var7_3.y;
                    if ((var3_4 & -2147483648) != 0) {
                        var7_3.y = var3_4 + -2147483648;
                        var2_2 = var7_3;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var2_2 = new g(this, var2_2);
                    }
                    var10_5 = var2_2.w;
                    var7_3 = d7.a.s;
                    var3_4 = var2_2.y;
                    var12_6 = y6.l.a;
                    if (var3_4 == 0) break block9;
                    if (var3_4 != 1) break block10;
                    var3_4 = var2_2.v;
                    var4_7 = var2_2.u;
                    var9_8 = var2_2.t;
                    var8_9 = var2_2.s;
                    c6.w((Object)var10_5);
                    var10_5 = var7_3;
                    ** GOTO lbl-1000
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w((Object)var10_5);
            var8_9 = this.a;
            var5_10 = var8_9.u;
            if (var5_10 > 0) {
                var10_5 = var8_9.s;
                var9_8 = var7_3;
                var3_4 = 0;
                var8_9 = var1_1;
                var1_1 = var9_8;
                var9_8 = var10_5;
                while (true) lbl-1000:
                // 2 sources

                {
                    var13_13 = (i)var9_8[var3_4];
                    var2_2.s = var8_9;
                    var2_2.t = var9_8;
                    var2_2.u = var5_10;
                    var2_2.v = var3_4;
                    var2_2.y = 1;
                    var11_12 /* !! */  = var13_13.t;
                    var10_5 = var11_12 /* !! */ ;
                    if (var11_12 /* !! */  == null) {
                        var10_5 = var13_13.s;
                    }
                    if ((var11_12 /* !! */  = var13_13.e()) == null) {
                        while (true) {
                            var11_12 /* !! */  = var12_6;
                            break;
                        }
                    } else if ((var11_12 /* !! */  = var10_5.d((l)var11_12 /* !! */ , (i7.a)new x((Object)var8_9, 2, (Object)var13_13), var2_2)) != var7_3) ** continue;
                    var4_7 = var5_10;
                    var10_5 = var1_1;
                    if (var11_12 /* !! */  == var1_1) {
                        return var1_1;
                    } else {
                        ** GOTO lbl-1000
                    }
                    break;
                }
            }
            break block11;
lbl-1000:
            // 3 sources

            {
                var6_11 = var3_4 + 1;
                var5_10 = var4_7;
                var1_1 = var10_5;
                var3_4 = var6_11;
                ** while (var6_11 < var4_7)
            }
        }
        return var12_6;
    }
}
