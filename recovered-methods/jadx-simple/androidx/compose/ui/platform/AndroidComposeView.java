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
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.input.key.OnKeyEventElement;
import androidx.compose.ui.input.rotary.OnRotaryScrollEventElement;
import com.google.android.gms.internal.measurement.r4;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor", "VisibleForTests"})
public final class AndroidComposeView extends ViewGroup implements g1.j1, g1.p1, b1.y, androidx.lifecycle.f {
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
    public final g1.l1 O;
    public boolean P;
    public x0 Q;
    public k1 R;
    public w1.a S;
    public boolean T;
    public final g1.t0 U;
    public final w0 V;
    public long W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final int[] f859a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final float[] f860b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final float[] f861c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f862d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f863e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f864f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f865g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final c0.m1 f866h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public i7.c f867i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final o f868j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final p f869k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final q f870l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final q1.q f871m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final q1.a0 f872n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final n1 f873o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final c0.m1 f874p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f875q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final c0.m1 f876r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f877s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final j6.d f878s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f879t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final y0.c f880t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final g1.k0 f881u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final f1.e f882u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public w1.c f883v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final n1 f884v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final q0.g f885w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public MotionEvent f886w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final q2 f887x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public long f888x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final d.g0 f889y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final r4 f890y0;
    public final g1.i0 z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final d0.h f891z0;

    static {
    }

    /* JADX WARN: Type inference failed for: r6v5, types: [androidx.compose.ui.platform.o] */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.compose.ui.platform.p] */
    /* JADX WARN: Type inference failed for: r6v7, types: [androidx.compose.ui.platform.q] */
    public AndroidComposeView(Context r12) {
        super(r12);
        this.f877s = r0.c.f7785d;
        this.f879t = true;
        this.f881u = new g1.k0();
        this.f883v = s4.h.a(r12);
        i1.h r8 = new i1.h(false, t.f1091v, t.M);
        this.f885w = new q0.g(new s(this, 1));
        this.f887x = new q2();
        int r9 = 2;
        OnKeyEventElement r10 = new OnKeyEventElement(new s(this, r9));
        OnRotaryScrollEventElement r11 = new OnRotaryScrollEventElement();
        this.f889y = new d.g0(9, null);
        int r13 = 3;
        g1.i0 r14 = new g1.i0(false, 3);
        r14.L(e1.l0.f4117a);
        w1.b r15 = getDensity();
        v4.d.m(r15, "value");
        if (v4.d.c(r14.G, r15) == true) goto L8;
        r14.G = r15;
        r14.s();
        g1.i0 r16 = r14.k();
        if (r16 == null) goto L7;
        r16.p();
    L7:
        r14.r();
    L8:
        r14.M(a2.a.b(r8, r11).c(((q0.g) getFocusOwner()).f7352c).c(r10));
        this.z = r14;
        this.A = this;
        this.B = new i1.l(getRoot());
        h0 r17 = new h0(this);
        this.C = r17;
        this.D = new o0.h();
        this.E = new ArrayList();
        this.H = new b1.e();
        this.I = new a0.a0(getRoot());
        this.J = t.f1089t;
        if (a() == false) goto L11;
        o0.a r18 = new o0.a(this, getAutofillTree());
    L12:
        this.K = r18;
        this.M = new m(r12);
        l r19 = new l();
        Object r20 = r12.getSystemService("accessibility");
        v4.d.k(r20, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager r21 = (AccessibilityManager) r20;
        this.N = r19;
        this.O = new g1.l1(new s(this, r13));
        this.U = new g1.t0(getRoot());
        ViewConfiguration r22 = ViewConfiguration.get(r12);
        v4.d.l(r22, "get(context)");
        this.V = new w0(r22);
        this.W = a6.b.c(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.f859a0 = new int[]{0, 0};
        int r23 = 16;
        this.f860b0 = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.f861c0 = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.f862d0 = -1;
        this.f864f0 = r0.c.f7784c;
        this.f865g0 = true;
        c0.v2 r24 = c0.v2.f2645a;
        this.f866h0 = c0.e0.z(null, r24);
        this.f868j0 = new o(this);
        this.f869k0 = new p(this);
        this.f870l0 = new q(this);
        this.f871m0 = new q1.q(new s.t(7, this));
        q1.q r25 = getPlatformTextInputPluginRegistry();
        q1.b r26 = q1.b.f7376a;
        r25.getClass();
        l0.v r27 = r25.f7408b;
        q1.p r28 = (q1.p) r27.get(r26);
        if (r28 != null) goto L15;
        Object r29 = r25.f7407a.invoke(r26, new q1.o());
        v4.d.k(r29, "null cannot be cast to non-null type T of androidx.compose.ui.text.input.PlatformTextInputPluginRegistryImpl.instantiateAdapter");
        q1.p r110 = new q1.p(r25, (q1.l) r29);
        r27.put(r26, r110);
        r28 = r110;
    L15:
        r28.f7405b.a(Integer.valueOf(r28.a() + 1));
        q1.l r30 = r28.f7404a;
        v4.d.m(r30, "adapter");
        this.f872n0 = ((q1.a) r30).f7374a;
        this.f873o0 = new n1();
        this.f874p0 = c0.e0.z(a6.b.l(r12), c0.c2.f2427a);
        Configuration r31 = r12.getResources().getConfiguration();
        v4.d.l(r31, "context.resources.configuration");
        int r32 = Build.VERSION.SDK_INT;
        if (r32 < 31) goto L18;
        int r33 = n.a(r31);
    L19:
        this.f875q0 = r33;
        Configuration r111 = r12.getResources().getConfiguration();
        v4.d.l(r111, "context.resources.configuration");
        int r112 = r111.getLayoutDirection();
        w1.i r34 = w1.i.f9613s;
        if (r112 == 0) goto L24;
        if (r112 != 1) goto L24;
        r34 = w1.i.f9614t;
    L24:
        this.f876r0 = c0.e0.z(r34, r24);
        this.f878s0 = new j6.d();
        if (isInTouchMode() == false) goto L27;
        r9 = 1;
    L27:
        this.f880t0 = new y0.c(r9);
        this.f882u0 = new f1.e(this);
        this.f884v0 = new n1();
        this.f890y0 = new r4(4);
        d0.h r113 = new d0.h();
        r113.f3807s = new i7.a[16];
        r113.f3809u = 0;
        this.f891z0 = r113;
        this.A0 = new androidx.activity.f(5, this);
        this.B0 = new androidx.activity.b(6, this);
        this.D0 = new r.j0(r23, this);
        if (r32 < 29) goto L30;
        y0 r35 = new a1();
    L31:
        this.E0 = r35;
        setWillNotDraw(false);
        setFocusable(true);
        if (r32 < 26) goto L34;
        l0.f1034a.a(this, 1, false);
    L34:
        setFocusableInTouchMode(true);
        setClipChildren(false);
        r2.y0.p(this, r17);
        getRoot().b(this);
        if (r32 < 29) goto L37;
        j0.f1022a.a(this);
    L37:
        this.G0 = new u(this);
        return;
    L30:
        r35 = new z0();
        goto L31
    L18:
        r33 = 0;
        goto L19
    L11:
        r18 = null;
        goto L12
    }

    public static boolean a() {
        if (Build.VERSION.SDK_INT < 26) goto L5;
        return true;
    L5:
        return false;
    }

    public static void e(ViewGroup r8) {
        int r9 = r8.getChildCount();
        int r10 = 0;
    L3:
        if (r10 >= r9) goto L11;
        View r11 = r8.getChildAt(r10);
        if ((r11 instanceof AndroidComposeView) == false) goto L8;
        ((AndroidComposeView) r11).u();
    L10:
        r10 = r10 + 1;
        goto L3
    L8:
        if ((r11 instanceof ViewGroup) == false) goto L10;
        e((ViewGroup) r11);
        goto L10
    }

    public static y6.e g(int r8) {
        int r9 = View.MeasureSpec.getMode(r8);
        int r10 = View.MeasureSpec.getSize(r8);
        if (r9 == Integer.MIN_VALUE) goto L12;
        if (r9 == 0) goto L14;
        if (r9 != 1073741824) goto L9;
        return new y6.e(Integer.valueOf(r10), Integer.valueOf(r10));
    L9:
        throw new IllegalStateException();
    L14:
        return new y6.e(0, Integer.MAX_VALUE);
    L12:
        return new y6.e(0, Integer.valueOf(r10));
    }

    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    public static View k(View r8, int r9) {
        if (Build.VERSION.SDK_INT >= 29) goto L15;
        int r10 = 0;
        Method r11 = View.class.getDeclaredMethod("getAccessibilityViewId", new Class[0]);
        r11.setAccessible(true);
        if (v4.d.c(r11.invoke(r8, new Object[0]), Integer.valueOf(r9)) == false) goto L8;
        return r8;
    L8:
        if ((r8 instanceof ViewGroup) == false) goto L19;
        ViewGroup r12 = (ViewGroup) r8;
        int r13 = r12.getChildCount();
    L10:
        if (r10 >= r13) goto L20;
        View r14 = r12.getChildAt(r10);
        v4.d.l(r14, "currentView.getChildAt(i)");
        View r15 = k(r14, r9);
        if (r15 != null) goto L13;
        r10 = r10 + 1;
        goto L10
    L13:
        return r15;
    L20:
        return null;
    L19:
        return null;
    L15:
        return null;
    }

    public static void m(g1.i0 r8) {
        r8.r();
        d0.h r9 = r8.m();
        int r10 = r9.f3809u;
        if (r10 <= 0) goto L7;
        Object[] r11 = r9.f3807s;
        int r12 = 0;
    L5:
        m((g1.i0) r11[r12]);
        r12 = r12 + 1;
        if (r12 < r10) goto L5;
        return;
    }

    public static boolean o(MotionEvent r8) {
        float r9 = r8.getX();
        if (Float.isInfinite(r9) == false) goto L5;
    L19:
        return true;
    L5:
        if (Float.isNaN(r9) == true) goto L19;
        float r10 = r8.getY();
        if (Float.isInfinite(r10) == true) goto L19;
        if (Float.isNaN(r10) == true) goto L19;
        float r11 = r8.getRawX();
        if (Float.isInfinite(r11) == true) goto L19;
        if (Float.isNaN(r11) == true) goto L19;
        float r12 = r8.getRawY();
        if (Float.isInfinite(r12) == true) goto L19;
        if (Float.isNaN(r12) == true) goto L19;
        return false;
    }

    private void setFontFamilyResolver(p1.d r8) {
        a(r8);
    }

    private void setLayoutDirection(w1.i r8) {
        a(r8);
    }

    private final void setViewTreeOwners(r r8) {
        a(r8);
    }

    public final boolean A(g1.g1 r8) {
        v4.d.m(r8, "layer");
        k1 r9 = this.R;
        r4 r10 = this.f890y0;
        if (r9 != null) goto L5;
    L12:
        boolean r11 = true;
    L13:
        if (r11 == false) goto L15;
        r10.d();
        ((d0.h) r10.f3123t).b(new WeakReference(r8, (ReferenceQueue) r10.f3124u));
    L15:
        return r11;
    L5:
        if (k2.K == true) goto L12;
        if (Build.VERSION.SDK_INT >= 23) goto L12;
        r10.d();
        if (((d0.h) r10.f3123t).f3809u < 10) goto L12;
        r11 = false;
        goto L13
    }

    public final void B(i7.a r8) {
        v4.d.m(r8, "listener");
        d0.h r9 = this.f891z0;
        if (r9.h(r8) == true) goto L6;
        r9.b(r8);
        return;
    }

    public final void C(g1.i0 r8) {
        if (isLayoutRequested() == false) goto L5;
        return;
    L5:
        if (isAttachedToWindow() == false) goto L40;
        if (r8 == null) goto L25;
    L7:
        if (r8 == null) goto L21;
        if (r8.Z != 1) goto L21;
        if (this.T == true) goto L19;
        g1.i0 r9 = r8.k();
        if (r9 == null) goto L21;
        long r10 = r9.P.f4608b.f4111v;
        if (w1.a.f(r10) != w1.a.h(r10)) goto L19;
        if (w1.a.e(r10) == w1.a.g(r10)) goto L21;
    L19:
        r8 = r8.k();
    L21:
        if (r8 != getRoot()) goto L25;
        requestLayout();
        return;
    L25:
        if (getWidth() != 0) goto L27;
    L30:
        requestLayout();
        return;
    L27:
        if (getHeight() == 0) goto L30;
        invalidate();
        return;
    }

    public final long D(long r8) {
        z();
        float r9 = r0.c.c(r8) - r0.c.c(this.f864f0);
        float r10 = r0.c.d(r8) - r0.c.d(this.f864f0);
        return s0.z.d(this.f861c0, s7.z.f(r9, r10));
    }

    public final int E(MotionEvent r8) {
        int r9 = 0;
        if (this.F0 == false) goto L5;
        this.F0 = false;
        int r10 = r8.getMetaState();
        getClass();
        b1.x r11 = new b1.x(r10);
        q2.f1066b.a(r11);
    L5:
        b1.e r12 = this.H;
        b1.t r13 = r12.a(r8, this);
        a0.a0 r14 = this.I;
        if (r13 == null) goto L25;
        List r15 = r13.f2230a;
        ListIterator r16 = r15.listIterator(r15.size());
    L9:
        if (r16.hasPrevious() == false) goto L13;
        Object r17 = r16.previous();
        if (((b1.u) r17).f2236e == false) goto L9;
    L14:
        b1.u r18 = (b1.u) r17;
        if (r18 == null) goto L17;
        this.f877s = r18.f2235d;
    L17:
        r9 = r14.d(r13, this, p(r8));
        int r19 = r8.getActionMasked();
        if (r19 == 0) goto L22;
        if (r19 == 5) goto L22;
    L26:
        return r9;
    L22:
        if ((r9 & 1) != 0) goto L26;
        int r20 = r8.getPointerId(r8.getActionIndex());
        r12.f2172c.delete(r20);
        r12.f2171b.delete(r20);
        goto L26
    L13:
        r17 = null;
        goto L14
    L25:
        r14.e();
        goto L26
    }

    public final void F(MotionEvent r19, int r20, long r21, boolean r23) {
        int r8 = r19.getActionMasked();
        int r9 = -1;
        if (r8 == 1) goto L9;
        if (r8 != 6) goto L13;
        r9 = r19.getActionIndex();
    L13:
        int r10 = r19.getPointerCount();
        if (r9 < 0) goto L16;
        int r11 = 1;
    L17:
        int r12 = r10 - r11;
        if (r12 != 0) goto L20;
        return;
    L20:
        MotionEvent.PointerProperties[] r13 = new MotionEvent.PointerProperties[r12];
        int r14 = 0;
    L21:
        if (r14 >= r12) goto L23;
        r13[r14] = new MotionEvent.PointerProperties();
        r14 = r14 + 1;
        goto L21
    L23:
        MotionEvent.PointerCoords[] r15 = new MotionEvent.PointerCoords[r12];
        int r16 = 0;
    L24:
        if (r16 >= r12) goto L26;
        r15[r16] = new MotionEvent.PointerCoords();
        r16 = r16 + 1;
        goto L24
    L26:
        int r17 = 0;
    L27:
        if (r17 >= r12) goto L34;
        if (r9 < 0) goto L32;
        if (r17 < r9) goto L32;
        int r18 = 1;
    L33:
        int r22 = r18 + r17;
        r19.getPointerProperties(r22, r13[r17]);
        MotionEvent.PointerCoords r110 = r15[r17];
        r19.getPointerCoords(r22, r110);
        long r111 = r(s7.z.f(r110.x, r110.y));
        r110.x = r0.c.c(r111);
        r110.y = r0.c.d(r111);
        r17 = r17 + 1;
    L32:
        r18 = 0;
        goto L33
    L34:
        if (r23 == false) goto L36;
        int r112 = 0;
    L38:
        if (r19.getDownTime() != r19.getEventTime()) goto L40;
        long r24 = r21;
    L41:
        long r25 = r24;
        MotionEvent r26 = MotionEvent.obtain(r25, r21, r20, r12, r13, r15, r19.getMetaState(), r112, r19.getXPrecision(), r19.getYPrecision(), r19.getDeviceId(), r19.getEdgeFlags(), r19.getSource(), r19.getFlags());
        v4.d.l(r26, "event");
        b1.t r27 = a(r26, this);
        v4.d.j(r27);
        d(r27, this, true);
        r26.recycle();
        return;
    L40:
        r24 = r19.getDownTime();
        goto L41
    L36:
        r112 = r19.getButtonState();
        goto L38
    L16:
        r11 = 0;
        goto L17
    L9:
        if (r20 == 9) goto L13;
        if (r20 == 10) goto L13;
        r9 = 0;
        goto L13
    }

    public final void G() {
        int[] r8 = this.f859a0;
        getLocationOnScreen(r8);
        long r9 = this.W;
        int r10 = w1.g.f9610c;
        int r11 = (int) (r9 >> 32);
        int r12 = (int) (r9 & 4294967295L);
        boolean r13 = false;
        int r14 = r8[0];
        if (r11 == r14) goto L5;
    L6:
        this.W = a6.b.c(r14, r8[1]);
        if (r11 == Integer.MAX_VALUE) goto L10;
        if (r12 == Integer.MAX_VALUE) goto L10;
        getRoot().Q.f4573k.O();
        r13 = true;
    L10:
        a(r13);
        return;
    L5:
        if (r12 == r8[1]) goto L10;
        goto L6
    }

    @Override // android.view.View
    public final void autofill(SparseArray r9) {
        v4.d.m(r9, "values");
        if (a() == false) goto L24;
        o0.a r8 = this.K;
        if (r8 == null) goto L31;
        int r10 = r9.size();
        int r11 = 0;
    L7:
        if (r11 >= r10) goto L32;
        int r12 = r9.keyAt(r11);
        AutofillValue r13 = j.c(r9.get(r12));
        o0.f r14 = o0.f.f6818a;
        v4.d.l(r13, "value");
        if (r14.d(r13) == false) goto L12;
        String r15 = r14.i(r13).toString();
        o0.h r16 = r8.f6815b;
        r16.getClass();
        v4.d.m(r15, "value");
        a2.a.v(r16.f6820a.get(Integer.valueOf(r12)));
    L17:
        r11 = r11 + 1;
        goto L7
    L12:
        if (r14.b(r13) == true) goto L23;
        if (r14.c(r13) == true) goto L21;
        if (r14.e(r13) == false) goto L17;
        throw new y6.d("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
    L21:
        throw new y6.d("An operation is not implemented: b/138604541: Add onFill() callback for list");
    L23:
        throw new y6.d("An operation is not implemented: b/138604541: Add onFill() callback for date");
    L32:
        return;
    L31:
        return;
    }

    @Override // androidx.lifecycle.f
    public final void b(androidx.lifecycle.v r8) {
        setShowLayoutBounds(n1.a());
    }

    @Override // androidx.lifecycle.f
    public final void c(androidx.lifecycle.v r8) {
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int r8) {
        long r9 = this.f877s;
        return this.C.l(false, r8, r9);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int r8) {
        long r9 = this.f877s;
        return this.C.l(true, r8, r9);
    }

    @Override // androidx.lifecycle.f
    public final void d(androidx.lifecycle.v r8) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas r8) {
        v4.d.m(r8, "canvas");
        if (isAttachedToWindow() == true) goto L5;
        m(getRoot());
    L5:
        g1.h1.a(this);
        this.G = true;
        d.g0 r9 = this.f889y;
        s0.b r10 = (s0.b) r9.f3661t;
        Canvas r11 = r10.f8356a;
        r10.getClass();
        r10.f8356a = r8;
        s0.b r12 = (s0.b) r9.f3661t;
        getRoot().g(r12);
        ((s0.b) r9.f3661t).r(r11);
        ArrayList r13 = this.E;
        if ((true ^ r13.isEmpty()) == false) goto L11;
        int r14 = r13.size();
        int r15 = 0;
    L8:
        if (r15 >= r14) goto L11;
        ((g1.g1) r13.get(r15)).f();
        r15 = r15 + 1;
    L11:
        if (k2.K == false) goto L13;
        int r16 = r8.save();
        r8.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
        super.dispatchDraw(r8);
        r8.restoreToCount(r16);
    L13:
        r13.clear();
        this.G = false;
        ArrayList r17 = this.F;
        if (r17 == null) goto L18;
        r13.addAll(r17);
        r17.clear();
        return;
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent r10) {
        v4.d.m(r10, "event");
        if (r10.getActionMasked() != 8) goto L64;
        if (r10.isFromSource(4194304) == false) goto L56;
        ViewConfiguration r8 = ViewConfiguration.get(getContext());
        float r9 = -r10.getAxisValue(26);
        Context r11 = getContext();
        int r12 = Build.VERSION.SDK_INT;
        if (r12 < 26) goto L9;
        Method r13 = r2.b1.f7827a;
        float r14 = r2.z0.b(r8);
    L10:
        float r15 = r14 * r9;
        Context r16 = getContext();
        if (r12 < 26) goto L13;
        float r17 = r2.z0.a(r8);
    L14:
        d1.c r18 = new d1.c(r15, r17 * r9, r10.getEventTime());
        q0.g r19 = (q0.g) getFocusOwner();
        r19.getClass();
        q0.q r110 = androidx.compose.ui.focus.a.f(r19.f7350a);
        ArrayList r20 = null;
        if (r110 == null) goto L20;
        g1.n r111 = g1.h.n(r110, 16384);
        if ((r111 instanceof d1.a) == true) goto L19;
        r111 = null;
    L19:
        d1.a r112 = (d1.a) r111;
    L21:
        if (r112 == null) goto L71;
        ArrayList r21 = g1.h.f(r112, 16384);
        if ((r21 instanceof List) == false) goto L25;
        r20 = r21;
    L25:
        if (r20 == null) goto L36;
        int r22 = r20.size() - 1;
        if (r22 < 0) goto L36;
    L28:
        int r23 = r22 - 1;
        i7.c r24 = ((d1.b) ((d1.a) r20.get(r22))).D;
        if (r24 != null) goto L31;
    L33:
        if (r23 < 0) goto L36;
        r22 = r23;
        goto L28
    L31:
        if (((Boolean) r24.invoke(r18)).booleanValue() == false) goto L33;
    L32:
        return true;
    L36:
        d1.b r113 = (d1.b) r112;
        i7.c r25 = r113.D;
        if (r25 != null) goto L39;
    L41:
        i7.c r114 = r113.C;
        if (r114 != null) goto L44;
    L46:
        if (r20 == null) goto L73;
        int r115 = r20.size();
        int r26 = 0;
    L48:
        if (r26 >= r115) goto L75;
        i7.c r27 = ((d1.b) ((d1.a) r20.get(r26))).C;
        if (r27 == null) goto L54;
        if (((Boolean) r27.invoke(r18)).booleanValue() == true) goto L32;
    L54:
        r26 = r26 + 1;
        goto L48
    L75:
        return false;
    L73:
        return false;
    L44:
        if (((Boolean) r114.invoke(r18)).booleanValue() == false) goto L46;
    L39:
        if (((Boolean) r25.invoke(r18)).booleanValue() == false) goto L41;
    L71:
        return false;
    L20:
        r112 = null;
        goto L21
    L13:
        r17 = r2.b1.a(r8, r16);
        goto L14
    L9:
        r14 = r2.b1.a(r8, r11);
        goto L10
    L56:
        if (o(r10) == true) goto L64;
        if (isAttachedToWindow() == false) goto L64;
        if ((l(r10) & 1) != 0) goto L32;
        return false;
    L64:
        return super.dispatchGenericMotionEvent(r10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent r22) {
        v4.d.m(r22, "event");
        boolean r8 = this.C0;
        androidx.activity.b r9 = this.B0;
        if (r8 == false) goto L6;
        removeCallbacks(r9);
        r9.run();
    L6:
        if (o(r22) == false) goto L8;
        return false;
    L8:
        if (isAttachedToWindow() == true) goto L11;
        return false;
    L11:
        if (r22.isFromSource(4098) == true) goto L13;
    L58:
        int r10 = r22.getActionMasked();
        if (r10 == 7) goto L75;
        if (r10 != 10) goto L78;
        if (p(r22) == false) goto L78;
        if (r22.getToolType(0) == 3) goto L72;
        MotionEvent r11 = this.f886w0;
        if (r11 == null) goto L69;
        r11.recycle();
    L69:
        this.f886w0 = MotionEvent.obtainNoHistory(r22);
        this.C0 = true;
        post(r9);
        return false;
    L72:
        if (r22.getButtonState() == 0) goto L78;
        return false;
    L78:
        if ((l(r22) & 1) == 0) goto L85;
        return true;
    L85:
        return false;
    L75:
        if (q(r22) == true) goto L78;
        return false;
    L13:
        if (r22.getToolType(0) != 1) goto L58;
        h0 r12 = this.C;
        r12.getClass();
        AccessibilityManager r13 = r12.f995f;
        if (r13.isEnabled() == true) goto L17;
    L19:
        boolean r14 = false;
    L20:
        if (r14 == false) goto L82;
        int r15 = r22.getAction();
        AndroidComposeView r16 = r12.f993d;
        if (r15 != 7) goto L25;
    L36:
        float r17 = r22.getX();
        float r18 = r22.getY();
        g1.h1.a(r16);
        g1.s r19 = new g1.s();
        g1.i0 r110 = r16.getRoot();
        long r20 = s7.z.f(r17, r18);
        r110.getClass();
        g1.x0 r21 = r110.P;
        r21.f4609c.n0(g1.c1.U, r21.f4609c.i0(r20), r19, true, true);
        g1.q1 r23 = (g1.q1) z6.o.K0(r19);
        if (r23 == null) goto L41;
        g1.i0 r24 = g1.h.q(r23);
        if (r24 == null) goto L41;
        g1.q1 r25 = s4.h.J(r24);
    L42:
        if (r25 == null) goto L50;
        i1.k r26 = new i1.k(r25, false, g1.h.q(r25));
        g1.c1 r27 = r26.b();
        if (r27 == null) goto L48;
        if (r27.q0() == true) goto L50;
    L48:
        if (r26.f5185f.b(i1.n.f5207m) == true) goto L50;
        g1.i0 r28 = g1.h.q(r25);
        a2.a.v(r16.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(r28));
        int r29 = r12.x(r28.f4515t);
    L51:
        boolean r30 = r16.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(r22);
        int r31 = r12.f994e;
        if (r31 == r29) goto L55;
        r12.f994e = r29;
        h0.A(r12, r29, 128, null, 12);
        h0.A(r12, r31, 256, null, 12);
    L55:
        if (r29 == Integer.MIN_VALUE) goto L81;
    L33:
        return true;
    L81:
        return r30;
    L50:
        r29 = Integer.MIN_VALUE;
    L41:
        r25 = null;
        goto L42
    L25:
        if (r15 == 9) goto L36;
        if (r15 != 10) goto L83;
        int r32 = r12.f994e;
        if (r32 == Integer.MIN_VALUE) goto L34;
        if (r32 == Integer.MIN_VALUE) goto L33;
        r12.f994e = Integer.MIN_VALUE;
        h0.A(r12, Integer.MIN_VALUE, 128, null, 12);
        h0.A(r12, r32, 256, null, 12);
        goto L33
    L34:
        r30 = r16.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(r22);
        goto L81
    L83:
        return false;
    L82:
        return false;
    L17:
        if (r13.isTouchExplorationEnabled() == false) goto L19;
        r14 = true;
        goto L20
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent r8) {
        v4.d.m(r8, "event");
        if (isFocused() == false) goto L71;
        int r9 = r8.getMetaState();
        getClass();
        q2.f1066b.a(new b1.x(r9));
        q0.g r10 = (q0.g) getFocusOwner();
        r10.getClass();
        q0.q r11 = androidx.compose.ui.focus.a.f(r10.f7350a);
        if (r11 == null) goto L69;
        n0.n r12 = r11.f6639s;
        if (r12.B == false) goto L67;
        ArrayList r13 = null;
        if ((r12.f6641u & 9216) == 0) goto L23;
        n0.n r14 = r12.f6643w;
        Object r15 = null;
    L11:
        if (r14 == null) goto L16;
        int r16 = r14.f6640t;
        if ((r16 & 9216) == 0) goto L22;
        if ((r16 & 1024) != 0) goto L16;
        if ((r14 instanceof z0.d) == false) goto L21;
        r15 = r14;
        goto L22
    L21:
        throw new IllegalStateException("Check failed.".toString());
    L22:
        r14 = r14.f6643w;
    L16:
        z0.d r17 = (z0.d) r15;
        if (r17 != null) goto L31;
        n0.n r18 = g1.h.n(r11, 8192);
        if ((r18 instanceof z0.d) == true) goto L29;
        r18 = null;
    L29:
        r17 = (z0.d) r18;
    L31:
        if (r17 == null) goto L83;
        ArrayList r19 = g1.h.f(r17, 8192);
        if ((r19 instanceof List) == false) goto L36;
        r13 = r19;
    L36:
        if (r13 == null) goto L47;
        int r20 = r13.size() - 1;
        if (r20 < 0) goto L47;
    L39:
        int r21 = r20 - 1;
        z0.c r22 = (z0.c) ((z0.d) r13.get(r20));
        r22.getClass();
        i7.c r23 = r22.D;
        if (r23 != null) goto L42;
    L44:
        if (r21 < 0) goto L47;
        r20 = r21;
        goto L39
    L42:
        if (((Boolean) r23.invoke(new z0.b(r8))).booleanValue() == false) goto L44;
    L43:
        return true;
    L47:
        z0.c r24 = (z0.c) r17;
        i7.c r25 = r24.D;
        if (r25 != null) goto L50;
    L52:
        i7.c r26 = r24.C;
        if (r26 != null) goto L55;
    L57:
        if (r13 == null) goto L85;
        int r27 = r13.size();
        int r28 = 0;
    L59:
        if (r28 >= r27) goto L86;
        z0.c r29 = (z0.c) ((z0.d) r13.get(r28));
        r29.getClass();
        i7.c r30 = r29.C;
        if (r30 == null) goto L65;
        if (((Boolean) r30.invoke(new z0.b(r8))).booleanValue() == true) goto L43;
    L65:
        r28 = r28 + 1;
        goto L59
    L86:
        return false;
    L85:
        return false;
    L55:
        if (((Boolean) r26.invoke(new z0.b(r8))).booleanValue() == false) goto L57;
    L50:
        if (((Boolean) r25.invoke(new z0.b(r8))).booleanValue() == false) goto L52;
    L83:
        return false;
    L23:
        r15 = null;
        goto L16
    L67:
        throw new IllegalStateException("Check failed.".toString());
    L69:
        throw new IllegalStateException("Event can't be processed because we do not have an active focus target.".toString());
    L71:
        return super.dispatchKeyEvent(r8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent r8) {
        v4.d.m(r8, "motionEvent");
        if (this.C0 == false) goto L14;
        androidx.activity.b r9 = this.B0;
        removeCallbacks(r9);
        MotionEvent r10 = this.f886w0;
        v4.d.j(r10);
        if (r8.getActionMasked() == 0) goto L7;
    L12:
        r9.run();
        goto L14
    L7:
        if (r10.getSource() != r8.getSource()) goto L12;
        if (r10.getToolType(0) != r8.getToolType(0)) goto L12;
        this.C0 = false;
    L14:
        if (o(r8) == false) goto L16;
        return false;
    L16:
        if (isAttachedToWindow() == true) goto L19;
        return false;
    L19:
        if (r8.getActionMasked() == 2) goto L21;
    L23:
        int r11 = l(r8);
        if ((r11 & 2) == 0) goto L27;
        getParent().requestDisallowInterceptTouchEvent(true);
    L27:
        if ((r11 & 1) == 0) goto L31;
        return true;
    L31:
        return false;
    L21:
        if (q(r8) == true) goto L23;
        return false;
    }

    public final View findViewByAccessibilityIdTraversal(int r8) {
        View r9 = null;
        if (Build.VERSION.SDK_INT < 29) goto L8;
        Method r10 = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", new Class[]{Integer.TYPE});     // Catch: NoSuchMethodException -> L10
        r10.setAccessible(true);     // Catch: NoSuchMethodException -> L10
        Object r11 = r10.invoke(this, new Object[]{Integer.valueOf(r8)});     // Catch: NoSuchMethodException -> L10
        if ((r11 instanceof View) == false) goto L11;
        r9 = (View) r11;     // Catch: NoSuchMethodException -> L10
    L11:
        goto L9
    L8:
        r9 = k(this, r8);     // Catch: NoSuchMethodException -> L10
    L9:
        return r9;
    }

    @Override // g1.j1
    public /* bridge */ /* synthetic */ i getAccessibilityManager() {
        return getAccessibilityManager();
    }

    public final x0 getAndroidViewsHandler$ui_release() {
        if (this.Q != null) goto L5;
        Context r8 = getContext();
        v4.d.l(r8, "context");
        x0 r9 = new x0(r8);
        this.Q = r9;
        addView(r9);
    L5:
        x0 r10 = this.Q;
        v4.d.j(r10);
        return r10;
    }

    @Override // g1.j1
    public o0.b getAutofill() {
        return this.K;
    }

    @Override // g1.j1
    public o0.h getAutofillTree() {
        return this.D;
    }

    @Override // g1.j1
    public m getClipboardManager() {
        return this.M;
    }

    public final i7.c getConfigurationChangeObserver() {
        return this.J;
    }

    @Override // g1.j1
    public w1.b getDensity() {
        return this.f883v;
    }

    @Override // g1.j1
    public q0.e getFocusOwner() {
        return this.f885w;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect r8) {
        v4.d.m(r8, "rect");
        q0.q r9 = androidx.compose.ui.focus.a.f(((q0.g) getFocusOwner()).f7350a);
        y6.l r10 = null;
        if (r9 == null) goto L5;
        r0.d r11 = androidx.compose.ui.focus.a.j(r9);
    L6:
        if (r11 == null) goto L8;
        r8.left = i8.d.X(r11.f7789a);
        r8.top = i8.d.X(r11.f7790b);
        r8.right = i8.d.X(r11.f7791c);
        r8.bottom = i8.d.X(r11.f7792d);
        r10 = y6.l.f10897a;
    L8:
        if (r10 != null) goto L11;
        super.getFocusedRect(r8);
        return;
    L11:
        return;
    L5:
        r11 = null;
        goto L6
    }

    @Override // g1.j1
    public p1.d getFontFamilyResolver() {
        return (p1.d) getValue();
    }

    @Override // g1.j1
    public p1.c getFontLoader() {
        return this.f873o0;
    }

    @Override // g1.j1
    public x0.a getHapticFeedBack() {
        return this.f878s0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return !((g1.r1) this.U.f4593b.f2470e).isEmpty();
    }

    @Override // g1.j1
    public y0.b getInputModeManager() {
        return this.f880t0;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.f862d0;
    }

    @Override // android.view.View, android.view.ViewParent, g1.j1
    public w1.i getLayoutDirection() {
        return (w1.i) getValue();
    }

    public long getMeasureIteration() {
        g1.t0 r8 = this.U;
        if (r8.f4594c == false) goto L7;
        return r8.f4597f;
    L7:
        throw new IllegalArgumentException("measureIteration should be only used during the measure/layout pass".toString());
    }

    @Override // g1.j1
    public f1.e getModifierLocalManager() {
        return this.f882u0;
    }

    @Override // g1.j1
    public /* bridge */ /* synthetic */ q1.n getPlatformTextInputPluginRegistry() {
        return getPlatformTextInputPluginRegistry();
    }

    @Override // g1.j1
    public b1.o getPointerIconService() {
        return this.G0;
    }

    public g1.i0 getRoot() {
        return this.z;
    }

    public g1.p1 getRootForTest() {
        return this.A;
    }

    public i1.l getSemanticsOwner() {
        return this.B;
    }

    @Override // g1.j1
    public g1.k0 getSharedDrawScope() {
        return this.f881u;
    }

    @Override // g1.j1
    public boolean getShowLayoutBounds() {
        return this.P;
    }

    @Override // g1.j1
    public g1.l1 getSnapshotObserver() {
        return this.O;
    }

    public q1.z getTextInputForTests() {
        q1.p r8 = (q1.p) getPlatformTextInputPluginRegistry().f7408b.get(null);
        if (r8 == null) goto L5;
        q1.l r9 = r8.f7404a;
    L6:
        if (r9 != null) goto L9;
        return null;
    L9:
        throw new IllegalStateException("Text input service wrapper not set up! Did you use ComposeTestRule?".toString());
    L5:
        r9 = null;
        goto L6
    }

    @Override // g1.j1
    public q1.a0 getTextInputService() {
        return this.f872n0;
    }

    @Override // g1.j1
    public e2 getTextToolbar() {
        return this.f884v0;
    }

    public View getView() {
        return this;
    }

    @Override // g1.j1
    public h2 getViewConfiguration() {
        return this.V;
    }

    public final r getViewTreeOwners() {
        return (r) getValue();
    }

    @Override // g1.j1
    public p2 getWindowInfo() {
        return this.f887x;
    }

    @Override // androidx.lifecycle.f
    public final void h(androidx.lifecycle.v r8) {
    }

    @Override // androidx.lifecycle.f
    public final void i(androidx.lifecycle.v r8) {
    }

    @Override // androidx.lifecycle.f
    public final void j(androidx.lifecycle.v r8) {
    }

    public final int l(MotionEvent r13) {
        float[] r8 = this.f860b0;
        removeCallbacks(this.A0);
        this.f862d0 = AnimationUtils.currentAnimationTimeMillis();     // Catch: Throwable -> L50
        a(this, r8);     // Catch: Throwable -> L50
        j1.p(r8, this.f861c0);     // Catch: Throwable -> L50
        long r9 = s0.z.d(r8, s7.z.f(r13.getX(), r13.getY()));     // Catch: Throwable -> L50
        this.f864f0 = s7.z.f(r13.getRawX() - r0.c.c(r9), r13.getRawY() - r0.c.d(r9));     // Catch: Throwable -> L50
        boolean r10 = true;
        this.f863e0 = true;     // Catch: Throwable -> L50
        s(false);     // Catch: Throwable -> L50
        Trace.beginSection("AndroidOwner:onTouch");     // Catch: Throwable -> L50
        int r11 = r13.getActionMasked();     // Catch: Throwable -> L10
        MotionEvent r12 = this.f886w0;     // Catch: Throwable -> L10
        if (r12 != null) goto L7;
    L9:
        boolean r14 = false;
    L12:
        if (r12 == null) goto L32;
        if (r12.getSource() != r13.getSource()) goto L18;
        if (r12.getToolType(0) == r13.getToolType(0)) goto L32;
    L18:
        if (r12.getButtonState() != 0) goto L30;
        int r15 = r12.getActionMasked();     // Catch: Throwable -> L10
        if (r15 == 0) goto L30;
        if (r15 == 2) goto L30;
        if (r15 == 6) goto L30;
        if (r12.getActionMasked() == 10) goto L32;
        if (r14 == false) goto L32;
        F(r12, 10, r12.getEventTime(), true);     // Catch: Throwable -> L10
    L30:
        e();     // Catch: Throwable -> L10
    L32:
        if (r13.getToolType(0) == 3) goto L35;
        r10 = false;
    L35:
        if (r14 == true) goto L43;
        if (r10 == false) goto L43;
        if (r11 == 3) goto L43;
        if (r11 == 9) goto L43;
        if (p(r13) == false) goto L43;
        F(r13, 9, r13.getEventTime(), true);     // Catch: Throwable -> L10
    L43:
        if (r12 == null) goto L45;
        r12.recycle();     // Catch: Throwable -> L10
    L45:
        this.f886w0 = MotionEvent.obtainNoHistory(r13);     // Catch: Throwable -> L10
        int r16 = E(r13);     // Catch: Throwable -> L10
        Trace.endSection();     // Catch: Throwable -> L50
        if (Build.VERSION.SDK_INT < 24) goto L52;
        k0.f1025a.a(this, null);     // Catch: Throwable -> L50
    L52:
        this.f863e0 = false;
        return r16;
    L7:
        if (r12.getToolType(0) != 3) goto L9;
        r14 = true;
    L10:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L50
        throw th;     // Catch: Throwable -> L50
    L50:
        th = move-exception;
        this.f863e0 = false;
        throw th;
    }

    public final void n(g1.i0 r8) {
        int r9 = 0;
        n(r8, false);
        d0.h r10 = r8.m();
        int r11 = r10.f3809u;
        if (r11 <= 0) goto L7;
        Object[] r12 = r10.f3807s;
    L5:
        n((g1.i0) r12[r9]);
        r9 = r9 + 1;
        if (r9 < r11) goto L5;
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        n(getRoot());
        m(getRoot());
        l0.z r8 = getSnapshotObserver().f4544a;
        s.t r9 = r8.f6249d;
        v4.d.m(r9, "observer");
        g4.b r10 = l0.o.f6210a;
        l0.o.f(l0.n.f6208u);
        Object r11 = l0.o.f6211b;
        monitor-enter(r11);
        l0.o.f6215f.add(r9);     // Catch: Throwable -> L40
        monitor-exit(r11);
        r8.f6252g = new l0.h(r9, 0);
        if (a() == false) goto L11;
        o0.a r12 = this.K;
        if (r12 == null) goto L11;
        o0.g.f6819a.a(r12);
    L11:
        androidx.lifecycle.v r13 = (androidx.lifecycle.v) q7.i.z(q7.i.A(q7.j.y(this, androidx.lifecycle.n0.f1570u), androidx.lifecycle.n0.f1571v));
        t3.e r14 = (t3.e) q7.i.z(q7.i.A(q7.j.y(this, t3.f.f8796t), t3.f.f8797u));
        r r15 = getViewTreeOwners();
        if (r15 == null) goto L18;
        if (r13 == null) goto L30;
        if (r14 == null) goto L30;
        androidx.lifecycle.v r16 = r15.f1068a;
        if (r13 != r16) goto L18;
        if (r14 != r16) goto L18;
    L30:
        y0.c r17 = this.f880t0;
        if (isInTouchMode() == false) goto L33;
        int r18 = 1;
    L34:
        r17.getClass();
        y0.a r19 = new y0.a(r18);
        r17.f10695a.a(r19);
        r r20 = getViewTreeOwners();
        v4.d.j(r20);
        r20.f1068a.getLifecycle().a(this);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f868j0);
        getViewTreeObserver().addOnScrollChangedListener(this.f869k0);
        getViewTreeObserver().addOnTouchModeChangeListener(this.f870l0);
        return;
    L33:
        r18 = 2;
    L18:
        if (r13 == null) goto L39;
        if (r14 == null) goto L37;
        if (r15 == null) goto L26;
        androidx.lifecycle.v r21 = r15.f1068a;
        if (r21 == null) goto L26;
        androidx.lifecycle.p r22 = r21.getLifecycle();
        if (r22 == null) goto L26;
        r22.b(this);
    L26:
        r13.getLifecycle().a(this);
        r r23 = new r(r13, r14);
        setViewTreeOwners(r23);
        i7.c r24 = this.f867i0;
        if (r24 == null) goto L29;
        r24.invoke(r23);
    L29:
        this.f867i0 = null;
        goto L30
    L37:
        throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
    L39:
        throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
    L40:
        th = move-exception;
        throw th;
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        q1.l r8 = null;
        q1.p r9 = (q1.p) getPlatformTextInputPluginRegistry().f7408b.get(null);
        if (r9 == null) goto L5;
        r8 = r9.f7404a;
    L5:
        if (r8 == null) goto L7;
        return true;
    L7:
        return false;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration r8) {
        v4.d.m(r8, "newConfig");
        super.onConfigurationChanged(r8);
        Context r9 = getContext();
        v4.d.l(r9, "context");
        this.f883v = s4.h.a(r9);
        int r10 = Build.VERSION.SDK_INT;
        int r11 = 0;
        if (r10 < 31) goto L5;
        int r12 = n.a(r8);
    L7:
        if (r12 == this.f875q0) goto L11;
        if (r10 < 31) goto L10;
        r11 = n.a(r8);
    L10:
        this.f875q0 = r11;
        Context r13 = getContext();
        v4.d.l(r13, "context");
        setFontFamilyResolver(a6.b.l(r13));
    L11:
        invoke(r8);
        return;
    L5:
        r12 = 0;
        goto L7
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo r17) {
        v4.d.m(r17, "outAttrs");
        q1.p r8 = (q1.p) getPlatformTextInputPluginRegistry().f7408b.get(null);
        if (r8 == null) goto L5;
        q1.l r9 = r8.f7404a;
    L6:
        if (r9 == null) goto L98;
        q1.c0 r10 = ((q1.a) r9).f7375b;
        r10.getClass();
        q1.i r11 = r10.f7384e;
        v4.d.m(r11, "imeOptions");
        q1.y r12 = r10.f7383d;
        v4.d.m(r12, "textFieldValue");
        int r13 = r11.f7399e;
        boolean r14 = q1.h.a(r13, 1);
        boolean r15 = false;
        boolean r16 = r11.f7395a;
        if (r14 == false) goto L13;
        if (r16 == false) goto L11;
    L10:
        int r18 = 6;
    L33:
        r17.imeOptions = r18;
        int r19 = r11.f7398d;
        if (s4.h.x(r19, 1) == false) goto L37;
        r17.inputType = 1;
    L61:
        if (r16 == true) goto L68;
        int r20 = r17.inputType;
        if ((r20 & 1) != 1) goto L68;
        r17.inputType = r20 | 131072;
        if (q1.h.a(r13, 1) == false) goto L68;
        r17.imeOptions |= 1073741824;
    L68:
        if ((r17.inputType & 1) != 1) goto L70;
        r15 = true;
    L70:
        boolean r21 = r11.f7397c;
        if (r15 == false) goto L84;
        int r22 = r11.f7396b;
        if (q4.a.N(r22, 1) == false) goto L77;
        int r23 = r17.inputType | 4096;
    L75:
        r17.inputType = r23;
    L82:
        if (r21 == false) goto L84;
        r17.inputType |= 32768;
        goto L84
    L77:
        if (q4.a.N(r22, 2) == false) goto L80;
        r23 = r17.inputType | 8192;
        goto L75
    L80:
        if (q4.a.N(r22, 3) == false) goto L82;
        r23 = r17.inputType | 16384;
    L84:
        int r24 = k1.y.f5890c;
        long r25 = r12.f7427b;
        r17.initialSelStart = (int) (r25 >> 32);
        r17.initialSelEnd = (int) (r25 & 4294967295L);
        u2.c.a(r17, r12.f7426a.f5765s);
        r17.imeOptions |= 33554432;
        if (androidx.emoji2.text.l.c() == false) goto L93;
        androidx.emoji2.text.l r26 = androidx.emoji2.text.l.a();
        if (r26.b() != 1) goto L93;
        if (r17.extras != null) goto L92;
        r17.extras = new Bundle();
    L92:
        r26.f1236e.C(r17);
    L93:
        q1.s r27 = new q1.s(r12, new q1.b0(r10), r21);
        r10.f7385f.add(new WeakReference(r27));
        return r27;
    L37:
        if (s4.h.x(r19, 2) == false) goto L40;
        r17.inputType = 1;
        r17.imeOptions |= Integer.MIN_VALUE;
        goto L61
    L40:
        if (s4.h.x(r19, 3) == false) goto L43;
        r17.inputType = 2;
        goto L61
    L43:
        if (s4.h.x(r19, 4) == false) goto L46;
        r17.inputType = 3;
        goto L61
    L46:
        if (s4.h.x(r19, 5) == false) goto L50;
        int r28 = 17;
    L48:
        r17.inputType = r28;
        goto L61
    L50:
        if (s4.h.x(r19, 6) == false) goto L53;
        r28 = 33;
        goto L48
    L53:
        if (s4.h.x(r19, 7) == false) goto L56;
        r28 = 129;
        goto L48
    L56:
        if (s4.h.x(r19, 8) == false) goto L59;
        r28 = 18;
        goto L48
    L59:
        if (s4.h.x(r19, 9) == false) goto L95;
        r28 = 8194;
        goto L48
    L95:
        throw new IllegalStateException("Invalid Keyboard Type".toString());
    L11:
        r18 = 0;
        goto L33
    L13:
        if (q1.h.a(r13, 0) == false) goto L16;
        r18 = 1;
        goto L33
    L16:
        if (q1.h.a(r13, 2) == false) goto L19;
        r18 = 2;
        goto L33
    L19:
        if (q1.h.a(r13, 6) == false) goto L22;
        r18 = 5;
        goto L33
    L22:
        if (q1.h.a(r13, 5) == false) goto L25;
        r18 = 7;
        goto L33
    L25:
        if (q1.h.a(r13, 3) == false) goto L28;
        r18 = 3;
        goto L33
    L28:
        if (q1.h.a(r13, 4) == false) goto L31;
        r18 = 4;
        goto L33
    L31:
        if (q1.h.a(r13, 7) == true) goto L10;
        throw new IllegalStateException("invalid ImeAction".toString());
    L98:
        return null;
    L5:
        r9 = null;
        goto L6
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g1.l1 r8 = getSnapshotObserver();
        l0.h r9 = r8.f4544a.f6252g;
        if (r9 == null) goto L5;
        r9.a();
    L5:
        l0.z r10 = r8.f4544a;
        d0.h r11 = r10.f6251f;
        monitor-enter(r11);
        d0.h r12 = r10.f6251f;     // Catch: Throwable -> L14
        int r13 = r12.f3809u;     // Catch: Throwable -> L14
        if (r13 <= 0) goto L16;
        Object[] r14 = r12.f3807s;     // Catch: Throwable -> L14
        int r15 = 0;
    L10:
        l0.y r16 = (l0.y) r14[r15];     // Catch: Throwable -> L14
        r16.f6238e.b();     // Catch: Throwable -> L14
        d0.b r17 = r16.f6239f;     // Catch: Throwable -> L14
        r17.f3792a = 0;     // Catch: Throwable -> L14
        z6.k.H((Object[]) r17.f3793b);     // Catch: Throwable -> L14
        z6.k.H((Object[]) r17.f3794c);     // Catch: Throwable -> L14
        r16.f6244k.b();     // Catch: Throwable -> L14
        r16.f6245l.clear();     // Catch: Throwable -> L14
        r15 = r15 + 1;
        if (r15 < r13) goto L10;
    L16:
        monitor-exit(r11);
        r r18 = getViewTreeOwners();
        if (r18 == null) goto L25;
        androidx.lifecycle.v r19 = r18.f1068a;
        if (r19 == null) goto L25;
        androidx.lifecycle.p r20 = r19.getLifecycle();
        if (r20 == null) goto L25;
        r20.b(this);
    L25:
        if (a() == false) goto L29;
        o0.a r21 = this.K;
        if (r21 == null) goto L29;
        o0.g.f6819a.b(r21);
    L29:
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f868j0);
        getViewTreeObserver().removeOnScrollChangedListener(this.f869k0);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.f870l0);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // android.view.View
    public final void onDraw(Canvas r8) {
        v4.d.m(r8, "canvas");
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean r8, int r9, Rect r10) {
        super.onFocusChanged(r8, r9, r10);
        Log.d("Compose Focus", "Owner FocusChanged(" + r8 + ')');
        if (r8 == false) goto L7;
        q0.q r11 = ((q0.g) getFocusOwner()).f7350a;
        if (r11.C != q0.p.f7371v) goto L9;
        r11.C = q0.p.f7368s;
        return;
    L9:
        return;
    L7:
        androidx.compose.ui.focus.a.d(((q0.g) getFocusOwner()).f7350a, true, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r8, int r9, int r10, int r11, int r12) {
        r.j0 r13 = this.D0;
        f(r13);
        this.S = null;
        G();
        if (this.Q == null) goto L6;
        getAndroidViewsHandler$ui_release().layout(0, 0, r11 - r9, r12 - r10);
        return;
    }

    @Override // android.view.View
    public final void onMeasure(int r8, int r9) {
        g1.t0 r10 = this.U;
        Trace.beginSection("AndroidOwner:onMeasure");
    L6:
        th = move-exception;
        Trace.endSection();
        throw th;
    L4:
        if (isAttachedToWindow() == true) goto L8;
        n(getRoot());     // Catch: Throwable -> L6
    L8:
        y6.e r11 = g(r8);     // Catch: Throwable -> L6
        int r12 = ((Number) r11.f10885s).intValue();     // Catch: Throwable -> L6
        int r13 = ((Number) r11.f10886t).intValue();     // Catch: Throwable -> L6
        y6.e r14 = g(r9);     // Catch: Throwable -> L6
        long r15 = a6.b.a(r12, r13, ((Number) r14.f10885s).intValue(), ((Number) r14.f10886t).intValue());     // Catch: Throwable -> L6
        w1.a r16 = this.S;     // Catch: Throwable -> L6
        if (r16 != null) goto L12;
        this.S = new w1.a(r15);     // Catch: Throwable -> L6
        this.T = false;     // Catch: Throwable -> L6
    L14:
        r10.o(r15);     // Catch: Throwable -> L6
        r10.g();     // Catch: Throwable -> L6
        setMeasuredDimension(getRoot().Q.f4573k.f4108s, getRoot().Q.f4573k.f4109t);     // Catch: Throwable -> L6
        if (this.Q == null) goto L17;
        getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().Q.f4573k.f4108s, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().Q.f4573k.f4109t, 1073741824));     // Catch: Throwable -> L6
    L17:
        Trace.endSection();
        return;
    L12:
        if (w1.a.b(r16.f9599a, r15) == true) goto L14;
        this.T = true;     // Catch: Throwable -> L6
        goto L14
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure r9, int r10) {
        if (a() == false) goto L15;
        if (r9 == null) goto L18;
        o0.a r11 = this.K;
        if (r11 == null) goto L19;
        o0.d r8 = o0.d.f6817a;
        o0.h r12 = r11.f6815b;
        int r13 = r8.a(r9, r12.f6820a.size());
        Iterator r14 = r12.f6820a.entrySet().iterator();
    L9:
        if (r14.hasNext() == false) goto L20;
        Map.Entry r15 = (Map.Entry) r14.next();
        int r16 = ((Number) r15.getKey()).intValue();
        a2.a.v(r15.getValue());
        ViewStructure r17 = r8.b(r9, r13);
        if (r17 != null) goto L13;
        r13 = r13 + 1;
        goto L9
    L13:
        o0.f r18 = o0.f.f6818a;
        AutofillId r19 = r18.a(r9);
        v4.d.j(r19);
        r18.g(r17, r19, r16);
        r8.d(r17, r16, r11.f6814a.getContext().getPackageName(), null, null);
        r18.h(r17, 1);
        throw null;
    L20:
        return;
    L19:
        return;
    L18:
        return;
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int r8) {
        if (this.f879t == false) goto L12;
        w1.i r9 = w1.i.f9613s;
        if (r8 != 0) goto L7;
    L10:
        setLayoutDirection(r9);
        q0.g r10 = (q0.g) getFocusOwner();
        r10.getClass();
        r10.f7353d = r9;
        return;
    L7:
        if (r8 != 1) goto L10;
        r9 = w1.i.f9614t;
        goto L10
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean r8) {
        a(Boolean.valueOf(r8));
        this.F0 = true;
        super.onWindowFocusChanged(r8);
        if (r8 == false) goto L8;
        boolean r9 = n1.a();
        if (getShowLayoutBounds() == r9) goto L9;
        setShowLayoutBounds(r9);
        m(getRoot());
        return;
    L9:
        return;
    }

    public final boolean p(MotionEvent r8) {
        float r9 = r8.getX();
        float r10 = r8.getY();
        if (0.0f <= r9) goto L5;
    L11:
        return false;
    L5:
        if (r9 > getWidth()) goto L11;
        if (0.0f > r10) goto L11;
        if (r10 > getHeight()) goto L11;
        return true;
    }

    public final boolean q(MotionEvent r8) {
        if (r8.getPointerCount() == 1) goto L5;
        return true;
    L5:
        MotionEvent r9 = this.f886w0;
        if (r9 != null) goto L8;
        return true;
    L8:
        if (r8.getRawX() == r9.getRawX()) goto L10;
        return true;
    L10:
        if (r8.getRawY() != r9.getRawY()) goto L15;
        return false;
    L15:
        return true;
    }

    public final long r(long r8) {
        z();
        long r9 = s0.z.d(this.f860b0, r8);
        float r10 = r0.c.c(r9);
        float r11 = r0.c.c(this.f864f0) + r10;
        float r12 = r0.c.d(r9);
        return s7.z.f(r11, r0.c.d(this.f864f0) + r12);
    }

    public final void s(boolean r8) {
        g1.t0 r9 = this.U;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        if (r8 == true) goto L16;
        r.j0 r10 = null;
    L9:
        if (r9.f(r10) == false) goto L11;
        requestLayout();     // Catch: Throwable -> L5
    L11:
        r9.a(false);     // Catch: Throwable -> L5
        Trace.endSection();
        return;
    L5:
        th = move-exception;
        Trace.endSection();
        throw th;
    L16:
        r10 = this.D0;     // Catch: Throwable -> L5
        goto L9
    }

    public final void setConfigurationChangeObserver(i7.c r8) {
        v4.d.m(r8, "<set-?>");
        this.J = r8;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long r8) {
        this.f862d0 = r8;
    }

    public final void setOnViewTreeOwnersAvailable(i7.c r8) {
        v4.d.m(r8, "callback");
        r r9 = getViewTreeOwners();
        if (r9 == null) goto L6;
        r8.invoke(r9);
    L6:
        if (isAttachedToWindow() == true) goto L9;
        this.f867i0 = r8;
        return;
    }

    @Override // g1.j1
    public void setShowLayoutBounds(boolean r8) {
        this.P = r8;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void t(g1.g1 r8, boolean r9) {
        v4.d.m(r8, "layer");
        ArrayList r10 = this.E;
        if (r9 == true) goto L10;
        if (this.G == true) goto L17;
        r10.remove(r8);
        ArrayList r11 = this.F;
        if (r11 == null) goto L18;
        r11.remove(r8);
        return;
    L18:
        return;
    L17:
        return;
    L10:
        if (this.G == true) goto L12;
        r10.add(r8);
        return;
    L12:
        ArrayList r12 = this.F;
        if (r12 != null) goto L15;
        r12 = new ArrayList();
        this.F = r12;
    L15:
        r12.add(r8);
    }

    public final void u() {
        if (this.L == false) goto L19;
        l0.z r8 = getSnapshotObserver().f4544a;
        r8.getClass();
        d0.h r9 = r8.f6251f;
        monitor-enter(r9);
        d0.h r10 = r8.f6251f;     // Catch: Throwable -> L13
        int r11 = r10.f3809u;     // Catch: Throwable -> L13
        if (r11 <= 0) goto L15;
        Object[] r12 = r10.f3807s;     // Catch: Throwable -> L13
        int r13 = 0;
    L9:
        ((l0.y) r12[r13]).d();     // Catch: Throwable -> L13
        r13 = r13 + 1;
        if (r13 < r11) goto L9;
    L15:
        monitor-exit(r9);
        this.L = false;
    L13:
        th = move-exception;
        throw th;
    L19:
        x0 r14 = this.Q;
        if (r14 == null) goto L23;
        e(r14);
    L23:
        if (k() == false) goto L31;
        int r15 = this.f891z0.f3809u;
        int r16 = 0;
    L25:
        if (r16 >= r15) goto L30;
        Object[] r17 = this.f891z0.f3807s;
        i7.a r18 = (i7.a) r17[r16];
        r17[r16] = null;
        if (r18 == null) goto L29;
        r18.invoke();
    L29:
        r16 = r16 + 1;
        goto L25
    L30:
        n(0, r15);
        goto L23
    }

    public final void v(g1.i0 r8) {
        v4.d.m(r8, "layoutNode");
        h0 r9 = this.C;
        r9.getClass();
        r9.f1008s = true;
        if (r9.s() == false) goto L7;
        r9.t(r8);
        return;
    }

    public final void w(g1.i0 r8, boolean r9, boolean r10) {
        v4.d.m(r8, "layoutNode");
        g1.t0 r11 = this.U;
        if (r9 == false) goto L8;
        if (r11.l(r8, r10) == false) goto L10;
    L6:
        C(r8);
        return;
    L10:
        return;
    L8:
        if (r11.n(r8, r10) == true) goto L6;
    }

    public final void x(g1.i0 r8, boolean r9, boolean r10) {
        v4.d.m(r8, "layoutNode");
        g1.t0 r11 = this.U;
        if (r9 == false) goto L8;
        if (r11.k(r8, r10) == false) goto L10;
    L6:
        C(null);
        return;
    L10:
        return;
    L8:
        if (r11.m(r8, r10) == true) goto L6;
    }

    public final void y() {
        h0 r8 = this.C;
        r8.f1008s = true;
        if (r8.s() == true) goto L5;
        return;
    L5:
        if (r8.C == true) goto L9;
        r8.C = true;
        r8.f999j.post(r8.D);
        return;
    }

    public final void z() {
        if (this.f863e0 == true) goto L13;
        long r8 = AnimationUtils.currentAnimationTimeMillis();
        if (r8 == this.f862d0) goto L14;
        this.f862d0 = r8;
        y0 r9 = this.E0;
        float[] r10 = this.f860b0;
        r9.a(this, r10);
        j1.p(r10, this.f861c0);
        ViewParent r11 = getParent();
        View r12 = this;
    L8:
        if ((r11 instanceof ViewGroup) == false) goto L10;
        r12 = (View) r11;
        r11 = ((ViewGroup) r12).getParent();
        goto L8
    L10:
        int[] r13 = this.f859a0;
        r12.getLocationOnScreen(r13);
        float r14 = r13[0];
        float r15 = r13[1];
        r12.getLocationInWindow(r13);
        this.f864f0 = s7.z.f(r14 - r13[0], r15 - r13[1]);
        return;
    L14:
        return;
    }

    @Override // g1.j1
    public l getAccessibilityManager() {
        return this.N;
    }

    @Override // g1.j1
    public /* bridge */ /* synthetic */ b1 getClipboardManager() {
        return getClipboardManager();
    }

    @Override // g1.j1
    public q1.q getPlatformTextInputPluginRegistry() {
        return this.f871m0;
    }
}
