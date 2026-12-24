/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  b1.c0
 *  c7.e
 *  c7.j
 *  d7.a
 *  e7.h
 *  i7.e
 *  w4.c6
 *  y6.l
 */
package s;

import b1.c0;
import c7.e;
import c7.j;
import d7.a;
import e7.h;
import java.util.concurrent.CancellationException;
import s7.z;
import w4.c6;
import y6.l;

public final class o0
extends h
implements i7.e {
    public int t;
    public Object u;
    public final j v;
    public final i7.e w;

    public o0(j j2, i7.e e2, e e3) {
        this.v = j2;
        this.w = e2;
        super(e3);
    }

    public final e create(Object object, e object2) {
        object2 = new o0(this.v, this.w, (e)object2);
        object2.u = object;
        return object2;
    }

    public final Object invoke(Object object, Object object2) {
        return ((o0)this.create((c0)object, (e)object2)).invokeSuspend(l.a);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object var1_1) {
        block12: {
            block14: {
                block15: {
                    block16: {
                        var5_2 = a.s;
                        var2_3 = this.t;
                        if (var2_3 == 0) break block14;
                        if (var2_3 == 1) break block15;
                        if (var2_3 == 2) break block16;
                        if (var2_3 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        var3_4 = (c0)this.u;
                        c6.w((Object)var1_1 /* !! */ );
                        var1_1 /* !! */  = var3_4;
                        break block12;
                    }
                    var4_5 /* !! */  = (c0)this.u;
                    var3_4 = var4_5 /* !! */ ;
                    try {
                        c6.w((Object)var1_1 /* !! */ );
                        var1_1 /* !! */  = var4_5 /* !! */ ;
                        break block12;
                    }
                    catch (CancellationException var4_6) {
                        var1_1 /* !! */  = var3_4;
                        var3_4 = this;
                        ** GOTO lbl56
                    }
                }
                var4_5 /* !! */  = (c0)this.u;
                var3_4 = var4_5 /* !! */ ;
                {
                    c6.w((Object)var1_1 /* !! */ );
                    var3_4 = this;
                    var1_1 /* !! */  = var4_5 /* !! */ ;
                    ** GOTO lbl49
                }
            }
            c6.w((Object)var1_1 /* !! */ );
            var1_1 /* !! */  = (c0)this.u;
        }
        var3_4 = this;
        while (true) {
            block13: {
                if (!z.F(var3_4.v)) {
                    return l.a;
                }
                try {
                    var4_5 /* !! */  = var3_4.w;
                    var3_4.u = var1_1 /* !! */ ;
                    var3_4.t = 1;
                    var4_5 /* !! */  = var4_5 /* !! */ .invoke(var1_1 /* !! */ , (Object)var3_4);
                    if (var4_5 /* !! */  == var5_2) {
                        return var5_2;
                    }
                }
                catch (CancellationException var4_8) {
                    // empty catch block
                    break block13;
                }
lbl49:
                // 2 sources

                try {
                    var3_4.u = var1_1 /* !! */ ;
                    var3_4.t = 2;
                    var4_5 /* !! */  = z.m((c0)var1_1 /* !! */ , (e)var3_4);
                    if (var4_5 /* !! */  != var5_2) continue;
                    return var5_2;
                }
                catch (CancellationException var4_7) {}
            }
            if (!z.F(var3_4.v)) {
                throw var4_5 /* !! */ ;
            }
            var3_4.u = var1_1 /* !! */ ;
            var3_4.t = 3;
            if (z.m((c0)var1_1 /* !! */ , (e)var3_4) == var5_2) break;
        }
        return var5_2;
    }
}
