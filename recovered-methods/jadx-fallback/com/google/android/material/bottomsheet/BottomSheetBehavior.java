package com.google.android.material.bottomsheet;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends android.view.View> extends f2.a {
    public final c5.d A;
    public final android.animation.ValueAnimator B;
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
    public z2.e M;
    public boolean N;
    public int O;
    public boolean P;
    public final float Q;
    public int R;
    public int S;
    public int T;
    public java.lang.ref.WeakReference U;
    public java.lang.ref.WeakReference V;
    public final java.util.ArrayList W;
    public android.view.VelocityTracker X;
    public int Y;
    public int Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3277a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f3278a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3279b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public java.util.HashMap f3280b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f3281c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final android.util.SparseIntArray f3282c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3283d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final c5.b f3284d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3287g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s5.g f3289i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final android.content.res.ColorStateList f3290j;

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
    public final s5.k f3305y;
    public boolean z;

    public BottomSheetBehavior() {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.f3277a = r0
            r1 = 1
            r3.f3279b = r1
            r2 = -1
            r3.f3291k = r2
            r3.f3292l = r2
            c5.d r2 = new c5.d
            r2.<init>(r3, r0)
            r3.A = r2
            r0 = 1056964608(0x3f000000, float:0.5)
            r3.F = r0
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r3.H = r0
            r3.K = r1
            r0 = 4
            r3.L = r0
            r0 = 1036831949(0x3dcccccd, float:0.1)
            r3.Q = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.W = r0
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            r3.f3282c0 = r0
            c5.b r0 = new c5.b
            r0.<init>(r3)
            r3.f3284d0 = r0
            return
    }

    public BottomSheetBehavior(android.content.Context r12, android.util.AttributeSet r13) {
            r11 = this;
            r0 = 0
            r11.<init>(r0)
            r11.f3277a = r0
            r1 = 1
            r11.f3279b = r1
            r2 = -1
            r11.f3291k = r2
            r11.f3292l = r2
            c5.d r3 = new c5.d
            r3.<init>(r11, r0)
            r11.A = r3
            r3 = 1056964608(0x3f000000, float:0.5)
            r11.F = r3
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            r11.H = r4
            r11.K = r1
            r5 = 4
            r11.L = r5
            r6 = 1036831949(0x3dcccccd, float:0.1)
            r11.Q = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r11.W = r6
            android.util.SparseIntArray r6 = new android.util.SparseIntArray
            r6.<init>()
            r11.f3282c0 = r6
            c5.b r6 = new c5.b
            r6.<init>(r11)
            r11.f3284d0 = r6
            android.content.res.Resources r6 = r12.getResources()
            r7 = 2131101088(0x7f0605a0, float:1.7814576E38)
            int r6 = r6.getDimensionPixelSize(r7)
            r11.f3288h = r6
            int[] r6 = y4.a.f10820b
            android.content.res.TypedArray r6 = r12.obtainStyledAttributes(r13, r6)
            r7 = 3
            boolean r8 = r6.hasValue(r7)
            if (r8 == 0) goto L5c
            android.content.res.ColorStateList r8 = w4.c6.l(r12, r6, r7)
            r11.f3290j = r8
        L5c:
            r8 = 21
            boolean r8 = r6.hasValue(r8)
            if (r8 == 0) goto L74
            r8 = 2130903165(0x7f03007d, float:1.741314E38)
            r9 = 2131952427(0x7f13032b, float:1.9541296E38)
            s5.j r13 = s5.k.b(r12, r13, r8, r9)
            s5.k r13 = r13.a()
            r11.f3305y = r13
        L74:
            s5.k r13 = r11.f3305y
            if (r13 != 0) goto L79
            goto La3
        L79:
            s5.g r8 = new s5.g
            r8.<init>(r13)
            r11.f3289i = r8
            r8.j(r12)
            android.content.res.ColorStateList r13 = r11.f3290j
            if (r13 == 0) goto L8d
            s5.g r8 = r11.f3289i
            r8.m(r13)
            goto La3
        L8d:
            android.util.TypedValue r13 = new android.util.TypedValue
            r13.<init>()
            android.content.res.Resources$Theme r8 = r12.getTheme()
            r9 = 16842801(0x1010031, float:2.3693695E-38)
            r8.resolveAttribute(r9, r13, r1)
            s5.g r8 = r11.f3289i
            int r13 = r13.data
            r8.setTint(r13)
        La3:
            r13 = 2
            float[] r8 = new float[r13]
            r8 = {x01fe: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r8 = android.animation.ValueAnimator.ofFloat(r8)
            r11.B = r8
            r9 = 500(0x1f4, double:2.47E-321)
            r8.setDuration(r9)
            android.animation.ValueAnimator r8 = r11.B
            c5.a r9 = new c5.a
            r9.<init>(r0, r11)
            r8.addUpdateListener(r9)
            float r13 = r6.getDimension(r13, r4)
            r11.H = r13
            boolean r13 = r6.hasValue(r0)
            if (r13 == 0) goto Ld0
            int r13 = r6.getDimensionPixelSize(r0, r2)
            r11.f3291k = r13
        Ld0:
            boolean r13 = r6.hasValue(r1)
            if (r13 == 0) goto Ldc
            int r13 = r6.getDimensionPixelSize(r1, r2)
            r11.f3292l = r13
        Ldc:
            r13 = 9
            android.util.TypedValue r4 = r6.peekValue(r13)
            if (r4 == 0) goto Lec
            int r4 = r4.data
            if (r4 != r2) goto Lec
            r11.y(r4)
            goto Lf3
        Lec:
            int r13 = r6.getDimensionPixelSize(r13, r2)
            r11.y(r13)
        Lf3:
            r13 = 8
            boolean r13 = r6.getBoolean(r13, r0)
            boolean r2 = r11.I
            r4 = 5
            if (r2 == r13) goto L10c
            r11.I = r13
            if (r13 != 0) goto L109
            int r13 = r11.L
            if (r13 != r4) goto L109
            r11.z(r5)
        L109:
            r11.D()
        L10c:
            r13 = 13
            boolean r13 = r6.getBoolean(r13, r0)
            r11.f3294n = r13
            r13 = 6
            boolean r2 = r6.getBoolean(r13, r1)
            boolean r8 = r11.f3279b
            if (r8 != r2) goto L11e
            goto L13d
        L11e:
            r11.f3279b = r2
            java.lang.ref.WeakReference r2 = r11.U
            if (r2 == 0) goto L127
            r11.r()
        L127:
            boolean r2 = r11.f3279b
            if (r2 == 0) goto L130
            int r2 = r11.L
            if (r2 != r13) goto L130
            goto L132
        L130:
            int r7 = r11.L
        L132:
            r11.A(r7)
            int r13 = r11.L
            r11.E(r13, r1)
            r11.D()
        L13d:
            r13 = 12
            boolean r13 = r6.getBoolean(r13, r0)
            r11.J = r13
            boolean r13 = r6.getBoolean(r5, r1)
            r11.K = r13
            r13 = 10
            int r13 = r6.getInt(r13, r0)
            r11.f3277a = r13
            r13 = 7
            float r13 = r6.getFloat(r13, r3)
            r2 = 0
            int r2 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r2 <= 0) goto L1f6
            r2 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r3 >= 0) goto L1f6
            r11.F = r13
            java.lang.ref.WeakReference r3 = r11.U
            if (r3 == 0) goto L172
            int r3 = r11.T
            float r3 = (float) r3
            float r2 = r2 - r13
            float r2 = r2 * r3
            int r13 = (int) r2
            r11.E = r13
        L172:
            android.util.TypedValue r13 = r6.peekValue(r4)
            java.lang.String r2 = "offset must be greater than or equal to 0"
            r3 = 16
            if (r13 == 0) goto L192
            int r5 = r13.type
            if (r5 != r3) goto L192
            int r13 = r13.data
            if (r13 < 0) goto L18c
        L184:
            r11.C = r13
            int r13 = r11.L
            r11.E(r13, r1)
            goto L199
        L18c:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            r12.<init>(r2)
            throw r12
        L192:
            int r13 = r6.getDimensionPixelOffset(r4, r0)
            if (r13 < 0) goto L1f0
            goto L184
        L199:
            r13 = 11
            r2 = 500(0x1f4, float:7.0E-43)
            int r13 = r6.getInt(r13, r2)
            r11.f3283d = r13
            r13 = 17
            boolean r13 = r6.getBoolean(r13, r0)
            r11.f3295o = r13
            r13 = 18
            boolean r13 = r6.getBoolean(r13, r0)
            r11.f3296p = r13
            r13 = 19
            boolean r13 = r6.getBoolean(r13, r0)
            r11.f3297q = r13
            r13 = 20
            boolean r13 = r6.getBoolean(r13, r1)
            r11.f3298r = r13
            r13 = 14
            boolean r13 = r6.getBoolean(r13, r0)
            r11.f3299s = r13
            r13 = 15
            boolean r13 = r6.getBoolean(r13, r0)
            r11.f3300t = r13
            boolean r13 = r6.getBoolean(r3, r0)
            r11.f3301u = r13
            r13 = 23
            boolean r13 = r6.getBoolean(r13, r1)
            r11.f3304x = r13
            r6.recycle()
            android.view.ViewConfiguration r12 = android.view.ViewConfiguration.get(r12)
            int r12 = r12.getScaledMaximumFlingVelocity()
            float r12 = (float) r12
            r11.f3281c = r12
            return
        L1f0:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            r12.<init>(r2)
            throw r12
        L1f6:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r13 = "ratio must be a float value between 0 and 1"
            r12.<init>(r13)
            throw r12
    }

    public static android.view.View u(android.view.View r4) {
            int r0 = r4.getVisibility()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            java.util.WeakHashMap r0 = r2.y0.f7923a
            boolean r0 = r2.n0.p(r4)
            if (r0 == 0) goto L11
            return r4
        L11:
            boolean r0 = r4 instanceof android.view.ViewGroup
            if (r0 == 0) goto L2c
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            int r0 = r4.getChildCount()
            r2 = 0
        L1c:
            if (r2 >= r0) goto L2c
            android.view.View r3 = r4.getChildAt(r2)
            android.view.View r3 = u(r3)
            if (r3 == 0) goto L29
            return r3
        L29:
            int r2 = r2 + 1
            goto L1c
        L2c:
            return r1
    }

    public static int v(int r0, int r1, int r2, int r3) {
            int r0 = android.view.ViewGroup.getChildMeasureSpec(r0, r1, r3)
            r1 = -1
            if (r2 != r1) goto L8
            return r0
        L8:
            int r1 = android.view.View.MeasureSpec.getMode(r0)
            int r0 = android.view.View.MeasureSpec.getSize(r0)
            r3 = 1073741824(0x40000000, float:2.0)
            if (r1 == r3) goto L22
            if (r0 != 0) goto L17
            goto L1b
        L17:
            int r2 = java.lang.Math.min(r0, r2)
        L1b:
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            return r0
        L22:
            int r0 = java.lang.Math.min(r0, r2)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            return r0
    }

    public final void A(int r7) {
            r6 = this;
            int r0 = r6.L
            if (r0 != r7) goto L5
            return
        L5:
            r6.L = r7
            r0 = 5
            r1 = 6
            r2 = 3
            r3 = 4
            if (r7 == r3) goto L13
            if (r7 == r2) goto L13
            if (r7 == r1) goto L13
            boolean r4 = r6.I
        L13:
            java.lang.ref.WeakReference r4 = r6.U
            if (r4 != 0) goto L18
            return
        L18:
            java.lang.Object r4 = r4.get()
            android.view.View r4 = (android.view.View) r4
            if (r4 != 0) goto L21
            return
        L21:
            r4 = 0
            r5 = 1
            if (r7 != r2) goto L29
            r6.F(r5)
            goto L32
        L29:
            if (r7 == r1) goto L2f
            if (r7 == r0) goto L2f
            if (r7 != r3) goto L32
        L2f:
            r6.F(r4)
        L32:
            r6.E(r7, r5)
            java.util.ArrayList r7 = r6.W
            int r0 = r7.size()
            if (r0 > 0) goto L41
            r6.D()
            return
        L41:
            java.lang.Object r7 = r7.get(r4)
            a2.a.v(r7)
            r7 = 0
            throw r7
    }

    public final boolean B(android.view.View r5, float r6) {
            r4 = this;
            boolean r0 = r4.J
            r1 = 1
            if (r0 == 0) goto L6
            return r1
        L6:
            int r0 = r5.getTop()
            int r2 = r4.G
            r3 = 0
            if (r0 >= r2) goto L10
            return r3
        L10:
            int r0 = r4.s()
            int r5 = r5.getTop()
            float r5 = (float) r5
            float r2 = r4.Q
            float r6 = r6 * r2
            float r6 = r6 + r5
            int r5 = r4.G
            float r5 = (float) r5
            float r6 = r6 - r5
            float r5 = java.lang.Math.abs(r6)
            float r6 = (float) r0
            float r5 = r5 / r6
            r6 = 1056964608(0x3f000000, float:0.5)
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 <= 0) goto L2f
            goto L30
        L2f:
            r1 = 0
        L30:
            return r1
    }

    public final void C(android.view.View r3, int r4, boolean r5) {
            r2 = this;
            int r0 = r2.x(r4)
            z2.e r1 = r2.M
            if (r1 == 0) goto L40
            if (r5 == 0) goto L15
            int r3 = r3.getLeft()
            boolean r3 = r1.o(r3, r0)
            if (r3 == 0) goto L40
            goto L32
        L15:
            int r5 = r3.getLeft()
            r1.f10987r = r3
            r3 = -1
            r1.f10972c = r3
            r3 = 0
            boolean r3 = r1.h(r5, r0, r3, r3)
            if (r3 != 0) goto L30
            int r5 = r1.f10970a
            if (r5 != 0) goto L30
            android.view.View r5 = r1.f10987r
            if (r5 == 0) goto L30
            r5 = 0
            r1.f10987r = r5
        L30:
            if (r3 == 0) goto L40
        L32:
            r3 = 2
            r2.A(r3)
            r3 = 1
            r2.E(r4, r3)
            c5.d r3 = r2.A
            r3.a(r4)
            goto L43
        L40:
            r2.A(r4)
        L43:
            return
    }

    public final void D() {
            r15 = this;
            java.lang.ref.WeakReference r0 = r15.U
            if (r0 == 0) goto L14e
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            if (r0 != 0) goto Le
            goto L14e
        Le:
            r1 = 524288(0x80000, float:7.34684E-40)
            r2.y0.m(r0, r1)
            r1 = 0
            r2.y0.i(r0, r1)
            r2 = 262144(0x40000, float:3.67342E-40)
            r2.y0.m(r0, r2)
            r2.y0.i(r0, r1)
            r2 = 1048576(0x100000, float:1.469368E-39)
            r2.y0.m(r0, r2)
            r2.y0.i(r0, r1)
            android.util.SparseIntArray r2 = r15.f3282c0
            r3 = -1
            int r4 = r2.get(r1, r3)
            if (r4 == r3) goto L39
            r2.y0.m(r0, r4)
            r2.y0.i(r0, r1)
            r2.delete(r1)
        L39:
            boolean r4 = r15.f3279b
            r5 = 6
            if (r4 != 0) goto Lf1
            int r4 = r15.L
            if (r4 == r5) goto Lf1
            android.content.res.Resources r4 = r0.getResources()
            r6 = 2131886117(0x7f120025, float:1.9406804E38)
            java.lang.String r10 = r4.getString(r6)
            androidx.recyclerview.widget.p0 r11 = new androidx.recyclerview.widget.p0
            r11.<init>()
            r11.f1840t = r15
            r11.f1839s = r5
            java.util.ArrayList r4 = r2.y0.e(r0)
            r6 = 0
        L5b:
            int r7 = r4.size()
            if (r6 >= r7) goto L83
            java.lang.Object r7 = r4.get(r6)
            s2.i r7 = (s2.i) r7
            java.lang.Object r7 = r7.f8461a
            android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r7 = (android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction) r7
            java.lang.CharSequence r7 = r7.getLabel()
            boolean r7 = android.text.TextUtils.equals(r10, r7)
            if (r7 == 0) goto L80
            java.lang.Object r4 = r4.get(r6)
            s2.i r4 = (s2.i) r4
            int r4 = r4.a()
            goto Lb1
        L80:
            int r6 = r6 + 1
            goto L5b
        L83:
            r6 = -1
            r7 = 0
        L85:
            int[] r8 = r2.y0.f7927e
            int r9 = r8.length
            if (r7 >= r9) goto Lb0
            if (r6 != r3) goto Lb0
            r8 = r8[r7]
            r9 = 1
            r12 = 0
            r13 = 1
        L91:
            int r14 = r4.size()
            if (r12 >= r14) goto Laa
            java.lang.Object r14 = r4.get(r12)
            s2.i r14 = (s2.i) r14
            int r14 = r14.a()
            if (r14 == r8) goto La5
            r14 = 1
            goto La6
        La5:
            r14 = 0
        La6:
            r13 = r13 & r14
            int r12 = r12 + 1
            goto L91
        Laa:
            if (r13 == 0) goto Lad
            r6 = r8
        Lad:
            int r7 = r7 + 1
            goto L85
        Lb0:
            r4 = r6
        Lb1:
            if (r4 == r3) goto Lee
            s2.i r3 = new s2.i
            r8 = 0
            r12 = 0
            r7 = r3
            r9 = r4
            r7.<init>(r8, r9, r10, r11, r12)
            android.view.View$AccessibilityDelegate r6 = r2.y0.c(r0)
            if (r6 != 0) goto Lc4
            r6 = 0
            goto Ld3
        Lc4:
            boolean r7 = r6 instanceof r2.a
            if (r7 == 0) goto Lcd
            r2.a r6 = (r2.a) r6
            r2.c r6 = r6.f7813a
            goto Ld3
        Lcd:
            r2.c r7 = new r2.c
            r7.<init>(r6)
            r6 = r7
        Ld3:
            if (r6 != 0) goto Lda
            r2.c r6 = new r2.c
            r6.<init>()
        Lda:
            r2.y0.p(r0, r6)
            int r6 = r3.a()
            r2.y0.m(r0, r6)
            java.util.ArrayList r6 = r2.y0.e(r0)
            r6.add(r3)
            r2.y0.i(r0, r1)
        Lee:
            r2.put(r1, r4)
        Lf1:
            boolean r1 = r15.I
            if (r1 == 0) goto L108
            int r1 = r15.L
            r2 = 5
            if (r1 == r2) goto L108
            s2.i r1 = s2.i.f8456l
            androidx.recyclerview.widget.p0 r3 = new androidx.recyclerview.widget.p0
            r3.<init>()
            r3.f1840t = r15
            r3.f1839s = r2
            r2.y0.n(r0, r1, r3)
        L108:
            int r1 = r15.L
            r2 = 4
            r3 = 3
            if (r1 == r3) goto L141
            if (r1 == r2) goto L130
            if (r1 == r5) goto L113
            goto L14e
        L113:
            s2.i r1 = s2.i.f8455k
            androidx.recyclerview.widget.p0 r4 = new androidx.recyclerview.widget.p0
            r4.<init>()
            r4.f1840t = r15
            r4.f1839s = r2
            r2.y0.n(r0, r1, r4)
            s2.i r1 = s2.i.f8454j
            androidx.recyclerview.widget.p0 r2 = new androidx.recyclerview.widget.p0
            r2.<init>()
            r2.f1840t = r15
            r2.f1839s = r3
        L12c:
            r2.y0.n(r0, r1, r2)
            goto L14e
        L130:
            boolean r1 = r15.f3279b
            if (r1 == 0) goto L135
            r5 = 3
        L135:
            s2.i r1 = s2.i.f8454j
            androidx.recyclerview.widget.p0 r2 = new androidx.recyclerview.widget.p0
            r2.<init>()
        L13c:
            r2.f1840t = r15
            r2.f1839s = r5
            goto L12c
        L141:
            boolean r1 = r15.f3279b
            if (r1 == 0) goto L146
            r5 = 4
        L146:
            s2.i r1 = s2.i.f8455k
            androidx.recyclerview.widget.p0 r2 = new androidx.recyclerview.widget.p0
            r2.<init>()
            goto L13c
        L14e:
            return
    }

    public final void E(int r6, boolean r7) {
            r5 = this;
            r0 = 2
            if (r6 != r0) goto L4
            return
        L4:
            int r6 = r5.L
            r1 = 3
            r2 = 0
            r3 = 1
            if (r6 != r1) goto L17
            boolean r6 = r5.f3304x
            if (r6 != 0) goto L15
            int r6 = r5.w()
            if (r6 != 0) goto L17
        L15:
            r6 = 1
            goto L18
        L17:
            r6 = 0
        L18:
            boolean r1 = r5.z
            if (r1 == r6) goto L6a
            s5.g r1 = r5.f3289i
            if (r1 != 0) goto L21
            goto L6a
        L21:
            r5.z = r6
            r1 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            if (r7 == 0) goto L4f
            android.animation.ValueAnimator r7 = r5.B
            if (r7 == 0) goto L4f
            boolean r7 = r7.isRunning()
            if (r7 == 0) goto L38
            android.animation.ValueAnimator r6 = r5.B
            r6.reverse()
            goto L6a
        L38:
            if (r6 == 0) goto L3b
            goto L3d
        L3b:
            r1 = 1065353216(0x3f800000, float:1.0)
        L3d:
            float r4 = r4 - r1
            android.animation.ValueAnimator r6 = r5.B
            float[] r7 = new float[r0]
            r7[r2] = r4
            r7[r3] = r1
            r6.setFloatValues(r7)
            android.animation.ValueAnimator r6 = r5.B
            r6.start()
            goto L6a
        L4f:
            android.animation.ValueAnimator r6 = r5.B
            if (r6 == 0) goto L5e
            boolean r6 = r6.isRunning()
            if (r6 == 0) goto L5e
            android.animation.ValueAnimator r6 = r5.B
            r6.cancel()
        L5e:
            s5.g r6 = r5.f3289i
            boolean r7 = r5.z
            if (r7 == 0) goto L65
            goto L67
        L65:
            r1 = 1065353216(0x3f800000, float:1.0)
        L67:
            r6.n(r1)
        L6a:
            return
    }

    public final void F(boolean r7) {
            r6 = this;
            java.lang.ref.WeakReference r0 = r6.U
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            android.view.ViewParent r0 = r0.getParent()
            boolean r1 = r0 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout
            if (r1 != 0) goto L14
            return
        L14:
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r0
            int r1 = r0.getChildCount()
            if (r7 == 0) goto L29
            java.util.HashMap r2 = r6.f3280b0
            if (r2 != 0) goto L28
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>(r1)
            r6.f3280b0 = r2
            goto L29
        L28:
            return
        L29:
            r2 = 0
        L2a:
            if (r2 >= r1) goto L4b
            android.view.View r3 = r0.getChildAt(r2)
            java.lang.ref.WeakReference r4 = r6.U
            java.lang.Object r4 = r4.get()
            if (r3 != r4) goto L39
            goto L48
        L39:
            if (r7 == 0) goto L48
            java.util.HashMap r4 = r6.f3280b0
            int r5 = r3.getImportantForAccessibility()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.put(r3, r5)
        L48:
            int r2 = r2 + 1
            goto L2a
        L4b:
            if (r7 != 0) goto L50
            r7 = 0
            r6.f3280b0 = r7
        L50:
            return
    }

    public final void G() {
            r2 = this;
            java.lang.ref.WeakReference r0 = r2.U
            if (r0 == 0) goto L19
            r2.r()
            int r0 = r2.L
            r1 = 4
            if (r0 != r1) goto L19
            java.lang.ref.WeakReference r0 = r2.U
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto L19
            r0.requestLayout()
        L19:
            return
    }

    @Override // f2.a
    public final void c(f2.d r1) {
            r0 = this;
            r1 = 0
            r0.U = r1
            r0.M = r1
            return
    }

    @Override // f2.a
    public final void e() {
            r1 = this;
            r0 = 0
            r1.U = r0
            r1.M = r0
            return
    }

    @Override // f2.a
    public final boolean f(androidx.coordinatorlayout.widget.CoordinatorLayout r10, android.view.View r11, android.view.MotionEvent r12) {
            r9 = this;
            boolean r0 = r11.isShown()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Ld8
            boolean r0 = r9.K
            if (r0 != 0) goto Le
            goto Ld8
        Le:
            int r0 = r12.getActionMasked()
            r3 = 0
            r4 = -1
            if (r0 != 0) goto L21
            r9.Y = r4
            android.view.VelocityTracker r5 = r9.X
            if (r5 == 0) goto L21
            r5.recycle()
            r9.X = r3
        L21:
            android.view.VelocityTracker r5 = r9.X
            if (r5 != 0) goto L2b
            android.view.VelocityTracker r5 = android.view.VelocityTracker.obtain()
            r9.X = r5
        L2b:
            android.view.VelocityTracker r5 = r9.X
            r5.addMovement(r12)
            r5 = 2
            if (r0 == 0) goto L44
            if (r0 == r2) goto L39
            r11 = 3
            if (r0 == r11) goto L39
            goto L87
        L39:
            r9.f3278a0 = r1
            r9.Y = r4
            boolean r11 = r9.N
            if (r11 == 0) goto L87
            r9.N = r1
            return r1
        L44:
            float r6 = r12.getX()
            int r6 = (int) r6
            float r7 = r12.getY()
            int r7 = (int) r7
            r9.Z = r7
            int r7 = r9.L
            if (r7 == r5) goto L76
            java.lang.ref.WeakReference r7 = r9.V
            if (r7 == 0) goto L5f
            java.lang.Object r7 = r7.get()
            android.view.View r7 = (android.view.View) r7
            goto L60
        L5f:
            r7 = r3
        L60:
            if (r7 == 0) goto L76
            int r8 = r9.Z
            boolean r7 = r10.o(r7, r6, r8)
            if (r7 == 0) goto L76
            int r7 = r12.getActionIndex()
            int r7 = r12.getPointerId(r7)
            r9.Y = r7
            r9.f3278a0 = r2
        L76:
            int r7 = r9.Y
            if (r7 != r4) goto L84
            int r4 = r9.Z
            boolean r11 = r10.o(r11, r6, r4)
            if (r11 != 0) goto L84
            r11 = 1
            goto L85
        L84:
            r11 = 0
        L85:
            r9.N = r11
        L87:
            boolean r11 = r9.N
            if (r11 != 0) goto L96
            z2.e r11 = r9.M
            if (r11 == 0) goto L96
            boolean r11 = r11.p(r12)
            if (r11 == 0) goto L96
            return r2
        L96:
            java.lang.ref.WeakReference r11 = r9.V
            if (r11 == 0) goto La1
            java.lang.Object r11 = r11.get()
            r3 = r11
            android.view.View r3 = (android.view.View) r3
        La1:
            if (r0 != r5) goto Ld7
            if (r3 == 0) goto Ld7
            boolean r11 = r9.N
            if (r11 != 0) goto Ld7
            int r11 = r9.L
            if (r11 == r2) goto Ld7
            float r11 = r12.getX()
            int r11 = (int) r11
            float r0 = r12.getY()
            int r0 = (int) r0
            boolean r10 = r10.o(r3, r11, r0)
            if (r10 != 0) goto Ld7
            z2.e r10 = r9.M
            if (r10 == 0) goto Ld7
            int r10 = r9.Z
            float r10 = (float) r10
            float r11 = r12.getY()
            float r10 = r10 - r11
            float r10 = java.lang.Math.abs(r10)
            z2.e r11 = r9.M
            int r11 = r11.f10971b
            float r11 = (float) r11
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r10 <= 0) goto Ld7
            r1 = 1
        Ld7:
            return r1
        Ld8:
            r9.N = r2
            return r1
    }

    @Override // f2.a
    public final boolean g(androidx.coordinatorlayout.widget.CoordinatorLayout r11, android.view.View r12, int r13) {
            r10 = this;
            java.util.WeakHashMap r0 = r2.y0.f7923a
            boolean r0 = r2.h0.b(r11)
            r1 = 1
            if (r0 == 0) goto L12
            boolean r0 = r2.h0.b(r12)
            if (r0 != 0) goto L12
            r12.setFitsSystemWindows(r1)
        L12:
            java.lang.ref.WeakReference r0 = r10.U
            r2 = 3
            r3 = 0
            if (r0 != 0) goto Leb
            android.content.res.Resources r0 = r11.getResources()
            r4 = 2131100517(0x7f060365, float:1.7813418E38)
            int r0 = r0.getDimensionPixelSize(r4)
            r10.f3287g = r0
            int r0 = android.os.Build.VERSION.SDK_INT
            r4 = 29
            if (r0 < r4) goto L35
            boolean r4 = r10.f3294n
            if (r4 != 0) goto L35
            boolean r4 = r10.f3286f
            if (r4 != 0) goto L35
            r4 = 1
            goto L36
        L35:
            r4 = 0
        L36:
            boolean r5 = r10.f3295o
            if (r5 != 0) goto L51
            boolean r5 = r10.f3296p
            if (r5 != 0) goto L51
            boolean r5 = r10.f3297q
            if (r5 != 0) goto L51
            boolean r5 = r10.f3299s
            if (r5 != 0) goto L51
            boolean r5 = r10.f3300t
            if (r5 != 0) goto L51
            boolean r5 = r10.f3301u
            if (r5 != 0) goto L51
            if (r4 != 0) goto L51
            goto L8f
        L51:
            d.j0 r5 = new d.j0
            r5.<init>(r10, r4, r2)
            androidx.recyclerview.widget.l0 r4 = new androidx.recyclerview.widget.l0
            int r6 = r2.i0.f(r12)
            int r7 = r12.getPaddingTop()
            int r8 = r2.i0.e(r12)
            int r9 = r12.getPaddingBottom()
            r4.<init>()
            r4.f1802a = r6
            r4.f1803b = r7
            r4.f1804c = r8
            r4.f1805d = r9
            g4.b r6 = new g4.b
            r7 = 14
            r6.<init>(r5, r7, r4)
            r2.n0.u(r12, r6)
            boolean r4 = r2.k0.b(r12)
            if (r4 == 0) goto L87
            r2.l0.c(r12)
            goto L8f
        L87:
            m5.l r4 = new m5.l
            r4.<init>()
            r12.addOnAttachStateChangeListener(r4)
        L8f:
            c5.e r4 = new c5.e
            r4.<init>(r12)
            r5 = 30
            if (r0 < r5) goto La1
            r2.r1 r0 = new r2.r1
            r0.<init>(r4)
            com.nvidia.devtech.a.n(r12, r0)
            goto Lb8
        La1:
            r0 = 2131296865(0x7f090261, float:1.8211659E38)
            java.lang.Object r0 = r12.getTag(r0)
            r2.p1 r5 = new r2.p1
            r5.<init>(r12, r4)
            r4 = 2131296873(0x7f090269, float:1.8211675E38)
            r12.setTag(r4, r5)
            if (r0 != 0) goto Lb8
            r12.setOnApplyWindowInsetsListener(r5)
        Lb8:
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r12)
            r10.U = r0
            s5.g r0 = r10.f3289i
            if (r0 == 0) goto Ld8
            r2.h0.q(r12, r0)
            s5.g r0 = r10.f3289i
            float r4 = r10.H
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 != 0) goto Ld4
            float r4 = r2.n0.i(r12)
        Ld4:
            r0.l(r4)
            goto Ldf
        Ld8:
            android.content.res.ColorStateList r0 = r10.f3290j
            if (r0 == 0) goto Ldf
            r2.y0.r(r12, r0)
        Ldf:
            r10.D()
            int r0 = r2.h0.c(r12)
            if (r0 != 0) goto Leb
            r2.h0.s(r12, r1)
        Leb:
            z2.e r0 = r10.M
            if (r0 != 0) goto Lfc
            z2.e r0 = new z2.e
            android.content.Context r4 = r11.getContext()
            c5.b r5 = r10.f3284d0
            r0.<init>(r4, r11, r5)
            r10.M = r0
        Lfc:
            int r0 = r12.getTop()
            r11.q(r12, r13)
            int r13 = r11.getWidth()
            r10.S = r13
            int r11 = r11.getHeight()
            r10.T = r11
            int r11 = r12.getHeight()
            r10.R = r11
            int r13 = r10.T
            int r11 = r13 - r11
            int r4 = r10.f3303w
            if (r11 >= r4) goto L128
            boolean r11 = r10.f3298r
            if (r11 == 0) goto L124
            r10.R = r13
            goto L128
        L124:
            int r11 = r13 - r4
            r10.R = r11
        L128:
            int r11 = r10.R
            int r13 = r13 - r11
            int r11 = java.lang.Math.max(r3, r13)
            r10.D = r11
            int r11 = r10.T
            float r11 = (float) r11
            r13 = 1065353216(0x3f800000, float:1.0)
            float r4 = r10.F
            float r13 = r13 - r4
            float r13 = r13 * r11
            int r11 = (int) r13
            r10.E = r11
            r10.r()
            int r11 = r10.L
            if (r11 != r2) goto L14d
            int r11 = r10.w()
        L149:
            r2.y0.k(r12, r11)
            goto L170
        L14d:
            r13 = 6
            if (r11 != r13) goto L153
            int r11 = r10.E
            goto L149
        L153:
            boolean r13 = r10.I
            if (r13 == 0) goto L15d
            r13 = 5
            if (r11 != r13) goto L15d
            int r11 = r10.T
            goto L149
        L15d:
            r13 = 4
            if (r11 != r13) goto L163
            int r11 = r10.G
            goto L149
        L163:
            if (r11 == r1) goto L168
            r13 = 2
            if (r11 != r13) goto L170
        L168:
            int r11 = r12.getTop()
            int r0 = r0 - r11
            r2.y0.k(r12, r0)
        L170:
            int r11 = r10.L
            r10.E(r11, r3)
            java.lang.ref.WeakReference r11 = new java.lang.ref.WeakReference
            android.view.View r12 = u(r12)
            r11.<init>(r12)
            r10.V = r11
            java.util.ArrayList r11 = r10.W
            int r12 = r11.size()
            if (r12 > 0) goto L189
            return r1
        L189:
            java.lang.Object r11 = r11.get(r3)
            a2.a.v(r11)
            r11 = 0
            throw r11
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
            int r7 = r3.f3291k
            int r1 = r0.width
            int r6 = v(r6, r2, r7, r1)
            int r7 = r4.getPaddingTop()
            int r4 = r4.getPaddingBottom()
            int r4 = r4 + r7
            int r7 = r0.topMargin
            int r4 = r4 + r7
            int r7 = r0.bottomMargin
            int r4 = r4 + r7
            int r7 = r3.f3292l
            int r0 = r0.height
            int r4 = v(r8, r4, r7, r0)
            r5.measure(r6, r4)
            r4 = 1
            return r4
    }

    @Override // f2.a
    public final boolean i(android.view.View r3) {
            r2 = this;
            java.lang.ref.WeakReference r0 = r2.V
            r1 = 0
            if (r0 == 0) goto L12
            java.lang.Object r0 = r0.get()
            if (r3 != r0) goto L12
            int r3 = r2.L
            r0 = 3
            if (r3 != r0) goto L11
            goto L12
        L11:
            r1 = 1
        L12:
            return r1
    }

    @Override // f2.a
    public final void j(android.view.View r4, android.view.View r5, int r6, int[] r7, int r8) {
            r3 = this;
            r0 = 1
            if (r8 != r0) goto L4
            return
        L4:
            java.lang.ref.WeakReference r8 = r3.V
            if (r8 == 0) goto Lf
            java.lang.Object r8 = r8.get()
            android.view.View r8 = (android.view.View) r8
            goto L10
        Lf:
            r8 = 0
        L10:
            if (r5 == r8) goto L13
            return
        L13:
            int r8 = r4.getTop()
            int r1 = r8 - r6
            if (r6 <= 0) goto L40
            int r5 = r3.w()
            if (r1 >= r5) goto L31
            int r5 = r3.w()
            int r8 = r8 - r5
            r7[r0] = r8
            int r5 = -r8
            r2.y0.k(r4, r5)
            r5 = 3
            r3.A(r5)
            goto L6c
        L31:
            boolean r5 = r3.K
            if (r5 != 0) goto L36
            return
        L36:
            r7[r0] = r6
            int r5 = -r6
            r2.y0.k(r4, r5)
            r3.A(r0)
            goto L6c
        L40:
            if (r6 >= 0) goto L6c
            r2 = -1
            boolean r5 = r5.canScrollVertically(r2)
            if (r5 != 0) goto L6c
            int r5 = r3.G
            if (r1 <= r5) goto L5e
            boolean r1 = r3.I
            if (r1 == 0) goto L52
            goto L5e
        L52:
            int r8 = r8 - r5
            r7[r0] = r8
            int r5 = -r8
            r2.y0.k(r4, r5)
            r5 = 4
            r3.A(r5)
            goto L6c
        L5e:
            boolean r5 = r3.K
            if (r5 != 0) goto L63
            return
        L63:
            r7[r0] = r6
            int r5 = -r6
            r2.y0.k(r4, r5)
            r3.A(r0)
        L6c:
            int r4 = r4.getTop()
            r3.t(r4)
            r3.O = r6
            r3.P = r0
            return
    }

    @Override // f2.a
    public final void k(androidx.coordinatorlayout.widget.CoordinatorLayout r1, android.view.View r2, int r3, int r4, int r5, int[] r6) {
            r0 = this;
            return
    }

    @Override // f2.a
    public final void m(android.view.View r6, android.os.Parcelable r7) {
            r5 = this;
            c5.c r7 = (c5.c) r7
            int r6 = r5.f3277a
            r0 = 1
            r1 = 2
            r2 = 4
            if (r6 != 0) goto La
            goto L34
        La:
            r3 = -1
            if (r6 == r3) goto L11
            r4 = r6 & 1
            if (r4 != r0) goto L15
        L11:
            int r4 = r7.f2717v
            r5.f3285e = r4
        L15:
            if (r6 == r3) goto L1b
            r4 = r6 & 2
            if (r4 != r1) goto L1f
        L1b:
            boolean r4 = r7.f2718w
            r5.f3279b = r4
        L1f:
            if (r6 == r3) goto L25
            r4 = r6 & 4
            if (r4 != r2) goto L29
        L25:
            boolean r4 = r7.f2719x
            r5.I = r4
        L29:
            if (r6 == r3) goto L30
            r3 = 8
            r6 = r6 & r3
            if (r6 != r3) goto L34
        L30:
            boolean r6 = r7.f2720y
            r5.J = r6
        L34:
            int r6 = r7.f2716u
            if (r6 == r0) goto L3e
            if (r6 != r1) goto L3b
            goto L3e
        L3b:
            r5.L = r6
            goto L40
        L3e:
            r5.L = r2
        L40:
            return
    }

    @Override // f2.a
    public final android.os.Parcelable n(android.view.View r2) {
            r1 = this;
            c5.c r2 = new c5.c
            android.view.AbsSavedState r0 = android.view.View.BaseSavedState.EMPTY_STATE
            r2.<init>(r0, r1)
            return r2
    }

    @Override // f2.a
    public final boolean o(android.view.View r1, int r2, int r3) {
            r0 = this;
            r1 = 0
            r0.O = r1
            r0.P = r1
            r2 = r2 & 2
            if (r2 == 0) goto La
            r1 = 1
        La:
            return r1
    }

    @Override // f2.a
    public final void p(android.view.View r4, android.view.View r5, int r6) {
            r3 = this;
            int r6 = r4.getTop()
            int r0 = r3.w()
            r1 = 3
            if (r6 != r0) goto Lf
            r3.A(r1)
            return
        Lf:
            java.lang.ref.WeakReference r6 = r3.V
            if (r6 == 0) goto Lb5
            java.lang.Object r6 = r6.get()
            if (r5 != r6) goto Lb5
            boolean r5 = r3.P
            if (r5 != 0) goto L1f
            goto Lb5
        L1f:
            int r5 = r3.O
            r6 = 6
            if (r5 <= 0) goto L34
            boolean r5 = r3.f3279b
            if (r5 == 0) goto L2a
            goto Laf
        L2a:
            int r5 = r4.getTop()
            int r0 = r3.E
            if (r5 <= r0) goto Laf
            goto Lae
        L34:
            boolean r5 = r3.I
            if (r5 == 0) goto L55
            android.view.VelocityTracker r5 = r3.X
            if (r5 != 0) goto L3e
            r5 = 0
            goto L4d
        L3e:
            r0 = 1000(0x3e8, float:1.401E-42)
            float r2 = r3.f3281c
            r5.computeCurrentVelocity(r0, r2)
            android.view.VelocityTracker r5 = r3.X
            int r0 = r3.Y
            float r5 = r5.getYVelocity(r0)
        L4d:
            boolean r5 = r3.B(r4, r5)
            if (r5 == 0) goto L55
            r1 = 5
            goto Laf
        L55:
            int r5 = r3.O
            r0 = 4
            if (r5 != 0) goto L93
            int r5 = r4.getTop()
            boolean r2 = r3.f3279b
            if (r2 == 0) goto L74
            int r6 = r3.D
            int r6 = r5 - r6
            int r6 = java.lang.Math.abs(r6)
            int r2 = r3.G
            int r5 = r5 - r2
            int r5 = java.lang.Math.abs(r5)
            if (r6 >= r5) goto L97
            goto Laf
        L74:
            int r2 = r3.E
            if (r5 >= r2) goto L83
            int r0 = r3.G
            int r0 = r5 - r0
            int r0 = java.lang.Math.abs(r0)
            if (r5 >= r0) goto Lae
            goto Laf
        L83:
            int r1 = r5 - r2
            int r1 = java.lang.Math.abs(r1)
            int r2 = r3.G
            int r5 = r5 - r2
            int r5 = java.lang.Math.abs(r5)
            if (r1 >= r5) goto L97
            goto Lae
        L93:
            boolean r5 = r3.f3279b
            if (r5 == 0) goto L99
        L97:
            r1 = 4
            goto Laf
        L99:
            int r5 = r4.getTop()
            int r1 = r3.E
            int r1 = r5 - r1
            int r1 = java.lang.Math.abs(r1)
            int r2 = r3.G
            int r5 = r5 - r2
            int r5 = java.lang.Math.abs(r5)
            if (r1 >= r5) goto L97
        Lae:
            r1 = 6
        Laf:
            r5 = 0
            r3.C(r4, r1, r5)
            r3.P = r5
        Lb5:
            return
    }

    @Override // f2.a
    public final boolean q(android.view.View r6, android.view.MotionEvent r7) {
            r5 = this;
            boolean r0 = r6.isShown()
            if (r0 != 0) goto L8
            r6 = 0
            return r6
        L8:
            int r0 = r7.getActionMasked()
            int r1 = r5.L
            r2 = 1
            if (r1 != r2) goto L14
            if (r0 != 0) goto L14
            return r2
        L14:
            z2.e r3 = r5.M
            if (r3 == 0) goto L21
            boolean r4 = r5.K
            if (r4 != 0) goto L1e
            if (r1 != r2) goto L21
        L1e:
            r3.j(r7)
        L21:
            if (r0 != 0) goto L30
            r1 = -1
            r5.Y = r1
            android.view.VelocityTracker r1 = r5.X
            if (r1 == 0) goto L30
            r1.recycle()
            r1 = 0
            r5.X = r1
        L30:
            android.view.VelocityTracker r1 = r5.X
            if (r1 != 0) goto L3a
            android.view.VelocityTracker r1 = android.view.VelocityTracker.obtain()
            r5.X = r1
        L3a:
            android.view.VelocityTracker r1 = r5.X
            r1.addMovement(r7)
            z2.e r1 = r5.M
            if (r1 == 0) goto L72
            boolean r1 = r5.K
            if (r1 != 0) goto L4b
            int r1 = r5.L
            if (r1 != r2) goto L72
        L4b:
            r1 = 2
            if (r0 != r1) goto L72
            boolean r0 = r5.N
            if (r0 != 0) goto L72
            int r0 = r5.Z
            float r0 = (float) r0
            float r1 = r7.getY()
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            z2.e r1 = r5.M
            int r3 = r1.f10971b
            float r3 = (float) r3
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L72
            int r0 = r7.getActionIndex()
            int r7 = r7.getPointerId(r0)
            r1.b(r6, r7)
        L72:
            boolean r6 = r5.N
            r6 = r6 ^ r2
            return r6
    }

    public final void r() {
            r2 = this;
            int r0 = r2.s()
            boolean r1 = r2.f3279b
            if (r1 == 0) goto L14
            int r1 = r2.T
            int r1 = r1 - r0
            int r0 = r2.D
            int r0 = java.lang.Math.max(r1, r0)
            r2.G = r0
            goto L19
        L14:
            int r1 = r2.T
            int r1 = r1 - r0
            r2.G = r1
        L19:
            return
    }

    public final int s() {
            r3 = this;
            boolean r0 = r3.f3286f
            if (r0 == 0) goto L1d
            int r0 = r3.f3287g
            int r1 = r3.T
            int r2 = r3.S
            int r2 = r2 * 9
            int r2 = r2 / 16
            int r1 = r1 - r2
            int r0 = java.lang.Math.max(r0, r1)
            int r1 = r3.R
            int r0 = java.lang.Math.min(r0, r1)
            int r1 = r3.f3302v
            int r0 = r0 + r1
            return r0
        L1d:
            boolean r0 = r3.f3294n
            if (r0 != 0) goto L33
            boolean r0 = r3.f3295o
            if (r0 != 0) goto L33
            int r0 = r3.f3293m
            if (r0 <= 0) goto L33
            int r1 = r3.f3285e
            int r2 = r3.f3288h
            int r0 = r0 + r2
            int r0 = java.lang.Math.max(r1, r0)
            return r0
        L33:
            int r0 = r3.f3285e
            int r1 = r3.f3302v
            int r0 = r0 + r1
            return r0
    }

    public final void t(int r3) {
            r2 = this;
            java.lang.ref.WeakReference r0 = r2.U
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto L31
            java.util.ArrayList r0 = r2.W
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L31
            int r1 = r2.G
            if (r3 > r1) goto L20
            int r3 = r2.w()
            if (r1 != r3) goto L1d
            goto L20
        L1d:
            r2.w()
        L20:
            int r3 = r0.size()
            if (r3 > 0) goto L27
            goto L31
        L27:
            r3 = 0
            java.lang.Object r3 = r0.get(r3)
            a2.a.v(r3)
            r3 = 0
            throw r3
        L31:
            return
    }

    public final int w() {
            r2 = this;
            boolean r0 = r2.f3279b
            if (r0 == 0) goto L7
            int r0 = r2.D
            goto L15
        L7:
            int r0 = r2.C
            boolean r1 = r2.f3298r
            if (r1 == 0) goto Lf
            r1 = 0
            goto L11
        Lf:
            int r1 = r2.f3303w
        L11:
            int r0 = java.lang.Math.max(r0, r1)
        L15:
            return r0
    }

    public final int x(int r3) {
            r2 = this;
            r0 = 3
            if (r3 == r0) goto L21
            r0 = 4
            if (r3 == r0) goto L1e
            r0 = 5
            if (r3 == r0) goto L1b
            r0 = 6
            if (r3 != r0) goto Lf
            int r3 = r2.E
            return r3
        Lf:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Invalid state to get top offset: "
            java.lang.String r3 = a2.a.k(r1, r3)
            r0.<init>(r3)
            throw r0
        L1b:
            int r3 = r2.T
            return r3
        L1e:
            int r3 = r2.G
            return r3
        L21:
            int r3 = r2.w()
            return r3
    }

    public final void y(int r2) {
            r1 = this;
            r0 = -1
            if (r2 != r0) goto Lb
            boolean r2 = r1.f3286f
            if (r2 != 0) goto L1f
            r2 = 1
            r1.f3286f = r2
            goto L1c
        Lb:
            boolean r0 = r1.f3286f
            if (r0 != 0) goto L13
            int r0 = r1.f3285e
            if (r0 == r2) goto L1f
        L13:
            r0 = 0
            r1.f3286f = r0
            int r2 = java.lang.Math.max(r0, r2)
            r1.f3285e = r2
        L1c:
            r1.G()
        L1f:
            return
    }

    public final void z(int r5) {
            r4 = this;
            r0 = 1
            if (r5 == r0) goto L6c
            r1 = 2
            if (r5 != r1) goto L7
            goto L6c
        L7:
            boolean r0 = r4.I
            r1 = 5
            if (r0 != 0) goto L22
            if (r5 != r1) goto L22
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot set state: "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            java.lang.String r0 = "BottomSheetBehavior"
            android.util.Log.w(r0, r5)
            return
        L22:
            r0 = 6
            if (r5 != r0) goto L33
            boolean r0 = r4.f3279b
            if (r0 == 0) goto L33
            int r0 = r4.x(r5)
            int r2 = r4.D
            if (r0 > r2) goto L33
            r0 = 3
            goto L34
        L33:
            r0 = r5
        L34:
            java.lang.ref.WeakReference r2 = r4.U
            if (r2 == 0) goto L68
            java.lang.Object r2 = r2.get()
            if (r2 != 0) goto L3f
            goto L68
        L3f:
            java.lang.ref.WeakReference r5 = r4.U
            java.lang.Object r5 = r5.get()
            android.view.View r5 = (android.view.View) r5
            androidx.activity.g r2 = new androidx.activity.g
            r2.<init>(r0, r1, r4, r5)
            android.view.ViewParent r0 = r5.getParent()
            if (r0 == 0) goto L64
            boolean r0 = r0.isLayoutRequested()
            if (r0 == 0) goto L64
            java.util.WeakHashMap r0 = r2.y0.f7923a
            boolean r0 = r2.k0.b(r5)
            if (r0 == 0) goto L64
            r5.post(r2)
            goto L6b
        L64:
            r2.run()
            goto L6b
        L68:
            r4.A(r5)
        L6b:
            return
        L6c:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "STATE_"
            r2.<init>(r3)
            if (r5 != r0) goto L7a
            java.lang.String r5 = "DRAGGING"
            goto L7c
        L7a:
            java.lang.String r5 = "SETTLING"
        L7c:
            java.lang.String r0 = " should not be set externally."
            java.lang.String r5 = a2.a.q(r2, r5, r0)
            r1.<init>(r5)
            throw r1
    }
}
