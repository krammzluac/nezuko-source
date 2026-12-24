/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a0.s
 *  a2.a
 *  a6.b
 *  android.app.Activity
 *  android.app.Application$ActivityLifecycleCallbacks
 *  android.content.Context
 *  android.os.Build$VERSION
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.accessibility.AccessibilityEvent
 *  android.view.inputmethod.InputMethodManager
 *  androidx.activity.l
 *  androidx.activity.m
 *  androidx.activity.o
 *  androidx.appcompat.widget.Toolbar
 *  androidx.compose.ui.platform.c0
 *  androidx.compose.ui.platform.c2
 *  androidx.compose.ui.platform.d2
 *  androidx.compose.ui.platform.g0
 *  androidx.compose.ui.platform.j1
 *  androidx.lifecycle.h0
 *  androidx.lifecycle.n
 *  c5.d
 *  com.nezukosamp.game.ui.UI
 *  com.nezukosamp.game.ui.widgets.adapter.DialogAdapter
 *  com.nvidia.devtech.NvEventQueueActivity
 *  com.nvidia.devtech.c
 *  com.wardrumstudios.utils.WarMedia
 *  g1.h1
 *  g1.j1
 *  g1.k1
 *  g4.b
 *  h2.g
 *  h2.h
 *  h2.i
 *  i1.a
 *  i1.c
 *  i1.d
 *  i1.e
 *  i1.f
 *  i1.k
 *  i1.n
 *  i1.q
 *  i7.a
 *  i7.c
 *  j.j
 *  k1.c
 *  k1.y
 *  l6.a
 *  m6.a
 *  m6.c
 *  o.c
 *  q4.a
 *  v4.d
 *  v5.e
 *  v5.l
 *  v6.e
 */
package androidx.activity;

import a0.s;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.inputmethod.InputMethodManager;
import androidx.activity.l;
import androidx.activity.m;
import androidx.activity.o;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.c0;
import androidx.compose.ui.platform.c2;
import androidx.compose.ui.platform.d2;
import androidx.compose.ui.platform.g0;
import androidx.compose.ui.platform.h0;
import androidx.compose.ui.platform.j1;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.nezukosamp.game.ui.UI;
import com.nezukosamp.game.ui.widgets.adapter.DialogAdapter;
import com.nvidia.devtech.NvEventQueueActivity;
import com.wardrumstudios.utils.WarMedia;
import g1.h1;
import g1.k1;
import h2.g;
import h2.h;
import h2.i;
import i1.f;
import i1.k;
import i1.n;
import i1.q;
import j.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import k1.c;
import k1.y;
import q4.a;
import v4.d;
import v6.e;

public final class b
implements Runnable {
    public final int s;
    public final Object t;

    public /* synthetic */ b(int n, Object object) {
        this.s = n;
        this.t = object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void run() {
        var1_1 = this.s;
        var21_2 = 0;
        switch (var1_1) {
            default: {
                WarMedia.A((WarMedia)((WarMedia)this.t));
                return;
            }
            case 20: {
                NvEventQueueActivity.l((NvEventQueueActivity)((NvEventQueueActivity)this.t));
                return;
            }
            case 19: {
                var12_3 = (e)this.t;
                var12_3.y.notifyItemChanged(var12_3.s);
                return;
            }
            case 18: {
                ((DialogAdapter)this.t).updateSizes();
                return;
            }
            case 17: {
                UI.m((UI)((UI)this.t));
                return;
            }
            case 16: {
                var15_16 = (l6.a)this.t;
                var12_4 = l6.a.m;
                var15_16.getClass();
                var14_19 = l6.a.m;
                synchronized (var14_19) {
                    var12_4 = var15_16.a;
                    var12_4.a();
                    var16_23 = g4.b.a((Context)var12_4.a);
                    {
                        catch (Throwable var12_5) {
                            ** GOTO lbl58
                        }
                        try {
                            var13_27 = var15_16.c.h();
                            var12_4 = m6.c.t;
                            var17_36 = var13_27.b;
                            if (var17_36 == var12_4) ** GOTO lbl41
                            var12_4 = var13_27;
                            if (var17_36 != m6.c.s) ** GOTO lbl48
lbl41:
                            // 2 sources

                            var12_4 = var15_16.f(var13_27);
                            var17_36 = var15_16.c;
                            var13_27 = var13_27.a();
                            var13_27.a = var12_4;
                            var13_27.h(m6.c.u);
                            var12_4 = var13_27.f();
                            var17_36.g((m6.a)var12_4);
lbl48:
                            // 2 sources

                            if (var16_23 == null) ** GOTO lbl50
                        }
                        catch (Throwable var12_6) {}
                        var16_23.A();
lbl50:
                        // 2 sources

                        // MONITOREXIT @DISABLED, blocks:[8, 9, 31, 15] lbl50 : MonitorExitStatement: MONITOREXIT : var14_19
                        var15_16.i((m6.a)var12_4);
                        var15_16.i.execute((Runnable)new com.nvidia.devtech.c((Object)var15_16, false, 2));
                        return;
                        if (var16_23 == null) throw var12_6;
                        {
                            var16_23.A();
                            throw var12_6;
                        }
                    }
lbl58:
                    // 1 sources

                    throw var12_5;
                }
            }
            case 15: {
                var12_7 = (v5.l)this.t;
                var9_39 = var12_7.h.isPopupShowing();
                var12_7.t(var9_39);
                var12_7.m = var9_39;
                return;
            }
            case 14: {
                ((v5.e)this.t).t(true);
                return;
            }
            case 13: {
                var12_8 = (c5.d)this.t;
                var12_8.c = false;
                var14_20 = (SideSheetBehavior)var12_8.e;
                var13_28 = var14_20.i;
                if (var13_28 != null && var13_28.f()) {
                    var12_8.a(var12_8.b);
                    return;
                }
                if (var14_20.h != 2) return;
                var14_20.r(var12_8.b);
                return;
            }
            case 11: {
                var13_29 = (androidx.lifecycle.h0)this.t;
                var12_9 = androidx.lifecycle.h0.A;
                d.m((Object)var13_29, (String)"this$0");
                if (var13_29.t == 0) {
                    var13_29.u = true;
                    var13_29.x.e(androidx.lifecycle.n.ON_PAUSE);
                }
                if (var13_29.s != 0) return;
                if (var13_29.u == false) return;
                var13_29.x.e(androidx.lifecycle.n.ON_STOP);
                var13_29.v = true;
                return;
            }
            case 10: {
                var12_10 = (View)this.t;
                ((InputMethodManager)var12_10.getContext().getSystemService("input_method")).showSoftInput(var12_10, 0);
                return;
            }
            case 9: {
                var12_11 = (Activity)this.t;
                var1_1 = g.b;
                if (var12_11.isFinishing() != false) return;
                var2_41 = Build.VERSION.SDK_INT;
                if (var2_41 >= 28) {
                    var13_30 = i.a;
                    var12_11.recreate();
                    return;
                }
                var13_31 = i.a;
                var1_1 = var2_41 != 26 && var2_41 != 27 ? 0 : 1;
                var16_24 = i.f;
                if (var1_1 != 0 && var16_24 == null || i.e == null && i.d == null) break;
                try {
                    var18_43 = i.c.get(var12_11);
                    if (var18_43 == null || (var17_37 = i.b.get(var12_11)) == null) break;
                    var14_21 = var12_11.getApplication();
                    var15_17 = new h(var12_11);
                    var14_21.registerActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks)var15_17);
                    var13_31 = i.g;
                    var19_45 /* !! */  = new j((Object)var15_17, var18_43, 1);
                    var13_31.post((Runnable)var19_45 /* !! */ );
                    if (var2_41 != 26 && var2_41 != 27) ** GOTO lbl123
                    ** GOTO lbl128
                }
                catch (Throwable var13_35) {
                    break;
                }
lbl123:
                // 1 sources

                try {
                    var12_11.recreate();
                    ** GOTO lbl-1000
                }
                catch (Throwable var16_25) {
                    ** GOTO lbl135
                }
lbl128:
                // 1 sources

                var19_45 /* !! */  = Boolean.FALSE;
                var16_24.invoke(var17_37, new Object[]{var18_43, null, null, var21_2, var19_45 /* !! */ , null, null, var19_45 /* !! */ , var19_45 /* !! */ });
lbl-1000:
                // 2 sources

                {
                    var16_24 = new j((Object)var14_21, (Object)var15_17, 2);
                    var13_31.post((Runnable)var16_24);
                    return;
lbl135:
                    // 1 sources

                    var17_37 = new j((Object)var14_21, (Object)var15_17, 2);
                    var13_31.post((Runnable)var17_37);
                    throw var16_25;
                }
            }
            case 8: {
                var19_46 = (h0)this.t;
                var12_12 = h0.G;
                d.m((Object)var19_46, (String)"this$0");
                var20_47 = var19_46.d;
                h1.a((g1.j1)var20_47);
                var19_46.D(var20_47.getSemanticsOwner().a(), var19_46.B);
                var13_32 = var19_46.q();
                d.m((Object)var13_32, (String)"newSemanticsNodes");
                var22_48 = var19_46.E;
                var12_12 = new ArrayList<E>(var22_48);
                var22_48.clear();
                var23_49 = var13_32.keySet().iterator();
                block34: while (true) {
                    var9_40 = var23_49.hasNext();
                    var14_22 /* !! */  = var19_46.A;
                    if (!var9_40) break;
                    var1_1 = ((Number)var23_49.next()).intValue();
                    var15_18 = (c0)var14_22 /* !! */ .get(var1_1);
                    if (var15_18 == null) continue;
                    var14_22 /* !! */  = (d2)var13_32.get(var1_1);
                    var14_22 /* !! */  = var14_22 /* !! */  != null ? var14_22 /* !! */ .a : null;
                    d.j((Object)var14_22 /* !! */ );
                    var16_26 = var14_22 /* !! */ .f;
                    var24_57 = var16_26.iterator();
                    var2_42 = 0;
                    block35: while (true) {
                        var9_40 = var24_57.hasNext();
                        var25_58 = var15_18.b;
                        if (!var9_40) ** GOTO lbl393
                        var26_59 = (Map.Entry)var24_57.next();
                        var17_38 = var26_59.getKey();
                        if (!d.c((Object)var17_38, (Object)(var27_60 = n.n)) && !d.c(var26_59.getKey(), (Object)n.o)) ** GOTO lbl181
                        var17_38 = j1.k((int)var1_1, (ArrayList)var12_12);
                        if (var17_38 != null) {
                            var3_50 = 0;
                        } else {
                            var17_38 = new c2(var1_1, var22_48);
                            var3_50 = 1;
                        }
                        var22_48.add(var17_38);
                        if (var3_50 != 0) ** GOTO lbl188
lbl181:
                        // 2 sources

                        if (!d.c(var26_59.getValue(), (Object)a6.b.w((f)var25_58, (q)((q)var26_59.getKey())))) ** GOTO lbl188
lbl182:
                        // 7 sources

                        while (true) {
                            var3_50 = var1_1;
lbl184:
                            // 3 sources

                            while (true) {
                                var3_50 = var1_1;
                                var17_38 = var12_12;
                                ** GOTO lbl354
                                break;
                            }
                            break;
                        }
lbl188:
                        // 2 sources

                        if (!d.c((Object)(var17_38 = (q)var26_59.getKey()), (Object)(var18_44 = n.d))) ** GOTO lbl195
                        var17_38 = var26_59.getValue();
                        d.k((Object)var17_38, (String)"null cannot be cast to non-null type kotlin.String");
                        var17_38 = (String)var17_38;
                        if (var25_58.b((q)var18_44)) {
                            var19_46.B(var1_1, 8, (String)var17_38);
                        }
                        ** GOTO lbl182
lbl195:
                        // 1 sources

                        if (!d.c((Object)var17_38, (Object)n.b) && !d.c((Object)var17_38, (Object)n.v)) ** GOTO lbl199
                        h0.A(var19_46, var19_46.x(var1_1), 2048, 64, 8);
                        h0.A(var19_46, var19_46.x(var1_1), 2048, var21_2, 8);
                        ** GOTO lbl182
lbl199:
                        // 1 sources

                        if (!d.c((Object)var17_38, (Object)n.c)) ** GOTO lbl203
                        h0.A(var19_46, var19_46.x(var1_1), 2048, 64, 8);
                        h0.A(var19_46, var19_46.x(var1_1), 2048, var21_2, 8);
                        ** GOTO lbl182
lbl203:
                        // 1 sources

                        var18_44 = n.u;
                        if (!d.c((Object)var17_38, (Object)var18_44)) ** GOTO lbl229
                        var17_38 = (i1.c)a6.b.w((f)var14_22 /* !! */ .g(), (q)n.p);
                        if (var17_38 == null || !i1.c.a((int)var17_38.a, (int)4)) ** GOTO lbl226
                        if (!d.c((Object)a6.b.w((f)var14_22 /* !! */ .g(), (q)var18_44), (Object)Boolean.TRUE)) ** GOTO lbl222
                        var25_58 = var19_46.m(var19_46.x(var1_1), 4);
                        var18_44 = new k(var14_22 /* !! */ .a, true);
                        var17_38 = (List)a6.b.w((f)var18_44.g(), (q)n.a);
                        var17_38 = var17_38 != null ? a.O((List)var17_38) : null;
                        var18_44 = (List)a6.b.w((f)var18_44.g(), (q)n.r);
                        var18_44 = var18_44 != null ? a.O((List)var18_44) : null;
                        if (var17_38 != null) {
                            var25_58.setContentDescription((CharSequence)var17_38);
                        }
                        if (var18_44 != null) {
                            var25_58.getText().add(var18_44);
                        }
                        var19_46.y((AccessibilityEvent)var25_58);
                        ** GOTO lbl182
lbl222:
                        // 1 sources

                        var3_50 = var19_46.x(var1_1);
lbl223:
                        // 2 sources

                        while (true) {
                            h0.A(var19_46, var3_50, 2048, var21_2, 8);
                            ** GOTO lbl182
                            break;
                        }
lbl226:
                        // 1 sources

                        h0.A(var19_46, var19_46.x(var1_1), 2048, 64, 8);
                        var3_50 = var19_46.x(var1_1);
                        ** continue;
lbl229:
                        // 1 sources

                        if (d.c((Object)var17_38, (Object)n.a)) {
                            var3_50 = var19_46.x(var1_1);
                            var17_38 = var26_59.getValue();
                            d.k((Object)var17_38, (String)"null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            var19_46.z(var3_50, 2048, 4, (List)var17_38);
                            ** continue;
                        }
                        var29_62 = n.s;
                        var9_40 = d.c((Object)var17_38, (Object)var29_62);
                        var18_44 = "";
                        if (!var9_40) ** GOTO lbl292
                        if (!var16_26.b(i1.e.g)) ** GOTO lbl289
                        var17_38 = (c)a6.b.w((f)var25_58, (q)var29_62);
                        if (var17_38 == null) {
                            var17_38 = "";
                        }
                        var18_44 = (c)a6.b.w((f)var16_26, (q)var29_62);
                        if (var18_44 == null) {
                            var18_44 = "";
                        }
                        var25_58 = h0.I((CharSequence)var18_44);
                        var8_55 = var17_38.length();
                        var7_54 = var18_44.length();
                        var3_50 = var8_55 > var7_54 ? var7_54 : var8_55;
                        for (var4_51 = 0; var4_51 < var3_50 && var17_38.charAt(var4_51) == var18_44.charAt(var4_51); ++var4_51) {
                        }
                        var6_53 = 0;
                        var5_52 = var3_50;
                        for (var3_50 = var6_53; var3_50 < var5_52 - var4_51 && var17_38.charAt(var8_55 - 1 - var3_50) == var18_44.charAt(var7_54 - 1 - var3_50); ++var3_50) {
                        }
                        var26_59 = var15_18.a;
                        var27_60 = var26_59.f;
                        var18_44 = i1.e.g;
                        var5_52 = var27_60.b((q)var18_44) != false && (var28_61 = var26_59.g()).b(var27_60 = n.w) == false && var14_22 /* !! */ .g().b(var27_60) != false ? 1 : 0;
                        var6_53 = var26_59.f.b((q)var18_44) != false && (var26_59 = var26_59.g()).b((q)(var18_44 = n.w)) != false && var14_22 /* !! */ .g().b((q)var18_44) == false ? 1 : 0;
                        if (var5_52 == 0 && var6_53 == 0) {
                            var18_44 = var19_46.m(var19_46.x(var1_1), 16);
                            var18_44.setFromIndex(var4_51);
                            var18_44.setRemovedCount(var8_55 - var3_50 - var4_51);
                            var18_44.setAddedCount(var7_54 - var3_50 - var4_51);
                            var18_44.setBeforeText((CharSequence)var17_38);
                            var18_44.getText().add(var25_58);
                        } else {
                            var18_44 = var19_46.n(var19_46.x(var1_1), var21_2, var21_2, var7_54, (CharSequence)var25_58);
                        }
                        var18_44.setClassName((CharSequence)"android.widget.EditText");
                        var19_46.y((AccessibilityEvent)var18_44);
                        if (var5_52 != 0) ** GOTO lbl282
                        var17_38 = var12_12;
                        if (var6_53 != 0) ** GOTO lbl282
lbl278:
                        // 3 sources

                        while (true) {
                            var3_50 = var1_1;
                            var12_12 = var17_38;
                            ** GOTO lbl184
                            break;
                        }
lbl282:
                        // 2 sources

                        var10_56 = ((y)var16_26.d((q)n.t)).a;
                        var18_44.setFromIndex((int)(var10_56 >> 32));
                        var18_44.setToIndex((int)(var10_56 & 0xFFFFFFFFL));
                        var19_46.y((AccessibilityEvent)var18_44);
                        var17_38 = var12_12;
                        ** GOTO lbl278
lbl289:
                        // 1 sources

                        h0.A(var19_46, var19_46.x(var1_1), 2048, 2, 8);
                        var17_38 = var12_12;
                        ** continue;
lbl292:
                        // 1 sources

                        var28_61 = n.t;
                        var9_40 = d.c((Object)var17_38, (Object)var28_61);
                        var4_51 = var14_22 /* !! */ .g;
                        if (var9_40) {
                            var25_58 = (c)a6.b.w((f)var16_26, (q)var29_62);
                            var17_38 = var18_44;
                            if (var25_58 != null && (var17_38 = var25_58.s) == null) {
                                var17_38 = var18_44;
                            }
                            var18_44 = (y)var16_26.d(var28_61);
                            var7_54 = var19_46.x(var1_1);
                            var10_56 = var18_44.a;
                            var8_55 = (int)(var10_56 >> 32);
                            var6_53 = (int)(var10_56 & 0xFFFFFFFFL);
                            var5_52 = var17_38.length();
                            var17_38 = h0.I((CharSequence)var17_38);
                            var3_50 = var1_1;
                            var19_46.y(var19_46.n(var7_54, var8_55, var6_53, var5_52, (CharSequence)var17_38));
                            var19_46.C(var4_51);
                            ** continue;
                        }
                        var3_50 = var1_1;
                        if (!d.c((Object)var17_38, (Object)var27_60) && !d.c((Object)var17_38, (Object)n.o)) ** GOTO lbl327
                        var19_46.t(var14_22 /* !! */ .c);
                        var17_38 = j1.k((int)var3_50, (ArrayList)var22_48);
                        d.j((Object)var17_38);
                        var17_38.w = (i1.d)a6.b.w((f)var16_26, (q)var27_60);
                        var17_38.x = (i1.d)a6.b.w((f)var16_26, (q)n.o);
                        if (!var17_38.t.contains(var17_38)) {
                            var17_38 = var12_12;
                        } else {
                            var25_58 = var19_46.d.getSnapshotObserver();
                            var18_44 = new g0(var19_46, (c2)var17_38);
                            var25_58.a((k1)var17_38, (i7.c)var19_46.F, (i7.a)var18_44);
                            var17_38 = var12_12;
                        }
                        ** GOTO lbl354
lbl327:
                        // 1 sources

                        if (!d.c((Object)var17_38, (Object)n.k)) ** GOTO lbl336
                        var17_38 = var26_59.getValue();
                        d.k((Object)var17_38, (String)"null cannot be cast to non-null type kotlin.Boolean");
                        if (((Boolean)var17_38).booleanValue()) {
                            var19_46.y(var19_46.m(var19_46.x(var4_51), 8));
                        }
                        h0.A(var19_46, var19_46.x(var4_51), 2048, var21_2, 8);
                        var17_38 = var12_12;
                        ** GOTO lbl354
lbl336:
                        // 1 sources

                        var27_60 = i1.e.o;
                        if (!d.c((Object)var17_38, (Object)var27_60)) break;
                        var18_44 = (List)var16_26.d(var27_60);
                        if ((var25_58 = (List)a6.b.w((f)var25_58, (q)var27_60)) == null) ** GOTO lbl361
                        var17_38 = new LinkedHashSet<E>();
                        if (var18_44.size() > 0) {
                            a2.a.v(var18_44.get(0));
                            throw null;
                        }
                        var18_44 = new LinkedHashSet<E>();
                        if (var25_58.size() > 0) {
                            a2.a.v(var25_58.get(0));
                            throw null;
                        }
                        if (var17_38.containsAll((Collection<?>)var18_44) && var18_44.containsAll((Collection<?>)var17_38)) {
                            var2_42 = 0;
                            var17_38 = var12_12;
                        } else {
                            var2_42 = 1;
                            var17_38 = var12_12;
                        }
lbl354:
                        // 8 sources

                        while (true) {
                            var12_12 = var16_26;
                            var12_12 = var14_22 /* !! */ ;
                            var12_12 = var13_32;
                            var12_12 = var17_38;
                            var17_38 = var15_18;
                            continue block35;
                            break;
                        }
lbl361:
                        // 1 sources

                        var17_38 = var12_12;
                        if (!(((Collection)var18_44).isEmpty() ^ true)) ** GOTO lbl354
                        while (true) {
                            var1_1 = var3_50;
                            var17_38 = var16_26;
                            var17_38 = var14_22 /* !! */ ;
                            var17_38 = var13_32;
                            var17_38 = var15_18;
                            var2_42 = 1;
                            continue block35;
                            break;
                        }
                        break;
                    }
                    if (!(var26_59.getValue() instanceof i1.a)) ** continue;
                    var17_38 = var26_59.getValue();
                    d.k((Object)var17_38, (String)"null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                    var17_38 = (i1.a)var17_38;
                    var18_44 = a6.b.w((f)var25_58, (q)((q)var26_59.getKey()));
                    if (var17_38 != var18_44) ** GOTO lbl380
                    while (true) {
                        var2_42 = 1;
                        ** GOTO lbl390
                        break;
                    }
lbl380:
                    // 1 sources

                    if (var18_44 instanceof i1.a) ** GOTO lbl384
lbl381:
                    // 3 sources

                    while (true) {
                        var2_42 = 0;
                        ** GOTO lbl390
                        break;
                    }
lbl384:
                    // 1 sources

                    var18_44 = (i1.a)var18_44;
                    var25_58 = var18_44.a;
                    if (!d.c((Object)var17_38.a, (Object)var25_58)) ** GOTO lbl381
                    var18_44 = var18_44.b;
                    if (((var17_38 = var17_38.b) != null || var18_44 == null) && (var17_38 == null || var18_44 != null)) ** continue;
                    ** continue;
lbl390:
                    // 2 sources

                    var2_42 ^= 1;
                    var17_38 = var12_12;
                    ** continue;
lbl393:
                    // 1 sources

                    if (var2_42 == 0) {
                        var16_26 = var25_58.iterator();
                        do {
                            if (!var16_26.hasNext()) continue block34;
                            var15_18 = (Map.Entry)var16_26.next();
                        } while (var14_22 /* !! */ .g().b((q)var15_18.getKey()));
                    } else if (var2_42 == 0) continue;
                    h0.A(var19_46, var19_46.x(var1_1), 2048, var21_2, 8);
                }
                var16_26 = new o.c();
                var13_32 = var19_46.v;
                var15_18 = var13_32.iterator();
                while (var15_18.hasNext()) {
                    var17_38 = (Integer)var15_18.next();
                    var12_12 = (d2)var19_46.q().get(var17_38);
                    var12_12 = var12_12 != null ? (Object)var12_12.a : null;
                    if (var12_12 != null && var12_12.g().b(n.d)) continue;
                    var16_26.add(var17_38);
                    d.l((Object)var17_38, (String)"id");
                    var1_1 = var17_38.intValue();
                    var12_12 = (c0)var14_22 /* !! */ .get(var17_38);
                    var12_12 = var12_12 != null && (var12_12 = var12_12.b) != null ? (String)a6.b.w((f)var12_12, (q)n.d) : null;
                    var19_46.B(var1_1, 32, (String)var12_12);
                }
                var2_42 = var16_26.u;
                for (var1_1 = 0; var1_1 < var2_42; ++var1_1) {
                    var13_32.remove(var16_26.t[var1_1]);
                }
                var14_22 /* !! */ .clear();
                var15_18 = var19_46.q().entrySet().iterator();
                while (true) {
                    if (!var15_18.hasNext()) {
                        var19_46.B = new c0(var20_47.getSemanticsOwner().a(), var19_46.q());
                        var19_46.C = false;
                        return;
                    }
                    var12_12 = var15_18.next();
                    var17_38 = ((d2)var12_12.getValue()).a.g();
                    if (var17_38.b((q)(var16_26 = n.d)) && var13_32.add(var12_12.getKey())) {
                        var19_46.B(((Number)var12_12.getKey()).intValue(), 16, (String)((d2)var12_12.getValue()).a.f.d((q)var16_26));
                    }
                    var14_22 /* !! */ .put(var12_12.getKey(), new c0(((d2)var12_12.getValue()).a, var19_46.q()));
                }
            }
            case 7: {
                var12_13 = (i7.a)this.t;
                d.m((Object)var12_13, (String)"$tmp0");
                var12_13.invoke();
                return;
            }
            case 6: {
                var12_14 = (AndroidComposeView)this.t;
                var13_33 = AndroidComposeView.H0;
                d.m((Object)var12_14, (String)"this$0");
                var12_14.C0 = false;
                var13_33 = var12_14.w0;
                d.j((Object)var13_33);
                if (var13_33.getActionMasked() != 10) throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.".toString());
                var12_14.E((MotionEvent)var13_33);
                return;
            }
            case 5: {
                a0.s.a((s)((s)this.t));
                return;
            }
            case 4: {
                ((Toolbar)this.t).o();
                return;
            }
            case 2: {
                o.a((o)((o)this.t));
                return;
            }
            case 1: {
                var13_34 = (l)this.t;
                var12_15 = var13_34.t;
                if (var12_15 == null) return;
                var12_15.run();
                var13_34.t = null;
                return;
            }
            case 0: {
                ((m)this.t).invalidateMenu();
                return;
            }
        }
        var12_11.recreate();
    }
}
