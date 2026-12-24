/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a2.a
 *  c0.b2
 *  c0.h1
 *  c7.e
 *  d7.a
 *  e7.i
 *  i7.c
 *  i7.f
 *  s7.y
 *  u.m
 *  w4.c6
 *  y6.l
 */
package c0;

import c0.b2;
import c0.h1;
import c7.e;
import d7.a;
import e7.i;
import i7.c;
import i7.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import s7.y;
import u.m;
import w4.c6;
import y6.l;

public final class a2
extends i
implements f {
    public List s;
    public List t;
    public List u;
    public Set v;
    public Set w;
    public int x;
    public h1 y;
    public final b2 z;

    public a2(b2 b22, e e2) {
        this.z = b22;
        super(3, e2);
    }

    public static final void d(List list, List list2, List list3, Set set, Set set2) {
        list.clear();
        list2.clear();
        list3.clear();
        set.clear();
        set2.clear();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void f(List list, b2 b22) {
        list.clear();
        Object object = b22.b;
        synchronized (object) {
            Throwable throwable2;
            block5: {
                try {
                    ArrayList arrayList = b22.i;
                    int n = arrayList.size();
                    for (int j = 0; j < n; ++j) {
                        a2.a.v(arrayList.get(j));
                        ((Collection)list).add(null);
                    }
                }
                catch (Throwable throwable2) {
                    break block5;
                }
                {
                    b22.i.clear();
                    return;
                }
            }
            throw throwable2;
        }
    }

    public final Object invoke(Object object, Object object2, Object object3) {
        object = (y)object;
        object = (h1)object2;
        object2 = (e)object3;
        object2 = new a2(this.z, (e)object2);
        ((a2)((Object)object2)).y = object;
        return ((a2)((Object)object2)).invokeSuspend(l.a);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object invokeSuspend(Object var1_1) {
        block13: {
            block14: {
                block15: {
                    var15_3 = a.s;
                    var4_4 = this.x;
                    var2_5 = 1;
                    var3_6 = 1;
                    if (var4_4 == 0) break block13;
                    if (var4_4 == 1) break block14;
                    if (var4_4 != 2) break block15;
                    var13_7 /* !! */  = this.w;
                    var9_8 /* !! */  = this.v;
                    var8_9 /* !! */  = this.u;
                    var7_10 /* !! */  = this.t;
                    var10_11 /* !! */  = this.s;
                    var12_12 = this.y;
                    c6.w(var1_1 /* !! */ );
                    var11_13 /* !! */  = this;
                    var1_1 /* !! */  = var13_7 /* !! */ ;
                    ** GOTO lbl110
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            var11_13 /* !! */  = this.w;
            var10_11 /* !! */  = this.v;
            var13_7 /* !! */  = this.u;
            var7_10 /* !! */  = this.t;
            var8_9 /* !! */  = this.s;
            var12_12 = this.y;
            c6.w(var1_1 /* !! */ );
            var9_8 /* !! */  = this;
            var1_1 /* !! */  = var13_7 /* !! */ ;
            ** GOTO lbl58
        }
        c6.w((Object)var1_1 /* !! */ );
        var12_12 = this.y;
        var9_8 /* !! */  = new ArrayList<E>();
        var7_10 /* !! */  = new ArrayList<E>();
        var8_9 /* !! */  = new ArrayList<E>();
        var10_11 /* !! */  = new LinkedHashSet<E>();
        var1_1 /* !! */  = new LinkedHashSet<E>();
        var11_13 /* !! */  = this;
        var2_5 = var3_6;
        while (true) {
            b2.p((b2)var11_13 /* !! */ .z);
            var13_7 /* !! */  = var11_13 /* !! */ .z;
            var11_13 /* !! */ .y = var12_12;
            var11_13 /* !! */ .s = var9_8 /* !! */ ;
            var11_13 /* !! */ .t = var7_10 /* !! */ ;
            var11_13 /* !! */ .u = (List)var8_9 /* !! */ ;
            var11_13 /* !! */ .v = var10_11 /* !! */ ;
            var11_13 /* !! */ .w = var1_1 /* !! */ ;
            var11_13 /* !! */ .x = var2_5;
            if (b2.n(var13_7 /* !! */ , (a2)var11_13 /* !! */ ) == var15_3) {
                return var15_3;
            }
            var13_7 /* !! */  = var1_1 /* !! */ ;
            var1_1 /* !! */  = var8_9 /* !! */ ;
            var8_9 /* !! */  = var9_8 /* !! */ ;
            var9_8 /* !! */  = var11_13 /* !! */ ;
            var11_13 /* !! */  = var13_7 /* !! */ ;
lbl58:
            // 2 sources

            var14_16 /* !! */  = var9_8 /* !! */ .z;
            var13_7 /* !! */  = var14_16 /* !! */ .b;
            synchronized (var13_7 /* !! */ ) {
                block12: {
                    block11: {
                        block10: {
                            try {
                                var6_15 = var14_16 /* !! */ .g.isEmpty();
                                var5_14 = 0;
                                if (var6_15 ^ var2_5) break block10;
                            }
                            catch (Throwable var1_2) {
                                break;
                            }
                            if (var14_16 /* !! */ .a.d()) break block10;
                            var3_6 = 0;
                            break block11;
                        }
                        var3_6 = 1;
                    }
                    var4_4 = var5_14;
                    if (var3_6 != 0) break block12;
                    b2.r((b2)var14_16 /* !! */ );
                    var4_4 = var5_14;
                    if ((var14_16 /* !! */ .g.isEmpty() ^ var2_5) != 0) break block12;
                    var6_15 = var14_16 /* !! */ .a.d();
                    var4_4 = var6_15 ? var5_14 : 1;
                }
                ** if (var4_4 == 0) goto lbl92
            }
lbl-1000:
            // 1 sources

            {
                var13_7 /* !! */  = var11_13 /* !! */ ;
                var11_13 /* !! */  = var9_8 /* !! */ ;
                var9_8 /* !! */  = var8_9 /* !! */ ;
                var8_9 /* !! */  = var1_1 /* !! */ ;
                var1_1 /* !! */  = var13_7 /* !! */ ;
                continue;
            }
lbl92:
            // 1 sources

            var14_16 /* !! */  = var9_8 /* !! */ .z;
            var13_7 /* !! */  = var10_11 /* !! */ ;
            var14_16 /* !! */  = new m((Object)var14_16 /* !! */ , var8_9 /* !! */ , var7_10 /* !! */ , var10_11 /* !! */ , var1_1 /* !! */ , (Object)var11_13 /* !! */ , 1);
            var9_8 /* !! */ .y = var12_12;
            var9_8 /* !! */ .s = (List)var8_9 /* !! */ ;
            var9_8 /* !! */ .t = var7_10 /* !! */ ;
            var9_8 /* !! */ .u = (List)var1_1 /* !! */ ;
            var9_8 /* !! */ .v = var13_7 /* !! */ ;
            var9_8 /* !! */ .w = var10_11 /* !! */  = var11_13 /* !! */ ;
            var9_8 /* !! */ .x = 2;
            if (var12_12.G((c)var14_16 /* !! */ , var9_8 /* !! */ ) == var15_3) {
                return var15_3;
            }
            var14_16 /* !! */  = var1_1 /* !! */ ;
            var11_13 /* !! */  = var9_8 /* !! */ ;
            var1_1 /* !! */  = var10_11 /* !! */ ;
            var10_11 /* !! */  = var8_9 /* !! */ ;
            var8_9 /* !! */  = var14_16 /* !! */ ;
            var9_8 /* !! */  = var13_7 /* !! */ ;
lbl110:
            // 2 sources

            b2.o((b2)var11_13 /* !! */ .z);
            var13_7 /* !! */  = var10_11 /* !! */ ;
            var2_5 = 1;
            var10_11 /* !! */  = var9_8 /* !! */ ;
            var9_8 /* !! */  = var13_7 /* !! */ ;
        }
        {
            throw var1_2;
        }
    }
}
