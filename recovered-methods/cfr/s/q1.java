/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  b1.c0
 *  b1.i
 *  b1.j
 *  c7.e
 *  d7.a
 *  e7.a
 *  e7.c
 *  f1.c
 *  f1.i
 *  i7.a
 *  s.e1
 *  s.f1
 *  s.g1
 *  s.h1
 *  v4.d
 *  w4.c6
 */
package s;

import b1.c0;
import b1.i;
import b1.j;
import c7.e;
import e7.a;
import e7.c;
import s.e1;
import s.f1;
import s.g1;
import s.h1;
import v4.d;
import w4.c6;

public abstract class q1 {
    public static final g1 a = new Object();
    public static final f1.i b = new f1.c((i7.a)f1.s);
    public static final e1 c = new Object();

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static final Object a(c0 var0, e var1_1) {
        block4: {
            block5: {
                block6: {
                    if (!(var1_1 instanceof h1)) ** GOTO lbl-1000
                    var3_2 /* !! */  = (h1)var1_1;
                    var2_3 = var3_2 /* !! */ .u;
                    if ((var2_3 & -2147483648) != 0) {
                        var3_2 /* !! */ .u = var2_3 + -2147483648;
                        var1_1 = var3_2 /* !! */ ;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var1_1 = new c(var1_1);
                    }
                    var3_2 /* !! */  = var1_1.t;
                    var4_4 = d7.a.s;
                    var2_3 = var1_1.u;
                    if (var2_3 == 0) break block5;
                    if (var2_3 != 1) break block6;
                    var0 = var1_1.s;
                    c6.w((Object)var3_2 /* !! */ );
                    ** GOTO lbl29
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w((Object)var3_2 /* !! */ );
            do {
                var1_1.s = var0;
                var1_1.u = 1;
                var5_5 = var0.a(j.t, (a)var1_1);
                var3_2 /* !! */  = var5_5;
                if (var5_5 == var4_4) {
                    var0 = var4_4;
                    break block4;
                }
lbl29:
                // 3 sources

                var3_2 /* !! */  = (i)var3_2 /* !! */ ;
            } while (!d.E((int)var3_2 /* !! */ .b, (int)6));
            var0 = var3_2 /* !! */ ;
        }
        return var0;
    }
}
