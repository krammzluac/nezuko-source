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
 *  e7.h
 *  i7.e
 *  r.e
 *  r0.c
 *  w4.c6
 *  y6.l
 *  z6.o
 */
package r;

import b1.c0;
import b1.i;
import b1.j;
import b1.p;
import b1.q;
import e7.a;
import e7.h;
import java.util.ArrayList;
import r.e;
import r0.c;
import s.w2;
import w4.c6;
import y6.l;
import z6.o;

public final class b
extends h
implements i7.e {
    public int t;
    public Object u;
    public final e v;

    public b(e e2, c7.e e3) {
        this.v = e2;
        super(e3);
    }

    public final c7.e create(Object object, c7.e object2) {
        object2 = new b(this.v, (c7.e)object2);
        object2.u = object;
        return object2;
    }

    public final Object invoke(Object object, Object object2) {
        return ((b)this.create((c0)object, (c7.e)object2)).invokeSuspend(l.a);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object invokeSuspend(Object var1_1) {
        block11: {
            block8: {
                block9: {
                    block10: {
                        var10_2 = d7.a.s;
                        var2_3 = this.t;
                        if (var2_3 == 0) break block8;
                        if (var2_3 == 1) break block9;
                        if (var2_3 != 2) break block10;
                        var9_4 = (c0)this.u;
                        c6.w((Object)var1_1);
                        var8_5 /* !! */  = var1_1;
                        var7_6 /* !! */  = this;
                        var1_1 = var9_4;
                        ** GOTO lbl42
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                var8_5 /* !! */  = (c0)this.u;
                c6.w((Object)var1_1);
                var7_6 /* !! */  = var1_1;
                var1_1 = var8_5 /* !! */ ;
                break block11;
            }
            c6.w((Object)var1_1);
            this.u = var1_1 = (c0)this.u;
            this.t = 1;
            var8_5 /* !! */  = w2.c((c0)var1_1, (c7.e)this, 2);
            var7_6 /* !! */  = var8_5 /* !! */ ;
            if (var8_5 /* !! */  == var10_2) {
                return var10_2;
            }
        }
        var8_5 /* !! */  = (q)var7_6 /* !! */ ;
        var9_4 = new p(var8_5 /* !! */ .a);
        var7_6 /* !! */  = this.v;
        var7_6 /* !! */ .p = var9_4;
        var7_6 /* !! */ .b = new c(var8_5 /* !! */ .c);
        var7_6 /* !! */  = this;
        do {
            block7: {
                var7_6 /* !! */ .u = var1_1;
                var7_6 /* !! */ .t = 2;
                var9_4 = var1_1.a(j.t, (a)var7_6 /* !! */ );
                var8_5 /* !! */  = var9_4;
                if (var9_4 == var10_2) {
                    return var10_2;
                }
lbl42:
                // 3 sources

                var9_4 = ((i)var8_5 /* !! */ ).a;
                var11_10 = new ArrayList<c0>(var9_4.size());
                var4_8 = var9_4.size();
                var3_7 = 0;
                for (var2_3 = 0; var2_3 < var4_8; ++var2_3) {
                    var8_5 /* !! */  = var9_4.get(var2_3);
                    if (!((q)var8_5 /* !! */ ).d) continue;
                    var11_10.add(var8_5 /* !! */ );
                }
                var4_8 = var11_10.size();
                var2_3 = var3_7;
                while (true) {
                    var12_11 = var7_6 /* !! */ .v;
                    if (var2_3 >= var4_8) break;
                    var8_5 /* !! */  = var11_10.get(var2_3);
                    var5_9 = ((q)var8_5 /* !! */ ).a;
                    var9_4 = var12_11.p;
                    if (!(var9_4 instanceof p) || var5_9 != var9_4.a) {
                        ++var2_3;
                        continue;
                    }
                    break block7;
                    break;
                }
                var8_5 /* !! */  = null;
            }
            var9_4 = (q)var8_5 /* !! */ ;
            var8_5 /* !! */  = var9_4;
            if (var9_4 == null) {
                var8_5 /* !! */  = (q)o.F0(var11_10);
            }
            if (var8_5 /* !! */  == null) continue;
            var12_11.p = new p(var8_5 /* !! */ .a);
            var12_11.b = new c(var8_5 /* !! */ .c);
        } while (var11_10.isEmpty() ^ true);
        var12_11.p = null;
        return l.a;
    }
}
