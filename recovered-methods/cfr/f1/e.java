/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  d0.h
 *  f1.c
 *  f1.d
 *  f1.f
 *  g1.e
 *  g1.i0
 *  g1.j1
 *  n0.n
 *  v4.d
 */
package f1;

import androidx.compose.ui.platform.AndroidComposeView;
import d0.h;
import f1.c;
import f1.d;
import f1.f;
import g1.i0;
import g1.j1;
import java.util.HashSet;
import n0.n;
import r.j0;

public final class e {
    public final j1 a;
    public final h b;
    public final h c;
    public final h d;
    public final h e;
    public boolean f;

    public e(j1 object) {
        v4.d.m((Object)object, (String)"owner");
        this.a = object;
        object = new g1.e[16];
        Object object2 = new Object();
        object2.s = object;
        object2.u = 0;
        this.b = object2;
        object2 = new c[16];
        object = new Object();
        object.s = object2;
        object.u = 0;
        this.c = object;
        object = new i0[16];
        object2 = new Object();
        object2.s = object;
        object2.u = 0;
        this.d = object2;
        object = new c[16];
        object2 = new Object();
        object2.s = object;
        object2.u = 0;
        this.e = object2;
    }

    /*
     * Unable to fully structure code
     */
    public static void b(n var0, c var1_1, HashSet var2_2) {
        block8: {
            var4_3 = var0.s;
            if (!var4_3.B) break block8;
            var0 = new n[16];
            var5_4 = new Object();
            var5_4.s = var0;
            var5_4.u = 0;
            var0 = var4_3.w;
            if (var0 == null) lbl-1000:
            // 3 sources

            {
                while (true) {
                    g1.h.b((h)var5_4, var4_3);
                    break;
                }
            } else {
                var5_4.b((Object)var0);
            }
            block1: while (var5_4.k()) {
                var4_3 = var0 = (n)var5_4.m(var5_4.u - 1);
                if ((var0.u & 32) == 0) ** GOTO lbl-1000
                var3_5 = var0;
                while (true) {
                    var4_3 = var0;
                    if (var3_5 != null) ** break;
                    ** continue;
                    if ((var3_5.t & 32) != 0 && var3_5 instanceof f) {
                        var6_6 = (f)var3_5;
                        if (var6_6 instanceof g1.e) {
                            var4_3 = (g1.e)var6_6;
                            if (var4_3.C instanceof d && var4_3.F.contains(var1_1)) {
                                var2_2.add(var6_6);
                            }
                        }
                        if (!(var6_6.e().H(var1_1) ^ true)) continue block1;
                    }
                    var3_5 = var3_5.w;
                }
            }
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final void a() {
        if (!this.f) {
            this.f = true;
            j0 j02 = new j0(12, this);
            ((AndroidComposeView)this.a).B(j02);
        }
    }
}
