/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  b1.c0
 *  b1.i
 *  b1.j
 *  b1.q
 *  c7.e
 *  d7.a
 *  e7.a
 *  e7.c
 *  s.a2
 *  s.e0
 *  s.v2
 *  s.y1
 *  v4.d
 *  w4.c6
 *  y6.l
 */
package s;

import b1.c0;
import b1.i;
import b1.j;
import b1.q;
import c7.e;
import e7.a;
import e7.c;
import s.a2;
import s.e0;
import s.v2;
import s.y1;
import s4.h;
import v4.d;
import w4.c6;
import y6.l;

public abstract class w2 {
    public static final e0 a = new e0(2, null);

    /*
     * Unable to fully structure code
     */
    public static final Object a(c0 var0, e var1_1) {
        block6: {
            block7: {
                block8: {
                    if (!(var1_1 instanceof a2)) ** GOTO lbl-1000
                    var5_2 = (a2)var1_1;
                    var2_3 = var5_2.u;
                    if ((var2_3 & -2147483648) != 0) {
                        var5_2.u = var2_3 + -2147483648;
                        var1_1 = var5_2;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var1_1 = new c(var1_1);
                    }
                    var5_2 = var1_1.t;
                    var6_4 = d7.a.s;
                    var2_3 = var1_1.u;
                    if (var2_3 == 0) break block7;
                    if (var2_3 != 1) break block8;
                    var0 = var1_1.s;
                    c6.w((Object)var5_2);
                    ** GOTO lbl28
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w((Object)var5_2);
            block0: while (true) {
                var1_1.s = var0;
                var1_1.u = 1;
                var5_2 = var7_7 = var0.a(j.t, (a)var1_1);
                if (var7_7 == var6_4) {
                    var0 = var6_4;
                    break block6;
                }
lbl28:
                // 3 sources

                var5_2 = (i)var5_2;
                var7_7 = var5_2.a;
                var4_6 = var7_7.size();
                var3_5 = 0;
                for (var2_3 = 0; var2_3 < var4_6; ++var2_3) {
                    ((q)var7_7.get(var2_3)).a();
                }
                var5_2 = var5_2.a;
                var4_6 = var5_2.size();
                for (var2_3 = var3_5; var2_3 < var4_6; ++var2_3) {
                    if (((q)var5_2.get((int)var2_3)).d) continue block0;
                }
                break;
            }
            var0 = l.a;
        }
        return var0;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static final Object b(c0 var0, boolean var1_1, j var2_2, e var3_3) {
        block6: {
            block7: {
                if (!(var3_3 instanceof y1)) ** GOTO lbl-1000
                var7_4 = (y1)var3_3;
                var4_5 = var7_4.w;
                if ((var4_5 & -2147483648) != 0) {
                    var7_4.w = var4_5 + -2147483648;
                    var3_3 = var7_4;
                } else lbl-1000:
                // 2 sources

                {
                    var3_3 = new c(var3_3);
                }
                var8_6 = var3_3.v;
                var11_7 = d7.a.s;
                var4_5 = var3_3.w;
                if (var4_5 == 0) break block6;
                if (var4_5 != 1) break block7;
                var6_8 = var3_3.u;
                var7_4 = var3_3.t;
                var0 /* !! */  = var3_3.s;
                c6.w((Object)var8_6);
                var2_2 /* !! */  = var8_6;
                ** GOTO lbl39
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c6.w((Object)var8_6);
        var8_6 = var0 /* !! */ ;
        var9_9 = var3_3;
        block0: while (true) {
            var9_9.s = var8_6;
            var9_9.t = var2_2 /* !! */ ;
            var9_9.u = var1_1;
            var9_9.w = 1;
            var10_11 = var8_6.a(var2_2 /* !! */ , (a)var9_9);
            var3_3 = var9_9;
            var0 /* !! */  = var8_6;
            var6_8 = var1_1;
            var7_4 = var2_2 /* !! */ ;
            var2_2 /* !! */  = var10_11;
            if (var10_11 == var11_7) {
                return var11_7;
            }
lbl39:
            // 3 sources

            var13_13 = (i)var2_2 /* !! */ ;
            var12_12 = var13_13.a;
            var5_10 = var12_12.size();
            for (var4_5 = 0; var4_5 < var5_10; ++var4_5) {
                var10_11 = (q)var12_12.get(var4_5);
                if (var6_8) {
                    d.m((Object)var10_11, (String)"<this>");
                    var9_9 = var3_3;
                    var8_6 = var0 /* !! */ ;
                    var1_1 = var6_8;
                    var2_2 /* !! */  = var7_4;
                    if (var10_11.b()) continue block0;
                    var9_9 = var3_3;
                    var8_6 = var0 /* !! */ ;
                    var1_1 = var6_8;
                    var2_2 /* !! */  = var7_4;
                    if (var10_11.g) continue block0;
                    var9_9 = var3_3;
                    var8_6 = var0 /* !! */ ;
                    var1_1 = var6_8;
                    var2_2 /* !! */  = var7_4;
                    if (!var10_11.d) continue block0;
                    continue;
                }
                if (h.j((q)var10_11)) continue;
                var9_9 = var3_3;
                var8_6 = var0 /* !! */ ;
                var1_1 = var6_8;
                var2_2 /* !! */  = var7_4;
                continue block0;
            }
            break;
        }
        return var13_13.a.get(0);
    }

    public static /* synthetic */ Object c(c0 c02, e e2, int n) {
        boolean bl = (n & 1) != 0;
        Object object = (n & 2) != 0 ? j.t : null;
        return w2.b(c02, bl, object, e2);
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static final Object d(c0 var0, j var1_1, e var2_2) {
        block9: {
            block10: {
                if (!(var2_2 instanceof v2)) ** GOTO lbl-1000
                var5_3 = (v2)var2_2;
                var3_4 = var5_3.v;
                if ((var3_4 & -2147483648) != 0) {
                    var5_3.v = var3_4 + -2147483648;
                    var2_2 = var5_3;
                } else lbl-1000:
                // 2 sources

                {
                    var2_2 = new c(var2_2);
                }
                var8_5 = var2_2.u;
                var6_6 = d7.a.s;
                var3_4 = var2_2.v;
                if (var3_4 == 0) break block10;
                if (var3_4 != 1) {
                    if (var3_4 != 2) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    var5_3 = var2_2.t;
                    var1_1 /* !! */  = var2_2.s;
                    c6.w((Object)var8_5);
                    var7_7 = var2_2;
                    while (true) {
                        break block9;
                        break;
                    }
                }
                var7_7 = var2_2.t;
                var1_1 /* !! */  = var2_2.s;
                c6.w((Object)var8_5);
                var5_3 = var2_2;
                var0 = var6_6;
                var2_2 = var7_7;
                ** GOTO lbl46
            }
            c6.w((Object)var8_5);
            var5_3 = var0;
            var0 = var6_6;
            var6_6 = var1_1 /* !! */ ;
            var1_1 /* !! */  = var2_2;
            var2_2 = var6_6;
lbl35:
            // 2 sources

            while (true) {
                var1_1 /* !! */ .s = var5_3;
                var1_1 /* !! */ .t = var2_2;
                var1_1 /* !! */ .v = 1;
                var6_6 = var5_3.a((j)var2_2, (a)var1_1 /* !! */ );
                if (var6_6 == var0) {
                    return var0;
                }
                var7_7 = var1_1 /* !! */ ;
                var1_1 /* !! */  = var5_3;
                var5_3 = var7_7;
                var8_5 = var6_6;
lbl46:
                // 2 sources

                var8_5 = (i)var8_5;
                var7_7 = var8_5.a;
                var4_8 = var7_7.size();
                var3_4 = 0;
                while (true) {
                    var6_6 = var8_5.a;
                    if (var3_4 >= var4_8) return var6_6.get(0);
                    var9_9 /* !! */  = (q)var7_7.get(var3_4);
                    d.m((Object)var9_9 /* !! */ , (String)"<this>");
                    if (var9_9 /* !! */ .b() || !var9_9 /* !! */ .g || var9_9 /* !! */ .d) break;
                    ++var3_4;
                }
                var4_8 = var6_6.size();
                for (var3_4 = 0; var3_4 < var4_8; ++var3_4) {
                    var7_7 = (q)var6_6.get(var3_4);
                    if (var7_7.b() || h.R((q)var7_7, var1_1 /* !! */ .x.z, var1_1 /* !! */ .b())) return null;
                }
                var6_6 = j.u;
                var5_3.s = var1_1 /* !! */ ;
                var5_3.t = var2_2;
                var5_3.v = 2;
                var9_9 /* !! */  = var1_1 /* !! */ .a((j)var6_6, (a)var5_3);
                var8_5 = var9_9 /* !! */ ;
                var7_7 = var5_3;
                var6_6 = var0;
                var5_3 = var2_2;
                if (var9_9 /* !! */  != var0) ** continue;
                return var0;
            }
        }
        var2_2 = var5_3;
        var0 = var6_6;
        var5_3 = ((i)var8_5).a;
        var4_8 = var5_3.size();
        for (var3_4 = 0; var3_4 < var4_8; ++var3_4) {
            if (!((q)var5_3.get(var3_4)).b()) continue;
            return null;
        }
        var5_3 = var1_1 /* !! */ ;
        var1_1 /* !! */  = var7_7;
        ** while (true)
    }
}
