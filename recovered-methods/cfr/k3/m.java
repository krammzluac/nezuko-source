/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  androidx.fragment.app.m
 *  androidx.lifecycle.n
 *  androidx.lifecycle.t
 *  androidx.lifecycle.v
 *  k3.a0
 *  k3.k
 *  m3.c
 *  t3.c
 *  v4.d
 *  z6.o
 */
package k3;

import android.util.Log;
import androidx.lifecycle.n;
import androidx.lifecycle.t;
import androidx.lifecycle.v;
import java.util.Collection;
import java.util.List;
import k3.a0;
import k3.k;
import t3.c;
import v4.d;
import z6.o;

public final class m
implements t {
    public final int s;
    public final Object t;

    public /* synthetic */ m(int n2, Object object) {
        this.s = n2;
        this.t = object;
    }

    /*
     * Unable to fully structure code
     */
    public final void f(v var1_1, n var2_2) {
        var3_3 = this.s;
        var4_4 = this.t;
        switch (var3_3) {
            default: {
                var1_1 = (c)var4_4;
                d.m((Object)var1_1, (String)"this$0");
                if (var2_2 == n.ON_START) {
                    var1_1.f = true;
                } else if (var2_2 == n.ON_STOP) {
                    var1_1.f = false;
                }
                return;
            }
            case 1: {
                var4_4 = (m3.c)var4_4;
                d.m((Object)var4_4, (String)"this$0");
                if (var2_2 != n.ON_CREATE) ** GOTO lbl26
                var1_1 = (androidx.fragment.app.m)var1_1;
                var2_2 = (Iterable)var4_4.b().e.s.getValue();
                if (!(var2_2 instanceof Collection) || !((Collection)var2_2).isEmpty()) {
                    var2_2 = var2_2.iterator();
                    while (var2_2.hasNext()) {
                        if (!d.c((Object)((k)var2_2.next()).x, (Object)var1_1.Q)) continue;
                        ** GOTO lbl52
                    }
                } else {
                    var1_1.I(false, false);
                }
                ** GOTO lbl52
lbl26:
                // 1 sources

                if (var2_2 != n.ON_STOP || (var2_2 = (androidx.fragment.app.m)var1_1).K().isShowing()) ** GOTO lbl52
                var5_5 = (List)var4_4.b().e.s.getValue();
                var6_6 = var5_5.listIterator(var5_5.size());
                while (var6_6.hasPrevious()) {
                    var1_1 = var6_6.previous();
                    if (!d.c((Object)((k)var1_1).x, (Object)var2_2.Q)) continue;
                    ** GOTO lbl34
                }
                var1_1 = null;
lbl34:
                // 2 sources

                if (var1_1 != null) {
                    var1_1 = (k)var1_1;
                    if (!d.c((Object)o.K0((List)var5_5), (Object)var1_1)) {
                        var5_5 = new StringBuilder("Dialog ");
                        var5_5.append(var2_2);
                        var5_5.append(" was dismissed while it was not the top of the back stack, popping all dialogs above this dismissed dialog");
                        Log.i((String)"DialogFragmentNavigator", (String)var5_5.toString());
                    }
                    var4_4.h((k)var1_1, false);
                } else {
                    var1_1 = new StringBuilder("Dialog ");
                    var1_1.append(var2_2);
                    var1_1.append(" has already been popped off of the Navigation back stack");
                    throw new IllegalStateException(var1_1.toString().toString());
                }
lbl52:
                // 4 sources

                return;
            }
            case 0: 
        }
        var1_1 = (a0)var4_4;
        d.m((Object)var1_1, (String)"this$0");
        var1_1.q = var2_2.a();
        if (var1_1.c != null) {
            for (Object var4_4 : var1_1.g) {
                var4_4.getClass();
                var4_4.v = var2_2.a();
                var4_4.b();
            }
        }
    }
}
