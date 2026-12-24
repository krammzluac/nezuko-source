/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  b1.c0
 *  b1.i
 *  b1.q
 *  c0.s2
 *  c7.e
 *  d7.a
 *  e7.h
 *  i7.e
 *  r0.c
 *  s.a
 *  s.x1
 *  s.y0
 *  v4.d
 *  w4.c6
 *  y6.l
 */
package s;

import b1.c0;
import b1.i;
import b1.q;
import c0.s2;
import c7.e;
import e7.h;
import r0.c;
import s.a;
import s.q1;
import s.x1;
import s.y0;
import v4.d;
import w4.c6;
import y6.l;

public final class i1
extends h
implements i7.e {
    public int t;
    public Object u;
    public final y0 v;
    public final s2 w;

    public i1(y0 y02, s2 s22, e e2) {
        this.v = y02;
        this.w = s22;
        super(e2);
    }

    public final e create(Object object, e object2) {
        object2 = new i1(this.v, this.w, (e)object2);
        object2.u = object;
        return object2;
    }

    public final Object invoke(Object object, Object object2) {
        return ((i1)this.create((c0)object, (e)object2)).invokeSuspend(l.a);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object invokeSuspend(Object var1_1) {
        block8: {
            block9: {
                var10_2 /* !! */  = d7.a.s;
                var3_3 = this.t;
                if (var3_3 == 0) break block8;
                if (var3_3 != 1) break block9;
                var8_4 = (c0)this.u;
                c6.w((Object)var1_1 /* !! */ );
                var9_5 = var10_2 /* !! */ ;
                var10_2 /* !! */  = this;
                ** GOTO lbl28
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c6.w((Object)var1_1 /* !! */ );
        var8_4 = (c0)this.u;
        var9_5 = this;
        var1_1 /* !! */  = var10_2 /* !! */ ;
        while (true) {
            block7: {
                var9_5.u = var8_4;
                var9_5.t = 1;
                var11_10 = q1.a(var8_4, (e)var9_5);
                if (var11_10 == var1_1 /* !! */ ) {
                    return var1_1 /* !! */ ;
                }
                var10_2 /* !! */  = var9_5;
                var9_5 = var11_10;
                var11_10 = var1_1 /* !! */ ;
                var1_1 /* !! */  = var9_5;
                var9_5 = var11_10;
lbl28:
                // 2 sources

                var11_10 = (i)var1_1 /* !! */ ;
                var1_1 /* !! */  = var11_10.a;
                var5_8 = var1_1 /* !! */ .size();
                var4_7 = 0;
                for (var3_3 = 0; var3_3 < var5_8; ++var3_3) {
                    if (((q)var1_1 /* !! */ .get(var3_3)).b() ^ true) {
                        continue;
                    }
                    break block7;
                }
                var6_9 = var8_4.x.z;
                ((a)var10_2 /* !! */ .v).getClass();
                d.m((Object)var8_4, (String)"$this$calculateMouseWheelScroll");
                var1_1 /* !! */  = new c(c.b);
                var11_10 = var11_10.a;
                var5_8 = var11_10.size();
                var3_3 = 0;
                while (true) {
                    var6_9 = var1_1 /* !! */ .a;
                    if (var3_3 >= var5_8) break;
                    var1_1 /* !! */  = new c(c.f((long)var6_9, (long)((q)var11_10.get((int)var3_3)).i));
                    ++var3_3;
                }
                var6_9 = c.g((float)(-var8_4.r((float)64)), (long)var6_9);
                var1_1 /* !! */  = (x1)var10_2 /* !! */ .w.getValue();
                var2_6 = var1_1 /* !! */ .d(var1_1 /* !! */ .e(var6_9));
                if (var1_1 /* !! */ .d.b(var2_6) != 0.0f) {
                    var5_8 = var11_10.size();
                    for (var3_3 = var4_7; var3_3 < var5_8; ++var3_3) {
                        ((q)var11_10.get(var3_3)).a();
                    }
                }
            }
            var1_1 /* !! */  = var9_5;
            var9_5 = var10_2 /* !! */ ;
        }
    }
}
