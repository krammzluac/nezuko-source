/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a2.a
 *  androidx.compose.ui.platform.e0
 *  com.google.android.gms.internal.measurement.d
 *  com.google.android.gms.internal.measurement.g
 *  com.google.android.gms.internal.measurement.h
 *  com.google.android.gms.internal.measurement.i
 *  com.google.android.gms.internal.measurement.j
 *  com.google.android.gms.internal.measurement.l
 *  com.google.android.gms.internal.measurement.n
 *  com.google.android.gms.internal.measurement.o
 *  com.google.android.gms.internal.measurement.p
 *  com.google.android.gms.internal.measurement.r
 *  com.google.android.gms.internal.measurement.t
 *  com.google.android.gms.internal.measurement.z5
 *  h.h
 */
package com.google.android.gms.internal.measurement;

import a2.a;
import androidx.compose.ui.platform.e0;
import com.google.android.gms.internal.measurement.d;
import com.google.android.gms.internal.measurement.g;
import com.google.android.gms.internal.measurement.h;
import com.google.android.gms.internal.measurement.i;
import com.google.android.gms.internal.measurement.j;
import com.google.android.gms.internal.measurement.l;
import com.google.android.gms.internal.measurement.n;
import com.google.android.gms.internal.measurement.o;
import com.google.android.gms.internal.measurement.p;
import com.google.android.gms.internal.measurement.r;
import com.google.android.gms.internal.measurement.t;
import com.google.android.gms.internal.measurement.z5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class e
implements i,
n,
Iterable {
    public final TreeMap s = new TreeMap();
    public final TreeMap t = new TreeMap();

    public e() {
    }

    public e(List list) {
        this();
        if (list != null) {
            for (int j = 0; j < list.size(); ++j) {
                this.u(j, (n)list.get(j));
            }
        }
    }

    public e(n ... nArray) {
        this(Arrays.asList(nArray));
    }

    public final Boolean a() {
        return Boolean.TRUE;
    }

    public final n b(String string) {
        if ("length".equals(string)) {
            return new g(Double.valueOf(this.r()));
        }
        if (this.d(string) && (string = (n)this.t.get(string)) != null) {
            return string;
        }
        return n.c;
    }

    public final boolean d(String string) {
        return "length".equals(string) || this.t.containsKey(string);
        {
        }
    }

    public final boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof e)) {
            return false;
        }
        object = (e)object;
        if (this.r() != ((e)object).r()) {
            return false;
        }
        TreeMap treeMap = this.s;
        if (treeMap.isEmpty()) {
            return ((e)object).s.isEmpty();
        }
        for (int j = ((Integer)treeMap.firstKey()).intValue(); j <= (Integer)treeMap.lastKey(); ++j) {
            if (this.p(j).equals(((e)object).p(j))) continue;
            return false;
        }
        return true;
    }

    public final String f() {
        return this.s(",");
    }

    public final Iterator g() {
        return new d(this.s.keySet().iterator(), this.t.keySet().iterator());
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public final n h() {
        e e2 = new e();
        Iterator iterator = this.s.entrySet().iterator();
        while (iterator.hasNext()) {
            void var3_5;
            Integer n2;
            Map.Entry entry = iterator.next();
            boolean bl = entry.getValue() instanceof i;
            TreeMap treeMap = e2.s;
            if (bl) {
                n2 = (Integer)entry.getKey();
                n n3 = (n)entry.getValue();
            } else {
                n2 = (Integer)entry.getKey();
                n n4 = ((n)entry.getValue()).h();
            }
            treeMap.put(n2, var3_5);
        }
        return e2;
    }

    public final int hashCode() {
        return ((Object)this.s).hashCode() * 31;
    }

    public final Double i() {
        TreeMap treeMap = this.s;
        if (treeMap.size() == 1) {
            return this.p(0).i();
        }
        if (treeMap.size() <= 0) {
            return 0.0;
        }
        return Double.NaN;
    }

    public final Iterator iterator() {
        return new r(2, (Object)this);
    }

    public final void n(String string, n n2) {
        TreeMap treeMap = this.t;
        if (n2 == null) {
            treeMap.remove(string);
            return;
        }
        treeMap.put(string, n2);
    }

    /*
     * Unable to fully structure code
     */
    public final n o(String var1_1, h.h var2_2, ArrayList var3_3) {
        var14_4 = "concat".equals(var1_1);
        if (!(var14_4 || "every".equals(var1_1) || "filter".equals(var1_1) || "forEach".equals(var1_1) || "indexOf".equals(var1_1) || "join".equals(var1_1) || "lastIndexOf".equals(var1_1) || "map".equals(var1_1) || "pop".equals(var1_1) || "push".equals(var1_1) || "reduce".equals(var1_1) || "reduceRight".equals(var1_1) || "reverse".equals(var1_1) || "shift".equals(var1_1) || "slice".equals(var1_1) || "some".equals(var1_1) || "sort".equals(var1_1) || "splice".equals(var1_1) || "toString".equals(var1_1) || "unshift".equals(var1_1))) {
            return z5.n((i)this, (p)new p((String)var1_1), (h.h)var2_2, (ArrayList)var3_3);
        }
        var11_5 = var1_1.hashCode();
        var10_6 = -1;
        switch (var11_5) {
            default: {
                break;
            }
            case 1943291465: {
                if (!var1_1.equals("indexOf")) break;
                var10_6 = 19;
                break;
            }
            case 1099846370: {
                if (!var1_1.equals("reverse")) break;
                var10_6 = 18;
                break;
            }
            case 965561430: {
                if (!var1_1.equals("reduceRight")) break;
                var10_6 = 17;
                break;
            }
            case 109526418: {
                if (!var1_1.equals("slice")) break;
                var10_6 = 16;
                break;
            }
            case 109407362: {
                if (!var1_1.equals("shift")) break;
                var10_6 = 15;
                break;
            }
            case 96891675: {
                if (!var1_1.equals("every")) break;
                var10_6 = 14;
                break;
            }
            case 3536286: {
                if (!var1_1.equals("sort")) break;
                var10_6 = 13;
                break;
            }
            case 3536116: {
                if (!var1_1.equals("some")) break;
                var10_6 = 12;
                break;
            }
            case 3452698: {
                if (!var1_1.equals("push")) break;
                var10_6 = 11;
                break;
            }
            case 3267882: {
                if (!var1_1.equals("join")) break;
                var10_6 = 10;
                break;
            }
            case 111185: {
                if (!var1_1.equals("pop")) break;
                var10_6 = 9;
                break;
            }
            case 107868: {
                if (!var1_1.equals("map")) break;
                var10_6 = 8;
                break;
            }
            case -277637751: {
                if (!var1_1.equals("unshift")) break;
                var10_6 = 7;
                break;
            }
            case -467511597: {
                if (!var1_1.equals("lastIndexOf")) break;
                var10_6 = 6;
                break;
            }
            case -678635926: {
                if (!var1_1.equals("forEach")) break;
                var10_6 = 5;
                break;
            }
            case -895859076: {
                if (!var1_1.equals("splice")) break;
                var10_6 = 4;
                break;
            }
            case -934873754: {
                if (!var1_1.equals("reduce")) break;
                var10_6 = 3;
                break;
            }
            case -1274492040: {
                if (!var1_1.equals("filter")) break;
                var10_6 = 2;
                break;
            }
            case -1354795244: {
                if (!var1_1.equals("concat")) break;
                var10_6 = 1;
                break;
            }
            case -1776922004: {
                if (!var1_1.equals("toString")) break;
                var10_6 = 0;
            }
        }
        var1_1 = n.c;
        var16_7 = n.h;
        var15_8 = n.i;
        var17_9 = this.s;
        var4_10 = 0.0;
        block22 : switch (var10_6) {
            default: {
                throw new IllegalArgumentException("Command not supported");
            }
            case 19: {
                z5.I((String)"indexOf", (int)2, (ArrayList)var3_3);
                if (!var3_3.isEmpty()) {
                    var1_1 = var2_2.u((n)var3_3.get(0));
                }
                if (var3_3.size() > 1) {
                    var4_10 = z5.a((double)var2_2.u((n)var3_3.get(1)).i());
                    if (var4_10 >= (double)this.r()) {
                        var1_1 = new g(Double.valueOf(-1.0));
                        break;
                    }
                    if (var4_10 < 0.0) {
                        var4_10 = (double)this.r() + var4_10;
                    }
                }
                var2_2 = this.w();
                while (var2_2.hasNext()) {
                    var10_6 = (Integer)var2_2.next();
                    var6_11 = var10_6;
                    if (var6_11 < var4_10 || !z5.z((n)this.p(var10_6), (n)var1_1)) continue;
                    var1_1 = new g(Double.valueOf(var6_11));
                    break block22;
                }
                var1_1 = new g(Double.valueOf(-1.0));
                break;
            }
            case 18: {
                z5.x((String)"reverse", (int)0, (List)var3_3);
                var11_5 = this.r();
                if (var11_5 != 0) {
                    for (var10_6 = 0; var10_6 < var11_5 / 2; ++var10_6) {
                        if (!this.v(var10_6)) continue;
                        var1_1 = this.p(var10_6);
                        this.u(var10_6, null);
                        var12_14 = var11_5 - 1 - var10_6;
                        if (this.v(var12_14)) {
                            this.u(var10_6, this.p(var12_14));
                        }
                        this.u(var12_14, (n)var1_1);
                    }
                }
lbl129:
                // 5 sources

                while (true) {
                    var1_1 = this;
                    break block22;
                    break;
                }
            }
            case 17: {
                var1_1 = z5.m((e)this, (h.h)var2_2, (ArrayList)var3_3, (boolean)false);
                break;
            }
            case 16: {
                z5.I((String)"slice", (int)2, (ArrayList)var3_3);
                if (var3_3.isEmpty()) {
                    var1_1 = this.h();
                    break;
                }
                var8_16 = this.r();
                var4_10 = z5.a((double)var2_2.u((n)var3_3.get(0)).i());
                var6_12 = var4_10 < 0.0 ? Math.max(var4_10 + var8_16, 0.0) : Math.min(var4_10, var8_16);
                var4_10 = var8_16;
                if (var3_3.size() == 2) {
                    var4_10 = z5.a((double)var2_2.u((n)var3_3.get(1)).i());
                    var4_10 = var4_10 < 0.0 ? Math.max(var8_16 + var4_10, 0.0) : Math.min(var8_16, var4_10);
                }
                var2_2 = new e();
                var10_6 = (int)var6_12;
                while (true) {
                    var1_1 = var2_2;
                    if (!((double)var10_6 < var4_10)) break block22;
                    var2_2.q(this.p(var10_6));
                    ++var10_6;
                }
            }
            case 15: {
                var10_6 = 0;
                z5.x((String)"shift", (int)0, (List)var3_3);
                if (this.r() == 0) break;
lbl159:
                // 2 sources

                while (true) {
                    var1_1 = this.p(var10_6);
                    this.t(var10_6);
                    break block22;
                    break;
                }
            }
            case 14: {
                z5.x((String)"every", (int)1, (List)var3_3);
                var1_1 = var2_2.u((n)var3_3.get(0));
                if (var1_1 instanceof o) {
                    if (this.r() != 0 && z5.l((e)this, (h.h)var2_2, (o)((o)var1_1), (Boolean)Boolean.FALSE, (Boolean)Boolean.TRUE).r() != this.r()) lbl-1000:
                    // 3 sources

                    {
                        while (true) {
                            var1_1 = var15_8;
                            break block22;
                            break;
                        }
                    }
lbl171:
                    // 3 sources

                    while (true) {
                        var1_1 = var16_7;
                        break block22;
                        break;
                    }
                }
                throw new IllegalArgumentException("Callback should be a method");
            }
            case 13: {
                z5.I((String)"sort", (int)1, (ArrayList)var3_3);
                if (this.r() < 2) ** GOTO lbl129
                var15_8 = this.x();
                if (var3_3.isEmpty()) ** GOTO lbl185
                var1_1 = var2_2.u((n)var3_3.get(0));
                if (var1_1 instanceof j) {
                    var1_1 = (j)var1_1;
                } else {
                    throw new IllegalArgumentException("Comparator should be a method");
lbl185:
                    // 1 sources

                    var1_1 = null;
                }
                Collections.sort(var15_8, new e0(var1_1, 1, var2_2));
                var17_9.clear();
                var1_1 = var15_8.iterator();
                var10_6 = 0;
                while (true) {
                    if (var1_1.hasNext()) ** break;
                    ** continue;
                    this.u(var10_6, (n)var1_1.next());
                    ++var10_6;
                }
            }
            case 12: {
                z5.x((String)"some", (int)1, (List)var3_3);
                var1_1 = var2_2.u((n)var3_3.get(0));
                if (!(var1_1 instanceof j)) ** GOTO lbl208
                if (this.r() == 0) ** GOTO lbl-1000
                var3_3 = (j)var1_1;
                var1_1 = this.w();
                do {
                    if (var1_1.hasNext()) ** break;
                    ** continue;
                } while (!this.v(var10_6 = ((Integer)var1_1.next()).intValue()) || !var3_3.c((h.h)var2_2, Arrays.asList(new n[]{this.p(var10_6), new g(Double.valueOf(var10_6)), this})).a().booleanValue());
                ** continue;
lbl208:
                // 1 sources

                throw new IllegalArgumentException("Callback should be a method");
            }
            case 11: {
                if (!var3_3.isEmpty()) {
                    var1_1 = var3_3.iterator();
                    while (var1_1.hasNext()) {
                        this.q(var2_2.u((n)var1_1.next()));
                    }
                }
                var1_1 = new g(Double.valueOf(this.r()));
                break;
            }
            case 10: {
                z5.I((String)"join", (int)1, (ArrayList)var3_3);
                if (this.r() == 0) {
                    var1_1 = n.j;
                    break;
                }
                var1_1 = !var3_3.isEmpty() ? (!((var1_1 = var2_2.u((n)var3_3.get(0))) instanceof l) && !(var1_1 instanceof t) ? var1_1.f() : "") : ",";
                var1_1 = new p(this.s((String)var1_1));
                break;
            }
            case 9: {
                z5.x((String)"pop", (int)0, (List)var3_3);
                var10_6 = this.r();
                if (var10_6 == 0) break;
                --var10_6;
                ** continue;
            }
            case 8: {
                z5.x((String)"map", (int)1, (List)var3_3);
                var1_1 = var2_2.u((n)var3_3.get(0));
                if (var1_1 instanceof o) {
                    if (this.r() == 0) {
                        var1_1 = new e();
                        break;
                    }
                    var1_1 = z5.l((e)this, (h.h)var2_2, (o)((o)var1_1), null, null);
                    break;
                }
                throw new IllegalArgumentException("Callback should be a method");
            }
            case 7: {
                if (!var3_3.isEmpty()) {
                    var1_1 = new e();
                    var15_8 = var3_3.iterator();
                    while (var15_8.hasNext()) {
                        var3_3 = var2_2.u((n)var15_8.next());
                        if (!(var3_3 instanceof h)) {
                            var1_1.q((n)var3_3);
                            continue;
                        }
                        throw new IllegalStateException("Argument evaluation failed");
                    }
                    var10_6 = var1_1.r();
                    var3_3 = this.w();
                    while (var3_3.hasNext()) {
                        var2_2 = (Integer)var3_3.next();
                        var1_1.u(var2_2.intValue() + var10_6, this.p(var2_2.intValue()));
                    }
                    var17_9.clear();
                    var2_2 = var1_1.w();
                    while (var2_2.hasNext()) {
                        var3_3 = (Integer)var2_2.next();
                        this.u(var3_3.intValue(), var1_1.p(var3_3.intValue()));
                    }
                }
                var1_1 = new g(Double.valueOf(this.r()));
                break;
            }
            case 6: {
                z5.I((String)"lastIndexOf", (int)2, (ArrayList)var3_3);
                if (!var3_3.isEmpty()) {
                    var1_1 = var2_2.u((n)var3_3.get(0));
                }
                var4_10 = this.r() - 1;
                if (var3_3.size() > 1) {
                    if (Double.isNaN((var2_2 = var2_2.u((n)var3_3.get(1))).i())) {
                        var4_10 = this.r() - 1;
lbl273:
                        // 2 sources

                        while (true) {
                            continue;
                            break;
                        }
                    }
                    var4_10 = z5.a((double)var2_2.i());
                    ** continue;
                    var6_13 = var4_10;
                    var4_10 = var6_13;
                    if (var6_13 < 0.0) {
                        var4_10 = var6_13 + (double)this.r();
                    }
                }
                if (var4_10 < 0.0) {
                    var1_1 = new g(Double.valueOf(-1.0));
                    break;
                }
                for (var10_6 = (int)Math.min((double)this.r(), var4_10); var10_6 >= 0; --var10_6) {
                    if (!this.v(var10_6) || !z5.z((n)this.p(var10_6), (n)var1_1)) continue;
                    var1_1 = new g(Double.valueOf(var10_6));
                    break block22;
                }
                var1_1 = new g(Double.valueOf(-1.0));
                break;
            }
            case 5: {
                z5.x((String)"forEach", (int)1, (List)var3_3);
                var3_3 = var2_2.u((n)var3_3.get(0));
                if (var3_3 instanceof o) {
                    if (var17_9.size() == 0) break;
                    z5.l((e)this, (h.h)var2_2, (o)((o)var3_3), null, null);
                    break;
                }
                throw new IllegalArgumentException("Callback should be a method");
            }
            case 4: {
                if (var3_3.isEmpty()) {
                    var1_1 = new e();
                    break;
                }
                var11_5 = (int)z5.a((double)var2_2.u((n)var3_3.get(0)).i());
                if (var11_5 < 0) {
                    var10_6 = Math.max(0, this.r() + var11_5);
                } else {
                    var10_6 = var11_5;
                    if (var11_5 > this.r()) {
                        var10_6 = this.r();
                    }
                }
                var12_15 = this.r();
                var1_1 = new e();
                if (var3_3.size() > 1) {
                    var13_17 = Math.max(0, (int)z5.a((double)var2_2.u((n)var3_3.get(1)).i()));
                    if (var13_17 > 0) {
                        for (var11_5 = var10_6; var11_5 < Math.min(var12_15, var10_6 + var13_17); ++var11_5) {
                            var1_1.q(this.p(var10_6));
                            this.t(var10_6);
                        }
                    }
                    if (var3_3.size() <= 2) break;
                    for (var11_5 = 2; var11_5 < var3_3.size(); ++var11_5) {
                        var16_7 = var2_2.u((n)var3_3.get(var11_5));
                        if (!(var16_7 instanceof h)) {
                            var13_17 = var10_6 + var11_5 - 2;
                            if (var13_17 >= 0) {
                                if (var13_17 >= this.r()) {
                                    while (true) {
                                        break;
                                    }
                                } else {
                                    var12_15 = (Integer)var17_9.lastKey();
                                    while (true) {
                                        if (var12_15 < var13_17) ** continue;
                                        var15_8 = (n)var17_9.get(var12_15);
                                        if (var15_8 != null) {
                                            this.u(var12_15 + 1, (n)var15_8);
                                            var17_9.remove(var12_15);
                                        }
                                        --var12_15;
                                    }
                                }
                                this.u(var13_17, (n)var16_7);
                                continue;
                            }
                            throw new IllegalArgumentException(a.k((String)"Invalid value index: ", (int)var13_17));
                        }
                        throw new IllegalArgumentException("Failed to parse elements to add");
                    }
                } else {
                    for (var11_5 = var10_6; var11_5 < var12_15; ++var11_5) {
                        var1_1.q(this.p(var11_5));
                        this.u(var11_5, null);
                    }
                }
                break;
            }
            case 3: {
                var1_1 = z5.m((e)this, (h.h)var2_2, (ArrayList)var3_3, (boolean)true);
                break;
            }
            case 2: {
                z5.x((String)"filter", (int)1, (List)var3_3);
                var1_1 = var2_2.u((n)var3_3.get(0));
                if (var1_1 instanceof o) {
                    if (var17_9.size() == 0) {
                        var1_1 = new e();
                        break;
                    }
                    var3_3 = (e)this.h();
                    var2_2 = z5.l((e)this, (h.h)var2_2, (o)((o)var1_1), null, (Boolean)Boolean.TRUE);
                    var1_1 = new e();
                    var2_2 = var2_2.w();
                    while (var2_2.hasNext()) {
                        var1_1.q(var3_3.p((Integer)var2_2.next()));
                    }
                    break;
                }
                throw new IllegalArgumentException("Callback should be a method");
            }
            case 1: {
                var1_1 = var15_8 = (e)this.h();
                if (var3_3.isEmpty()) break;
                var3_3 = var3_3.iterator();
                block65: while (true) {
                    var1_1 = var15_8;
                    if (!var3_3.hasNext()) break block22;
                    var1_1 = var2_2.u((n)var3_3.next());
                    if (var1_1 instanceof h) break;
                    var10_6 = var15_8.r();
                    if (var1_1 instanceof e) {
                        var17_9 = (e)var1_1;
                        var16_7 = var17_9.w();
                        while (true) {
                            if (!var16_7.hasNext()) continue block65;
                            var1_1 = (Integer)var16_7.next();
                            var15_8.u(var1_1.intValue() + var10_6, var17_9.p(var1_1.intValue()));
                        }
                    }
                    var15_8.u(var10_6, (n)var1_1);
                }
                throw new IllegalStateException("Failed evaluation of arguments");
            }
            case 0: {
                z5.x((String)"toString", (int)0, (List)var3_3);
                var1_1 = new p(this.s(","));
            }
        }
        return var1_1;
    }

    public final n p(int n2) {
        if (n2 < this.r()) {
            n n3;
            if (this.v(n2) && (n3 = (n)this.s.get(n2)) != null) {
                return n3;
            }
            return n.c;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    public final void q(n n2) {
        this.u(this.r(), n2);
    }

    public final int r() {
        TreeMap treeMap = this.s;
        if (treeMap.isEmpty()) {
            return 0;
        }
        return (Integer)treeMap.lastKey() + 1;
    }

    public final String s(String string) {
        String string2 = string;
        if (string == null) {
            string2 = "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        if (!this.s.isEmpty()) {
            for (int k = 0; k < this.r(); ++k) {
                string = this.p(k);
                stringBuilder.append(string2);
                if (string instanceof t || string instanceof l) continue;
                stringBuilder.append(string.f());
            }
            stringBuilder.delete(0, string2.length());
        }
        return stringBuilder.toString();
    }

    public final void t(int n2) {
        TreeMap treeMap = this.s;
        int n3 = (Integer)treeMap.lastKey();
        if (n2 <= n3 && n2 >= 0) {
            treeMap.remove(n2);
            int n4 = n2;
            if (n2 == n3) {
                if (!treeMap.containsKey(--n2) && n2 >= 0) {
                    treeMap.put(n2, n.c);
                }
                return;
            }
            while (++n4 <= (Integer)treeMap.lastKey()) {
                n n5 = (n)treeMap.get(n4);
                if (n5 == null) continue;
                treeMap.put(n4 - 1, n5);
                treeMap.remove(n4);
            }
        }
    }

    public final String toString() {
        return this.s(",");
    }

    public final void u(int n2, n n3) {
        if (n2 <= 32468) {
            if (n2 >= 0) {
                TreeMap treeMap = this.s;
                Integer n4 = n2;
                if (n3 == null) {
                    treeMap.remove(n4);
                    return;
                }
                treeMap.put(n4, n3);
                return;
            }
            throw new IndexOutOfBoundsException(a.k((String)"Out of bounds index: ", (int)n2));
        }
        throw new IllegalStateException("Array too large");
    }

    public final boolean v(int n2) {
        TreeMap treeMap;
        if (n2 >= 0 && n2 <= (Integer)(treeMap = this.s).lastKey()) {
            return treeMap.containsKey(n2);
        }
        throw new IndexOutOfBoundsException(a.k((String)"Out of bounds index: ", (int)n2));
    }

    public final Iterator w() {
        return this.s.keySet().iterator();
    }

    public final ArrayList x() {
        ArrayList<n> arrayList = new ArrayList<n>(this.r());
        for (int k = 0; k < this.r(); ++k) {
            arrayList.add(this.p(k));
        }
        return arrayList;
    }
}
