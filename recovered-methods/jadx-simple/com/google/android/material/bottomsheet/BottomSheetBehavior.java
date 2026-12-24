package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.l0;
import androidx.recyclerview.widget.p0;
import c5.b;
import c5.d;
import com.nezukosamp.game.R;
import d.j0;
import f2.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import m5.l;
import r2.c;
import r2.h0;
import r2.i0;
import r2.k0;
import r2.n0;
import r2.p1;
import r2.r1;
import r2.y0;
import s2.i;
import s5.g;
import s5.k;
import w4.c6;
import z2.e;

/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends a {
    public final d A;
    public final ValueAnimator B;
    public final int C;
    public int D;
    public int E;
    public final float F;
    public int G;
    public final float H;
    public boolean I;
    public boolean J;
    public final boolean K;
    public int L;
    public e M;
    public boolean N;
    public int O;
    public boolean P;
    public final float Q;
    public int R;
    public int S;
    public int T;
    public WeakReference U;
    public WeakReference V;
    public final ArrayList W;
    public VelocityTracker X;
    public int Y;
    public int Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3277a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f3278a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3279b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public HashMap f3280b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f3281c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final SparseIntArray f3282c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3283d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final b f3284d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3287g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g f3289i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ColorStateList f3290j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f3291k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3292l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3293m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f3294n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f3295o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f3296p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f3297q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f3298r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f3299s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f3300t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f3301u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f3302v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f3303w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f3304x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final k f3305y;
    public boolean z;

    public BottomSheetBehavior() {
        this.f3277a = 0;
        this.f3279b = true;
        this.f3291k = -1;
        this.f3292l = -1;
        this.A = new d(this, 0);
        this.F = 0.5f;
        this.H = -1.0f;
        this.K = true;
        this.L = 4;
        this.Q = 0.1f;
        this.W = new ArrayList();
        this.f3282c0 = new SparseIntArray();
        this.f3284d0 = new b(this);
    }

    public static View u(View r8) {
        if (r8.getVisibility() == 0) goto L5;
        return null;
    L5:
        WeakHashMap r9 = y0.f7923a;
        if (n0.p(r8) == false) goto L9;
        return r8;
    L9:
        if ((r8 instanceof ViewGroup) == false) goto L16;
        ViewGroup r10 = (ViewGroup) r8;
        int r11 = r10.getChildCount();
        int r12 = 0;
    L11:
        if (r12 >= r11) goto L16;
        View r13 = u(r10.getChildAt(r12));
        if (r13 != null) goto L14;
        r12 = r12 + 1;
        goto L11
    L14:
        return r13;
    L16:
        return null;
    }

    public static int v(int r8, int r9, int r10, int r11) {
        int r12 = ViewGroup.getChildMeasureSpec(r8, r9, r11);
        if (r10 != (-1)) goto L5;
        return r12;
    L5:
        int r13 = View.MeasureSpec.getMode(r12);
        int r14 = View.MeasureSpec.getSize(r12);
        if (r13 == 1073741824) goto L13;
        if (r14 == 0) goto L11;
        r10 = Math.min(r14, r10);
    L11:
        return View.MeasureSpec.makeMeasureSpec(r10, Integer.MIN_VALUE);
    L13:
        return View.MeasureSpec.makeMeasureSpec(Math.min(r14, r10), 1073741824);
    }

    public final void A(int r8) {
        if (this.L != r8) goto L5;
        return;
    L5:
        this.L = r8;
        if (r8 == 4) goto L10;
        if (r8 == 3) goto L10;
        if (r8 == 6) goto L10;
        boolean r9 = this.I;
    L10:
        WeakReference r10 = this.U;
        if (r10 != null) goto L14;
        return;
    L14:
        if (((View) r10.get()) != null) goto L17;
        return;
    L17:
        if (r8 != 3) goto L19;
        F(true);
    L23:
        E(r8, true);
        ArrayList r11 = this.W;
        if (r11.size() > 0) goto L27;
        D();
        return;
    L27:
        a2.a.v(r11.get(0));
        throw null;
    L19:
        if (r8 == 6) goto L22;
        if (r8 == 5) goto L22;
        if (r8 != 4) goto L23;
    L22:
        F(false);
        goto L23
    }

    public final boolean B(View r8, float r9) {
        if (this.J == false) goto L6;
        return true;
    L6:
        if (r8.getTop() >= this.G) goto L9;
        return false;
    L9:
        if ((Math.abs(((r9 * this.Q) + r8.getTop()) - this.G) / s()) > 0.5f) goto L13;
        return false;
    L13:
        return true;
    }

    public final void C(View r8, int r9, boolean r10) {
        int r11 = x(r9);
        e r12 = this.M;
        if (r12 == null) goto L17;
        if (r10 == true) goto L6;
        int r13 = r8.getLeft();
        r12.f10987r = r8;
        r12.f10972c = -1;
        boolean r14 = r12.h(r13, r11, 0, 0);
        if (r14 == false) goto L11;
    L15:
        if (r14 == false) goto L17;
    L16:
        A(2);
        E(r9, true);
        a(r9);
        return;
    L11:
        if (r12.f10970a != 0) goto L15;
        if (r12.f10987r == null) goto L15;
        r12.f10987r = null;
        goto L15
    L6:
        if (r12.o(r8.getLeft(), r11) == true) goto L16;
    L17:
        A(r9);
    }

    public final void D() {
        WeakReference r8 = this.U;
        if (r8 == null) goto L70;
        View r9 = (View) r8.get();
        if (r9 == null) goto L81;
        y0.m(r9, 524288);
        y0.i(r9, 0);
        y0.m(r9, 262144);
        y0.i(r9, 0);
        y0.m(r9, 1048576);
        y0.i(r9, 0);
        SparseIntArray r10 = this.f3282c0;
        int r11 = r10.get(0, -1);
        if (r11 == (-1)) goto L10;
        y0.m(r9, r11);
        y0.i(r9, 0);
        r10.delete(0);
    L10:
        int r12 = 6;
        if (this.f3279b == true) goto L50;
        if (this.L == 6) goto L50;
        String r13 = r9.getResources().getString(R.string.bottomsheet_action_expand_halfway);
        p0 r14 = new p0();
        r14.f1840t = this;
        r14.f1839s = 6;
        ArrayList r15 = y0.e(r9);
        int r16 = 0;
    L16:
        if (r16 >= r15.size()) goto L21;
        if (TextUtils.equals(r13, ((AccessibilityNodeInfo.AccessibilityAction) ((i) r15.get(r16)).f8461a).getLabel()) == true) goto L19;
        r16 = r16 + 1;
        goto L16
    L19:
        int r17 = ((i) r15.get(r16)).a();
    L37:
        if (r17 == (-1)) goto L48;
        i r18 = new i(null, r17, r13, r14, null);
        View.AccessibilityDelegate r19 = y0.c(r9);
        if (r19 != null) goto L42;
        c r20 = null;
    L45:
        if (r20 != null) goto L47;
        r20 = new c();
    L47:
        y0.p(r9, r20);
        y0.m(r9, r18.a());
        y0.e(r9).add(r18);
        y0.i(r9, 0);
        goto L48
    L42:
        if ((r19 instanceof r2.a) == false) goto L44;
        r20 = ((r2.a) r19).f7813a;
        goto L45
    L44:
        r20 = new c(r19);
    L48:
        r10.put(0, r17);
        goto L50
    L21:
        int r21 = -1;
        int r22 = 0;
    L22:
        int[] r23 = y0.f7927e;
        if (r22 >= r23.length) goto L36;
        if (r21 != (-1)) goto L36;
        int r24 = r23[r22];
        int r110 = 0;
        boolean r111 = true;
    L27:
        if (r110 >= r15.size()) goto L33;
        if (((i) r15.get(r110)).a() == r24) goto L31;
        boolean r112 = true;
    L32:
        r111 = r111 & r112;
        r110 = r110 + 1;
        goto L27
    L31:
        r112 = false;
        goto L32
    L33:
        if (r111 == false) goto L35;
        r21 = r24;
    L35:
        r22 = r22 + 1;
    L36:
        r17 = r21;
    L50:
        if (this.I == true) goto L52;
    L54:
        int r25 = this.L;
        if (r25 == 3) goto L67;
        if (r25 == 4) goto L62;
        if (r25 != 6) goto L82;
        i r26 = i.f8455k;
        p0 r27 = new p0();
        r27.f1840t = this;
        r27.f1839s = 4;
        y0.n(r9, r26, r27);
        i r28 = i.f8454j;
        p0 r29 = new p0();
        r29.f1840t = this;
        r29.f1839s = 3;
    L60:
        y0.n(r9, r28, r29);
        return;
    L82:
        return;
    L62:
        if (this.f3279b == false) goto L64;
        r12 = 3;
    L64:
        r28 = i.f8454j;
        r29 = new p0();
    L65:
        r29.f1840t = this;
        r29.f1839s = r12;
        goto L60
    L67:
        if (this.f3279b == false) goto L69;
        r12 = 4;
    L69:
        r28 = i.f8455k;
        r29 = new p0();
        goto L65
    L52:
        if (this.L == 5) goto L54;
        i r30 = i.f8456l;
        p0 r31 = new p0();
        r31.f1840t = this;
        r31.f1839s = 5;
        y0.n(r9, r30, r31);
        goto L54
    L81:
        return;
    }

    public final void E(int r8, boolean r9) {
        if (r8 != 2) goto L6;
        return;
    L6:
        if (this.L == 3) goto L8;
    L12:
        boolean r10 = false;
    L14:
        if (this.z != r10) goto L16;
        return;
    L16:
        if (this.f3289i == null) goto L43;
        this.z = r10;
        float r11 = 0.0f;
        if (r9 == false) goto L29;
        ValueAnimator r12 = this.B;
        if (r12 == null) goto L29;
        if (r12.isRunning() == false) goto L25;
        this.B.reverse();
        return;
    L25:
        if (r10 == true) goto L28;
        r11 = 1.0f;
    L28:
        this.B.setFloatValues(new float[]{1.0f - r11, r11});
        this.B.start();
        return;
    L29:
        ValueAnimator r13 = this.B;
        if (r13 != null) goto L32;
    L34:
        g r14 = this.f3289i;
        if (this.z == true) goto L38;
        r11 = 1.0f;
    L38:
        r14.n(r11);
        return;
    L32:
        if (r13.isRunning() == false) goto L34;
        this.B.cancel();
        goto L34
    L43:
        return;
    L8:
        if (this.f3304x == false) goto L10;
    L11:
        r10 = true;
        goto L14
    L10:
        if (w() != 0) goto L12;
        goto L11
    }

    public final void F(boolean r8) {
        WeakReference r9 = this.U;
        if (r9 != null) goto L5;
        return;
    L5:
        ViewParent r10 = ((View) r9.get()).getParent();
        if ((r10 instanceof CoordinatorLayout) == true) goto L8;
        return;
    L8:
        CoordinatorLayout r11 = (CoordinatorLayout) r10;
        int r12 = r11.getChildCount();
        if (r8 == true) goto L11;
    L14:
        int r13 = 0;
    L15:
        if (r13 >= r12) goto L22;
        View r14 = r11.getChildAt(r13);
        if (r14 == this.U.get()) goto L21;
        if (r8 == false) goto L21;
        this.f3280b0.put(r14, Integer.valueOf(r14.getImportantForAccessibility()));
    L21:
        r13 = r13 + 1;
        goto L15
    L22:
        if (r8 == true) goto L29;
        this.f3280b0 = null;
        return;
    L29:
        return;
    L11:
        if (this.f3280b0 != null) goto L13;
        this.f3280b0 = new HashMap(r12);
        goto L14
    }

    public final void G() {
        if (this.U == null) goto L10;
        r();
        if (this.L != 4) goto L11;
        View r8 = (View) this.U.get();
        if (r8 == null) goto L12;
        r8.requestLayout();
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // f2.a
    public final void c(f2.d r8) {
        this.U = null;
        this.M = null;
    }

    @Override // f2.a
    public final void e() {
        this.U = null;
        this.M = null;
    }

    @Override // f2.a
    public final boolean f(CoordinatorLayout r10, View r11, MotionEvent r12) {
        if (r11.isShown() == true) goto L5;
    L66:
        this.N = true;
        return false;
    L5:
        if (this.K == false) goto L66;
        int r8 = r12.getActionMasked();
        View r9 = null;
        if (r8 != 0) goto L13;
        this.Y = -1;
        VelocityTracker r13 = this.X;
        if (r13 == null) goto L13;
        r13.recycle();
        this.X = null;
    L13:
        if (this.X != null) goto L15;
        this.X = VelocityTracker.obtain();
    L15:
        this.X.addMovement(r12);
        if (r8 == 0) goto L25;
        if (r8 != 1) goto L19;
    L21:
        this.f3278a0 = false;
        this.Y = -1;
        if (this.N == false) goto L43;
        this.N = false;
        return false;
    L43:
        if (this.N == true) goto L49;
        e r14 = this.M;
        if (r14 == null) goto L49;
        if (r14.p(r12) == false) goto L49;
        return true;
    L49:
        WeakReference r15 = this.V;
        if (r15 == null) goto L52;
        r9 = (View) r15.get();
    L52:
        if (r8 != 2) goto L68;
        if (r9 != null) goto L55;
        return false;
    L55:
        if (this.N == false) goto L57;
        return false;
    L57:
        if (this.L != 1) goto L59;
        return false;
    L59:
        if (r10.o(r9, (int) r12.getX(), (int) r12.getY()) == false) goto L61;
        return false;
    L61:
        if (this.M != null) goto L63;
        return false;
    L63:
        if (Math.abs(this.Z - r12.getY()) <= this.M.f10971b) goto L74;
        return true;
    L74:
        return false;
    L68:
        return false;
    L19:
        if (r8 == 3) goto L21;
    L25:
        int r16 = (int) r12.getX();
        this.Z = (int) r12.getY();
        if (this.L == 2) goto L36;
        WeakReference r17 = this.V;
        if (r17 == null) goto L30;
        View r18 = (View) r17.get();
    L31:
        if (r18 == null) goto L36;
        if (r10.o(r18, r16, this.Z) == false) goto L36;
        this.Y = r12.getPointerId(r12.getActionIndex());
        this.f3278a0 = true;
        goto L36
    L30:
        r18 = null;
    L36:
        if (this.Y == (-1)) goto L38;
    L40:
        boolean r19 = false;
    L41:
        this.N = r19;
        goto L43
    L38:
        if (r10.o(r11, r16, this.Z) == true) goto L40;
        r19 = true;
        goto L41
    }

    @Override // f2.a
    public final boolean g(CoordinatorLayout r11, View r12, int r13) {
        WeakHashMap r8 = y0.f7923a;
        if (h0.b(r11) == true) goto L5;
    L7:
        int r9 = 3;
        if (this.U != null) goto L54;
        this.f3287g = r11.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
        int r10 = Build.VERSION.SDK_INT;
        if (r10 >= 29) goto L12;
    L16:
        boolean r14 = false;
    L18:
        if (this.f3295o == false) goto L20;
    L31:
        j0 r15 = new j0(this, r14, r9);
        int r16 = i0.f(r12);
        int r17 = r12.getPaddingTop();
        int r18 = i0.e(r12);
        int r19 = r12.getPaddingBottom();
        l0 r20 = new l0();
        r20.f1802a = r16;
        r20.f1803b = r17;
        r20.f1804c = r18;
        r20.f1805d = r19;
        n0.u(r12, new g4.b(r15, 14, r20));
        if (k0.b(r12) == false) goto L34;
        r2.l0.c(r12);
    L35:
        c5.e r21 = new c5.e(r12);
        if (r10 < 30) goto L38;
        com.nvidia.devtech.a.n(r12, new r1(r21));
    L41:
        this.U = new WeakReference(r12);
        g r22 = this.f3289i;
        if (r22 == null) goto L47;
        h0.q(r12, r22);
        g r23 = this.f3289i;
        float r24 = this.H;
        if (r24 != (-1.0f)) goto L46;
        r24 = n0.i(r12);
    L46:
        r23.l(r24);
    L50:
        D();
        if (h0.c(r12) != 0) goto L54;
        h0.s(r12, 1);
        goto L54
    L47:
        ColorStateList r25 = this.f3290j;
        if (r25 == null) goto L50;
        y0.r(r12, r25);
        goto L50
    L38:
        Object r26 = r12.getTag(R.id.tag_on_apply_window_listener);
        View.OnApplyWindowInsetsListener r27 = new p1(r12, r21);
        r12.setTag(R.id.tag_window_insets_animation_callback, r27);
        if (r26 != null) goto L41;
        r12.setOnApplyWindowInsetsListener(r27);
        goto L41
    L34:
        r12.addOnAttachStateChangeListener(new l());
        goto L35
    L20:
        if (this.f3296p == true) goto L31;
        if (this.f3297q == true) goto L31;
        if (this.f3299s == true) goto L31;
        if (this.f3300t == true) goto L31;
        if (this.f3301u == true) goto L31;
        if (r14 == true) goto L31;
    L12:
        if (this.f3294n == true) goto L16;
        if (this.f3286f == true) goto L16;
        r14 = true;
    L54:
        if (this.M != null) goto L56;
        this.M = new e(r11.getContext(), r11, this.f3284d0);
    L56:
        int r28 = r12.getTop();
        r11.q(r12, r13);
        this.S = r11.getWidth();
        this.T = r11.getHeight();
        int r110 = r12.getHeight();
        this.R = r110;
        int r111 = this.T;
        int r112 = r111 - r110;
        int r29 = this.f3303w;
        if (r112 < r29) goto L59;
    L62:
        this.D = Math.max(0, r111 - this.R);
        this.E = (int) ((1.0f - this.F) * this.T);
        r();
        int r113 = this.L;
        if (r113 != 3) goto L67;
        int r114 = w();
    L65:
        y0.k(r12, r114);
    L81:
        E(this.L, false);
        this.V = new WeakReference(u(r12));
        ArrayList r115 = this.W;
        if (r115.size() > 0) goto L84;
        return true;
    L84:
        a2.a.v(r115.get(0));
        throw null;
    L67:
        if (r113 != 6) goto L70;
        r114 = this.E;
        goto L65
    L70:
        if (this.I == false) goto L75;
        if (r113 != 5) goto L75;
        r114 = this.T;
    L75:
        if (r113 != 4) goto L77;
        r114 = this.G;
        goto L65
    L77:
        if (r113 != 1) goto L79;
    L80:
        y0.k(r12, r28 - r12.getTop());
        goto L81
    L79:
        if (r113 != 2) goto L81;
    L59:
        if (this.f3298r == false) goto L61;
        this.R = r111;
        goto L62
    L61:
        this.R = r111 - r29;
        goto L62
    L5:
        if (h0.b(r12) == true) goto L7;
        r12.setFitsSystemWindows(true);
        goto L7
    }

    @Override // f2.a
    public final boolean h(CoordinatorLayout r8, View r9, int r10, int r11, int r12) {
        ViewGroup.MarginLayoutParams r13 = (ViewGroup.MarginLayoutParams) r9.getLayoutParams();
        int r14 = r8.getPaddingLeft();
        int r15 = v(r10, (((r8.getPaddingRight() + r14) + r13.leftMargin) + r13.rightMargin) + r11, this.f3291k, r13.width);
        int r16 = r8.getPaddingTop();
        r9.measure(r15, v(r12, ((r8.getPaddingBottom() + r16) + r13.topMargin) + r13.bottomMargin, this.f3292l, r13.height));
        return true;
    }

    @Override // f2.a
    public final boolean i(View r8) {
        WeakReference r9 = this.V;
        if (r9 != null) goto L5;
        return false;
    L5:
        if (r8 == r9.get()) goto L7;
        return false;
    L7:
        if (this.L == 3) goto L13;
        return true;
    L13:
        return false;
    }

    @Override // f2.a
    public final void j(View r8, View r9, int r10, int[] r11, int r12) {
        if (r12 != 1) goto L5;
        return;
    L5:
        WeakReference r13 = this.V;
        if (r13 == null) goto L8;
        View r14 = (View) r13.get();
    L9:
        if (r9 == r14) goto L11;
        return;
    L11:
        int r15 = r8.getTop();
        int r16 = r15 - r10;
        if (r10 > 0) goto L14;
        if (r10 < 0) goto L22;
    L33:
        t(r8.getTop());
        this.O = r10;
        this.P = true;
        return;
    L22:
        if (r9.canScrollVertically(-1) == true) goto L33;
        int r17 = this.G;
        if (r16 <= r17) goto L30;
        if (this.I == true) goto L30;
        int r18 = r15 - r17;
        r11[1] = r18;
        y0.k(r8, -r18);
        A(4);
    L30:
        if (this.K == true) goto L32;
        return;
    L32:
        r11[1] = r10;
        y0.k(r8, -r10);
        A(1);
        goto L33
    L14:
        if (r16 >= w()) goto L17;
        int r19 = r15 - w();
        r11[1] = r19;
        y0.k(r8, -r19);
        A(3);
        goto L33
    L17:
        if (this.K == true) goto L19;
        return;
    L19:
        r11[1] = r10;
        y0.k(r8, -r10);
        A(1);
        goto L33
    L8:
        r14 = null;
        goto L9
    }

    @Override // f2.a
    public final void k(CoordinatorLayout r8, View r9, int r10, int r11, int r12, int[] r13) {
    }

    @Override // f2.a
    public final void m(View r8, Parcelable r9) {
        c5.c r10 = (c5.c) r9;
        int r11 = this.f3277a;
        if (r11 != 0) goto L6;
    L22:
        int r12 = r10.f2716u;
        if (r12 == 1) goto L27;
        if (r12 == 2) goto L27;
        this.L = r12;
        return;
    L27:
        this.L = 4;
        return;
    L6:
        if (r11 != (-1)) goto L8;
    L9:
        this.f3285e = r10.f2717v;
    L10:
        if (r11 != (-1)) goto L12;
    L13:
        this.f3279b = r10.f2718w;
    L14:
        if (r11 != (-1)) goto L16;
    L17:
        this.I = r10.f2719x;
    L18:
        if (r11 != (-1)) goto L20;
    L21:
        this.J = r10.f2720y;
        goto L22
    L20:
        if ((r11 & 8) != 8) goto L22;
    L16:
        if ((r11 & 4) != 4) goto L18;
    L12:
        if ((r11 & 2) != 2) goto L14;
    L8:
        if ((r11 & 1) != 1) goto L10;
        goto L9
    }

    @Override // f2.a
    public final Parcelable n(View r8) {
        return new c5.c(View.BaseSavedState.EMPTY_STATE, this);
    }

    @Override // f2.a
    public final boolean o(View r8, int r9, int r10) {
        this.O = 0;
        this.P = false;
        if ((r9 & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // f2.a
    public final void p(View r8, View r9, int r10) {
        int r11 = 3;
        if (r8.getTop() != w()) goto L6;
        A(3);
        return;
    L6:
        WeakReference r12 = this.V;
        if (r12 != null) goto L9;
        return;
    L9:
        if (r9 == r12.get()) goto L11;
        return;
    L11:
        if (this.P == true) goto L14;
        return;
    L14:
        if (this.O <= 0) goto L22;
        if (this.f3279b == false) goto L19;
    L51:
        C(r8, r11, false);
        this.P = false;
        return;
    L19:
        if (r8.getTop() <= this.E) goto L51;
    L50:
        r11 = 6;
        goto L51
    L22:
        if (this.I == false) goto L31;
        VelocityTracker r13 = this.X;
        if (r13 != null) goto L26;
        float r14 = 0.0f;
    L28:
        if (B(r8, r14) == false) goto L31;
        r11 = 5;
        goto L51
    L26:
        r13.computeCurrentVelocity(1000, this.f3281c);
        r14 = this.X.getYVelocity(this.Y);
    L31:
        if (this.O != 0) goto L46;
        int r15 = r8.getTop();
        if (this.f3279b == true) goto L35;
        int r16 = this.E;
        if (r15 >= r16) goto L43;
        if (r15 >= Math.abs(r15 - this.G)) goto L50;
    L43:
        if (Math.abs(r15 - r16) < Math.abs(r15 - this.G)) goto L50;
    L47:
        r11 = 4;
        goto L51
    L35:
        if (Math.abs(r15 - this.D) >= Math.abs(r15 - this.G)) goto L47;
    L46:
        if (this.f3279b == true) goto L47;
        int r17 = r8.getTop();
        if (Math.abs(r17 - this.E) >= Math.abs(r17 - this.G)) goto L47;
        goto L47
    }

    @Override // f2.a
    public final boolean q(View r8, MotionEvent r9) {
        if (r8.isShown() == true) goto L6;
        return false;
    L6:
        int r10 = r9.getActionMasked();
        int r11 = this.L;
        if (r11 != 1) goto L10;
        if (r10 != 0) goto L10;
        return true;
    L10:
        e r12 = this.M;
        if (r12 != null) goto L13;
    L16:
        if (r10 != 0) goto L21;
        this.Y = -1;
        VelocityTracker r13 = this.X;
        if (r13 == null) goto L21;
        r13.recycle();
        this.X = null;
    L21:
        if (this.X != null) goto L23;
        this.X = VelocityTracker.obtain();
    L23:
        this.X.addMovement(r9);
        if (this.M == null) goto L37;
        if (this.K == true) goto L30;
        if (this.L != 1) goto L37;
    L30:
        if (r10 != 2) goto L37;
        if (this.N == true) goto L37;
        float r14 = Math.abs(this.Z - r9.getY());
        e r15 = this.M;
        if (r14 <= r15.f10971b) goto L37;
        r15.b(r8, r9.getPointerId(r9.getActionIndex()));
    L37:
        return !this.N;
    L13:
        if (this.K == true) goto L15;
        if (r11 != 1) goto L16;
    L15:
        r12.j(r9);
        goto L16
    }

    public final void r() {
        int r8 = s();
        if (this.f3279b == false) goto L5;
        this.G = Math.max(this.T - r8, this.D);
        return;
    L5:
        this.G = this.T - r8;
    }

    public final int s() {
        if (this.f3286f == false) goto L7;
        return Math.min(Math.max(this.f3287g, this.T - ((this.S * 9) / 16)), this.R) + this.f3302v;
    L7:
        if (this.f3294n == true) goto L15;
        if (this.f3295o == true) goto L15;
        int r8 = this.f3293m;
        if (r8 <= 0) goto L15;
        return Math.max(this.f3285e, r8 + this.f3288h);
    L15:
        return this.f3285e + this.f3302v;
    }

    public final void t(int r8) {
        if (((View) this.U.get()) == null) goto L17;
        ArrayList r9 = this.W;
        if (r9.isEmpty() == true) goto L18;
        int r10 = this.G;
        if (r8 > r10) goto L13;
        if (r10 == w()) goto L13;
        w();
    L13:
        if (r9.size() <= 0) goto L19;
        a2.a.v(r9.get(0));
        throw null;
    L19:
        return;
    L18:
        return;
    }

    public final int w() {
        if (this.f3279b == true) goto L11;
        int r8 = this.C;
        if (this.f3298r == false) goto L8;
        int r9 = 0;
    L10:
        return Math.max(r8, r9);
    L8:
        r9 = this.f3303w;
        goto L10
    L11:
        return this.D;
    }

    public final int x(int r8) {
        if (r8 == 3) goto L19;
        if (r8 == 4) goto L17;
        if (r8 == 5) goto L15;
        if (r8 != 6) goto L13;
        return this.E;
    L13:
        throw new IllegalArgumentException(a2.a.k("Invalid state to get top offset: ", r8));
    L15:
        return this.T;
    L17:
        return this.G;
    L19:
        return w();
    }

    public final void y(int r8) {
        if (r8 != (-1)) goto L8;
        if (this.f3286f == true) goto L14;
        this.f3286f = true;
    L12:
        G();
        return;
    L14:
        return;
    L8:
        if (this.f3286f == false) goto L10;
    L11:
        this.f3286f = false;
        this.f3285e = Math.max(0, r8);
        goto L12
    L10:
        if (this.f3285e != r8) goto L11;
    }

    public final void z(int r8) {
        if (r8 != 1) goto L5;
    L35:
        StringBuilder r9 = new StringBuilder("STATE_");
        if (r8 != 1) goto L38;
        String r10 = "DRAGGING";
    L40:
        throw new IllegalArgumentException(a2.a.q(r9, r10, " should not be set externally."));
    L38:
        r10 = "SETTLING";
        goto L40
    L5:
        if (r8 == 2) goto L35;
        int r11 = 5;
        if (this.I == true) goto L13;
        if (r8 != 5) goto L13;
        Log.w("BottomSheetBehavior", "Cannot set state: " + r8);
        return;
    L13:
        if (r8 == 6) goto L15;
    L19:
        int r12 = r8;
    L20:
        WeakReference r13 = this.U;
        if (r13 != null) goto L23;
    L33:
        A(r8);
        return;
    L23:
        if (r13.get() == null) goto L33;
        View r14 = (View) this.U.get();
        androidx.activity.g r15 = new androidx.activity.g(r12, r11, this, r14);
        ViewParent r16 = r14.getParent();
        if (r16 != null) goto L28;
    L32:
        r15.run();
        return;
    L28:
        if (r16.isLayoutRequested() == false) goto L32;
        WeakHashMap r17 = y0.f7923a;
        if (k0.b(r14) == false) goto L32;
        r14.post(r15);
        return;
    L15:
        if (this.f3279b == false) goto L19;
        if (x(r8) > this.D) goto L19;
        r12 = 3;
        goto L20
    }

    public BottomSheetBehavior(Context r12, AttributeSet r13) {
        int r8 = 0;
        super(0);
        this.f3277a = 0;
        this.f3279b = true;
        this.f3291k = -1;
        this.f3292l = -1;
        this.A = new d(this, r8);
        this.F = 0.5f;
        this.H = -1.0f;
        this.K = true;
        this.L = 4;
        this.Q = 0.1f;
        this.W = new ArrayList();
        this.f3282c0 = new SparseIntArray();
        this.f3284d0 = new b(this);
        this.f3288h = r12.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray r9 = r12.obtainStyledAttributes(r13, y4.a.f10820b);
        int r10 = 3;
        if (r9.hasValue(3) == false) goto L6;
        this.f3290j = c6.l(r12, r9, 3);
    L6:
        if (r9.hasValue(21) == false) goto L8;
        this.f3305y = k.b(r12, r13, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).a();
    L8:
        k r14 = this.f3305y;
        if (r14 == null) goto L15;
        g r11 = new g(r14);
        this.f3289i = r11;
        r11.j(r12);
        ColorStateList r15 = this.f3290j;
        if (r15 == null) goto L14;
        m(r15);
        goto L15
    L14:
        TypedValue r16 = new TypedValue();
        r12.getTheme().resolveAttribute(android.R.attr.colorBackground, r16, true);
        setTint(r16.data);
    L15:
        ValueAnimator r17 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        this.B = r17;
        r17.setDuration(500);
        this.B.addUpdateListener(new c5.a(r8, this));
        this.H = r9.getDimension(2, -1.0f);
        if (r9.hasValue(0) == false) goto L19;
        this.f3291k = r9.getDimensionPixelSize(0, -1);
    L19:
        if (r9.hasValue(1) == false) goto L21;
        this.f3292l = r9.getDimensionPixelSize(1, -1);
    L21:
        TypedValue r18 = r9.peekValue(9);
        if (r18 == null) goto L26;
        int r19 = r18.data;
        if (r19 != (-1)) goto L26;
        y(r19);
    L27:
        boolean r110 = r9.getBoolean(8, false);
        if (this.I == r110) goto L35;
        this.I = r110;
        if (r110 == false) goto L32;
    L34:
        D();
        goto L35
    L32:
        if (this.L != 5) goto L34;
        z(4);
    L35:
        this.f3294n = r9.getBoolean(13, false);
        boolean r20 = r9.getBoolean(6, true);
        if (this.f3279b == r20) goto L48;
        this.f3279b = r20;
        if (this.U == null) goto L42;
        r();
    L42:
        if (this.f3279b == true) goto L44;
    L46:
        r10 = this.L;
    L47:
        A(r10);
        E(this.L, true);
        D();
        goto L48
    L44:
        if (this.L != 6) goto L46;
    L48:
        this.J = r9.getBoolean(12, false);
        this.K = r9.getBoolean(4, true);
        this.f3277a = r9.getInt(10, 0);
        float r111 = r9.getFloat(7, 0.5f);
        if (r111 <= 0.0f) goto L72;
        if (r111 >= 1.0f) goto L72;
        this.F = r111;
        if (this.U == null) goto L55;
        this.E = (int) ((1.0f - r111) * this.T);
    L55:
        TypedValue r112 = r9.peekValue(5);
        if (r112 != null) goto L58;
    L64:
        int r113 = r9.getDimensionPixelOffset(5, 0);
        if (r113 < 0) goto L70;
    L61:
        this.C = r113;
        E(this.L, true);
        this.f3283d = r9.getInt(11, 500);
        this.f3295o = r9.getBoolean(17, false);
        this.f3296p = r9.getBoolean(18, false);
        this.f3297q = r9.getBoolean(19, false);
        this.f3298r = r9.getBoolean(20, true);
        this.f3299s = r9.getBoolean(14, false);
        this.f3300t = r9.getBoolean(15, false);
        this.f3301u = r9.getBoolean(16, false);
        this.f3304x = r9.getBoolean(23, true);
        r9.recycle();
        this.f3281c = ViewConfiguration.get(r12).getScaledMaximumFlingVelocity();
        return;
    L70:
        throw new IllegalArgumentException("offset must be greater than or equal to 0");
    L58:
        if (r112.type != 16) goto L64;
        r113 = r112.data;
        if (r113 >= 0) goto L61;
        throw new IllegalArgumentException("offset must be greater than or equal to 0");
    L72:
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    L26:
        y(r9.getDimensionPixelSize(9, -1));
        goto L27
    }
}
