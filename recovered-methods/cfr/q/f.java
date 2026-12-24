/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  c0.s2
 *  c7.e
 *  d7.a
 *  e7.c
 *  e7.i
 *  i7.e
 *  q.c
 *  q.e
 *  s7.y
 *  u7.b
 *  u7.g
 *  u7.i
 *  w4.c6
 *  y6.l
 */
package q;

import c0.s2;
import d7.a;
import e7.i;
import j7.v;
import q.c;
import q.e;
import s7.y;
import u7.b;
import u7.g;
import w4.c6;
import y6.l;

public final class f
extends i
implements i7.e {
    public b s;
    public int t;
    public Object u;
    public final g v;
    public final c w;
    public final s2 x;
    public final s2 y;

    public f(g g2, c c2, s2 s22, s2 s23, c7.e e2) {
        this.v = g2;
        this.w = c2;
        this.x = s22;
        this.y = s23;
        super(2, e2);
    }

    public final c7.e create(Object object, c7.e object2) {
        object2 = new f(this.v, this.w, this.x, this.y, (c7.e)object2);
        object2.u = object;
        return object2;
    }

    public final Object invoke(Object object, Object object2) {
        return ((f)this.create((y)object, (c7.e)object2)).invokeSuspend(l.a);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block4: {
            block5: {
                var7_2 = a.s;
                var2_3 = this.t;
                if (var2_3 == 0) break block4;
                if (var2_3 != 1) break block5;
                var3_4 = this.s;
                var4_5 = (y)this.u;
                c6.w((Object)var1_1);
                var5_6 = this;
                ** GOTO lbl24
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c6.w((Object)var1_1);
        var4_5 = (y)this.u;
        var3_4 = this.v.iterator();
        var5_6 = this;
        while (true) {
            var5_6.u = var4_5;
            var5_6.s = var3_4;
            var5_6.t = 1;
            var1_1 = var6_7 = var3_4.b((e7.c)var5_6);
            if (var6_7 == var7_2) {
                return var7_2;
            }
lbl24:
            // 3 sources

            if (!((Boolean)var1_1).booleanValue()) break;
            var6_7 = var3_4.c();
            var1_1 = var5_6.v.i();
            if (var1_1 instanceof u7.i) {
                var1_1 = null;
            }
            if (var1_1 == null) {
                var1_1 = var6_7;
            }
            j7.v.o(var4_5, null, 0, (i7.e)new e(var1_1, var5_6.w, var5_6.x, var5_6.y, null), 3);
        }
        return l.a;
    }
}
