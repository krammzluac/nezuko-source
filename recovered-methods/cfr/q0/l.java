/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  d0.h
 *  i7.c
 *  n0.n
 *  q0.m
 *  q0.q
 *  v4.d
 */
package q0;

import d0.h;
import i7.c;
import n0.n;
import q0.m;
import q0.q;
import v4.d;

public final class l {
    public static final l b = new l();
    public static final l c = new l();
    public final h a;

    public l() {
        m[] mArray = new m[16];
        Object object = new Object();
        ((h)object).s = mArray;
        ((h)object).u = 0;
        this.a = object;
    }

    /*
     * Unable to fully structure code
     */
    public final boolean a(c var1_1) {
        block9: {
            block10: {
                block11: {
                    block12: {
                        d.m((Object)var1_1, (String)"onFound");
                        if (!(d.c((Object)this, (Object)l.b) ^ true)) break block9;
                        if (!(d.c((Object)this, (Object)l.c) ^ true)) break block10;
                        var7_2 = this.a;
                        if (!var7_2.k()) break block11;
                        var4_3 = var7_2.u;
                        var5_4 = false;
                        if (var4_3 > 0) {
                            block8: {
                                var10_5 = var7_2.s;
                                var2_6 = 0;
                                var6_7 = false;
                                do {
                                    var7_2 = ((n)((m)var10_5[var2_6])).s;
                                    if (!var7_2.B) break block8;
                                    var8_9 = new n[16];
                                    var9_10 = new Object();
                                    var9_10.s = var8_9;
                                    var9_10.u = 0;
                                    var8_9 = var7_2.w;
                                    if (var8_9 == null) {
                                        while (true) {
                                            g1.h.b((h)var9_10, (n)var7_2);
                                            break;
                                        }
                                    } else {
                                        var9_10.b((Object)var8_9);
                                    }
                                    block2: while (true) {
                                        var5_4 = var6_7;
                                        if (!var9_10.k()) break;
                                        var7_2 = (n)var9_10.m(var9_10.u - 1);
                                        var8_9 = var7_2;
                                        if ((var7_2.u & 1024) == 0) ** continue;
                                        while (true) {
                                            if (var8_9 == null) continue block2;
                                            if ((var8_9.t & 1024) != 0) {
                                                if (var8_9 instanceof q && ((Boolean)var1_1.invoke((Object)((q)var8_9))).booleanValue()) ** break;
                                                continue block2;
                                                var5_4 = true;
                                                break block2;
                                            }
                                            var8_9 = var8_9.w;
                                        }
                                        break;
                                    }
                                    var2_6 = var3_8 = var2_6 + 1;
                                    var6_7 = var5_4;
                                } while (var3_8 < var4_3);
                                break block12;
                            }
                            throw new IllegalStateException("Check failed.".toString());
                        }
                    }
                    return var5_4;
                }
                throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n".toString());
            }
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n".toString());
        }
        throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n".toString());
    }
}
