/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  b1.c0
 *  b1.q
 *  c7.e
 *  d7.a
 *  e7.h
 *  i7.e
 *  w4.c6
 *  y6.l
 */
package s;

import b1.c0;
import b1.q;
import d7.a;
import e7.h;
import i7.e;
import s.w2;
import w4.c6;
import y6.l;

public final class z1
extends h
implements e {
    public long t;
    public int u;
    public Object v;
    public final q w;

    public z1(q q2, c7.e e2) {
        this.w = q2;
        super(e2);
    }

    public final c7.e create(Object object, c7.e object2) {
        object2 = new z1(this.w, (c7.e)object2);
        object2.v = object;
        return object2;
    }

    public final Object invoke(Object object, Object object2) {
        return ((z1)this.create((c0)object, (c7.e)object2)).invokeSuspend(l.a);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object invokeSuspend(Object var1_1) {
        block3: {
            block4: {
                var7_2 /* !! */  = a.s;
                var2_3 = this.u;
                if (var2_3 == 0) break block3;
                if (var2_3 != 1) break block4;
                var3_4 = this.t;
                var5_5 = (c0)this.v;
                c6.w((Object)var1_1);
                var6_6 /* !! */  = var7_2 /* !! */ ;
                var7_2 /* !! */  = this;
                ** GOTO lbl31
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c6.w((Object)var1_1);
        var5_5 = (c0)this.v;
        var3_4 = this.w.b;
        var5_5.x.t.c();
        var3_4 = 40L + var3_4;
        var6_6 /* !! */  = this;
        var1_1 = var7_2 /* !! */ ;
        while (true) {
            var6_6 /* !! */ .v = var5_5;
            var6_6 /* !! */ .t = var3_4;
            var6_6 /* !! */ .u = 1;
            var8_7 = w2.c(var5_5, (c7.e)var6_6 /* !! */ , 3);
            if (var8_7 == var1_1) {
                return var1_1;
            }
            var7_2 /* !! */  = var6_6 /* !! */ ;
            var6_6 /* !! */  = var1_1;
            var1_1 = var8_7;
lbl31:
            // 2 sources

            var1_1 = (q)var1_1;
            if (var1_1.b >= var3_4) {
                return var1_1;
            }
            var1_1 = var6_6 /* !! */ ;
            var6_6 /* !! */  = var7_2 /* !! */ ;
        }
    }
}
