/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a2.a
 *  android.content.Context
 *  android.graphics.drawable.Drawable
 *  android.view.KeyEvent
 *  android.view.View
 *  android.view.inputmethod.EditorInfo
 *  android.view.inputmethod.InputConnection
 *  androidx.compose.material3.a
 *  androidx.compose.material3.b
 *  androidx.compose.material3.g
 *  androidx.compose.material3.v
 *  androidx.compose.material3.z
 *  androidx.compose.ui.layout.a
 *  androidx.compose.ui.platform.f1
 *  androidx.compose.ui.platform.h2
 *  androidx.compose.ui.platform.o0
 *  b0.e
 *  b1.c0
 *  b1.i
 *  b1.j
 *  b1.p
 *  b1.q
 *  c0.e
 *  c0.e0
 *  c0.g2
 *  c0.j1
 *  c0.l
 *  c0.m
 *  c0.m1
 *  c0.n2
 *  c0.o2
 *  c0.s1
 *  c0.s2
 *  c0.u1
 *  c0.v2
 *  c1.c
 *  c7.e
 *  d7.a
 *  e7.a
 *  e7.c
 *  g1.j
 *  g1.k
 *  g1.l
 *  g1.m
 *  i7.a
 *  i7.c
 *  i7.e
 *  i7.f
 *  i8.d
 *  j.u2
 *  j0.b
 *  j7.i
 *  j7.r
 *  l0.a0
 *  n0.a
 *  n0.d
 *  n0.j
 *  n0.k
 *  n0.l
 *  n0.o
 *  o7.c
 *  p.j
 *  p.n
 *  p.o
 *  p.p
 *  p.s
 *  q.c1
 *  q.e0
 *  q.f1
 *  q.z
 *  q4.a
 *  r.j
 *  r.s
 *  r.y1
 *  r0.a
 *  r0.c
 *  r0.e
 *  s.b0
 *  s.c0
 *  s.d0
 *  s.l0
 *  s.m0
 *  s.n
 *  s.o
 *  s.q
 *  s.r0
 *  s.s0
 *  s.t
 *  s0.d0
 *  s0.r
 *  s5.e
 *  u.i
 *  u.m0
 *  u.o
 *  u7.g
 *  v.a
 *  v4.d
 *  w1.b
 *  w1.d
 *  w1.i
 *  w4.c6
 *  y6.e
 *  y6.l
 *  z6.k
 *  z6.m
 */
package j7;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.material3.g;
import androidx.compose.material3.v;
import androidx.compose.material3.z;
import androidx.compose.ui.platform.f1;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.platform.o0;
import b1.p;
import b1.q;
import c0.d0;
import c0.e;
import c0.g2;
import c0.j1;
import c0.l;
import c0.m1;
import c0.n2;
import c0.o2;
import c0.s1;
import c0.s2;
import c0.u1;
import c0.v2;
import e7.c;
import i7.f;
import j.u2;
import j7.i;
import j7.r;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import l0.a0;
import n0.o;
import p.n;
import q.c1;
import q.e0;
import q4.a;
import r.j;
import r.s;
import r.y1;
import s.b0;
import s.c0;
import s.h0;
import s.l0;
import s.r0;
import s.s0;
import s.t;
import s.w;
import s.w2;
import u.m0;
import w1.b;
import w1.d;
import w4.c6;
import z6.k;
import z6.m;

public abstract class h {
    public static final Object[] a = new Object[0];

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static final void a(o var0, s0.d0 var1_1, androidx.compose.material3.a var2_2, androidx.compose.material3.b var3_3, s var4_4, f var5_5, c0.m var6_6, int var7_7, int var8_8) {
        block28: {
            block29: {
                v4.d.m((Object)var5_5, (String)"content");
                var22_9 = (d0)var6_6 /* !! */ ;
                var22_9.V(1179621553);
                var13_10 = var8_8 & 1;
                if (var13_10 != 0) {
                    var11_11 = var7_7 | 6;
                } else if ((var7_7 & 14) == 0) {
                    var11_11 = var22_9.e(var0) != false ? 4 : 2;
                    var11_11 |= var7_7;
                } else {
                    var11_11 = var7_7;
                }
                if ((var7_7 & 112) == 0) {
                    var12_12 = (var8_8 & 2) == 0 && var22_9.e(var1_1) != false ? 32 : 16;
                    var11_11 |= var12_12;
                }
                if ((var7_7 & 896) == 0) {
                    var12_12 = (var8_8 & 4) == 0 && var22_9.e(var2_2) != false ? 256 : 128;
                    var11_11 |= var12_12;
                }
                if ((var7_7 & 7168) == 0) {
                    var12_12 = (var8_8 & 8) == 0 && var22_9.e(var3_3) != false ? 2048 : 1024;
                    var11_11 |= var12_12;
                }
                if ((var14_13 = var8_8 & 16) != 0) {
                    var12_12 = var11_11 | 24576;
                } else {
                    var12_12 = var11_11;
                    if ((57344 & var7_7) == 0) {
                        var12_12 = var22_9.e(var4_4) != false ? 16384 : 8192;
                        var12_12 = var11_11 | var12_12;
                    }
                }
                if ((var8_8 & 32) != 0) {
                    var11_11 = 196608;
lbl32:
                    // 3 sources

                    while (true) {
                        var11_11 = var12_12 | var11_11;
                        break block28;
                        break;
                    }
                }
                var11_11 = var12_12;
                if ((458752 & var7_7) != 0) break block28;
                if (!var22_9.g(var5_5)) break block29;
                var11_11 = 131072;
                ** GOTO lbl32
            }
            var11_11 = 65536;
            ** while (true)
        }
        if ((374491 & var11_11) == 74898 && var22_9.x()) {
            var22_9.P();
            var6_6 /* !! */  = var2_2;
            var2_2 = var3_3;
            var3_3 = var6_6 /* !! */ ;
        } else {
            var22_9.R();
            if ((var7_7 & 1) != 0 && !var22_9.w()) {
                var22_9.P();
                var12_12 = var11_11;
                if ((var8_8 & 2) != 0) {
                    var12_12 = var11_11 & -113;
                }
                var11_11 = var12_12;
                if ((var8_8 & 4) != 0) {
                    var11_11 = var12_12 & -897;
                }
                var12_12 = var11_11;
                if ((var8_8 & 8) != 0) {
                    var12_12 = var11_11 & -7169;
                }
                var21_14 = var3_3;
                var6_6 /* !! */  = var2_2;
                var20_15 = var1_1;
                var19_16 /* !! */  = var0;
                while (true) {
                    var2_2 = var4_4;
                    var3_3 = var21_14;
                    var4_4 = var6_6 /* !! */ ;
                    var11_11 = var12_12;
                    var1_1 = var20_15;
                    var0 = var19_16 /* !! */ ;
                    break;
                }
            } else {
                if (var13_10 != 0) {
                    var0 = n0.l.s;
                }
                if ((var8_8 & 2) != 0) {
                    var22_9.U(1266660211);
                    var1_1 = v.a((int)b0.e.b, (c0.m)var22_9);
                    var22_9.q(false);
                    var11_11 &= -113;
                }
                if ((var8_8 & 4) != 0) {
                    var2_2 = g.b((long)0L, (c0.m)var22_9, (int)24576, (int)15);
                    var12_12 = var11_11 & -897;
                } else {
                    var12_12 = var11_11;
                }
                var11_11 = var12_12;
                if ((var8_8 & 8) != 0) {
                    var22_9.U(-574898487);
                    var3_3 = new androidx.compose.material3.b(b0.e.a, b0.e.h, b0.e.f, b0.e.g, b0.e.e, b0.e.d);
                    var22_9.q(false);
                    var11_11 = var12_12 & -7169;
                }
                var19_16 /* !! */  = var0;
                var20_15 = var1_1;
                var12_12 = var11_11;
                var6_6 /* !! */  = var2_2;
                var21_14 = var3_3;
                if (var14_13 == 0) ** continue;
                var6_6 /* !! */  = null;
                var4_4 = var2_2;
                var2_2 = var6_6 /* !! */ ;
            }
            var22_9.r();
            var4_4.getClass();
            var22_9.U(-2116091914);
            var6_6 /* !! */  = c0.e0.C((Object)new s0.r(var4_4.a), (c0.m)var22_9);
            var22_9.q(false);
            var17_17 = ((s0.r)((n2)var6_6 /* !! */ ).getValue()).a;
            var22_9.U(1779883118);
            var6_6 /* !! */  = c0.e0.C((Object)new s0.r(var4_4.b), (c0.m)var22_9);
            var22_9.q(false);
            var15_18 = ((s0.r)((n2)var6_6 /* !! */ ).getValue()).a;
            var3_3.getClass();
            var22_9.U(1757792649);
            var22_9.U(603878391);
            var22_9.U(-492369756);
            var19_16 /* !! */  = var22_9.A();
            var20_15 = l.s;
            var21_14 = v2.a;
            var9_19 = var3_3.a;
            var6_6 /* !! */  = var19_16 /* !! */ ;
            if (var19_16 /* !! */  == var20_15) {
                var6_6 /* !! */  = c0.e0.z((Object)new d(var9_19), (o2)var21_14);
                var22_9.e0(var6_6 /* !! */ );
            }
            var22_9.q(false);
            var6_6 /* !! */  = (j1)var6_6 /* !! */ ;
            var22_9.q(false);
            var22_9.q(false);
            var10_20 = ((d)((n2)var6_6 /* !! */ ).getValue()).s;
            var22_9.U(-1763481333);
            var22_9.U(-1409180589);
            var22_9.U(-492369756);
            var19_16 /* !! */  = var22_9.A();
            var6_6 /* !! */  = var19_16 /* !! */ ;
            if (var19_16 /* !! */  == var20_15) {
                var6_6 /* !! */  = c0.e0.z((Object)new d(var9_19), (o2)var21_14);
                var22_9.e0(var6_6 /* !! */ );
            }
            var22_9.q(false);
            var6_6 /* !! */  = (j1)var6_6 /* !! */ ;
            var22_9.q(false);
            var22_9.q(false);
            z.a((o)var0, (s0.d0)var1_1, (long)var17_17, (long)var15_18, (float)var10_20, (float)((d)((n2)var6_6 /* !! */ ).getValue()).s, (s)var2_2, (j0.b)q4.a.C((c0.m)var22_9, (int)664103990, (i)new u.i(var11_11, 1, (Object)var5_5)), (c0.m)var22_9, (int)(0xC00000 | var11_11 & 14 | var11_11 & 112 | var11_11 << 6 & 0x380000), (int)0);
            var6_6 /* !! */  = var4_4;
            var4_4 = var2_2;
            var2_2 = var3_3;
            var3_3 = var6_6 /* !! */ ;
        }
        var6_6 /* !! */  = var22_9.s();
        if (var6_6 /* !! */  != null) {
            var6_6 /* !! */ .d = new p.j(var0, var1_1, (androidx.compose.material3.a)var3_3, (androidx.compose.material3.b)var2_2, var4_4, var5_5, var7_7, var8_8);
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public static final void b(Object object, o o3, q.z object2, String string, f f2, c0.m object3, int n3, int n4) {
        void var2_7;
        String string2;
        void var6_22;
        void var7_23;
        d0 d02;
        void var4_9;
        block24: {
            void var2_5;
            void var5_18;
            c1 c12;
            int n5;
            block26: {
                block25: {
                    void var5_14;
                    int n6;
                    int n7;
                    int n8;
                    int n9;
                    block23: {
                        block22: {
                            void var5_10;
                            v4.d.m((Object)var4_9, (String)"content");
                            d02 = (d0)var5_10;
                            d02.V(-310686752);
                            if ((var7_23 & 1) != 0) {
                                n9 = var6_22 | 6;
                            } else if ((var6_22 & 0xE) == 0) {
                                n9 = d02.e(object) ? 4 : 2;
                                n9 |= var6_22;
                            } else {
                                n9 = var6_22;
                            }
                            n8 = var7_23 & 2;
                            if (n8 != 0) {
                                n5 = n9 | 0x30;
                            } else {
                                n5 = n9;
                                if ((var6_22 & 0x70) == 0) {
                                    n5 = d02.e(o3) ? 32 : 16;
                                    n5 = n9 | n5;
                                }
                            }
                            n7 = var7_23 & 4;
                            n9 = n5;
                            if (n7 != 0) {
                                n9 = n5 | 0x80;
                            }
                            if ((n6 = var7_23 & 8) != 0) {
                                n5 = n9 | 0xC00;
                            } else {
                                n5 = n9;
                                if ((var6_22 & 0x1C00) == 0) {
                                    n5 = d02.e(string2) ? 2048 : 1024;
                                }
                            }
                            n9 = n5;
                            break block22;
                            n9 |= n5;
                        }
                        if ((var7_23 & 0x10) != 0) {
                            n5 = n9 | 0x6000;
                        } else {
                            n5 = n9;
                            if ((var6_22 & 0xE000) == 0) {
                                n5 = d02.e(var4_9) ? 16384 : 8192;
                                n5 = n9 | n5;
                            }
                        }
                        if (n7 != 4 || (0xB6DB & n5) != 9362 || !d02.x()) break block23;
                        d02.P();
                        String string3 = string2;
                        string2 = object2;
                        String string4 = string3;
                        break block24;
                    }
                    if (n8 != 0) {
                        o3 = n0.l.s;
                    }
                    if (n7 != 0) {
                        q.f1 f12 = i8.d.Z((int)0, null, (int)7);
                    }
                    if (n6 != 0) {
                        string2 = "Crossfade";
                    }
                    n9 = n5 & 8 | n5 & 0xE | n5 >> 6 & 0x70;
                    d02.U(2029166765);
                    d02.U(-492369756);
                    Object object4 = d02.A();
                    s5.e e2 = l.s;
                    Object object5 = object4;
                    if (object4 == e2) {
                        c1 c13 = new c1(new e0(object), string2);
                        d02.e0(c13);
                    }
                    d02.q(false);
                    c12 = (c1)var5_14;
                    c12.a(object, (c0.m)d02, n9 & 0xE | (n9 & 8 | 0x30));
                    d02.U(1157296644);
                    boolean bl = d02.e(c12);
                    object4 = d02.A();
                    if (bl) break block25;
                    Object object6 = object4;
                    if (object4 != e2) break block26;
                }
                p.p p2 = new p.p(c12, 1);
                d02.e0(p2);
            }
            d02.q(false);
            c0.e0.b((Object)c12, (i7.c)((i7.c)var5_18), (c0.m)d02);
            d02.q(false);
            h.c(c12, o3, (q.z)var2_5, null, (f)var4_9, d02, n5 & 0x70 | 0x200 | n5 & 0xE000, 4);
            void var5_19 = var2_5;
            String string5 = string2;
            string2 = var5_19;
        }
        u1 u12 = d02.s();
        if (u12 == null) {
            return;
        }
        u12.d = new n(object, o3, (q.z)string2, (Object)var2_7, (f)var4_9, (int)var6_22, (int)var7_23, 0);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public static final void c(c1 c12, o object, q.z z2, i7.c object2, f f2, c0.m object3, int n3, int n4) {
        void var1_10;
        void var3_17;
        q.f1 f12;
        void var6_20;
        void var7_21;
        d0 d02;
        Object object4;
        void var4_18;
        block50: {
            void var3_16;
            void var1_4;
            m1 m12;
            Map map;
            l0.s s3;
            Object object5;
            Object object6;
            int n5;
            int n6;
            int n7;
            block51: {
                int n8;
                int n9;
                block53: {
                    block52: {
                        block49: {
                            void var3_12;
                            v4.d.m((Object)c12, (String)"<this>");
                            v4.d.m((Object)var4_18, (String)"content");
                            d02 = (d0)object4;
                            d02.V(679005231);
                            if ((var7_21 & Integer.MIN_VALUE) != 0) {
                                n7 = var6_20 | 6;
                            } else if ((var6_20 & 0xE) == 0) {
                                n7 = d02.e(c12) ? 4 : 2;
                                n7 |= var6_20;
                            } else {
                                n7 = var6_20;
                            }
                            n6 = var7_21 & 1;
                            if (n6 != 0) {
                                n5 = n7 | 0x30;
                            } else {
                                n5 = n7;
                                if ((var6_20 & 0x70) == 0) {
                                    n5 = d02.e(object) ? 32 : 16;
                                    n5 = n7 | n5;
                                }
                            }
                            object4 = object;
                            n9 = var7_21 & 2;
                            n7 = n5;
                            if (n9 != 0) {
                                n7 = n5 | 0x80;
                            }
                            if ((n8 = var7_21 & 4) != 0) {
                                n5 = n7 | 0xC00;
                            } else {
                                n5 = n7;
                                if ((var6_20 & 0x1C00) == 0) {
                                    n5 = d02.e(var3_12) ? 2048 : 1024;
                                    n5 = n7 | n5;
                                }
                            }
                            void var1_2 = var3_12;
                            if ((var7_21 & 8) != 0) {
                                n7 = n5 | 0x6000;
                            } else {
                                n7 = n5;
                                if ((0xE000 & var6_20) == 0) {
                                    n7 = d02.e(var4_18) ? 16384 : 8192;
                                    n7 = n5 | n7;
                                }
                            }
                            if (n9 != 2 || (0xB6DB & n7) != 9362 || !d02.x()) break block49;
                            d02.P();
                            Object object7 = object4;
                            break block50;
                        }
                        if (n6 != 0) {
                            n0.l l3 = n0.l.s;
                        } else {
                            Object object8 = object4;
                        }
                        if (n9 != 0) {
                            f12 = i8.d.Z((int)0, null, (int)7);
                        }
                        if (n8 != 0) {
                            p.o o3 = p.o.s;
                        }
                        d02.U(-492369756);
                        object6 = d02.A();
                        object5 = l.s;
                        object4 = object6;
                        if (object6 == object5) {
                            object4 = c0.e0.y();
                            ((l0.s)object4).add(c12.b());
                            d02.e0(object4);
                        }
                        d02.q(false);
                        s3 = (l0.s)object4;
                        d02.U(-492369756);
                        object4 = object6 = d02.A();
                        if (object6 == object5) {
                            object4 = new LinkedHashMap();
                            d02.e0(object4);
                        }
                        d02.q(false);
                        map = (Map)object4;
                        d02.U(-1621449213);
                        object4 = c12.b();
                        m12 = c12.c;
                        if (!v4.d.c((Object)object4, (Object)m12.getValue()) || s3.size() == 1 && v4.d.c((Object)s3.get(0), (Object)m12.getValue())) break block51;
                        d02.U(1157296644);
                        boolean bl = d02.e(c12);
                        object6 = d02.A();
                        if (bl) break block52;
                        object4 = object6;
                        if (object6 != object5) break block53;
                    }
                    object4 = new p.p(c12, 0);
                    d02.e0(object4);
                }
                d02.q(false);
                object6 = (i7.c)object4;
                v4.d.m((Object)object6, (String)"predicate");
                if (!(s3 instanceof RandomAccess)) {
                    m.B0((Iterable)s3, (i7.c)object6);
                } else {
                    int n10 = new o7.c((int)0, (int)v4.d.K((List)s3), (int)1).t;
                    n6 = n10 >= 0 ? 1 : 0;
                    n5 = n6 != 0 ? 0 : n10;
                    n8 = 0;
                    while (n6 != 0) {
                        if (n5 == n10) {
                            if (n6 == 0) throw new NoSuchElementException();
                            n9 = n5;
                            n6 = 0;
                        } else {
                            n9 = n5 + 1;
                        }
                        object4 = s3.get(n5);
                        if (!((Boolean)object6.invoke(object4)).booleanValue()) {
                            if (n8 != n5) {
                                s3.set(n8, object4);
                            }
                            ++n8;
                        }
                        n5 = n9;
                    }
                    if (n8 < s3.size() && n8 <= (n5 = v4.d.K((List)s3))) {
                        while (true) {
                            s3.remove(n5);
                            if (n5 == n8) break;
                            --n5;
                        }
                    }
                }
                map.clear();
            }
            d02.q(false);
            object5 = map;
            object6 = s3;
            object4 = var1_4;
            if (!map.containsKey(m12.getValue())) {
                block48: {
                    object4 = s3.listIterator();
                    n5 = 0;
                    while ((object6 = (a0)object4).hasNext()) {
                        if (!v4.d.c((Object)var1_4.invoke(object6.next()), (Object)var1_4.invoke(m12.getValue()))) {
                            ++n5;
                            continue;
                        }
                        break block48;
                    }
                    n5 = -1;
                }
                if (n5 == -1) {
                    s3.add(m12.getValue());
                } else {
                    s3.set(n5, m12.getValue());
                }
                map.clear();
                n6 = s3.size();
                n5 = 0;
                while (true) {
                    object5 = map;
                    object6 = s3;
                    object4 = var1_4;
                    if (n5 >= n6) break;
                    object4 = s3.get(n5);
                    map.put(object4, q4.a.C((c0.m)d02, (int)-1426421288, (i)new p.s(c12, n7, (q.z)f12, object4, (f)var4_18)));
                    ++n5;
                }
            }
            d02.U(733328855);
            map = u.o.b((n0.d)n0.a.s, (boolean)false, (c0.m)d02);
            d02.U(-1323940314);
            s3 = (b)d02.k((s1)f1.e);
            m12 = (w1.i)d02.k((s1)f1.k);
            h2 h22 = (h2)d02.k((s1)f1.p);
            g1.m.k.getClass();
            g1.k k2 = g1.l.b;
            j0.b b2 = androidx.compose.ui.layout.a.g((o)var3_16);
            n7 = ((n7 >> 3 & 0xE) << 3 & 0x70) << 9 & 0x1C00 | 6;
            if (!(d02.a instanceof e)) {
                c0.e0.w();
                throw null;
            }
            d02.W();
            if (d02.L) {
                d02.l((i7.a)k2);
            } else {
                d02.g0();
            }
            d02.x = false;
            c0.e0.G((c0.m)d02, (Object)map, (i7.e)g1.l.e);
            c0.e0.G((c0.m)d02, (Object)s3, (i7.e)g1.l.d);
            c0.e0.G((c0.m)d02, (Object)m12, (i7.e)g1.l.f);
            y1.l((int)(n7 >> 3 & 0x70), (j0.b)b2, (g2)y1.h((d0)d02, (h2)h22, (g1.j)g1.l.g, (d0)d02), (d0)d02, (int)2058660585);
            d02.U(-2137368960);
            if ((n7 >> 9 & 0xA) == 2 && d02.x()) {
                d02.P();
            } else {
                d02.U(-1621447954);
                n5 = ((l0.s)object6).size();
                for (n7 = 0; n7 < n5; ++n7) {
                    Object object9 = ((l0.s)object6).get(n7);
                    d02.Q(-450541366, 0, object4.invoke(object9), null);
                    i7.e e2 = (i7.e)object5.get(object9);
                    if (e2 != null) {
                        e2.invoke((Object)d02, (Object)0);
                    }
                    d02.q(false);
                }
                d02.q(false);
            }
            a2.a.t((d0)d02, (boolean)false, (boolean)false, (boolean)true, (boolean)false);
            d02.q(false);
            Object object10 = object4;
        }
        object4 = d02.s();
        if (object4 == null) {
            return;
        }
        ((u1)object4).d = new n((Object)c12, (o)var3_17, (q.z)f12, (Object)var1_10, (f)var4_18, (int)var6_20, (int)var7_21, 1);
    }

    public static final void d(o o3, c0.m m2) {
        v4.d.m((Object)o3, (String)"modifier");
        d0 d02 = (d0)m2;
        d02.U(-72882467);
        m0 m02 = m0.a;
        d02.U(-1323940314);
        b b2 = (b)d02.k((s1)f1.e);
        m2 = (w1.i)d02.k((s1)f1.k);
        h2 h22 = (h2)d02.k((s1)f1.p);
        g1.m.k.getClass();
        g1.k k2 = g1.l.b;
        o3 = androidx.compose.ui.layout.a.g((o)o3);
        if (d02.a instanceof e) {
            d02.W();
            if (d02.L) {
                d02.l((i7.a)k2);
            } else {
                d02.g0();
            }
            d02.x = false;
            c0.e0.G((c0.m)d02, (Object)m02, (i7.e)g1.l.e);
            c0.e0.G((c0.m)d02, (Object)b2, (i7.e)g1.l.d);
            c0.e0.G((c0.m)d02, (Object)m2, (i7.e)g1.l.f);
            y1.l((int)0, (j0.b)o3, (g2)y1.h((d0)d02, (h2)h22, (g1.j)g1.l.g, (d0)d02), (d0)d02, (int)2058660585);
            a2.a.t((d0)d02, (boolean)false, (boolean)true, (boolean)false, (boolean)false);
            return;
        }
        c0.e0.w();
        throw null;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static final Serializable e(b1.c0 var0, s2 var1_1, s2 var2_2, c1.c var3_3, r0 var4_4, c7.e var5_5) {
        block46: {
            block30: {
                block32: {
                    block44: {
                        block39: {
                            block43: {
                                block42: {
                                    block40: {
                                        block41: {
                                            block34: {
                                                block35: {
                                                    block36: {
                                                        block37: {
                                                            block38: {
                                                                if (!(var5_5 instanceof b0)) ** GOTO lbl-1000
                                                                var20_6 /* !! */  = (b0)var5_5;
                                                                var13_7 = var20_6 /* !! */ .D;
                                                                if ((var13_7 & -2147483648) != 0) {
                                                                    var20_6 /* !! */ .D = var13_7 + -2147483648;
                                                                    var5_5 = var20_6 /* !! */ ;
                                                                } else lbl-1000:
                                                                // 2 sources

                                                                {
                                                                    var5_5 = new c(var5_5);
                                                                }
                                                                var20_6 /* !! */  = var5_5.C;
                                                                var22_8 = d7.a.s;
                                                                var14_9 = var5_5.D;
                                                                var13_7 = 1;
                                                                if (var14_9 == 0) break block34;
                                                                if (var14_9 == 1) break block35;
                                                                if (var14_9 == 2) break block36;
                                                                if (var14_9 == 3) break block37;
                                                                if (var14_9 != 4) break block38;
                                                                var6_10 = var5_5.B;
                                                                var7_11 = var5_5.A;
                                                                var8_12 = var5_5.z;
                                                                var13_7 = var5_5.y;
                                                                var21_13 = var5_5.x;
                                                                var3_3 /* !! */  = (r)var5_5.w;
                                                                var4_4 = (s0)var5_5.v;
                                                                var1_1 = (b1.c0)var5_5.u;
                                                                var2_2 = (i7.e)var5_5.t;
                                                                var0 /* !! */  = (r)var5_5.s;
                                                                c6.w((Object)var20_6 /* !! */ );
                                                                var20_6 /* !! */  = var21_13;
                                                                ** GOTO lbl228
                                                            }
                                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                        }
                                                        var8_12 = var5_5.B;
                                                        var7_11 = var5_5.A;
                                                        var6_10 = var5_5.z;
                                                        var13_7 = var5_5.y;
                                                        var3_3 /* !! */  = (r)var5_5.w;
                                                        var4_4 = (s0)var5_5.v;
                                                        var1_1 = (b1.c0)var5_5.u;
                                                        var2_2 = (i7.e)var5_5.t;
                                                        var0 /* !! */  = (r)var5_5.s;
                                                        c6.w((Object)var20_6 /* !! */ );
                                                        ** GOTO lbl144
                                                    }
                                                    var0 /* !! */  = (r0)var5_5.u;
                                                    var2_2 = (c1.c)var5_5.t;
                                                    var1_1 = (b1.c0)var5_5.s;
                                                    c6.w((Object)var20_6 /* !! */ );
                                                    break block39;
                                                }
                                                var0 /* !! */  = (r0)var5_5.w;
                                                var2_2 = (c1.c)var5_5.v;
                                                var21_13 = (s2)var5_5.u;
                                                var1_1 = (s2)var5_5.t;
                                                var4_4 = (b1.c0)var5_5.s;
                                                c6.w((Object)var20_6 /* !! */ );
                                                var3_3 /* !! */  = var20_6 /* !! */ ;
                                                var20_6 /* !! */  = var1_1;
                                                var1_1 = var4_4;
                                                break block40;
                                            }
                                            c6.w((Object)var20_6 /* !! */ );
                                            var23_14 = b1.j.s;
                                            var5_5.s = var0 /* !! */ ;
                                            var20_6 /* !! */  = var1_1;
                                            var5_5.t = var20_6 /* !! */ ;
                                            var5_5.u = var21_13 = var2_2;
                                            var2_2 = var3_3 /* !! */ ;
                                            var5_5.v = var2_2;
                                            var5_5.w = var4_4;
                                            var5_5.D = 1;
                                            var3_3 /* !! */  = w2.b(var0 /* !! */ , false, var23_14, var5_5);
                                            if (var3_3 /* !! */  != var22_8) break block41;
                                            var0 /* !! */  = var22_8;
                                            break block30;
                                        }
                                        var1_1 = var0 /* !! */ ;
                                        var0 /* !! */  = var4_4;
                                    }
                                    var3_3 /* !! */  = (q)var3_3 /* !! */ ;
                                    if (((Boolean)((i7.c)var20_6 /* !! */ .getValue()).invoke((Object)var3_3 /* !! */ )).booleanValue()) break block42;
                                    var0 /* !! */  = null;
                                    break block30;
                                }
                                if (!((Boolean)((i7.a)var21_13.getValue()).invoke()).booleanValue()) break block43;
                                var3_3 /* !! */ .a();
                                q4.a.j((c1.c)var2_2, (q)var3_3 /* !! */ );
                                var0 /* !! */  = new y6.e((Object)var3_3 /* !! */ , (Object)new r0.c(r0.c.b));
                                break block30;
                            }
                            var5_5.s = var1_1;
                            var5_5.t = var2_2;
                            var5_5.u = var0 /* !! */ ;
                            var5_5.v = null;
                            var5_5.w = null;
                            var5_5.D = 2;
                            var20_6 /* !! */  = w2.c((b1.c0)var1_1, var5_5, 2);
                            if (var20_6 /* !! */  != var22_8) break block39;
                            var0 /* !! */  = var22_8;
                            break block30;
                        }
                        var3_3 /* !! */  = (q)var20_6 /* !! */ ;
                        q4.a.j((c1.c)var2_2, (q)var3_3 /* !! */ );
                        var20_6 /* !! */  = new Object();
                        var20_6 /* !! */ .s = r0.c.b;
                        var2_2 = new c0((Object)var2_2, 0, (Object)var20_6 /* !! */ );
                        var4_4 = w.a;
                        v4.d.m((Object)var0 /* !! */ , (String)"<this>");
                        var0 /* !! */  = var0 /* !! */  == r0.s ? w.b : w.a;
                        var4_4 = var1_1.x.v;
                        var16_15 = var3_3 /* !! */ .a;
                        if (!w.c((b1.i)var4_4, var16_15)) break block44;
                        var1_1 = null;
                        var0 /* !! */  = var20_6 /* !! */ ;
                        break block32;
                    }
                    var4_4 = var1_1.x.t;
                    v4.d.m((Object)var4_4, (String)"$this$pointerSlop");
                    var6_10 = i8.d.x((int)var3_3 /* !! */ .h, (int)2) != false ? var4_4.a() * w.c : var4_4.a();
                    var3_3 /* !! */  = new Object();
                    var3_3 /* !! */ .s = var16_15;
                    var7_11 = 0.0f;
                    var8_12 = 0.0f;
                    block12: while (true) {
                        block45: {
                            block33: {
                                block31: {
                                    var5_5.s = var20_6 /* !! */ ;
                                    var5_5.t = var2_2;
                                    var5_5.u = var1_1;
                                    var5_5.v = var0 /* !! */ ;
                                    var5_5.w = var3_3 /* !! */ ;
                                    var5_5.x = null;
                                    var5_5.y = var13_7;
                                    var5_5.z = var6_10;
                                    var5_5.A = var7_11;
                                    var5_5.B = var8_12;
                                    var5_5.D = 3;
                                    var21_13 = var1_1.a(b1.j.t, (e7.a)var5_5);
                                    if (var21_13 == var22_8) {
                                        var0 /* !! */  = var22_8;
                                        break block30;
                                    }
                                    var4_4 = var0 /* !! */ ;
                                    var0 /* !! */  = var20_6 /* !! */ ;
                                    var20_6 /* !! */  = var21_13;
lbl144:
                                    // 2 sources

                                    var23_14 = (b1.i)var20_6 /* !! */ ;
                                    var20_6 /* !! */  = var23_14.a;
                                    var15_20 = var20_6 /* !! */ .size();
                                    for (var14_9 = 0; var14_9 < var15_20; ++var14_9) {
                                        var21_13 = var20_6 /* !! */ .get(var14_9);
                                        if (!p.a((long)((q)var21_13).a, (long)var3_3 /* !! */ .s)) continue;
                                        var20_6 /* !! */  = var21_13;
                                        break block31;
                                    }
                                    var20_6 /* !! */  = null;
                                }
                                var20_6 /* !! */  = (q)var20_6 /* !! */ ;
                                if (var20_6 /* !! */  == null) lbl-1000:
                                // 4 sources

                                {
                                    while (true) {
                                        var1_1 = null;
                                        break block32;
                                        break;
                                    }
                                }
                                if (var20_6 /* !! */ .b()) ** GOTO lbl-1000
                                if (!s4.h.k((q)var20_6 /* !! */ )) break block45;
                                var21_13 = var23_14.a;
                                var15_20 = var21_13.size();
                                for (var14_9 = 0; var14_9 < var15_20; ++var14_9) {
                                    var20_6 /* !! */  = var21_13.get(var14_9);
                                    if (!((q)var20_6 /* !! */ ).d) {
                                        continue;
                                    }
                                    break block33;
                                }
                                var20_6 /* !! */  = null;
                            }
                            var20_6 /* !! */  = (q)var20_6 /* !! */ ;
                            if (var20_6 /* !! */  == null) ** GOTO lbl-1000
                            var3_3 /* !! */ .s = var20_6 /* !! */ .a;
                            var20_6 /* !! */  = var0 /* !! */ ;
                            var0 /* !! */  = var4_4;
                            continue;
                        }
                        var4_4 = (s.q)var4_4;
                        var14_9 = var4_4.a;
                        var18_21 = var20_6 /* !! */ .c;
                        switch (var14_9) {
                            default: {
                                var9_16 = r0.c.d((long)var18_21);
                                break;
                            }
                            case 0: {
                                var9_16 = r0.c.c((long)var18_21);
                            }
                        }
                        var14_9 = var4_4.a;
                        var16_15 = var20_6 /* !! */ .f;
                        switch (var14_9) {
                            default: {
                                var10_17 = r0.c.d((long)var16_15);
                                break;
                            }
                            case 0: {
                                var10_17 = r0.c.c((long)var16_15);
                            }
                        }
                        switch (var14_9) {
                            default: {
                                var11_18 = r0.c.c((long)var18_21);
                                break;
                            }
                            case 0: {
                                var11_18 = r0.c.d((long)var18_21);
                            }
                        }
                        switch (var14_9) {
                            default: {
                                var12_19 = r0.c.c((long)var16_15);
                                break;
                            }
                            case 0: {
                                var12_19 = r0.c.d((long)var16_15);
                            }
                        }
                        var9_16 = var7_11 + (var9_16 - var10_17);
                        var10_17 = var8_12 + (var11_18 - var12_19);
                        var7_11 = var13_7 != 0 ? Math.abs(var9_16) : r0.c.b((long)var4_4.a(var9_16, var10_17));
                        if (!(var7_11 < var6_10)) break;
                        var21_13 = b1.j.u;
                        var5_5.s = var0 /* !! */ ;
                        var5_5.t = var2_2;
                        var5_5.u = var1_1;
                        var5_5.v = var4_4;
                        var5_5.w = var3_3 /* !! */ ;
                        var5_5.x = var20_6 /* !! */ ;
                        var5_5.y = var13_7;
                        var5_5.z = var6_10;
                        var5_5.A = var9_16;
                        var5_5.B = var10_17;
                        var5_5.D = 4;
                        if (var1_1.a((b1.j)var21_13, (e7.a)var5_5) == var22_8) {
                            var0 /* !! */  = var22_8;
                            break block30;
                        }
                        var7_11 = var9_16;
                        var8_12 = var6_10;
                        var6_10 = var10_17;
lbl228:
                        // 2 sources

                        if (!var20_6 /* !! */ .b()) ** break;
                        ** continue;
                        var9_16 = var8_12;
lbl231:
                        // 2 sources

                        while (true) {
                            var8_12 = var6_10;
                            var6_10 = var9_16;
                            var20_6 /* !! */  = var0 /* !! */ ;
                            var0 /* !! */  = var4_4;
                            continue block12;
                            break;
                        }
                        break;
                    }
                    if (var13_7 != 0) {
                        var16_15 = var4_4.a(var9_16 - Math.signum(var9_16) * var6_10, var10_17);
                    } else {
                        var16_15 = var4_4.a(var9_16, var10_17);
                        var16_15 = r0.c.e((long)var16_15, (long)r0.c.g((float)var6_10, (long)s7.z.f(r0.c.c((long)var16_15) / var7_11, r0.c.d((long)var16_15) / var7_11)));
                    }
                    var2_2.invoke((Object)var20_6 /* !! */ , (Object)new r0.c(var16_15));
                    if (!var20_6 /* !! */ .b()) break block46;
                    var1_1 = var20_6 /* !! */ ;
                }
                var0 /* !! */  = var1_1 != null ? new y6.e((Object)var1_1, (Object)new r0.c(var0 /* !! */ .s)) : null;
            }
            return var0 /* !! */ ;
        }
        var9_16 = var6_10;
        var6_10 = 0.0f;
        var7_11 = 0.0f;
        ** while (true)
    }

    public static final Object f(b1.c0 c02, q q2, long l3, c1.c c2, u7.g g3, boolean bl, r0 r02, h0 h02) {
        float f2 = Math.signum(r0.c.c((long)q2.c));
        long l4 = q2.c;
        float f3 = Math.signum(r0.c.d((long)l4));
        g3.k((Object)new s.o(r0.c.e((long)l4, (long)s7.z.f(r0.c.c((long)l3) * f2, r0.c.d((long)l3) * f3))));
        l4 = l3;
        if (bl) {
            l4 = r0.c.g((float)-1.0f, (long)l3);
        }
        g3.k((Object)new s.n(l4));
        return h.t(c02, r02, q2.a, new s.d0(c2, g3, bl), (c7.e)h02);
    }

    public static final void g(int n3, List object) {
        int n4 = object.size();
        if (n3 >= 0 && n3 < n4) {
            return;
        }
        object = new StringBuilder("Index ");
        ((StringBuilder)object).append(n3);
        ((StringBuilder)object).append(" is out of bounds. The list has ");
        ((StringBuilder)object).append(n4);
        ((StringBuilder)object).append(" elements.");
        throw new IndexOutOfBoundsException(((StringBuilder)object).toString());
    }

    public static final void h(int n3, int n4, List object) {
        int n5 = object.size();
        if (n3 <= n4) {
            if (n3 >= 0) {
                if (n4 <= n5) {
                    return;
                }
                object = new StringBuilder("toIndex (");
                ((StringBuilder)object).append(n4);
                ((StringBuilder)object).append(") is more than than the list size (");
                ((StringBuilder)object).append(n5);
                ((StringBuilder)object).append(')');
                throw new IndexOutOfBoundsException(((StringBuilder)object).toString());
            }
            throw new IndexOutOfBoundsException(a2.a.l((String)"fromIndex (", (int)n3, (String)") is less than 0."));
        }
        object = new StringBuilder("Indices are out of order. fromIndex (");
        ((StringBuilder)object).append(n3);
        ((StringBuilder)object).append(") is greater than toIndex (");
        ((StringBuilder)object).append(n4);
        ((StringBuilder)object).append(").");
        throw new IllegalArgumentException(((StringBuilder)object).toString());
    }

    public static final Object[] i(Object[] objectArray, int n3, Object object, Object object2) {
        Object[] objectArray2 = new Object[objectArray.length + 2];
        k.F((Object[])objectArray, (Object[])objectArray2, (int)0, (int)n3, (int)6);
        k.D((int)(n3 + 2), (int)n3, (int)objectArray.length, (Object[])objectArray, (Object[])objectArray2);
        objectArray2[n3] = object;
        objectArray2[n3 + 1] = object2;
        return objectArray2;
    }

    public static final Object[] j(int n3, Object[] objectArray) {
        Object[] objectArray2 = new Object[objectArray.length - 2];
        k.F((Object[])objectArray, (Object[])objectArray2, (int)0, (int)n3, (int)6);
        k.D((int)n3, (int)(n3 + 2), (int)objectArray.length, (Object[])objectArray, (Object[])objectArray2);
        return objectArray2;
    }

    public static final Object[] k(int n3, Object[] objectArray) {
        Object[] objectArray2 = new Object[objectArray.length - 1];
        k.F((Object[])objectArray, (Object[])objectArray2, (int)0, (int)n3, (int)6);
        k.D((int)n3, (int)(n3 + 1), (int)objectArray.length, (Object[])objectArray, (Object[])objectArray2);
        return objectArray2;
    }

    public static final o l(o o3, long l3, s0.d0 d02) {
        v4.d.m((Object)o3, (String)"$this$background");
        v4.d.m((Object)d02, (String)"shape");
        return o3.c((o)new j(new s0.r(l3), d02));
    }

    public static final o m(o o3, i7.c c2, f f2) {
        v4.d.m((Object)o3, (String)"<this>");
        v4.d.m((Object)c2, (String)"inspectorInfo");
        return o3.c((o)new n0.j(c2, f2));
    }

    public static Drawable n(Context context, int n3) {
        return u2.d().f(context, n3);
    }

    public static final int o(KeyEvent keyEvent) {
        int n3;
        int n4 = keyEvent.getAction();
        if (n4 != 0) {
            n3 = 1;
            if (n4 != 1) {
                n3 = 0;
            }
        } else {
            n3 = 2;
        }
        return n3;
    }

    public static final int p(int n3, int n4) {
        return n3 >> n4 & 0x1F;
    }

    public static final boolean q(r0.e e2) {
        long l3;
        float f2;
        v4.d.m((Object)e2, (String)"<this>");
        long l4 = e2.e;
        boolean bl = r0.a.b((long)l4) == r0.a.c((long)l4) && (f2 = r0.a.b((long)l4)) == r0.a.b((long)(l3 = e2.f)) && r0.a.b((long)l4) == r0.a.c((long)l3) && (f2 = r0.a.b((long)l4)) == r0.a.b((long)(l3 = e2.g)) && r0.a.b((long)l4) == r0.a.c((long)l3) && (f2 = r0.a.b((long)l4)) == r0.a.b((long)(l3 = e2.h)) && r0.a.b((long)l4) == r0.a.c((long)l3);
        return bl;
    }

    public static final o r(c0.m m2, o o3) {
        v4.d.m((Object)m2, (String)"<this>");
        v4.d.m((Object)o3, (String)"modifier");
        if (o3.n((i7.c)n0.k.s)) {
            return o3;
        }
        d0 d02 = (d0)m2;
        d02.U(1219399079);
        m2 = (o)o3.h((Object)n0.l.s, (i7.e)new t(5, (Object)m2));
        d02.q(false);
        return m2;
    }

    public static void s(View view, EditorInfo editorInfo, InputConnection inputConnection) {
        if (inputConnection != null && editorInfo.hintText == null) {
            view = view.getParent();
            while (view instanceof View) {
                view = view.getParent();
            }
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static final Object t(b1.c0 var0, r0 var1_1, long var2_2, s.d0 var4_3, c7.e var5_4) {
        block21: {
            block19: {
                block20: {
                    if (!(var5_4 /* !! */  instanceof l0)) ** GOTO lbl-1000
                    var9_5 = (l0)var5_4 /* !! */ ;
                    var6_6 = var9_5.y;
                    if ((var6_6 & -2147483648) != 0) {
                        var9_5.y = var6_6 + -2147483648;
                        var5_4 /* !! */  = var9_5;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var5_4 /* !! */  = new c(var5_4 /* !! */ );
                    }
                    var13_7 = var5_4 /* !! */ .x;
                    var9_5 = d7.a.s;
                    var6_6 = var5_4 /* !! */ .y;
                    var8_8 = true;
                    if (var6_6 == 0) break block19;
                    if (var6_6 != 1) break block20;
                    var10_9 /* !! */  = var5_4 /* !! */ .w;
                    var12_10 = var5_4 /* !! */ .v;
                    var0 = var5_4 /* !! */ .u;
                    var14_11 = var5_4 /* !! */ .t;
                    var1_1 = var5_4 /* !! */ .s;
                    c6.w((Object)var13_7);
                    var4_3 = var9_5;
                    var11_12 /* !! */  = var5_4 /* !! */ ;
                    var5_4 /* !! */  = var0;
                    var9_5 = var14_11;
                    var0 = var1_1;
                    ** GOTO lbl65
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w((Object)var13_7);
            var1_1 = var1_1 == r0.s ? s.m0.t : s.m0.u;
            var10_9 /* !! */  = var0.x.v;
            if (!w.c((b1.i)var10_9 /* !! */ , var2_2)) break block21;
            var0 = var4_3;
            while (true) {
                var10_9 /* !! */  = null;
                ** GOTO lbl105
                break;
            }
        }
        var11_12 /* !! */  = var9_5;
        var10_9 /* !! */  = var1_1;
        var9_5 = var4_3;
        var1_1 = var11_12 /* !! */ ;
        var4_3 = var5_4 /* !! */ ;
        block1: while (true) {
            var5_4 /* !! */  = new Object();
            var5_4 /* !! */ .s = var2_2;
            var12_10 = var0;
            var11_12 /* !! */  = var0;
            var0 = var9_5;
            while (true) {
                block26: {
                    block27: {
                        block23: {
                            block24: {
                                block25: {
                                    block18: {
                                        block22: {
                                            block17: {
                                                var4_3.s = var0;
                                                var4_3.t = var10_9 /* !! */ ;
                                                var4_3.u = var11_12 /* !! */ ;
                                                var4_3.v = var12_10;
                                                var4_3.w = var5_4 /* !! */ ;
                                                var4_3.y = 1;
                                                var13_7 = var12_10.a(b1.j.t, (e7.a)var4_3);
                                                if (var13_7 == var1_1) {
                                                    return var1_1;
                                                }
                                                var9_5 = var10_9 /* !! */ ;
                                                var10_9 /* !! */  = var5_4 /* !! */ ;
                                                var5_4 /* !! */  = var11_12 /* !! */ ;
                                                var11_12 /* !! */  = var4_3;
                                                var4_3 = var1_1;
lbl65:
                                                // 2 sources

                                                var14_11 = (b1.i)var13_7;
                                                var13_7 = var14_11.a;
                                                var7_13 = var13_7.size();
                                                var1_1 = var11_12 /* !! */ ;
                                                for (var6_6 = 0; var6_6 < var7_13; ++var6_6) {
                                                    var11_12 /* !! */  = var13_7.get(var6_6);
                                                    if (!p.a((long)((q)var11_12 /* !! */ ).a, (long)var10_9 /* !! */ .s)) {
                                                        continue;
                                                    }
                                                    break block17;
                                                }
                                                var11_12 /* !! */  = null;
                                            }
                                            var13_7 = (q)var11_12 /* !! */ ;
                                            if (var13_7 != null) break block22;
                                            var10_9 /* !! */  = null;
                                            break block23;
                                        }
                                        if (!s4.h.k((q)var13_7)) break block24;
                                        var14_11 = var14_11.a;
                                        var7_13 = var14_11.size();
                                        for (var6_6 = 0; var6_6 < var7_13; ++var6_6) {
                                            var11_12 /* !! */  = var14_11.get(var6_6);
                                            if (!((q)var11_12 /* !! */ ).d) {
                                                continue;
                                            }
                                            break block18;
                                        }
                                        var11_12 /* !! */  = null;
                                    }
                                    var11_12 /* !! */  = (q)var11_12 /* !! */ ;
                                    if (var11_12 /* !! */  != null) break block25;
                                    var10_9 /* !! */  = var13_7;
                                    break block23;
                                }
                                var10_9 /* !! */ .s = var11_12 /* !! */ .a;
                                break block26;
                            }
                            var6_6 = ((Number)var9_5.invoke(var13_7)).floatValue() == 0.0f ? 1 : 0;
                            if ((var6_6 ^ 1) == 0) break block26;
                            var10_9 /* !! */  = var13_7;
                        }
                        if (var10_9 /* !! */  == null || var10_9 /* !! */ .b()) ** continue;
                        if (!s4.h.k((q)var10_9 /* !! */ )) break block27;
lbl105:
                        // 2 sources

                        if (var10_9 /* !! */  != null) {
                            var0.invoke((Object)var10_9 /* !! */ );
                            var0 = y6.l.a;
                        } else {
                            var0 = null;
                        }
                        if (var0 == null) {
                            var8_8 = false;
                        }
                        return var8_8;
                    }
                    var0.invoke((Object)var10_9 /* !! */ );
                    var2_2 = var10_9 /* !! */ .a;
                    var11_12 /* !! */  = var4_3;
                    var10_9 /* !! */  = var9_5;
                    var9_5 = var0;
                    var4_3 = var1_1;
                    var0 = var5_4 /* !! */ ;
                    var1_1 = var11_12 /* !! */ ;
                    continue block1;
                }
                var11_12 /* !! */  = var4_3;
                var4_3 = var1_1;
                var13_7 = var10_9 /* !! */ ;
                var1_1 = var11_12 /* !! */ ;
                var11_12 /* !! */  = var5_4 /* !! */ ;
                var10_9 /* !! */  = var9_5;
                var5_4 /* !! */  = var13_7;
            }
            break;
        }
    }

    public static final v.a u(c0.m object) {
        d0 d02;
        block3: {
            View view;
            block2: {
                d02 = (d0)object;
                d02.U(-1031410916);
                view = (View)d02.k((s1)o0.f);
                d02.U(1157296644);
                boolean bl = d02.e(view);
                Object object2 = d02.A();
                if (bl) break block2;
                object = object2;
                if (object2 != l.s) break block3;
            }
            object = new v.a(view);
            d02.e0(object);
        }
        d02.q(false);
        object = (v.a)object;
        d02.q(false);
        return object;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static final Object[] v(Collection objectArray) {
        v4.d.m((Object)objectArray, (String)"collection");
        int n3 = objectArray.size();
        Object[] objectArray2 = a;
        if (n3 == 0) {
            return objectArray2;
        }
        Iterator iterator = objectArray.iterator();
        if (!iterator.hasNext()) {
            return objectArray2;
        }
        objectArray = new Object[n3];
        n3 = 0;
        while (true) {
            int n4 = n3 + 1;
            objectArray[n3] = iterator.next();
            if (n4 >= objectArray.length) {
                int n5;
                if (!iterator.hasNext()) {
                    return objectArray;
                }
                n3 = n5 = n4 * 3 + 1 >>> 1;
                if (n5 <= n4) {
                    n3 = 0x7FFFFFFD;
                    if (n4 >= 0x7FFFFFFD) throw new OutOfMemoryError();
                }
                objectArray2 = Arrays.copyOf(objectArray, n3);
                v4.d.l((Object)objectArray2, (String)"copyOf(result, newSize)");
            } else {
                objectArray2 = objectArray;
                if (!iterator.hasNext()) {
                    objectArray = Arrays.copyOf(objectArray, n4);
                    v4.d.l((Object)objectArray, (String)"copyOf(result, size)");
                    return objectArray;
                }
            }
            n3 = n4;
            objectArray = objectArray2;
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public static final Object[] w(Collection object, Object[] objectArray) {
        void var0_8;
        void var0_12;
        void var1_13;
        v4.d.m((Object)object, (String)"collection");
        var1_13.getClass();
        int n3 = object.size();
        int n4 = 0;
        if (n3 == 0) {
            void var0_1 = var1_13;
            if (((void)var1_13).length <= 0) return var0_12;
            var1_13[0] = null;
            void var0_2 = var1_13;
            return var0_12;
        }
        Iterator iterator = object.iterator();
        if (!iterator.hasNext()) {
            void var0_3 = var1_13;
            if (((void)var1_13).length <= 0) return var0_12;
            var1_13[0] = null;
            void var0_4 = var1_13;
            return var0_12;
        }
        if (n3 <= ((void)var1_13).length) {
            void var0_5 = var1_13;
        } else {
            Object object2 = Array.newInstance(var1_13.getClass().getComponentType(), n3);
            v4.d.k((Object)object2, (String)"null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            Object[] objectArray2 = (Object[])object2;
        }
        while (true) {
            void var5_18;
            n3 = n4 + 1;
            var0_8[n4] = iterator.next();
            if (n3 >= ((void)var0_8).length) {
                int n5;
                if (!iterator.hasNext()) {
                    return var0_12;
                }
                n4 = n5 = n3 * 3 + 1 >>> 1;
                if (n5 <= n3) {
                    n4 = 0x7FFFFFFD;
                    if (n3 >= 0x7FFFFFFD) throw new OutOfMemoryError();
                }
                T[] TArray = Arrays.copyOf(var0_8, n4);
                v4.d.l(TArray, (String)"copyOf(result, newSize)");
            } else {
                void var5_20 = var0_8;
                if (!iterator.hasNext()) {
                    if (var0_8 != var1_13) break;
                    var1_13[n3] = null;
                    void var0_10 = var1_13;
                    return var0_12;
                }
            }
            n4 = n3;
            void var0_9 = var5_18;
        }
        T[] TArray = Arrays.copyOf(var0_8, n3);
        v4.d.l(TArray, (String)"copyOf(result, size)");
        return var0_12;
    }
}
