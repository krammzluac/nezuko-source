package androidx.coordinatorlayout.widget;

/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends android.view.ViewGroup implements r2.v, r2.w {
    public static final java.lang.String L = null;
    public static final java.lang.Class[] M = null;
    public static final java.lang.ThreadLocal N = null;
    public static final c0.v O = null;
    public static final q2.d P = null;
    public final int[] A;
    public android.view.View B;
    public android.view.View C;
    public f2.e D;
    public boolean E;
    public r2.i2 F;
    public boolean G;
    public android.graphics.drawable.Drawable H;
    public android.view.ViewGroup.OnHierarchyChangeListener I;
    public d.g0 J;
    public final r2.x K;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final java.util.ArrayList f1173s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final h.h f1174t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final java.util.ArrayList f1175u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final java.util.ArrayList f1176v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int[] f1177w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int[] f1178x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f1179y;
    public boolean z;

    static {
            java.lang.Class<androidx.coordinatorlayout.widget.CoordinatorLayout> r0 = androidx.coordinatorlayout.widget.CoordinatorLayout.class
            java.lang.Package r0 = r0.getPackage()
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getName()
            goto Le
        Ld:
            r0 = 0
        Le:
            androidx.coordinatorlayout.widget.CoordinatorLayout.L = r0
            c0.v r0 = new c0.v
            r1 = 3
            r0.<init>(r1)
            androidx.coordinatorlayout.widget.CoordinatorLayout.O = r0
            r0 = 2
            java.lang.Class[] r0 = new java.lang.Class[r0]
            r1 = 0
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            r0[r1] = r2
            r1 = 1
            java.lang.Class<android.util.AttributeSet> r2 = android.util.AttributeSet.class
            r0[r1] = r2
            androidx.coordinatorlayout.widget.CoordinatorLayout.M = r0
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            androidx.coordinatorlayout.widget.CoordinatorLayout.N = r0
            q2.d r0 = new q2.d
            r0.<init>()
            androidx.coordinatorlayout.widget.CoordinatorLayout.P = r0
            return
    }

    public CoordinatorLayout(android.content.Context r6, android.util.AttributeSet r7) {
            r5 = this;
            r0 = 2130903370(0x7f03014a, float:1.7413556E38)
            r5.<init>(r6, r7, r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r5.f1173s = r1
            h.h r1 = new h.h
            r2 = 2
            r1.<init>(r2)
            r5.f1174t = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r5.f1175u = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r5.f1176v = r1
            int[] r1 = new int[r2]
            r5.f1177w = r1
            int[] r1 = new int[r2]
            r5.f1178x = r1
            r2.x r1 = new r2.x
            r1.<init>()
            r5.K = r1
            int[] r1 = e2.a.f4165a
            r2 = 0
            android.content.res.TypedArray r0 = r6.obtainStyledAttributes(r7, r1, r0, r2)
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 29
            if (r3 < r4) goto L42
            androidx.compose.ui.platform.v1.n(r5, r6, r1, r7, r0)
        L42:
            int r7 = r0.getResourceId(r2, r2)
            if (r7 == 0) goto L68
            android.content.res.Resources r6 = r6.getResources()
            int[] r7 = r6.getIntArray(r7)
            r5.A = r7
            android.util.DisplayMetrics r6 = r6.getDisplayMetrics()
            float r6 = r6.density
            int r7 = r7.length
        L59:
            if (r2 >= r7) goto L68
            int[] r1 = r5.A
            r3 = r1[r2]
            float r3 = (float) r3
            float r3 = r3 * r6
            int r3 = (int) r3
            r1[r2] = r3
            int r2 = r2 + 1
            goto L59
        L68:
            r6 = 1
            android.graphics.drawable.Drawable r7 = r0.getDrawable(r6)
            r5.H = r7
            r0.recycle()
            r5.w()
            f2.c r7 = new f2.c
            r7.<init>(r5)
            super.setOnHierarchyChangeListener(r7)
            java.util.WeakHashMap r7 = r2.y0.f7923a
            int r7 = r2.h0.c(r5)
            if (r7 != 0) goto L88
            r2.h0.s(r5, r6)
        L88:
            return
    }

    public static android.graphics.Rect g() {
            q2.d r0 = androidx.coordinatorlayout.widget.CoordinatorLayout.P
            java.lang.Object r0 = r0.a()
            android.graphics.Rect r0 = (android.graphics.Rect) r0
            if (r0 != 0) goto Lf
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
        Lf:
            return r0
    }

    public static void l(int r6, android.graphics.Rect r7, android.graphics.Rect r8, f2.d r9, int r10, int r11) {
            int r0 = r9.f4336c
            if (r0 != 0) goto L6
            r0 = 17
        L6:
            int r0 = android.view.Gravity.getAbsoluteGravity(r0, r6)
            int r9 = r9.f4337d
            r1 = r9 & 7
            if (r1 != 0) goto L14
            r1 = 8388611(0x800003, float:1.1754948E-38)
            r9 = r9 | r1
        L14:
            r1 = r9 & 112(0x70, float:1.57E-43)
            if (r1 != 0) goto L1a
            r9 = r9 | 48
        L1a:
            int r6 = android.view.Gravity.getAbsoluteGravity(r9, r6)
            r9 = r0 & 7
            r0 = r0 & 112(0x70, float:1.57E-43)
            r1 = r6 & 7
            r6 = r6 & 112(0x70, float:1.57E-43)
            r2 = 5
            r3 = 1
            if (r1 == r3) goto L32
            if (r1 == r2) goto L2f
            int r1 = r7.left
            goto L3b
        L2f:
            int r1 = r7.right
            goto L3b
        L32:
            int r1 = r7.left
            int r4 = r7.width()
            int r4 = r4 / 2
            int r1 = r1 + r4
        L3b:
            r4 = 80
            r5 = 16
            if (r6 == r5) goto L49
            if (r6 == r4) goto L46
            int r6 = r7.top
            goto L52
        L46:
            int r6 = r7.bottom
            goto L52
        L49:
            int r6 = r7.top
            int r7 = r7.height()
            int r7 = r7 / 2
            int r6 = r6 + r7
        L52:
            if (r9 == r3) goto L58
            if (r9 == r2) goto L5b
            int r1 = r1 - r10
            goto L5b
        L58:
            int r7 = r10 / 2
            int r1 = r1 - r7
        L5b:
            if (r0 == r5) goto L61
            if (r0 == r4) goto L64
            int r6 = r6 - r11
            goto L64
        L61:
            int r7 = r11 / 2
            int r6 = r6 - r7
        L64:
            int r10 = r10 + r1
            int r11 = r11 + r6
            r8.set(r1, r6, r10, r11)
            return
    }

    public static f2.d n(android.view.View r5) {
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            f2.d r0 = (f2.d) r0
            boolean r1 = r0.f4335b
            if (r1 != 0) goto L6c
            java.lang.Class r5 = r5.getClass()
            r1 = 0
        Lf:
            if (r5 == 0) goto L20
            java.lang.Class<f2.b> r1 = f2.b.class
            java.lang.annotation.Annotation r1 = r5.getAnnotation(r1)
            f2.b r1 = (f2.b) r1
            if (r1 != 0) goto L20
            java.lang.Class r5 = r5.getSuperclass()
            goto Lf
        L20:
            r5 = 1
            if (r1 == 0) goto L6a
            java.lang.Class r2 = r1.value()     // Catch: java.lang.Exception -> L49
            r3 = 0
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: java.lang.Exception -> L49
            java.lang.reflect.Constructor r2 = r2.getDeclaredConstructor(r4)     // Catch: java.lang.Exception -> L49
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Exception -> L49
            java.lang.Object r2 = r2.newInstance(r3)     // Catch: java.lang.Exception -> L49
            f2.a r2 = (f2.a) r2     // Catch: java.lang.Exception -> L49
            f2.a r3 = r0.f4334a     // Catch: java.lang.Exception -> L49
            if (r3 == r2) goto L6a
            if (r3 == 0) goto L3f
            r3.e()     // Catch: java.lang.Exception -> L49
        L3f:
            r0.f4334a = r2     // Catch: java.lang.Exception -> L49
            r0.f4335b = r5     // Catch: java.lang.Exception -> L49
            if (r2 == 0) goto L6a
            r2.c(r0)     // Catch: java.lang.Exception -> L49
            goto L6a
        L49:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Default behavior class "
            r3.<init>(r4)
            java.lang.Class r1 = r1.value()
            java.lang.String r1 = r1.getName()
            r3.append(r1)
            java.lang.String r1 = " could not be instantiated. Did you forget a default constructor?"
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            java.lang.String r3 = "CoordinatorLayout"
            android.util.Log.e(r3, r1, r2)
        L6a:
            r0.f4335b = r5
        L6c:
            return r0
    }

    public static void u(android.view.View r2, int r3) {
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            f2.d r0 = (f2.d) r0
            int r1 = r0.f4342i
            if (r1 == r3) goto L11
            int r1 = r3 - r1
            r2.y0.j(r2, r1)
            r0.f4342i = r3
        L11:
            return
    }

    public static void v(android.view.View r2, int r3) {
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            f2.d r0 = (f2.d) r0
            int r1 = r0.f4343j
            if (r1 == r3) goto L11
            int r1 = r3 - r1
            r2.y0.k(r2, r1)
            r0.f4343j = r3
        L11:
            return
    }

    @Override // r2.v
    public final void a(android.view.View r2, android.view.View r3, int r4, int r5) {
            r1 = this;
            r2 = 1
            r2.x r0 = r1.K
            if (r5 != r2) goto L8
            r0.f7917b = r4
            goto La
        L8:
            r0.f7916a = r4
        La:
            r1.C = r3
            int r2 = r1.getChildCount()
            r3 = 0
        L11:
            if (r3 >= r2) goto L23
            android.view.View r4 = r1.getChildAt(r3)
            android.view.ViewGroup$LayoutParams r4 = r4.getLayoutParams()
            f2.d r4 = (f2.d) r4
            r4.getClass()
            int r3 = r3 + 1
            goto L11
        L23:
            return
    }

    @Override // r2.v
    public final void b(android.view.View r8, int r9) {
            r7 = this;
            r0 = 0
            r1 = 1
            r2.x r2 = r7.K
            if (r9 != r1) goto L9
            r2.f7917b = r0
            goto Lb
        L9:
            r2.f7916a = r0
        Lb:
            int r2 = r7.getChildCount()
            r3 = 0
        L10:
            if (r3 >= r2) goto L3a
            android.view.View r4 = r7.getChildAt(r3)
            android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
            f2.d r5 = (f2.d) r5
            boolean r6 = r5.a(r9)
            if (r6 != 0) goto L23
            goto L37
        L23:
            f2.a r6 = r5.f4334a
            if (r6 == 0) goto L2a
            r6.p(r4, r8, r9)
        L2a:
            if (r9 == 0) goto L32
            if (r9 == r1) goto L2f
            goto L34
        L2f:
            r5.f4348o = r0
            goto L34
        L32:
            r5.f4347n = r0
        L34:
            r5.getClass()
        L37:
            int r3 = r3 + 1
            goto L10
        L3a:
            r8 = 0
            r7.C = r8
            return
    }

    @Override // r2.v
    public final void c(android.view.View r16, int r17, int r18, int[] r19, int r20) {
            r15 = this;
            r0 = r15
            int r1 = r15.getChildCount()
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
        La:
            r7 = 1
            if (r3 >= r1) goto L61
            android.view.View r9 = r15.getChildAt(r3)
            int r8 = r9.getVisibility()
            r10 = 8
            if (r8 != r10) goto L1c
            r14 = r20
            goto L5e
        L1c:
            android.view.ViewGroup$LayoutParams r8 = r9.getLayoutParams()
            f2.d r8 = (f2.d) r8
            r14 = r20
            boolean r10 = r8.a(r14)
            if (r10 != 0) goto L2b
            goto L5e
        L2b:
            f2.a r8 = r8.f4334a
            if (r8 == 0) goto L5e
            int[] r6 = r0.f1177w
            r6[r2] = r2
            r6[r7] = r2
            r10 = r16
            r11 = r18
            r12 = r6
            r13 = r20
            r8.j(r9, r10, r11, r12, r13)
            if (r17 <= 0) goto L48
            r8 = r6[r2]
            int r4 = java.lang.Math.max(r4, r8)
            goto L4e
        L48:
            r8 = r6[r2]
            int r4 = java.lang.Math.min(r4, r8)
        L4e:
            if (r18 <= 0) goto L57
            r6 = r6[r7]
            int r5 = java.lang.Math.max(r5, r6)
            goto L5d
        L57:
            r6 = r6[r7]
            int r5 = java.lang.Math.min(r5, r6)
        L5d:
            r6 = 1
        L5e:
            int r3 = r3 + 1
            goto La
        L61:
            r19[r2] = r4
            r19[r7] = r5
            if (r6 == 0) goto L6a
            r15.p(r7)
        L6a:
            return
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(android.view.ViewGroup.LayoutParams r2) {
            r1 = this;
            boolean r0 = r2 instanceof f2.d
            if (r0 == 0) goto Lc
            boolean r2 = super.checkLayoutParams(r2)
            if (r2 == 0) goto Lc
            r2 = 1
            goto Ld
        Lc:
            r2 = 0
        Ld:
            return r2
    }

    @Override // r2.w
    public final void d(android.view.View r17, int r18, int r19, int r20, int r21, int r22, int[] r23) {
            r16 = this;
            r7 = r16
            int r8 = r16.getChildCount()
            r9 = 0
            r0 = 0
            r10 = 0
            r11 = 0
            r12 = 0
        Lb:
            r13 = 1
            if (r10 >= r8) goto L69
            android.view.View r2 = r7.getChildAt(r10)
            int r1 = r2.getVisibility()
            r3 = 8
            if (r1 != r3) goto L1d
            r14 = r22
            goto L66
        L1d:
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
            f2.d r1 = (f2.d) r1
            r14 = r22
            boolean r3 = r1.a(r14)
            if (r3 != 0) goto L2c
            goto L66
        L2c:
            f2.a r1 = r1.f4334a
            if (r1 == 0) goto L66
            int[] r15 = r7.f1177w
            r15[r9] = r9
            r15[r13] = r9
            r0 = r1
            r1 = r16
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r15
            r0.k(r1, r2, r3, r4, r5, r6)
            if (r20 <= 0) goto L4d
            r0 = r15[r9]
            int r0 = java.lang.Math.max(r11, r0)
        L4b:
            r11 = r0
            goto L54
        L4d:
            r0 = r15[r9]
            int r0 = java.lang.Math.min(r11, r0)
            goto L4b
        L54:
            if (r21 <= 0) goto L5e
            r0 = r15[r13]
            int r0 = java.lang.Math.max(r12, r0)
        L5c:
            r12 = r0
            goto L65
        L5e:
            r0 = r15[r13]
            int r0 = java.lang.Math.min(r12, r0)
            goto L5c
        L65:
            r0 = 1
        L66:
            int r10 = r10 + 1
            goto Lb
        L69:
            r1 = r23[r9]
            int r1 = r1 + r11
            r23[r9] = r1
            r1 = r23[r13]
            int r1 = r1 + r12
            r23[r13] = r1
            if (r0 == 0) goto L78
            r7.p(r13)
        L78:
            return
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(android.graphics.Canvas r2, android.view.View r3, long r4) {
            r1 = this;
            android.view.ViewGroup$LayoutParams r0 = r3.getLayoutParams()
            f2.d r0 = (f2.d) r0
            f2.a r0 = r0.f4334a
            if (r0 == 0) goto Ld
            r0.getClass()
        Ld:
            boolean r2 = super.drawChild(r2, r3, r4)
            return r2
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
            r3 = this;
            super.drawableStateChanged()
            int[] r0 = r3.getDrawableState()
            android.graphics.drawable.Drawable r1 = r3.H
            if (r1 == 0) goto L1a
            boolean r2 = r1.isStateful()
            if (r2 == 0) goto L1a
            boolean r0 = r1.setState(r0)
            if (r0 == 0) goto L1a
            r3.invalidate()
        L1a:
            return
    }

    @Override // r2.v
    public final void e(android.view.View r9, int r10, int r11, int r12, int r13, int r14) {
            r8 = this;
            r6 = 0
            int[] r7 = r8.f1178x
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r0.d(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    @Override // r2.v
    public final boolean f(android.view.View r7, android.view.View r8, int r9, int r10) {
            r6 = this;
            int r7 = r6.getChildCount()
            r8 = 0
            r0 = 0
            r1 = 0
        L7:
            if (r0 >= r7) goto L3e
            android.view.View r2 = r6.getChildAt(r0)
            int r3 = r2.getVisibility()
            r4 = 8
            if (r3 != r4) goto L16
            goto L3b
        L16:
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            f2.d r3 = (f2.d) r3
            f2.a r4 = r3.f4334a
            r5 = 1
            if (r4 == 0) goto L31
            boolean r2 = r4.o(r2, r9, r10)
            r1 = r1 | r2
            if (r10 == 0) goto L2e
            if (r10 == r5) goto L2b
            goto L3b
        L2b:
            r3.f4348o = r2
            goto L3b
        L2e:
            r3.f4347n = r2
            goto L3b
        L31:
            if (r10 == 0) goto L39
            if (r10 == r5) goto L36
            goto L3b
        L36:
            r3.f4348o = r8
            goto L3b
        L39:
            r3.f4347n = r8
        L3b:
            int r0 = r0 + 1
            goto L7
        L3e:
            return r1
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateDefaultLayoutParams() {
            r1 = this;
            f2.d r0 = new f2.d
            r0.<init>()
            return r0
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateLayoutParams(android.util.AttributeSet r3) {
            r2 = this;
            f2.d r0 = new f2.d
            android.content.Context r1 = r2.getContext()
            r0.<init>(r1, r3)
            return r0
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams r2) {
            r1 = this;
            boolean r0 = r2 instanceof f2.d
            if (r0 == 0) goto Lc
            f2.d r0 = new f2.d
            f2.d r2 = (f2.d) r2
            r0.<init>(r2)
            goto L1d
        Lc:
            boolean r0 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L18
            f2.d r0 = new f2.d
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            r0.<init>(r2)
            goto L1d
        L18:
            f2.d r0 = new f2.d
            r0.<init>(r2)
        L1d:
            return r0
    }

    public final java.util.List<android.view.View> getDependencySortedChildren() {
            r1 = this;
            r1.s()
            java.util.ArrayList r0 = r1.f1173s
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            return r0
    }

    public final r2.i2 getLastWindowInsets() {
            r1 = this;
            r2.i2 r0 = r1.F
            return r0
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
            r2 = this;
            r2.x r0 = r2.K
            int r1 = r0.f7916a
            int r0 = r0.f7917b
            r0 = r0 | r1
            return r0
    }

    public android.graphics.drawable.Drawable getStatusBarBackground() {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.H
            return r0
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
            r3 = this;
            int r0 = super.getSuggestedMinimumHeight()
            int r1 = r3.getPaddingTop()
            int r2 = r3.getPaddingBottom()
            int r2 = r2 + r1
            int r0 = java.lang.Math.max(r0, r2)
            return r0
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
            r3 = this;
            int r0 = super.getSuggestedMinimumWidth()
            int r1 = r3.getPaddingLeft()
            int r2 = r3.getPaddingRight()
            int r2 = r2 + r1
            int r0 = java.lang.Math.max(r0, r2)
            return r0
    }

    public final void h(f2.d r6, android.graphics.Rect r7, int r8, int r9) {
            r5 = this;
            int r0 = r5.getWidth()
            int r1 = r5.getHeight()
            int r2 = r5.getPaddingLeft()
            int r3 = r6.leftMargin
            int r2 = r2 + r3
            int r3 = r7.left
            int r4 = r5.getPaddingRight()
            int r0 = r0 - r4
            int r0 = r0 - r8
            int r4 = r6.rightMargin
            int r0 = r0 - r4
            int r0 = java.lang.Math.min(r3, r0)
            int r0 = java.lang.Math.max(r2, r0)
            int r2 = r5.getPaddingTop()
            int r3 = r6.topMargin
            int r2 = r2 + r3
            int r3 = r7.top
            int r4 = r5.getPaddingBottom()
            int r1 = r1 - r4
            int r1 = r1 - r9
            int r6 = r6.bottomMargin
            int r1 = r1 - r6
            int r6 = java.lang.Math.min(r3, r1)
            int r6 = java.lang.Math.max(r2, r6)
            int r8 = r8 + r0
            int r9 = r9 + r6
            r7.set(r0, r6, r8, r9)
            return
    }

    public final void i(android.view.View r3, android.graphics.Rect r4, boolean r5) {
            r2 = this;
            boolean r0 = r3.isLayoutRequested()
            if (r0 != 0) goto L29
            int r0 = r3.getVisibility()
            r1 = 8
            if (r0 != r1) goto Lf
            goto L29
        Lf:
            if (r5 == 0) goto L15
            r2.k(r3, r4)
            goto L28
        L15:
            int r5 = r3.getLeft()
            int r0 = r3.getTop()
            int r1 = r3.getRight()
            int r3 = r3.getBottom()
            r4.set(r5, r0, r1, r3)
        L28:
            return
        L29:
            r4.setEmpty()
            return
    }

    public final java.util.ArrayList j(android.view.View r6) {
            r5 = this;
            h.h r0 = r5.f1174t
            java.lang.Object r1 = r0.f4736d
            o.k r1 = (o.k) r1
            int r1 = r1.f6805u
            r2 = 0
            r3 = 0
        La:
            if (r3 >= r1) goto L33
            java.lang.Object r4 = r0.f4736d
            o.k r4 = (o.k) r4
            java.lang.Object r4 = r4.j(r3)
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            if (r4 == 0) goto L30
            boolean r4 = r4.contains(r6)
            if (r4 == 0) goto L30
            if (r2 != 0) goto L25
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L25:
            java.lang.Object r4 = r0.f4736d
            o.k r4 = (o.k) r4
            java.lang.Object r4 = r4.h(r3)
            r2.add(r4)
        L30:
            int r3 = r3 + 1
            goto La
        L33:
            java.util.ArrayList r6 = r5.f1176v
            r6.clear()
            if (r2 == 0) goto L3d
            r6.addAll(r2)
        L3d:
            return r6
    }

    public final void k(android.view.View r5, android.graphics.Rect r6) {
            r4 = this;
            java.lang.ThreadLocal r0 = f2.g.f4352a
            int r0 = r5.getWidth()
            int r1 = r5.getHeight()
            r2 = 0
            r6.set(r2, r2, r0, r1)
            java.lang.ThreadLocal r0 = f2.g.f4352a
            java.lang.Object r1 = r0.get()
            android.graphics.Matrix r1 = (android.graphics.Matrix) r1
            if (r1 != 0) goto L21
            android.graphics.Matrix r1 = new android.graphics.Matrix
            r1.<init>()
            r0.set(r1)
            goto L24
        L21:
            r1.reset()
        L24:
            f2.g.a(r4, r5, r1)
            java.lang.ThreadLocal r5 = f2.g.f4353b
            java.lang.Object r0 = r5.get()
            android.graphics.RectF r0 = (android.graphics.RectF) r0
            if (r0 != 0) goto L39
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r5.set(r0)
        L39:
            r0.set(r6)
            r1.mapRect(r0)
            float r5 = r0.left
            r1 = 1056964608(0x3f000000, float:0.5)
            float r5 = r5 + r1
            int r5 = (int) r5
            float r2 = r0.top
            float r2 = r2 + r1
            int r2 = (int) r2
            float r3 = r0.right
            float r3 = r3 + r1
            int r3 = (int) r3
            float r0 = r0.bottom
            float r0 = r0 + r1
            int r0 = (int) r0
            r6.set(r5, r2, r3, r0)
            return
    }

    public final int m(int r5) {
            r4 = this;
            r0 = 0
            java.lang.String r1 = "CoordinatorLayout"
            int[] r2 = r4.A
            if (r2 != 0) goto L21
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "No keylines defined for "
            r2.<init>(r3)
            r2.append(r4)
            java.lang.String r3 = " - attempted index lookup "
            r2.append(r3)
            r2.append(r5)
        L19:
            java.lang.String r5 = r2.toString()
            android.util.Log.e(r1, r5)
            return r0
        L21:
            if (r5 < 0) goto L2a
            int r3 = r2.length
            if (r5 < r3) goto L27
            goto L2a
        L27:
            r5 = r2[r5]
            return r5
        L2a:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Keyline index "
            r2.<init>(r3)
            r2.append(r5)
            java.lang.String r5 = " out of range for "
            r2.append(r5)
            r2.append(r4)
            goto L19
    }

    public final boolean o(android.view.View r3, int r4, int r5) {
            r2 = this;
            q2.d r0 = androidx.coordinatorlayout.widget.CoordinatorLayout.P
            android.graphics.Rect r1 = g()
            r2.k(r3, r1)
            boolean r3 = r1.contains(r4, r5)     // Catch: java.lang.Throwable -> L14
            r1.setEmpty()
            r0.b(r1)
            return r3
        L14:
            r3 = move-exception
            r1.setEmpty()
            r0.b(r1)
            throw r3
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r2 = this;
            super.onAttachedToWindow()
            r0 = 0
            r2.t(r0)
            boolean r0 = r2.E
            if (r0 == 0) goto L1f
            f2.e r0 = r2.D
            if (r0 != 0) goto L16
            f2.e r0 = new f2.e
            r0.<init>(r2)
            r2.D = r0
        L16:
            android.view.ViewTreeObserver r0 = r2.getViewTreeObserver()
            f2.e r1 = r2.D
            r0.addOnPreDrawListener(r1)
        L1f:
            r2.i2 r0 = r2.F
            if (r0 != 0) goto L2e
            java.util.WeakHashMap r0 = r2.y0.f7923a
            boolean r0 = r2.h0.b(r2)
            if (r0 == 0) goto L2e
            r2.l0.c(r2)
        L2e:
            r0 = 1
            r2.z = r0
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r3 = this;
            super.onDetachedFromWindow()
            r0 = 0
            r3.t(r0)
            boolean r1 = r3.E
            if (r1 == 0) goto L18
            f2.e r1 = r3.D
            if (r1 == 0) goto L18
            android.view.ViewTreeObserver r1 = r3.getViewTreeObserver()
            f2.e r2 = r3.D
            r1.removeOnPreDrawListener(r2)
        L18:
            android.view.View r1 = r3.C
            if (r1 == 0) goto L1f
            r3.onStopNestedScroll(r1)
        L1f:
            r3.z = r0
            return
    }

    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r5) {
            r4 = this;
            super.onDraw(r5)
            boolean r0 = r4.G
            if (r0 == 0) goto L26
            android.graphics.drawable.Drawable r0 = r4.H
            if (r0 == 0) goto L26
            r2.i2 r0 = r4.F
            r1 = 0
            if (r0 == 0) goto L15
            int r0 = r0.d()
            goto L16
        L15:
            r0 = 0
        L16:
            if (r0 <= 0) goto L26
            android.graphics.drawable.Drawable r2 = r4.H
            int r3 = r4.getWidth()
            r2.setBounds(r1, r1, r3, r0)
            android.graphics.drawable.Drawable r0 = r4.H
            r0.draw(r5)
        L26:
            return
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r4) {
            r3 = this;
            int r0 = r4.getActionMasked()
            r1 = 1
            if (r0 != 0) goto La
            r3.t(r1)
        La:
            r2 = 0
            boolean r4 = r3.r(r4, r2)
            if (r0 == r1) goto L14
            r2 = 3
            if (r0 != r2) goto L17
        L14:
            r3.t(r1)
        L17:
            return r4
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
            r2 = this;
            java.util.WeakHashMap r3 = r2.y0.f7923a
            int r3 = r2.i0.d(r2)
            java.util.ArrayList r4 = r2.f1173s
            int r5 = r4.size()
            r6 = 0
        Ld:
            if (r6 >= r5) goto L34
            java.lang.Object r7 = r4.get(r6)
            android.view.View r7 = (android.view.View) r7
            int r0 = r7.getVisibility()
            r1 = 8
            if (r0 != r1) goto L1e
            goto L31
        L1e:
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            f2.d r0 = (f2.d) r0
            f2.a r0 = r0.f4334a
            if (r0 == 0) goto L2e
            boolean r0 = r0.g(r2, r7, r3)
            if (r0 != 0) goto L31
        L2e:
            r2.q(r7, r3)
        L31:
            int r6 = r6 + 1
            goto Ld
        L34:
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r31, int r32) {
            r30 = this;
            r6 = r30
            r30.s()
            int r0 = r30.getChildCount()
            r7 = 0
            r1 = 0
        Lb:
            r2 = 1
            if (r1 >= r0) goto L37
            android.view.View r3 = r6.getChildAt(r1)
            h.h r4 = r6.f1174t
            java.lang.Object r5 = r4.f4736d
            o.k r5 = (o.k) r5
            int r5 = r5.f6805u
            r8 = 0
        L1b:
            if (r8 >= r5) goto L34
            java.lang.Object r9 = r4.f4736d
            o.k r9 = (o.k) r9
            java.lang.Object r9 = r9.j(r8)
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            if (r9 == 0) goto L31
            boolean r9 = r9.contains(r3)
            if (r9 == 0) goto L31
            r0 = 1
            goto L38
        L31:
            int r8 = r8 + 1
            goto L1b
        L34:
            int r1 = r1 + 1
            goto Lb
        L37:
            r0 = 0
        L38:
            boolean r1 = r6.E
            if (r0 == r1) goto L6c
            if (r0 == 0) goto L59
            boolean r0 = r6.z
            if (r0 == 0) goto L56
            f2.e r0 = r6.D
            if (r0 != 0) goto L4d
            f2.e r0 = new f2.e
            r0.<init>(r6)
            r6.D = r0
        L4d:
            android.view.ViewTreeObserver r0 = r30.getViewTreeObserver()
            f2.e r1 = r6.D
            r0.addOnPreDrawListener(r1)
        L56:
            r6.E = r2
            goto L6c
        L59:
            boolean r0 = r6.z
            if (r0 == 0) goto L6a
            f2.e r0 = r6.D
            if (r0 == 0) goto L6a
            android.view.ViewTreeObserver r0 = r30.getViewTreeObserver()
            f2.e r1 = r6.D
            r0.removeOnPreDrawListener(r1)
        L6a:
            r6.E = r7
        L6c:
            int r8 = r30.getPaddingLeft()
            int r0 = r30.getPaddingTop()
            int r9 = r30.getPaddingRight()
            int r1 = r30.getPaddingBottom()
            java.util.WeakHashMap r3 = r2.y0.f7923a
            int r10 = r2.i0.d(r30)
            if (r10 != r2) goto L86
            r11 = 1
            goto L87
        L86:
            r11 = 0
        L87:
            int r12 = android.view.View.MeasureSpec.getMode(r31)
            int r13 = android.view.View.MeasureSpec.getSize(r31)
            int r14 = android.view.View.MeasureSpec.getMode(r32)
            int r15 = android.view.View.MeasureSpec.getSize(r32)
            int r16 = r8 + r9
            int r17 = r0 + r1
            int r0 = r30.getSuggestedMinimumWidth()
            int r1 = r30.getSuggestedMinimumHeight()
            r2.i2 r3 = r6.F
            if (r3 == 0) goto Lb0
            boolean r3 = r2.h0.b(r30)
            if (r3 == 0) goto Lb0
            r18 = 1
            goto Lb2
        Lb0:
            r18 = 0
        Lb2:
            java.util.ArrayList r5 = r6.f1173s
            int r4 = r5.size()
            r3 = r0
            r2 = r1
            r0 = 0
            r1 = 0
        Lbc:
            if (r1 >= r4) goto L1ee
            java.lang.Object r19 = r5.get(r1)
            android.view.View r19 = (android.view.View) r19
            int r7 = r19.getVisibility()
            r21 = r0
            r0 = 8
            if (r7 != r0) goto Le0
            r28 = r4
            r29 = r5
            r23 = r8
            r24 = r9
            r27 = r10
            r0 = r21
            r22 = 0
            r21 = r1
            goto L1df
        Le0:
            android.view.ViewGroup$LayoutParams r0 = r19.getLayoutParams()
            r7 = r0
            f2.d r7 = (f2.d) r7
            int r0 = r7.f4338e
            if (r0 < 0) goto L12c
            if (r12 == 0) goto L12c
            int r0 = r6.m(r0)
            r22 = r1
            int r1 = r7.f4336c
            if (r1 != 0) goto Lfa
            r1 = 8388661(0x800035, float:1.1755018E-38)
        Lfa:
            int r1 = android.view.Gravity.getAbsoluteGravity(r1, r10)
            r1 = r1 & 7
            r23 = r2
            r2 = 3
            if (r1 != r2) goto L107
            if (r11 == 0) goto L10c
        L107:
            r2 = 5
            if (r1 != r2) goto L118
            if (r11 == 0) goto L118
        L10c:
            int r1 = r13 - r9
            int r1 = r1 - r0
            r0 = 0
            int r1 = java.lang.Math.max(r0, r1)
            r20 = r1
            r2 = 0
            goto L133
        L118:
            if (r1 != r2) goto L11c
            if (r11 == 0) goto L121
        L11c:
            r2 = 3
            if (r1 != r2) goto L12a
            if (r11 == 0) goto L12a
        L121:
            int r0 = r0 - r8
            r2 = 0
            int r0 = java.lang.Math.max(r2, r0)
            r20 = r0
            goto L133
        L12a:
            r2 = 0
            goto L131
        L12c:
            r22 = r1
            r23 = r2
            goto L12a
        L131:
            r20 = 0
        L133:
            if (r18 == 0) goto L166
            boolean r0 = r2.h0.b(r19)
            if (r0 != 0) goto L166
            r2.i2 r0 = r6.F
            int r0 = r0.b()
            r2.i2 r1 = r6.F
            int r1 = r1.c()
            int r1 = r1 + r0
            r2.i2 r0 = r6.F
            int r0 = r0.d()
            r2.i2 r2 = r6.F
            int r2 = r2.a()
            int r2 = r2 + r0
            int r0 = r13 - r1
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r12)
            int r1 = r15 - r2
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r14)
            r25 = r0
            r26 = r1
            goto L16a
        L166:
            r25 = r31
            r26 = r32
        L16a:
            f2.a r0 = r7.f4334a
            if (r0 == 0) goto L193
            r2 = r21
            r21 = r22
            r1 = r30
            r24 = r9
            r9 = r23
            r22 = 0
            r23 = r8
            r8 = r2
            r2 = r19
            r27 = r10
            r10 = r3
            r3 = r25
            r28 = r4
            r4 = r20
            r29 = r5
            r5 = r26
            boolean r0 = r0.h(r1, r2, r3, r4, r5)
            if (r0 != 0) goto L1b4
            goto L1a6
        L193:
            r28 = r4
            r29 = r5
            r24 = r9
            r27 = r10
            r9 = r23
            r10 = r3
            r23 = r8
            r8 = r21
            r21 = r22
            r22 = 0
        L1a6:
            r5 = 0
            r0 = r30
            r1 = r19
            r2 = r25
            r3 = r20
            r4 = r26
            r0.measureChildWithMargins(r1, r2, r3, r4, r5)
        L1b4:
            int r0 = r19.getMeasuredWidth()
            int r0 = r0 + r16
            int r1 = r7.leftMargin
            int r0 = r0 + r1
            int r1 = r7.rightMargin
            int r0 = r0 + r1
            int r0 = java.lang.Math.max(r10, r0)
            int r1 = r19.getMeasuredHeight()
            int r1 = r1 + r17
            int r2 = r7.topMargin
            int r1 = r1 + r2
            int r2 = r7.bottomMargin
            int r1 = r1 + r2
            int r1 = java.lang.Math.max(r9, r1)
            int r2 = r19.getMeasuredState()
            int r2 = android.view.View.combineMeasuredStates(r8, r2)
            r3 = r0
            r0 = r2
            r2 = r1
        L1df:
            int r1 = r21 + 1
            r8 = r23
            r9 = r24
            r10 = r27
            r4 = r28
            r5 = r29
            r7 = 0
            goto Lbc
        L1ee:
            r8 = r0
            r9 = r2
            r10 = r3
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r0 = r0 & r8
            r1 = r31
            int r0 = android.view.View.resolveSizeAndState(r10, r1, r0)
            int r1 = r8 << 16
            r2 = r32
            int r1 = android.view.View.resolveSizeAndState(r9, r2, r1)
            r6.setMeasuredDimension(r0, r1)
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(android.view.View r3, float r4, float r5, boolean r6) {
            r2 = this;
            int r3 = r2.getChildCount()
            r4 = 0
            r5 = 0
        L6:
            if (r5 >= r3) goto L27
            android.view.View r6 = r2.getChildAt(r5)
            int r0 = r6.getVisibility()
            r1 = 8
            if (r0 != r1) goto L15
            goto L24
        L15:
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            f2.d r6 = (f2.d) r6
            boolean r0 = r6.a(r4)
            if (r0 != 0) goto L22
            goto L24
        L22:
            f2.a r6 = r6.f4334a
        L24:
            int r5 = r5 + 1
            goto L6
        L27:
            return r4
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(android.view.View r6, float r7, float r8) {
            r5 = this;
            int r7 = r5.getChildCount()
            r8 = 0
            r0 = 0
            r1 = 0
        L7:
            if (r0 >= r7) goto L2f
            android.view.View r2 = r5.getChildAt(r0)
            int r3 = r2.getVisibility()
            r4 = 8
            if (r3 != r4) goto L16
            goto L2c
        L16:
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            f2.d r2 = (f2.d) r2
            boolean r3 = r2.a(r8)
            if (r3 != 0) goto L23
            goto L2c
        L23:
            f2.a r2 = r2.f4334a
            if (r2 == 0) goto L2c
            boolean r2 = r2.i(r6)
            r1 = r1 | r2
        L2c:
            int r0 = r0 + 1
            goto L7
        L2f:
            return r1
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(android.view.View r7, int r8, int r9, int[] r10) {
            r6 = this;
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.c(r1, r2, r3, r4, r5)
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(android.view.View r8, int r9, int r10, int r11, int r12) {
            r7 = this;
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r0.e(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(android.view.View r2, android.view.View r3, int r4) {
            r1 = this;
            r0 = 0
            r1.a(r2, r3, r4, r0)
            return
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(android.os.Parcelable r7) {
            r6 = this;
            boolean r0 = r7 instanceof f2.f
            if (r0 != 0) goto L8
            super.onRestoreInstanceState(r7)
            return
        L8:
            f2.f r7 = (f2.f) r7
            android.os.Parcelable r0 = r7.f10743s
            super.onRestoreInstanceState(r0)
            android.util.SparseArray r7 = r7.f4351u
            int r0 = r6.getChildCount()
            r1 = 0
        L16:
            if (r1 >= r0) goto L39
            android.view.View r2 = r6.getChildAt(r1)
            int r3 = r2.getId()
            f2.d r4 = n(r2)
            f2.a r4 = r4.f4334a
            r5 = -1
            if (r3 == r5) goto L36
            if (r4 == 0) goto L36
            java.lang.Object r3 = r7.get(r3)
            android.os.Parcelable r3 = (android.os.Parcelable) r3
            if (r3 == 0) goto L36
            r4.m(r2, r3)
        L36:
            int r1 = r1 + 1
            goto L16
        L39:
            return
    }

    @Override // android.view.View
    public final android.os.Parcelable onSaveInstanceState() {
            r8 = this;
            f2.f r0 = new f2.f
            android.os.Parcelable r1 = super.onSaveInstanceState()
            r0.<init>(r1)
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
            int r2 = r8.getChildCount()
            r3 = 0
        L13:
            if (r3 >= r2) goto L36
            android.view.View r4 = r8.getChildAt(r3)
            int r5 = r4.getId()
            android.view.ViewGroup$LayoutParams r6 = r4.getLayoutParams()
            f2.d r6 = (f2.d) r6
            f2.a r6 = r6.f4334a
            r7 = -1
            if (r5 == r7) goto L33
            if (r6 == 0) goto L33
            android.os.Parcelable r4 = r6.n(r4)
            if (r4 == 0) goto L33
            r1.append(r5, r4)
        L33:
            int r3 = r3 + 1
            goto L13
        L36:
            r0.f4351u = r1
            return r0
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(android.view.View r2, android.view.View r3, int r4) {
            r1 = this;
            r0 = 0
            boolean r2 = r1.f(r2, r3, r4, r0)
            return r2
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(android.view.View r2) {
            r1 = this;
            r0 = 0
            r1.b(r2, r0)
            return
    }

    @Override // android.view.View
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r18.getActionMasked()
            android.view.View r3 = r0.B
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L17
            boolean r3 = r0.r(r1, r4)
            if (r3 == 0) goto L15
            goto L18
        L15:
            r6 = 0
            goto L2a
        L17:
            r3 = 0
        L18:
            android.view.View r6 = r0.B
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            f2.d r6 = (f2.d) r6
            f2.a r6 = r6.f4334a
            if (r6 == 0) goto L15
            android.view.View r7 = r0.B
            boolean r6 = r6.q(r7, r1)
        L2a:
            android.view.View r7 = r0.B
            r8 = 0
            if (r7 != 0) goto L35
            boolean r1 = super.onTouchEvent(r18)
            r6 = r6 | r1
            goto L48
        L35:
            if (r3 == 0) goto L48
            long r11 = android.os.SystemClock.uptimeMillis()
            r13 = 3
            r14 = 0
            r15 = 0
            r16 = 0
            r9 = r11
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r9, r11, r13, r14, r15, r16)
            super.onTouchEvent(r8)
        L48:
            if (r8 == 0) goto L4d
            r8.recycle()
        L4d:
            if (r2 == r4) goto L52
            r1 = 3
            if (r2 != r1) goto L55
        L52:
            r0.t(r5)
        L55:
            return r6
    }

    public final void p(int r26) {
            r25 = this;
            r0 = r25
            r1 = r26
            java.util.WeakHashMap r2 = r2.y0.f7923a
            int r2 = r2.i0.d(r25)
            java.util.ArrayList r9 = r0.f1173s
            int r10 = r9.size()
            android.graphics.Rect r11 = g()
            android.graphics.Rect r12 = g()
            android.graphics.Rect r13 = g()
            r15 = 0
        L1d:
            q2.d r8 = androidx.coordinatorlayout.widget.CoordinatorLayout.P
            if (r15 >= r10) goto L2d0
            java.lang.Object r3 = r9.get(r15)
            r7 = r3
            android.view.View r7 = (android.view.View) r7
            android.view.ViewGroup$LayoutParams r3 = r7.getLayoutParams()
            r6 = r3
            f2.d r6 = (f2.d) r6
            if (r1 != 0) goto L41
            int r3 = r7.getVisibility()
            r4 = 8
            if (r3 != r4) goto L41
            r6 = r9
            r4 = r10
            r5 = r13
            r21 = r15
            r3 = 0
            goto L2c9
        L41:
            r5 = 0
        L42:
            if (r5 >= r15) goto L104
            java.lang.Object r3 = r9.get(r5)
            android.view.View r3 = (android.view.View) r3
            android.view.View r4 = r6.f4345l
            if (r4 != r3) goto Le6
            android.view.ViewGroup$LayoutParams r3 = r7.getLayoutParams()
            r4 = r3
            f2.d r4 = (f2.d) r4
            android.view.View r3 = r4.f4344k
            if (r3 == 0) goto Le6
            android.graphics.Rect r3 = g()
            android.graphics.Rect r14 = g()
            r17 = r9
            android.graphics.Rect r9 = g()
            r18 = r5
            android.view.View r5 = r4.f4344k
            r0.k(r5, r3)
            r5 = 0
            r0.i(r7, r14, r5)
            int r5 = r7.getMeasuredWidth()
            r19 = r10
            int r10 = r7.getMeasuredHeight()
            r20 = r3
            r3 = r2
            r16 = r4
            r21 = r15
            r15 = 1
            r4 = r20
            r22 = r5
            r5 = r9
            r23 = r6
            r6 = r16
            r15 = r7
            r7 = r22
            r24 = r13
            r13 = r8
            r8 = r10
            l(r3, r4, r5, r6, r7, r8)
            int r3 = r9.left
            int r4 = r14.left
            if (r3 != r4) goto Laa
            int r3 = r9.top
            int r4 = r14.top
            if (r3 == r4) goto La4
            goto Laa
        La4:
            r3 = r16
            r5 = r22
            r4 = 0
            goto Laf
        Laa:
            r3 = r16
            r5 = r22
            r4 = 1
        Laf:
            r0.h(r3, r9, r5, r10)
            int r5 = r9.left
            int r6 = r14.left
            int r5 = r5 - r6
            int r6 = r9.top
            int r7 = r14.top
            int r6 = r6 - r7
            if (r5 == 0) goto Lc1
            r2.y0.j(r15, r5)
        Lc1:
            if (r6 == 0) goto Lc6
            r2.y0.k(r15, r6)
        Lc6:
            if (r4 == 0) goto Ld1
            f2.a r4 = r3.f4334a
            if (r4 == 0) goto Ld1
            android.view.View r3 = r3.f4344k
            r4.d(r0, r15, r3)
        Ld1:
            r20.setEmpty()
            r3 = r20
            r13.b(r3)
            r14.setEmpty()
            r13.b(r14)
            r9.setEmpty()
            r13.b(r9)
            goto Lf4
        Le6:
            r18 = r5
            r23 = r6
            r17 = r9
            r19 = r10
            r24 = r13
            r21 = r15
            r15 = r7
            r13 = r8
        Lf4:
            int r5 = r18 + 1
            r8 = r13
            r7 = r15
            r9 = r17
            r10 = r19
            r15 = r21
            r6 = r23
            r13 = r24
            goto L42
        L104:
            r23 = r6
            r17 = r9
            r19 = r10
            r24 = r13
            r21 = r15
            r3 = 1
            r15 = r7
            r13 = r8
            r0.i(r15, r12, r3)
            r4 = r23
            int r5 = r4.f4340g
            r6 = 48
            r7 = 80
            r8 = 3
            r9 = 5
            if (r5 == 0) goto L16e
            boolean r5 = r12.isEmpty()
            if (r5 != 0) goto L16e
            int r5 = r4.f4340g
            int r5 = android.view.Gravity.getAbsoluteGravity(r5, r2)
            r10 = r5 & 112(0x70, float:1.57E-43)
            if (r10 == r6) goto L143
            if (r10 == r7) goto L133
            goto L14d
        L133:
            int r10 = r11.bottom
            int r14 = r25.getHeight()
            int r3 = r12.top
            int r14 = r14 - r3
            int r3 = java.lang.Math.max(r10, r14)
            r11.bottom = r3
            goto L14d
        L143:
            int r3 = r11.top
            int r10 = r12.bottom
            int r3 = java.lang.Math.max(r3, r10)
            r11.top = r3
        L14d:
            r3 = r5 & 7
            if (r3 == r8) goto L164
            if (r3 == r9) goto L154
            goto L16e
        L154:
            int r3 = r11.right
            int r5 = r25.getWidth()
            int r10 = r12.left
            int r5 = r5 - r10
            int r3 = java.lang.Math.max(r3, r5)
            r11.right = r3
            goto L16e
        L164:
            int r3 = r11.left
            int r5 = r12.right
            int r3 = java.lang.Math.max(r3, r5)
            r11.left = r3
        L16e:
            int r3 = r4.f4341h
            if (r3 == 0) goto L27f
            int r3 = r15.getVisibility()
            if (r3 != 0) goto L27f
            java.util.WeakHashMap r3 = r2.y0.f7923a
            boolean r3 = r2.k0.c(r15)
            if (r3 != 0) goto L182
            goto L27f
        L182:
            int r3 = r15.getWidth()
            if (r3 <= 0) goto L27f
            int r3 = r15.getHeight()
            if (r3 > 0) goto L190
            goto L27f
        L190:
            android.view.ViewGroup$LayoutParams r3 = r15.getLayoutParams()
            f2.d r3 = (f2.d) r3
            f2.a r4 = r3.f4334a
            android.graphics.Rect r5 = g()
            android.graphics.Rect r10 = g()
            int r14 = r15.getLeft()
            int r9 = r15.getTop()
            int r8 = r15.getRight()
            int r7 = r15.getBottom()
            r10.set(r14, r9, r8, r7)
            if (r4 == 0) goto L1e6
            boolean r4 = r4.a(r15)
            if (r4 == 0) goto L1e6
            boolean r4 = r10.contains(r5)
            if (r4 == 0) goto L1c2
            goto L1e9
        L1c2:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Rect should be within the child's bounds. Rect:"
            r2.<init>(r3)
            java.lang.String r3 = r5.toShortString()
            r2.append(r3)
            java.lang.String r3 = " | Bounds:"
            r2.append(r3)
            java.lang.String r3 = r10.toShortString()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L1e6:
            r5.set(r10)
        L1e9:
            r10.setEmpty()
            r13.b(r10)
            boolean r4 = r5.isEmpty()
            if (r4 == 0) goto L1fd
            r5.setEmpty()
            r13.b(r5)
            goto L27f
        L1fd:
            int r4 = r3.f4341h
            int r4 = android.view.Gravity.getAbsoluteGravity(r4, r2)
            r7 = r4 & 48
            if (r7 != r6) goto L219
            int r6 = r5.top
            int r7 = r3.topMargin
            int r6 = r6 - r7
            int r7 = r3.f4343j
            int r6 = r6 - r7
            int r7 = r11.top
            if (r6 >= r7) goto L219
            int r7 = r7 - r6
            v(r15, r7)
            r6 = 1
            goto L21a
        L219:
            r6 = 0
        L21a:
            r7 = r4 & 80
            r8 = 80
            if (r7 != r8) goto L236
            int r7 = r25.getHeight()
            int r8 = r5.bottom
            int r7 = r7 - r8
            int r8 = r3.bottomMargin
            int r7 = r7 - r8
            int r8 = r3.f4343j
            int r7 = r7 + r8
            int r8 = r11.bottom
            if (r7 >= r8) goto L236
            int r7 = r7 - r8
            v(r15, r7)
            goto L23c
        L236:
            if (r6 != 0) goto L23c
            r6 = 0
            v(r15, r6)
        L23c:
            r6 = r4 & 3
            r7 = 3
            if (r6 != r7) goto L254
            int r6 = r5.left
            int r7 = r3.leftMargin
            int r6 = r6 - r7
            int r7 = r3.f4342i
            int r6 = r6 - r7
            int r7 = r11.left
            if (r6 >= r7) goto L254
            int r7 = r7 - r6
            u(r15, r7)
            r16 = 1
            goto L256
        L254:
            r16 = 0
        L256:
            r4 = r4 & 5
            r6 = 5
            if (r4 != r6) goto L272
            int r4 = r25.getWidth()
            int r6 = r5.right
            int r4 = r4 - r6
            int r6 = r3.rightMargin
            int r4 = r4 - r6
            int r3 = r3.f4342i
            int r4 = r4 + r3
            int r3 = r11.right
            if (r4 >= r3) goto L272
            int r4 = r4 - r3
            u(r15, r4)
            r3 = 0
            goto L278
        L272:
            r3 = 0
            if (r16 != 0) goto L278
            u(r15, r3)
        L278:
            r5.setEmpty()
            r13.b(r5)
            goto L280
        L27f:
            r3 = 0
        L280:
            r4 = 2
            if (r1 == r4) goto L2a7
            android.view.ViewGroup$LayoutParams r4 = r15.getLayoutParams()
            f2.d r4 = (f2.d) r4
            android.graphics.Rect r4 = r4.f4349p
            r5 = r24
            r5.set(r4)
            boolean r4 = r5.equals(r12)
            if (r4 == 0) goto L29b
            r6 = r17
            r4 = r19
            goto L2c9
        L29b:
            android.view.ViewGroup$LayoutParams r4 = r15.getLayoutParams()
            f2.d r4 = (f2.d) r4
            android.graphics.Rect r4 = r4.f4349p
            r4.set(r12)
            goto L2a9
        L2a7:
            r5 = r24
        L2a9:
            int r15 = r21 + 1
            r4 = r19
        L2ad:
            r6 = r17
            if (r15 >= r4) goto L2c9
            java.lang.Object r7 = r6.get(r15)
            android.view.View r7 = (android.view.View) r7
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            f2.d r8 = (f2.d) r8
            f2.a r8 = r8.f4334a
            if (r8 == 0) goto L2c4
            r8.b(r7)
        L2c4:
            int r15 = r15 + 1
            r17 = r6
            goto L2ad
        L2c9:
            int r15 = r21 + 1
            r10 = r4
            r13 = r5
            r9 = r6
            goto L1d
        L2d0:
            r5 = r13
            r13 = r8
            r11.setEmpty()
            r13.b(r11)
            r12.setEmpty()
            r13.b(r12)
            r5.setEmpty()
            r13.b(r5)
            return
    }

    public final void q(android.view.View r13, int r14) {
            r12 = this;
            android.view.ViewGroup$LayoutParams r0 = r13.getLayoutParams()
            f2.d r0 = (f2.d) r0
            android.view.View r1 = r0.f4344k
            if (r1 != 0) goto L18
            int r2 = r0.f4339f
            r3 = -1
            if (r2 != r3) goto L10
            goto L18
        L10:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete."
            r13.<init>(r14)
            throw r13
        L18:
            q2.d r2 = androidx.coordinatorlayout.widget.CoordinatorLayout.P
            if (r1 == 0) goto L68
            android.graphics.Rect r0 = g()
            android.graphics.Rect r9 = g()
            r12.k(r1, r0)     // Catch: java.lang.Throwable -> L5a
            android.view.ViewGroup$LayoutParams r1 = r13.getLayoutParams()     // Catch: java.lang.Throwable -> L5a
            f2.d r1 = (f2.d) r1     // Catch: java.lang.Throwable -> L5a
            int r10 = r13.getMeasuredWidth()     // Catch: java.lang.Throwable -> L5a
            int r11 = r13.getMeasuredHeight()     // Catch: java.lang.Throwable -> L5a
            r3 = r14
            r4 = r0
            r5 = r9
            r6 = r1
            r7 = r10
            r8 = r11
            l(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L5a
            r12.h(r1, r9, r10, r11)     // Catch: java.lang.Throwable -> L5a
            int r14 = r9.left     // Catch: java.lang.Throwable -> L5a
            int r1 = r9.top     // Catch: java.lang.Throwable -> L5a
            int r3 = r9.right     // Catch: java.lang.Throwable -> L5a
            int r4 = r9.bottom     // Catch: java.lang.Throwable -> L5a
            r13.layout(r14, r1, r3, r4)     // Catch: java.lang.Throwable -> L5a
            r0.setEmpty()
            r2.b(r0)
            r9.setEmpty()
            r2.b(r9)
            goto L196
        L5a:
            r13 = move-exception
            r0.setEmpty()
            r2.b(r0)
            r9.setEmpty()
            r2.b(r9)
            throw r13
        L68:
            int r0 = r0.f4338e
            if (r0 < 0) goto Leb
            android.view.ViewGroup$LayoutParams r1 = r13.getLayoutParams()
            f2.d r1 = (f2.d) r1
            int r2 = r1.f4336c
            if (r2 != 0) goto L79
            r2 = 8388661(0x800035, float:1.1755018E-38)
        L79:
            int r2 = android.view.Gravity.getAbsoluteGravity(r2, r14)
            r3 = r2 & 7
            r2 = r2 & 112(0x70, float:1.57E-43)
            int r4 = r12.getWidth()
            int r5 = r12.getHeight()
            int r6 = r13.getMeasuredWidth()
            int r7 = r13.getMeasuredHeight()
            r8 = 1
            if (r14 != r8) goto L96
            int r0 = r4 - r0
        L96:
            int r14 = r12.m(r0)
            int r14 = r14 - r6
            if (r3 == r8) goto La3
            r0 = 5
            if (r3 == r0) goto La1
            goto La6
        La1:
            int r14 = r14 + r6
            goto La6
        La3:
            int r0 = r6 / 2
            int r14 = r14 + r0
        La6:
            r0 = 16
            if (r2 == r0) goto Lb2
            r0 = 80
            if (r2 == r0) goto Lb0
            r0 = 0
            goto Lb4
        Lb0:
            r0 = r7
            goto Lb4
        Lb2:
            int r0 = r7 / 2
        Lb4:
            int r2 = r12.getPaddingLeft()
            int r3 = r1.leftMargin
            int r2 = r2 + r3
            int r3 = r12.getPaddingRight()
            int r4 = r4 - r3
            int r4 = r4 - r6
            int r3 = r1.rightMargin
            int r4 = r4 - r3
            int r14 = java.lang.Math.min(r14, r4)
            int r14 = java.lang.Math.max(r2, r14)
            int r2 = r12.getPaddingTop()
            int r3 = r1.topMargin
            int r2 = r2 + r3
            int r3 = r12.getPaddingBottom()
            int r5 = r5 - r3
            int r5 = r5 - r7
            int r1 = r1.bottomMargin
            int r5 = r5 - r1
            int r0 = java.lang.Math.min(r0, r5)
            int r0 = java.lang.Math.max(r2, r0)
            int r6 = r6 + r14
            int r7 = r7 + r0
            r13.layout(r14, r0, r6, r7)
            goto L196
        Leb:
            android.view.ViewGroup$LayoutParams r0 = r13.getLayoutParams()
            f2.d r0 = (f2.d) r0
            android.graphics.Rect r1 = g()
            int r3 = r12.getPaddingLeft()
            int r4 = r0.leftMargin
            int r3 = r3 + r4
            int r4 = r12.getPaddingTop()
            int r5 = r0.topMargin
            int r4 = r4 + r5
            int r5 = r12.getWidth()
            int r6 = r12.getPaddingRight()
            int r5 = r5 - r6
            int r6 = r0.rightMargin
            int r5 = r5 - r6
            int r6 = r12.getHeight()
            int r7 = r12.getPaddingBottom()
            int r6 = r6 - r7
            int r7 = r0.bottomMargin
            int r6 = r6 - r7
            r1.set(r3, r4, r5, r6)
            r2.i2 r3 = r12.F
            if (r3 == 0) goto L15c
            java.util.WeakHashMap r3 = r2.y0.f7923a
            boolean r3 = r2.h0.b(r12)
            if (r3 == 0) goto L15c
            boolean r3 = r2.h0.b(r13)
            if (r3 != 0) goto L15c
            int r3 = r1.left
            r2.i2 r4 = r12.F
            int r4 = r4.b()
            int r4 = r4 + r3
            r1.left = r4
            int r3 = r1.top
            r2.i2 r4 = r12.F
            int r4 = r4.d()
            int r4 = r4 + r3
            r1.top = r4
            int r3 = r1.right
            r2.i2 r4 = r12.F
            int r4 = r4.c()
            int r3 = r3 - r4
            r1.right = r3
            int r3 = r1.bottom
            r2.i2 r4 = r12.F
            int r4 = r4.a()
            int r3 = r3 - r4
            r1.bottom = r3
        L15c:
            android.graphics.Rect r9 = g()
            int r0 = r0.f4336c
            r3 = r0 & 7
            if (r3 != 0) goto L16a
            r3 = 8388611(0x800003, float:1.1754948E-38)
            r0 = r0 | r3
        L16a:
            r3 = r0 & 112(0x70, float:1.57E-43)
            if (r3 != 0) goto L170
            r0 = r0 | 48
        L170:
            r3 = r0
            int r4 = r13.getMeasuredWidth()
            int r5 = r13.getMeasuredHeight()
            r6 = r1
            r7 = r9
            r8 = r14
            r2.k.b(r3, r4, r5, r6, r7, r8)
            int r14 = r9.left
            int r0 = r9.top
            int r3 = r9.right
            int r4 = r9.bottom
            r13.layout(r14, r0, r3, r4)
            r1.setEmpty()
            r2.b(r1)
            r9.setEmpty()
            r2.b(r9)
        L196:
            return
    }

    public final boolean r(android.view.MotionEvent r24, int r25) {
            r23 = this;
            r0 = r23
            r1 = r24
            r2 = r25
            int r3 = r24.getActionMasked()
            java.util.ArrayList r4 = r0.f1175u
            r4.clear()
            boolean r5 = r23.isChildrenDrawingOrderEnabled()
            int r6 = r23.getChildCount()
            int r7 = r6 + (-1)
        L19:
            if (r7 < 0) goto L2d
            if (r5 == 0) goto L22
            int r8 = r0.getChildDrawingOrder(r6, r7)
            goto L23
        L22:
            r8 = r7
        L23:
            android.view.View r8 = r0.getChildAt(r8)
            r4.add(r8)
            int r7 = r7 + (-1)
            goto L19
        L2d:
            c0.v r5 = androidx.coordinatorlayout.widget.CoordinatorLayout.O
            if (r5 == 0) goto L34
            java.util.Collections.sort(r4, r5)
        L34:
            int r5 = r4.size()
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
        L3d:
            if (r8 >= r5) goto Lab
            java.lang.Object r11 = r4.get(r8)
            android.view.View r11 = (android.view.View) r11
            android.view.ViewGroup$LayoutParams r12 = r11.getLayoutParams()
            f2.d r12 = (f2.d) r12
            f2.a r13 = r12.f4334a
            r14 = 1
            if (r9 != 0) goto L52
            if (r10 == 0) goto L77
        L52:
            if (r3 == 0) goto L77
            if (r13 == 0) goto La8
            if (r7 != 0) goto L6a
            long r17 = android.os.SystemClock.uptimeMillis()
            r19 = 3
            r20 = 0
            r21 = 0
            r22 = 0
            r15 = r17
            android.view.MotionEvent r7 = android.view.MotionEvent.obtain(r15, r17, r19, r20, r21, r22)
        L6a:
            if (r2 == 0) goto L73
            if (r2 == r14) goto L6f
            goto La8
        L6f:
            r13.q(r11, r7)
            goto La8
        L73:
            r13.f(r0, r11, r7)
            goto La8
        L77:
            if (r9 != 0) goto L8d
            if (r13 == 0) goto L8d
            if (r2 == 0) goto L85
            if (r2 == r14) goto L80
            goto L89
        L80:
            boolean r9 = r13.q(r11, r1)
            goto L89
        L85:
            boolean r9 = r13.f(r0, r11, r1)
        L89:
            if (r9 == 0) goto L8d
            r0.B = r11
        L8d:
            f2.a r10 = r12.f4334a
            if (r10 != 0) goto L93
            r12.f4346m = r6
        L93:
            boolean r10 = r12.f4346m
            if (r10 == 0) goto L99
            r11 = 1
            goto L9c
        L99:
            r12.f4346m = r10
            r11 = r10
        L9c:
            if (r11 == 0) goto La2
            if (r10 != 0) goto La2
            r10 = 1
            goto La3
        La2:
            r10 = 0
        La3:
            if (r11 == 0) goto La8
            if (r10 != 0) goto La8
            goto Lab
        La8:
            int r8 = r8 + 1
            goto L3d
        Lab:
            r4.clear()
            return r9
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(android.view.View r2, android.graphics.Rect r3, boolean r4) {
            r1 = this;
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            f2.d r0 = (f2.d) r0
            f2.a r0 = r0.f4334a
            if (r0 == 0) goto Ld
            r0.l(r1, r2)
        Ld:
            boolean r2 = super.requestChildRectangleOnScreen(r2, r3, r4)
            return r2
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean r1) {
            r0 = this;
            super.requestDisallowInterceptTouchEvent(r1)
            if (r1 == 0) goto L10
            boolean r1 = r0.f1179y
            if (r1 != 0) goto L10
            r1 = 0
            r0.t(r1)
            r1 = 1
            r0.f1179y = r1
        L10:
            return
    }

    public final void s() {
            r13 = this;
            java.util.ArrayList r0 = r13.f1173s
            r0.clear()
            h.h r1 = r13.f1174t
            java.lang.Object r2 = r1.f4736d
            o.k r2 = (o.k) r2
            int r2 = r2.f6805u
            r3 = 0
            r4 = 0
        Lf:
            if (r4 >= r2) goto L2a
            java.lang.Object r5 = r1.f4736d
            o.k r5 = (o.k) r5
            java.lang.Object r5 = r5.j(r4)
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            if (r5 == 0) goto L27
            r5.clear()
            java.lang.Object r6 = r1.f4733a
            y1.e r6 = (y1.e) r6
            r6.b(r5)
        L27:
            int r4 = r4 + 1
            goto Lf
        L2a:
            java.lang.Object r2 = r1.f4736d
            o.k r2 = (o.k) r2
            r2.clear()
            int r2 = r13.getChildCount()
            r4 = 0
        L36:
            if (r4 >= r2) goto L194
            android.view.View r5 = r13.getChildAt(r4)
            f2.d r6 = n(r5)
            int r7 = r6.f4339f
            r8 = 0
            r9 = -1
            if (r7 != r9) goto L4c
            r6.f4345l = r8
            r6.f4344k = r8
            goto Lc4
        L4c:
            android.view.View r9 = r6.f4344k
            if (r9 == 0) goto L78
            int r9 = r9.getId()
            if (r9 == r7) goto L57
            goto L78
        L57:
            android.view.View r9 = r6.f4344k
            android.view.ViewParent r10 = r9.getParent()
        L5d:
            if (r10 == r13) goto L75
            if (r10 == 0) goto L70
            if (r10 != r5) goto L64
            goto L70
        L64:
            boolean r11 = r10 instanceof android.view.View
            if (r11 == 0) goto L6b
            r9 = r10
            android.view.View r9 = (android.view.View) r9
        L6b:
            android.view.ViewParent r10 = r10.getParent()
            goto L5d
        L70:
            r6.f4345l = r8
            r6.f4344k = r8
            goto L78
        L75:
            r6.f4345l = r9
            goto Lc4
        L78:
            android.view.View r9 = r13.findViewById(r7)
            r6.f4344k = r9
            if (r9 == 0) goto Lbd
            if (r9 != r13) goto L95
            boolean r7 = r13.isInEditMode()
            if (r7 == 0) goto L8d
        L88:
            r6.f4345l = r8
            r6.f4344k = r8
            goto Lc4
        L8d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "View can not be anchored to the the parent CoordinatorLayout"
            r0.<init>(r1)
            throw r0
        L95:
            android.view.ViewParent r7 = r9.getParent()
        L99:
            if (r7 == r13) goto Lba
            if (r7 == 0) goto Lba
            if (r7 != r5) goto Lae
            boolean r7 = r13.isInEditMode()
            if (r7 == 0) goto La6
            goto L88
        La6:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Anchor must not be a descendant of the anchored view"
            r0.<init>(r1)
            throw r0
        Lae:
            boolean r10 = r7 instanceof android.view.View
            if (r10 == 0) goto Lb5
            r9 = r7
            android.view.View r9 = (android.view.View) r9
        Lb5:
            android.view.ViewParent r7 = r7.getParent()
            goto L99
        Lba:
            r6.f4345l = r9
            goto Lc4
        Lbd:
            boolean r9 = r13.isInEditMode()
            if (r9 == 0) goto L170
            goto L88
        Lc4:
            java.lang.Object r7 = r1.f4736d
            o.k r7 = (o.k) r7
            boolean r7 = r7.containsKey(r5)
            if (r7 != 0) goto Ld5
            java.lang.Object r7 = r1.f4736d
            o.k r7 = (o.k) r7
            r7.put(r5, r8)
        Ld5:
            r7 = 0
        Ld6:
            if (r7 >= r2) goto L16c
            if (r7 != r4) goto Ldc
            goto L160
        Ldc:
            android.view.View r9 = r13.getChildAt(r7)
            android.view.View r10 = r6.f4345l
            if (r9 == r10) goto L10a
            java.util.WeakHashMap r10 = r2.y0.f7923a
            int r10 = r2.i0.d(r13)
            android.view.ViewGroup$LayoutParams r11 = r9.getLayoutParams()
            f2.d r11 = (f2.d) r11
            int r11 = r11.f4340g
            int r11 = android.view.Gravity.getAbsoluteGravity(r11, r10)
            if (r11 == 0) goto L102
            int r12 = r6.f4341h
            int r10 = android.view.Gravity.getAbsoluteGravity(r12, r10)
            r10 = r10 & r11
            if (r10 != r11) goto L102
            goto L10a
        L102:
            f2.a r9 = r6.f4334a
            if (r9 == 0) goto L160
            r9.b(r5)
            goto L160
        L10a:
            java.lang.Object r10 = r1.f4736d
            o.k r10 = (o.k) r10
            boolean r10 = r10.containsKey(r9)
            if (r10 != 0) goto L125
            java.lang.Object r10 = r1.f4736d
            o.k r10 = (o.k) r10
            boolean r10 = r10.containsKey(r9)
            if (r10 != 0) goto L125
            java.lang.Object r10 = r1.f4736d
            o.k r10 = (o.k) r10
            r10.put(r9, r8)
        L125:
            java.lang.Object r10 = r1.f4736d
            o.k r10 = (o.k) r10
            boolean r10 = r10.containsKey(r9)
            if (r10 == 0) goto L164
            java.lang.Object r10 = r1.f4736d
            o.k r10 = (o.k) r10
            boolean r10 = r10.containsKey(r5)
            if (r10 == 0) goto L164
            java.lang.Object r10 = r1.f4736d
            o.k r10 = (o.k) r10
            java.lang.Object r10 = r10.getOrDefault(r9, r8)
            java.util.ArrayList r10 = (java.util.ArrayList) r10
            if (r10 != 0) goto L15d
            java.lang.Object r10 = r1.f4733a
            y1.e r10 = (y1.e) r10
            java.lang.Object r10 = r10.a()
            java.util.ArrayList r10 = (java.util.ArrayList) r10
            if (r10 != 0) goto L156
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
        L156:
            java.lang.Object r11 = r1.f4736d
            o.k r11 = (o.k) r11
            r11.put(r9, r10)
        L15d:
            r10.add(r5)
        L160:
            int r7 = r7 + 1
            goto Ld6
        L164:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "All nodes must be present in the graph before being added as an edge"
            r0.<init>(r1)
            throw r0
        L16c:
            int r4 = r4 + 1
            goto L36
        L170:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Could not find CoordinatorLayout descendant view with id "
            r1.<init>(r2)
            android.content.res.Resources r2 = r13.getResources()
            java.lang.String r2 = r2.getResourceName(r7)
            r1.append(r2)
            java.lang.String r2 = " to anchor view "
            r1.append(r2)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L194:
            java.lang.Object r2 = r1.f4735c
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            r2.clear()
            java.lang.Object r2 = r1.f4734b
            java.util.HashSet r2 = (java.util.HashSet) r2
            r2.clear()
            java.lang.Object r2 = r1.f4736d
            o.k r2 = (o.k) r2
            int r2 = r2.f6805u
        L1a8:
            if (r3 >= r2) goto L1c0
            java.lang.Object r4 = r1.f4736d
            o.k r4 = (o.k) r4
            java.lang.Object r4 = r4.h(r3)
            java.lang.Object r5 = r1.f4735c
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            java.lang.Object r6 = r1.f4734b
            java.util.HashSet r6 = (java.util.HashSet) r6
            r1.f(r4, r5, r6)
            int r3 = r3 + 1
            goto L1a8
        L1c0:
            java.lang.Object r1 = r1.f4735c
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r0.addAll(r1)
            java.util.Collections.reverse(r0)
            return
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean r1) {
            r0 = this;
            super.setFitsSystemWindows(r1)
            r0.w()
            return
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(android.view.ViewGroup.OnHierarchyChangeListener r1) {
            r0 = this;
            r0.I = r1
            return
    }

    public void setStatusBarBackground(android.graphics.drawable.Drawable r3) {
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.H
            if (r0 == r3) goto L47
            r1 = 0
            if (r0 == 0) goto La
            r0.setCallback(r1)
        La:
            if (r3 == 0) goto L10
            android.graphics.drawable.Drawable r1 = r3.mutate()
        L10:
            r2.H = r1
            if (r1 == 0) goto L42
            boolean r3 = r1.isStateful()
            if (r3 == 0) goto L23
            android.graphics.drawable.Drawable r3 = r2.H
            int[] r0 = r2.getDrawableState()
            r3.setState(r0)
        L23:
            android.graphics.drawable.Drawable r3 = r2.H
            java.util.WeakHashMap r0 = r2.y0.f7923a
            int r0 = r2.i0.d(r2)
            s4.h.i0(r3, r0)
            android.graphics.drawable.Drawable r3 = r2.H
            int r0 = r2.getVisibility()
            r1 = 0
            if (r0 != 0) goto L39
            r0 = 1
            goto L3a
        L39:
            r0 = 0
        L3a:
            r3.setVisible(r0, r1)
            android.graphics.drawable.Drawable r3 = r2.H
            r3.setCallback(r2)
        L42:
            java.util.WeakHashMap r3 = r2.y0.f7923a
            r2.h0.k(r2)
        L47:
            return
    }

    public void setStatusBarBackgroundColor(int r2) {
            r1 = this;
            android.graphics.drawable.ColorDrawable r0 = new android.graphics.drawable.ColorDrawable
            r0.<init>(r2)
            r1.setStatusBarBackground(r0)
            return
    }

    public void setStatusBarBackgroundResource(int r3) {
            r2 = this;
            if (r3 == 0) goto Ld
            android.content.Context r0 = r2.getContext()
            java.lang.Object r1 = i2.h.f5223a
            android.graphics.drawable.Drawable r3 = i2.c.b(r0, r3)
            goto Le
        Ld:
            r3 = 0
        Le:
            r2.setStatusBarBackground(r3)
            return
    }

    @Override // android.view.View
    public void setVisibility(int r3) {
            r2 = this;
            super.setVisibility(r3)
            r0 = 0
            if (r3 != 0) goto L8
            r3 = 1
            goto L9
        L8:
            r3 = 0
        L9:
            android.graphics.drawable.Drawable r1 = r2.H
            if (r1 == 0) goto L18
            boolean r1 = r1.isVisible()
            if (r1 == r3) goto L18
            android.graphics.drawable.Drawable r1 = r2.H
            r1.setVisible(r3, r0)
        L18:
            return
    }

    public final void t(boolean r14) {
            r13 = this;
            int r0 = r13.getChildCount()
            r1 = 0
            r2 = 0
        L6:
            if (r2 >= r0) goto L32
            android.view.View r3 = r13.getChildAt(r2)
            android.view.ViewGroup$LayoutParams r4 = r3.getLayoutParams()
            f2.d r4 = (f2.d) r4
            f2.a r4 = r4.f4334a
            if (r4 == 0) goto L2f
            long r7 = android.os.SystemClock.uptimeMillis()
            r9 = 3
            r10 = 0
            r11 = 0
            r12 = 0
            r5 = r7
            android.view.MotionEvent r5 = android.view.MotionEvent.obtain(r5, r7, r9, r10, r11, r12)
            if (r14 == 0) goto L29
            r4.f(r13, r3, r5)
            goto L2c
        L29:
            r4.q(r3, r5)
        L2c:
            r5.recycle()
        L2f:
            int r2 = r2 + 1
            goto L6
        L32:
            r14 = 0
        L33:
            if (r14 >= r0) goto L44
            android.view.View r2 = r13.getChildAt(r14)
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            f2.d r2 = (f2.d) r2
            r2.f4346m = r1
            int r14 = r14 + 1
            goto L33
        L44:
            r14 = 0
            r13.B = r14
            r13.f1179y = r1
            return
    }

    @Override // android.view.View
    public final boolean verifyDrawable(android.graphics.drawable.Drawable r2) {
            r1 = this;
            boolean r0 = super.verifyDrawable(r2)
            if (r0 != 0) goto Ld
            android.graphics.drawable.Drawable r0 = r1.H
            if (r2 != r0) goto Lb
            goto Ld
        Lb:
            r2 = 0
            goto Le
        Ld:
            r2 = 1
        Le:
            return r2
    }

    public final void w() {
            r2 = this;
            java.util.WeakHashMap r0 = r2.y0.f7923a
            boolean r0 = r2.h0.b(r2)
            if (r0 == 0) goto L20
            d.g0 r0 = r2.J
            if (r0 != 0) goto L15
            d.g0 r0 = new d.g0
            r1 = 13
            r0.<init>(r1, r2)
            r2.J = r0
        L15:
            d.g0 r0 = r2.J
            r2.n0.u(r2, r0)
            r0 = 1280(0x500, float:1.794E-42)
            r2.setSystemUiVisibility(r0)
            goto L24
        L20:
            r0 = 0
            r2.n0.u(r2, r0)
        L24:
            return
    }
}
