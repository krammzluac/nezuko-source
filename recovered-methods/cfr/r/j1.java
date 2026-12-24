/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  b1.c0
 *  b1.i
 *  b1.j
 *  c0.j1
 *  c7.e
 *  c7.j
 *  d7.a
 *  e7.a
 *  e7.h
 *  i7.e
 *  r.h1
 *  r.i1
 *  s7.y
 *  t.m
 *  v4.d
 *  w4.c6
 *  y6.l
 */
package r;

import b1.c0;
import b1.i;
import c7.e;
import c7.j;
import e7.a;
import e7.h;
import j7.v;
import r.h1;
import r.i1;
import s7.y;
import s7.z;
import t.m;
import v4.d;
import w4.c6;
import y6.l;

public final class j1
extends h
implements i7.e {
    public int t;
    public Object u;
    public final j v;
    public final y w;
    public final m x;
    public final c0.j1 y;

    public j1(j j2, y y2, m m2, c0.j1 j12, e e2) {
        this.v = j2;
        this.w = y2;
        this.x = m2;
        this.y = j12;
        super(e2);
    }

    public final e create(Object object, e object2) {
        object2 = new j1(this.v, this.w, this.x, this.y, (e)object2);
        object2.u = object;
        return object2;
    }

    public final Object invoke(Object object, Object object2) {
        return ((j1)this.create((c0)object, (e)object2)).invokeSuspend(l.a);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object invokeSuspend(Object var1_1) {
        block6: {
            block7: {
                var6_2 /* !! */  = d7.a.s;
                var2_3 = this.t;
                if (var2_3 == 0) break block6;
                if (var2_3 != 1) break block7;
                var4_4 = (c0)this.u;
                c6.w((Object)var1_1 /* !! */ );
                var5_5 = var6_2 /* !! */ ;
                var6_2 /* !! */  = this;
                ** GOTO lbl28
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c6.w((Object)var1_1 /* !! */ );
        var4_4 = (c0)this.u;
        var5_5 = this;
        var1_1 /* !! */  = var6_2 /* !! */ ;
        while (z.F(var5_5.v)) {
            var5_5.u = var4_4;
            var5_5.t = 1;
            var7_7 /* !! */  = var4_4.a(b1.j.t, (a)var5_5);
            if (var7_7 /* !! */  == var1_1 /* !! */ ) {
                return var1_1 /* !! */ ;
            }
            var6_2 /* !! */  = var5_5;
            var5_5 = var7_7 /* !! */ ;
            var7_7 /* !! */  = var1_1 /* !! */ ;
            var1_1 /* !! */  = var5_5;
            var5_5 = var7_7 /* !! */ ;
lbl28:
            // 2 sources

            var2_3 = ((i)var1_1 /* !! */ ).b;
            var3_6 = d.E((int)var2_3, (int)4);
            var7_7 /* !! */  = var6_2 /* !! */ .w;
            var1_1 /* !! */  = var6_2 /* !! */ .y;
            var8_8 = var6_2 /* !! */ .x;
            if (var3_6) {
                var1_1 /* !! */  = new h1(var8_8, (c0.j1)var1_1 /* !! */ , null);
lbl35:
                // 2 sources

                while (true) {
                    j7.v.o(var7_7 /* !! */ , null, 0, (i7.e)var1_1 /* !! */ , 3);
                    break;
                }
            } else if (d.E((int)var2_3, (int)5)) {
                var1_1 /* !! */  = new i1(var8_8, (c0.j1)var1_1 /* !! */ , null);
                ** continue;
            }
            var1_1 /* !! */  = var5_5;
            var5_5 = var6_2 /* !! */ ;
        }
        return l.a;
    }
}
