package androidx.compose.ui.platform;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends r2.c {
    public static final int[] G = null;
    public final java.util.LinkedHashMap A;
    public androidx.compose.ui.platform.c0 B;
    public boolean C;
    public final androidx.activity.b D;
    public final java.util.ArrayList E;
    public final p.d0 F;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.platform.AndroidComposeView f993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.view.accessibility.AccessibilityManager f995f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.ui.platform.v f996g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.ui.platform.w f997h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public java.util.List f998i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final android.os.Handler f999j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.recyclerview.widget.p0 f1000k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1001l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final o.l f1002m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final o.l f1003n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1004o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public java.lang.Integer f1005p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final o.c f1006q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final u7.c f1007r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1008s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public androidx.compose.ui.platform.b0 f1009t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public java.util.Map f1010u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final o.c f1011v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final java.util.HashMap f1012w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final java.util.HashMap f1013x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final java.lang.String f1014y;
    public final java.lang.String z;

    static {
            r0 = 32
            int[] r0 = new int[r0]
            r0 = {x000a: FILL_ARRAY_DATA , data: [2131296272, 2131296273, 2131296284, 2131296295, 2131296298, 2131296299, 2131296300, 2131296301, 2131296302, 2131296303, 2131296274, 2131296275, 2131296276, 2131296277, 2131296278, 2131296279, 2131296280, 2131296281, 2131296282, 2131296283, 2131296285, 2131296286, 2131296287, 2131296288, 2131296289, 2131296290, 2131296291, 2131296292, 2131296293, 2131296294, 2131296296, 2131296297} // fill-array
            androidx.compose.ui.platform.h0.G = r0
            return
    }

    public h0(androidx.compose.ui.platform.AndroidComposeView r6) {
            r5 = this;
            java.lang.String r0 = "view"
            v4.d.m(r6, r0)
            r5.<init>()
            r5.f993d = r6
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r5.f994e = r0
            android.content.Context r1 = r6.getContext()
            java.lang.String r2 = "accessibility"
            java.lang.Object r1 = r1.getSystemService(r2)
            java.lang.String r2 = "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager"
            v4.d.k(r1, r2)
            android.view.accessibility.AccessibilityManager r1 = (android.view.accessibility.AccessibilityManager) r1
            r5.f995f = r1
            androidx.compose.ui.platform.v r2 = new androidx.compose.ui.platform.v
            r2.<init>(r5)
            r5.f996g = r2
            androidx.compose.ui.platform.w r2 = new androidx.compose.ui.platform.w
            r2.<init>(r5)
            r5.f997h = r2
            r2 = -1
            java.util.List r1 = r1.getEnabledAccessibilityServiceList(r2)
            r5.f998i = r1
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            r1.<init>(r3)
            r5.f999j = r1
            androidx.recyclerview.widget.p0 r1 = new androidx.recyclerview.widget.p0
            androidx.compose.ui.platform.a0 r3 = new androidx.compose.ui.platform.a0
            r3.<init>(r5)
            r4 = 3
            r1.<init>(r4, r3)
            r5.f1000k = r1
            r5.f1001l = r0
            o.l r0 = new o.l
            r0.<init>()
            r5.f1002m = r0
            o.l r0 = new o.l
            r0.<init>()
            r5.f1003n = r0
            r5.f1004o = r2
            o.c r0 = new o.c
            r0.<init>()
            r5.f1006q = r0
            r0 = 0
            r1 = 6
            u7.c r0 = s7.z.b(r2, r0, r1)
            r5.f1007r = r0
            r0 = 1
            r5.f1008s = r0
            z6.r r0 = z6.r.f11104s
            r5.f1010u = r0
            o.c r1 = new o.c
            r1.<init>()
            r5.f1011v = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r5.f1012w = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r5.f1013x = r1
            java.lang.String r1 = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL"
            r5.f1014y = r1
            java.lang.String r1 = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL"
            r5.z = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r5.A = r1
            androidx.compose.ui.platform.c0 r1 = new androidx.compose.ui.platform.c0
            i1.l r2 = r6.getSemanticsOwner()
            i1.k r2 = r2.a()
            r1.<init>(r2, r0)
            r5.B = r1
            i.f r0 = new i.f
            r1 = 2
            r0.<init>(r1, r5)
            r6.addOnAttachStateChangeListener(r0)
            androidx.activity.b r6 = new androidx.activity.b
            r0 = 8
            r6.<init>(r0, r5)
            r5.D = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r5.E = r6
            p.d0 r6 = new p.d0
            r0 = 16
            r6.<init>(r0, r5)
            r5.F = r6
            return
    }

    public static /* synthetic */ void A(androidx.compose.ui.platform.h0 r1, int r2, int r3, java.lang.Integer r4, int r5) {
            r5 = r5 & 4
            r0 = 0
            if (r5 == 0) goto L6
            r4 = r0
        L6:
            r1.z(r2, r3, r4, r0)
            return
    }

    public static final void H(java.util.ArrayList r4, java.util.LinkedHashMap r5, androidx.compose.ui.platform.h0 r6, boolean r7, i1.k r8) {
            r4.add(r8)
            i1.f r0 = r8.g()
            i1.q r1 = i1.n.f5206l
            java.lang.Object r0 = a6.b.w(r0, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            boolean r0 = v4.d.c(r0, r2)
            r2 = 0
            boolean r3 = r8.f5181b
            if (r0 == 0) goto L1b
            goto L46
        L1b:
            i1.f r0 = r8.g()
            java.lang.Object r0 = a6.b.w(r0, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = v4.d.c(r0, r1)
            if (r0 != 0) goto L5e
            i1.f r0 = r8.g()
            i1.q r1 = i1.n.f5200f
            boolean r0 = r0.b(r1)
            if (r0 != 0) goto L5e
            i1.f r0 = r8.g()
            i1.q r1 = i1.e.f5156d
            boolean r0 = r0.b(r1)
            if (r0 == 0) goto L46
            goto L5e
        L46:
            r0 = r3 ^ 1
            java.util.List r8 = r8.f(r0, r2)
            int r0 = r8.size()
        L50:
            if (r2 >= r0) goto L77
            java.lang.Object r1 = r8.get(r2)
            i1.k r1 = (i1.k) r1
            H(r4, r5, r6, r7, r1)
            int r2 = r2 + 1
            goto L50
        L5e:
            int r4 = r8.f5186g
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r0 = r3 ^ 1
            java.util.List r8 = r8.f(r0, r2)
            java.util.Collection r8 = (java.util.Collection) r8
            java.util.ArrayList r8 = z6.o.T0(r8)
            java.util.ArrayList r6 = r6.G(r8, r7)
            r5.put(r4, r6)
        L77:
            return
    }

    public static java.lang.CharSequence I(java.lang.CharSequence r3) {
            if (r3 == 0) goto L37
            int r0 = r3.length()
            if (r0 != 0) goto L9
            goto L37
        L9:
            int r0 = r3.length()
            r1 = 100000(0x186a0, float:1.4013E-40)
            if (r0 > r1) goto L13
            goto L37
        L13:
            r0 = 99999(0x1869f, float:1.40128E-40)
            char r2 = r3.charAt(r0)
            boolean r2 = java.lang.Character.isHighSurrogate(r2)
            if (r2 == 0) goto L2d
            char r2 = r3.charAt(r1)
            boolean r2 = java.lang.Character.isLowSurrogate(r2)
            if (r2 == 0) goto L2d
            r1 = 99999(0x1869f, float:1.40128E-40)
        L2d:
            r0 = 0
            java.lang.CharSequence r3 = r3.subSequence(r0, r1)
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize"
            v4.d.k(r3, r0)
        L37:
            return r3
    }

    public static java.lang.String r(i1.k r3) {
            r0 = 0
            if (r3 != 0) goto L4
            return r0
        L4:
            i1.q r1 = i1.n.f5195a
            i1.f r3 = r3.f5185f
            boolean r2 = r3.b(r1)
            if (r2 == 0) goto L19
            java.lang.Object r3 = r3.d(r1)
            java.util.List r3 = (java.util.List) r3
            java.lang.String r3 = q4.a.O(r3)
            return r3
        L19:
            i1.q r1 = i1.e.f5159g
            boolean r1 = r3.b(r1)
            if (r1 == 0) goto L2e
            i1.q r1 = i1.n.f5213s
            java.lang.Object r3 = a6.b.w(r3, r1)
            k1.c r3 = (k1.c) r3
            if (r3 == 0) goto L2d
            java.lang.String r0 = r3.f5765s
        L2d:
            return r0
        L2e:
            i1.q r1 = i1.n.f5212r
            java.lang.Object r3 = a6.b.w(r3, r1)
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto L42
            java.lang.Object r3 = z6.o.F0(r3)
            k1.c r3 = (k1.c) r3
            if (r3 == 0) goto L42
            java.lang.String r0 = r3.f5765s
        L42:
            return r0
    }

    public static final boolean u(i1.d r3, float r4) {
            i7.a r0 = r3.f5150a
            r1 = 0
            int r2 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r2 >= 0) goto L15
            java.lang.Object r2 = r0.invoke()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            int r2 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r2 > 0) goto L33
        L15:
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 <= 0) goto L35
            java.lang.Object r4 = r0.invoke()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            i7.a r3 = r3.f5151b
            java.lang.Object r3 = r3.invoke()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 >= 0) goto L35
        L33:
            r3 = 1
            goto L36
        L35:
            r3 = 0
        L36:
            return r3
    }

    public static final boolean v(i1.d r4) {
            i7.a r0 = r4.f5150a
            java.lang.Object r1 = r0.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            r2 = 0
            boolean r3 = r4.f5152c
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 <= 0) goto L15
            if (r3 == 0) goto L31
        L15:
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            i7.a r4 = r4.f5151b
            java.lang.Object r4 = r4.invoke()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 >= 0) goto L33
            if (r3 == 0) goto L33
        L31:
            r4 = 1
            goto L34
        L33:
            r4 = 0
        L34:
            return r4
    }

    public static final boolean w(i1.d r3) {
            i7.a r0 = r3.f5150a
            java.lang.Object r1 = r0.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            i7.a r2 = r3.f5151b
            java.lang.Object r2 = r2.invoke()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            boolean r3 = r3.f5152c
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto L20
            if (r3 == 0) goto L31
        L20:
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L33
            if (r3 == 0) goto L33
        L31:
            r3 = 1
            goto L34
        L33:
            r3 = 0
        L34:
            return r3
    }

    public final void B(int r2, int r3, java.lang.String r4) {
            r1 = this;
            int r2 = r1.x(r2)
            r0 = 32
            android.view.accessibility.AccessibilityEvent r2 = r1.m(r2, r0)
            r2.setContentChangeTypes(r3)
            if (r4 == 0) goto L16
            java.util.List r3 = r2.getText()
            r3.add(r4)
        L16:
            r1.y(r2)
            return
    }

    public final void C(int r7) {
            r6 = this;
            androidx.compose.ui.platform.b0 r0 = r6.f1009t
            if (r0 == 0) goto L46
            i1.k r1 = r0.f918a
            int r2 = r1.f5186g
            if (r7 == r2) goto Lb
            return
        Lb:
            long r2 = android.os.SystemClock.uptimeMillis()
            long r4 = r0.f923f
            long r2 = r2 - r4
            r4 = 1000(0x3e8, double:4.94E-321)
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 > 0) goto L46
            int r7 = r1.f5186g
            int r7 = r6.x(r7)
            r2 = 131072(0x20000, float:1.83671E-40)
            android.view.accessibility.AccessibilityEvent r7 = r6.m(r7, r2)
            int r2 = r0.f921d
            r7.setFromIndex(r2)
            int r2 = r0.f922e
            r7.setToIndex(r2)
            int r2 = r0.f919b
            r7.setAction(r2)
            int r0 = r0.f920c
            r7.setMovementGranularity(r0)
            java.util.List r0 = r7.getText()
            java.lang.String r1 = r(r1)
            r0.add(r1)
            r6.y(r7)
        L46:
            r7 = 0
            r6.f1009t = r7
            return
    }

    public final void D(i1.k r11, androidx.compose.ui.platform.c0 r12) {
            r10 = this;
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r1 = 0
            r2 = 1
            java.util.List r3 = r11.f(r1, r2)
            int r4 = r3.size()
            r5 = 0
        L10:
            g1.i0 r6 = r11.f5182c
            if (r5 >= r4) goto L46
            java.lang.Object r7 = r3.get(r5)
            i1.k r7 = (i1.k) r7
            java.util.Map r8 = r10.q()
            int r9 = r7.f5186g
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            boolean r8 = r8.containsKey(r9)
            if (r8 == 0) goto L43
            java.util.LinkedHashSet r8 = r12.f930c
            int r7 = r7.f5186g
            java.lang.Integer r9 = java.lang.Integer.valueOf(r7)
            boolean r8 = r8.contains(r9)
            if (r8 != 0) goto L3c
            r10.t(r6)
            return
        L3c:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r7)
            r0.add(r6)
        L43:
            int r5 = r5 + 1
            goto L10
        L46:
            java.util.LinkedHashSet r12 = r12.f930c
            java.util.Iterator r12 = r12.iterator()
        L4c:
            boolean r3 = r12.hasNext()
            if (r3 == 0) goto L6a
            java.lang.Object r3 = r12.next()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            boolean r3 = r0.contains(r3)
            if (r3 != 0) goto L4c
            r10.t(r6)
            return
        L6a:
            java.util.List r11 = r11.f(r1, r2)
            int r12 = r11.size()
        L72:
            if (r1 >= r12) goto La1
            java.lang.Object r0 = r11.get(r1)
            i1.k r0 = (i1.k) r0
            java.util.Map r2 = r10.q()
            int r3 = r0.f5186g
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            boolean r2 = r2.containsKey(r3)
            if (r2 == 0) goto L9e
            java.util.LinkedHashMap r2 = r10.A
            int r3 = r0.f5186g
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r2 = r2.get(r3)
            v4.d.j(r2)
            androidx.compose.ui.platform.c0 r2 = (androidx.compose.ui.platform.c0) r2
            r10.D(r0, r2)
        L9e:
            int r1 = r1 + 1
            goto L72
        La1:
            return
    }

    public final void E(g1.i0 r3, o.c r4) {
            r2 = this;
            boolean r0 = r3.u()
            if (r0 != 0) goto L7
            return
        L7:
            androidx.compose.ui.platform.AndroidComposeView r0 = r2.f993d
            androidx.compose.ui.platform.x0 r0 = r0.getAndroidViewsHandler$ui_release()
            java.util.HashMap r0 = r0.getLayoutNodeToHolder()
            boolean r0 = r0.containsKey(r3)
            if (r0 == 0) goto L18
            return
        L18:
            g1.q1 r0 = s4.h.J(r3)
            if (r0 != 0) goto L2f
            androidx.compose.ui.platform.t r0 = androidx.compose.ui.platform.t.G
            g1.i0 r0 = androidx.compose.ui.platform.j1.l(r3, r0)
            if (r0 == 0) goto L2b
            g1.q1 r0 = s4.h.J(r0)
            goto L2c
        L2b:
            r0 = 0
        L2c:
            if (r0 != 0) goto L2f
            return
        L2f:
            i1.f r1 = g1.h.i(r0)
            boolean r1 = r1.f5173t
            if (r1 != 0) goto L46
            androidx.compose.ui.platform.t r1 = androidx.compose.ui.platform.t.F
            g1.i0 r3 = androidx.compose.ui.platform.j1.l(r3, r1)
            if (r3 == 0) goto L46
            g1.q1 r3 = s4.h.J(r3)
            if (r3 == 0) goto L46
            r0 = r3
        L46:
            g1.i0 r3 = g1.h.q(r0)
            int r3 = r3.f4515t
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            boolean r4 = r4.add(r0)
            if (r4 != 0) goto L57
            return
        L57:
            int r3 = r2.x(r3)
            r4 = 1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r0 = 8
            r1 = 2048(0x800, float:2.87E-42)
            A(r2, r3, r1, r4, r0)
            return
    }

    public final boolean F(i1.k r11, int r12, int r13, boolean r14) {
            r10 = this;
            i1.q r0 = i1.e.f5158f
            i1.f r1 = r11.f5185f
            boolean r2 = r1.b(r0)
            r3 = 0
            if (r2 == 0) goto L34
            boolean r2 = androidx.compose.ui.platform.j1.d(r11)
            if (r2 == 0) goto L34
            java.lang.Object r11 = r1.d(r0)
            i1.a r11 = (i1.a) r11
            y6.a r11 = r11.f5144b
            i7.f r11 = (i7.f) r11
            if (r11 == 0) goto L33
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r14)
            java.lang.Object r11 = r11.invoke(r12, r13, r14)
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r3 = r11.booleanValue()
        L33:
            return r3
        L34:
            if (r12 != r13) goto L3b
            int r14 = r10.f1004o
            if (r13 != r14) goto L3b
            return r3
        L3b:
            java.lang.String r9 = r(r11)
            if (r9 != 0) goto L42
            return r3
        L42:
            if (r12 < 0) goto L4d
            if (r12 != r13) goto L4d
            int r14 = r9.length()
            if (r13 > r14) goto L4d
            goto L4e
        L4d:
            r12 = -1
        L4e:
            r10.f1004o = r12
            int r12 = r9.length()
            r13 = 1
            if (r12 <= 0) goto L58
            r3 = 1
        L58:
            int r11 = r11.f5186g
            int r5 = r10.x(r11)
            r12 = 0
            if (r3 == 0) goto L69
            int r14 = r10.f1004o
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            r6 = r14
            goto L6a
        L69:
            r6 = r12
        L6a:
            if (r3 == 0) goto L74
            int r14 = r10.f1004o
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            r7 = r14
            goto L75
        L74:
            r7 = r12
        L75:
            if (r3 == 0) goto L7f
            int r12 = r9.length()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
        L7f:
            r8 = r12
            r4 = r10
            android.view.accessibility.AccessibilityEvent r12 = r4.n(r5, r6, r7, r8, r9)
            r10.y(r12)
            r10.C(r11)
            return r13
    }

    public final java.util.ArrayList G(java.util.ArrayList r20, boolean r21) {
            r19 = this;
            r0 = r21
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r3 = r20.size()
            r5 = 0
        L11:
            if (r5 >= r3) goto L23
            r6 = r20
            java.lang.Object r7 = r6.get(r5)
            i1.k r7 = (i1.k) r7
            r8 = r19
            H(r2, r1, r8, r0, r7)
            int r5 = r5 + 1
            goto L11
        L23:
            r8 = r19
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r5 = v4.d.K(r2)
            if (r5 < 0) goto L103
            r7 = 0
        L31:
            java.lang.Object r9 = r2.get(r7)
            i1.k r9 = (i1.k) r9
            if (r7 == 0) goto Le1
            r0.d r10 = r9.e()
            r0.d r11 = r9.e()
            int r12 = v4.d.K(r3)
            if (r12 < 0) goto Le1
            r13 = 0
        L48:
            java.lang.Object r14 = r3.get(r13)
            y6.e r14 = (y6.e) r14
            java.lang.Object r14 = r14.f10885s
            r0.d r14 = (r0.d) r14
            float r15 = r14.f7790b
            float r4 = r14.f7792d
            int r16 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r16 < 0) goto L60
            r16 = r2
        L5c:
            r18 = r10
            goto Ld5
        L60:
            float r6 = r10.f7790b
            r16 = r2
            float r2 = r11.f7792d
            int r17 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r17 < 0) goto L6b
            goto L5c
        L6b:
            java.lang.Float r15 = java.lang.Float.valueOf(r15)
            float r15 = r15.floatValue()
            java.lang.Float r17 = java.lang.Float.valueOf(r6)
            float r8 = r17.floatValue()
            float r8 = java.lang.Math.max(r15, r8)
            java.lang.Float r15 = java.lang.Float.valueOf(r4)
            float r15 = r15.floatValue()
            java.lang.Float r17 = java.lang.Float.valueOf(r2)
            r18 = r10
            float r10 = r17.floatValue()
            float r10 = java.lang.Math.min(r15, r10)
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 >= 0) goto Ld5
            r0.d r8 = new r0.d
            float r10 = r14.f7789a
            r11 = 0
            float r10 = java.lang.Math.max(r10, r11)
            float r11 = r14.f7790b
            float r6 = java.lang.Math.max(r11, r6)
            float r11 = r14.f7791c
            r12 = 2139095040(0x7f800000, float:Infinity)
            float r11 = java.lang.Math.min(r11, r12)
            float r2 = java.lang.Math.min(r4, r2)
            r8.<init>(r10, r6, r11, r2)
            y6.e r2 = new y6.e
            java.lang.Object r4 = r3.get(r13)
            y6.e r4 = (y6.e) r4
            java.lang.Object r4 = r4.f10886t
            r2.<init>(r8, r4)
            r3.set(r13, r2)
            java.lang.Object r2 = r3.get(r13)
            y6.e r2 = (y6.e) r2
            java.lang.Object r2 = r2.f10886t
            java.util.List r2 = (java.util.List) r2
            r2.add(r9)
            goto Lf9
        Ld5:
            if (r13 == r12) goto Le3
            int r13 = r13 + 1
            r8 = r19
            r2 = r16
            r10 = r18
            goto L48
        Le1:
            r16 = r2
        Le3:
            r0.d r2 = r9.e()
            y6.e r4 = new y6.e
            r6 = 1
            i1.k[] r8 = new i1.k[r6]
            r6 = 0
            r8[r6] = r9
            java.util.ArrayList r6 = v4.d.V(r8)
            r4.<init>(r2, r6)
            r3.add(r4)
        Lf9:
            if (r7 == r5) goto L103
            int r7 = r7 + 1
            r8 = r19
            r2 = r16
            goto L31
        L103:
            r2 = 2
            i7.c[] r4 = new i7.c[r2]
            androidx.compose.ui.platform.t r5 = androidx.compose.ui.platform.t.H
            r6 = 0
            r4[r6] = r5
            androidx.compose.ui.platform.t r5 = androidx.compose.ui.platform.t.I
            r6 = 1
            r4[r6] = r5
            b7.a r4 = w4.c6.c(r4)
            z6.l.z0(r3, r4)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r5 = r3.size()
            r6 = 0
        L121:
            if (r6 >= r5) goto L1ac
            java.lang.Object r7 = r3.get(r6)
            y6.e r7 = (y6.e) r7
            java.lang.Object r8 = r7.f10886t
            java.util.List r8 = (java.util.List) r8
            r9 = 4
            i7.c[] r10 = new i7.c[r9]
            androidx.compose.ui.platform.t r11 = androidx.compose.ui.platform.t.B
            r12 = 0
            r10[r12] = r11
            androidx.compose.ui.platform.t r11 = androidx.compose.ui.platform.t.C
            r12 = 1
            r10[r12] = r11
            androidx.compose.ui.platform.t r11 = androidx.compose.ui.platform.t.D
            r10[r2] = r11
            androidx.compose.ui.platform.t r11 = androidx.compose.ui.platform.t.E
            r12 = 3
            r10[r12] = r11
            b7.a r10 = w4.c6.c(r10)
            if (r0 == 0) goto L161
            i7.c[] r9 = new i7.c[r9]
            androidx.compose.ui.platform.t r10 = androidx.compose.ui.platform.t.f1093x
            r11 = 0
            r9[r11] = r10
            androidx.compose.ui.platform.t r10 = androidx.compose.ui.platform.t.f1094y
            r11 = 1
            r9[r11] = r10
            androidx.compose.ui.platform.t r10 = androidx.compose.ui.platform.t.z
            r9[r2] = r10
            androidx.compose.ui.platform.t r10 = androidx.compose.ui.platform.t.A
            r9[r12] = r10
            b7.a r10 = w4.c6.c(r9)
        L161:
            g1.d0 r9 = g1.i0.f4510f0
            androidx.compose.ui.platform.e0 r11 = new androidx.compose.ui.platform.e0
            r12 = 0
            r11.<init>(r10, r12, r9)
            androidx.compose.ui.platform.f0 r9 = new androidx.compose.ui.platform.f0
            r9.<init>(r12, r11)
            z6.l.z0(r8, r9)
            java.lang.Object r7 = r7.f10886t
            java.util.List r7 = (java.util.List) r7
            int r8 = r7.size()
            r9 = 0
        L17a:
            if (r9 >= r8) goto L1a6
            java.lang.Object r10 = r7.get(r9)
            i1.k r10 = (i1.k) r10
            int r11 = r10.f5186g
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.Object r11 = r1.get(r11)
            java.util.List r11 = (java.util.List) r11
            if (r11 == 0) goto L196
            java.util.Collection r11 = (java.util.Collection) r11
            r10 = r11
            r11 = 1
            r13 = 0
            goto L1a0
        L196:
            r11 = 1
            i1.k[] r12 = new i1.k[r11]
            r13 = 0
            r12[r13] = r10
            java.util.ArrayList r10 = v4.d.V(r12)
        L1a0:
            r4.addAll(r10)
            int r9 = r9 + 1
            goto L17a
        L1a6:
            r11 = 1
            r13 = 0
            int r6 = r6 + 1
            goto L121
        L1ac:
            return r4
    }

    @Override // r2.c
    public final androidx.recyclerview.widget.p0 b(android.view.View r2) {
            r1 = this;
            java.lang.String r0 = "host"
            v4.d.m(r2, r0)
            androidx.recyclerview.widget.p0 r2 = r1.f1000k
            return r2
    }

    public final void j(int r18, android.view.accessibility.AccessibilityNodeInfo r19, java.lang.String r20, android.os.Bundle r21) {
            r17 = this;
            r0 = r17
            r1 = r20
            r2 = r21
            java.util.Map r3 = r17.q()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r18)
            java.lang.Object r3 = r3.get(r4)
            androidx.compose.ui.platform.d2 r3 = (androidx.compose.ui.platform.d2) r3
            if (r3 == 0) goto L26f
            i1.k r3 = r3.f952a
            if (r3 != 0) goto L1c
            goto L26f
        L1c:
            java.lang.String r4 = r(r3)
            java.lang.String r5 = r0.f1014y
            boolean r5 = v4.d.c(r1, r5)
            if (r5 == 0) goto L43
            java.util.HashMap r2 = r0.f1012w
            java.lang.Integer r3 = java.lang.Integer.valueOf(r18)
            java.lang.Object r2 = r2.get(r3)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L26f
        L36:
            android.os.Bundle r3 = r19.getExtras()
            int r2 = r2.intValue()
            r3.putInt(r1, r2)
            goto L26f
        L43:
            java.lang.String r5 = r0.z
            boolean r5 = v4.d.c(r1, r5)
            if (r5 == 0) goto L5a
            java.util.HashMap r2 = r0.f1013x
            java.lang.Integer r3 = java.lang.Integer.valueOf(r18)
            java.lang.Object r2 = r2.get(r3)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L26f
            goto L36
        L5a:
            i1.q r5 = i1.e.f5153a
            i1.f r6 = r3.f5185f
            boolean r7 = r6.b(r5)
            if (r7 == 0) goto L24e
            if (r2 == 0) goto L24e
            java.lang.String r7 = "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY"
            boolean r7 = v4.d.c(r1, r7)
            if (r7 == 0) goto L24e
            java.lang.String r7 = "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX"
            r8 = -1
            int r7 = r2.getInt(r7, r8)
            java.lang.String r9 = "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH"
            int r2 = r2.getInt(r9, r8)
            if (r2 <= 0) goto L246
            if (r7 < 0) goto L246
            if (r4 == 0) goto L86
            int r4 = r4.length()
            goto L89
        L86:
            r4 = 2147483647(0x7fffffff, float:NaN)
        L89:
            if (r7 < r4) goto L8d
            goto L246
        L8d:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.lang.Object r5 = r6.d(r5)
            i1.a r5 = (i1.a) r5
            y6.a r5 = r5.f5144b
            i7.c r5 = (i7.c) r5
            r6 = 0
            if (r5 == 0) goto La6
            java.lang.Object r5 = r5.invoke(r4)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            goto La7
        La6:
            r5 = r6
        La7:
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            boolean r5 = v4.d.c(r5, r8)
            if (r5 == 0) goto L245
            r5 = 0
            java.lang.Object r4 = r4.get(r5)
            k1.x r4 = (k1.x) r4
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r9 = 0
        Lbc:
            if (r9 >= r2) goto L234
            int r10 = r7 + r9
            k1.w r11 = r4.f5883a
            k1.c r11 = r11.f5873a
            java.lang.String r11 = r11.f5765s
            int r11 = r11.length()
            if (r10 < r11) goto Ld1
            r8.add(r6)
            goto L201
        Ld1:
            k1.g r11 = r4.f5884b
            k1.i r12 = r11.f5778a
            if (r10 < 0) goto L207
            k1.c r13 = r12.f5788a
            java.lang.String r13 = r13.f5765s
            int r13 = r13.length()
            if (r10 >= r13) goto L207
            java.util.ArrayList r11 = r11.f5785h
            int r12 = a6.b.q(r10, r11)
            java.lang.Object r11 = r11.get(r12)
            k1.j r11 = (k1.j) r11
            k1.a r12 = r11.f5793a
            int r13 = r11.f5794b
            int r14 = r11.f5795c
            int r10 = v4.d.u(r10, r13, r14)
            int r10 = r10 - r13
            l1.s r12 = r12.f5757d
            android.text.Layout r13 = r12.f6305d
            int r14 = r13.getLineForOffset(r10)
            float r15 = r12.e(r14)
            float r6 = r12.d(r14)
            int r14 = r13.getParagraphDirection(r14)
            r5 = 1
            if (r14 != r5) goto L111
            r14 = 1
            goto L112
        L111:
            r14 = 0
        L112:
            boolean r13 = r13.isRtlCharAt(r10)
            if (r14 == 0) goto L127
            if (r13 != 0) goto L127
            r5 = 0
            float r13 = r12.f(r10, r5)
            int r10 = r10 + 1
            r14 = 1
            float r10 = r12.f(r10, r14)
            goto L155
        L127:
            r5 = 0
            if (r14 == 0) goto L13d
            if (r13 == 0) goto L13d
            float r13 = r12.g(r10, r5)
            int r10 = r10 + 1
            r14 = 1
            float r10 = r12.g(r10, r14)
        L137:
            r16 = r13
            r13 = r10
            r10 = r16
            goto L155
        L13d:
            r14 = 1
            if (r13 == 0) goto L14b
            float r13 = r12.f(r10, r5)
            int r10 = r10 + 1
            float r10 = r12.f(r10, r14)
            goto L137
        L14b:
            float r13 = r12.g(r10, r5)
            int r10 = r10 + 1
            float r10 = r12.g(r10, r14)
        L155:
            android.graphics.RectF r5 = new android.graphics.RectF
            r5.<init>(r13, r15, r10, r6)
            float r6 = r5.left
            float r10 = r5.top
            float r12 = r5.right
            float r5 = r5.bottom
            r13 = 0
            float r11 = r11.f5798f
            long r13 = s7.z.f(r13, r11)
            r0.d r11 = new r0.d
            float r15 = r0.c.c(r13)
            float r15 = r15 + r6
            float r6 = r0.c.d(r13)
            float r6 = r6 + r10
            float r10 = r0.c.c(r13)
            float r10 = r10 + r12
            float r12 = r0.c.d(r13)
            float r12 = r12 + r5
            r11.<init>(r15, r6, r10, r12)
            g1.c1 r5 = r3.b()
            if (r5 == 0) goto L199
            boolean r6 = r5.m()
            if (r6 == 0) goto L18f
            goto L190
        L18f:
            r5 = 0
        L190:
            if (r5 == 0) goto L199
            long r12 = r0.c.f7783b
            long r5 = r5.x(r12)
            goto L19b
        L199:
            long r5 = r0.c.f7783b
        L19b:
            r0.d r5 = r11.f(r5)
            r0.d r6 = r3.d()
            float r10 = r5.f7791c
            float r11 = r6.f7789a
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r10 <= 0) goto L1ca
            float r10 = r6.f7791c
            float r11 = r5.f7789a
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r10 > 0) goto L1b4
            goto L1ca
        L1b4:
            float r10 = r5.f7792d
            float r11 = r6.f7790b
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r10 <= 0) goto L1ca
            float r10 = r6.f7792d
            float r11 = r5.f7790b
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r10 > 0) goto L1c5
            goto L1ca
        L1c5:
            r0.d r5 = r5.d(r6)
            goto L1cb
        L1ca:
            r5 = 0
        L1cb:
            if (r5 == 0) goto L1fd
            float r6 = r5.f7789a
            float r10 = r5.f7790b
            long r10 = s7.z.f(r6, r10)
            androidx.compose.ui.platform.AndroidComposeView r6 = r0.f993d
            long r10 = r6.r(r10)
            float r12 = r5.f7791c
            float r5 = r5.f7792d
            long r12 = s7.z.f(r12, r5)
            long r5 = r6.r(r12)
            android.graphics.RectF r12 = new android.graphics.RectF
            float r13 = r0.c.c(r10)
            float r10 = r0.c.d(r10)
            float r11 = r0.c.c(r5)
            float r5 = r0.c.d(r5)
            r12.<init>(r13, r10, r11, r5)
            goto L1fe
        L1fd:
            r12 = 0
        L1fe:
            r8.add(r12)
        L201:
            int r9 = r9 + 1
            r5 = 0
            r6 = 0
            goto Lbc
        L207:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "offset("
            r1.<init>(r2)
            r1.append(r10)
            java.lang.String r2 = ") is out of bounds [0, "
            r1.append(r2)
            k1.c r2 = r12.f5788a
            java.lang.String r2 = r2.f5765s
            int r2 = r2.length()
            r1.append(r2)
            r2 = 41
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L234:
            android.os.Bundle r2 = r19.getExtras()
            r3 = 0
            android.graphics.RectF[] r3 = new android.graphics.RectF[r3]
            java.lang.Object[] r3 = r8.toArray(r3)
            android.os.Parcelable[] r3 = (android.os.Parcelable[]) r3
            r2.putParcelableArray(r1, r3)
            goto L26f
        L245:
            return
        L246:
            java.lang.String r1 = "AccessibilityDelegate"
            java.lang.String r2 = "Invalid arguments for accessibility character locations"
            android.util.Log.e(r1, r2)
            return
        L24e:
            i1.q r3 = i1.n.f5211q
            boolean r4 = r6.b(r3)
            if (r4 == 0) goto L26f
            if (r2 == 0) goto L26f
            java.lang.String r2 = "androidx.compose.ui.semantics.testTag"
            boolean r2 = v4.d.c(r1, r2)
            if (r2 == 0) goto L26f
            java.lang.Object r2 = a6.b.w(r6, r3)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L26f
            android.os.Bundle r3 = r19.getExtras()
            r3.putCharSequence(r1, r2)
        L26f:
            return
    }

    public final java.lang.Object k(c7.e r12) {
            r11 = this;
            boolean r0 = r12 instanceof androidx.compose.ui.platform.d0
            if (r0 == 0) goto L13
            r0 = r12
            androidx.compose.ui.platform.d0 r0 = (androidx.compose.ui.platform.d0) r0
            int r1 = r0.f950x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f950x = r1
            goto L18
        L13:
            androidx.compose.ui.platform.d0 r0 = new androidx.compose.ui.platform.d0
            r0.<init>(r11, r12)
        L18:
            java.lang.Object r12 = r0.f948v
            d7.a r1 = d7.a.f4017s
            int r2 = r0.f950x
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L47
            if (r2 == r3) goto L3d
            if (r2 != r4) goto L35
            u7.b r2 = r0.f947u
            o.c r5 = r0.f946t
            androidx.compose.ui.platform.h0 r6 = r0.f945s
            w4.c6.w(r12)     // Catch: java.lang.Throwable -> L32
        L2f:
            r12 = r5
            r5 = r2
            goto L5a
        L32:
            r12 = move-exception
            goto Lc4
        L35:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L3d:
            u7.b r2 = r0.f947u
            o.c r5 = r0.f946t
            androidx.compose.ui.platform.h0 r6 = r0.f945s
            w4.c6.w(r12)     // Catch: java.lang.Throwable -> L32
            goto L6d
        L47:
            w4.c6.w(r12)
            o.c r12 = new o.c     // Catch: java.lang.Throwable -> Lc2
            r12.<init>()     // Catch: java.lang.Throwable -> Lc2
            u7.c r2 = r11.f1007r     // Catch: java.lang.Throwable -> Lc2
            r2.getClass()     // Catch: java.lang.Throwable -> Lc2
            u7.b r5 = new u7.b     // Catch: java.lang.Throwable -> Lc2
            r5.<init>(r2)     // Catch: java.lang.Throwable -> Lc2
            r6 = r11
        L5a:
            r0.f945s = r6     // Catch: java.lang.Throwable -> L32
            r0.f946t = r12     // Catch: java.lang.Throwable -> L32
            r0.f947u = r5     // Catch: java.lang.Throwable -> L32
            r0.f950x = r3     // Catch: java.lang.Throwable -> L32
            java.lang.Object r2 = r5.b(r0)     // Catch: java.lang.Throwable -> L32
            if (r2 != r1) goto L69
            return r1
        L69:
            r10 = r5
            r5 = r12
            r12 = r2
            r2 = r10
        L6d:
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch: java.lang.Throwable -> L32
            boolean r12 = r12.booleanValue()     // Catch: java.lang.Throwable -> L32
            if (r12 == 0) goto Lb8
            r2.c()     // Catch: java.lang.Throwable -> L32
            boolean r12 = r6.s()     // Catch: java.lang.Throwable -> L32
            o.c r7 = r6.f1006q
            if (r12 == 0) goto La4
            int r12 = r7.f6773u     // Catch: java.lang.Throwable -> L32
            r8 = 0
        L83:
            if (r8 >= r12) goto L94
            java.lang.Object[] r9 = r7.f6772t     // Catch: java.lang.Throwable -> L32
            r9 = r9[r8]     // Catch: java.lang.Throwable -> L32
            v4.d.j(r9)     // Catch: java.lang.Throwable -> L32
            g1.i0 r9 = (g1.i0) r9     // Catch: java.lang.Throwable -> L32
            r6.E(r9, r5)     // Catch: java.lang.Throwable -> L32
            int r8 = r8 + 1
            goto L83
        L94:
            r5.clear()     // Catch: java.lang.Throwable -> L32
            boolean r12 = r6.C     // Catch: java.lang.Throwable -> L32
            if (r12 != 0) goto La4
            r6.C = r3     // Catch: java.lang.Throwable -> L32
            android.os.Handler r12 = r6.f999j     // Catch: java.lang.Throwable -> L32
            androidx.activity.b r8 = r6.D     // Catch: java.lang.Throwable -> L32
            r12.post(r8)     // Catch: java.lang.Throwable -> L32
        La4:
            r7.clear()     // Catch: java.lang.Throwable -> L32
            r0.f945s = r6     // Catch: java.lang.Throwable -> L32
            r0.f946t = r5     // Catch: java.lang.Throwable -> L32
            r0.f947u = r2     // Catch: java.lang.Throwable -> L32
            r0.f950x = r4     // Catch: java.lang.Throwable -> L32
            r7 = 100
            java.lang.Object r12 = s7.z.x(r7, r0)     // Catch: java.lang.Throwable -> L32
            if (r12 != r1) goto L2f
            return r1
        Lb8:
            o.c r12 = r6.f1006q
            r12.clear()
            y6.l r12 = y6.l.f10897a
            return r12
        Lc0:
            r6 = r11
            goto Lc4
        Lc2:
            r12 = move-exception
            goto Lc0
        Lc4:
            o.c r0 = r6.f1006q
            r0.clear()
            throw r12
    }

    public final boolean l(boolean r10, int r11, long r12) {
            r9 = this;
            java.util.Map r0 = r9.q()
            java.util.Collection r0 = r0.values()
            java.lang.String r1 = "currentSemanticsNodes"
            v4.d.m(r0, r1)
            long r1 = r0.c.f7785d
            boolean r1 = r0.c.a(r12, r1)
            r2 = 0
            if (r1 != 0) goto Le1
            float r1 = r0.c.c(r12)
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto Ld5
            float r1 = r0.c.d(r12)
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto Ld5
            r1 = 1
            if (r10 != r1) goto L30
            i1.q r10 = i1.n.f5209o
            goto L34
        L30:
            if (r10 != 0) goto Lcf
            i1.q r10 = i1.n.f5208n
        L34:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            r3 = r0
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L41
            goto Le1
        L41:
            java.util.Iterator r0 = r0.iterator()
        L45:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto Le1
            java.lang.Object r3 = r0.next()
            androidx.compose.ui.platform.d2 r3 = (androidx.compose.ui.platform.d2) r3
            android.graphics.Rect r4 = r3.f953b
            java.lang.String r5 = "<this>"
            v4.d.m(r4, r5)
            int r5 = r4.left
            float r5 = (float) r5
            int r6 = r4.top
            float r6 = (float) r6
            int r7 = r4.right
            float r7 = (float) r7
            int r4 = r4.bottom
            float r4 = (float) r4
            float r8 = r0.c.c(r12)
            int r5 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r5 < 0) goto L45
            float r5 = r0.c.c(r12)
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 >= 0) goto L45
            float r5 = r0.c.d(r12)
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 < 0) goto L45
            float r5 = r0.c.d(r12)
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r4 >= 0) goto L45
            i1.k r3 = r3.f952a
            i1.f r3 = r3.g()
            java.lang.Object r3 = a6.b.w(r3, r10)
            i1.d r3 = (i1.d) r3
            if (r3 != 0) goto L93
            goto L45
        L93:
            boolean r4 = r3.f5152c
            if (r4 == 0) goto L99
            int r5 = -r11
            goto L9a
        L99:
            r5 = r11
        L9a:
            i7.a r6 = r3.f5150a
            if (r11 != 0) goto La1
            if (r4 == 0) goto La1
            goto La3
        La1:
            if (r5 >= 0) goto Lb3
        La3:
            java.lang.Object r3 = r6.invoke()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            r4 = 0
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 <= 0) goto L45
            goto Lcd
        Lb3:
            java.lang.Object r4 = r6.invoke()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            i7.a r3 = r3.f5151b
            java.lang.Object r3 = r3.invoke()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 >= 0) goto L45
        Lcd:
            r2 = 1
            goto Le1
        Lcf:
            androidx.fragment.app.q r10 = new androidx.fragment.app.q
            r10.<init>()
            throw r10
        Ld5:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Offset argument contained a NaN value."
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
        Le1:
            return r2
    }

    public final android.view.accessibility.AccessibilityEvent m(int r3, int r4) {
            r2 = this;
            android.view.accessibility.AccessibilityEvent r4 = android.view.accessibility.AccessibilityEvent.obtain(r4)
            java.lang.String r0 = "obtain(eventType)"
            v4.d.l(r4, r0)
            r0 = 1
            r4.setEnabled(r0)
            java.lang.String r0 = "android.view.View"
            r4.setClassName(r0)
            androidx.compose.ui.platform.AndroidComposeView r0 = r2.f993d
            android.content.Context r1 = r0.getContext()
            java.lang.String r1 = r1.getPackageName()
            r4.setPackageName(r1)
            r4.setSource(r0, r3)
            java.util.Map r0 = r2.q()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r3 = r0.get(r3)
            androidx.compose.ui.platform.d2 r3 = (androidx.compose.ui.platform.d2) r3
            if (r3 == 0) goto L41
            i1.k r3 = r3.f952a
            i1.f r3 = r3.g()
            i1.q r0 = i1.n.f5217w
            boolean r3 = r3.b(r0)
            r4.setPassword(r3)
        L41:
            return r4
    }

    public final android.view.accessibility.AccessibilityEvent n(int r2, java.lang.Integer r3, java.lang.Integer r4, java.lang.Integer r5, java.lang.CharSequence r6) {
            r1 = this;
            r0 = 8192(0x2000, float:1.148E-41)
            android.view.accessibility.AccessibilityEvent r2 = r1.m(r2, r0)
            if (r3 == 0) goto Lf
            int r3 = r3.intValue()
            r2.setFromIndex(r3)
        Lf:
            if (r4 == 0) goto L18
            int r3 = r4.intValue()
            r2.setToIndex(r3)
        L18:
            if (r5 == 0) goto L21
            int r3 = r5.intValue()
            r2.setItemCount(r3)
        L21:
            if (r6 == 0) goto L2a
            java.util.List r3 = r2.getText()
            r3.add(r6)
        L2a:
            return r2
    }

    public final int o(i1.k r5) {
            r4 = this;
            i1.q r0 = i1.n.f5195a
            i1.f r5 = r5.f5185f
            boolean r0 = r5.b(r0)
            if (r0 != 0) goto L22
            i1.q r0 = i1.n.f5214t
            boolean r1 = r5.b(r0)
            if (r1 == 0) goto L22
            java.lang.Object r5 = r5.d(r0)
            k1.y r5 = (k1.y) r5
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r5.f5891a
            long r0 = r0 & r2
            int r5 = (int) r0
            return r5
        L22:
            int r5 = r4.f1004o
            return r5
    }

    public final int p(i1.k r4) {
            r3 = this;
            i1.q r0 = i1.n.f5195a
            i1.f r4 = r4.f5185f
            boolean r0 = r4.b(r0)
            if (r0 != 0) goto L20
            i1.q r0 = i1.n.f5214t
            boolean r1 = r4.b(r0)
            if (r1 == 0) goto L20
            java.lang.Object r4 = r4.d(r0)
            k1.y r4 = (k1.y) r4
            r0 = 32
            long r1 = r4.f5891a
            long r0 = r1 >> r0
            int r4 = (int) r0
            return r4
        L20:
            int r4 = r3.f1004o
            return r4
    }

    public final java.util.Map q() {
            r9 = this;
            boolean r0 = r9.f1008s
            if (r0 == 0) goto Lc1
            r0 = 0
            r9.f1008s = r0
            androidx.compose.ui.platform.AndroidComposeView r1 = r9.f993d
            i1.l r1 = r1.getSemanticsOwner()
            java.lang.String r2 = "<this>"
            v4.d.m(r1, r2)
            i1.k r1 = r1.a()
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            g1.i0 r3 = r1.f5182c
            boolean r4 = r3.K
            if (r4 == 0) goto L54
            boolean r3 = r3.u()
            if (r3 != 0) goto L28
            goto L54
        L28:
            android.graphics.Region r3 = new android.graphics.Region
            r3.<init>()
            r0.d r4 = r1.d()
            android.graphics.Rect r5 = new android.graphics.Rect
            float r6 = r4.f7789a
            int r6 = i8.d.X(r6)
            float r7 = r4.f7790b
            int r7 = i8.d.X(r7)
            float r8 = r4.f7791c
            int r8 = i8.d.X(r8)
            float r4 = r4.f7792d
            int r4 = i8.d.X(r4)
            r5.<init>(r6, r7, r8, r4)
            r3.set(r5)
            androidx.compose.ui.platform.j1.o(r3, r1, r2, r1)
        L54:
            r9.f1010u = r2
            java.util.HashMap r1 = r9.f1012w
            r1.clear()
            java.util.HashMap r2 = r9.f1013x
            r2.clear()
            java.util.Map r3 = r9.q()
            r4 = -1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object r3 = r3.get(r4)
            androidx.compose.ui.platform.d2 r3 = (androidx.compose.ui.platform.d2) r3
            if (r3 == 0) goto L74
            i1.k r3 = r3.f952a
            goto L75
        L74:
            r3 = 0
        L75:
            v4.d.j(r3)
            boolean r4 = androidx.compose.ui.platform.j1.e(r3)
            boolean r5 = r3.f5181b
            r6 = 1
            r5 = r5 ^ r6
            java.util.List r0 = r3.f(r5, r0)
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.ArrayList r0 = z6.o.T0(r0)
            java.util.ArrayList r0 = r9.G(r0, r4)
            int r3 = v4.d.K(r0)
            if (r6 > r3) goto Lc1
        L94:
            int r4 = r6 + (-1)
            java.lang.Object r4 = r0.get(r4)
            i1.k r4 = (i1.k) r4
            int r4 = r4.f5186g
            java.lang.Object r5 = r0.get(r6)
            i1.k r5 = (i1.k) r5
            int r5 = r5.f5186g
            java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r5)
            r1.put(r7, r8)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r2.put(r5, r4)
            if (r6 == r3) goto Lc1
            int r6 = r6 + 1
            goto L94
        Lc1:
            java.util.Map r0 = r9.f1010u
            return r0
    }

    public final boolean s() {
            r2 = this;
            android.view.accessibility.AccessibilityManager r0 = r2.f995f
            boolean r0 = r0.isEnabled()
            if (r0 == 0) goto L1a
            java.util.List r0 = r2.f998i
            java.lang.String r1 = "enabledServices"
            v4.d.l(r0, r1)
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r1 = 1
            r0 = r0 ^ r1
            if (r0 == 0) goto L1a
            goto L1b
        L1a:
            r1 = 0
        L1b:
            return r1
    }

    public final void t(g1.i0 r2) {
            r1 = this;
            o.c r0 = r1.f1006q
            boolean r2 = r0.add(r2)
            if (r2 == 0) goto Lf
            y6.l r2 = y6.l.f10897a
            u7.c r0 = r1.f1007r
            r0.k(r2)
        Lf:
            return
    }

    public final int x(int r2) {
            r1 = this;
            androidx.compose.ui.platform.AndroidComposeView r0 = r1.f993d
            i1.l r0 = r0.getSemanticsOwner()
            i1.k r0 = r0.a()
            int r0 = r0.f5186g
            if (r2 != r0) goto Lf
            r2 = -1
        Lf:
            return r2
    }

    public final boolean y(android.view.accessibility.AccessibilityEvent r3) {
            r2 = this;
            boolean r0 = r2.s()
            if (r0 != 0) goto L8
            r3 = 0
            return r3
        L8:
            androidx.compose.ui.platform.AndroidComposeView r0 = r2.f993d
            android.view.ViewParent r1 = r0.getParent()
            boolean r3 = r1.requestSendAccessibilityEvent(r0, r3)
            return r3
    }

    public final boolean z(int r2, int r3, java.lang.Integer r4, java.util.List r5) {
            r1 = this;
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r2 == r0) goto L26
            boolean r0 = r1.s()
            if (r0 != 0) goto Lb
            goto L26
        Lb:
            android.view.accessibility.AccessibilityEvent r2 = r1.m(r2, r3)
            if (r4 == 0) goto L18
            int r3 = r4.intValue()
            r2.setContentChangeTypes(r3)
        L18:
            if (r5 == 0) goto L21
            java.lang.String r3 = q4.a.O(r5)
            r2.setContentDescription(r3)
        L21:
            boolean r2 = r1.y(r2)
            return r2
        L26:
            r2 = 0
            return r2
    }
}
