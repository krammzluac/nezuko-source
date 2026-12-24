/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a0.a0
 *  a2.a
 *  a6.b
 *  android.annotation.SuppressLint
 *  android.content.Context
 *  android.content.res.Configuration
 *  android.graphics.Canvas
 *  android.graphics.Rect
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.os.Trace
 *  android.util.Log
 *  android.util.SparseArray
 *  android.view.KeyEvent
 *  android.view.MotionEvent
 *  android.view.MotionEvent$PointerCoords
 *  android.view.MotionEvent$PointerProperties
 *  android.view.View
 *  android.view.View$MeasureSpec
 *  android.view.ViewConfiguration
 *  android.view.ViewGroup
 *  android.view.ViewStructure
 *  android.view.ViewTreeObserver$OnGlobalLayoutListener
 *  android.view.ViewTreeObserver$OnScrollChangedListener
 *  android.view.ViewTreeObserver$OnTouchModeChangeListener
 *  android.view.accessibility.AccessibilityManager
 *  android.view.animation.AnimationUtils
 *  android.view.autofill.AutofillId
 *  android.view.inputmethod.EditorInfo
 *  android.view.inputmethod.InputConnection
 *  androidx.activity.f
 *  androidx.compose.ui.input.key.OnKeyEventElement
 *  androidx.compose.ui.input.rotary.OnRotaryScrollEventElement
 *  androidx.compose.ui.platform.a1
 *  androidx.compose.ui.platform.e2
 *  androidx.compose.ui.platform.h2
 *  androidx.compose.ui.platform.j
 *  androidx.compose.ui.platform.j0
 *  androidx.compose.ui.platform.j1
 *  androidx.compose.ui.platform.k0
 *  androidx.compose.ui.platform.k1
 *  androidx.compose.ui.platform.k2
 *  androidx.compose.ui.platform.l
 *  androidx.compose.ui.platform.l0
 *  androidx.compose.ui.platform.m
 *  androidx.compose.ui.platform.n
 *  androidx.compose.ui.platform.n1
 *  androidx.compose.ui.platform.o
 *  androidx.compose.ui.platform.p
 *  androidx.compose.ui.platform.p2
 *  androidx.compose.ui.platform.q
 *  androidx.compose.ui.platform.q2
 *  androidx.compose.ui.platform.r
 *  androidx.compose.ui.platform.s
 *  androidx.compose.ui.platform.t
 *  androidx.compose.ui.platform.u
 *  androidx.compose.ui.platform.w0
 *  androidx.compose.ui.platform.x0
 *  androidx.compose.ui.platform.y0
 *  androidx.compose.ui.platform.z0
 *  androidx.emoji2.text.l
 *  androidx.lifecycle.f
 *  androidx.lifecycle.n0
 *  androidx.lifecycle.u
 *  androidx.lifecycle.v
 *  b1.e
 *  b1.o
 *  b1.t
 *  b1.u
 *  b1.x
 *  b1.y
 *  c0.c2
 *  c0.e0
 *  c0.m1
 *  c0.o2
 *  c0.v2
 *  d.g0
 *  d0.b
 *  d0.h
 *  d1.a
 *  d1.b
 *  d1.c
 *  e1.l0
 *  e1.v
 *  g1.c1
 *  g1.g1
 *  g1.h1
 *  g1.i0
 *  g1.j1
 *  g1.k0
 *  g1.l1
 *  g1.n
 *  g1.p1
 *  g1.q1
 *  g1.r1
 *  g1.s
 *  g1.t0
 *  g1.z0
 *  i1.h
 *  i1.k
 *  i1.l
 *  i1.n
 *  i1.q
 *  i7.a
 *  i7.c
 *  i8.d
 *  j6.d
 *  j7.i
 *  k1.y
 *  l0.h
 *  l0.n
 *  l0.y
 *  l0.z
 *  n0.o
 *  o0.a
 *  o0.b
 *  o0.d
 *  o0.f
 *  o0.g
 *  o0.h
 *  p1.c
 *  p1.d
 *  q0.e
 *  q0.g
 *  q0.p
 *  q0.q
 *  q1.a
 *  q1.a0
 *  q1.b
 *  q1.b0
 *  q1.c0
 *  q1.h
 *  q1.l
 *  q1.p
 *  q1.q
 *  q1.s
 *  q1.y
 *  q1.z
 *  q4.a
 *  q7.f
 *  q7.g
 *  q7.i
 *  q7.j
 *  r0.c
 *  r2.b1
 *  r2.c
 *  r2.y0
 *  r2.z0
 *  s.t
 *  s0.b
 *  s0.p
 *  s0.z
 *  t3.e
 *  t3.f
 *  u2.c
 *  v4.d
 *  w1.a
 *  w1.b
 *  w1.c
 *  w1.g
 *  w1.i
 *  x0.a
 *  y0.a
 *  y0.b
 *  y0.c
 *  y6.e
 *  y6.l
 *  z0.b
 *  z0.c
 *  z0.d
 *  z6.k
 *  z6.o
 */
package androidx.compose.ui.platform;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.focus.a;
import androidx.compose.ui.input.key.OnKeyEventElement;
import androidx.compose.ui.input.rotary.OnRotaryScrollEventElement;
import androidx.compose.ui.platform.a1;
import androidx.compose.ui.platform.e2;
import androidx.compose.ui.platform.h0;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.platform.j;
import androidx.compose.ui.platform.j0;
import androidx.compose.ui.platform.j1;
import androidx.compose.ui.platform.k0;
import androidx.compose.ui.platform.k1;
import androidx.compose.ui.platform.k2;
import androidx.compose.ui.platform.l;
import androidx.compose.ui.platform.l0;
import androidx.compose.ui.platform.m;
import androidx.compose.ui.platform.n;
import androidx.compose.ui.platform.n1;
import androidx.compose.ui.platform.o;
import androidx.compose.ui.platform.p;
import androidx.compose.ui.platform.p2;
import androidx.compose.ui.platform.q;
import androidx.compose.ui.platform.q2;
import androidx.compose.ui.platform.r;
import androidx.compose.ui.platform.s;
import androidx.compose.ui.platform.t;
import androidx.compose.ui.platform.u;
import androidx.compose.ui.platform.w0;
import androidx.compose.ui.platform.x0;
import androidx.compose.ui.platform.y0;
import androidx.compose.ui.platform.z0;
import androidx.lifecycle.f;
import androidx.lifecycle.n0;
import b1.x;
import c0.c2;
import c0.e0;
import c0.m1;
import c0.o2;
import c0.v2;
import com.google.android.gms.internal.measurement.r4;
import d.g0;
import g1.c1;
import g1.g1;
import g1.h;
import g1.h1;
import g1.i0;
import g1.l1;
import g1.p1;
import g1.q1;
import g1.r1;
import g1.t0;
import j6.d;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import l0.v;
import q0.e;
import q0.g;
import q1.a0;
import q1.b0;
import q1.c0;
import q1.y;
import q1.z;
import r2.b1;
import w1.b;
import w1.c;
import w1.i;
import z6.k;

@SuppressLint(value={"ViewConstructor", "VisibleForTests"})
public final class AndroidComposeView
extends ViewGroup
implements g1.j1,
p1,
b1.y,
f {
    public static Class H0;
    public static Method I0;
    public final AndroidComposeView A;
    public final androidx.activity.f A0;
    public final i1.l B;
    public final androidx.activity.b B0;
    public final h0 C;
    public boolean C0;
    public final o0.h D;
    public final r.j0 D0;
    public final ArrayList E;
    public final y0 E0;
    public ArrayList F;
    public boolean F0;
    public boolean G;
    public final u G0;
    public final b1.e H;
    public final a0.a0 I;
    public i7.c J;
    public final o0.a K;
    public boolean L;
    public final m M;
    public final l N;
    public final l1 O;
    public boolean P;
    public x0 Q;
    public k1 R;
    public w1.a S;
    public boolean T;
    public final t0 U;
    public final w0 V;
    public long W;
    public final int[] a0;
    public final float[] b0;
    public final float[] c0;
    public long d0;
    public boolean e0;
    public long f0;
    public boolean g0;
    public final m1 h0;
    public i7.c i0;
    public final o j0;
    public final p k0;
    public final q l0;
    public final q1.q m0;
    public final a0 n0;
    public final n1 o0;
    public final m1 p0;
    public int q0;
    public final m1 r0;
    public long s = r0.c.d;
    public final d s0;
    public final boolean t;
    public final y0.c t0;
    public final g1.k0 u = new g1.k0();
    public final f1.e u0;
    public c v;
    public final n1 v0;
    public final g w;
    public MotionEvent w0;
    public final q2 x;
    public long x0;
    public final g0 y;
    public final r4 y0;
    public final i0 z;
    public final d0.h z0;

    public AndroidComposeView(Context object) {
        super(object);
        this.t = true;
        this.v = s4.h.a(object);
        Object object2 = new i1.h(false, (i7.c)androidx.compose.ui.platform.t.v, (i7.c)androidx.compose.ui.platform.t.M);
        this.w = new g(new s(this, 1));
        this.x = new q2();
        int n3 = 2;
        Object object3 = new OnKeyEventElement((i7.c)new s(this, 2));
        Object object4 = new OnRotaryScrollEventElement();
        this.y = new g0(9, null);
        i0 i02 = new i0(false, 3);
        i02.L((e1.v)e1.l0.a);
        Object object5 = this.getDensity();
        v4.d.m((Object)object5, (String)"value");
        if (!v4.d.c((Object)i02.G, (Object)object5)) {
            i02.G = object5;
            i02.s();
            object5 = i02.k();
            if (object5 != null) {
                object5.p();
            }
            i02.r();
        }
        i02.M(a2.a.b((n0.o)object2, (n0.o)object4).c((n0.o)((g)this.getFocusOwner()).c).c((n0.o)object3));
        this.z = i02;
        this.A = this;
        this.B = new i1.l(this.getRoot());
        object3 = new h0(this);
        this.C = object3;
        this.D = new o0.h();
        this.E = new ArrayList();
        this.H = new b1.e();
        this.I = new a0.a0(this.getRoot());
        this.J = androidx.compose.ui.platform.t.t;
        object2 = AndroidComposeView.a() ? new o0.a((View)this, this.getAutofillTree()) : null;
        this.K = object2;
        this.M = new m(object);
        object2 = new Object();
        object4 = object.getSystemService("accessibility");
        v4.d.k((Object)object4, (String)"null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        object4 = (AccessibilityManager)object4;
        this.N = object2;
        this.O = new l1(new s(this, 3));
        this.U = new t0(this.getRoot());
        object2 = ViewConfiguration.get((Context)object);
        v4.d.l((Object)object2, (String)"get(context)");
        this.V = new w0((ViewConfiguration)object2);
        this.W = a6.b.c((int)Integer.MAX_VALUE, (int)Integer.MAX_VALUE);
        this.a0 = new int[]{0, 0};
        this.b0 = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.c0 = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.d0 = -1L;
        this.f0 = r0.c.c;
        this.g0 = true;
        i02 = v2.a;
        this.h0 = c0.e0.z(null, (o2)i02);
        this.j0 = new o(this);
        this.k0 = new p(this);
        this.l0 = new q(this);
        this.m0 = new q1.q(new s.t(7, (Object)this));
        q1.q q3 = this.getPlatformTextInputPluginRegistry();
        q1.b b2 = q1.b.a;
        q3.getClass();
        object5 = q3.b;
        object4 = (q1.p)((v)object5).get(b2);
        object2 = object4;
        if (object4 == null) {
            object2 = new Object();
            object2 = q3.a.invoke((Object)b2, object2);
            v4.d.k((Object)object2, (String)"null cannot be cast to non-null type T of androidx.compose.ui.text.input.PlatformTextInputPluginRegistryImpl.instantiateAdapter");
            object2 = new q1.p(q3, (q1.l)object2);
            ((v)object5).put(b2, object2);
        }
        int n4 = object2.a();
        object2.b.a((Object)(n4 + 1));
        object2 = object2.a;
        v4.d.m((Object)object2, (String)"adapter");
        this.n0 = ((q1.a)object2).a;
        this.o0 = new Object();
        this.p0 = c0.e0.z((Object)a6.b.l((Context)object), (o2)c2.a);
        object2 = object.getResources().getConfiguration();
        v4.d.l((Object)object2, (String)"context.resources.configuration");
        int n5 = Build.VERSION.SDK_INT;
        n4 = n5 >= 31 ? n.a((Configuration)object2) : 0;
        this.q0 = n4;
        object = object.getResources().getConfiguration();
        v4.d.l((Object)object, (String)"context.resources.configuration");
        n4 = object.getLayoutDirection();
        object2 = i.s;
        object = object2;
        if (n4 != 0) {
            object = n4 != 1 ? object2 : i.t;
        }
        this.r0 = c0.e0.z((Object)object, (o2)i02);
        this.s0 = new Object();
        n4 = n3;
        if (this.isInTouchMode()) {
            n4 = 1;
        }
        this.t0 = new y0.c(n4);
        this.u0 = new f1.e(this);
        this.v0 = new Object();
        this.y0 = new r4(4);
        object2 = new i7.a[16];
        object = new Object();
        object.s = object2;
        object.u = 0;
        this.z0 = object;
        this.A0 = new androidx.activity.f(5, (Object)this);
        this.B0 = new androidx.activity.b(6, (Object)this);
        this.D0 = new r.j0(16, (Object)this);
        object = n5 >= 29 ? new a1() : new z0();
        this.E0 = object;
        this.setWillNotDraw(false);
        this.setFocusable(true);
        if (n5 >= 26) {
            androidx.compose.ui.platform.l0.a.a((View)this, 1, false);
        }
        this.setFocusableInTouchMode(true);
        this.setClipChildren(false);
        r2.y0.p((View)this, (r2.c)object3);
        this.getRoot().b((g1.j1)this);
        if (n5 >= 29) {
            androidx.compose.ui.platform.j0.a.a((View)this);
        }
        this.G0 = new u(this);
    }

    public static boolean a() {
        boolean bl = Build.VERSION.SDK_INT >= 26;
        return bl;
    }

    public static void e(ViewGroup viewGroup) {
        int n3 = viewGroup.getChildCount();
        for (int i2 = 0; i2 < n3; ++i2) {
            View view = viewGroup.getChildAt(i2);
            if (view instanceof AndroidComposeView) {
                ((AndroidComposeView)view).u();
                continue;
            }
            if (!(view instanceof ViewGroup)) continue;
            AndroidComposeView.e((ViewGroup)view);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static y6.e g(int n3) {
        int n4 = View.MeasureSpec.getMode((int)n3);
        n3 = View.MeasureSpec.getSize((int)n3);
        if (n4 == Integer.MIN_VALUE) return new y6.e((Object)0, (Object)n3);
        if (n4 == 0) return new y6.e((Object)0, (Object)Integer.MAX_VALUE);
        if (n4 != 0x40000000) throw new IllegalStateException();
        return new y6.e((Object)n3, (Object)n3);
    }

    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    public static View k(View view, int n3) {
        if (Build.VERSION.SDK_INT < 29) {
            Method method = View.class.getDeclaredMethod("getAccessibilityViewId", new Class[0]);
            ((AccessibleObject)method).setAccessible(true);
            if (v4.d.c((Object)method.invoke((Object)view, new Object[0]), (Object)n3)) {
                return view;
            }
            if (view instanceof ViewGroup) {
                view = (ViewGroup)view;
                int n4 = view.getChildCount();
                for (int i2 = 0; i2 < n4; ++i2) {
                    method = view.getChildAt(i2);
                    v4.d.l((Object)method, (String)"currentView.getChildAt(i)");
                    method = AndroidComposeView.k((View)method, n3);
                    if (method == null) continue;
                    return method;
                }
            }
        }
        return null;
    }

    public static void m(i0 objectArray) {
        objectArray.r();
        objectArray = objectArray.m();
        int n3 = objectArray.u;
        if (n3 > 0) {
            int n4;
            objectArray = objectArray.s;
            int n5 = 0;
            do {
                AndroidComposeView.m((i0)objectArray[n5]);
                n5 = n4 = n5 + 1;
            } while (n4 < n3);
        }
    }

    public static boolean o(MotionEvent motionEvent) {
        float f2 = motionEvent.getX();
        boolean bl = Float.isInfinite(f2) || Float.isNaN(f2) || Float.isInfinite(f2 = motionEvent.getY()) || Float.isNaN(f2) || Float.isInfinite(f2 = motionEvent.getRawX()) || Float.isNaN(f2) || Float.isInfinite(f2 = motionEvent.getRawY()) || Float.isNaN(f2);
        return bl;
    }

    private void setFontFamilyResolver(p1.d d2) {
        this.p0.a((Object)d2);
    }

    private void setLayoutDirection(i i2) {
        this.r0.a((Object)i2);
    }

    private final void setViewTreeOwners(r r2) {
        this.h0.a((Object)r2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean A(g1 g12) {
        v4.d.m((Object)g12, (String)"layer");
        k1 k12 = this.R;
        r4 r42 = this.y0;
        if (k12 != null && !k2.K && Build.VERSION.SDK_INT < 23) {
            r42.d();
            if (((d0.h)r42.t).u >= 10) return false;
        }
        boolean bl = true;
        if (!bl) return bl;
        r42.d();
        ((d0.h)r42.t).b(new WeakReference<g1>(g12, (ReferenceQueue)r42.u));
        return bl;
    }

    public final void B(i7.a a2) {
        v4.d.m((Object)a2, (String)"listener");
        d0.h h3 = this.z0;
        if (!h3.h((Object)a2)) {
            h3.b((Object)a2);
        }
    }

    public final void C(i0 i02) {
        if (!this.isLayoutRequested() && this.isAttachedToWindow()) {
            if (i02 != null) {
                long l2;
                i0 i03;
                while (i02 != null && i02.Z == 1 && (this.T || (i03 = i02.k()) != null && (w1.a.f((long)(l2 = i03.P.b.v)) != w1.a.h((long)l2) || w1.a.e((long)l2) != w1.a.g((long)l2)))) {
                    i02 = i02.k();
                }
                if (i02 == this.getRoot()) {
                    this.requestLayout();
                    return;
                }
            }
            if (this.getWidth() != 0 && this.getHeight() != 0) {
                this.invalidate();
            } else {
                this.requestLayout();
            }
        }
    }

    public final long D(long l2) {
        this.z();
        float f2 = r0.c.c((long)l2);
        float f3 = r0.c.c((long)this.f0);
        float f4 = r0.c.d((long)l2);
        float f5 = r0.c.d((long)this.f0);
        return s0.z.d((float[])this.c0, (long)s7.z.f(f2 - f3, f4 - f5));
    }

    public final int E(MotionEvent motionEvent) {
        int n3;
        block10: {
            a0.a0 a02;
            block8: {
                b1.e e3;
                int n4;
                block9: {
                    b1.t t2;
                    Object object;
                    block7: {
                        boolean bl = this.F0;
                        n3 = 0;
                        if (bl) {
                            this.F0 = false;
                            n4 = motionEvent.getMetaState();
                            this.x.getClass();
                            object = new x(n4);
                            q2.b.a(object);
                        }
                        e3 = this.H;
                        t2 = e3.a(motionEvent, (b1.y)this);
                        a02 = this.I;
                        if (t2 == null) break block8;
                        object = t2.a;
                        ListIterator listIterator = object.listIterator(object.size());
                        while (listIterator.hasPrevious()) {
                            object = listIterator.previous();
                            if (!((b1.u)object).e) continue;
                            break block7;
                        }
                        object = null;
                    }
                    object = (b1.u)object;
                    if (object != null) {
                        this.s = object.d;
                    }
                    n4 = a02.d(t2, (b1.y)this, this.p(motionEvent));
                    int n5 = motionEvent.getActionMasked();
                    if (n5 == 0) break block9;
                    n3 = n4;
                    if (n5 != 5) break block10;
                }
                if ((n4 & 1) != 0) {
                    n3 = n4;
                } else {
                    n3 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    e3.c.delete(n3);
                    e3.b.delete(n3);
                    n3 = n4;
                }
                break block10;
            }
            a02.e();
        }
        return n3;
    }

    public final void F(MotionEvent motionEvent, int n3, long l2, boolean bl) {
        long l3;
        int n4 = motionEvent.getActionMasked();
        int n5 = -1;
        if (n4 != 1) {
            n4 = n4 != 6 ? n5 : motionEvent.getActionIndex();
        } else {
            n4 = n5;
            if (n3 != 9) {
                n4 = n5;
                if (n3 != 10) {
                    n4 = 0;
                }
            }
        }
        int n6 = motionEvent.getPointerCount();
        n5 = n4 >= 0 ? 1 : 0;
        int n7 = n6 - n5;
        if (n7 == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArray = new MotionEvent.PointerProperties[n7];
        for (n5 = 0; n5 < n7; ++n5) {
            pointerPropertiesArray[n5] = new MotionEvent.PointerProperties();
        }
        MotionEvent motionEvent2 = new MotionEvent.PointerCoords[n7];
        for (n5 = 0; n5 < n7; ++n5) {
            motionEvent2[n5] = new MotionEvent.PointerCoords();
        }
        for (n5 = 0; n5 < n7; ++n5) {
            n6 = n4 >= 0 && n5 >= n4 ? 1 : 0;
            motionEvent.getPointerProperties(n6 += n5, pointerPropertiesArray[n5]);
            MotionEvent.PointerCoords pointerCoords = motionEvent2[n5];
            motionEvent.getPointerCoords(n6, pointerCoords);
            l3 = this.r(s7.z.f(pointerCoords.x, pointerCoords.y));
            pointerCoords.x = r0.c.c((long)l3);
            pointerCoords.y = r0.c.d((long)l3);
        }
        n4 = bl ? 0 : motionEvent.getButtonState();
        l3 = motionEvent.getDownTime() == motionEvent.getEventTime() ? l2 : motionEvent.getDownTime();
        motionEvent2 = MotionEvent.obtain((long)l3, (long)l2, (int)n3, (int)n7, (MotionEvent.PointerProperties[])pointerPropertiesArray, (MotionEvent.PointerCoords[])motionEvent2, (int)motionEvent.getMetaState(), (int)n4, (float)motionEvent.getXPrecision(), (float)motionEvent.getYPrecision(), (int)motionEvent.getDeviceId(), (int)motionEvent.getEdgeFlags(), (int)motionEvent.getSource(), (int)motionEvent.getFlags());
        v4.d.l((Object)motionEvent2, (String)"event");
        motionEvent = this.H.a(motionEvent2, (b1.y)this);
        v4.d.j((Object)motionEvent);
        this.I.d((b1.t)motionEvent, (b1.y)this, true);
        motionEvent2.recycle();
    }

    public final void G() {
        boolean bl;
        block6: {
            int n3;
            boolean bl2;
            int n4;
            int n5;
            int[] nArray;
            block5: {
                nArray = this.a0;
                this.getLocationOnScreen(nArray);
                long l2 = this.W;
                n5 = w1.g.c;
                n5 = (int)(l2 >> 32);
                n4 = (int)(l2 & 0xFFFFFFFFL);
                bl2 = false;
                n3 = nArray[0];
                if (n5 != n3) break block5;
                bl = bl2;
                if (n4 == nArray[1]) break block6;
            }
            this.W = a6.b.c((int)n3, (int)nArray[1]);
            bl = bl2;
            if (n5 != Integer.MAX_VALUE) {
                bl = bl2;
                if (n4 != Integer.MAX_VALUE) {
                    this.getRoot().Q.k.O();
                    bl = true;
                }
            }
        }
        this.U.a(bl);
    }

    public final void autofill(SparseArray sparseArray) {
        o0.a a2;
        v4.d.m((Object)sparseArray, (String)"values");
        if (AndroidComposeView.a() && (a2 = this.K) != null) {
            int n3 = sparseArray.size();
            for (int i2 = 0; i2 < n3; ++i2) {
                int n4 = sparseArray.keyAt(i2);
                Object object = j.c((Object)sparseArray.get(n4));
                o0.f f2 = o0.f.a;
                v4.d.l((Object)object, (String)"value");
                if (f2.d(object)) {
                    object = ((Object)f2.i(object)).toString();
                    f2 = a2.b;
                    f2.getClass();
                    v4.d.m((Object)object, (String)"value");
                    a2.a.v(f2.a.get(n4));
                    continue;
                }
                if (!f2.b(object)) {
                    if (!f2.c(object)) {
                        if (!f2.e(object)) {
                            continue;
                        }
                        throw new Error("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                    }
                    throw new Error("An operation is not implemented: b/138604541: Add onFill() callback for list");
                }
                throw new Error("An operation is not implemented: b/138604541: Add onFill() callback for date");
            }
        }
    }

    public final void b(androidx.lifecycle.v v3) {
        this.setShowLayoutBounds(n1.a());
    }

    public final void c(androidx.lifecycle.v v3) {
    }

    public final boolean canScrollHorizontally(int n3) {
        long l2 = this.s;
        return this.C.l(false, n3, l2);
    }

    public final boolean canScrollVertically(int n3) {
        long l2 = this.s;
        return this.C.l(true, n3, l2);
    }

    public final void d(androidx.lifecycle.v v3) {
    }

    public final void dispatchDraw(Canvas object) {
        int n3;
        v4.d.m((Object)object, (String)"canvas");
        if (!this.isAttachedToWindow()) {
            AndroidComposeView.m(this.getRoot());
        }
        h1.a((g1.j1)this);
        this.G = true;
        g0 g02 = this.y;
        s0.b b2 = (s0.b)g02.t;
        Object object2 = b2.a;
        b2.getClass();
        b2.a = object;
        b2 = (s0.b)g02.t;
        this.getRoot().g((s0.p)b2);
        ((s0.b)g02.t).r((Canvas)object2);
        object2 = this.E;
        if (true ^ ((ArrayList)object2).isEmpty()) {
            int n4 = ((ArrayList)object2).size();
            for (n3 = 0; n3 < n4; ++n3) {
                ((g1)((ArrayList)object2).get(n3)).f();
            }
        }
        if (k2.K) {
            n3 = object.save();
            object.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw((Canvas)object);
            object.restoreToCount(n3);
        }
        ((ArrayList)object2).clear();
        this.G = false;
        object = this.F;
        if (object != null) {
            ((ArrayList)object2).addAll(object);
            ((ArrayList)object).clear();
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public final boolean dispatchGenericMotionEvent(MotionEvent object) {
        int n3;
        d1.c c3;
        int n4;
        ViewConfiguration viewConfiguration;
        boolean bl;
        boolean bl2;
        block13: {
            block14: {
                block12: {
                    float f2;
                    v4.d.m((Object)object, (String)"event");
                    if (object.getActionMasked() != 8) return super.dispatchGenericMotionEvent((MotionEvent)object);
                    bl2 = object.isFromSource(0x400000);
                    bl = false;
                    if (!bl2) break block12;
                    viewConfiguration = ViewConfiguration.get((Context)this.getContext());
                    float f3 = -object.getAxisValue(26);
                    Context context = this.getContext();
                    n4 = Build.VERSION.SDK_INT;
                    if (n4 >= 26) {
                        Method method = b1.a;
                        f2 = r2.z0.b((ViewConfiguration)viewConfiguration);
                    } else {
                        f2 = b1.a((ViewConfiguration)viewConfiguration, (Context)context);
                    }
                    Context context2 = this.getContext();
                    float f4 = n4 >= 26 ? r2.z0.a((ViewConfiguration)viewConfiguration) : b1.a((ViewConfiguration)viewConfiguration, (Context)context2);
                    c3 = new d1.c(f2 * f3, f4 * f3, object.getEventTime());
                    object = (g)this.getFocusOwner();
                    object.getClass();
                    object = a.f(((g)object).a);
                    Object var10_10 = null;
                    if (object != null) {
                        viewConfiguration = h.n((g1.n)object, 16384);
                        object = viewConfiguration;
                        if (!(viewConfiguration instanceof d1.a)) {
                            object = null;
                        }
                        viewConfiguration = (d1.a)object;
                    } else {
                        viewConfiguration = null;
                    }
                    bl2 = bl;
                    if (viewConfiguration == null) return bl2;
                    ArrayList arrayList = h.f((g1.n)viewConfiguration, 16384);
                    object = var10_10;
                    if (arrayList instanceof List) {
                        object = arrayList;
                    }
                    if (object == null || (n4 = object.size() - 1) < 0) break block13;
                    break block14;
                }
                if (AndroidComposeView.o((MotionEvent)object)) return super.dispatchGenericMotionEvent((MotionEvent)object);
                if (!this.isAttachedToWindow()) return super.dispatchGenericMotionEvent((MotionEvent)object);
                bl2 = bl;
                if ((this.l((MotionEvent)object) & 1) == 0) return bl2;
                return true;
            }
            while (true) {
                n3 = n4 - 1;
                i7.c c4 = ((d1.b)((d1.a)object.get((int)n4))).D;
                if (c4 != null) {
                    if ((Boolean)c4.invoke((Object)c3) != false) return true;
                }
                if (n3 < 0) break;
                n4 = n3;
            }
        }
        d1.b b2 = (d1.b)viewConfiguration;
        viewConfiguration = b2.D;
        if (viewConfiguration != null && ((Boolean)viewConfiguration.invoke((Object)c3)).booleanValue() || (viewConfiguration = b2.C) != null && ((Boolean)viewConfiguration.invoke((Object)c3)).booleanValue()) return true;
        bl2 = bl;
        if (object == null) return bl2;
        n3 = object.size();
        n4 = 0;
        while (true) {
            bl2 = bl;
            if (n4 >= n3) return bl2;
            viewConfiguration = ((d1.b)((d1.a)object.get((int)n4))).C;
            if (viewConfiguration != null && ((Boolean)viewConfiguration.invoke((Object)c3)).booleanValue()) return true;
            ++n4;
        }
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        v4.d.m((Object)motionEvent, (String)"event");
        boolean bl = this.C0;
        androidx.activity.b b2 = this.B0;
        if (bl) {
            this.removeCallbacks(b2);
            b2.run();
        }
        boolean bl2 = AndroidComposeView.o(motionEvent);
        boolean bl3 = false;
        boolean bl4 = false;
        bl = bl3;
        if (bl2) return bl;
        if (!this.isAttachedToWindow()) {
            return bl3;
        }
        if (motionEvent.isFromSource(4098) && motionEvent.getToolType(0) == 1) {
            c1 c12;
            void var12_11;
            i0 i02;
            h0 h02 = this.C;
            ((Object)((Object)h02)).getClass();
            AccessibilityManager accessibilityManager = h02.f;
            int n3 = accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() ? 1 : 0;
            if (n3 == 0) {
                return bl4;
            }
            n3 = motionEvent.getAction();
            AndroidComposeView androidComposeView = h02.d;
            if (n3 != 7 && n3 != 9) {
                if (n3 != 10) {
                    return bl4;
                }
                n3 = h02.e;
                if (n3 == Integer.MIN_VALUE) return androidComposeView.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                if (n3 == Integer.MIN_VALUE) return true;
                h02.e = Integer.MIN_VALUE;
                androidx.compose.ui.platform.h0.A(h02, Integer.MIN_VALUE, 128, null, 12);
                androidx.compose.ui.platform.h0.A(h02, n3, 256, null, 12);
                return true;
            }
            float f2 = motionEvent.getX();
            float f3 = motionEvent.getY();
            h1.a((g1.j1)androidComposeView);
            g1.s s2 = new g1.s();
            i0 i03 = androidComposeView.getRoot();
            long l2 = s7.z.f(f2, f3);
            i03.getClass();
            i03 = i03.P;
            l2 = i03.c.i0(l2);
            i03.c.n0((g1.z0)c1.U, l2, s2, true, true);
            q1 q12 = (q1)z6.o.K0((List)s2);
            if (q12 != null && (i02 = h.q((g1.n)q12)) != null) {
                q1 q13 = s4.h.J(i02);
            } else {
                Object var12_10 = null;
            }
            if (!(var12_11 == null || (c12 = (i03 = new i1.k((q1)var12_11, false, h.q((g1.n)var12_11))).b()) != null && c12.q0() || i03.f.b((i1.q)(c12 = i1.n.m)))) {
                i0 i04 = h.q((g1.n)var12_11);
                a2.a.v(androidComposeView.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(i04));
                n3 = h02.x(i04.t);
            } else {
                n3 = Integer.MIN_VALUE;
            }
            bl = androidComposeView.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
            int n4 = h02.e;
            if (n4 != n3) {
                h02.e = n3;
                androidx.compose.ui.platform.h0.A(h02, n3, 128, null, 12);
                androidx.compose.ui.platform.h0.A(h02, n4, 256, null, 12);
            }
            if (n3 != Integer.MIN_VALUE) return true;
            return bl;
        }
        int n5 = motionEvent.getActionMasked();
        if (n5 != 7) {
            if (n5 == 10 && this.p(motionEvent)) {
                if (motionEvent.getToolType(0) != 3) {
                    MotionEvent motionEvent2 = this.w0;
                    if (motionEvent2 != null) {
                        motionEvent2.recycle();
                    }
                    this.w0 = MotionEvent.obtainNoHistory((MotionEvent)motionEvent);
                    this.C0 = true;
                    this.post(b2);
                    return false;
                }
                if (motionEvent.getButtonState() != 0) {
                    return false;
                }
            }
        } else if (!this.q(motionEvent)) {
            return false;
        }
        bl = bl3;
        if ((this.l(motionEvent) & 1) == 0) return bl;
        return true;
    }

    /*
     * Unable to fully structure code
     */
    public final boolean dispatchKeyEvent(KeyEvent var1_1) {
        block20: {
            block21: {
                block22: {
                    block23: {
                        block24: {
                            v4.d.m((Object)var1_1, (String)"event");
                            if (!this.isFocused()) break block21;
                            var2_2 = var1_1.getMetaState();
                            this.x.getClass();
                            var6_3 = new x(var2_2);
                            q2.b.a((Object)var6_3);
                            var6_3 = (g)this.getFocusOwner();
                            var6_3.getClass();
                            var10_4 = a.f(var6_3.a);
                            if (var10_4 == null) break block22;
                            var6_3 = var10_4.s;
                            if (!var6_3.B) break block23;
                            var2_2 = var6_3.u;
                            var9_5 = null;
                            if ((var2_2 & 9216) == 0) break block24;
                            var6_3 = var6_3.w;
                            var7_6 = null;
                            while (true) {
                                block26: {
                                    block27: {
                                        block25: {
                                            var8_7 = var7_6;
                                            if (var6_3 == null) break block25;
                                            var2_2 = var6_3.t;
                                            var8_7 = var7_6;
                                            if ((var2_2 & 9216) == 0) break block26;
                                            if ((var2_2 & 1024) == 0) break block27;
                                            var8_7 = var7_6;
                                        }
lbl29:
                                        // 2 sources

                                        while (true) {
                                            continue;
                                            break;
                                        }
                                    }
                                    if (var6_3 instanceof z0.d) {
                                        var8_7 = var6_3;
                                    } else {
                                        throw new IllegalStateException("Check failed.".toString());
                                    }
                                }
                                var6_3 = var6_3.w;
                                var7_6 = var8_7;
                            }
                        }
                        var8_7 = null;
                        ** while (true)
                        var6_3 = (z0.d)var8_7;
                        var7_6 = var6_3;
                        if (var6_3 == null) {
                            var6_3 = var7_6 = h.n((g1.n)var10_4, 8192);
                            if (!(var7_6 instanceof z0.d)) {
                                var6_3 = null;
                            }
                            var7_6 = (z0.d)var6_3;
                        }
                        var4_9 = var5_8 = false;
                        if (var7_6 == null) break block20;
                        var8_7 = h.f((g1.n)var7_6, 8192);
                        var6_3 = var9_5;
                        if (var8_7 instanceof List) {
                            var6_3 = var8_7;
                        }
                        if (var6_3 != null && (var2_2 = var6_3.size() - 1) >= 0) {
                            while (true) {
                                var3_10 = var2_2 - 1;
                                var8_7 = (z0.c)((z0.d)var6_3.get(var2_2));
                                var8_7.getClass();
                                var8_7 = var8_7.D;
                                if (var8_7 != null && ((Boolean)var8_7.invoke((Object)new z0.b(var1_1))).booleanValue()) lbl-1000:
                                // 3 sources

                                {
                                    while (true) {
                                        var4_9 = true;
                                        break block20;
                                        break;
                                    }
                                }
                                if (var3_10 < 0) break;
                                var2_2 = var3_10;
                            }
                        }
                        var8_7 = (z0.c)var7_6;
                        var7_6 = var8_7.D;
                        if (var7_6 != null && ((Boolean)var7_6.invoke((Object)new z0.b(var1_1))).booleanValue() || (var7_6 = var8_7.C) != null && ((Boolean)var7_6.invoke((Object)new z0.b(var1_1))).booleanValue()) ** GOTO lbl-1000
                        var4_9 = var5_8;
                        if (var6_3 != null) {
                            var3_10 = var6_3.size();
                            var2_2 = 0;
                            while (true) {
                                var4_9 = var5_8;
                                if (var2_2 < var3_10) {
                                    var7_6 = (z0.c)((z0.d)var6_3.get(var2_2));
                                    var7_6.getClass();
                                    var7_6 = var7_6.C;
                                    if (var7_6 == null || !((Boolean)var7_6.invoke((Object)new z0.b(var1_1))).booleanValue()) ** break;
                                    ** continue;
                                    ++var2_2;
                                    continue;
                                }
                                ** GOTO lbl96
                                break;
                            }
                        }
                        break block20;
                    }
                    throw new IllegalStateException("Check failed.".toString());
                }
                throw new IllegalStateException("Event can't be processed because we do not have an active focus target.".toString());
            }
            var4_9 = super.dispatchKeyEvent(var1_1);
        }
        return var4_9;
    }

    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        v4.d.m((Object)motionEvent, (String)"motionEvent");
        boolean bl = this.C0;
        boolean bl2 = false;
        if (bl) {
            androidx.activity.b b2 = this.B0;
            this.removeCallbacks(b2);
            MotionEvent motionEvent2 = this.w0;
            v4.d.j((Object)motionEvent2);
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.C0 = false;
            } else {
                b2.run();
            }
        }
        bl = bl2;
        if (!AndroidComposeView.o(motionEvent)) {
            if (!this.isAttachedToWindow()) {
                bl = bl2;
            } else {
                if (motionEvent.getActionMasked() == 2 && !this.q(motionEvent)) {
                    return false;
                }
                int n3 = this.l(motionEvent);
                if ((n3 & 2) != 0) {
                    this.getParent().requestDisallowInterceptTouchEvent(true);
                }
                bl = bl2;
                if ((n3 & 1) != 0) {
                    bl = true;
                }
            }
        }
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final View findViewByAccessibilityIdTraversal(int n3) {
        Object object;
        Object object2;
        View view = null;
        try {
            if (Build.VERSION.SDK_INT < 29) return AndroidComposeView.k((View)this, n3);
            object2 = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            ((AccessibleObject)object2).setAccessible(true);
            object = ((Method)object2).invoke((Object)this, n3);
            object2 = view;
        }
        catch (NoSuchMethodException noSuchMethodException) {
            return view;
        }
        if (!(object instanceof View)) return object2;
        return (View)object;
    }

    public l getAccessibilityManager() {
        return this.N;
    }

    public final x0 getAndroidViewsHandler$ui_release() {
        Context context;
        if (this.Q == null) {
            context = this.getContext();
            v4.d.l((Object)context, (String)"context");
            context = new x0(context);
            this.Q = context;
            this.addView((View)context);
        }
        context = this.Q;
        v4.d.j((Object)context);
        return context;
    }

    public o0.b getAutofill() {
        return this.K;
    }

    public o0.h getAutofillTree() {
        return this.D;
    }

    public m getClipboardManager() {
        return this.M;
    }

    public final i7.c getConfigurationChangeObserver() {
        return this.J;
    }

    public b getDensity() {
        return this.v;
    }

    public e getFocusOwner() {
        return this.w;
    }

    public final void getFocusedRect(Rect rect) {
        v4.d.m((Object)rect, (String)"rect");
        Object object = a.f(((g)this.getFocusOwner()).a);
        y6.l l2 = null;
        object = object != null ? a.j(object) : null;
        if (object != null) {
            rect.left = i8.d.X((float)object.a);
            rect.top = i8.d.X((float)object.b);
            rect.right = i8.d.X((float)object.c);
            rect.bottom = i8.d.X((float)object.d);
            l2 = y6.l.a;
        }
        if (l2 == null) {
            super.getFocusedRect(rect);
        }
    }

    public p1.d getFontFamilyResolver() {
        return (p1.d)this.p0.getValue();
    }

    public p1.c getFontLoader() {
        return this.o0;
    }

    public x0.a getHapticFeedBack() {
        return this.s0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return ((r1)this.U.b.e).isEmpty() ^ true;
    }

    public y0.b getInputModeManager() {
        return this.t0;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.d0;
    }

    public i getLayoutDirection() {
        return (i)this.r0.getValue();
    }

    public long getMeasureIteration() {
        t0 t02 = this.U;
        if (t02.c) {
            return t02.f;
        }
        throw new IllegalArgumentException("measureIteration should be only used during the measure/layout pass".toString());
    }

    public f1.e getModifierLocalManager() {
        return this.u0;
    }

    public q1.q getPlatformTextInputPluginRegistry() {
        return this.m0;
    }

    public b1.o getPointerIconService() {
        return this.G0;
    }

    public i0 getRoot() {
        return this.z;
    }

    public p1 getRootForTest() {
        return this.A;
    }

    public i1.l getSemanticsOwner() {
        return this.B;
    }

    public g1.k0 getSharedDrawScope() {
        return this.u;
    }

    public boolean getShowLayoutBounds() {
        return this.P;
    }

    public l1 getSnapshotObserver() {
        return this.O;
    }

    public z getTextInputForTests() {
        Object object = (q1.p)this.getPlatformTextInputPluginRegistry().b.get(null);
        object = object != null ? object.a : null;
        if (object == null) {
            return null;
        }
        throw new IllegalStateException("Text input service wrapper not set up! Did you use ComposeTestRule?".toString());
    }

    public a0 getTextInputService() {
        return this.n0;
    }

    public e2 getTextToolbar() {
        return this.v0;
    }

    public View getView() {
        return this;
    }

    public h2 getViewConfiguration() {
        return this.V;
    }

    public final r getViewTreeOwners() {
        return (r)this.h0.getValue();
    }

    public p2 getWindowInfo() {
        return this.x;
    }

    public final void h(androidx.lifecycle.v v3) {
    }

    public final void i(androidx.lifecycle.v v3) {
    }

    public final void j(androidx.lifecycle.v v3) {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final int l(MotionEvent motionEvent) {
        Throwable throwable3;
        Throwable throwable22;
        block14: {
            int n3;
            int n4;
            boolean bl;
            Object object = this.b0;
            this.removeCallbacks((Runnable)this.A0);
            try {
                this.d0 = AnimationUtils.currentAnimationTimeMillis();
                this.E0.a((View)this, object);
                j1.p((float[])object, (float[])this.c0);
                long l2 = s0.z.d((float[])object, (long)s7.z.f(motionEvent.getX(), motionEvent.getY()));
                this.f0 = s7.z.f(motionEvent.getRawX() - r0.c.c((long)l2), motionEvent.getRawY() - r0.c.d((long)l2));
                bl = true;
                this.e0 = true;
                this.s(false);
                Trace.beginSection((String)"AndroidOwner:onTouch");
            }
            catch (Throwable throwable22) {}
            try {
                n4 = motionEvent.getActionMasked();
                object = this.w0;
                n3 = object != null && object.getToolType(0) == 3 ? 1 : 0;
            }
            catch (Throwable throwable3) {
                break block14;
            }
            if (object != null && (object.getSource() != motionEvent.getSource() || object.getToolType(0) != motionEvent.getToolType(0))) {
                int n5;
                if (object.getButtonState() == 0 && (n5 = object.getActionMasked()) != 0 && n5 != 2 && n5 != 6) {
                    if (object.getActionMasked() != 10 && n3 != 0) {
                        this.F((MotionEvent)object, 10, object.getEventTime(), true);
                    }
                } else {
                    this.I.e();
                }
            }
            if (motionEvent.getToolType(0) != 3) {
                bl = false;
            }
            if (n3 == 0 && bl && n4 != 3 && n4 != 9 && this.p(motionEvent)) {
                this.F(motionEvent, 9, motionEvent.getEventTime(), true);
            }
            if (object != null) {
                object.recycle();
            }
            this.w0 = MotionEvent.obtainNoHistory((MotionEvent)motionEvent);
            n3 = this.E(motionEvent);
            Trace.endSection();
            if (Build.VERSION.SDK_INT >= 24) {
                androidx.compose.ui.platform.k0.a.a((View)this, null);
            }
            this.e0 = false;
            return n3;
        }
        Trace.endSection();
        throw throwable3;
        this.e0 = false;
        throw throwable22;
    }

    public final void n(i0 objectArray) {
        t0 t02 = this.U;
        int n3 = 0;
        t02.n((i0)objectArray, false);
        objectArray = objectArray.m();
        int n4 = objectArray.u;
        if (n4 > 0) {
            int n5;
            objectArray = objectArray.s;
            do {
                this.n((i0)objectArray[n3]);
                n3 = n5 = n3 + 1;
            } while (n5 < n4);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n(this.getRoot());
        AndroidComposeView.m(this.getRoot());
        l0.z z2 = this.getSnapshotObserver().a;
        s.t t2 = z2.d;
        v4.d.m((Object)t2, (String)"observer");
        Object object = l0.o.a;
        l0.o.f((i7.c)l0.n.u);
        object = l0.o.b;
        synchronized (object) {
            l0.o.f.add(t2);
        }
        z2.g = new l0.h((j7.i)t2, 0);
        if (AndroidComposeView.a() && (t2 = this.K) != null) {
            o0.g.a.a((o0.a)t2);
        }
        t2 = (androidx.lifecycle.v)q7.i.z((q7.f)q7.i.A((q7.g)q7.j.y((Object)((Object)this), (i7.c)androidx.lifecycle.n0.u), (i7.c)androidx.lifecycle.n0.v));
        object = (t3.e)q7.i.z((q7.f)q7.i.A((q7.g)q7.j.y((Object)((Object)this), (i7.c)t3.f.t), (i7.c)t3.f.u));
        r r2 = this.getViewTreeOwners();
        if (r2 == null || t2 != null && object != null && (t2 != (z2 = r2.a) || object != z2)) {
            if (t2 == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (object == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (r2 != null && (z2 = r2.a) != null && (z2 = z2.getLifecycle()) != null) {
                z2.b((androidx.lifecycle.u)this);
            }
            t2.getLifecycle().a((androidx.lifecycle.u)this);
            object = new r((androidx.lifecycle.v)t2, (t3.e)object);
            this.setViewTreeOwners((r)object);
            t2 = this.i0;
            if (t2 != null) {
                t2.invoke(object);
            }
            this.i0 = null;
        }
        t2 = this.t0;
        int n3 = this.isInTouchMode() ? 1 : 2;
        t2.getClass();
        object = new y0.a(n3);
        t2.a.a(object);
        t2 = this.getViewTreeOwners();
        v4.d.j((Object)t2);
        t2.a.getLifecycle().a((androidx.lifecycle.u)this);
        this.getViewTreeObserver().addOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener)this.j0);
        this.getViewTreeObserver().addOnScrollChangedListener((ViewTreeObserver.OnScrollChangedListener)this.k0);
        this.getViewTreeObserver().addOnTouchModeChangeListener((ViewTreeObserver.OnTouchModeChangeListener)this.l0);
    }

    public final boolean onCheckIsTextEditor() {
        v v3 = this.getPlatformTextInputPluginRegistry().b;
        q1.l l2 = null;
        if ((v3 = (q1.p)v3.get(null)) != null) {
            l2 = ((q1.p)v3).a;
        }
        boolean bl = l2 != null;
        return bl;
    }

    public final void onConfigurationChanged(Configuration configuration) {
        v4.d.m((Object)configuration, (String)"newConfig");
        super.onConfigurationChanged(configuration);
        Context context = this.getContext();
        v4.d.l((Object)context, (String)"context");
        this.v = s4.h.a(context);
        int n3 = Build.VERSION.SDK_INT;
        int n4 = 0;
        int n5 = n3 >= 31 ? n.a((Configuration)configuration) : 0;
        if (n5 != this.q0) {
            n5 = n4;
            if (n3 >= 31) {
                n5 = n.a((Configuration)configuration);
            }
            this.q0 = n5;
            context = this.getContext();
            v4.d.l((Object)context, (String)"context");
            this.setFontFamilyResolver((p1.d)a6.b.l((Context)context));
        }
        this.J.invoke((Object)configuration);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final InputConnection onCreateInputConnection(EditorInfo var1_1) {
        block18: {
            block27: {
                block35: {
                    block36: {
                        block17: {
                            block37: {
                                block16: {
                                    block34: {
                                        block33: {
                                            block32: {
                                                block31: {
                                                    block30: {
                                                        block29: {
                                                            block28: {
                                                                block20: {
                                                                    block26: {
                                                                        block25: {
                                                                            block24: {
                                                                                block23: {
                                                                                    block22: {
                                                                                        block21: {
                                                                                            block19: {
                                                                                                v4.d.m((Object)var1_1, (String)"outAttrs");
                                                                                                var9_2 /* !! */  = this.getPlatformTextInputPluginRegistry().b;
                                                                                                var10_3 = null;
                                                                                                var9_2 /* !! */  = (q1.p)var9_2 /* !! */ .get(null);
                                                                                                var9_2 /* !! */  = var9_2 /* !! */  != null ? var9_2 /* !! */ .a : null;
                                                                                                if (var9_2 /* !! */  == null) break block18;
                                                                                                var9_2 /* !! */  = ((q1.a)var9_2 /* !! */ ).b;
                                                                                                var9_2 /* !! */ .getClass();
                                                                                                var11_4 = var9_2 /* !! */ .e;
                                                                                                v4.d.m((Object)var11_4, (String)"imeOptions");
                                                                                                var10_3 = var9_2 /* !! */ .d;
                                                                                                v4.d.m((Object)var10_3, (String)"textFieldValue");
                                                                                                var4_5 = var11_4.e;
                                                                                                var5_6 = q1.h.a((int)var4_5, (int)1);
                                                                                                var3_7 = 0;
                                                                                                var6_8 = var11_4.a;
                                                                                                if (!var5_6) break block19;
                                                                                                if (var6_8) lbl-1000:
                                                                                                // 2 sources

                                                                                                {
                                                                                                    while (true) {
                                                                                                        var2_9 = 6;
                                                                                                        ** GOTO lbl53
                                                                                                        break;
                                                                                                    }
                                                                                                } else {
                                                                                                    var2_9 = 0;
                                                                                                }
                                                                                                break block20;
                                                                                            }
                                                                                            if (!q1.h.a((int)var4_5, (int)0)) break block21;
                                                                                            var2_9 = 1;
                                                                                            break block20;
                                                                                        }
                                                                                        if (!q1.h.a((int)var4_5, (int)2)) break block22;
                                                                                        var2_9 = 2;
                                                                                        break block20;
                                                                                    }
                                                                                    if (!q1.h.a((int)var4_5, (int)6)) break block23;
                                                                                    var2_9 = 5;
                                                                                    break block20;
                                                                                }
                                                                                if (!q1.h.a((int)var4_5, (int)5)) break block24;
                                                                                var2_9 = 7;
                                                                                break block20;
                                                                            }
                                                                            if (!q1.h.a((int)var4_5, (int)3)) break block25;
                                                                            var2_9 = 3;
                                                                            break block20;
                                                                        }
                                                                        if (!q1.h.a((int)var4_5, (int)4)) break block26;
                                                                        var2_9 = 4;
                                                                        break block20;
                                                                    }
                                                                    if (q1.h.a((int)var4_5, (int)7)) {
                                                                        ** continue;
                                                                    }
                                                                    break block27;
                                                                }
                                                                var1_1.imeOptions = var2_9;
                                                                var2_9 = var11_4.d;
                                                                if (!s4.h.x(var2_9, 1)) break block28;
                                                                var1_1.inputType = 1;
                                                                break block16;
                                                            }
                                                            if (!s4.h.x(var2_9, 2)) break block29;
                                                            var1_1.inputType = 1;
                                                            var1_1.imeOptions |= -2147483648;
                                                            break block16;
                                                        }
                                                        if (!s4.h.x(var2_9, 3)) break block30;
                                                        var1_1.inputType = 2;
                                                        break block16;
                                                    }
                                                    if (!s4.h.x(var2_9, 4)) break block31;
                                                    var1_1.inputType = 3;
                                                    break block16;
                                                }
                                                if (s4.h.x(var2_9, 5)) {
                                                    var2_9 = 17;
lbl75:
                                                    // 5 sources

                                                    while (true) {
                                                        var1_1.inputType = var2_9;
                                                        break block16;
                                                        break;
                                                    }
                                                }
                                                if (!s4.h.x(var2_9, 6)) break block32;
                                                var2_9 = 33;
                                                ** GOTO lbl75
                                            }
                                            if (!s4.h.x(var2_9, 7)) break block33;
                                            var2_9 = 129;
                                            ** GOTO lbl75
                                        }
                                        if (!s4.h.x(var2_9, 8)) break block34;
                                        var2_9 = 18;
                                        ** GOTO lbl75
                                    }
                                    if (s4.h.x(var2_9, 9)) {
                                        var2_9 = 8194;
                                        ** continue;
                                    }
                                    break block35;
                                }
                                if (!var6_8 && ((var2_9 = var1_1.inputType) & 1) == 1) {
                                    var1_1.inputType = var2_9 | 131072;
                                    if (q1.h.a((int)var4_5, (int)1)) {
                                        var1_1.imeOptions |= 0x40000000;
                                    }
                                }
                                var2_9 = var3_7;
                                if ((var1_1.inputType & 1) == 1) {
                                    var2_9 = 1;
                                }
                                var5_6 = var11_4.c;
                                if (var2_9 == 0) break block36;
                                var2_9 = var11_4.b;
                                if (q4.a.N((int)var2_9, (int)1)) {
                                    var2_9 = var1_1.inputType | 4096;
lbl107:
                                    // 3 sources

                                    while (true) {
                                        var1_1.inputType = var2_9;
                                        break block17;
                                        break;
                                    }
                                }
                                if (!q4.a.N((int)var2_9, (int)2)) break block37;
                                var2_9 = var1_1.inputType | 8192;
                                ** GOTO lbl107
                            }
                            if (q4.a.N((int)var2_9, (int)3)) {
                                var2_9 = var1_1.inputType | 16384;
                                ** continue;
                            }
                        }
                        if (var5_6) {
                            var1_1.inputType |= 32768;
                        }
                    }
                    var2_9 = k1.y.c;
                    var7_10 = var10_3.b;
                    var1_1.initialSelStart = (int)(var7_10 >> 32);
                    var1_1.initialSelEnd = (int)(var7_10 & 0xFFFFFFFFL);
                    u2.c.a((EditorInfo)var1_1, (CharSequence)var10_3.a.s);
                    var1_1.imeOptions |= 0x2000000;
                    if (androidx.emoji2.text.l.c() && (var11_4 = androidx.emoji2.text.l.a()).b() == 1) {
                        if (var1_1.extras == null) {
                            var1_1.extras = new Bundle();
                        }
                        var11_4.e.C(var1_1);
                    }
                    var10_3 = new q1.s(var10_3, new b0((c0)var9_2 /* !! */ ), var5_6);
                    var9_2 /* !! */ .f.add(new WeakReference<y>(var10_3));
                    break block18;
                }
                throw new IllegalStateException("Invalid Keyboard Type".toString());
            }
            throw new IllegalStateException("invalid ImeAction".toString());
        }
        return var10_3;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Object[] objectArray = this.getSnapshotObserver();
        l0.h h3 = objectArray.a.g;
        if (h3 != null) {
            h3.a();
        }
        objectArray = objectArray.a;
        h3 = objectArray.f;
        // MONITORENTER : h3
        objectArray = objectArray.f;
        int n3 = objectArray.u;
        if (n3 > 0) {
            int n4;
            objectArray = objectArray.s;
            int n5 = 0;
            do {
                l0.y y2 = (l0.y)objectArray[n5];
                y2.e.b();
                d0.b b2 = y2.f;
                b2.a = 0;
                k.H((Object[])((Object[])b2.b));
                k.H((Object[])((Object[])b2.c));
                y2.k.b();
                y2.l.clear();
                n5 = n4 = n5 + 1;
            } while (n4 < n3);
        }
        h3 = this.getViewTreeOwners();
        if (h3 != null && (h3 = h3.a) != null && (h3 = h3.getLifecycle()) != null) {
            h3.b((androidx.lifecycle.u)this);
        }
        if (AndroidComposeView.a() && (h3 = this.K) != null) {
            o0.g.a.b((o0.a)h3);
        }
        this.getViewTreeObserver().removeOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener)this.j0);
        this.getViewTreeObserver().removeOnScrollChangedListener((ViewTreeObserver.OnScrollChangedListener)this.k0);
        this.getViewTreeObserver().removeOnTouchModeChangeListener((ViewTreeObserver.OnTouchModeChangeListener)this.l0);
    }

    public final void onDraw(Canvas canvas) {
        v4.d.m((Object)canvas, (String)"canvas");
    }

    public final void onFocusChanged(boolean bl, int n3, Rect object) {
        super.onFocusChanged(bl, n3, (Rect)object);
        object = new StringBuilder("Owner FocusChanged(");
        ((StringBuilder)object).append(bl);
        ((StringBuilder)object).append(')');
        Log.d((String)"Compose Focus", (String)((StringBuilder)object).toString());
        if (bl) {
            object = ((g)this.getFocusOwner()).a;
            if (((q0.q)object).C == q0.p.v) {
                ((q0.q)object).C = q0.p.s;
            }
        } else {
            a.d(((g)this.getFocusOwner()).a, true, true);
        }
    }

    public final void onLayout(boolean bl, int n3, int n4, int n5, int n6) {
        r.j0 j02 = this.D0;
        this.U.f(j02);
        this.S = null;
        this.G();
        if (this.Q != null) {
            this.getAndroidViewsHandler$ui_release().layout(0, 0, n5 - n3, n6 - n4);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void onMeasure(int n3, int n4) {
        Throwable throwable2;
        block7: {
            t0 t02;
            block6: {
                t02 = this.U;
                Trace.beginSection((String)"AndroidOwner:onMeasure");
                try {
                    if (this.isAttachedToWindow()) break block6;
                    this.n(this.getRoot());
                }
                catch (Throwable throwable2) {
                    break block7;
                }
            }
            y6.e e3 = AndroidComposeView.g(n3);
            n3 = ((Number)e3.s).intValue();
            int n5 = ((Number)e3.t).intValue();
            e3 = AndroidComposeView.g(n4);
            long l2 = a6.b.a((int)n3, (int)n5, (int)((Number)e3.s).intValue(), (int)((Number)e3.t).intValue());
            e3 = this.S;
            if (e3 == null) {
                e3 = new w1.a(l2);
                this.S = e3;
                this.T = false;
            } else if (!w1.a.b((long)e3.a, (long)l2)) {
                this.T = true;
            }
            t02.o(l2);
            t02.g();
            this.setMeasuredDimension(this.getRoot().Q.k.s, this.getRoot().Q.k.t);
            if (this.Q != null) {
                this.getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec((int)this.getRoot().Q.k.s, (int)0x40000000), View.MeasureSpec.makeMeasureSpec((int)this.getRoot().Q.k.t, (int)0x40000000));
            }
            Trace.endSection();
            return;
        }
        Trace.endSection();
        throw throwable2;
    }

    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int n3) {
        o0.a a2;
        if (AndroidComposeView.a() && viewStructure != null && (a2 = this.K) != null) {
            o0.d d2 = o0.d.a;
            Object object = a2.b;
            n3 = d2.a(viewStructure, ((o0.h)object).a.size());
            o0.f f2 = ((o0.h)object).a.entrySet().iterator();
            while (f2.hasNext()) {
                object = f2.next();
                int n4 = ((Number)object.getKey()).intValue();
                a2.a.v(object.getValue());
                object = d2.b(viewStructure, n3);
                if (object == null) {
                    ++n3;
                    continue;
                }
                f2 = o0.f.a;
                viewStructure = f2.a(viewStructure);
                v4.d.j((Object)viewStructure);
                f2.g((ViewStructure)object, (AutofillId)viewStructure, n4);
                d2.d((ViewStructure)object, n4, a2.a.getContext().getPackageName(), null, null);
                f2.h((ViewStructure)object, 1);
                throw null;
            }
        }
    }

    public final void onRtlPropertiesChanged(int n3) {
        if (this.t) {
            i i2;
            i i3 = i2 = i.s;
            if (n3 != 0) {
                i3 = n3 != 1 ? i2 : i.t;
            }
            this.setLayoutDirection(i3);
            i2 = (g)this.getFocusOwner();
            i2.getClass();
            i2.d = i3;
        }
    }

    public final void onWindowFocusChanged(boolean bl) {
        this.x.a.a((Object)bl);
        this.F0 = true;
        super.onWindowFocusChanged(bl);
        if (bl) {
            bl = n1.a();
            if (this.getShowLayoutBounds() != bl) {
                this.setShowLayoutBounds(bl);
                AndroidComposeView.m(this.getRoot());
            }
        }
    }

    public final boolean p(MotionEvent motionEvent) {
        float f2 = motionEvent.getX();
        float f3 = motionEvent.getY();
        boolean bl = 0.0f <= f2 && f2 <= (float)this.getWidth() && 0.0f <= f3 && f3 <= (float)this.getHeight();
        return bl;
    }

    public final boolean q(MotionEvent motionEvent) {
        int n3 = motionEvent.getPointerCount();
        boolean bl = true;
        if (n3 != 1) {
            return true;
        }
        MotionEvent motionEvent2 = this.w0;
        boolean bl2 = bl;
        if (motionEvent2 != null) {
            bl2 = bl;
            if (motionEvent.getRawX() == motionEvent2.getRawX()) {
                bl2 = bl;
                if (motionEvent.getRawY() == motionEvent2.getRawY()) {
                    bl2 = false;
                }
            }
        }
        return bl2;
    }

    public final long r(long l2) {
        this.z();
        l2 = s0.z.d((float[])this.b0, (long)l2);
        float f2 = r0.c.c((long)l2);
        float f3 = r0.c.c((long)this.f0);
        float f4 = r0.c.d((long)l2);
        return s7.z.f(f3 + f2, r0.c.d((long)this.f0) + f4);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void s(boolean bl) {
        Throwable throwable2;
        block5: {
            r.j0 j02;
            t0 t02;
            block4: {
                t02 = this.U;
                Trace.beginSection((String)"AndroidOwner:measureAndLayout");
                if (bl) {
                    try {
                        j02 = this.D0;
                        break block4;
                    }
                    catch (Throwable throwable2) {
                        break block5;
                    }
                }
                j02 = null;
            }
            if (t02.f(j02)) {
                this.requestLayout();
            }
            t02.a(false);
            Trace.endSection();
            return;
        }
        Trace.endSection();
        throw throwable2;
    }

    public final void setConfigurationChangeObserver(i7.c c3) {
        v4.d.m((Object)c3, (String)"<set-?>");
        this.J = c3;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long l2) {
        this.d0 = l2;
    }

    public final void setOnViewTreeOwnersAvailable(i7.c c3) {
        v4.d.m((Object)c3, (String)"callback");
        r r2 = this.getViewTreeOwners();
        if (r2 != null) {
            c3.invoke((Object)r2);
        }
        if (!this.isAttachedToWindow()) {
            this.i0 = c3;
        }
    }

    public void setShowLayoutBounds(boolean bl) {
        this.P = bl;
    }

    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void t(g1 g12, boolean bl) {
        v4.d.m((Object)g12, (String)"layer");
        ArrayList<g1> arrayList = this.E;
        if (!bl) {
            if (!this.G) {
                arrayList.remove(g12);
                arrayList = this.F;
                if (arrayList != null) {
                    arrayList.remove(g12);
                }
            }
        } else if (!this.G) {
            arrayList.add(g12);
        } else {
            ArrayList arrayList2 = this.F;
            arrayList = arrayList2;
            if (arrayList2 == null) {
                this.F = arrayList = new ArrayList<g1>();
            }
            arrayList.add(g12);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void u() {
        int n3;
        int n4;
        x0 x02;
        Object[] objectArray;
        if (this.L) {
            objectArray = this.getSnapshotObserver().a;
            objectArray.getClass();
            x02 = objectArray.f;
            // MONITORENTER : x02
            objectArray = objectArray.f;
            int n5 = objectArray.u;
            if (n5 > 0) {
                objectArray = objectArray.s;
                n4 = 0;
                do {
                    ((l0.y)objectArray[n4]).d();
                    n4 = n3 = n4 + 1;
                } while (n3 < n5);
            }
            this.L = false;
        }
        if ((x02 = this.Q) != null) {
            AndroidComposeView.e((ViewGroup)x02);
        }
        while (this.z0.k()) {
            n3 = this.z0.u;
            for (n4 = 0; n4 < n3; ++n4) {
                objectArray = this.z0.s;
                x02 = (i7.a)objectArray[n4];
                objectArray[n4] = null;
                if (x02 == null) continue;
                x02.invoke();
            }
            this.z0.n(0, n3);
        }
    }

    public final void v(i0 i02) {
        v4.d.m((Object)i02, (String)"layoutNode");
        h0 h02 = this.C;
        ((Object)((Object)h02)).getClass();
        h02.s = true;
        if (h02.s()) {
            h02.t(i02);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void w(i0 i02, boolean bl, boolean bl2) {
        v4.d.m((Object)i02, (String)"layoutNode");
        t0 t02 = this.U;
        if (bl) {
            if (!t02.l(i02, bl2)) return;
        } else if (!t02.n(i02, bl2)) return;
        this.C(i02);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void x(i0 i02, boolean bl, boolean bl2) {
        v4.d.m((Object)i02, (String)"layoutNode");
        t0 t02 = this.U;
        if (bl) {
            if (!t02.k(i02, bl2)) return;
        } else if (!t02.m(i02, bl2)) return;
        this.C(null);
    }

    public final void y() {
        h0 h02 = this.C;
        h02.s = true;
        if (h02.s() && !h02.C) {
            h02.C = true;
            h02.j.post((Runnable)h02.D);
        }
    }

    public final void z() {
        long l2;
        if (!this.e0 && (l2 = AnimationUtils.currentAnimationTimeMillis()) != this.d0) {
            this.d0 = l2;
            Object object = this.E0;
            Object object2 = this.b0;
            object.a((View)this, object2);
            j1.p((float[])object2, (float[])this.c0);
            object = this.getParent();
            object2 = (Object)this;
            while (object instanceof ViewGroup) {
                object2 = (View)object;
                object = ((ViewGroup)object2).getParent();
            }
            object = this.a0;
            object2.getLocationOnScreen((int[])object);
            float f2 = (float)object[0];
            float f3 = (float)object[1];
            object2.getLocationInWindow((int[])object);
            this.f0 = s7.z.f(f2 - (float)object[0], f3 - (float)object[1]);
        }
    }
}
