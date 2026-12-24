/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a2.a
 *  androidx.compose.ui.focus.FocusChangedElement
 *  androidx.compose.ui.focus.FocusPropertiesElement
 *  androidx.compose.ui.focus.FocusRequesterElement
 *  androidx.compose.ui.layout.a
 *  d0.h
 *  e1.f
 *  e1.l
 *  g1.c1
 *  g1.n
 *  i7.c
 *  n0.n
 *  n0.o
 *  o7.c
 *  p.d0
 *  q0.b
 *  q0.c
 *  q0.f
 *  q0.m
 *  q0.p
 *  q0.q
 *  q0.r
 *  r.x0
 *  r0.d
 *  v4.d
 */
package androidx.compose.ui.focus;

import androidx.compose.ui.focus.FocusChangedElement;
import androidx.compose.ui.focus.FocusPropertiesElement;
import androidx.compose.ui.focus.FocusRequesterElement;
import d0.h;
import g1.c1;
import java.util.Arrays;
import n0.n;
import n0.o;
import p.d0;
import q0.b;
import q0.c;
import q0.f;
import q0.l;
import q0.m;
import q0.p;
import q0.q;
import q0.r;
import r.j0;
import r.x0;
import v4.d;

public abstract class a {
    /*
     * Enabled aggressive block sorting
     */
    public static final boolean A(q q2, q q3, int n2, i7.c c2) {
        T[] TArray;
        block19: {
            int n3;
            int n4;
            T[] TArray2;
            block20: {
                int n5;
                if (q2.C != p.t) throw new IllegalStateException("This function should only be used within a parent that has focus.".toString());
                TArray = new q[16];
                TArray2 = q2.s;
                if (!TArray2.B) throw new IllegalStateException("Check failed.".toString());
                n n6 = new n[16];
                Object object = new Object();
                ((h)object).s = n6;
                ((h)object).u = 0;
                n6 = TArray2.w;
                if (n6 == null) {
                    g1.h.b((h)object, (n)TArray2);
                } else {
                    object.b((Object)n6);
                }
                n4 = 0;
                block0: while (true) {
                    if (object.k()) {
                        n6 = (n)object.m(((h)object).u - 1);
                        TArray2 = n6;
                        if ((n6.u & 0x400) == 0) {
                            g1.h.b((h)object, n6);
                            continue;
                        }
                    } else {
                        TArray2 = r.a;
                        d.m((Object)TArray, (String)"<this>");
                        Arrays.sort(TArray, 0, n4, TArray2);
                        if (b.a((int)n2, (int)1)) {
                            n5 = new o7.c((int)0, (int)(n4 - 1), (int)1).t;
                            if (n5 >= 0) {
                                break;
                            }
                            break block19;
                        }
                        if (!b.a((int)n2, (int)2)) throw new IllegalStateException("This function should only be used for 1-D focus search".toString());
                        n4 = new o7.c((int)0, (int)(n4 - 1), (int)1).t;
                        if (n4 < 0) break block19;
                        break block20;
                    }
                    while (true) {
                        if (TArray2 == null) continue block0;
                        if ((TArray2.t & 0x400) != 0) {
                            if (!(TArray2 instanceof q)) continue block0;
                            n6 = (q)TArray2;
                            n3 = n4 + 1;
                            TArray2 = TArray;
                            if (TArray.length < n3) {
                                TArray2 = Arrays.copyOf(TArray, Math.max(n3, TArray.length * 2));
                                d.l(TArray2, (String)"copyOf(this, newSize)");
                            }
                            TArray2[n4] = n6;
                            n4 = n3;
                            TArray = TArray2;
                            continue block0;
                        }
                        TArray2 = TArray2.w;
                    }
                    break;
                }
                n3 = 0;
                n4 = 0;
                while (true) {
                    if (n3 != 0 && a.t((q)(TArray2 = TArray[n4])) && a.l((q)TArray2, c2)) {
                        return true;
                    }
                    if (d.c((Object)TArray[n4], (Object)q3)) {
                        n3 = 1;
                    }
                    if (n4 != n5) {
                        ++n4;
                        continue;
                    }
                    break block19;
                    break;
                }
            }
            n3 = 0;
            while (true) {
                if (n3 != 0 && a.t((q)(TArray2 = TArray[n4])) && a.a((q)TArray2, c2)) {
                    return true;
                }
                if (d.c((Object)TArray[n4], (Object)q3)) {
                    n3 = 1;
                }
                if (n4 == 0) break;
                --n4;
            }
        }
        if (b.a((int)n2, (int)1)) return false;
        if (!q2.n().a) return false;
        TArray = g1.h.n((g1.n)q2, 1024);
        q3 = TArray;
        if (!(TArray instanceof q)) {
            q3 = null;
        }
        if (q3 != null) return (Boolean)c2.invoke((Object)q2);
        return false;
    }

    /*
     * Unable to fully structure code
     */
    public static final boolean B(q var0, q var1_1, int var2_2, i7.c var3_3) {
        var5_4 = new q[16];
        var6_5 = new Object();
        var6_5.s = var5_4;
        var4_6 = false;
        var6_5.u = 0;
        var5_4 = var0.s;
        if (var5_4.B) {
            var0 = new n[16];
            var7_7 = new Object();
            var7_7.s = var0;
            var7_7.u = 0;
            var0 = var5_4.w;
            if (var0 == null) {
                while (true) {
                    g1.h.b((h)var7_7, var5_4);
                    break;
                }
            } else {
                var7_7.b(var0);
            }
            block1: while (var7_7.k()) {
                var5_4 = (n)var7_7.m(var7_7.u - 1);
                var0 = var5_4;
                if ((var5_4.u & 1024) == 0) ** continue;
                while (var0 != null) {
                    if ((var0.t & 1024) != 0) {
                        if (!(var0 instanceof q)) continue block1;
                        var6_5.b((Object)((q)var0));
                        continue block1;
                    }
                    var0 = var0.w;
                }
            }
            while (var6_5.k()) {
                var5_4 = a.g((h)var6_5, a.j(var1_1), var2_2);
                if (var5_4 == null) {
                    return false;
                }
                if (var5_4.n().a) {
                    return (Boolean)var3_3.invoke((Object)var5_4);
                }
                var0 = var5_4.n().j.invoke((Object)new b(var2_2));
                if (d.c((Object)((l)var0), (Object)l.b)) {
                    var0 = null;
                }
                var0 = (l)var0;
                if (var0 != null) {
                    if (!d.c((Object)var0, (Object)l.c)) {
                        var4_6 = var0.a(var3_3);
                    }
                    return var4_6;
                }
                if (a.n((q)var5_4, var1_1, var2_2, var3_3)) {
                    return true;
                }
                var6_5.l((Object)var5_4);
            }
            return false;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static final Boolean C(q object, int n2, d0 d02) {
        boolean bl;
        void var1_7;
        void var2_8;
        int n3 = object.C.ordinal();
        if (n3 != 0) {
            if (n3 != 1) {
                if (n3 != 2) {
                    void var0_3;
                    if (n3 != 3) throw new RuntimeException();
                    if (object.n().a) {
                        Boolean bl2 = (Boolean)var2_8.invoke(object);
                        return var0_3;
                    } else {
                        Boolean bl3 = Boolean.FALSE;
                    }
                    return var0_3;
                }
            } else {
                q q2 = a.o(object);
                if (q2 == null) throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                n3 = q2.C.ordinal();
                Object object2 = q2;
                if (n3 != 0) {
                    if (n3 != 1) {
                        object2 = q2;
                        if (n3 != 2) {
                            if (n3 == 3) throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                            throw new RuntimeException();
                        }
                    } else {
                        object2 = a.C(q2, (int)var1_7, (d0)var2_8);
                        if (!d.c((Object)object2, (Object)Boolean.FALSE)) {
                            return object2;
                        }
                        object2 = q2.n().k.invoke((Object)new b((int)var1_7));
                        bl = d.c((Object)((l)object2), (Object)l.b);
                        Object var7_13 = null;
                        if (bl) {
                            object2 = null;
                        }
                        object2 = (l)object2;
                        if (object2 != null) {
                            void var0_6;
                            if (d.c((Object)object2, (Object)l.c)) {
                                Object var0_4 = var7_13;
                                return var0_6;
                            } else {
                                Boolean bl4 = ((l)object2).a((i7.c)var2_8);
                            }
                            return var0_6;
                        }
                        if (q2.C != p.t) throw new IllegalStateException("Check failed.".toString());
                        object2 = a.f(q2);
                        if (object2 == null) throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                    }
                }
                bl = a.n(object, (q)object2, (int)var1_7, (i7.c)var2_8);
                return bl;
            }
        }
        bl = a.h(object, (int)var1_7, (i7.c)var2_8);
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static final boolean a(q q2, i7.c c2) {
        boolean bl;
        int n2 = q2.C.ordinal();
        if (n2 == 0) return a.v(q2, c2);
        boolean bl2 = false;
        if (n2 != 1) {
            if (n2 == 2) return a.v(q2, c2);
            if (n2 != 3) throw new RuntimeException();
            if (a.v(q2, c2)) return true;
            bl = bl2;
            if (!q2.n().a) return bl;
            bl = bl2;
            if ((Boolean)c2.invoke((Object)q2) == false) return bl;
            return true;
        }
        q q3 = a.o(q2);
        if (q3 == null) throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
        n2 = q3.C.ordinal();
        if (n2 == 0) return a.m(q2, q3, 2, c2);
        if (n2 != 1) {
            if (n2 == 2) return a.m(q2, q3, 2, c2);
            if (n2 == 3) throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
            throw new RuntimeException();
        }
        if (a.a(q3, c2)) return true;
        if (a.m(q2, q3, 2, c2)) return true;
        bl = bl2;
        if (!q3.n().a) return bl;
        bl = bl2;
        if ((Boolean)c2.invoke((Object)q3) == false) return bl;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static final boolean b(r0.d d2, r0.d d3, r0.d d4, int n2) {
        float f2;
        if (a.c(n2, d4, d2)) return false;
        if (!a.c(n2, d3, d2)) return false;
        boolean bl = b.a((int)n2, (int)3);
        float f3 = d4.b;
        float f4 = d4.d;
        float f5 = d4.a;
        float f6 = d4.c;
        float f7 = d2.d;
        float f8 = d2.b;
        float f9 = d2.c;
        float f10 = d2.a;
        if (bl) {
            if (!(f10 >= f6)) return true;
        } else if (b.a((int)n2, (int)4)) {
            if (!(f9 <= f5)) return true;
        } else if (b.a((int)n2, (int)5)) {
            if (!(f8 >= f4)) return true;
        } else {
            if (!b.a((int)n2, (int)6)) throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            if (!(f7 <= f3)) return true;
        }
        if (b.a((int)n2, (int)3)) return true;
        if (b.a((int)n2, (int)4)) return true;
        if (b.a((int)n2, (int)3)) {
            f2 = f10 - d3.c;
        } else if (b.a((int)n2, (int)4)) {
            f2 = d3.a - f9;
        } else if (b.a((int)n2, (int)5)) {
            f2 = f8 - d3.d;
        } else {
            if (!b.a((int)n2, (int)6)) throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            f2 = d3.b - f7;
        }
        float f11 = Math.max(0.0f, f2);
        if (b.a((int)n2, (int)3)) {
            f2 = f10 - f5;
        } else if (b.a((int)n2, (int)4)) {
            f2 = f6 - f9;
        } else if (b.a((int)n2, (int)5)) {
            f2 = f8 - f3;
        } else {
            if (!b.a((int)n2, (int)6)) throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            f2 = f4 - f7;
        }
        if (!(f11 < Math.max(1.0f, f2))) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static final boolean c(int n2, r0.d d2, r0.d d3) {
        boolean bl = b.a((int)n2, (int)3);
        boolean bl2 = false;
        if (bl || b.a((int)n2, (int)4)) {
            bl = bl2;
            if (!(d2.d > d3.b)) return bl;
            bl = bl2;
            if (!(d2.b < d3.d)) return bl;
            return true;
        }
        if (!b.a((int)n2, (int)5)) {
            if (!b.a((int)n2, (int)6)) throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
        }
        bl = bl2;
        if (!(d2.c > d3.a)) return bl;
        bl = bl2;
        if (!(d2.a < d3.c)) return bl;
        return true;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static final boolean d(q q2, boolean bl, boolean bl2) {
        d.m((Object)q2, (String)"<this>");
        int n2 = q2.C.ordinal();
        p p2 = p.v;
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 == 2) {
                    boolean bl3 = bl;
                    if (!bl) return bl3;
                    q2.C = p2;
                    bl3 = bl;
                    if (!bl2) return bl3;
                    a.x(q2);
                    return bl;
                }
                if (n2 != 3) throw new RuntimeException();
                return true;
            }
            q q3 = a.o(q2);
            if (q3 != null && !a.d(q3, bl, bl2)) {
                return false;
            }
            q2.C = p2;
            if (!bl2) return true;
        } else {
            q2.C = p2;
            if (!bl2) return true;
        }
        a.x(q2);
        return true;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static final void e(g1.n var0, h var1_1) {
        block10: {
            var6_2 /* !! */  = ((n)var0).s;
            if (!var6_2 /* !! */ .B) break block10;
            var0 = new n[16];
            var7_3 = new Object();
            var7_3.s = var0;
            var7_3.u = 0;
            var0 = var6_2 /* !! */ .w;
            if (var0 == null) lbl-1000:
            // 3 sources

            {
                while (true) {
                    g1.h.b((h)var7_3, var6_2 /* !! */ );
                    break;
                }
            } else {
                var7_3.b((Object)var0);
            }
            block1: while (var7_3.k()) {
                var0 = (n)var7_3.m(var7_3.u - 1);
                var6_2 /* !! */  = var0;
                if ((var0.u & 1024) == 0) ** GOTO lbl-1000
                var5_7 = var0;
                while (true) {
                    var6_2 /* !! */  = var0;
                    if (var5_7 != null) ** break;
                    ** continue;
                    if ((var5_7.t & 1024) != 0 && var5_7 instanceof q) {
                        var6_2 /* !! */  = (q)var5_7;
                        if (!var6_2 /* !! */ .B) continue block1;
                        if (var6_2 /* !! */ .n().a) {
                            var1_1.b((Object)var6_2 /* !! */ );
                            continue block1;
                        }
                        var6_2 /* !! */  = var6_2 /* !! */ .n().j.invoke((Object)new b(7));
                        if (d.c((Object)((l)var6_2 /* !! */ ), (Object)l.b)) {
                            var6_2 /* !! */  = null;
                        }
                        var6_2 /* !! */  = (l)var6_2 /* !! */ ;
                        if (var6_2 /* !! */  != null) {
                            if (d.c((Object)var6_2 /* !! */ , (Object)l.c)) continue block1;
                            var0 = var6_2 /* !! */ .a;
                            var4_6 = var0.u;
                            if (var4_6 <= 0) continue block1;
                            var0 = var0.s;
                            var2_4 = 0;
                            do {
                                a.e((g1.n)((m)var0[var2_4]), var1_1);
                                var2_4 = var3_5 = var2_4 + 1;
                            } while (var3_5 < var4_6);
                            continue block1;
                        }
                    }
                    var5_7 = var5_7.w;
                }
            }
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    /*
     * Unable to fully structure code
     */
    public static final q f(q var0) {
        d.m((Object)var0, (String)"<this>");
        var1_1 = var0.C.ordinal();
        if (var1_1 != 0) {
            if (var1_1 != 1) {
                if (var1_1 != 2) {
                    if (var1_1 == 3) {
                        return null;
                    }
                    throw new RuntimeException();
                }
            } else {
                var2_2 = var0.s;
                if (var2_2.B) {
                    var0 = new n[16];
                    var3_3 = new Object();
                    var3_3.s = var0;
                    var3_3.u = 0;
                    var0 = var2_2.w;
                    if (var0 == null) {
                        while (true) {
                            g1.h.b((h)var3_3, var2_2);
                            break;
                        }
                    } else {
                        var3_3.b((Object)var0);
                    }
                    block1: while (var3_3.k()) {
                        var0 = var2_2 = (n)var3_3.m(var3_3.u - 1);
                        if ((var2_2.u & 1024) == 0) ** continue;
                        while (var0 != null) {
                            if ((var0.t & 1024) != 0) {
                                if (!(var0 instanceof q) || (var0 = a.f((q)var0)) == null) continue block1;
                                return var0;
                            }
                            var0 = var0.w;
                        }
                    }
                    return null;
                }
                throw new IllegalStateException("Check failed.".toString());
            }
        }
        return var0;
    }

    /*
     * Unable to fully structure code
     */
    public static final q g(h var0, r0.d var1_1, int var2_2) {
        block13: {
            block14: {
                block12: {
                    if (b.a((int)var2_2, (int)3)) {
                        var3_3 = var1_1.c() + (float)true;
lbl3:
                        // 2 sources

                        while (true) {
                            var7_4 = var1_1.e(var3_3, 0.0f);
                            break block12;
                            break;
                        }
                    }
                    if (b.a((int)var2_2, (int)4)) {
                        var3_3 = -(var1_1.c() + (float)true);
                        ** continue;
                    }
                    if (b.a((int)var2_2, (int)5)) {
                        var3_3 = var1_1.b() + (float)true;
lbl11:
                        // 2 sources

                        while (true) {
                            var7_4 = var1_1.e(0.0f, var3_3);
                            break block12;
                            break;
                        }
                    }
                    if (b.a((int)var2_2, (int)6)) {
                        var3_3 = -(var1_1.b() + (float)true);
                        ** continue;
                    }
                    break block13;
                }
                var6_5 = var0.u;
                var8_6 = null;
                var9_7 = null;
                if (var6_5 <= 0) break block14;
                var12_8 = var0.s;
                var4_9 = 0;
                var8_6 = var9_7;
                var9_7 = var7_4;
                do {
                    block15: {
                        block17: {
                            block18: {
                                block16: {
                                    var11_12 = (q)var12_8[var4_9];
                                    var7_4 = var9_7;
                                    var0 = var8_6;
                                    if (!a.t(var11_12)) break block15;
                                    var10_11 = a.j(var11_12);
                                    if (a.r(var2_2, var10_11, var1_1)) break block16;
                                    var7_4 = var9_7;
                                    var0 = var8_6;
                                    break block15;
                                }
                                if (!a.r(var2_2, var9_7, var1_1) || a.b(var1_1, var10_11, var9_7, var2_2)) break block17;
                                if (!a.b(var1_1, var9_7, var10_11, var2_2)) break block18;
                                var7_4 = var9_7;
                                var0 = var8_6;
                                break block15;
                            }
                            var7_4 = var9_7;
                            var0 = var8_6;
                            if (a.s(var2_2, var1_1, var10_11) >= a.s(var2_2, var1_1, var9_7)) break block15;
                        }
                        var0 = var11_12;
                        var7_4 = var10_11;
                    }
                    var5_10 = var4_9 + 1;
                    var9_7 = var7_4;
                    var8_6 = var0;
                    var4_9 = var5_10;
                } while (var5_10 < var6_5);
                var8_6 = var0;
            }
            return var8_6;
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
    }

    public static final boolean h(q object, int n2, i7.c c2) {
        block11: {
            int n3;
            boolean bl;
            boolean bl2;
            Object object2;
            block10: {
                block9: {
                    d.m((Object)object, (String)"$this$findChildCorrespondingToFocusEnter");
                    object2 = object.n().j.invoke((Object)new b(n2));
                    bl2 = d.c((Object)((l)object2), (Object)l.b);
                    Object var10_5 = null;
                    if (bl2) {
                        object2 = null;
                    }
                    object2 = (l)object2;
                    bl2 = false;
                    bl = false;
                    boolean bl3 = false;
                    if (object2 != null) {
                        bl2 = d.c((Object)object2, (Object)l.c) ? bl3 : ((l)object2).a(c2);
                        return bl2;
                    }
                    q[] qArray = new q[16];
                    object2 = new Object();
                    ((h)object2).s = qArray;
                    ((h)object2).u = 0;
                    a.e((g1.n)object, (h)object2);
                    if (((h)object2).u <= 1) {
                        object = object2.j() ? var10_5 : ((h)object2).s[0];
                        if (object != null) {
                            bl2 = (Boolean)c2.invoke(object);
                        }
                        return bl2;
                    }
                    n3 = n2;
                    if (b.a((int)n2, (int)7)) {
                        n3 = 4;
                    }
                    if (!b.a((int)n3, (int)4) && !b.a((int)n3, (int)6)) break block9;
                    object = a.j(object);
                    float f2 = object.b;
                    float f3 = object.a;
                    object = new r0.d(f3, f2, f3, f2);
                    break block10;
                }
                if (!b.a((int)n3, (int)3) && !b.a((int)n3, (int)5)) break block11;
                object = a.j(object);
                float f4 = object.d;
                float f5 = object.c;
                object = new r0.d(f5, f4, f5, f4);
            }
            object = a.g((h)object2, (r0.d)object, n3);
            bl2 = bl;
            if (object != null) {
                bl2 = (Boolean)c2.invoke(object);
            }
            return bl2;
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
    }

    public static final o i(o o2, i7.c c2) {
        d.m((Object)o2, (String)"<this>");
        return o2.c((o)new FocusPropertiesElement(c2));
    }

    public static final r0.d j(q q2) {
        block3: {
            block2: {
                d.m((Object)q2, (String)"<this>");
                q2 = q2.y;
                if (q2 == null) break block2;
                r0.d d2 = ((c1)androidx.compose.ui.layout.a.e((c1)q2)).w((e1.l)q2, false);
                q2 = d2;
                if (d2 != null) break block3;
            }
            q2 = r0.d.e;
        }
        return q2;
    }

    public static final o k(o o2, l l2) {
        d.m((Object)o2, (String)"<this>");
        d.m((Object)l2, (String)"focusRequester");
        return o2.c((o)new FocusRequesterElement(l2));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static final boolean l(q q2, i7.c c2) {
        int n2 = q2.C.ordinal();
        if (n2 == 0) return a.w(q2, c2);
        boolean bl = true;
        if (n2 != 1) {
            if (n2 == 2) return a.w(q2, c2);
            if (n2 != 3) throw new RuntimeException();
            if (!q2.n().a) return a.w(q2, c2);
            return (Boolean)c2.invoke((Object)q2);
        }
        q q3 = a.o(q2);
        if (q3 == null) throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
        boolean bl2 = bl;
        if (a.l(q3, c2)) return bl2;
        if (!a.m(q2, q3, 1, c2)) return false;
        return bl;
    }

    public static final boolean m(q q2, q q3, int n2, i7.c c2) {
        if (a.A(q2, q3, n2, c2)) {
            return true;
        }
        a2.a.v((Object)q2.g(e1.f.a));
        return false;
    }

    public static final boolean n(q q2, q q3, int n2, i7.c c2) {
        if (a.B(q2, q3, n2, c2)) {
            return true;
        }
        a2.a.v((Object)q2.g(e1.f.a));
        return false;
    }

    /*
     * Unable to fully structure code
     */
    public static final q o(q var0) {
        d.m((Object)var0, (String)"<this>");
        var0 = var0.s;
        var2_1 = var0.B;
        if (!var2_1) {
            return null;
        }
        if (var2_1) {
            var3_2 = new n[16];
            var4_3 = new Object();
            var4_3.s = var3_2;
            var4_3.u = 0;
            var3_2 = var0.w;
            if (var3_2 == null) {
                while (true) {
                    g1.h.b((h)var4_3, (n)var0);
                    break;
                }
            } else {
                var4_3.b((Object)var3_2);
            }
            block1: while (var4_3.k()) {
                var0 = (n)var4_3.m(var4_3.u - 1);
                var3_2 = var0;
                if ((var0.u & 1024) == 0) ** continue;
                while (var3_2 != null) {
                    if ((var3_2.t & 1024) != 0) {
                        if (!(var3_2 instanceof q)) continue block1;
                        var0 = (q)var3_2;
                        var1_4 = var0.C.ordinal();
                        if (var1_4 != 0 && var1_4 != 1 && var1_4 != 2) continue block1;
                        return var0;
                    }
                    var3_2 = var3_2.w;
                }
            }
            return null;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    /*
     * Unable to fully structure code
     */
    public static final p p(c var0) {
        d.m((Object)var0, (String)"<this>");
        var0 = ((n)var0).s;
        if (var0.B) {
            var2_1 = new n[16];
            var3_2 = new Object();
            var3_2.s = var2_1;
            var3_2.u = 0;
            var2_1 = var0.w;
            if (var2_1 == null) {
                while (true) {
                    g1.h.b((h)var3_2, (n)var0);
                    break;
                }
            } else {
                var3_2.b((Object)var2_1);
            }
            block1: while (var3_2.k()) {
                var0 = (n)var3_2.m(var3_2.u - 1);
                var2_1 = var0;
                if ((var0.u & 1024) == 0) ** continue;
                while (var2_1 != null) {
                    if ((var2_1.t & 1024) != 0) {
                        if (!(var2_1 instanceof q) || (var1_3 = (var0 = ((q)var2_1).C).ordinal()) != 0 && var1_3 != 1 && var1_3 != 2) continue block1;
                        return var0;
                    }
                    var2_1 = var2_1.w;
                }
            }
            return p.v;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public static final void q(q q2) {
        g1.h.o((n)q2, new j0(6, q2));
        int n2 = q2.C.ordinal();
        if (n2 == 1 || n2 == 3) {
            q2.C = p.s;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static final boolean r(int n2, r0.d d2, r0.d d3) {
        boolean bl = b.a((int)n2, (int)3);
        float f2 = d2.a;
        float f3 = d2.c;
        float f4 = d3.a;
        float f5 = d3.c;
        boolean bl2 = false;
        if (bl) {
            if (!(f5 > f3)) {
                bl = bl2;
                if (!(f4 >= f3)) return bl;
            }
            bl = bl2;
            if (!(f4 > f2)) return bl;
            return true;
        }
        if (b.a((int)n2, (int)4)) {
            if (!(f4 < f2)) {
                bl = bl2;
                if (!(f5 <= f2)) return bl;
            }
            bl = bl2;
            if (!(f5 < f3)) return bl;
            return true;
        }
        bl = b.a((int)n2, (int)5);
        f5 = d2.b;
        f2 = d2.d;
        f3 = d3.b;
        f4 = d3.d;
        if (bl) {
            if (!(f4 > f2)) {
                bl = bl2;
                if (!(f3 >= f2)) return bl;
            }
            bl = bl2;
            if (!(f3 > f5)) return bl;
            return true;
        }
        if (!b.a((int)n2, (int)6)) throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
        if (!(f3 < f5)) {
            bl = bl2;
            if (!(f4 <= f5)) return bl;
        }
        bl = bl2;
        if (!(f4 < f2)) return bl;
        return true;
    }

    public static final long s(int n2, r0.d d2, r0.d d3) {
        block6: {
            block9: {
                long l2;
                float f2;
                float f3;
                block8: {
                    float f4;
                    float f5;
                    block7: {
                        float f6;
                        block3: {
                            block5: {
                                block4: {
                                    block2: {
                                        boolean bl = b.a((int)n2, (int)3);
                                        f6 = d2.b;
                                        f5 = d2.a;
                                        f3 = d3.b;
                                        f4 = d3.a;
                                        if (!bl) break block2;
                                        f2 = f5 - d3.c;
                                        break block3;
                                    }
                                    if (!b.a((int)n2, (int)4)) break block4;
                                    f2 = f4 - d2.c;
                                    break block3;
                                }
                                if (!b.a((int)n2, (int)5)) break block5;
                                f2 = f6 - d3.d;
                                break block3;
                            }
                            if (!b.a((int)n2, (int)6)) break block6;
                            f2 = f3 - d2.d;
                        }
                        l2 = (long)Math.abs(Math.max(0.0f, f2));
                        if (!b.a((int)n2, (int)3) && !b.a((int)n2, (int)4)) break block7;
                        f2 = d2.b();
                        f4 = 2;
                        f2 = f2 / f4 + f6;
                        f3 = d3.b() / f4 + f3;
                        break block8;
                    }
                    if (!b.a((int)n2, (int)5) && !b.a((int)n2, (int)6)) break block9;
                    f2 = d2.c();
                    f3 = 2;
                    f2 = f2 / f3 + f5;
                    f3 = d3.c() / f3 + f4;
                }
                long l3 = (long)Math.abs(f2 - f3);
                return l3 * l3 + (long)13 * l2 * l2;
            }
            throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
    }

    public static final boolean t(q q2) {
        boolean bl;
        block3: {
            block2: {
                d.m((Object)q2, (String)"<this>");
                c1 c12 = q2.y;
                if (c12 == null || (q2 = c12.y) == null) break block2;
                boolean bl2 = q2.K;
                bl = true;
                if (bl2 && c12 != null && q2 != null && q2.u()) break block3;
            }
            bl = false;
        }
        return bl;
    }

    public static final o u(o o2, x0 x02) {
        d.m((Object)o2, (String)"<this>");
        return o2.c((o)new FocusChangedElement(x02));
    }

    /*
     * Enabled aggressive block sorting
     */
    public static final boolean v(q TArray, i7.c c2) {
        int n2;
        T[] TArray2 = new q[16];
        TArray = TArray.s;
        if (!TArray.B) {
            throw new IllegalStateException("Check failed.".toString());
        }
        n n3 = new n[16];
        Object object = new Object();
        ((h)object).s = n3;
        ((h)object).u = 0;
        n3 = TArray.w;
        if (n3 == null) {
            g1.h.b((h)object, (n)TArray);
        } else {
            object.b((Object)n3);
        }
        int n4 = 0;
        TArray = TArray2;
        block0: while (true) {
            if (object.k()) {
                n3 = (n)object.m(((h)object).u - 1);
                TArray2 = n3;
                if ((n3.u & 0x400) == 0) {
                    g1.h.b((h)object, n3);
                    continue;
                }
            } else {
                TArray2 = r.a;
                d.m((Object)TArray, (String)"<this>");
                Arrays.sort(TArray, 0, n4, TArray2);
                if (n4 <= 0) return false;
                --n4;
                break;
            }
            while (true) {
                if (TArray2 == null) continue block0;
                if ((TArray2.t & 0x400) != 0) {
                    if (!(TArray2 instanceof q)) continue block0;
                    n3 = (q)TArray2;
                    n2 = n4 + 1;
                    TArray2 = TArray;
                    if (TArray.length < n2) {
                        TArray2 = Arrays.copyOf(TArray, Math.max(n2, TArray.length * 2));
                        d.l(TArray2, (String)"copyOf(this, newSize)");
                    }
                    TArray2[n4] = n3;
                    n4 = n2;
                    TArray = TArray2;
                    continue block0;
                }
                TArray2 = TArray2.w;
            }
            break;
        }
        do {
            if (a.t((q)(TArray2 = (q)TArray[n4])) && a.a((q)TArray2, c2)) {
                return true;
            }
            n4 = n2 = n4 - 1;
        } while (n2 >= 0);
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static final boolean w(q TArray, i7.c c2) {
        int n2;
        int n3;
        T[] TArray2 = new q[16];
        TArray = TArray.s;
        if (!TArray.B) throw new IllegalStateException("Check failed.".toString());
        n n4 = new n[16];
        Object object = new Object();
        ((h)object).s = n4;
        boolean bl = false;
        ((h)object).u = 0;
        n4 = TArray.w;
        if (n4 == null) {
            g1.h.b((h)object, (n)TArray);
        } else {
            object.b((Object)n4);
        }
        int n5 = 0;
        TArray = TArray2;
        block0: while (true) {
            if (!object.k()) break;
            n4 = (n)object.m(((h)object).u - 1);
            TArray2 = n4;
            if ((n4.u & 0x400) == 0) {
                g1.h.b((h)object, n4);
                continue;
            }
            while (true) {
                if (TArray2 == null) continue block0;
                if ((TArray2.t & 0x400) != 0) {
                    if (!(TArray2 instanceof q)) continue block0;
                    n4 = (q)TArray2;
                    n3 = n5 + 1;
                    TArray2 = TArray;
                    if (TArray.length < n3) {
                        TArray2 = Arrays.copyOf(TArray, Math.max(n3, TArray.length * 2));
                        d.l(TArray2, (String)"copyOf(this, newSize)");
                    }
                    TArray2[n5] = n4;
                    n5 = n3;
                    TArray = TArray2;
                    continue block0;
                }
                TArray2 = TArray2.w;
            }
            break;
        }
        TArray2 = r.a;
        d.m((Object)TArray, (String)"<this>");
        Arrays.sort(TArray, 0, n5, TArray2);
        boolean bl2 = bl;
        if (n5 <= 0) return bl2;
        n3 = 0;
        do {
            if (a.t((q)(TArray2 = (q)TArray[n3])) && a.l((q)TArray2, c2)) {
                return true;
            }
            n3 = n2 = n3 + 1;
        } while (n2 < n5);
        return bl;
    }

    public static final void x(q q2) {
        d.m((Object)q2, (String)"<this>");
        n n2 = q2.s;
        if (n2.B) {
            n n3 = n2.v;
            n2 = g1.h.q((g1.n)q2);
            q2 = n3;
            while (n2 != null) {
                if ((n2.P.e.u & 0x1400) != 0) {
                    while (q2 != null) {
                        int n4 = q2.t;
                        if ((n4 & 0x1400) != 0) {
                            if ((n4 & 0x400) != 0) {
                                return;
                            }
                            if (q2 instanceof c) {
                                n3 = (c)q2;
                                n3.c(a.p((c)n3));
                            } else {
                                throw new IllegalStateException("Check failed.".toString());
                            }
                        }
                        q2 = q2.v;
                    }
                }
                if ((n2 = n2.k()) != null && (q2 = n2.P) != null) {
                    q2 = q2.d;
                    continue;
                }
                q2 = null;
            }
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public static final boolean y(q q2) {
        block11: {
            block12: {
                boolean bl;
                block13: {
                    block14: {
                        block17: {
                            block16: {
                                n n2;
                                boolean bl2;
                                block15: {
                                    n n3;
                                    d.m((Object)q2, (String)"<this>");
                                    if (!q2.s.B) break block11;
                                    if (!q2.n().a) {
                                        return a.h(q2, 7, (i7.c)f.x);
                                    }
                                    int n4 = q2.C.ordinal();
                                    bl = true;
                                    bl2 = true;
                                    if (n4 == 0) break block12;
                                    if (n4 == 1) break block13;
                                    if (n4 == 2) break block12;
                                    if (n4 != 3) break block14;
                                    n2 = n3 = g1.h.n((g1.n)q2, 1024);
                                    if (!(n3 instanceof q)) {
                                        n2 = null;
                                    }
                                    if ((n2 = (q)n2) == null) break block15;
                                    bl = a.z((q)n2, q2);
                                    break block16;
                                }
                                n2 = q2.y;
                                if (n2 == null || (n2 = n2.y) == null || (n2 = n2.z) == null) break block17;
                                if (n2.requestFocus()) {
                                    a.q(q2);
                                    bl = bl2;
                                } else {
                                    bl = false;
                                }
                                if (bl) {
                                    a.x(q2);
                                }
                            }
                            return bl;
                        }
                        throw new IllegalStateException("Owner not initialized.".toString());
                    }
                    throw new RuntimeException();
                }
                q q3 = a.o(q2);
                if (q3 != null && !a.d(q3, false, true)) {
                    bl = false;
                } else {
                    a.q(q2);
                }
                if (bl) {
                    a.x(q2);
                }
                return bl;
            }
            a.x(q2);
            return true;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    /*
     * Enabled aggressive block sorting
     */
    public static final boolean z(q q2, q q3) {
        n n2 = g1.h.n((g1.n)q3, 1024);
        boolean bl = n2 instanceof q;
        c1 c12 = null;
        if (!bl) {
            n2 = null;
        }
        if (!d.c((Object)((q)n2), (Object)q2)) throw new IllegalStateException("Non child node cannot request focus.".toString());
        int n3 = q2.C.ordinal();
        p p2 = p.t;
        bl = true;
        boolean bl2 = true;
        if (n3 == 0) {
            a.q(q3);
            q2.C = p2;
            a.x(q3);
            a.x(q2);
            return bl;
        }
        if (n3 != 1) {
            if (n3 == 2) return false;
            if (n3 != 3) throw new RuntimeException();
            n2 = g1.h.n((g1.n)q2, 1024);
            if (!(n2 instanceof q)) {
                n2 = c12;
            }
            if ((n2 = (q)n2) == null) {
                c12 = q2.y;
                if (c12 == null) throw new IllegalStateException("Owner not initialized.".toString());
                c12 = c12.y;
                if (c12 == null) throw new IllegalStateException("Owner not initialized.".toString());
                c12 = c12.z;
                if (c12 == null) throw new IllegalStateException("Owner not initialized.".toString());
                if (c12.requestFocus()) {
                    q2.C = p.s;
                    a.x(q2);
                    return a.z(q2, q3);
                }
            }
            if (n2 == null) return false;
            if (!a.z((q)n2, q2)) return false;
            bl = a.z(q2, q3);
            if (q2.C != p2) throw new IllegalStateException("Check failed.".toString());
            return bl;
        }
        if (a.o(q2) == null) throw new IllegalStateException("Required value was null.".toString());
        if ((q2 = a.o(q2)) != null && !a.d(q2, false, true)) {
            bl2 = false;
        } else {
            a.q(q3);
        }
        bl = bl2;
        if (!bl2) return bl;
        a.x(q3);
        return bl2;
    }
}
