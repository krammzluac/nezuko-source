/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a6.b
 *  android.graphics.Rect
 *  android.graphics.RectF
 *  android.graphics.Region
 *  android.os.Bundle
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Parcelable
 *  android.os.SystemClock
 *  android.util.Log
 *  android.view.View
 *  android.view.View$OnAttachStateChangeListener
 *  android.view.accessibility.AccessibilityEvent
 *  android.view.accessibility.AccessibilityManager
 *  android.view.accessibility.AccessibilityNodeInfo
 *  androidx.compose.ui.platform.a0
 *  androidx.compose.ui.platform.b0
 *  androidx.compose.ui.platform.c0
 *  androidx.compose.ui.platform.d0
 *  androidx.compose.ui.platform.d2
 *  androidx.compose.ui.platform.e0
 *  androidx.compose.ui.platform.f0
 *  androidx.compose.ui.platform.j1
 *  androidx.compose.ui.platform.t
 *  androidx.compose.ui.platform.v
 *  androidx.compose.ui.platform.w
 *  androidx.recyclerview.widget.p0
 *  b7.a
 *  c7.e
 *  d7.a
 *  e7.c
 *  g1.i0
 *  g1.n
 *  g1.q1
 *  i.f
 *  i1.a
 *  i1.d
 *  i1.e
 *  i1.f
 *  i1.k
 *  i1.n
 *  i1.q
 *  i7.a
 *  i7.c
 *  i7.f
 *  i8.d
 *  k1.c
 *  k1.j
 *  k1.x
 *  k1.y
 *  o.c
 *  o.l
 *  p.d0
 *  q4.a
 *  r0.c
 *  r0.d
 *  r2.c
 *  u7.b
 *  u7.c
 *  v4.d
 *  w4.c6
 *  y6.e
 *  y6.l
 *  z6.l
 *  z6.o
 *  z6.r
 */
package androidx.compose.ui.platform;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.a0;
import androidx.compose.ui.platform.b0;
import androidx.compose.ui.platform.c0;
import androidx.compose.ui.platform.d0;
import androidx.compose.ui.platform.d2;
import androidx.compose.ui.platform.e0;
import androidx.compose.ui.platform.f0;
import androidx.compose.ui.platform.j1;
import androidx.compose.ui.platform.t;
import androidx.compose.ui.platform.v;
import androidx.compose.ui.platform.w;
import androidx.recyclerview.widget.p0;
import g1.i0;
import g1.q1;
import i1.k;
import i1.n;
import i1.q;
import i7.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import k1.c;
import k1.j;
import k1.x;
import k1.y;
import q4.a;
import s4.h;
import s7.z;
import u7.b;
import v4.d;
import w4.c6;
import y6.e;
import y6.l;
import z6.o;
import z6.r;

public final class h0
extends r2.c {
    public static final int[] G = new int[]{2131296272, 2131296273, 2131296284, 2131296295, 2131296298, 2131296299, 2131296300, 2131296301, 2131296302, 2131296303, 2131296274, 2131296275, 2131296276, 2131296277, 2131296278, 2131296279, 2131296280, 2131296281, 2131296282, 2131296283, 2131296285, 2131296286, 2131296287, 2131296288, 2131296289, 2131296290, 2131296291, 2131296292, 2131296293, 2131296294, 2131296296, 2131296297};
    public final LinkedHashMap A;
    public c0 B;
    public boolean C;
    public final androidx.activity.b D;
    public final ArrayList E;
    public final p.d0 F;
    public final AndroidComposeView d;
    public int e;
    public final AccessibilityManager f;
    public final v g;
    public final w h;
    public List i;
    public final Handler j;
    public final p0 k;
    public int l;
    public final o.l m;
    public final o.l n;
    public int o;
    public Integer p;
    public final o.c q;
    public final u7.c r;
    public boolean s;
    public b0 t;
    public Map u;
    public final o.c v;
    public final HashMap w;
    public final HashMap x;
    public final String y;
    public final String z;

    public h0(AndroidComposeView androidComposeView) {
        v4.d.m((Object)((Object)androidComposeView), (String)"view");
        this.d = androidComposeView;
        this.e = Integer.MIN_VALUE;
        Object object = androidComposeView.getContext().getSystemService("accessibility");
        v4.d.k((Object)object, (String)"null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        object = (AccessibilityManager)object;
        this.f = object;
        this.g = new v(this);
        this.h = new w(this);
        this.i = object.getEnabledAccessibilityServiceList(-1);
        this.j = new Handler(Looper.getMainLooper());
        this.k = new p0(3, (Object)new a0(this));
        this.l = Integer.MIN_VALUE;
        this.m = new o.l();
        this.n = new o.l();
        this.o = -1;
        this.q = new o.c();
        this.r = s7.z.b(-1, null, 6);
        this.s = true;
        this.u = object = z6.r.s;
        this.v = new o.c();
        this.w = new HashMap();
        this.x = new HashMap();
        this.y = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.z = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.A = new LinkedHashMap();
        this.B = new c0(androidComposeView.getSemanticsOwner().a(), (Map)object);
        androidComposeView.addOnAttachStateChangeListener((View.OnAttachStateChangeListener)new i.f(2, (Object)this));
        this.D = new androidx.activity.b(8, (Object)this);
        this.E = new ArrayList();
        this.F = new p.d0(16, (Object)this);
    }

    public static /* synthetic */ void A(h0 h02, int n, int n2, Integer n3, int n4) {
        if ((n4 & 4) != 0) {
            n3 = null;
        }
        h02.z(n, n2, n3, null);
    }

    public static final void H(ArrayList arrayList, LinkedHashMap linkedHashMap, h0 h02, boolean bl, k object) {
        arrayList.add(object);
        i1.f f2 = object.g();
        q q2 = i1.n.l;
        boolean bl2 = v4.d.c((Object)((Boolean)a6.b.w((i1.f)f2, (q)q2)), (Object)Boolean.FALSE);
        boolean bl3 = ((k)object).b;
        if (bl2 || !v4.d.c((Object)((Boolean)a6.b.w((i1.f)object.g(), (q)q2)), (Object)Boolean.TRUE) && !object.g().b(i1.n.f) && !object.g().b(i1.e.d)) {
            object = object.f(bl3 ^ true, false);
            int n2 = object.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                h0.H(arrayList, linkedHashMap, h02, bl, (k)object.get(i2));
            }
        } else {
            linkedHashMap.put(((k)object).g, h02.G(z6.o.T0((Collection)object.f(bl3 ^ true, false)), bl));
        }
    }

    public static CharSequence I(CharSequence charSequence) {
        CharSequence charSequence2 = charSequence;
        if (charSequence != null) {
            if (charSequence.length() == 0) {
                charSequence2 = charSequence;
            } else {
                int n2 = charSequence.length();
                int n3 = 100000;
                if (n2 <= 100000) {
                    charSequence2 = charSequence;
                } else {
                    n2 = n3;
                    if (Character.isHighSurrogate(charSequence.charAt(99999))) {
                        n2 = n3;
                        if (Character.isLowSurrogate(charSequence.charAt(100000))) {
                            n2 = 99999;
                        }
                    }
                    charSequence2 = charSequence.subSequence(0, n2);
                    v4.d.k((Object)charSequence2, (String)"null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
                }
            }
        }
        return charSequence2;
    }

    public static String r(k object) {
        c c2 = null;
        List list = null;
        if (object == null) {
            return null;
        }
        object = object.f;
        q q2 = i1.n.a;
        if (object.b(q2)) {
            return a.O((List)((List)object.d(q2)));
        }
        if (object.b(i1.e.g)) {
            c2 = (c)a6.b.w((i1.f)object, (q)i1.n.s);
            object = list;
            if (c2 != null) {
                object = c2.s;
            }
            return object;
        }
        list = (List)a6.b.w((i1.f)object, (q)i1.n.r);
        object = c2;
        if (list != null) {
            list = (c)z6.o.F0((List)list);
            object = c2;
            if (list != null) {
                object = ((c)list).s;
            }
        }
        return object;
    }

    public static final boolean u(i1.d d2, float f2) {
        i7.a a2 = d2.a;
        boolean bl = f2 < 0.0f && ((Number)a2.invoke()).floatValue() > 0.0f || f2 > 0.0f && ((Number)a2.invoke()).floatValue() < ((Number)d2.b.invoke()).floatValue();
        return bl;
    }

    public static final boolean v(i1.d d2) {
        i7.a a2 = d2.a;
        float f2 = ((Number)a2.invoke()).floatValue();
        boolean bl = d2.c;
        bl = f2 > 0.0f && !bl || ((Number)a2.invoke()).floatValue() < ((Number)d2.b.invoke()).floatValue() && bl;
        return bl;
    }

    public static final boolean w(i1.d d2) {
        i7.a a2 = d2.a;
        float f2 = ((Number)a2.invoke()).floatValue();
        float f3 = ((Number)d2.b.invoke()).floatValue();
        boolean bl = d2.c;
        bl = f2 < f3 && !bl || ((Number)a2.invoke()).floatValue() > 0.0f && bl;
        return bl;
    }

    public final void B(int n2, int n3, String string) {
        AccessibilityEvent accessibilityEvent = this.m(this.x(n2), 32);
        accessibilityEvent.setContentChangeTypes(n3);
        if (string != null) {
            accessibilityEvent.getText().add(string);
        }
        this.y(accessibilityEvent);
    }

    public final void C(int n2) {
        b0 b02 = this.t;
        if (b02 != null) {
            k k2 = b02.a;
            if (n2 != k2.g) {
                return;
            }
            if (SystemClock.uptimeMillis() - b02.f <= 1000L) {
                AccessibilityEvent accessibilityEvent = this.m(this.x(k2.g), 131072);
                accessibilityEvent.setFromIndex(b02.d);
                accessibilityEvent.setToIndex(b02.e);
                accessibilityEvent.setAction(b02.b);
                accessibilityEvent.setMovementGranularity(b02.c);
                accessibilityEvent.getText().add(h0.r(k2));
                this.y(accessibilityEvent);
            }
        }
        this.t = null;
    }

    public final void D(k k2, c0 object) {
        Object object2;
        LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<Integer>();
        int n2 = 0;
        List list = k2.f(false, true);
        int n3 = list.size();
        int n4 = 0;
        while (true) {
            object2 = k2.c;
            if (n4 >= n3) break;
            k k3 = (k)list.get(n4);
            if (this.q().containsKey(k3.g)) {
                LinkedHashSet linkedHashSet2 = ((c0)object).c;
                int n5 = k3.g;
                if (!linkedHashSet2.contains(n5)) {
                    this.t((i0)object2);
                    return;
                }
                linkedHashSet.add(n5);
            }
            ++n4;
        }
        object = ((c0)object).c.iterator();
        while (object.hasNext()) {
            if (linkedHashSet.contains(((Number)object.next()).intValue())) continue;
            this.t((i0)object2);
            return;
        }
        object = k2.f(false, true);
        n3 = object.size();
        for (n4 = n2; n4 < n3; ++n4) {
            k2 = (k)object.get(n4);
            if (!this.q().containsKey(k2.g)) continue;
            object2 = this.A.get(k2.g);
            v4.d.j((Object)object2);
            this.D(k2, (c0)object2);
        }
    }

    public final void E(i0 i02, o.c c2) {
        int n2;
        Object object;
        if (!i02.u()) {
            return;
        }
        if (this.d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(i02)) {
            return;
        }
        q1 q12 = object = s4.h.J(i02);
        if (object == null) {
            q12 = j1.l((i0)i02, (t)androidx.compose.ui.platform.t.G);
            object = q12 != null ? s4.h.J((i0)q12) : null;
            q12 = object;
            if (object == null) {
                return;
            }
        }
        object = q12;
        if (!g1.h.i((q1)q12).t) {
            i02 = j1.l((i0)i02, (t)androidx.compose.ui.platform.t.F);
            object = q12;
            if (i02 != null) {
                i02 = s4.h.J(i02);
                object = q12;
                if (i02 != null) {
                    object = i02;
                }
            }
        }
        if (!c2.add((Object)(n2 = g1.h.q((g1.n)object).t))) {
            return;
        }
        h0.A(this, this.x(n2), 2048, 1, 8);
    }

    public final boolean F(k object, int n2, int n3, boolean bl) {
        Object object2 = i1.e.f;
        Object object3 = object.f;
        boolean bl2 = object3.b(object2);
        int n4 = 0;
        boolean bl3 = false;
        if (bl2 && j1.d((k)object)) {
            object = (f)((i1.a)object3.d((q)object2)).b;
            if (object != null) {
                bl3 = (Boolean)object.invoke((Object)n2, (Object)n3, (Object)bl);
            }
            return bl3;
        }
        if (n2 == n3 && n3 == this.o) {
            return false;
        }
        String string = h0.r(object);
        if (string == null) {
            return false;
        }
        if (n2 < 0 || n2 != n3 || n3 > string.length()) {
            n2 = -1;
        }
        this.o = n2;
        n2 = n4;
        if (string.length() > 0) {
            n2 = 1;
        }
        n3 = object.g;
        n4 = this.x(n3);
        object3 = null;
        object = n2 != 0 ? Integer.valueOf(this.o) : null;
        object2 = n2 != 0 ? Integer.valueOf(this.o) : null;
        if (n2 != 0) {
            object3 = string.length();
        }
        this.y(this.n(n4, (Integer)object, (Integer)object2, (Integer)object3, string));
        this.C(n3);
        return true;
    }

    public final ArrayList G(ArrayList object, boolean bl) {
        int n2;
        Object object2;
        Object object3;
        int n3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        b7.a a2 = new ArrayList();
        int n4 = object.size();
        for (n3 = 0; n3 < n4; ++n3) {
            h0.H(a2, linkedHashMap, this, bl, (k)object.get(n3));
        }
        ArrayList<e> arrayList = new ArrayList<e>();
        int n5 = v4.d.K(a2);
        if (n5 >= 0) {
            n3 = 0;
            object = a2;
            while (true) {
                block11: {
                    object3 = (k)object.get(n3);
                    if (n3 != 0) {
                        object2 = object3.e();
                        r0.d d2 = object3.e();
                        n2 = v4.d.K(arrayList);
                        if (n2 >= 0) {
                            n4 = 0;
                            while (true) {
                                r0.d d3 = (r0.d)((e)arrayList.get((int)n4)).s;
                                float f2 = d3.b;
                                float f3 = d3.d;
                                if (f2 < f3) {
                                    float f4 = ((r0.d)object2).b;
                                    a2 = object;
                                    float f5 = d2.d;
                                    if (f4 < f5 && Math.max(((Number)Float.valueOf(f2)).floatValue(), ((Number)Float.valueOf(f4)).floatValue()) < Math.min(((Number)Float.valueOf(f3)).floatValue(), ((Number)Float.valueOf(f5)).floatValue())) {
                                        arrayList.set(n4, new e((Object)new r0.d(Math.max(d3.a, 0.0f), Math.max(d3.b, f4), Math.min(d3.c, Float.POSITIVE_INFINITY), Math.min(f3, f5)), ((e)arrayList.get((int)n4)).t));
                                        ((List)((e)arrayList.get((int)n4)).t).add(object3);
                                        object = a2;
                                        break block11;
                                    }
                                }
                                object = a2 = object;
                                if (n4 == n2) break;
                                ++n4;
                                object = a2;
                            }
                        }
                    }
                    arrayList.add(new e((Object)object3.e(), (Object)v4.d.V((Object[])new k[]{object3})));
                }
                if (n3 == n5) break;
                ++n3;
            }
        }
        z6.l.z0(arrayList, (Comparator)c6.c((i7.c[])new i7.c[]{androidx.compose.ui.platform.t.H, androidx.compose.ui.platform.t.I}));
        a2 = new ArrayList();
        n5 = arrayList.size();
        for (n3 = 0; n3 < n5; ++n3) {
            object2 = (e)arrayList.get(n3);
            object3 = (List)((e)object2).t;
            object = c6.c((i7.c[])new i7.c[]{androidx.compose.ui.platform.t.B, androidx.compose.ui.platform.t.C, androidx.compose.ui.platform.t.D, androidx.compose.ui.platform.t.E});
            if (bl) {
                object = c6.c((i7.c[])new i7.c[]{androidx.compose.ui.platform.t.x, androidx.compose.ui.platform.t.y, androidx.compose.ui.platform.t.z, androidx.compose.ui.platform.t.A});
            }
            z6.l.z0((List)object3, (Comparator)new f0(0, (Object)new e0(object, 0, (Object)i0.f0)));
            object2 = (List)((e)object2).t;
            n2 = object2.size();
            for (n4 = 0; n4 < n2; ++n4) {
                object3 = (k)object2.get(n4);
                object = (List)linkedHashMap.get(object3.g);
                object = object != null ? (Collection)object : v4.d.V((Object[])new k[]{object3});
                a2.addAll(object);
            }
        }
        return a2;
    }

    public final p0 b(View view) {
        v4.d.m((Object)view, (String)"host");
        return this.k;
    }

    /*
     * Unable to fully structure code
     */
    public final void j(int var1_1, AccessibilityNodeInfo var2_2, String var3_3, Bundle var4_4) {
        block17: {
            block20: {
                block21: {
                    block22: {
                        block19: {
                            block18: {
                                var18_5 = (d2)this.q().get(var1_1);
                                if (var18_5 == null || (var18_5 = var18_5.a) == null) break block17;
                                var19_6 = h0.r((k)var18_5);
                                if (!v4.d.c((Object)var3_3, (Object)this.y)) break block18;
                                var4_4 = (Integer)this.w.get(var1_1);
                                if (var4_4 != null) lbl-1000:
                                // 2 sources

                                {
                                    while (true) {
                                        var2_2.getExtras().putInt(var3_3, var4_4.intValue());
                                        ** GOTO lbl117
                                        break;
                                    }
                                }
                                break block17;
                            }
                            if (!v4.d.c((Object)var3_3, (Object)this.z)) break block19;
                            var4_4 = (Integer)this.x.get(var1_1);
                            if (var4_4 != null) {
                                ** continue;
                            }
                            break block17;
                        }
                        var20_8 = var18_5.f;
                        var21_7 = i1.e.a;
                        if (!var20_8.b((q)var21_7) || var4_4 == null || !v4.d.c((Object)var3_3, (Object)"android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) break block20;
                        var10_9 = var4_4.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
                        var11_10 = var4_4.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
                        if (var11_10 <= 0 || var10_9 < 0 || var10_9 >= (var1_1 = var19_6 != null ? var19_6.length() : 0x7FFFFFFF)) break block21;
                        var19_6 = new ArrayList<E>();
                        var4_4 = (i7.c)((i1.a)var20_8.d((q)var21_7)).b;
                        var4_4 = var4_4 != null ? (Boolean)var4_4.invoke(var19_6) : null;
                        if (!v4.d.c((Object)var4_4, (Object)Boolean.TRUE)) break block22;
                        var19_6 = (x)var19_6.get(0);
                        var20_8 = new ArrayList<E>();
                        for (var1_1 = 0; var1_1 < var11_10; ++var1_1) {
                            block23: {
                                var12_16 = var10_9 + var1_1;
                                if (var12_16 >= var19_6.a.a.s.length()) {
                                    var20_8.add(null);
                                    continue;
                                }
                                var21_7 = var19_6.b;
                                var4_4 = var21_7.a;
                                if (var12_16 < 0 || var12_16 >= var4_4.a.s.length()) break block23;
                                var4_4 = var21_7.h;
                                var4_4 = (j)var4_4.get(a6.b.q((int)var12_16, (ArrayList)var4_4));
                                var21_7 = var4_4.a;
                                var9_15 = var4_4.b;
                                var12_16 = v4.d.u((int)var12_16, (int)var9_15, (int)var4_4.c) - var9_15;
                                var21_7 = var21_7.d;
                                var22_20 = var21_7.d;
                                var9_15 = var22_20.getLineForOffset(var12_16);
                                var8_14 = var21_7.e(var9_15);
                                var7_13 = var21_7.d(var9_15);
                                var9_15 = var22_20.getParagraphDirection(var9_15) == 1 ? 1 : 0;
                                var17_19 = var22_20.isRtlCharAt(var12_16);
                                if (var9_15 != 0 && !var17_19) {
                                    var6_12 = var21_7.f(var12_16, false);
                                    var5_11 = var21_7.f(var12_16 + 1, true);
                                } else if (var9_15 != 0 && var17_19) {
                                    var5_11 = var21_7.g(var12_16, false);
                                    var6_12 = var21_7.g(var12_16 + 1, true);
                                } else if (var17_19) {
                                    var5_11 = var21_7.f(var12_16, false);
                                    var6_12 = var21_7.f(var12_16 + 1, true);
                                } else {
                                    var6_12 = var21_7.g(var12_16, false);
                                    var5_11 = var21_7.g(var12_16 + 1, true);
                                }
                                var21_7 = new RectF(var6_12, var8_14, var5_11, var7_13);
                                var7_13 = var21_7.left;
                                var6_12 = var21_7.top;
                                var8_14 = var21_7.right;
                                var5_11 = var21_7.bottom;
                                var13_17 = s7.z.f(0.0f, var4_4.f);
                                var21_7 = new r0.d(r0.c.c((long)var13_17) + var7_13, r0.c.d((long)var13_17) + var6_12, r0.c.c((long)var13_17) + var8_14, r0.c.d((long)var13_17) + var5_11);
                                var4_4 = var18_5.b();
                                if (var4_4 == null) ** GOTO lbl-1000
                                if (!var4_4.m()) {
                                    var4_4 = null;
                                }
                                if (var4_4 != null) {
                                    var13_17 = var4_4.x(r0.c.b);
                                } else lbl-1000:
                                // 2 sources

                                {
                                    var13_17 = r0.c.b;
                                }
                                var21_7 = var21_7.f(var13_17);
                                var4_4 = var18_5.d();
                                var4_4 = !(var21_7.c <= var4_4.a || var4_4.c <= var21_7.a || var21_7.d <= var4_4.b || var4_4.d <= var21_7.b) ? var21_7.d((r0.d)var4_4) : null;
                                if (var4_4 != null) {
                                    var13_17 = s7.z.f(var4_4.a, var4_4.b);
                                    var21_7 = this.d;
                                    var13_17 = var21_7.r(var13_17);
                                    var15_18 = var21_7.r(s7.z.f(var4_4.c, var4_4.d));
                                    var4_4 = new RectF(r0.c.c((long)var13_17), r0.c.d((long)var13_17), r0.c.c((long)var15_18), r0.c.d((long)var15_18));
                                } else {
                                    var4_4 = null;
                                }
                                var20_8.add(var4_4);
                                continue;
                            }
                            var2_2 = new StringBuilder("offset(");
                            var2_2.append(var12_16);
                            var2_2.append(") is out of bounds [0, ");
                            var2_2.append(var4_4.a.s.length());
                            var2_2.append(')');
                            throw new IllegalArgumentException(var2_2.toString().toString());
                        }
                        var2_2.getExtras().putParcelableArray(var3_3, (Parcelable[])var20_8.toArray(new RectF[0]));
                        break block17;
                    }
                    return;
                }
                Log.e((String)"AccessibilityDelegate", (String)"Invalid arguments for accessibility character locations");
                return;
            }
            var18_5 = i1.n.q;
            if (var20_8.b((q)var18_5) && var4_4 != null && v4.d.c((Object)var3_3, (Object)"androidx.compose.ui.semantics.testTag") && (var4_4 = (String)a6.b.w((i1.f)var20_8, (q)var18_5)) != null) {
                var2_2.getExtras().putCharSequence(var3_3, (CharSequence)var4_4);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object k(c7.e var1_1) {
        block19: {
            block22: {
                block21: {
                    block20: {
                        if (!(var1_1 instanceof d0)) ** GOTO lbl-1000
                        var5_2 = (d0)var1_1;
                        var2_6 = var5_2.x;
                        if ((var2_6 & -2147483648) != 0) {
                            var5_2.x = var2_6 + -2147483648;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var5_2 = new d0(this, (c7.e)var1_1);
                        }
                        var10_7 = var5_2.v;
                        var11_8 = d7.a.s;
                        var2_6 = var5_2.x;
                        if (var2_6 != 0) {
                            if (var2_6 != 1) {
                                if (var2_6 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                var8_9 = var5_2.u;
                                var7_10 = var5_2.t;
                                var6_11 /* !! */  = var5_2.s;
                                var1_1 = var6_11 /* !! */ ;
                                try {
                                    c6.w((Object)var10_7);
                                    var1_1 = var7_10;
                                    var7_10 = var5_2;
                                }
                                catch (Throwable var5_3) {
                                    break block19;
                                }
                                while (true) {
                                    var9_14 /* !! */  = var1_1;
                                    break block20;
                                    break;
                                }
                            }
                            var8_9 = var5_2.u;
                            var6_11 /* !! */  = var5_2.t;
                            var9_14 /* !! */  = var5_2.s;
                            var1_1 = var9_14 /* !! */ ;
                            {
                                c6.w((Object)var10_7);
                                var7_10 = var5_2;
                                var5_2 = var9_14 /* !! */ ;
                                var9_14 /* !! */  = var10_7;
                                break block21;
                            }
                        }
                        c6.w((Object)var10_7);
                        try {
                            var9_14 /* !! */  = new o.c();
                            var1_1 = this.r;
                            var1_1.getClass();
                            var8_9 = new b((u7.c)var1_1);
                            var6_11 /* !! */  = this;
                            var7_10 = var5_2;
                        }
                        catch (Throwable var5_4) {
                            ** continue;
                        }
                    }
                    var1_1 = var6_11 /* !! */ ;
                    {
                        var7_10.s = var6_11 /* !! */ ;
                        var1_1 = var6_11 /* !! */ ;
                        var7_10.t = var9_14 /* !! */ ;
                        var1_1 = var6_11 /* !! */ ;
                        var7_10.u = var8_9;
                        var1_1 = var6_11 /* !! */ ;
                        var7_10.x = 1;
                        var1_1 = var6_11 /* !! */ ;
                        var5_2 = var8_9.b((e7.c)var7_10);
                        if (var5_2 == var11_8) {
                            return var11_8;
                        }
                        var1_1 = var9_14 /* !! */ ;
                        var9_14 /* !! */  = var5_2;
                        var5_2 = var6_11 /* !! */ ;
                        var6_11 /* !! */  = var1_1;
                    }
                }
                var1_1 = var5_2;
                {
                    if (!((Boolean)var9_14 /* !! */ ).booleanValue()) break block22;
                    var1_1 = var5_2;
                    var8_9.c();
                    var1_1 = var5_2;
                    var4_13 = var5_2.s();
                    var9_14 /* !! */  = var5_2.q;
                    if (!var4_13) ** GOTO lbl93
                    var1_1 = var5_2;
                }
                {
                    var3_12 = var9_14 /* !! */ .u;
                    for (var2_6 = 0; var2_6 < var3_12; ++var2_6) {
                        var1_1 = var5_2;
                        var10_7 = var9_14 /* !! */ .t[var2_6];
                        var1_1 = var5_2;
                        v4.d.j((Object)var10_7);
                        var1_1 = var5_2;
                        var5_2.E((i0)var10_7, var6_11 /* !! */ );
                    }
                    var1_1 = var5_2;
                }
                {
                    var6_11 /* !! */ .clear();
                    var1_1 = var5_2;
                    if (!var5_2.C) {
                        var1_1 = var5_2;
                        var5_2.C = true;
                        var1_1 = var5_2;
                        var5_2.j.post((Runnable)var5_2.D);
                    }
lbl93:
                    // 4 sources

                    var1_1 = var5_2;
                    var9_14 /* !! */ .clear();
                    var1_1 = var5_2;
                    var7_10.s = var5_2;
                    var1_1 = var5_2;
                    var7_10.t = var6_11 /* !! */ ;
                    var1_1 = var5_2;
                    var7_10.u = var8_9;
                    var1_1 = var5_2;
                    var7_10.x = 2;
                    var1_1 = var5_2;
                    var9_14 /* !! */  = s7.z.x(100L, (c7.e)var7_10);
                    var1_1 = var6_11 /* !! */ ;
                    var6_11 /* !! */  = var5_2;
                    if (var9_14 /* !! */  != var11_8) ** continue;
                    return var11_8;
                }
            }
            var5_2.q.clear();
            return y6.l.a;
lbl112:
            // 1 sources

            while (true) {
                var1_1 = this;
                break;
            }
        }
        var1_1.q.clear();
        throw var5_5;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean l(boolean bl, int n2, long l2) {
        q q2;
        boolean bl2;
        Object object = this.q().values();
        v4.d.m(object, (String)"currentSemanticsNodes");
        boolean bl3 = r0.c.a((long)l2, (long)r0.c.d);
        boolean bl4 = bl2 = false;
        if (bl3) return bl4;
        if (Float.isNaN(r0.c.c((long)l2))) throw new IllegalStateException("Offset argument contained a NaN value.".toString());
        if (Float.isNaN(r0.c.d((long)l2))) throw new IllegalStateException("Offset argument contained a NaN value.".toString());
        if (bl) {
            q2 = i1.n.o;
        } else {
            if (bl) throw new RuntimeException();
            q2 = i1.n.n;
        }
        object = (Iterable)object;
        if (object.isEmpty()) {
            return bl2;
        }
        object = object.iterator();
        while (true) {
            bl4 = bl2;
            if (!object.hasNext()) return bl4;
            d2 d22 = (d2)object.next();
            Rect rect = d22.b;
            v4.d.m((Object)rect, (String)"<this>");
            float f2 = rect.left;
            float f3 = rect.top;
            float f4 = rect.right;
            float f5 = rect.bottom;
            if (!(r0.c.c((long)l2) >= f2) || !(r0.c.c((long)l2) < f4) || !(r0.c.d((long)l2) >= f3) || !(r0.c.d((long)l2) < f5) || (d22 = (i1.d)a6.b.w((i1.f)d22.a.g(), (q)q2)) == null) continue;
            bl = d22.c;
            int n3 = bl ? -n2 : n2;
            rect = d22.a;
            if (n2 == 0 && bl || n3 < 0 ? ((Number)rect.invoke()).floatValue() > 0.0f : ((Number)rect.invoke()).floatValue() < ((Number)d22.b.invoke()).floatValue()) return true;
        }
    }

    public final AccessibilityEvent m(int n2, int n3) {
        AccessibilityEvent accessibilityEvent = AccessibilityEvent.obtain((int)n3);
        v4.d.l((Object)accessibilityEvent, (String)"obtain(eventType)");
        accessibilityEvent.setEnabled(true);
        accessibilityEvent.setClassName((CharSequence)"android.view.View");
        AndroidComposeView androidComposeView = this.d;
        accessibilityEvent.setPackageName((CharSequence)androidComposeView.getContext().getPackageName());
        accessibilityEvent.setSource((View)androidComposeView, n2);
        androidComposeView = (d2)this.q().get(n2);
        if (androidComposeView != null) {
            accessibilityEvent.setPassword(((d2)androidComposeView).a.g().b(i1.n.w));
        }
        return accessibilityEvent;
    }

    public final AccessibilityEvent n(int n2, Integer n3, Integer n4, Integer n5, CharSequence charSequence) {
        AccessibilityEvent accessibilityEvent = this.m(n2, 8192);
        if (n3 != null) {
            accessibilityEvent.setFromIndex(((Number)n3).intValue());
        }
        if (n4 != null) {
            accessibilityEvent.setToIndex(((Number)n4).intValue());
        }
        if (n5 != null) {
            accessibilityEvent.setItemCount(((Number)n5).intValue());
        }
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
        return accessibilityEvent;
    }

    public final int o(k k2) {
        k2 = k2.f;
        q q2 = i1.n.a;
        if (!k2.b(q2) && k2.b(q2 = i1.n.t)) {
            return (int)(0xFFFFFFFFL & ((y)k2.d((q)q2)).a);
        }
        return this.o;
    }

    public final int p(k k2) {
        k2 = k2.f;
        q q2 = i1.n.a;
        if (!k2.b(q2) && k2.b(q2 = i1.n.t)) {
            return (int)(((y)k2.d((q)q2)).a >> 32);
        }
        return this.o;
    }

    public final Map q() {
        if (this.s) {
            this.s = false;
            Object object = this.d.getSemanticsOwner();
            v4.d.m((Object)object, (String)"<this>");
            Object object2 = object.a();
            object = new LinkedHashMap();
            Object object3 = ((k)object2).c;
            if (((i0)object3).K && object3.u()) {
                object3 = new Region();
                r0.d d3 = object2.d();
                object3.set(new Rect(i8.d.X((float)d3.a), i8.d.X((float)d3.b), i8.d.X((float)d3.c), i8.d.X((float)d3.d)));
                j1.o((Region)object3, (k)object2, (LinkedHashMap)object, (k)object2);
            }
            this.u = object;
            object2 = this.w;
            ((HashMap)object2).clear();
            object3 = this.x;
            ((HashMap)object3).clear();
            object = (d2)this.q().get(-1);
            object = object != null ? ((d2)object).a : null;
            v4.d.j((Object)object);
            boolean bl = j1.e((k)object);
            boolean bl2 = ((k)object).b;
            int n2 = 1;
            object = this.G(z6.o.T0((Collection)object.f(bl2 ^ true, false)), bl);
            int n3 = v4.d.K((List)object);
            if (1 <= n3) {
                while (true) {
                    int n4 = ((k)((ArrayList)object).get((int)(n2 - 1))).g;
                    int n5 = ((k)((ArrayList)object).get((int)n2)).g;
                    ((HashMap)object2).put(n4, n5);
                    ((HashMap)object3).put(n5, n4);
                    if (n2 == n3) break;
                    ++n2;
                }
            }
        }
        return this.u;
    }

    public final boolean s() {
        boolean bl;
        block3: {
            block2: {
                if (!this.f.isEnabled()) break block2;
                List list = this.i;
                v4.d.l((Object)list, (String)"enabledServices");
                boolean bl2 = ((Collection)list).isEmpty();
                bl = true;
                if (bl2 ^ true) break block3;
            }
            bl = false;
        }
        return bl;
    }

    public final void t(i0 i02) {
        if (this.q.add((Object)i02)) {
            i02 = y6.l.a;
            this.r.k((Object)i02);
        }
    }

    public final int x(int n2) {
        int n3 = n2;
        if (n2 == this.d.getSemanticsOwner().a().g) {
            n3 = -1;
        }
        return n3;
    }

    public final boolean y(AccessibilityEvent accessibilityEvent) {
        if (!this.s()) {
            return false;
        }
        AndroidComposeView androidComposeView = this.d;
        return androidComposeView.getParent().requestSendAccessibilityEvent((View)androidComposeView, accessibilityEvent);
    }

    public final boolean z(int n2, int n3, Integer n4, List list) {
        if (n2 != Integer.MIN_VALUE && this.s()) {
            AccessibilityEvent accessibilityEvent = this.m(n2, n3);
            if (n4 != null) {
                accessibilityEvent.setContentChangeTypes(n4.intValue());
            }
            if (list != null) {
                accessibilityEvent.setContentDescription((CharSequence)a.O((List)list));
            }
            return this.y(accessibilityEvent);
        }
        return false;
    }
}
