package androidx.compose.ui.platform;

/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"ViewConstructor", "VisibleForTests"})
public final class AndroidComposeView extends android.view.ViewGroup implements g1.j1, g1.p1, b1.y, androidx.lifecycle.f {
    public static java.lang.Class H0;
    public static java.lang.reflect.Method I0;
    public final androidx.compose.ui.platform.AndroidComposeView A;
    public final androidx.activity.f A0;
    public final i1.l B;
    public final androidx.activity.b B0;
    public final androidx.compose.ui.platform.h0 C;
    public boolean C0;
    public final o0.h D;
    public final r.j0 D0;
    public final java.util.ArrayList E;
    public final androidx.compose.ui.platform.y0 E0;
    public java.util.ArrayList F;
    public boolean F0;
    public boolean G;
    public final androidx.compose.ui.platform.u G0;
    public final b1.e H;
    public final a0.a0 I;
    public i7.c J;
    public final o0.a K;
    public boolean L;
    public final androidx.compose.ui.platform.m M;
    public final androidx.compose.ui.platform.l N;
    public final g1.l1 O;
    public boolean P;
    public androidx.compose.ui.platform.x0 Q;
    public androidx.compose.ui.platform.k1 R;
    public w1.a S;
    public boolean T;
    public final g1.t0 U;
    public final androidx.compose.ui.platform.w0 V;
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
    public final androidx.compose.ui.platform.o f868j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final androidx.compose.ui.platform.p f869k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final androidx.compose.ui.platform.q f870l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final q1.q f871m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final q1.a0 f872n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final androidx.compose.ui.platform.n1 f873o0;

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
    public final androidx.compose.ui.platform.n1 f884v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final q0.g f885w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public android.view.MotionEvent f886w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final androidx.compose.ui.platform.q2 f887x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public long f888x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final d.g0 f889y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.r4 f890y0;
    public final g1.i0 z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final d0.h f891z0;

    static {
            return
    }

    public AndroidComposeView(android.content.Context r12) {
            r11 = this;
            r11.<init>(r12)
            long r0 = r0.c.f7785d
            r11.f877s = r0
            r0 = 1
            r11.f879t = r0
            g1.k0 r1 = new g1.k0
            r1.<init>()
            r11.f881u = r1
            w1.c r1 = s4.h.a(r12)
            r11.f883v = r1
            i1.h r1 = new i1.h
            androidx.compose.ui.platform.t r2 = androidx.compose.ui.platform.t.f1091v
            androidx.compose.ui.platform.t r3 = androidx.compose.ui.platform.t.M
            r4 = 0
            r1.<init>(r4, r2, r3)
            q0.g r2 = new q0.g
            androidx.compose.ui.platform.s r3 = new androidx.compose.ui.platform.s
            r3.<init>(r11, r0)
            r2.<init>(r3)
            r11.f885w = r2
            androidx.compose.ui.platform.q2 r2 = new androidx.compose.ui.platform.q2
            r2.<init>()
            r11.f887x = r2
            androidx.compose.ui.platform.s r2 = new androidx.compose.ui.platform.s
            r3 = 2
            r2.<init>(r11, r3)
            androidx.compose.ui.input.key.OnKeyEventElement r5 = new androidx.compose.ui.input.key.OnKeyEventElement
            r5.<init>(r2)
            androidx.compose.ui.input.rotary.OnRotaryScrollEventElement r2 = new androidx.compose.ui.input.rotary.OnRotaryScrollEventElement
            r2.<init>()
            d.g0 r6 = new d.g0
            r7 = 9
            r8 = 0
            r6.<init>(r7, r8)
            r11.f889y = r6
            g1.i0 r6 = new g1.i0
            r7 = 3
            r6.<init>(r4, r7)
            e1.l0 r9 = e1.l0.f4117a
            r6.L(r9)
            w1.b r9 = r11.getDensity()
            java.lang.String r10 = "value"
            v4.d.m(r9, r10)
            w1.b r10 = r6.G
            boolean r10 = v4.d.c(r10, r9)
            if (r10 != 0) goto L7b
            r6.G = r9
            r6.s()
            g1.i0 r9 = r6.k()
            if (r9 == 0) goto L78
            r9.p()
        L78:
            r6.r()
        L7b:
            n0.o r1 = a2.a.b(r1, r2)
            q0.e r2 = r11.getFocusOwner()
            q0.g r2 = (q0.g) r2
            androidx.compose.ui.focus.FocusOwnerImpl$modifier$1 r2 = r2.f7352c
            n0.o r1 = r1.c(r2)
            n0.o r1 = r1.c(r5)
            r6.M(r1)
            r11.z = r6
            r11.A = r11
            i1.l r1 = new i1.l
            g1.i0 r2 = r11.getRoot()
            r1.<init>(r2)
            r11.B = r1
            androidx.compose.ui.platform.h0 r1 = new androidx.compose.ui.platform.h0
            r1.<init>(r11)
            r11.C = r1
            o0.h r2 = new o0.h
            r2.<init>()
            r11.D = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r11.E = r2
            b1.e r2 = new b1.e
            r2.<init>()
            r11.H = r2
            a0.a0 r2 = new a0.a0
            g1.i0 r5 = r11.getRoot()
            r2.<init>(r5)
            r11.I = r2
            androidx.compose.ui.platform.t r2 = androidx.compose.ui.platform.t.f1089t
            r11.J = r2
            boolean r2 = a()
            if (r2 == 0) goto Ldc
            o0.a r2 = new o0.a
            o0.h r5 = r11.getAutofillTree()
            r2.<init>(r11, r5)
            goto Ldd
        Ldc:
            r2 = r8
        Ldd:
            r11.K = r2
            androidx.compose.ui.platform.m r2 = new androidx.compose.ui.platform.m
            r2.<init>(r12)
            r11.M = r2
            androidx.compose.ui.platform.l r2 = new androidx.compose.ui.platform.l
            r2.<init>()
            java.lang.String r5 = "accessibility"
            java.lang.Object r5 = r12.getSystemService(r5)
            java.lang.String r6 = "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager"
            v4.d.k(r5, r6)
            android.view.accessibility.AccessibilityManager r5 = (android.view.accessibility.AccessibilityManager) r5
            r11.N = r2
            g1.l1 r2 = new g1.l1
            androidx.compose.ui.platform.s r5 = new androidx.compose.ui.platform.s
            r5.<init>(r11, r7)
            r2.<init>(r5)
            r11.O = r2
            g1.t0 r2 = new g1.t0
            g1.i0 r5 = r11.getRoot()
            r2.<init>(r5)
            r11.U = r2
            androidx.compose.ui.platform.w0 r2 = new androidx.compose.ui.platform.w0
            android.view.ViewConfiguration r5 = android.view.ViewConfiguration.get(r12)
            java.lang.String r6 = "get(context)"
            v4.d.l(r5, r6)
            r2.<init>(r5)
            r11.V = r2
            r2 = 2147483647(0x7fffffff, float:NaN)
            long r5 = a6.b.c(r2, r2)
            r11.W = r5
            int[] r2 = new int[]{r4, r4}
            r11.f859a0 = r2
            r2 = 16
            float[] r5 = new float[r2]
            r5 = {x0298: FILL_ARRAY_DATA , data: [1065353216, 0, 0, 0, 0, 1065353216, 0, 0, 0, 0, 1065353216, 0, 0, 0, 0, 1065353216} // fill-array
            r11.f860b0 = r5
            float[] r5 = new float[r2]
            r5 = {x02bc: FILL_ARRAY_DATA , data: [1065353216, 0, 0, 0, 0, 1065353216, 0, 0, 0, 0, 1065353216, 0, 0, 0, 0, 1065353216} // fill-array
            r11.f861c0 = r5
            r5 = -1
            r11.f862d0 = r5
            long r5 = r0.c.f7784c
            r11.f864f0 = r5
            r11.f865g0 = r0
            c0.v2 r5 = c0.v2.f2645a
            c0.m1 r6 = c0.e0.z(r8, r5)
            r11.f866h0 = r6
            androidx.compose.ui.platform.o r6 = new androidx.compose.ui.platform.o
            r6.<init>(r11)
            r11.f868j0 = r6
            androidx.compose.ui.platform.p r6 = new androidx.compose.ui.platform.p
            r6.<init>(r11)
            r11.f869k0 = r6
            androidx.compose.ui.platform.q r6 = new androidx.compose.ui.platform.q
            r6.<init>(r11)
            r11.f870l0 = r6
            q1.q r6 = new q1.q
            s.t r7 = new s.t
            r8 = 7
            r7.<init>(r8, r11)
            r6.<init>(r7)
            r11.f871m0 = r6
            q1.q r6 = r11.getPlatformTextInputPluginRegistry()
            q1.b r7 = q1.b.f7376a
            r6.getClass()
            l0.v r8 = r6.f7408b
            java.lang.Object r9 = r8.get(r7)
            q1.p r9 = (q1.p) r9
            if (r9 != 0) goto L1a2
            q1.o r9 = new q1.o
            r9.<init>()
            i7.e r10 = r6.f7407a
            java.lang.Object r9 = r10.invoke(r7, r9)
            java.lang.String r10 = "null cannot be cast to non-null type T of androidx.compose.ui.text.input.PlatformTextInputPluginRegistryImpl.instantiateAdapter"
            v4.d.k(r9, r10)
            q1.l r9 = (q1.l) r9
            q1.p r10 = new q1.p
            r10.<init>(r6, r9)
            r8.put(r7, r10)
            r9 = r10
        L1a2:
            int r6 = r9.a()
            int r6 = r6 + r0
            c0.m1 r7 = r9.f7405b
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r7.a(r6)
            q1.l r6 = r9.f7404a
            java.lang.String r7 = "adapter"
            v4.d.m(r6, r7)
            q1.a r6 = (q1.a) r6
            q1.a0 r6 = r6.f7374a
            r11.f872n0 = r6
            androidx.compose.ui.platform.n1 r6 = new androidx.compose.ui.platform.n1
            r6.<init>()
            r11.f873o0 = r6
            p1.f r6 = a6.b.l(r12)
            c0.c2 r7 = c0.c2.f2427a
            c0.m1 r6 = c0.e0.z(r6, r7)
            r11.f874p0 = r6
            android.content.res.Resources r6 = r12.getResources()
            android.content.res.Configuration r6 = r6.getConfiguration()
            java.lang.String r7 = "context.resources.configuration"
            v4.d.l(r6, r7)
            int r8 = android.os.Build.VERSION.SDK_INT
            r9 = 31
            if (r8 < r9) goto L1e8
            int r6 = androidx.compose.ui.platform.n.a(r6)
            goto L1e9
        L1e8:
            r6 = 0
        L1e9:
            r11.f875q0 = r6
            android.content.res.Resources r12 = r12.getResources()
            android.content.res.Configuration r12 = r12.getConfiguration()
            v4.d.l(r12, r7)
            int r12 = r12.getLayoutDirection()
            w1.i r6 = w1.i.f9613s
            if (r12 == 0) goto L203
            if (r12 == r0) goto L201
            goto L203
        L201:
            w1.i r6 = w1.i.f9614t
        L203:
            c0.m1 r12 = c0.e0.z(r6, r5)
            r11.f876r0 = r12
            j6.d r12 = new j6.d
            r12.<init>()
            r11.f878s0 = r12
            y0.c r12 = new y0.c
            boolean r5 = r11.isInTouchMode()
            if (r5 == 0) goto L219
            r3 = 1
        L219:
            r12.<init>(r3)
            r11.f880t0 = r12
            f1.e r12 = new f1.e
            r12.<init>(r11)
            r11.f882u0 = r12
            androidx.compose.ui.platform.n1 r12 = new androidx.compose.ui.platform.n1
            r12.<init>()
            r11.f884v0 = r12
            com.google.android.gms.internal.measurement.r4 r12 = new com.google.android.gms.internal.measurement.r4
            r3 = 4
            r12.<init>(r3)
            r11.f890y0 = r12
            d0.h r12 = new d0.h
            i7.a[] r3 = new i7.a[r2]
            r12.<init>()
            r12.f3807s = r3
            r12.f3809u = r4
            r11.f891z0 = r12
            androidx.activity.f r12 = new androidx.activity.f
            r3 = 5
            r12.<init>(r3, r11)
            r11.A0 = r12
            androidx.activity.b r12 = new androidx.activity.b
            r3 = 6
            r12.<init>(r3, r11)
            r11.B0 = r12
            r.j0 r12 = new r.j0
            r12.<init>(r2, r11)
            r11.D0 = r12
            r12 = 29
            if (r8 < r12) goto L262
            androidx.compose.ui.platform.a1 r2 = new androidx.compose.ui.platform.a1
            r2.<init>()
            goto L267
        L262:
            androidx.compose.ui.platform.z0 r2 = new androidx.compose.ui.platform.z0
            r2.<init>()
        L267:
            r11.E0 = r2
            r11.setWillNotDraw(r4)
            r11.setFocusable(r0)
            r2 = 26
            if (r8 < r2) goto L278
            androidx.compose.ui.platform.l0 r2 = androidx.compose.ui.platform.l0.f1034a
            r2.a(r11, r0, r4)
        L278:
            r11.setFocusableInTouchMode(r0)
            r11.setClipChildren(r4)
            r2.y0.p(r11, r1)
            g1.i0 r0 = r11.getRoot()
            r0.b(r11)
            if (r8 < r12) goto L28f
            androidx.compose.ui.platform.j0 r12 = androidx.compose.ui.platform.j0.f1022a
            r12.a(r11)
        L28f:
            androidx.compose.ui.platform.u r12 = new androidx.compose.ui.platform.u
            r12.<init>(r11)
            r11.G0 = r12
            return
    }

    public static boolean a() {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 < r1) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    public static void e(android.view.ViewGroup r4) {
            int r0 = r4.getChildCount()
            r1 = 0
        L5:
            if (r1 >= r0) goto L21
            android.view.View r2 = r4.getChildAt(r1)
            boolean r3 = r2 instanceof androidx.compose.ui.platform.AndroidComposeView
            if (r3 == 0) goto L15
            androidx.compose.ui.platform.AndroidComposeView r2 = (androidx.compose.ui.platform.AndroidComposeView) r2
            r2.u()
            goto L1e
        L15:
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L1e
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            e(r2)
        L1e:
            int r1 = r1 + 1
            goto L5
        L21:
            return
    }

    public static y6.e g(int r3) {
            int r0 = android.view.View.MeasureSpec.getMode(r3)
            int r3 = android.view.View.MeasureSpec.getSize(r3)
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = 0
            if (r0 == r1) goto L38
            if (r0 == 0) goto L27
            r1 = 1073741824(0x40000000, float:2.0)
            if (r0 != r1) goto L21
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            y6.e r1 = new y6.e
            r1.<init>(r0, r3)
            goto L45
        L21:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            r3.<init>()
            throw r3
        L27:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r0 = 2147483647(0x7fffffff, float:NaN)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            y6.e r1 = new y6.e
            r1.<init>(r3, r0)
            goto L45
        L38:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            y6.e r1 = new y6.e
            r1.<init>(r0, r3)
        L45:
            return r1
    }

    public static /* synthetic */ void getFontLoader$annotations() {
            return
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
            return
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
            return
    }

    public static android.view.View k(android.view.View r4, int r5) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 >= r1) goto L45
            r0 = 0
            java.lang.Class[] r1 = new java.lang.Class[r0]
            java.lang.Class<android.view.View> r2 = android.view.View.class
            java.lang.String r3 = "getAccessibilityViewId"
            java.lang.reflect.Method r1 = r2.getDeclaredMethod(r3, r1)
            r2 = 1
            r1.setAccessible(r2)
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.Object r1 = r1.invoke(r4, r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
            boolean r1 = v4.d.c(r1, r2)
            if (r1 == 0) goto L26
            return r4
        L26:
            boolean r1 = r4 instanceof android.view.ViewGroup
            if (r1 == 0) goto L45
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            int r1 = r4.getChildCount()
        L30:
            if (r0 >= r1) goto L45
            android.view.View r2 = r4.getChildAt(r0)
            java.lang.String r3 = "currentView.getChildAt(i)"
            v4.d.l(r2, r3)
            android.view.View r2 = k(r2, r5)
            if (r2 == 0) goto L42
            return r2
        L42:
            int r0 = r0 + 1
            goto L30
        L45:
            r4 = 0
            return r4
    }

    public static void m(g1.i0 r3) {
            r3.r()
            d0.h r3 = r3.m()
            int r0 = r3.f3809u
            if (r0 <= 0) goto L19
            java.lang.Object[] r3 = r3.f3807s
            r1 = 0
        Le:
            r2 = r3[r1]
            g1.i0 r2 = (g1.i0) r2
            m(r2)
            int r1 = r1 + 1
            if (r1 < r0) goto Le
        L19:
            return
    }

    public static boolean o(android.view.MotionEvent r2) {
            float r0 = r2.getX()
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L42
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L42
            float r0 = r2.getY()
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L42
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L42
            float r0 = r2.getRawX()
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L42
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L42
            float r2 = r2.getRawY()
            boolean r0 = java.lang.Float.isInfinite(r2)
            if (r0 != 0) goto L42
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L42
            r2 = 0
            goto L43
        L42:
            r2 = 1
        L43:
            return r2
    }

    private void setFontFamilyResolver(p1.d r2) {
            r1 = this;
            c0.m1 r0 = r1.f874p0
            r0.a(r2)
            return
    }

    private void setLayoutDirection(w1.i r2) {
            r1 = this;
            c0.m1 r0 = r1.f876r0
            r0.a(r2)
            return
    }

    private final void setViewTreeOwners(androidx.compose.ui.platform.r r2) {
            r1 = this;
            c0.m1 r0 = r1.f866h0
            r0.a(r2)
            return
    }

    public final boolean A(g1.g1 r5) {
            r4 = this;
            java.lang.String r0 = "layer"
            v4.d.m(r5, r0)
            androidx.compose.ui.platform.k1 r0 = r4.R
            com.google.android.gms.internal.measurement.r4 r1 = r4.f890y0
            if (r0 == 0) goto L25
            boolean r0 = androidx.compose.ui.platform.k2.K
            if (r0 != 0) goto L25
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 23
            if (r0 >= r2) goto L25
            r1.d()
            java.lang.Object r0 = r1.f3123t
            d0.h r0 = (d0.h) r0
            int r0 = r0.f3809u
            r2 = 10
            if (r0 >= r2) goto L23
            goto L25
        L23:
            r0 = 0
            goto L26
        L25:
            r0 = 1
        L26:
            if (r0 == 0) goto L3b
            r1.d()
            java.lang.Object r2 = r1.f3123t
            d0.h r2 = (d0.h) r2
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            java.lang.Object r1 = r1.f3124u
            java.lang.ref.ReferenceQueue r1 = (java.lang.ref.ReferenceQueue) r1
            r3.<init>(r5, r1)
            r2.b(r3)
        L3b:
            return r0
    }

    public final void B(i7.a r3) {
            r2 = this;
            java.lang.String r0 = "listener"
            v4.d.m(r3, r0)
            d0.h r0 = r2.f891z0
            boolean r1 = r0.h(r3)
            if (r1 != 0) goto L10
            r0.b(r3)
        L10:
            return
    }

    public final void C(g1.i0 r5) {
            r4 = this;
            boolean r0 = r4.isLayoutRequested()
            if (r0 != 0) goto L5d
            boolean r0 = r4.isAttachedToWindow()
            if (r0 == 0) goto L5d
            if (r5 == 0) goto L49
        Le:
            if (r5 == 0) goto L3f
            int r0 = r5.Z
            r1 = 1
            if (r0 != r1) goto L3f
            boolean r0 = r4.T
            if (r0 != 0) goto L3a
            g1.i0 r0 = r5.k()
            if (r0 == 0) goto L3f
            g1.x0 r0 = r0.P
            g1.v r0 = r0.f4608b
            long r0 = r0.f4111v
            int r2 = w1.a.f(r0)
            int r3 = w1.a.h(r0)
            if (r2 != r3) goto L3a
            int r2 = w1.a.e(r0)
            int r0 = w1.a.g(r0)
            if (r2 != r0) goto L3a
            goto L3f
        L3a:
            g1.i0 r5 = r5.k()
            goto Le
        L3f:
            g1.i0 r0 = r4.getRoot()
            if (r5 != r0) goto L49
            r4.requestLayout()
            return
        L49:
            int r5 = r4.getWidth()
            if (r5 == 0) goto L5a
            int r5 = r4.getHeight()
            if (r5 != 0) goto L56
            goto L5a
        L56:
            r4.invalidate()
            goto L5d
        L5a:
            r4.requestLayout()
        L5d:
            return
    }

    public final long D(long r4) {
            r3 = this;
            r3.z()
            float r0 = r0.c.c(r4)
            long r1 = r3.f864f0
            float r1 = r0.c.c(r1)
            float r0 = r0 - r1
            float r4 = r0.c.d(r4)
            long r1 = r3.f864f0
            float r5 = r0.c.d(r1)
            float r4 = r4 - r5
            float[] r5 = r3.f861c0
            long r0 = s7.z.f(r0, r4)
            long r4 = s0.z.d(r5, r0)
            return r4
    }

    public final int E(android.view.MotionEvent r7) {
            r6 = this;
            boolean r0 = r6.F0
            r1 = 0
            if (r0 == 0) goto L1a
            r6.F0 = r1
            int r0 = r7.getMetaState()
            androidx.compose.ui.platform.q2 r2 = r6.f887x
            r2.getClass()
            b1.x r2 = new b1.x
            r2.<init>(r0)
            c0.m1 r0 = androidx.compose.ui.platform.q2.f1066b
            r0.a(r2)
        L1a:
            b1.e r0 = r6.H
            b1.t r2 = r0.a(r7, r6)
            a0.a0 r3 = r6.I
            if (r2 == 0) goto L72
            java.util.List r1 = r2.f2230a
            int r4 = r1.size()
            java.util.ListIterator r1 = r1.listIterator(r4)
        L2e:
            boolean r4 = r1.hasPrevious()
            if (r4 == 0) goto L40
            java.lang.Object r4 = r1.previous()
            r5 = r4
            b1.u r5 = (b1.u) r5
            boolean r5 = r5.f2236e
            if (r5 == 0) goto L2e
            goto L41
        L40:
            r4 = 0
        L41:
            b1.u r4 = (b1.u) r4
            if (r4 == 0) goto L49
            long r4 = r4.f2235d
            r6.f877s = r4
        L49:
            boolean r1 = r6.p(r7)
            int r1 = r3.d(r2, r6, r1)
            int r2 = r7.getActionMasked()
            if (r2 == 0) goto L5a
            r3 = 5
            if (r2 != r3) goto L75
        L5a:
            r2 = r1 & 1
            if (r2 == 0) goto L5f
            goto L75
        L5f:
            int r2 = r7.getActionIndex()
            int r7 = r7.getPointerId(r2)
            android.util.SparseBooleanArray r2 = r0.f2172c
            r2.delete(r7)
            android.util.SparseLongArray r0 = r0.f2171b
            r0.delete(r7)
            goto L75
        L72:
            r3.e()
        L75:
            return r1
    }

    public final void F(android.view.MotionEvent r19, int r20, long r21, boolean r23) {
            r18 = this;
            r0 = r18
            r1 = r19
            r5 = r20
            int r2 = r19.getActionMasked()
            r15 = 1
            r3 = -1
            r4 = 0
            if (r2 == r15) goto L18
            r6 = 6
            if (r2 == r6) goto L13
            goto L21
        L13:
            int r3 = r19.getActionIndex()
            goto L21
        L18:
            r2 = 9
            if (r5 == r2) goto L21
            r2 = 10
            if (r5 == r2) goto L21
            r3 = 0
        L21:
            int r2 = r19.getPointerCount()
            if (r3 < 0) goto L29
            r6 = 1
            goto L2a
        L29:
            r6 = 0
        L2a:
            int r6 = r2 - r6
            if (r6 != 0) goto L2f
            return
        L2f:
            android.view.MotionEvent$PointerProperties[] r7 = new android.view.MotionEvent.PointerProperties[r6]
            r2 = 0
        L32:
            if (r2 >= r6) goto L3e
            android.view.MotionEvent$PointerProperties r8 = new android.view.MotionEvent$PointerProperties
            r8.<init>()
            r7[r2] = r8
            int r2 = r2 + 1
            goto L32
        L3e:
            android.view.MotionEvent$PointerCoords[] r8 = new android.view.MotionEvent.PointerCoords[r6]
            r2 = 0
        L41:
            if (r2 >= r6) goto L4d
            android.view.MotionEvent$PointerCoords r9 = new android.view.MotionEvent$PointerCoords
            r9.<init>()
            r8[r2] = r9
            int r2 = r2 + 1
            goto L41
        L4d:
            r2 = 0
        L4e:
            if (r2 >= r6) goto L7e
            if (r3 < 0) goto L57
            if (r2 >= r3) goto L55
            goto L57
        L55:
            r9 = 1
            goto L58
        L57:
            r9 = 0
        L58:
            int r9 = r9 + r2
            r10 = r7[r2]
            r1.getPointerProperties(r9, r10)
            r10 = r8[r2]
            r1.getPointerCoords(r9, r10)
            float r9 = r10.x
            float r11 = r10.y
            long r11 = s7.z.f(r9, r11)
            long r11 = r0.r(r11)
            float r9 = r0.c.c(r11)
            r10.x = r9
            float r9 = r0.c.d(r11)
            r10.y = r9
            int r2 = r2 + 1
            goto L4e
        L7e:
            if (r23 == 0) goto L82
            r10 = 0
            goto L87
        L82:
            int r2 = r19.getButtonState()
            r10 = r2
        L87:
            long r2 = r19.getDownTime()
            long r11 = r19.getEventTime()
            int r4 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r4 != 0) goto L96
            r2 = r21
            goto L9a
        L96:
            long r2 = r19.getDownTime()
        L9a:
            int r9 = r19.getMetaState()
            float r11 = r19.getXPrecision()
            float r12 = r19.getYPrecision()
            int r13 = r19.getDeviceId()
            int r14 = r19.getEdgeFlags()
            int r16 = r19.getSource()
            int r17 = r19.getFlags()
            r1 = r2
            r3 = r21
            r5 = r20
            r15 = r16
            r16 = r17
            android.view.MotionEvent r1 = android.view.MotionEvent.obtain(r1, r3, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            java.lang.String r2 = "event"
            v4.d.l(r1, r2)
            b1.e r2 = r0.H
            b1.t r2 = r2.a(r1, r0)
            v4.d.j(r2)
            a0.a0 r3 = r0.I
            r4 = 1
            r3.d(r2, r0, r4)
            r1.recycle()
            return
    }

    public final void G() {
            r8 = this;
            int[] r0 = r8.f859a0
            r8.getLocationOnScreen(r0)
            long r1 = r8.W
            int r3 = w1.g.f9610c
            r3 = 32
            long r3 = r1 >> r3
            int r4 = (int) r3
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r5
            int r2 = (int) r1
            r1 = 0
            r3 = r0[r1]
            r5 = 1
            if (r4 != r3) goto L1f
            r6 = r0[r5]
            if (r2 == r6) goto L3a
        L1f:
            r0 = r0[r5]
            long r6 = a6.b.c(r3, r0)
            r8.W = r6
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r0) goto L3a
            if (r2 == r0) goto L3a
            g1.i0 r0 = r8.getRoot()
            g1.p0 r0 = r0.Q
            g1.o0 r0 = r0.f4573k
            r0.O()
            r1 = 1
        L3a:
            g1.t0 r0 = r8.U
            r0.a(r1)
            return
    }

    @Override // android.view.View
    public final void autofill(android.util.SparseArray r9) {
            r8 = this;
            java.lang.String r0 = "values"
            v4.d.m(r9, r0)
            boolean r0 = a()
            if (r0 == 0) goto L7a
            o0.a r0 = r8.K
            if (r0 == 0) goto L7a
            int r1 = r9.size()
            r2 = 0
        L14:
            if (r2 >= r1) goto L7a
            int r3 = r9.keyAt(r2)
            java.lang.Object r4 = r9.get(r3)
            android.view.autofill.AutofillValue r4 = androidx.compose.ui.platform.j.c(r4)
            o0.f r5 = o0.f.f6818a
            java.lang.String r6 = "value"
            v4.d.l(r4, r6)
            boolean r7 = r5.d(r4)
            if (r7 == 0) goto L4d
            java.lang.CharSequence r4 = r5.i(r4)
            java.lang.String r4 = r4.toString()
            o0.h r5 = r0.f6815b
            r5.getClass()
            v4.d.m(r4, r6)
            java.util.LinkedHashMap r4 = r5.f6820a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r3 = r4.get(r3)
            a2.a.v(r3)
            goto L5f
        L4d:
            boolean r3 = r5.b(r4)
            if (r3 != 0) goto L72
            boolean r3 = r5.c(r4)
            if (r3 != 0) goto L6a
            boolean r3 = r5.e(r4)
            if (r3 != 0) goto L62
        L5f:
            int r2 = r2 + 1
            goto L14
        L62:
            y6.d r9 = new y6.d
            java.lang.String r0 = "An operation is not implemented: b/138604541:  Add onFill() callback for toggle"
            r9.<init>(r0)
            throw r9
        L6a:
            y6.d r9 = new y6.d
            java.lang.String r0 = "An operation is not implemented: b/138604541: Add onFill() callback for list"
            r9.<init>(r0)
            throw r9
        L72:
            y6.d r9 = new y6.d
            java.lang.String r0 = "An operation is not implemented: b/138604541: Add onFill() callback for date"
            r9.<init>(r0)
            throw r9
        L7a:
            return
    }

    @Override // androidx.lifecycle.f
    public final void b(androidx.lifecycle.v r1) {
            r0 = this;
            boolean r1 = androidx.compose.ui.platform.n1.a()
            r0.setShowLayoutBounds(r1)
            return
    }

    @Override // androidx.lifecycle.f
    public final void c(androidx.lifecycle.v r1) {
            r0 = this;
            return
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int r5) {
            r4 = this;
            r0 = 0
            long r1 = r4.f877s
            androidx.compose.ui.platform.h0 r3 = r4.C
            boolean r5 = r3.l(r0, r5, r1)
            return r5
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int r5) {
            r4 = this;
            r0 = 1
            long r1 = r4.f877s
            androidx.compose.ui.platform.h0 r3 = r4.C
            boolean r5 = r3.l(r0, r5, r1)
            return r5
    }

    @Override // androidx.lifecycle.f
    public final void d(androidx.lifecycle.v r1) {
            r0 = this;
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(android.graphics.Canvas r6) {
            r5 = this;
            java.lang.String r0 = "canvas"
            v4.d.m(r6, r0)
            boolean r0 = r5.isAttachedToWindow()
            if (r0 != 0) goto L12
            g1.i0 r0 = r5.getRoot()
            m(r0)
        L12:
            g1.h1.a(r5)
            r0 = 1
            r5.G = r0
            d.g0 r1 = r5.f889y
            java.lang.Object r2 = r1.f3661t
            s0.b r2 = (s0.b) r2
            android.graphics.Canvas r3 = r2.f8356a
            r2.getClass()
            r2.f8356a = r6
            java.lang.Object r2 = r1.f3661t
            s0.b r2 = (s0.b) r2
            g1.i0 r4 = r5.getRoot()
            r4.g(r2)
            java.lang.Object r1 = r1.f3661t
            s0.b r1 = (s0.b) r1
            r1.r(r3)
            java.util.ArrayList r1 = r5.E
            boolean r2 = r1.isEmpty()
            r0 = r0 ^ r2
            r2 = 0
            if (r0 == 0) goto L54
            int r0 = r1.size()
            r3 = 0
        L46:
            if (r3 >= r0) goto L54
            java.lang.Object r4 = r1.get(r3)
            g1.g1 r4 = (g1.g1) r4
            r4.f()
            int r3 = r3 + 1
            goto L46
        L54:
            boolean r0 = androidx.compose.ui.platform.k2.K
            if (r0 == 0) goto L66
            int r0 = r6.save()
            r3 = 0
            r6.clipRect(r3, r3, r3, r3)
            super.dispatchDraw(r6)
            r6.restoreToCount(r0)
        L66:
            r1.clear()
            r5.G = r2
            java.util.ArrayList r6 = r5.F
            if (r6 == 0) goto L75
            r1.addAll(r6)
            r6.clear()
        L75:
            return
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(android.view.MotionEvent r10) {
            r9 = this;
            java.lang.String r0 = "event"
            v4.d.m(r10, r0)
            int r0 = r10.getActionMasked()
            r1 = 8
            if (r0 != r1) goto L10b
            r0 = 4194304(0x400000, float:5.877472E-39)
            boolean r0 = r10.isFromSource(r0)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Lf6
            android.content.Context r0 = r9.getContext()
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r0)
            r3 = 26
            float r4 = r10.getAxisValue(r3)
            float r4 = -r4
            d1.c r5 = new d1.c
            android.content.Context r6 = r9.getContext()
            int r7 = android.os.Build.VERSION.SDK_INT
            if (r7 < r3) goto L37
            java.lang.reflect.Method r6 = r2.b1.f7827a
            float r6 = r2.z0.b(r0)
            goto L3b
        L37:
            float r6 = r2.b1.a(r0, r6)
        L3b:
            float r6 = r6 * r4
            android.content.Context r8 = r9.getContext()
            if (r7 < r3) goto L48
            float r0 = r2.z0.a(r0)
            goto L4c
        L48:
            float r0 = r2.b1.a(r0, r8)
        L4c:
            float r0 = r0 * r4
            long r3 = r10.getEventTime()
            r5.<init>(r6, r0, r3)
            q0.e r10 = r9.getFocusOwner()
            q0.g r10 = (q0.g) r10
            r10.getClass()
            q0.q r10 = r10.f7350a
            q0.q r10 = androidx.compose.ui.focus.a.f(r10)
            r0 = 16384(0x4000, float:2.2959E-41)
            r3 = 0
            if (r10 == 0) goto L75
            n0.n r10 = g1.h.n(r10, r0)
            boolean r4 = r10 instanceof d1.a
            if (r4 != 0) goto L72
            r10 = r3
        L72:
            d1.a r10 = (d1.a) r10
            goto L76
        L75:
            r10 = r3
        L76:
            if (r10 == 0) goto L10f
            java.util.ArrayList r0 = g1.h.f(r10, r0)
            boolean r4 = r0 instanceof java.util.List
            if (r4 == 0) goto L81
            r3 = r0
        L81:
            if (r3 == 0) goto Lad
            int r0 = r3.size()
            int r0 = r0 + (-1)
            if (r0 < 0) goto Lad
        L8b:
            int r4 = r0 + (-1)
            java.lang.Object r0 = r3.get(r0)
            d1.a r0 = (d1.a) r0
            d1.b r0 = (d1.b) r0
            i7.c r0 = r0.D
            if (r0 == 0) goto La8
            java.lang.Object r0 = r0.invoke(r5)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto La8
        La5:
            r1 = 1
            goto L10f
        La8:
            if (r4 >= 0) goto Lab
            goto Lad
        Lab:
            r0 = r4
            goto L8b
        Lad:
            d1.b r10 = (d1.b) r10
            i7.c r0 = r10.D
            if (r0 == 0) goto Lc0
            java.lang.Object r0 = r0.invoke(r5)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lc0
            goto La5
        Lc0:
            i7.c r10 = r10.C
            if (r10 == 0) goto Ld1
            java.lang.Object r10 = r10.invoke(r5)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto Ld1
            goto La5
        Ld1:
            if (r3 == 0) goto L10f
            int r10 = r3.size()
            r0 = 0
        Ld8:
            if (r0 >= r10) goto L10f
            java.lang.Object r4 = r3.get(r0)
            d1.a r4 = (d1.a) r4
            d1.b r4 = (d1.b) r4
            i7.c r4 = r4.C
            if (r4 == 0) goto Lf3
            java.lang.Object r4 = r4.invoke(r5)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto Lf3
            goto La5
        Lf3:
            int r0 = r0 + 1
            goto Ld8
        Lf6:
            boolean r0 = o(r10)
            if (r0 != 0) goto L10b
            boolean r0 = r9.isAttachedToWindow()
            if (r0 != 0) goto L103
            goto L10b
        L103:
            int r10 = r9.l(r10)
            r10 = r10 & r2
            if (r10 == 0) goto L10f
            goto La5
        L10b:
            boolean r1 = super.dispatchGenericMotionEvent(r10)
        L10f:
            return r1
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(android.view.MotionEvent r22) {
            r21 = this;
            r0 = r21
            r1 = r22
            java.lang.String r2 = "event"
            v4.d.m(r1, r2)
            boolean r2 = r0.C0
            androidx.activity.b r3 = r0.B0
            if (r2 == 0) goto L15
            r0.removeCallbacks(r3)
            r3.run()
        L15:
            boolean r2 = o(r22)
            r4 = 0
            if (r2 != 0) goto L162
            boolean r2 = r21.isAttachedToWindow()
            if (r2 != 0) goto L24
            goto L162
        L24:
            r2 = 4098(0x1002, float:5.743E-42)
            boolean r2 = r1.isFromSource(r2)
            r5 = 1
            r6 = 10
            r7 = 7
            if (r2 == 0) goto L121
            int r2 = r1.getToolType(r4)
            if (r2 != r5) goto L121
            androidx.compose.ui.platform.h0 r2 = r0.C
            r2.getClass()
            android.view.accessibility.AccessibilityManager r3 = r2.f995f
            boolean r8 = r3.isEnabled()
            if (r8 == 0) goto L4b
            boolean r3 = r3.isTouchExplorationEnabled()
            if (r3 == 0) goto L4b
            r3 = 1
            goto L4c
        L4b:
            r3 = 0
        L4c:
            if (r3 != 0) goto L50
            goto L120
        L50:
            int r3 = r22.getAction()
            r8 = 256(0x100, float:3.59E-43)
            r9 = 12
            r10 = 128(0x80, float:1.8E-43)
            r11 = 0
            androidx.compose.ui.platform.AndroidComposeView r12 = r2.f993d
            r13 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r3 == r7) goto L86
            r7 = 9
            if (r3 == r7) goto L86
            if (r3 == r6) goto L69
            goto L120
        L69:
            int r3 = r2.f994e
            if (r3 == r13) goto L7b
            if (r3 != r13) goto L70
            goto L78
        L70:
            r2.f994e = r13
            androidx.compose.ui.platform.h0.A(r2, r13, r10, r11, r9)
            androidx.compose.ui.platform.h0.A(r2, r3, r8, r11, r9)
        L78:
            r4 = 1
            goto L120
        L7b:
            androidx.compose.ui.platform.x0 r2 = r12.getAndroidViewsHandler$ui_release()
            boolean r1 = r2.dispatchGenericMotionEvent(r1)
        L83:
            r4 = r1
            goto L120
        L86:
            float r3 = r22.getX()
            float r6 = r22.getY()
            g1.h1.a(r12)
            g1.s r7 = new g1.s
            r7.<init>()
            g1.i0 r14 = r12.getRoot()
            long r5 = s7.z.f(r3, r6)
            r20 = 1
            r14.getClass()
            g1.x0 r3 = r14.P
            g1.c1 r14 = r3.f4609c
            long r16 = r14.i0(r5)
            g1.c1 r14 = r3.f4609c
            androidx.fragment.app.n0 r15 = g1.c1.U
            r19 = 1
            r18 = r7
            r14.n0(r15, r16, r18, r19, r20)
            java.lang.Object r3 = z6.o.K0(r7)
            g1.q1 r3 = (g1.q1) r3
            if (r3 == 0) goto Lc9
            g1.i0 r3 = g1.h.q(r3)
            if (r3 == 0) goto Lc9
            g1.q1 r3 = s4.h.J(r3)
            goto Lca
        Lc9:
            r3 = r11
        Lca:
            if (r3 == 0) goto L105
            i1.k r5 = new i1.k
            g1.i0 r6 = g1.h.q(r3)
            r5.<init>(r3, r4, r6)
            g1.c1 r4 = r5.b()
            if (r4 == 0) goto Le1
            boolean r4 = r4.q0()
            if (r4 != 0) goto L105
        Le1:
            i1.q r4 = i1.n.f5207m
            i1.f r5 = r5.f5185f
            boolean r4 = r5.b(r4)
            if (r4 != 0) goto L105
            g1.i0 r3 = g1.h.q(r3)
            androidx.compose.ui.platform.x0 r4 = r12.getAndroidViewsHandler$ui_release()
            java.util.HashMap r4 = r4.getLayoutNodeToHolder()
            java.lang.Object r4 = r4.get(r3)
            a2.a.v(r4)
            int r3 = r3.f4515t
            int r3 = r2.x(r3)
            goto L107
        L105:
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
        L107:
            androidx.compose.ui.platform.x0 r4 = r12.getAndroidViewsHandler$ui_release()
            boolean r1 = r4.dispatchGenericMotionEvent(r1)
            int r4 = r2.f994e
            if (r4 != r3) goto L114
            goto L11c
        L114:
            r2.f994e = r3
            androidx.compose.ui.platform.h0.A(r2, r3, r10, r11, r9)
            androidx.compose.ui.platform.h0.A(r2, r4, r8, r11, r9)
        L11c:
            if (r3 != r13) goto L78
            goto L83
        L120:
            return r4
        L121:
            int r2 = r22.getActionMasked()
            if (r2 == r7) goto L152
            if (r2 == r6) goto L12a
            goto L159
        L12a:
            boolean r2 = r21.p(r22)
            if (r2 == 0) goto L159
            int r2 = r1.getToolType(r4)
            r5 = 3
            if (r2 == r5) goto L14b
            android.view.MotionEvent r2 = r0.f886w0
            if (r2 == 0) goto L13e
            r2.recycle()
        L13e:
            android.view.MotionEvent r1 = android.view.MotionEvent.obtainNoHistory(r22)
            r0.f886w0 = r1
            r1 = 1
            r0.C0 = r1
            r0.post(r3)
            return r4
        L14b:
            int r2 = r22.getButtonState()
            if (r2 == 0) goto L159
            return r4
        L152:
            boolean r2 = r21.q(r22)
            if (r2 != 0) goto L159
            return r4
        L159:
            int r1 = r21.l(r22)
            r2 = 1
            r1 = r1 & r2
            if (r1 == 0) goto L162
            r4 = 1
        L162:
            return r4
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(android.view.KeyEvent r8) {
            r7 = this;
            java.lang.String r0 = "event"
            v4.d.m(r8, r0)
            boolean r0 = r7.isFocused()
            if (r0 == 0) goto L127
            int r0 = r8.getMetaState()
            androidx.compose.ui.platform.q2 r1 = r7.f887x
            r1.getClass()
            b1.x r1 = new b1.x
            r1.<init>(r0)
            c0.m1 r0 = androidx.compose.ui.platform.q2.f1066b
            r0.a(r1)
            q0.e r0 = r7.getFocusOwner()
            q0.g r0 = (q0.g) r0
            r0.getClass()
            q0.q r0 = r0.f7350a
            q0.q r0 = androidx.compose.ui.focus.a.f(r0)
            if (r0 == 0) goto L11b
            n0.n r1 = r0.f6639s
            boolean r2 = r1.B
            java.lang.String r3 = "Check failed."
            if (r2 == 0) goto L111
            int r2 = r1.f6641u
            r2 = r2 & 9216(0x2400, float:1.2914E-41)
            r4 = 0
            if (r2 == 0) goto L63
            n0.n r1 = r1.f6643w
            r2 = r4
        L41:
            if (r1 == 0) goto L4d
            int r5 = r1.f6640t
            r6 = r5 & 9216(0x2400, float:1.2914E-41)
            if (r6 == 0) goto L60
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L50
        L4d:
            z0.d r2 = (z0.d) r2
            goto L65
        L50:
            boolean r2 = r1 instanceof z0.d
            if (r2 == 0) goto L56
            r2 = r1
            goto L60
        L56:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = r3.toString()
            r8.<init>(r0)
            throw r8
        L60:
            n0.n r1 = r1.f6643w
            goto L41
        L63:
            r2 = r4
            goto L4d
        L65:
            r1 = 8192(0x2000, float:1.148E-41)
            if (r2 != 0) goto L75
            n0.n r0 = g1.h.n(r0, r1)
            boolean r2 = r0 instanceof z0.d
            if (r2 != 0) goto L72
            r0 = r4
        L72:
            r2 = r0
            z0.d r2 = (z0.d) r2
        L75:
            r0 = 0
            if (r2 == 0) goto L12b
            java.util.ArrayList r1 = g1.h.f(r2, r1)
            boolean r3 = r1 instanceof java.util.List
            if (r3 == 0) goto L81
            r4 = r1
        L81:
            r1 = 1
            if (r4 == 0) goto Lb6
            int r3 = r4.size()
            int r3 = r3 + (-1)
            if (r3 < 0) goto Lb6
        L8c:
            int r5 = r3 + (-1)
            java.lang.Object r3 = r4.get(r3)
            z0.d r3 = (z0.d) r3
            z0.c r3 = (z0.c) r3
            r3.getClass()
            i7.c r3 = r3.D
            if (r3 == 0) goto Lb1
            z0.b r6 = new z0.b
            r6.<init>(r8)
            java.lang.Object r3 = r3.invoke(r6)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto Lb1
        Lae:
            r0 = 1
            goto L12b
        Lb1:
            if (r5 >= 0) goto Lb4
            goto Lb6
        Lb4:
            r3 = r5
            goto L8c
        Lb6:
            z0.c r2 = (z0.c) r2
            i7.c r3 = r2.D
            if (r3 == 0) goto Lce
            z0.b r5 = new z0.b
            r5.<init>(r8)
            java.lang.Object r3 = r3.invoke(r5)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto Lce
            goto Lae
        Lce:
            i7.c r2 = r2.C
            if (r2 == 0) goto Le4
            z0.b r3 = new z0.b
            r3.<init>(r8)
            java.lang.Object r2 = r2.invoke(r3)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto Le4
            goto Lae
        Le4:
            if (r4 == 0) goto L12b
            int r2 = r4.size()
            r3 = 0
        Leb:
            if (r3 >= r2) goto L12b
            java.lang.Object r5 = r4.get(r3)
            z0.d r5 = (z0.d) r5
            z0.c r5 = (z0.c) r5
            r5.getClass()
            i7.c r5 = r5.C
            if (r5 == 0) goto L10e
            z0.b r6 = new z0.b
            r6.<init>(r8)
            java.lang.Object r5 = r5.invoke(r6)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L10e
            goto Lae
        L10e:
            int r3 = r3 + 1
            goto Leb
        L111:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = r3.toString()
            r8.<init>(r0)
            throw r8
        L11b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "Event can't be processed because we do not have an active focus target."
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        L127:
            boolean r0 = super.dispatchKeyEvent(r8)
        L12b:
            return r0
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(android.view.MotionEvent r6) {
            r5 = this;
            java.lang.String r0 = "motionEvent"
            v4.d.m(r6, r0)
            boolean r0 = r5.C0
            r1 = 0
            if (r0 == 0) goto L35
            androidx.activity.b r0 = r5.B0
            r5.removeCallbacks(r0)
            android.view.MotionEvent r2 = r5.f886w0
            v4.d.j(r2)
            int r3 = r6.getActionMasked()
            if (r3 != 0) goto L32
            int r3 = r2.getSource()
            int r4 = r6.getSource()
            if (r3 != r4) goto L32
            int r2 = r2.getToolType(r1)
            int r3 = r6.getToolType(r1)
            if (r2 == r3) goto L2f
            goto L32
        L2f:
            r5.C0 = r1
            goto L35
        L32:
            r0.run()
        L35:
            boolean r0 = o(r6)
            if (r0 != 0) goto L64
            boolean r0 = r5.isAttachedToWindow()
            if (r0 != 0) goto L42
            goto L64
        L42:
            int r0 = r6.getActionMasked()
            r2 = 2
            if (r0 != r2) goto L50
            boolean r0 = r5.q(r6)
            if (r0 != 0) goto L50
            return r1
        L50:
            int r6 = r5.l(r6)
            r0 = r6 & 2
            r2 = 1
            if (r0 == 0) goto L60
            android.view.ViewParent r0 = r5.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
        L60:
            r6 = r6 & r2
            if (r6 == 0) goto L64
            r1 = 1
        L64:
            return r1
    }

    public final android.view.View findViewByAccessibilityIdTraversal(int r8) {
            r7 = this;
            r0 = 0
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.NoSuchMethodException -> L32
            r2 = 29
            if (r1 < r2) goto L2e
            java.lang.Class<android.view.View> r1 = android.view.View.class
            java.lang.String r2 = "findViewByAccessibilityIdTraversal"
            r3 = 1
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: java.lang.NoSuchMethodException -> L32
            java.lang.Class r5 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> L32
            r6 = 0
            r4[r6] = r5     // Catch: java.lang.NoSuchMethodException -> L32
            java.lang.reflect.Method r1 = r1.getDeclaredMethod(r2, r4)     // Catch: java.lang.NoSuchMethodException -> L32
            r1.setAccessible(r3)     // Catch: java.lang.NoSuchMethodException -> L32
            java.lang.Object[] r2 = new java.lang.Object[r3]     // Catch: java.lang.NoSuchMethodException -> L32
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.NoSuchMethodException -> L32
            r2[r6] = r8     // Catch: java.lang.NoSuchMethodException -> L32
            java.lang.Object r8 = r1.invoke(r7, r2)     // Catch: java.lang.NoSuchMethodException -> L32
            boolean r1 = r8 instanceof android.view.View     // Catch: java.lang.NoSuchMethodException -> L32
            if (r1 == 0) goto L32
            android.view.View r8 = (android.view.View) r8     // Catch: java.lang.NoSuchMethodException -> L32
            r0 = r8
            goto L32
        L2e:
            android.view.View r0 = k(r7, r8)     // Catch: java.lang.NoSuchMethodException -> L32
        L32:
            return r0
    }

    @Override // g1.j1
    public /* bridge */ /* synthetic */ androidx.compose.ui.platform.i getAccessibilityManager() {
            r1 = this;
            androidx.compose.ui.platform.l r0 = r1.getAccessibilityManager()
            return r0
    }

    @Override // g1.j1
    public androidx.compose.ui.platform.l getAccessibilityManager() {
            r1 = this;
            androidx.compose.ui.platform.l r0 = r1.N
            return r0
    }

    public final androidx.compose.ui.platform.x0 getAndroidViewsHandler$ui_release() {
            r3 = this;
            androidx.compose.ui.platform.x0 r0 = r3.Q
            if (r0 != 0) goto L17
            androidx.compose.ui.platform.x0 r0 = new androidx.compose.ui.platform.x0
            android.content.Context r1 = r3.getContext()
            java.lang.String r2 = "context"
            v4.d.l(r1, r2)
            r0.<init>(r1)
            r3.Q = r0
            r3.addView(r0)
        L17:
            androidx.compose.ui.platform.x0 r0 = r3.Q
            v4.d.j(r0)
            return r0
    }

    @Override // g1.j1
    public o0.b getAutofill() {
            r1 = this;
            o0.a r0 = r1.K
            return r0
    }

    @Override // g1.j1
    public o0.h getAutofillTree() {
            r1 = this;
            o0.h r0 = r1.D
            return r0
    }

    @Override // g1.j1
    public /* bridge */ /* synthetic */ androidx.compose.ui.platform.b1 getClipboardManager() {
            r1 = this;
            androidx.compose.ui.platform.m r0 = r1.getClipboardManager()
            return r0
    }

    @Override // g1.j1
    public androidx.compose.ui.platform.m getClipboardManager() {
            r1 = this;
            androidx.compose.ui.platform.m r0 = r1.M
            return r0
    }

    public final i7.c getConfigurationChangeObserver() {
            r1 = this;
            i7.c r0 = r1.J
            return r0
    }

    @Override // g1.j1
    public w1.b getDensity() {
            r1 = this;
            w1.c r0 = r1.f883v
            return r0
    }

    @Override // g1.j1
    public q0.e getFocusOwner() {
            r1 = this;
            q0.g r0 = r1.f885w
            return r0
    }

    @Override // android.view.View
    public final void getFocusedRect(android.graphics.Rect r3) {
            r2 = this;
            java.lang.String r0 = "rect"
            v4.d.m(r3, r0)
            q0.e r0 = r2.getFocusOwner()
            q0.g r0 = (q0.g) r0
            q0.q r0 = r0.f7350a
            q0.q r0 = androidx.compose.ui.focus.a.f(r0)
            r1 = 0
            if (r0 == 0) goto L19
            r0.d r0 = androidx.compose.ui.focus.a.j(r0)
            goto L1a
        L19:
            r0 = r1
        L1a:
            if (r0 == 0) goto L3e
            float r1 = r0.f7789a
            int r1 = i8.d.X(r1)
            r3.left = r1
            float r1 = r0.f7790b
            int r1 = i8.d.X(r1)
            r3.top = r1
            float r1 = r0.f7791c
            int r1 = i8.d.X(r1)
            r3.right = r1
            float r0 = r0.f7792d
            int r0 = i8.d.X(r0)
            r3.bottom = r0
            y6.l r1 = y6.l.f10897a
        L3e:
            if (r1 != 0) goto L43
            super.getFocusedRect(r3)
        L43:
            return
    }

    @Override // g1.j1
    public p1.d getFontFamilyResolver() {
            r1 = this;
            c0.m1 r0 = r1.f874p0
            java.lang.Object r0 = r0.getValue()
            p1.d r0 = (p1.d) r0
            return r0
    }

    @Override // g1.j1
    public p1.c getFontLoader() {
            r1 = this;
            androidx.compose.ui.platform.n1 r0 = r1.f873o0
            return r0
    }

    @Override // g1.j1
    public x0.a getHapticFeedBack() {
            r1 = this;
            j6.d r0 = r1.f878s0
            return r0
    }

    public boolean getHasPendingMeasureOrLayout() {
            r1 = this;
            g1.t0 r0 = r1.U
            c0.e1 r0 = r0.f4593b
            java.util.Collection r0 = r0.f2470e
            g1.r1 r0 = (g1.r1) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            return r0
    }

    @Override // g1.j1
    public y0.b getInputModeManager() {
            r1 = this;
            y0.c r0 = r1.f880t0
            return r0
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
            r2 = this;
            long r0 = r2.f862d0
            return r0
    }

    @Override // android.view.View, android.view.ViewParent, g1.j1
    public w1.i getLayoutDirection() {
            r1 = this;
            c0.m1 r0 = r1.f876r0
            java.lang.Object r0 = r0.getValue()
            w1.i r0 = (w1.i) r0
            return r0
    }

    public long getMeasureIteration() {
            r2 = this;
            g1.t0 r0 = r2.U
            boolean r1 = r0.f4594c
            if (r1 == 0) goto L9
            long r0 = r0.f4597f
            return r0
        L9:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "measureIteration should be only used during the measure/layout pass"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    @Override // g1.j1
    public f1.e getModifierLocalManager() {
            r1 = this;
            f1.e r0 = r1.f882u0
            return r0
    }

    @Override // g1.j1
    public /* bridge */ /* synthetic */ q1.n getPlatformTextInputPluginRegistry() {
            r1 = this;
            q1.q r0 = r1.getPlatformTextInputPluginRegistry()
            return r0
    }

    @Override // g1.j1
    public q1.q getPlatformTextInputPluginRegistry() {
            r1 = this;
            q1.q r0 = r1.f871m0
            return r0
    }

    @Override // g1.j1
    public b1.o getPointerIconService() {
            r1 = this;
            androidx.compose.ui.platform.u r0 = r1.G0
            return r0
    }

    public g1.i0 getRoot() {
            r1 = this;
            g1.i0 r0 = r1.z
            return r0
    }

    public g1.p1 getRootForTest() {
            r1 = this;
            androidx.compose.ui.platform.AndroidComposeView r0 = r1.A
            return r0
    }

    public i1.l getSemanticsOwner() {
            r1 = this;
            i1.l r0 = r1.B
            return r0
    }

    @Override // g1.j1
    public g1.k0 getSharedDrawScope() {
            r1 = this;
            g1.k0 r0 = r1.f881u
            return r0
    }

    @Override // g1.j1
    public boolean getShowLayoutBounds() {
            r1 = this;
            boolean r0 = r1.P
            return r0
    }

    @Override // g1.j1
    public g1.l1 getSnapshotObserver() {
            r1 = this;
            g1.l1 r0 = r1.O
            return r0
    }

    public q1.z getTextInputForTests() {
            r2 = this;
            q1.q r0 = r2.getPlatformTextInputPluginRegistry()
            l0.v r0 = r0.f7408b
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            q1.p r0 = (q1.p) r0
            if (r0 == 0) goto L12
            q1.l r0 = r0.f7404a
            goto L13
        L12:
            r0 = r1
        L13:
            if (r0 != 0) goto L16
            return r1
        L16:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Text input service wrapper not set up! Did you use ComposeTestRule?"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    @Override // g1.j1
    public q1.a0 getTextInputService() {
            r1 = this;
            q1.a0 r0 = r1.f872n0
            return r0
    }

    @Override // g1.j1
    public androidx.compose.ui.platform.e2 getTextToolbar() {
            r1 = this;
            androidx.compose.ui.platform.n1 r0 = r1.f884v0
            return r0
    }

    public android.view.View getView() {
            r0 = this;
            return r0
    }

    @Override // g1.j1
    public androidx.compose.ui.platform.h2 getViewConfiguration() {
            r1 = this;
            androidx.compose.ui.platform.w0 r0 = r1.V
            return r0
    }

    public final androidx.compose.ui.platform.r getViewTreeOwners() {
            r1 = this;
            c0.m1 r0 = r1.f866h0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.platform.r r0 = (androidx.compose.ui.platform.r) r0
            return r0
    }

    @Override // g1.j1
    public androidx.compose.ui.platform.p2 getWindowInfo() {
            r1 = this;
            androidx.compose.ui.platform.q2 r0 = r1.f887x
            return r0
    }

    @Override // androidx.lifecycle.f
    public final void h(androidx.lifecycle.v r1) {
            r0 = this;
            return
    }

    @Override // androidx.lifecycle.f
    public final void i(androidx.lifecycle.v r1) {
            r0 = this;
            return
    }

    @Override // androidx.lifecycle.f
    public final void j(androidx.lifecycle.v r1) {
            r0 = this;
            return
    }

    public final int l(android.view.MotionEvent r13) {
            r12 = this;
            float[] r0 = r12.f860b0
            androidx.activity.f r1 = r12.A0
            r12.removeCallbacks(r1)
            r1 = 0
            long r2 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()     // Catch: java.lang.Throwable -> Le9
            r12.f862d0 = r2     // Catch: java.lang.Throwable -> Le9
            androidx.compose.ui.platform.y0 r2 = r12.E0     // Catch: java.lang.Throwable -> Le9
            r2.a(r12, r0)     // Catch: java.lang.Throwable -> Le9
            float[] r2 = r12.f861c0     // Catch: java.lang.Throwable -> Le9
            androidx.compose.ui.platform.j1.p(r0, r2)     // Catch: java.lang.Throwable -> Le9
            float r2 = r13.getX()     // Catch: java.lang.Throwable -> Le9
            float r3 = r13.getY()     // Catch: java.lang.Throwable -> Le9
            long r2 = s7.z.f(r2, r3)     // Catch: java.lang.Throwable -> Le9
            long r2 = s0.z.d(r0, r2)     // Catch: java.lang.Throwable -> Le9
            float r0 = r13.getRawX()     // Catch: java.lang.Throwable -> Le9
            float r4 = r0.c.c(r2)     // Catch: java.lang.Throwable -> Le9
            float r0 = r0 - r4
            float r4 = r13.getRawY()     // Catch: java.lang.Throwable -> Le9
            float r2 = r0.c.d(r2)     // Catch: java.lang.Throwable -> Le9
            float r4 = r4 - r2
            long r2 = s7.z.f(r0, r4)     // Catch: java.lang.Throwable -> Le9
            r12.f864f0 = r2     // Catch: java.lang.Throwable -> Le9
            r0 = 1
            r12.f863e0 = r0     // Catch: java.lang.Throwable -> Le9
            r12.s(r1)     // Catch: java.lang.Throwable -> Le9
            java.lang.String r2 = "AndroidOwner:onTouch"
            android.os.Trace.beginSection(r2)     // Catch: java.lang.Throwable -> Le9
            int r2 = r13.getActionMasked()     // Catch: java.lang.Throwable -> L5e
            android.view.MotionEvent r9 = r12.f886w0     // Catch: java.lang.Throwable -> L5e
            r10 = 3
            if (r9 == 0) goto L5c
            int r3 = r9.getToolType(r1)     // Catch: java.lang.Throwable -> L5e
            if (r3 != r10) goto L5c
            r11 = 1
            goto L61
        L5c:
            r11 = 0
            goto L61
        L5e:
            r13 = move-exception
            goto Lee
        L61:
            if (r9 == 0) goto La6
            int r3 = r9.getSource()     // Catch: java.lang.Throwable -> L5e
            int r4 = r13.getSource()     // Catch: java.lang.Throwable -> L5e
            if (r3 != r4) goto L77
            int r3 = r9.getToolType(r1)     // Catch: java.lang.Throwable -> L5e
            int r4 = r13.getToolType(r1)     // Catch: java.lang.Throwable -> L5e
            if (r3 == r4) goto La6
        L77:
            int r3 = r9.getButtonState()     // Catch: java.lang.Throwable -> L5e
            if (r3 == 0) goto L7e
            goto La1
        L7e:
            int r3 = r9.getActionMasked()     // Catch: java.lang.Throwable -> L5e
            if (r3 == 0) goto La1
            r4 = 2
            if (r3 == r4) goto La1
            r4 = 6
            if (r3 == r4) goto La1
            int r3 = r9.getActionMasked()     // Catch: java.lang.Throwable -> L5e
            r4 = 10
            if (r3 == r4) goto La6
            if (r11 == 0) goto La6
            r5 = 10
            long r6 = r9.getEventTime()     // Catch: java.lang.Throwable -> L5e
            r8 = 1
            r3 = r12
            r4 = r9
            r3.F(r4, r5, r6, r8)     // Catch: java.lang.Throwable -> L5e
            goto La6
        La1:
            a0.a0 r3 = r12.I     // Catch: java.lang.Throwable -> L5e
            r3.e()     // Catch: java.lang.Throwable -> L5e
        La6:
            int r3 = r13.getToolType(r1)     // Catch: java.lang.Throwable -> L5e
            if (r3 != r10) goto Lad
            goto Lae
        Lad:
            r0 = 0
        Lae:
            if (r11 != 0) goto Lca
            if (r0 == 0) goto Lca
            if (r2 == r10) goto Lca
            r0 = 9
            if (r2 == r0) goto Lca
            boolean r0 = r12.p(r13)     // Catch: java.lang.Throwable -> L5e
            if (r0 == 0) goto Lca
            r4 = 9
            long r5 = r13.getEventTime()     // Catch: java.lang.Throwable -> L5e
            r7 = 1
            r2 = r12
            r3 = r13
            r2.F(r3, r4, r5, r7)     // Catch: java.lang.Throwable -> L5e
        Lca:
            if (r9 == 0) goto Lcf
            r9.recycle()     // Catch: java.lang.Throwable -> L5e
        Lcf:
            android.view.MotionEvent r0 = android.view.MotionEvent.obtainNoHistory(r13)     // Catch: java.lang.Throwable -> L5e
            r12.f886w0 = r0     // Catch: java.lang.Throwable -> L5e
            int r13 = r12.E(r13)     // Catch: java.lang.Throwable -> L5e
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> Le9
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> Le9
            r2 = 24
            if (r0 < r2) goto Leb
            androidx.compose.ui.platform.k0 r0 = androidx.compose.ui.platform.k0.f1025a     // Catch: java.lang.Throwable -> Le9
            r2 = 0
            r0.a(r12, r2)     // Catch: java.lang.Throwable -> Le9
            goto Leb
        Le9:
            r13 = move-exception
            goto Lf2
        Leb:
            r12.f863e0 = r1
            return r13
        Lee:
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> Le9
            throw r13     // Catch: java.lang.Throwable -> Le9
        Lf2:
            r12.f863e0 = r1
            throw r13
    }

    public final void n(g1.i0 r4) {
            r3 = this;
            g1.t0 r0 = r3.U
            r1 = 0
            r0.n(r4, r1)
            d0.h r4 = r4.m()
            int r0 = r4.f3809u
            if (r0 <= 0) goto L1b
            java.lang.Object[] r4 = r4.f3807s
        L10:
            r2 = r4[r1]
            g1.i0 r2 = (g1.i0) r2
            r3.n(r2)
            int r1 = r1 + 1
            if (r1 < r0) goto L10
        L1b:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r4 = this;
            super.onAttachedToWindow()
            g1.i0 r0 = r4.getRoot()
            r4.n(r0)
            g1.i0 r0 = r4.getRoot()
            m(r0)
            g1.l1 r0 = r4.getSnapshotObserver()
            l0.z r0 = r0.f4544a
            s.t r1 = r0.f6249d
            java.lang.String r2 = "observer"
            v4.d.m(r1, r2)
            g4.b r2 = l0.o.f6210a
            l0.n r2 = l0.n.f6208u
            l0.o.f(r2)
            java.lang.Object r2 = l0.o.f6211b
            monitor-enter(r2)
            java.util.ArrayList r3 = l0.o.f6215f     // Catch: java.lang.Throwable -> Lf9
            r3.add(r1)     // Catch: java.lang.Throwable -> Lf9
            monitor-exit(r2)
            l0.h r2 = new l0.h
            r3 = 0
            r2.<init>(r1, r3)
            r0.f6252g = r2
            boolean r0 = a()
            if (r0 == 0) goto L45
            o0.a r0 = r4.K
            if (r0 == 0) goto L45
            o0.g r1 = o0.g.f6819a
            r1.a(r0)
        L45:
            androidx.lifecycle.n0 r0 = androidx.lifecycle.n0.f1570u
            q7.g r0 = q7.j.y(r4, r0)
            androidx.lifecycle.n0 r1 = androidx.lifecycle.n0.f1571v
            q7.f r0 = q7.i.A(r0, r1)
            java.lang.Object r0 = q7.i.z(r0)
            androidx.lifecycle.v r0 = (androidx.lifecycle.v) r0
            t3.f r1 = t3.f.f8796t
            q7.g r1 = q7.j.y(r4, r1)
            t3.f r2 = t3.f.f8797u
            q7.f r1 = q7.i.A(r1, r2)
            java.lang.Object r1 = q7.i.z(r1)
            t3.e r1 = (t3.e) r1
            androidx.compose.ui.platform.r r2 = r4.getViewTreeOwners()
            if (r2 == 0) goto L79
            if (r0 == 0) goto La5
            if (r1 == 0) goto La5
            androidx.lifecycle.v r3 = r2.f1068a
            if (r0 != r3) goto L79
            if (r1 == r3) goto La5
        L79:
            if (r0 == 0) goto Lf1
            if (r1 == 0) goto Le9
            if (r2 == 0) goto L8c
            androidx.lifecycle.v r2 = r2.f1068a
            if (r2 == 0) goto L8c
            androidx.lifecycle.p r2 = r2.getLifecycle()
            if (r2 == 0) goto L8c
            r2.b(r4)
        L8c:
            androidx.lifecycle.p r2 = r0.getLifecycle()
            r2.a(r4)
            androidx.compose.ui.platform.r r2 = new androidx.compose.ui.platform.r
            r2.<init>(r0, r1)
            r4.setViewTreeOwners(r2)
            i7.c r0 = r4.f867i0
            if (r0 == 0) goto La2
            r0.invoke(r2)
        La2:
            r0 = 0
            r4.f867i0 = r0
        La5:
            y0.c r0 = r4.f880t0
            boolean r1 = r4.isInTouchMode()
            if (r1 == 0) goto Laf
            r1 = 1
            goto Lb0
        Laf:
            r1 = 2
        Lb0:
            r0.getClass()
            y0.a r2 = new y0.a
            r2.<init>(r1)
            c0.m1 r0 = r0.f10695a
            r0.a(r2)
            androidx.compose.ui.platform.r r0 = r4.getViewTreeOwners()
            v4.d.j(r0)
            androidx.lifecycle.v r0 = r0.f1068a
            androidx.lifecycle.p r0 = r0.getLifecycle()
            r0.a(r4)
            android.view.ViewTreeObserver r0 = r4.getViewTreeObserver()
            androidx.compose.ui.platform.o r1 = r4.f868j0
            r0.addOnGlobalLayoutListener(r1)
            android.view.ViewTreeObserver r0 = r4.getViewTreeObserver()
            androidx.compose.ui.platform.p r1 = r4.f869k0
            r0.addOnScrollChangedListener(r1)
            android.view.ViewTreeObserver r0 = r4.getViewTreeObserver()
            androidx.compose.ui.platform.q r1 = r4.f870l0
            r0.addOnTouchModeChangeListener(r1)
            return
        Le9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!"
            r0.<init>(r1)
            throw r0
        Lf1:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Composed into the View which doesn't propagate ViewTreeLifecycleOwner!"
            r0.<init>(r1)
            throw r0
        Lf9:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
            r2 = this;
            q1.q r0 = r2.getPlatformTextInputPluginRegistry()
            l0.v r0 = r0.f7408b
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            q1.p r0 = (q1.p) r0
            if (r0 == 0) goto L11
            q1.l r1 = r0.f7404a
        L11:
            if (r1 == 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            return r0
    }

    @Override // android.view.View
    public final void onConfigurationChanged(android.content.res.Configuration r7) {
            r6 = this;
            java.lang.String r0 = "newConfig"
            v4.d.m(r7, r0)
            super.onConfigurationChanged(r7)
            android.content.Context r0 = r6.getContext()
            java.lang.String r1 = "context"
            v4.d.l(r0, r1)
            w1.c r0 = s4.h.a(r0)
            r6.f883v = r0
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 0
            r3 = 31
            if (r0 < r3) goto L23
            int r4 = androidx.compose.ui.platform.n.a(r7)
            goto L24
        L23:
            r4 = 0
        L24:
            int r5 = r6.f875q0
            if (r4 == r5) goto L3e
            if (r0 < r3) goto L2e
            int r2 = androidx.compose.ui.platform.n.a(r7)
        L2e:
            r6.f875q0 = r2
            android.content.Context r0 = r6.getContext()
            v4.d.l(r0, r1)
            p1.f r0 = a6.b.l(r0)
            r6.setFontFamilyResolver(r0)
        L3e:
            i7.c r0 = r6.J
            r0.invoke(r7)
            return
    }

    @Override // android.view.View
    public final android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo r17) {
            r16 = this;
            r0 = r17
            java.lang.String r1 = "outAttrs"
            v4.d.m(r0, r1)
            q1.q r1 = r16.getPlatformTextInputPluginRegistry()
            l0.v r1 = r1.f7408b
            r2 = 0
            java.lang.Object r1 = r1.get(r2)
            q1.p r1 = (q1.p) r1
            if (r1 == 0) goto L19
            q1.l r1 = r1.f7404a
            goto L1a
        L19:
            r1 = r2
        L1a:
            if (r1 == 0) goto L1a5
            q1.a r1 = (q1.a) r1
            q1.c0 r1 = r1.f7375b
            r1.getClass()
            q1.i r2 = r1.f7384e
            java.lang.String r3 = "imeOptions"
            v4.d.m(r2, r3)
            q1.y r3 = r1.f7383d
            java.lang.String r4 = "textFieldValue"
            v4.d.m(r3, r4)
            int r4 = r2.f7399e
            r5 = 1
            boolean r6 = q1.h.a(r4, r5)
            r7 = 0
            r8 = 4
            r9 = 7
            r10 = 5
            r11 = 6
            r12 = 3
            r13 = 2
            boolean r14 = r2.f7395a
            if (r6 == 0) goto L49
            if (r14 == 0) goto L47
        L45:
            r6 = 6
            goto L80
        L47:
            r6 = 0
            goto L80
        L49:
            boolean r6 = q1.h.a(r4, r7)
            if (r6 == 0) goto L51
            r6 = 1
            goto L80
        L51:
            boolean r6 = q1.h.a(r4, r13)
            if (r6 == 0) goto L59
            r6 = 2
            goto L80
        L59:
            boolean r6 = q1.h.a(r4, r11)
            if (r6 == 0) goto L61
            r6 = 5
            goto L80
        L61:
            boolean r6 = q1.h.a(r4, r10)
            if (r6 == 0) goto L69
            r6 = 7
            goto L80
        L69:
            boolean r6 = q1.h.a(r4, r12)
            if (r6 == 0) goto L71
            r6 = 3
            goto L80
        L71:
            boolean r6 = q1.h.a(r4, r8)
            if (r6 == 0) goto L79
            r6 = 4
            goto L80
        L79:
            boolean r6 = q1.h.a(r4, r9)
            if (r6 == 0) goto L199
            goto L45
        L80:
            r0.imeOptions = r6
            int r6 = r2.f7398d
            boolean r15 = s4.h.x(r6, r5)
            if (r15 == 0) goto L8d
            r0.inputType = r5
            goto Le2
        L8d:
            boolean r15 = s4.h.x(r6, r13)
            if (r15 == 0) goto L9d
            r0.inputType = r5
            int r6 = r0.imeOptions
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r6 | r8
            r0.imeOptions = r6
            goto Le2
        L9d:
            boolean r15 = s4.h.x(r6, r12)
            if (r15 == 0) goto La6
            r0.inputType = r13
            goto Le2
        La6:
            boolean r8 = s4.h.x(r6, r8)
            if (r8 == 0) goto Laf
            r0.inputType = r12
            goto Le2
        Laf:
            boolean r8 = s4.h.x(r6, r10)
            if (r8 == 0) goto Lba
            r6 = 17
        Lb7:
            r0.inputType = r6
            goto Le2
        Lba:
            boolean r8 = s4.h.x(r6, r11)
            if (r8 == 0) goto Lc3
            r6 = 33
            goto Lb7
        Lc3:
            boolean r8 = s4.h.x(r6, r9)
            if (r8 == 0) goto Lcc
            r6 = 129(0x81, float:1.81E-43)
            goto Lb7
        Lcc:
            r8 = 8
            boolean r8 = s4.h.x(r6, r8)
            if (r8 == 0) goto Ld7
            r6 = 18
            goto Lb7
        Ld7:
            r8 = 9
            boolean r6 = s4.h.x(r6, r8)
            if (r6 == 0) goto L18d
            r6 = 8194(0x2002, float:1.1482E-41)
            goto Lb7
        Le2:
            if (r14 != 0) goto Lfc
            int r6 = r0.inputType
            r8 = r6 & 1
            if (r8 != r5) goto Lfc
            r8 = 131072(0x20000, float:1.83671E-40)
            r6 = r6 | r8
            r0.inputType = r6
            boolean r4 = q1.h.a(r4, r5)
            if (r4 == 0) goto Lfc
            int r4 = r0.imeOptions
            r6 = 1073741824(0x40000000, float:2.0)
            r4 = r4 | r6
            r0.imeOptions = r4
        Lfc:
            int r4 = r0.inputType
            r4 = r4 & r5
            if (r4 != r5) goto L102
            r7 = 1
        L102:
            boolean r4 = r2.f7397c
            if (r7 == 0) goto L135
            int r2 = r2.f7396b
            boolean r6 = q4.a.N(r2, r5)
            if (r6 == 0) goto L115
            int r2 = r0.inputType
            r2 = r2 | 4096(0x1000, float:5.74E-42)
        L112:
            r0.inputType = r2
            goto L12b
        L115:
            boolean r6 = q4.a.N(r2, r13)
            if (r6 == 0) goto L120
            int r2 = r0.inputType
            r2 = r2 | 8192(0x2000, float:1.148E-41)
            goto L112
        L120:
            boolean r2 = q4.a.N(r2, r12)
            if (r2 == 0) goto L12b
            int r2 = r0.inputType
            r2 = r2 | 16384(0x4000, float:2.2959E-41)
            goto L112
        L12b:
            if (r4 == 0) goto L135
            int r2 = r0.inputType
            r6 = 32768(0x8000, float:4.5918E-41)
            r2 = r2 | r6
            r0.inputType = r2
        L135:
            int r2 = k1.y.f5890c
            r2 = 32
            long r6 = r3.f7427b
            long r8 = r6 >> r2
            int r2 = (int) r8
            r0.initialSelStart = r2
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r8
            int r2 = (int) r6
            r0.initialSelEnd = r2
            k1.c r2 = r3.f7426a
            java.lang.String r2 = r2.f5765s
            u2.c.a(r0, r2)
            int r2 = r0.imeOptions
            r6 = 33554432(0x2000000, float:9.403955E-38)
            r2 = r2 | r6
            r0.imeOptions = r2
            boolean r2 = androidx.emoji2.text.l.c()
            if (r2 != 0) goto L15e
            goto L178
        L15e:
            androidx.emoji2.text.l r2 = androidx.emoji2.text.l.a()
            int r6 = r2.b()
            if (r6 != r5) goto L178
            android.os.Bundle r5 = r0.extras
            if (r5 != 0) goto L173
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            r0.extras = r5
        L173:
            androidx.emoji2.text.g r2 = r2.f1236e
            r2.C(r0)
        L178:
            q1.b0 r0 = new q1.b0
            r0.<init>(r1)
            q1.s r2 = new q1.s
            r2.<init>(r3, r0, r4)
            java.util.ArrayList r0 = r1.f7385f
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            r1.<init>(r2)
            r0.add(r1)
            goto L1a5
        L18d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Invalid Keyboard Type"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L199:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "invalid ImeAction"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L1a5:
            return r2
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r8 = this;
            super.onDetachedFromWindow()
            g1.l1 r0 = r8.getSnapshotObserver()
            l0.z r1 = r0.f4544a
            l0.h r1 = r1.f6252g
            if (r1 == 0) goto L10
            r1.a()
        L10:
            l0.z r0 = r0.f4544a
            d0.h r1 = r0.f6251f
            monitor-enter(r1)
            d0.h r0 = r0.f6251f     // Catch: java.lang.Throwable -> L49
            int r2 = r0.f3809u     // Catch: java.lang.Throwable -> L49
            if (r2 <= 0) goto L4b
            java.lang.Object[] r0 = r0.f3807s     // Catch: java.lang.Throwable -> L49
            r3 = 0
            r4 = 0
        L1f:
            r5 = r0[r4]     // Catch: java.lang.Throwable -> L49
            l0.y r5 = (l0.y) r5     // Catch: java.lang.Throwable -> L49
            d0.d r6 = r5.f6238e     // Catch: java.lang.Throwable -> L49
            r6.b()     // Catch: java.lang.Throwable -> L49
            d0.b r6 = r5.f6239f     // Catch: java.lang.Throwable -> L49
            r6.f3792a = r3     // Catch: java.lang.Throwable -> L49
            java.lang.Object r7 = r6.f3793b     // Catch: java.lang.Throwable -> L49
            java.lang.Object[] r7 = (java.lang.Object[]) r7     // Catch: java.lang.Throwable -> L49
            z6.k.H(r7)     // Catch: java.lang.Throwable -> L49
            java.lang.Object r6 = r6.f3794c     // Catch: java.lang.Throwable -> L49
            java.lang.Object[] r6 = (java.lang.Object[]) r6     // Catch: java.lang.Throwable -> L49
            z6.k.H(r6)     // Catch: java.lang.Throwable -> L49
            d0.d r6 = r5.f6244k     // Catch: java.lang.Throwable -> L49
            r6.b()     // Catch: java.lang.Throwable -> L49
            java.util.HashMap r5 = r5.f6245l     // Catch: java.lang.Throwable -> L49
            r5.clear()     // Catch: java.lang.Throwable -> L49
            int r4 = r4 + 1
            if (r4 < r2) goto L1f
            goto L4b
        L49:
            r0 = move-exception
            goto L8a
        L4b:
            monitor-exit(r1)
            androidx.compose.ui.platform.r r0 = r8.getViewTreeOwners()
            if (r0 == 0) goto L5f
            androidx.lifecycle.v r0 = r0.f1068a
            if (r0 == 0) goto L5f
            androidx.lifecycle.p r0 = r0.getLifecycle()
            if (r0 == 0) goto L5f
            r0.b(r8)
        L5f:
            boolean r0 = a()
            if (r0 == 0) goto L6e
            o0.a r0 = r8.K
            if (r0 == 0) goto L6e
            o0.g r1 = o0.g.f6819a
            r1.b(r0)
        L6e:
            android.view.ViewTreeObserver r0 = r8.getViewTreeObserver()
            androidx.compose.ui.platform.o r1 = r8.f868j0
            r0.removeOnGlobalLayoutListener(r1)
            android.view.ViewTreeObserver r0 = r8.getViewTreeObserver()
            androidx.compose.ui.platform.p r1 = r8.f869k0
            r0.removeOnScrollChangedListener(r1)
            android.view.ViewTreeObserver r0 = r8.getViewTreeObserver()
            androidx.compose.ui.platform.q r1 = r8.f870l0
            r0.removeOnTouchModeChangeListener(r1)
            return
        L8a:
            monitor-exit(r1)
            throw r0
    }

    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r2) {
            r1 = this;
            java.lang.String r0 = "canvas"
            v4.d.m(r2, r0)
            return
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean r1, int r2, android.graphics.Rect r3) {
            r0 = this;
            super.onFocusChanged(r1, r2, r3)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Owner FocusChanged("
            r2.<init>(r3)
            r2.append(r1)
            r3 = 41
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "Compose Focus"
            android.util.Log.d(r3, r2)
            if (r1 == 0) goto L30
            q0.e r1 = r0.getFocusOwner()
            q0.g r1 = (q0.g) r1
            q0.q r1 = r1.f7350a
            q0.p r2 = r1.C
            q0.p r3 = q0.p.f7371v
            if (r2 != r3) goto L3c
            q0.p r2 = q0.p.f7368s
            r1.C = r2
            goto L3c
        L30:
            q0.e r1 = r0.getFocusOwner()
            q0.g r1 = (q0.g) r1
            q0.q r1 = r1.f7350a
            r2 = 1
            androidx.compose.ui.focus.a.d(r1, r2, r2)
        L3c:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
            r1 = this;
            r.j0 r2 = r1.D0
            g1.t0 r0 = r1.U
            r0.f(r2)
            r2 = 0
            r1.S = r2
            r1.G()
            androidx.compose.ui.platform.x0 r2 = r1.Q
            if (r2 == 0) goto L1b
            androidx.compose.ui.platform.x0 r2 = r1.getAndroidViewsHandler$ui_release()
            int r5 = r5 - r3
            int r6 = r6 - r4
            r3 = 0
            r2.layout(r3, r3, r5, r6)
        L1b:
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r4, int r5) {
            r3 = this;
            g1.t0 r0 = r3.U
            java.lang.String r1 = "AndroidOwner:onMeasure"
            android.os.Trace.beginSection(r1)
            boolean r1 = r3.isAttachedToWindow()     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L18
            g1.i0 r1 = r3.getRoot()     // Catch: java.lang.Throwable -> L15
            r3.n(r1)     // Catch: java.lang.Throwable -> L15
            goto L18
        L15:
            r4 = move-exception
            goto La8
        L18:
            y6.e r4 = g(r4)     // Catch: java.lang.Throwable -> L15
            java.lang.Object r1 = r4.f10885s     // Catch: java.lang.Throwable -> L15
            java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Throwable -> L15
            int r1 = r1.intValue()     // Catch: java.lang.Throwable -> L15
            java.lang.Object r4 = r4.f10886t     // Catch: java.lang.Throwable -> L15
            java.lang.Number r4 = (java.lang.Number) r4     // Catch: java.lang.Throwable -> L15
            int r4 = r4.intValue()     // Catch: java.lang.Throwable -> L15
            y6.e r5 = g(r5)     // Catch: java.lang.Throwable -> L15
            java.lang.Object r2 = r5.f10885s     // Catch: java.lang.Throwable -> L15
            java.lang.Number r2 = (java.lang.Number) r2     // Catch: java.lang.Throwable -> L15
            int r2 = r2.intValue()     // Catch: java.lang.Throwable -> L15
            java.lang.Object r5 = r5.f10886t     // Catch: java.lang.Throwable -> L15
            java.lang.Number r5 = (java.lang.Number) r5     // Catch: java.lang.Throwable -> L15
            int r5 = r5.intValue()     // Catch: java.lang.Throwable -> L15
            long r4 = a6.b.a(r1, r4, r2, r5)     // Catch: java.lang.Throwable -> L15
            w1.a r1 = r3.S     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L53
            w1.a r1 = new w1.a     // Catch: java.lang.Throwable -> L15
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L15
            r3.S = r1     // Catch: java.lang.Throwable -> L15
            r1 = 0
            r3.T = r1     // Catch: java.lang.Throwable -> L15
            goto L5e
        L53:
            long r1 = r1.f9599a     // Catch: java.lang.Throwable -> L15
            boolean r1 = w1.a.b(r1, r4)     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L5e
            r1 = 1
            r3.T = r1     // Catch: java.lang.Throwable -> L15
        L5e:
            r0.o(r4)     // Catch: java.lang.Throwable -> L15
            r0.g()     // Catch: java.lang.Throwable -> L15
            g1.i0 r4 = r3.getRoot()     // Catch: java.lang.Throwable -> L15
            g1.p0 r4 = r4.Q     // Catch: java.lang.Throwable -> L15
            g1.o0 r4 = r4.f4573k     // Catch: java.lang.Throwable -> L15
            int r4 = r4.f4108s     // Catch: java.lang.Throwable -> L15
            g1.i0 r5 = r3.getRoot()     // Catch: java.lang.Throwable -> L15
            g1.p0 r5 = r5.Q     // Catch: java.lang.Throwable -> L15
            g1.o0 r5 = r5.f4573k     // Catch: java.lang.Throwable -> L15
            int r5 = r5.f4109t     // Catch: java.lang.Throwable -> L15
            r3.setMeasuredDimension(r4, r5)     // Catch: java.lang.Throwable -> L15
            androidx.compose.ui.platform.x0 r4 = r3.Q     // Catch: java.lang.Throwable -> L15
            if (r4 == 0) goto La4
            androidx.compose.ui.platform.x0 r4 = r3.getAndroidViewsHandler$ui_release()     // Catch: java.lang.Throwable -> L15
            g1.i0 r5 = r3.getRoot()     // Catch: java.lang.Throwable -> L15
            g1.p0 r5 = r5.Q     // Catch: java.lang.Throwable -> L15
            g1.o0 r5 = r5.f4573k     // Catch: java.lang.Throwable -> L15
            int r5 = r5.f4108s     // Catch: java.lang.Throwable -> L15
            r0 = 1073741824(0x40000000, float:2.0)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r0)     // Catch: java.lang.Throwable -> L15
            g1.i0 r1 = r3.getRoot()     // Catch: java.lang.Throwable -> L15
            g1.p0 r1 = r1.Q     // Catch: java.lang.Throwable -> L15
            g1.o0 r1 = r1.f4573k     // Catch: java.lang.Throwable -> L15
            int r1 = r1.f4109t     // Catch: java.lang.Throwable -> L15
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)     // Catch: java.lang.Throwable -> L15
            r4.measure(r5, r0)     // Catch: java.lang.Throwable -> L15
        La4:
            android.os.Trace.endSection()
            return
        La8:
            android.os.Trace.endSection()
            throw r4
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(android.view.ViewStructure r9, int r10) {
            r8 = this;
            boolean r10 = a()
            if (r10 == 0) goto L6e
            if (r9 == 0) goto L6e
            o0.a r10 = r8.K
            if (r10 == 0) goto L6e
            o0.d r0 = o0.d.f6817a
            o0.h r1 = r10.f6815b
            java.util.LinkedHashMap r2 = r1.f6820a
            int r2 = r2.size()
            int r2 = r0.a(r9, r2)
            java.util.LinkedHashMap r1 = r1.f6820a
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L24:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L6e
            java.lang.Object r3 = r1.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.Object r3 = r3.getValue()
            a2.a.v(r3)
            android.view.ViewStructure r6 = r0.b(r9, r2)
            if (r6 != 0) goto L4a
            int r2 = r2 + 1
            goto L24
        L4a:
            o0.f r7 = o0.f.f6818a
            android.view.autofill.AutofillId r9 = r7.a(r9)
            v4.d.j(r9)
            r7.g(r6, r9, r4)
            android.view.View r9 = r10.f6814a
            android.content.Context r9 = r9.getContext()
            java.lang.String r3 = r9.getPackageName()
            r9 = 0
            r5 = 0
            r1 = r6
            r2 = r4
            r4 = r9
            r0.d(r1, r2, r3, r4, r5)
            r9 = 1
            r7.h(r6, r9)
            r9 = 0
            throw r9
        L6e:
            return
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int r3) {
            r2 = this;
            boolean r0 = r2.f879t
            if (r0 == 0) goto L1c
            w1.i r0 = w1.i.f9613s
            if (r3 == 0) goto Le
            r1 = 1
            if (r3 == r1) goto Lc
            goto Le
        Lc:
            w1.i r0 = w1.i.f9614t
        Le:
            r2.setLayoutDirection(r0)
            q0.e r3 = r2.getFocusOwner()
            q0.g r3 = (q0.g) r3
            r3.getClass()
            r3.f7353d = r0
        L1c:
            return
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean r3) {
            r2 = this;
            androidx.compose.ui.platform.q2 r0 = r2.f887x
            c0.m1 r0 = r0.f1067a
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)
            r0.a(r1)
            r0 = 1
            r2.F0 = r0
            super.onWindowFocusChanged(r3)
            if (r3 == 0) goto L27
            boolean r3 = androidx.compose.ui.platform.n1.a()
            boolean r0 = r2.getShowLayoutBounds()
            if (r0 == r3) goto L27
            r2.setShowLayoutBounds(r3)
            g1.i0 r3 = r2.getRoot()
            m(r3)
        L27:
            return
    }

    public final boolean p(android.view.MotionEvent r4) {
            r3 = this;
            float r0 = r4.getX()
            float r4 = r4.getY()
            r1 = 0
            int r2 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r2 > 0) goto L25
            int r2 = r3.getWidth()
            float r2 = (float) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L25
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 > 0) goto L25
            int r0 = r3.getHeight()
            float r0 = (float) r0
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 > 0) goto L25
            r4 = 1
            goto L26
        L25:
            r4 = 0
        L26:
            return r4
    }

    public final boolean q(android.view.MotionEvent r5) {
            r4 = this;
            int r0 = r5.getPointerCount()
            r1 = 1
            if (r0 == r1) goto L8
            return r1
        L8:
            android.view.MotionEvent r0 = r4.f886w0
            if (r0 == 0) goto L25
            float r2 = r5.getRawX()
            float r3 = r0.getRawX()
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L25
            float r5 = r5.getRawY()
            float r0 = r0.getRawY()
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 != 0) goto L25
            r1 = 0
        L25:
            return r1
    }

    public final long r(long r5) {
            r4 = this;
            r4.z()
            float[] r0 = r4.f860b0
            long r5 = s0.z.d(r0, r5)
            float r0 = r0.c.c(r5)
            long r1 = r4.f864f0
            float r1 = r0.c.c(r1)
            float r1 = r1 + r0
            float r5 = r0.c.d(r5)
            long r2 = r4.f864f0
            float r6 = r0.c.d(r2)
            float r6 = r6 + r5
            long r5 = s7.z.f(r1, r6)
            return r5
    }

    public final void s(boolean r3) {
            r2 = this;
            g1.t0 r0 = r2.U
            java.lang.String r1 = "AndroidOwner:measureAndLayout"
            android.os.Trace.beginSection(r1)
            if (r3 == 0) goto Le
            r.j0 r3 = r2.D0     // Catch: java.lang.Throwable -> Lc
            goto Lf
        Lc:
            r3 = move-exception
            goto L20
        Le:
            r3 = 0
        Lf:
            boolean r3 = r0.f(r3)     // Catch: java.lang.Throwable -> Lc
            if (r3 == 0) goto L18
            r2.requestLayout()     // Catch: java.lang.Throwable -> Lc
        L18:
            r3 = 0
            r0.a(r3)     // Catch: java.lang.Throwable -> Lc
            android.os.Trace.endSection()
            return
        L20:
            android.os.Trace.endSection()
            throw r3
    }

    public final void setConfigurationChangeObserver(i7.c r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            v4.d.m(r2, r0)
            r1.J = r2
            return
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long r1) {
            r0 = this;
            r0.f862d0 = r1
            return
    }

    public final void setOnViewTreeOwnersAvailable(i7.c r2) {
            r1 = this;
            java.lang.String r0 = "callback"
            v4.d.m(r2, r0)
            androidx.compose.ui.platform.r r0 = r1.getViewTreeOwners()
            if (r0 == 0) goto Le
            r2.invoke(r0)
        Le:
            boolean r0 = r1.isAttachedToWindow()
            if (r0 != 0) goto L16
            r1.f867i0 = r2
        L16:
            return
    }

    @Override // g1.j1
    public void setShowLayoutBounds(boolean r1) {
            r0 = this;
            r0.P = r1
            return
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
            r1 = this;
            r0 = 0
            return r0
    }

    public final void t(g1.g1 r2, boolean r3) {
            r1 = this;
            java.lang.String r0 = "layer"
            v4.d.m(r2, r0)
            java.util.ArrayList r0 = r1.E
            if (r3 != 0) goto L18
            boolean r3 = r1.G
            if (r3 != 0) goto L2e
            r0.remove(r2)
            java.util.ArrayList r3 = r1.F
            if (r3 == 0) goto L2e
            r3.remove(r2)
            goto L2e
        L18:
            boolean r3 = r1.G
            if (r3 != 0) goto L20
            r0.add(r2)
            goto L2e
        L20:
            java.util.ArrayList r3 = r1.F
            if (r3 != 0) goto L2b
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r1.F = r3
        L2b:
            r3.add(r2)
        L2e:
            return
    }

    public final void u() {
            r6 = this;
            boolean r0 = r6.L
            r1 = 0
            if (r0 == 0) goto L2e
            g1.l1 r0 = r6.getSnapshotObserver()
            l0.z r0 = r0.f4544a
            r0.getClass()
            d0.h r2 = r0.f6251f
            monitor-enter(r2)
            d0.h r0 = r0.f6251f     // Catch: java.lang.Throwable -> L26
            int r3 = r0.f3809u     // Catch: java.lang.Throwable -> L26
            if (r3 <= 0) goto L28
            java.lang.Object[] r0 = r0.f3807s     // Catch: java.lang.Throwable -> L26
            r4 = 0
        L1a:
            r5 = r0[r4]     // Catch: java.lang.Throwable -> L26
            l0.y r5 = (l0.y) r5     // Catch: java.lang.Throwable -> L26
            r5.d()     // Catch: java.lang.Throwable -> L26
            int r4 = r4 + 1
            if (r4 < r3) goto L1a
            goto L28
        L26:
            r0 = move-exception
            goto L2c
        L28:
            monitor-exit(r2)
            r6.L = r1
            goto L2e
        L2c:
            monitor-exit(r2)
            throw r0
        L2e:
            androidx.compose.ui.platform.x0 r0 = r6.Q
            if (r0 == 0) goto L35
            e(r0)
        L35:
            d0.h r0 = r6.f891z0
            boolean r0 = r0.k()
            if (r0 == 0) goto L5d
            d0.h r0 = r6.f891z0
            int r0 = r0.f3809u
            r2 = 0
        L42:
            if (r2 >= r0) goto L57
            d0.h r3 = r6.f891z0
            java.lang.Object[] r3 = r3.f3807s
            r4 = r3[r2]
            i7.a r4 = (i7.a) r4
            r5 = 0
            r3[r2] = r5
            if (r4 == 0) goto L54
            r4.invoke()
        L54:
            int r2 = r2 + 1
            goto L42
        L57:
            d0.h r2 = r6.f891z0
            r2.n(r1, r0)
            goto L35
        L5d:
            return
    }

    public final void v(g1.i0 r3) {
            r2 = this;
            java.lang.String r0 = "layoutNode"
            v4.d.m(r3, r0)
            androidx.compose.ui.platform.h0 r0 = r2.C
            r0.getClass()
            r1 = 1
            r0.f1008s = r1
            boolean r1 = r0.s()
            if (r1 != 0) goto L14
            goto L17
        L14:
            r0.t(r3)
        L17:
            return
    }

    public final void w(g1.i0 r2, boolean r3, boolean r4) {
            r1 = this;
            java.lang.String r0 = "layoutNode"
            v4.d.m(r2, r0)
            g1.t0 r0 = r1.U
            if (r3 == 0) goto L13
            boolean r3 = r0.l(r2, r4)
            if (r3 == 0) goto L1a
        Lf:
            r1.C(r2)
            goto L1a
        L13:
            boolean r3 = r0.n(r2, r4)
            if (r3 == 0) goto L1a
            goto Lf
        L1a:
            return
    }

    public final void x(g1.i0 r3, boolean r4, boolean r5) {
            r2 = this;
            java.lang.String r0 = "layoutNode"
            v4.d.m(r3, r0)
            r0 = 0
            g1.t0 r1 = r2.U
            if (r4 == 0) goto L14
            boolean r3 = r1.k(r3, r5)
            if (r3 == 0) goto L1b
        L10:
            r2.C(r0)
            goto L1b
        L14:
            boolean r3 = r1.m(r3, r5)
            if (r3 == 0) goto L1b
            goto L10
        L1b:
            return
    }

    public final void y() {
            r3 = this;
            androidx.compose.ui.platform.h0 r0 = r3.C
            r1 = 1
            r0.f1008s = r1
            boolean r2 = r0.s()
            if (r2 == 0) goto L18
            boolean r2 = r0.C
            if (r2 != 0) goto L18
            r0.C = r1
            android.os.Handler r1 = r0.f999j
            androidx.activity.b r0 = r0.D
            r1.post(r0)
        L18:
            return
    }

    public final void z() {
            r6 = this;
            boolean r0 = r6.f863e0
            if (r0 != 0) goto L4e
            long r0 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
            long r2 = r6.f862d0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L4e
            r6.f862d0 = r0
            androidx.compose.ui.platform.y0 r0 = r6.E0
            float[] r1 = r6.f860b0
            r0.a(r6, r1)
            float[] r0 = r6.f861c0
            androidx.compose.ui.platform.j1.p(r1, r0)
            android.view.ViewParent r0 = r6.getParent()
            r1 = r6
        L21:
            boolean r2 = r0 instanceof android.view.ViewGroup
            if (r2 == 0) goto L30
            r1 = r0
            android.view.View r1 = (android.view.View) r1
            r0 = r1
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            android.view.ViewParent r0 = r0.getParent()
            goto L21
        L30:
            int[] r0 = r6.f859a0
            r1.getLocationOnScreen(r0)
            r2 = 0
            r3 = r0[r2]
            float r3 = (float) r3
            r4 = 1
            r5 = r0[r4]
            float r5 = (float) r5
            r1.getLocationInWindow(r0)
            r1 = r0[r2]
            float r1 = (float) r1
            r0 = r0[r4]
            float r0 = (float) r0
            float r3 = r3 - r1
            float r5 = r5 - r0
            long r0 = s7.z.f(r3, r5)
            r6.f864f0 = r0
        L4e:
            return
    }
}
