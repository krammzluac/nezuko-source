/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.ui.platform.u
 *  b1.c0
 *  b1.i
 *  b1.j
 *  b1.l
 *  b1.o
 *  b1.q
 *  c7.e
 *  d7.a
 *  e7.a
 *  e7.h
 *  i7.e
 *  r0.f
 *  v4.d
 *  w4.c6
 *  y6.l
 */
package b1;

import androidx.compose.ui.platform.u;
import b1.c0;
import b1.i;
import b1.j;
import b1.l;
import b1.o;
import b1.q;
import c7.e;
import e7.a;
import e7.h;
import r0.f;
import v4.d;
import w4.c6;

public final class m
extends h
implements i7.e {
    public int t;
    public Object u;
    public final boolean v;
    public final o w;

    public m(boolean bl, o o2, l l2, e e2) {
        this.v = bl;
        this.w = o2;
        super(e2);
    }

    public final e create(Object object, e object2) {
        o o2 = this.w;
        object2 = new m(this.v, o2, null, (e)object2);
        object2.u = object;
        return object2;
    }

    public final Object invoke(Object object, Object object2) {
        return ((m)this.create((c0)object, (e)object2)).invokeSuspend(y6.l.a);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object invokeSuspend(Object var1_1) {
        block5: {
            block6: {
                var7_2 /* !! */  = d7.a.s;
                var2_3 = this.t;
                if (var2_3 == 0) break block5;
                if (var2_3 != 1) break block6;
                var5_4 = (c0)this.u;
                c6.w((Object)var1_1);
                var6_5 /* !! */  = var7_2 /* !! */ ;
                var7_2 /* !! */  = this;
                ** GOTO lbl27
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c6.w((Object)var1_1);
        var5_4 = (c0)this.u;
        var6_5 /* !! */  = this;
        var1_1 = var7_2 /* !! */ ;
        while (true) {
            var7_2 /* !! */  = var6_5 /* !! */ .v != false ? j.t : j.s;
            var6_5 /* !! */ .u = var5_4;
            var6_5 /* !! */ .t = 1;
            var8_8 = var5_4.a((j)var7_2 /* !! */ , (a)var6_5 /* !! */ );
            if (var8_8 == var1_1) {
                return var1_1;
            }
            var7_2 /* !! */  = var6_5 /* !! */ ;
            var6_5 /* !! */  = var1_1;
            var1_1 = var8_8;
lbl27:
            // 2 sources

            var1_1 = (i)var1_1;
            var4_7 = d.E((int)var1_1.b, (int)2);
            var2_3 = var3_6 = 0;
            if (var4_7) {
                var2_3 = var3_6;
                if (s4.h.R((q)var1_1.a.get(0), var5_4.x.z, f.b)) {
                    var2_3 = 1;
                }
            }
            if (!d.E((int)var1_1.b, (int)5) && var2_3 == 0) {
                var1_1 = (u)var7_2 /* !! */ .w;
                var1_1.getClass();
                d.m(null, (String)"value");
                var1_1.a.getClass();
            }
            var1_1 = var6_5 /* !! */ ;
            var6_5 /* !! */  = var7_2 /* !! */ ;
        }
    }
}
