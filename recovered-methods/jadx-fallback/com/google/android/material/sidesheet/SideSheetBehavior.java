package com.google.android.material.sidesheet;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class SideSheetBehavior<V extends android.view.View> extends f2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y3.z f3416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s5.g f3417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.content.res.ColorStateList f3418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s5.k f3419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c5.d f3420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f3421f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f3422g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3423h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public z2.e f3424i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3425j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f3426k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3427l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3428m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3429n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public java.lang.ref.WeakReference f3430o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public java.lang.ref.WeakReference f3431p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f3432q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public android.view.VelocityTracker f3433r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3434s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final java.util.LinkedHashSet f3435t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final t5.b f3436u;

    public SideSheetBehavior() {
            r1 = this;
            r1.<init>()
            c5.d r0 = new c5.d
            r0.<init>(r1)
            r1.f3420e = r0
            r0 = 1
            r1.f3422g = r0
            r0 = 5
            r1.f3423h = r0
            r0 = 1036831949(0x3dcccccd, float:0.1)
            r1.f3426k = r0
            r0 = -1
            r1.f3432q = r0
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r1.f3435t = r0
            t5.b r0 = new t5.b
            r0.<init>(r1)
            r1.f3436u = r0
            return
    }

    public SideSheetBehavior(android.content.Context r8, android.util.AttributeSet r9) {
            r7 = this;
            r0 = 0
            r7.<init>(r0)
            c5.d r1 = new c5.d
            r1.<init>(r7)
            r7.f3420e = r1
            r1 = 1
            r7.f3422g = r1
            r2 = 5
            r7.f3423h = r2
            r3 = 1036831949(0x3dcccccd, float:0.1)
            r7.f3426k = r3
            r3 = -1
            r7.f3432q = r3
            java.util.LinkedHashSet r4 = new java.util.LinkedHashSet
            r4.<init>()
            r7.f3435t = r4
            t5.b r4 = new t5.b
            r4.<init>(r7)
            r7.f3436u = r4
            int[] r4 = y4.a.C
            android.content.res.TypedArray r4 = r8.obtainStyledAttributes(r9, r4)
            r5 = 3
            boolean r6 = r4.hasValue(r5)
            if (r6 == 0) goto L3a
            android.content.res.ColorStateList r5 = w4.c6.l(r8, r4, r5)
            r7.f3418c = r5
        L3a:
            r5 = 6
            boolean r5 = r4.hasValue(r5)
            if (r5 == 0) goto L4e
            r5 = 2131952569(0x7f1303b9, float:1.9541584E38)
            s5.j r9 = s5.k.b(r8, r9, r0, r5)
            s5.k r9 = r9.a()
            r7.f3419d = r9
        L4e:
            boolean r9 = r4.hasValue(r2)
            if (r9 == 0) goto L7b
            int r9 = r4.getResourceId(r2, r3)
            r7.f3432q = r9
            java.lang.ref.WeakReference r0 = r7.f3431p
            if (r0 == 0) goto L61
            r0.clear()
        L61:
            r0 = 0
            r7.f3431p = r0
            java.lang.ref.WeakReference r0 = r7.f3430o
            if (r0 == 0) goto L7b
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            if (r9 == r3) goto L7b
            java.util.WeakHashMap r9 = r2.y0.f7923a
            boolean r9 = r2.k0.c(r0)
            if (r9 == 0) goto L7b
            r0.requestLayout()
        L7b:
            s5.k r9 = r7.f3419d
            if (r9 != 0) goto L80
            goto Laa
        L80:
            s5.g r0 = new s5.g
            r0.<init>(r9)
            r7.f3417b = r0
            r0.j(r8)
            android.content.res.ColorStateList r9 = r7.f3418c
            if (r9 == 0) goto L94
            s5.g r0 = r7.f3417b
            r0.m(r9)
            goto Laa
        L94:
            android.util.TypedValue r9 = new android.util.TypedValue
            r9.<init>()
            android.content.res.Resources$Theme r0 = r8.getTheme()
            r2 = 16842801(0x1010031, float:2.3693695E-38)
            r0.resolveAttribute(r2, r9, r1)
            s5.g r0 = r7.f3417b
            int r9 = r9.data
            r0.setTint(r9)
        Laa:
            r9 = 2
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r9 = r4.getDimension(r9, r0)
            r7.f3421f = r9
            r9 = 4
            boolean r9 = r4.getBoolean(r9, r1)
            r7.f3422g = r9
            r4.recycle()
            y3.z r9 = r7.f3416a
            if (r9 == 0) goto Lc2
            goto Lc9
        Lc2:
            y3.z r9 = new y3.z
            r9.<init>(r7)
            r7.f3416a = r9
        Lc9:
            android.view.ViewConfiguration r8 = android.view.ViewConfiguration.get(r8)
            r8.getScaledMaximumFlingVelocity()
            return
    }

    @Override // f2.a
    public final void c(f2.d r1) {
            r0 = this;
            r1 = 0
            r0.f3430o = r1
            r0.f3424i = r1
            return
    }

    @Override // f2.a
    public final void e() {
            r1 = this;
            r0 = 0
            r1.f3430o = r0
            r1.f3424i = r0
            return
    }

    @Override // f2.a
    public final boolean f(androidx.coordinatorlayout.widget.CoordinatorLayout r3, android.view.View r4, android.view.MotionEvent r5) {
            r2 = this;
            boolean r3 = r4.isShown()
            r0 = 1
            r1 = 0
            if (r3 != 0) goto Le
            java.lang.CharSequence r3 = r2.y0.d(r4)
            if (r3 == 0) goto L58
        Le:
            boolean r3 = r2.f3422g
            if (r3 == 0) goto L58
            int r3 = r5.getActionMasked()
            if (r3 != 0) goto L22
            android.view.VelocityTracker r4 = r2.f3433r
            if (r4 == 0) goto L22
            r4.recycle()
            r4 = 0
            r2.f3433r = r4
        L22:
            android.view.VelocityTracker r4 = r2.f3433r
            if (r4 != 0) goto L2c
            android.view.VelocityTracker r4 = android.view.VelocityTracker.obtain()
            r2.f3433r = r4
        L2c:
            android.view.VelocityTracker r4 = r2.f3433r
            r4.addMovement(r5)
            if (r3 == 0) goto L40
            if (r3 == r0) goto L39
            r4 = 3
            if (r3 == r4) goto L39
            goto L47
        L39:
            boolean r3 = r2.f3425j
            if (r3 == 0) goto L47
            r2.f3425j = r1
            return r1
        L40:
            float r3 = r5.getX()
            int r3 = (int) r3
            r2.f3434s = r3
        L47:
            boolean r3 = r2.f3425j
            if (r3 != 0) goto L56
            z2.e r3 = r2.f3424i
            if (r3 == 0) goto L56
            boolean r3 = r3.p(r5)
            if (r3 == 0) goto L56
            goto L57
        L56:
            r0 = 0
        L57:
            return r0
        L58:
            r2.f3425j = r0
            return r1
    }

    @Override // f2.a
    public final boolean g(androidx.coordinatorlayout.widget.CoordinatorLayout r7, android.view.View r8, int r9) {
            r6 = this;
            java.util.WeakHashMap r0 = r2.y0.f7923a
            boolean r0 = r2.h0.b(r7)
            r1 = 1
            if (r0 == 0) goto L12
            boolean r0 = r2.h0.b(r8)
            if (r0 != 0) goto L12
            r8.setFitsSystemWindows(r1)
        L12:
            java.lang.ref.WeakReference r0 = r6.f3430o
            r2 = 0
            r3 = 5
            if (r0 != 0) goto L6f
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r8)
            r6.f3430o = r0
            s5.g r0 = r6.f3417b
            if (r0 == 0) goto L38
            r2.h0.q(r8, r0)
            s5.g r0 = r6.f3417b
            float r4 = r6.f3421f
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 != 0) goto L34
            float r4 = r2.n0.i(r8)
        L34:
            r0.l(r4)
            goto L3f
        L38:
            android.content.res.ColorStateList r0 = r6.f3418c
            if (r0 == 0) goto L3f
            r2.y0.r(r8, r0)
        L3f:
            int r0 = r6.f3423h
            if (r0 != r3) goto L45
            r0 = 4
            goto L46
        L45:
            r0 = 0
        L46:
            int r4 = r8.getVisibility()
            if (r4 == r0) goto L4f
            r8.setVisibility(r0)
        L4f:
            r6.u()
            int r0 = r2.h0.c(r8)
            if (r0 != 0) goto L5b
            r2.h0.s(r8, r1)
        L5b:
            java.lang.CharSequence r0 = r2.y0.d(r8)
            if (r0 != 0) goto L6f
            android.content.res.Resources r0 = r8.getResources()
            r4 = 2131886299(0x7f1200db, float:1.9407173E38)
            java.lang.String r0 = r0.getString(r4)
            r2.y0.q(r8, r0)
        L6f:
            z2.e r0 = r6.f3424i
            if (r0 != 0) goto L80
            z2.e r0 = new z2.e
            android.content.Context r4 = r7.getContext()
            t5.b r5 = r6.f3436u
            r0.<init>(r4, r7, r5)
            r6.f3424i = r0
        L80:
            y3.z r0 = r6.f3416a
            r0.getClass()
            int r4 = r8.getLeft()
            java.lang.Object r0 = r0.f10818t
            com.google.android.material.sidesheet.SideSheetBehavior r0 = (com.google.android.material.sidesheet.SideSheetBehavior) r0
            int r0 = r0.f3429n
            int r4 = r4 - r0
            r7.q(r8, r9)
            int r9 = r7.getWidth()
            r6.f3428m = r9
            int r9 = r8.getWidth()
            r6.f3427l = r9
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r9 = (android.view.ViewGroup.MarginLayoutParams) r9
            if (r9 == 0) goto Laf
            y3.z r0 = r6.f3416a
            r0.getClass()
            int r9 = r9.rightMargin
            goto Lb0
        Laf:
            r9 = 0
        Lb0:
            r6.f3429n = r9
            int r9 = r6.f3423h
            if (r9 == r1) goto Ldb
            r0 = 2
            if (r9 == r0) goto Ldb
            r0 = 3
            if (r9 == r0) goto Led
            if (r9 != r3) goto Lc5
            y3.z r9 = r6.f3416a
            int r2 = r9.h()
            goto Led
        Lc5:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Unexpected value: "
            r8.<init>(r9)
            int r9 = r6.f3423h
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        Ldb:
            y3.z r9 = r6.f3416a
            r9.getClass()
            int r0 = r8.getLeft()
            java.lang.Object r9 = r9.f10818t
            com.google.android.material.sidesheet.SideSheetBehavior r9 = (com.google.android.material.sidesheet.SideSheetBehavior) r9
            int r9 = r9.f3429n
            int r0 = r0 - r9
            int r2 = r4 - r0
        Led:
            r2.y0.j(r8, r2)
            java.lang.ref.WeakReference r8 = r6.f3431p
            if (r8 != 0) goto L106
            int r8 = r6.f3432q
            r9 = -1
            if (r8 == r9) goto L106
            android.view.View r7 = r7.findViewById(r8)
            if (r7 == 0) goto L106
            java.lang.ref.WeakReference r8 = new java.lang.ref.WeakReference
            r8.<init>(r7)
            r6.f3431p = r8
        L106:
            java.util.LinkedHashSet r7 = r6.f3435t
            java.util.Iterator r7 = r7.iterator()
        L10c:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L11a
            java.lang.Object r8 = r7.next()
            a2.a.v(r8)
            goto L10c
        L11a:
            return r1
    }

    @Override // f2.a
    public final boolean h(androidx.coordinatorlayout.widget.CoordinatorLayout r4, android.view.View r5, int r6, int r7, int r8) {
            r3 = this;
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            int r1 = r4.getPaddingLeft()
            int r2 = r4.getPaddingRight()
            int r2 = r2 + r1
            int r1 = r0.leftMargin
            int r2 = r2 + r1
            int r1 = r0.rightMargin
            int r2 = r2 + r1
            int r2 = r2 + r7
            int r7 = r0.width
            int r6 = android.view.ViewGroup.getChildMeasureSpec(r6, r2, r7)
            int r7 = r4.getPaddingTop()
            int r4 = r4.getPaddingBottom()
            int r4 = r4 + r7
            int r7 = r0.topMargin
            int r4 = r4 + r7
            int r7 = r0.bottomMargin
            int r4 = r4 + r7
            int r7 = r0.height
            int r4 = android.view.ViewGroup.getChildMeasureSpec(r8, r4, r7)
            r5.measure(r6, r4)
            r4 = 1
            return r4
    }

    @Override // f2.a
    public final void m(android.view.View r1, android.os.Parcelable r2) {
            r0 = this;
            t5.c r2 = (t5.c) r2
            r1 = 1
            int r2 = r2.f8804u
            if (r2 == r1) goto La
            r1 = 2
            if (r2 != r1) goto Lb
        La:
            r2 = 5
        Lb:
            r0.f3423h = r2
            return
    }

    @Override // f2.a
    public final android.os.Parcelable n(android.view.View r2) {
            r1 = this;
            t5.c r2 = new t5.c
            android.view.AbsSavedState r0 = android.view.View.BaseSavedState.EMPTY_STATE
            r2.<init>(r0, r1)
            return r2
    }

    @Override // f2.a
    public final boolean q(android.view.View r5, android.view.MotionEvent r6) {
            r4 = this;
            boolean r0 = r5.isShown()
            if (r0 != 0) goto L8
            r5 = 0
            return r5
        L8:
            int r0 = r6.getActionMasked()
            int r1 = r4.f3423h
            r2 = 1
            if (r1 != r2) goto L14
            if (r0 != 0) goto L14
            return r2
        L14:
            boolean r1 = r4.s()
            if (r1 == 0) goto L1f
            z2.e r1 = r4.f3424i
            r1.j(r6)
        L1f:
            if (r0 != 0) goto L2b
            android.view.VelocityTracker r1 = r4.f3433r
            if (r1 == 0) goto L2b
            r1.recycle()
            r1 = 0
            r4.f3433r = r1
        L2b:
            android.view.VelocityTracker r1 = r4.f3433r
            if (r1 != 0) goto L35
            android.view.VelocityTracker r1 = android.view.VelocityTracker.obtain()
            r4.f3433r = r1
        L35:
            android.view.VelocityTracker r1 = r4.f3433r
            r1.addMovement(r6)
            boolean r1 = r4.s()
            if (r1 == 0) goto L6e
            r1 = 2
            if (r0 != r1) goto L6e
            boolean r0 = r4.f3425j
            if (r0 != 0) goto L6e
            boolean r0 = r4.s()
            if (r0 != 0) goto L4e
            goto L6e
        L4e:
            int r0 = r4.f3434s
            float r0 = (float) r0
            float r1 = r6.getX()
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            z2.e r1 = r4.f3424i
            int r3 = r1.f10971b
            float r3 = (float) r3
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L6e
            int r0 = r6.getActionIndex()
            int r6 = r6.getPointerId(r0)
            r1.b(r5, r6)
        L6e:
            boolean r5 = r4.f3425j
            r5 = r5 ^ r2
            return r5
    }

    public final void r(int r3) {
            r2 = this;
            int r0 = r2.f3423h
            if (r0 != r3) goto L5
            return
        L5:
            r2.f3423h = r3
            r0 = 3
            r1 = 5
            java.lang.ref.WeakReference r3 = r2.f3430o
            if (r3 != 0) goto Le
            return
        Le:
            java.lang.Object r3 = r3.get()
            android.view.View r3 = (android.view.View) r3
            if (r3 != 0) goto L17
            return
        L17:
            int r0 = r2.f3423h
            if (r0 != r1) goto L1d
            r0 = 4
            goto L1e
        L1d:
            r0 = 0
        L1e:
            int r1 = r3.getVisibility()
            if (r1 == r0) goto L27
            r3.setVisibility(r0)
        L27:
            java.util.LinkedHashSet r3 = r2.f3435t
            java.util.Iterator r3 = r3.iterator()
            boolean r0 = r3.hasNext()
            if (r0 != 0) goto L37
            r2.u()
            return
        L37:
            java.lang.Object r3 = r3.next()
            a2.a.v(r3)
            r3 = 0
            throw r3
    }

    public final boolean s() {
            r2 = this;
            z2.e r0 = r2.f3424i
            if (r0 == 0) goto Le
            boolean r0 = r2.f3422g
            r1 = 1
            if (r0 != 0) goto Lf
            int r0 = r2.f3423h
            if (r0 != r1) goto Le
            goto Lf
        Le:
            r1 = 0
        Lf:
            return r1
    }

    public final void t(android.view.View r4, int r5, boolean r6) {
            r3 = this;
            y3.z r0 = r3.f3416a
            java.lang.Object r1 = r0.f10818t
            com.google.android.material.sidesheet.SideSheetBehavior r1 = (com.google.android.material.sidesheet.SideSheetBehavior) r1
            r2 = 3
            if (r5 == r2) goto L22
            r2 = 5
            if (r5 != r2) goto L13
            y3.z r1 = r1.f3416a
            int r1 = r1.h()
            goto L28
        L13:
            r1.getClass()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Invalid state to get outer edge offset: "
            java.lang.String r5 = a2.a.k(r6, r5)
            r4.<init>(r5)
            throw r4
        L22:
            y3.z r1 = r1.f3416a
            int r1 = r1.e()
        L28:
            java.lang.Object r0 = r0.f10818t
            com.google.android.material.sidesheet.SideSheetBehavior r0 = (com.google.android.material.sidesheet.SideSheetBehavior) r0
            z2.e r0 = r0.f3424i
            if (r0 == 0) goto L64
            if (r6 == 0) goto L3d
            int r4 = r4.getTop()
            boolean r4 = r0.o(r1, r4)
            if (r4 == 0) goto L64
            goto L5a
        L3d:
            int r6 = r4.getTop()
            r0.f10987r = r4
            r4 = -1
            r0.f10972c = r4
            r4 = 0
            boolean r4 = r0.h(r1, r6, r4, r4)
            if (r4 != 0) goto L58
            int r6 = r0.f10970a
            if (r6 != 0) goto L58
            android.view.View r6 = r0.f10987r
            if (r6 == 0) goto L58
            r6 = 0
            r0.f10987r = r6
        L58:
            if (r4 == 0) goto L64
        L5a:
            r4 = 2
            r3.r(r4)
            c5.d r4 = r3.f3420e
            r4.a(r5)
            goto L67
        L64:
            r3.r(r5)
        L67:
            return
    }

    public final void u() {
            r4 = this;
            java.lang.ref.WeakReference r0 = r4.f3430o
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            if (r0 != 0) goto Le
            return
        Le:
            r1 = 262144(0x40000, float:3.67342E-40)
            r2.y0.m(r0, r1)
            r1 = 0
            r2.y0.i(r0, r1)
            r2 = 1048576(0x100000, float:1.469368E-39)
            r2.y0.m(r0, r2)
            r2.y0.i(r0, r1)
            int r1 = r4.f3423h
            r2 = 5
            if (r1 == r2) goto L2e
            s2.i r1 = s2.i.f8456l
            t5.a r3 = new t5.a
            r3.<init>(r4, r2)
            r2.y0.n(r0, r1, r3)
        L2e:
            int r1 = r4.f3423h
            r2 = 3
            if (r1 == r2) goto L3d
            s2.i r1 = s2.i.f8454j
            t5.a r3 = new t5.a
            r3.<init>(r4, r2)
            r2.y0.n(r0, r1, r3)
        L3d:
            return
    }
}
