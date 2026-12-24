/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a0.a
 *  a1.d
 *  a1.g
 *  android.os.SystemClock
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.inputmethod.BaseInputConnection
 *  android.view.inputmethod.InputMethodManager
 *  androidx.compose.ui.platform.n1
 *  androidx.lifecycle.o0
 *  androidx.lifecycle.z0
 *  c0.s2
 *  d0.h
 *  e1.o
 *  e1.p0
 *  f1.c
 *  g1.c1
 *  g1.e
 *  g1.i0
 *  i7.a
 *  i7.c
 *  j7.i
 *  k1.a
 *  k3.a0
 *  k3.b0
 *  k3.o0
 *  l0.y
 *  l0.z
 *  l1.c
 *  l1.f
 *  l1.s
 *  n0.n
 *  q0.c
 *  q0.d
 *  q0.j
 *  q0.p
 *  q0.q
 *  q1.c0
 *  q1.k
 *  q1.p
 *  r0.c
 *  r0.d
 *  r7.e
 *  s.c
 *  s.f
 *  s.x1
 *  v4.d
 *  w0.e1
 *  w0.x
 *  y6.l
 */
package r;

import a1.g;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.n1;
import androidx.lifecycle.o0;
import androidx.lifecycle.z0;
import c0.s2;
import d0.h;
import e1.o;
import e1.p0;
import g1.c1;
import g1.i0;
import j7.i;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.text.BreakIterator;
import java.text.CharacterIterator;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import k1.a;
import k3.a0;
import k3.b0;
import l0.y;
import l0.z;
import l1.f;
import l1.s;
import n0.n;
import q0.j;
import q0.q;
import q1.c0;
import q1.k;
import q1.p;
import r0.c;
import r0.d;
import r7.e;
import s.x1;
import w0.e1;
import w0.x;
import y6.l;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class j0
extends i
implements i7.a {
    public final int s;
    public final Object t;

    public /* synthetic */ j0(int n, Object object) {
        this.s = n;
        this.t = object;
        super(0);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final Boolean a() {
        int n = this.s;
        boolean bl = false;
        boolean bl2 = false;
        boolean bl3 = false;
        Object object = this.t;
        switch (n) {
            default: {
                p p2 = (p)object;
                n = p2.a();
                p2.b.a((Object)(n - 1));
                if (p2.a() >= 0) {
                    if (p2.a() != 0) return bl3;
                    p2.c.getClass();
                    bl3 = true;
                    return bl3;
                }
                object = new StringBuilder("AdapterWithRefCount.decrementRefCount called too many times (refCount=");
                ((StringBuilder)object).append(p2.a());
                ((StringBuilder)object).append(')');
                throw new IllegalStateException(((StringBuilder)object).toString().toString());
            }
            case 2: {
                object = (x1)((s2)object).getValue();
                if (!((x1)object).d.e() && !((Boolean)((x1)object).g.getValue()).booleanValue()) {
                    object = ((x1)object).f;
                    bl3 = bl;
                    if (object == null) return bl3;
                    bl3 = bl;
                    if (!object.d()) return bl3;
                }
                bl3 = true;
                return bl3;
            }
            case 0: 
        }
        object = ((View)object).getParent();
        while (true) {
            bl3 = bl2;
            if (object == null) return bl3;
            bl3 = bl2;
            if (!(object instanceof ViewGroup)) return bl3;
            if ((object = (ViewGroup)object).shouldDelayChildPressedState()) {
                bl3 = true;
                return bl3;
            }
            object = object.getParent();
        }
    }

    public final List b() {
        int n3 = this.s;
        ArrayList<X509Certificate> arrayList = this.t;
        switch (n3) {
            default: {
                arrayList = ((e8.k)((Object)arrayList)).d;
                v4.d.j((Object)arrayList);
                Object object = arrayList.a();
                arrayList = new ArrayList<X509Certificate>(e.y0((Iterable)object));
                object = object.iterator();
                while (object.hasNext()) {
                    Certificate certificate = (Certificate)object.next();
                    if (certificate != null) {
                        arrayList.add((X509Certificate)certificate);
                        continue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                }
                return arrayList;
            }
            case 26: 
        }
        return arrayList;
    }

    public final Object invoke() {
        Object object = l.a;
        int n3 = this.s;
        Object object2 = this.t;
        switch (n3) {
            default: {
                return this.b();
            }
            case 26: {
                return this.b();
            }
            case 25: {
                return object2;
            }
            case 24: {
                object = (a0)object2;
                object.getClass();
                object2 = ((a0)object).u;
                return new b0(((a0)object).a, (k3.o0)object2);
            }
            case 23: {
                return o0.e((z0)((z0)object2));
            }
            case 22: {
                return new BaseInputConnection(((c0)object2).a, false);
            }
            case 21: {
                return this.a();
            }
            case 20: {
                object = ((k)object2).a.getContext().getSystemService("input_method");
                v4.d.k((Object)object, (String)"null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                return (InputMethodManager)object;
            }
            case 19: {
                return new f(((s)object2).d);
            }
            case 18: {
                object2 = (a)object2;
                object = ((a)object2).a.g.getTextLocale();
                v4.d.l((Object)object, (String)"paragraphIntrinsics.textPaint.textLocale");
                CharSequence charSequence = ((a)object2).d.h();
                object2 = new Object();
                n3 = charSequence.length();
                if (charSequence.length() >= 0) {
                    if (n3 >= 0 && n3 <= charSequence.length()) {
                        object = BreakIterator.getWordInstance((Locale)object);
                        v4.d.l((Object)object, (String)"getWordInstance(locale)");
                        Math.max(0, -50);
                        Math.min(charSequence.length(), n3 + 50);
                        ((BreakIterator)object).setText((CharacterIterator)new l1.c(charSequence, n3));
                        return object2;
                    }
                    throw new IllegalArgumentException("input end index is outside the CharSequence".toString());
                }
                throw new IllegalArgumentException("input start index is outside the CharSequence".toString());
            }
            case 16: {
                this.invoke();
                return object;
            }
            case 15: {
                this.invoke();
                return object;
            }
            case 14: {
                this.invoke();
                return object;
            }
            case 13: {
                this.invoke();
                return object;
            }
            case 12: {
                this.invoke();
                return object;
            }
            case 11: {
                this.invoke();
                return object;
            }
            case 10: {
                switch (n3) {
                    default: {
                        object = ((g)object2).i();
                        break;
                    }
                    case 9: {
                        object = ((a1.d)object2).b;
                    }
                }
                return object;
            }
            case 9: {
                switch (n3) {
                    default: {
                        object = ((g)object2).i();
                        break;
                    }
                    case 9: {
                        object = ((a1.d)object2).b;
                    }
                }
                return object;
            }
            case 8: {
                this.invoke();
                return object;
            }
            case 7: {
                this.invoke();
                return object;
            }
            case 6: {
                this.invoke();
                return object;
            }
            case 5: {
                this.invoke();
                return object;
            }
            case 4: {
                this.invoke();
                return object;
            }
            case 3: {
                this.invoke();
                return object;
            }
            case 2: {
                return this.a();
            }
            case 1: {
                this.invoke();
                return object;
            }
            case 0: 
        }
        return this.a();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void invoke() {
        var1_1 = this.s;
        var2_2 = 0;
        switch (var1_1) {
            default: {
                ((n1)this.t).getClass();
                return;
            }
            case 16: {
                var7_3 = (AndroidComposeView)this.t;
                var6_10 = var7_3.w0;
                if (var6_10 == null) return;
                var1_1 = var6_10.getActionMasked();
                if (var1_1 != 7 && var1_1 != 9) {
                    return;
                }
                var7_3.x0 = SystemClock.uptimeMillis();
                var7_3.post((Runnable)var7_3.A0);
                return;
            }
            case 15: {
                ((i7.c)this.t).invoke((Object)c1.R);
                return;
            }
            case 14: {
                var6_11 = ((c1)this.t).A;
                if (var6_11 == null) return;
                var6_11.p0();
                return;
            }
            case 13: {
                var6_12 = ((i0)this.t).Q;
                var6_12.k.F = true;
                var6_12 = var6_12.l;
                if (var6_12 == null) return;
                var6_12.D = true;
                return;
            }
            case 12: {
                var7_4 = (f1.e)this.t;
                var7_4.f = false;
                var6_13 = new HashSet<E>();
                var9_20 = var7_4.d;
                var4_24 = var9_20.u;
                var11_26 = var7_4.e;
                if (var4_24 > 0) {
                    var10_29 = var9_20.s;
                    var1_1 = 0;
                    do {
                        var12_39 = (i0)var10_29[var1_1];
                        var8_34 = (f1.c)var11_26.s[var1_1];
                        var12_39 = var12_39.P.e;
                        if (var12_39.B) {
                            f1.e.b((n)var12_39, (f1.c)var8_34, (HashSet)var6_13);
                        }
                        var1_1 = var3_32 = var1_1 + 1;
                    } while (var3_32 < var4_24);
                }
                var9_20.g();
                var11_26.g();
                var8_34 = var7_4.b;
                var3_32 = var8_34.u;
                var7_4 = var7_4.c;
                if (var3_32 > 0) {
                    var11_26 = var8_34.s;
                    var1_1 = var2_2;
                    do {
                        var10_29 = (g1.e)var11_26[var1_1];
                        var9_20 = (f1.c)var7_4.s[var1_1];
                        if (var10_29.B) {
                            f1.e.b((n)var10_29, (f1.c)var9_20, (HashSet)var6_13);
                        }
                        var1_1 = var2_2 = var1_1 + 1;
                    } while (var2_2 < var3_32);
                }
                var8_34.g();
                var7_4.g();
                var6_13 = var6_13.iterator();
                while (var6_13.hasNext() != false) {
                    ((g1.e)var6_13.next()).s();
                }
                return;
            }
            case 11: {
                var6_14 = ((p0)this.t).a();
                var7_5 = var6_14.e.entrySet().iterator();
                while (true) {
                    if (!var7_5.hasNext()) {
                        var6_14 = var6_14.a;
                        if (var6_14.Q.c != false) return;
                        var6_14.H(false);
                        return;
                    }
                    ((o)var7_5.next().getValue()).d = true;
                }
            }
            case 8: {
                ((e1)this.t).h.a((Object)Boolean.TRUE);
                return;
            }
            case 7: {
                var6_15 = (x)this.t;
                var6_15.c = true;
                var6_15.e.invoke();
                return;
            }
            case 6: {
                ((q)this.t).n();
                return;
            }
            case 5: {
                var10_30 = (q0.d)this.t;
                var8_35 = ((Set)var10_30.v).iterator();
                while (var8_35.hasNext()) {
                    var7_6 = ((n)((j)var8_35.next())).s;
                    if (var7_6.B == false) throw new IllegalStateException("Check failed.".toString());
                    var6_16 /* !! */  = new n[16];
                    var9_21 = new Object();
                    var9_21.s = var6_16 /* !! */ ;
                    var9_21.u = 0;
                    var6_16 /* !! */  = var7_6.w;
                    if (var6_16 /* !! */  == null) {
                        while (true) {
                            g1.h.b((h)var9_21, (n)var7_6);
                            break;
                        }
                    } else {
                        var9_21.b((Object)var6_16 /* !! */ );
                    }
                    block28: while (var9_21.k()) {
                        var7_6 = (n)var9_21.m(var9_21.u - 1);
                        var6_16 /* !! */  = var7_6;
                        if ((var7_6.u & 1024) == 0) ** continue;
                        while (var6_16 /* !! */  != null) {
                            if ((var6_16 /* !! */ .t & 1024) != 0) {
                                if (!(var6_16 /* !! */  instanceof q)) continue block28;
                                var6_16 /* !! */  = (q)var6_16 /* !! */ ;
                                ((Set)var10_30.t).add(var6_16 /* !! */ );
                                continue block28;
                            }
                            var6_16 /* !! */  = var6_16 /* !! */ .w;
                        }
                    }
                }
                ((Set)var10_30.v).clear();
                var11_27 = new LinkedHashSet<n>();
                for (q0.c var12_40 : (Set)var10_30.u) {
                    var6_16 /* !! */  = ((n)var12_40).s;
                    var5_42 = var6_16 /* !! */ .B;
                    var8_35 = q0.p.v;
                    if (!var5_42) {
                        var6_16 /* !! */  = var8_35;
                    } else {
                        if (var5_42 == false) throw new IllegalStateException("Check failed.".toString());
                        var7_6 = new n[16];
                        var14_44 = new Object();
                        var14_44.s = var7_6;
                        var14_44.u = 0;
                        var7_6 = var6_16 /* !! */ .w;
                        if (var7_6 == null) {
                            g1.h.b((h)var14_44, var6_16 /* !! */ );
                        } else {
                            var14_44.b(var7_6);
                        }
                        var7_6 = null;
                        var2_2 = 1;
                        var1_1 = 0;
                        block31: while (var14_44.k()) {
                            var9_21 = (n)var14_44.m(var14_44.u - 1);
                            var6_16 /* !! */  = var9_21;
                            if ((var9_21.u & 1024) == 0) {
                                g1.h.b((h)var14_44, (n)var9_21);
                                continue;
                            }
                            while (var6_16 /* !! */  != null) {
                                if ((var6_16 /* !! */ .t & 1024) != 0) {
                                    if (!(var6_16 /* !! */  instanceof q)) continue block31;
                                    var6_16 /* !! */  = (q)var6_16 /* !! */ ;
                                    if (var7_6 != null) {
                                        var1_1 = 1;
                                    }
                                    if (((Set)var10_30.t).contains(var6_16 /* !! */ )) {
                                        var11_27.add(var6_16 /* !! */ );
                                        var2_2 = 0;
                                    }
                                    var7_6 = var6_16 /* !! */ ;
                                    continue block31;
                                }
                                var6_16 /* !! */  = var6_16 /* !! */ .w;
                            }
                        }
                        if (var2_2 == 0) continue;
                        if (var1_1 != 0) {
                            var6_16 /* !! */  = androidx.compose.ui.focus.a.p(var12_40);
                        } else {
                            var6_16 /* !! */  = var8_35;
                            if (var7_6 != null && (var6_16 /* !! */  = var7_6.C) == null) {
                                var6_16 /* !! */  = var8_35;
                            }
                        }
                    }
                    var12_40.c((q0.p)var6_16 /* !! */ );
                }
                ((Set)var10_30.u).clear();
                var7_6 = ((Set)var10_30.t).iterator();
                while (true) {
                    if (!var7_6.hasNext()) {
                        ((Set)var10_30.t).clear();
                        var11_27.clear();
                        if (((Set)var10_30.v).isEmpty() == false) throw new IllegalStateException("Check failed.".toString());
                        if (((Set)var10_30.u).isEmpty() == false) throw new IllegalStateException("Check failed.".toString());
                        if (((Set)var10_30.t).isEmpty() == false) throw new IllegalStateException("Check failed.".toString());
                        return;
                    }
                    var6_16 /* !! */  = (q)var7_6.next();
                    if (!var6_16 /* !! */ .B) continue;
                    var8_35 = var6_16 /* !! */ .C;
                    var6_16 /* !! */ .o();
                    if (v4.d.c((Object)var8_35, (Object)var6_16 /* !! */ .C) && !var11_27.contains(var6_16 /* !! */ )) continue;
                    androidx.compose.ui.focus.a.x((q)var6_16 /* !! */ );
                }
            }
            case 4: {
                do {
                    var7_7 = (z)this.t;
                    var6_17 = var7_7.f;
                    synchronized (var6_17) {
                        try {
                            if (!var7_7.c) {
                                var7_7.c = true;
                            }
                            ** GOTO lbl237
                        }
                        catch (Throwable var7_8) {
                            ** GOTO lbl-1000
                        }
                        try {
                            var8_36 /* !! */  = var7_7.f;
                            var3_33 = var8_36 /* !! */ .u;
                            if (var3_33 > 0) {
                                var10_31 = var8_36 /* !! */ .s;
                                var1_1 = 0;
                                while (true) {
                                    var11_28 = (y)var10_31[var1_1];
                                    var9_22 = var11_28.g;
                                    var4_25 = var9_22.s;
                                    for (var2_2 = 0; var2_2 < var4_25; ++var2_2) {
                                        var8_36 /* !! */  = var9_22.get(var2_2);
                                        var11_28.a.invoke((Object)var8_36 /* !! */ );
                                    }
                                    break;
                                }
                            }
                            ** GOTO lbl-1000
                        }
                        catch (Throwable var8_37) {
                            ** GOTO lbl235
                        }
                        {
                            var9_22.clear();
                            var1_1 = var2_2 = var1_1 + 1;
                            if (var2_2 < var3_33) ** continue;
                        }
lbl-1000:
                        // 2 sources

                        {
                            var7_7.c = false;
                            ** GOTO lbl237
lbl235:
                            // 1 sources

                            var7_7.c = false;
                            throw var8_37;
                        }
                    }
lbl237:
                    // 2 sources

                } while (z.a((z)((z)this.t)));
                return;
lbl-1000:
                // 1 sources

                {
                    throw var7_8;
                }
            }
            case 3: {
                var6_18 = (a0.a)this.t;
                var5_43 = (Boolean)var6_18.h.getValue();
                var6_18.h.a((Object)(var5_43 ^ true));
                return;
            }
            case 1: 
        }
        var6_19 = (s.f)this.t;
        var7_9 = var6_19.w;
        while (var7_9.a.k()) {
            var9_23 = var7_9.a;
            if (var9_23.j() != false) throw new NoSuchElementException("MutableVector is empty.");
            var1_1 = var9_23.u;
            var8_38 = (d)((s.c)var9_23.s[var1_1 - 1]).a.invoke();
            if (var8_38 != null && !c.a((long)var6_19.i(var8_38, var6_19.B), (long)c.b)) break;
            ((s.c)var9_23.m((int)(var9_23.u - 1))).b.resumeWith((Object)l.a);
        }
        if (var6_19.A && (var7_9 = var6_19.e()) != null && c.a((long)var6_19.i((d)var7_9, var6_19.B), (long)c.b)) {
            var6_19.A = false;
        }
        var6_19.D.d = s.f.d((s.f)var6_19);
    }
}
