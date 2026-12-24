/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  b1.c0
 *  b1.i
 *  b1.j
 *  b1.p
 *  b1.q
 *  c7.e
 *  d7.a
 *  e7.a
 *  e7.c
 *  i8.d
 *  r0.c
 *  s.q
 *  s.r
 *  s.s
 *  s.t
 *  s.v
 *  v4.d
 *  w4.c6
 */
package s;

import b1.c0;
import b1.i;
import b1.j;
import b1.p;
import c7.e;
import d7.a;
import java.util.List;
import r0.c;
import s.q;
import s.r;
import s.s;
import s.t;
import s.v;
import s4.h;
import s7.z;
import v4.d;
import w4.c6;

public abstract class w {
    public static final q a = new q(0);
    public static final q b = new q(1);
    public static final float c = (float)0.125 / (float)18;

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static final Object a(c0 var0, long var1_1, int var3_2, t var4_3, e var5_4) {
        block43: {
            block40: {
                block41: {
                    block42: {
                        var21_5 /* !! */  = var0 /* !! */ ;
                        if (!(var5_4 /* !! */  instanceof r)) ** GOTO lbl-1000
                        var0 /* !! */  = (r)var5_4 /* !! */ ;
                        var13_6 = var0 /* !! */ .C;
                        if ((var13_6 & -2147483648) != 0) {
                            var0 /* !! */ .C = var13_6 + -2147483648;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var0 /* !! */  = new e7.c(var5_4 /* !! */ );
                        }
                        var23_7 = var0 /* !! */ .B;
                        var18_8 = d7.a.s;
                        var13_6 = var0 /* !! */ .C;
                        var5_4 /* !! */  = null;
                        if (var13_6 == 0) break block40;
                        if (var13_6 == 1) break block41;
                        if (var13_6 != 2) break block42;
                        var7_9 = var0 /* !! */ .A;
                        var9_10 = var0 /* !! */ .z;
                        var6_11 = var0 /* !! */ .y;
                        var3_2 = var0 /* !! */ .x;
                        var22_12 = var0 /* !! */ .w;
                        var24_13 = var0 /* !! */ .v;
                        var21_5 /* !! */  = var0 /* !! */ .u;
                        var4_3 = var0 /* !! */ .t;
                        var19_14 = var0 /* !! */ .s;
                        c6.w((Object)var23_7);
                        var20_15 /* !! */  = var0 /* !! */ ;
                        var5_4 /* !! */  = var18_8;
                        var0 /* !! */  = var24_13;
                        ** GOTO lbl193
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                var7_9 = var0 /* !! */ .A;
                var8_16 = var0 /* !! */ .z;
                var6_11 = var0 /* !! */ .y;
                var3_2 = var0 /* !! */ .x;
                var20_15 /* !! */  = var0 /* !! */ .v;
                var19_14 = var0 /* !! */ .u;
                var22_12 = var0 /* !! */ .t;
                var21_5 /* !! */  = var0 /* !! */ .s;
                c6.w((Object)var23_7);
                var4_3 = var18_8;
                var5_4 /* !! */  = var0 /* !! */ ;
                var0 /* !! */  = var20_15 /* !! */ ;
                var20_15 /* !! */  = var22_12;
                ** GOTO lbl91
            }
            c6.w((Object)var23_7);
            var20_15 /* !! */  = w.a;
            if (!w.c(var21_5 /* !! */ .x.v, var1_1)) break block43;
            var0 /* !! */  = var5_4 /* !! */ ;
            ** GOTO lbl207
        }
        var5_4 /* !! */  = var21_5 /* !! */ .x.t;
        d.m((Object)var5_4 /* !! */ , (String)"$this$pointerSlop");
        var17_17 = i8.d.x((int)var3_2, (int)2);
        var8_16 = var6_11 = var5_4 /* !! */ .a();
        if (var17_17) {
            var8_16 = var6_11 * w.c;
        }
        var5_4 /* !! */  = new Object();
        var5_4 /* !! */ .s = var1_1;
        var19_14 = var4_3;
        var7_9 = 0.0f;
        var6_11 = 0.0f;
        var3_2 = 1;
        var4_3 = var18_8;
        var18_8 = var21_5 /* !! */ ;
        block12: while (true) {
            block46: {
                block38: {
                    block45: {
                        block44: {
                            block39: {
                                block37: {
                                    var0 /* !! */ .s = var19_14;
                                    var0 /* !! */ .t = var20_15 /* !! */ ;
                                    var0 /* !! */ .u = var18_8;
                                    var0 /* !! */ .v = var5_4 /* !! */ ;
                                    var0 /* !! */ .w = null;
                                    var0 /* !! */ .x = var3_2;
                                    var0 /* !! */ .y = var8_16;
                                    var0 /* !! */ .z = var6_11;
                                    var0 /* !! */ .A = var7_9;
                                    var0 /* !! */ .C = 1;
                                    var21_5 /* !! */  = var18_8.a(j.t, (e7.a)var0 /* !! */ );
                                    if (var21_5 /* !! */  == var4_3) {
                                        return var4_3;
                                    }
                                    var9_10 = var6_11;
                                    var22_12 = var5_4 /* !! */ ;
                                    var6_11 = var8_16;
                                    var5_4 /* !! */  = var0 /* !! */ ;
                                    var0 /* !! */  = var22_12;
                                    var8_16 = var9_10;
                                    var23_7 = var21_5 /* !! */ ;
                                    var21_5 /* !! */  = var19_14;
                                    var19_14 = var18_8;
lbl91:
                                    // 2 sources

                                    var23_7 = (i)var23_7;
                                    var22_12 = var23_7.a;
                                    var13_6 = var22_12.size();
                                    var18_8 = var21_5 /* !! */ ;
                                    for (var14_21 = 0; var14_21 < var13_6; ++var14_21) {
                                        var21_5 /* !! */  = var22_12.get(var14_21);
                                        if (!p.a((long)((b1.q)var21_5 /* !! */ ).a, (long)var0 /* !! */ .s)) {
                                            continue;
                                        }
                                        break block37;
                                    }
                                    var21_5 /* !! */  = null;
                                }
                                var22_12 = (b1.q)var21_5 /* !! */ ;
                                if (var22_12 == null) lbl-1000:
                                // 4 sources

                                {
                                    while (true) {
                                        var0 /* !! */  = null;
                                        break block38;
                                        break;
                                    }
                                }
                                if (var22_12.b()) ** GOTO lbl-1000
                                if (!h.k((b1.q)var22_12)) break block44;
                                var22_12 = var23_7.a;
                                var14_21 = var22_12.size();
                                for (var13_6 = 0; var13_6 < var14_21; ++var13_6) {
                                    var21_5 /* !! */  = var22_12.get(var13_6);
                                    if (!((b1.q)var21_5 /* !! */ ).d) {
                                        continue;
                                    }
                                    break block39;
                                }
                                var21_5 /* !! */  = null;
                            }
                            var21_5 /* !! */  = (b1.q)var21_5 /* !! */ ;
                            if (var21_5 /* !! */  == null) ** GOTO lbl-1000
                            var0 /* !! */ .s = var21_5 /* !! */ .a;
                            var9_10 = var8_16;
                            var22_12 = var5_4 /* !! */ ;
                            var5_4 /* !! */  = var4_3;
                            var21_5 /* !! */  = var19_14;
                            var4_3 = var20_15 /* !! */ ;
                            var8_16 = var6_11;
                            var20_15 /* !! */  = var22_12;
                            var19_14 = var18_8;
                            var18_8 = var21_5 /* !! */ ;
                            while (true) {
                                var22_12 = var0 /* !! */ ;
                                var21_5 /* !! */  = var4_3;
                                var6_11 = var9_10;
                                var0 /* !! */  = var20_15 /* !! */ ;
                                var4_3 = var5_4 /* !! */ ;
                                var5_4 /* !! */  = var22_12;
                                var20_15 /* !! */  = var21_5 /* !! */ ;
                                continue block12;
                                break;
                            }
                        }
                        var13_6 = var20_15 /* !! */ .a;
                        var15_22 = var22_12.c;
                        switch (var13_6) {
                            default: {
                                var9_10 = r0.c.d((long)var15_22);
                                break;
                            }
                            case 0: {
                                var9_10 = r0.c.c((long)var15_22);
                            }
                        }
                        var13_6 = var20_15 /* !! */ .a;
                        var1_1 = var22_12.f;
                        switch (var13_6) {
                            default: {
                                var10_18 = r0.c.d((long)var1_1);
                                break;
                            }
                            case 0: {
                                var10_18 = r0.c.c((long)var1_1);
                            }
                        }
                        switch (var13_6) {
                            default: {
                                var11_19 = r0.c.c((long)var15_22);
                                break;
                            }
                            case 0: {
                                var11_19 = r0.c.d((long)var15_22);
                            }
                        }
                        switch (var13_6) {
                            default: {
                                var12_20 = r0.c.c((long)var1_1);
                                break;
                            }
                            case 0: {
                                var12_20 = r0.c.d((long)var1_1);
                            }
                        }
                        var9_10 = var9_10 - var10_18 + var8_16;
                        var8_16 = var7_9 + (var11_19 - var12_20);
                        var7_9 = var3_2 != 0 ? Math.abs(var9_10) : r0.c.b((long)var20_15 /* !! */ .a(var9_10, var8_16));
                        if (!(var7_9 < var6_11)) break block45;
                        var21_5 /* !! */  = j.u;
                        var5_4 /* !! */ .s = var18_8;
                        var5_4 /* !! */ .t = var20_15 /* !! */ ;
                        var5_4 /* !! */ .u = var19_14;
                        var5_4 /* !! */ .v = var0 /* !! */ ;
                        var5_4 /* !! */ .w = var22_12;
                        var5_4 /* !! */ .x = var3_2;
                        var5_4 /* !! */ .y = var6_11;
                        var5_4 /* !! */ .z = var9_10;
                        var5_4 /* !! */ .A = var8_16;
                        var5_4 /* !! */ .C = 2;
                        if (var19_14.a((j)var21_5 /* !! */ , (e7.a)var5_4 /* !! */ ) == var4_3) {
                            return var4_3;
                        }
                        var21_5 /* !! */  = var5_4 /* !! */ ;
                        var5_4 /* !! */  = var4_3;
                        var23_7 = var19_14;
                        var4_3 = var20_15 /* !! */ ;
                        var20_15 /* !! */  = var21_5 /* !! */ ;
                        var7_9 = var8_16;
                        var19_14 = var18_8;
                        var21_5 /* !! */  = var23_7;
lbl193:
                        // 2 sources

                        var18_8 = var21_5 /* !! */ ;
                        var8_16 = var6_11;
                        if (!var22_12.b()) ** continue;
                        ** continue;
                    }
                    if (var3_2 != 0) {
                        var1_1 = var20_15 /* !! */ .a(var9_10 - Math.signum(var9_10) * var6_11, var8_16);
                    } else {
                        var1_1 = var20_15 /* !! */ .a(var9_10, var8_16);
                        var1_1 = r0.c.e((long)var1_1, (long)r0.c.g((float)var6_11, (long)z.f(r0.c.c((long)var1_1) / var7_9, r0.c.d((long)var1_1) / var7_9)));
                    }
                    var18_8.invoke(var22_12, (Object)new Float(r0.c.c((long)var1_1)));
                    if (!var22_12.b()) break block46;
                    var0 /* !! */  = var22_12;
                }
                return var0 /* !! */ ;
            }
            var8_16 = var6_11;
            var21_5 /* !! */  = var0 /* !! */ ;
            var7_9 = 0.0f;
            var6_11 = 0.0f;
            var0 /* !! */  = var18_8;
            var18_8 = var19_14;
            var19_14 = var0 /* !! */ ;
            var0 /* !! */  = var5_4 /* !! */ ;
            var5_4 /* !! */  = var21_5 /* !! */ ;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static final Object b(c0 var0, long var1_1, s var3_2, e var4_3) {
        block19: {
            block17: {
                block18: {
                    if (!(var4_3 instanceof v)) ** GOTO lbl-1000
                    var8_4 = (v)var4_3;
                    var5_5 = var8_4.x;
                    if ((var5_5 & -2147483648) != 0) {
                        var8_4.x = var5_5 + -2147483648;
                        var4_3 = var8_4;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var4_3 = new e7.c(var4_3);
                    }
                    var12_6 = var4_3.w;
                    var8_4 = d7.a.s;
                    var5_5 = var4_3.x;
                    var7_7 = true;
                    if (var5_5 == 0) break block17;
                    if (var5_5 != 1) break block18;
                    var10_8 /* !! */  = var4_3.v;
                    var9_9 /* !! */  = var4_3.u;
                    var0 = var4_3.t;
                    var11_10 /* !! */  = var4_3.s;
                    c6.w((Object)var12_6);
                    var3_2 = var4_3;
                    var4_3 = var11_10 /* !! */ ;
                    ** GOTO lbl53
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w((Object)var12_6);
            var9_9 /* !! */  = var0.x.v;
            if (!w.c(var9_9 /* !! */ , var1_1)) break block19;
            while (true) {
                var9_9 /* !! */  = null;
                ** GOTO lbl92
                break;
            }
        }
        var9_9 /* !! */  = var3_2;
        var3_2 = var4_3;
        var4_3 = var9_9 /* !! */ ;
        block1: while (true) {
            var10_8 /* !! */  = new Object();
            var10_8 /* !! */ .s = var1_1;
            var9_9 /* !! */  = var0;
            var11_10 /* !! */  = var8_4;
            var8_4 = var9_9 /* !! */ ;
            while (true) {
                block24: {
                    block25: {
                        block21: {
                            block22: {
                                block23: {
                                    block16: {
                                        block20: {
                                            block15: {
                                                var3_2.s = var4_3;
                                                var3_2.t = var0;
                                                var3_2.u = var8_4;
                                                var3_2.v = var10_8 /* !! */ ;
                                                var3_2.x = 1;
                                                var12_6 = var8_4.a(j.t, (e7.a)var3_2);
                                                if (var12_6 == var11_10 /* !! */ ) {
                                                    return var11_10 /* !! */ ;
                                                }
                                                var9_9 /* !! */  = var8_4;
                                                var8_4 = var11_10 /* !! */ ;
lbl53:
                                                // 2 sources

                                                var13_12 = (i)var12_6;
                                                var12_6 = var13_12.a;
                                                var6_11 = var12_6.size();
                                                for (var5_5 = 0; var5_5 < var6_11; ++var5_5) {
                                                    var11_10 /* !! */  = var12_6.get(var5_5);
                                                    if (!p.a((long)((b1.q)var11_10 /* !! */ ).a, (long)var10_8 /* !! */ .s)) {
                                                        continue;
                                                    }
                                                    break block15;
                                                }
                                                var11_10 /* !! */  = null;
                                            }
                                            var12_6 = (b1.q)var11_10 /* !! */ ;
                                            if (var12_6 != null) break block20;
                                            var9_9 /* !! */  = null;
                                            break block21;
                                        }
                                        if (!h.k((b1.q)var12_6)) break block22;
                                        var13_12 = var13_12.a;
                                        var6_11 = var13_12.size();
                                        for (var5_5 = 0; var5_5 < var6_11; ++var5_5) {
                                            var11_10 /* !! */  = var13_12.get(var5_5);
                                            if (!((b1.q)var11_10 /* !! */ ).d) {
                                                continue;
                                            }
                                            break block16;
                                        }
                                        var11_10 /* !! */  = null;
                                    }
                                    var11_10 /* !! */  = (b1.q)var11_10 /* !! */ ;
                                    if (var11_10 /* !! */  != null) break block23;
                                    var9_9 /* !! */  = var12_6;
                                    break block21;
                                }
                                var10_8 /* !! */ .s = var11_10 /* !! */ .a;
                                break block24;
                            }
                            var5_5 = r0.c.c((long)h.W((b1.q)var12_6, true)) == 0.0f ? 1 : 0;
                            if ((var5_5 ^ 1) == 0) break block24;
                            var9_9 /* !! */  = var12_6;
                        }
                        if (var9_9 /* !! */  == null || var9_9 /* !! */ .b()) ** continue;
                        if (!h.k((b1.q)var9_9 /* !! */ )) break block25;
lbl92:
                        // 2 sources

                        if (var9_9 /* !! */  == null) {
                            var7_7 = false;
                        }
                        return var7_7;
                    }
                    var4_3.invoke((Object)var9_9 /* !! */ );
                    var1_1 = var9_9 /* !! */ .a;
                    continue block1;
                }
                var11_10 /* !! */  = var8_4;
                var8_4 = var9_9 /* !! */ ;
            }
            break;
        }
    }

    public static final boolean c(i object, long l2) {
        int n2;
        int n3;
        block4: {
            List list = object.a;
            int n4 = list.size();
            n3 = 0;
            for (n2 = 0; n2 < n4; ++n2) {
                object = list.get(n2);
                if (!p.a((long)((b1.q)object).a, (long)l2)) {
                    continue;
                }
                break block4;
            }
            object = null;
        }
        object = (b1.q)object;
        n2 = n3;
        if (object != null) {
            n2 = n3;
            if (object.d) {
                n2 = 1;
            }
        }
        return (1 ^ n2) != 0;
    }
}
