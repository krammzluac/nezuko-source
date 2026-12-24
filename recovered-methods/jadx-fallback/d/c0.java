package d;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends d.r implements i.m, android.view.LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final o.k f3609q0 = null;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final int[] f3610r0 = null;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final boolean f3611s0 = false;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final boolean f3612t0 = false;
    public h.l A;
    public java.lang.CharSequence B;
    public j.p1 C;
    public d.t D;
    public d.t E;
    public h.c F;
    public androidx.appcompat.widget.ActionBarContextView G;
    public android.widget.PopupWindow H;
    public d.s I;
    public r2.i1 J;
    public boolean K;
    public android.view.ViewGroup L;
    public android.widget.TextView M;
    public android.view.View N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public d.b0[] W;
    public d.b0 X;
    public boolean Y;
    public boolean Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f3613a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f3614b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public android.content.res.Configuration f3615c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int f3616d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f3617e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f3618f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f3619g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public d.x f3620h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public d.x f3621i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f3622j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f3623k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final d.s f3624l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f3625m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public android.graphics.Rect f3626n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public android.graphics.Rect f3627o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public d.f0 f3628p0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final java.lang.Object f3629u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final android.content.Context f3630v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public android.view.Window f3631w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public d.w f3632x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final d.q f3633y;
    public d.b z;

    static {
            o.k r0 = new o.k
            r0.<init>()
            d.c0.f3609q0 = r0
            r0 = 16842836(0x1010054, float:2.3693793E-38)
            int[] r0 = new int[]{r0}
            d.c0.f3610r0 = r0
            java.lang.String r0 = "robolectric"
            java.lang.String r1 = android.os.Build.FINGERPRINT
            boolean r0 = r0.equals(r1)
            r1 = 1
            r0 = r0 ^ r1
            d.c0.f3611s0 = r0
            d.c0.f3612t0 = r1
            return
    }

    public c0(android.content.Context r5, android.view.Window r6, d.q r7, java.lang.Object r8) {
            r4 = this;
            r4.<init>()
            r0 = 0
            r4.J = r0
            r1 = -100
            r4.f3616d0 = r1
            d.s r2 = new d.s
            r3 = 0
            r2.<init>(r4, r3)
            r4.f3624l0 = r2
            r4.f3630v = r5
            r4.f3633y = r7
            r4.f3629u = r8
            boolean r7 = r8 instanceof android.app.Dialog
            if (r7 == 0) goto L3d
        L1c:
            if (r5 == 0) goto L30
            boolean r7 = r5 instanceof d.p
            if (r7 == 0) goto L25
            d.p r5 = (d.p) r5
            goto L31
        L25:
            boolean r7 = r5 instanceof android.content.ContextWrapper
            if (r7 == 0) goto L30
            android.content.ContextWrapper r5 = (android.content.ContextWrapper) r5
            android.content.Context r5 = r5.getBaseContext()
            goto L1c
        L30:
            r5 = r0
        L31:
            if (r5 == 0) goto L3d
            d.r r5 = r5.getDelegate()
            d.c0 r5 = (d.c0) r5
            int r5 = r5.f3616d0
            r4.f3616d0 = r5
        L3d:
            int r5 = r4.f3616d0
            if (r5 != r1) goto L68
            o.k r5 = d.c0.f3609q0
            java.lang.Object r7 = r4.f3629u
            java.lang.Class r7 = r7.getClass()
            java.lang.String r7 = r7.getName()
            java.lang.Object r7 = r5.getOrDefault(r7, r0)
            java.lang.Integer r7 = (java.lang.Integer) r7
            if (r7 == 0) goto L68
            int r7 = r7.intValue()
            r4.f3616d0 = r7
            java.lang.Object r7 = r4.f3629u
            java.lang.Class r7 = r7.getClass()
            java.lang.String r7 = r7.getName()
            r5.remove(r7)
        L68:
            if (r6 == 0) goto L6d
            r4.o(r6)
        L6d:
            j.x.d()
            return
    }

    public static android.content.res.Configuration s(android.content.Context r1, int r2, android.content.res.Configuration r3, boolean r4) {
            r0 = 1
            if (r2 == r0) goto L1e
            r0 = 2
            if (r2 == r0) goto L1b
            if (r4 == 0) goto La
            r1 = 0
            goto L20
        La:
            android.content.Context r1 = r1.getApplicationContext()
            android.content.res.Resources r1 = r1.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            int r1 = r1.uiMode
            r1 = r1 & 48
            goto L20
        L1b:
            r1 = 32
            goto L20
        L1e:
            r1 = 16
        L20:
            android.content.res.Configuration r2 = new android.content.res.Configuration
            r2.<init>()
            r4 = 0
            r2.fontScale = r4
            if (r3 == 0) goto L2d
            r2.setTo(r3)
        L2d:
            int r3 = r2.uiMode
            r3 = r3 & (-49)
            r1 = r1 | r3
            r2.uiMode = r1
            return r2
    }

    public final void A(int r3) {
            r2 = this;
            int r0 = r2.f3623k0
            r1 = 1
            int r3 = r1 << r3
            r3 = r3 | r0
            r2.f3623k0 = r3
            boolean r3 = r2.f3622j0
            if (r3 != 0) goto L1b
            android.view.Window r3 = r2.f3631w
            android.view.View r3 = r3.getDecorView()
            java.util.WeakHashMap r0 = r2.y0.f7923a
            d.s r0 = r2.f3624l0
            r2.h0.m(r3, r0)
            r2.f3622j0 = r1
        L1b:
            return
    }

    public final int B(android.content.Context r3, int r4) {
            r2 = this;
            r0 = -100
            r1 = -1
            if (r4 == r0) goto L4f
            if (r4 == r1) goto L4e
            if (r4 == 0) goto L2c
            r0 = 1
            if (r4 == r0) goto L4e
            r0 = 2
            if (r4 == r0) goto L4e
            r0 = 3
            if (r4 != r0) goto L24
            d.x r4 = r2.f3621i0
            if (r4 != 0) goto L1d
            d.x r4 = new d.x
            r4.<init>(r2, r3)
            r2.f3621i0 = r4
        L1d:
            d.x r3 = r2.f3621i0
            int r3 = r3.d()
            return r3
        L24:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate."
            r3.<init>(r4)
            throw r3
        L2c:
            int r4 = android.os.Build.VERSION.SDK_INT
            r0 = 23
            if (r4 < r0) goto L45
            android.content.Context r4 = r3.getApplicationContext()
            java.lang.String r0 = "uimode"
            java.lang.Object r4 = r4.getSystemService(r0)
            android.app.UiModeManager r4 = (android.app.UiModeManager) r4
            int r4 = r4.getNightMode()
            if (r4 != 0) goto L45
            return r1
        L45:
            d.z r3 = r2.x(r3)
            int r3 = r3.d()
            return r3
        L4e:
            return r4
        L4f:
            return r1
    }

    public final void C(d.b0 r14, android.view.KeyEvent r15) {
            r13 = this;
            boolean r0 = r14.f3605m
            if (r0 != 0) goto L1cb
            boolean r0 = r13.f3614b0
            if (r0 == 0) goto La
            goto L1cb
        La:
            int r0 = r14.f3593a
            android.content.Context r1 = r13.f3630v
            if (r0 != 0) goto L20
            android.content.res.Resources r2 = r1.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
            int r2 = r2.screenLayout
            r2 = r2 & 15
            r3 = 4
            if (r2 != r3) goto L20
            return
        L20:
            android.view.Window r2 = r13.f3631w
            android.view.Window$Callback r2 = r2.getCallback()
            r3 = 1
            if (r2 == 0) goto L35
            i.o r4 = r14.f3600h
            boolean r0 = r2.onMenuOpened(r0, r4)
            if (r0 != 0) goto L35
            r13.r(r14, r3)
            return
        L35:
            java.lang.String r0 = "window"
            java.lang.Object r0 = r1.getSystemService(r0)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            if (r0 != 0) goto L40
            return
        L40:
            boolean r15 = r13.E(r14, r15)
            if (r15 != 0) goto L47
            return
        L47:
            d.a0 r15 = r14.f3597e
            r2 = 0
            r4 = -2
            if (r15 == 0) goto L64
            boolean r5 = r14.f3606n
            if (r5 == 0) goto L52
            goto L64
        L52:
            android.view.View r15 = r14.f3599g
            if (r15 == 0) goto L1a8
            android.view.ViewGroup$LayoutParams r15 = r15.getLayoutParams()
            if (r15 == 0) goto L1a8
            int r15 = r15.width
            r1 = -1
            if (r15 != r1) goto L1a8
            r6 = -1
            goto L1a9
        L64:
            if (r15 != 0) goto Ldd
            r13.z()
            d.b r15 = r13.z
            if (r15 == 0) goto L72
            android.content.Context r15 = r15.e()
            goto L73
        L72:
            r15 = 0
        L73:
            if (r15 != 0) goto L76
            goto L77
        L76:
            r1 = r15
        L77:
            android.util.TypedValue r15 = new android.util.TypedValue
            r15.<init>()
            android.content.res.Resources r5 = r1.getResources()
            android.content.res.Resources$Theme r5 = r5.newTheme()
            android.content.res.Resources$Theme r6 = r1.getTheme()
            r5.setTo(r6)
            r6 = 2130903045(0x7f030005, float:1.7412897E38)
            r5.resolveAttribute(r6, r15, r3)
            int r6 = r15.resourceId
            if (r6 == 0) goto L98
            r5.applyStyle(r6, r3)
        L98:
            r6 = 2130903915(0x7f03036b, float:1.7414661E38)
            r5.resolveAttribute(r6, r15, r3)
            int r15 = r15.resourceId
            if (r15 == 0) goto La6
        La2:
            r5.applyStyle(r15, r3)
            goto Laa
        La6:
            r15 = 2131952136(0x7f130208, float:1.9540706E38)
            goto La2
        Laa:
            h.f r15 = new h.f
            r15.<init>(r1, r2)
            android.content.res.Resources$Theme r1 = r15.getTheme()
            r1.setTo(r5)
            r14.f3602j = r15
            int[] r1 = c.a.f2362j
            android.content.res.TypedArray r15 = r15.obtainStyledAttributes(r1)
            r1 = 86
            int r1 = r15.getResourceId(r1, r2)
            r14.f3594b = r1
            int r1 = r15.getResourceId(r3, r2)
            r14.f3596d = r1
            r15.recycle()
            d.a0 r15 = new d.a0
            h.f r1 = r14.f3602j
            r15.<init>(r13, r1)
            r14.f3597e = r15
            r15 = 81
            r14.f3595c = r15
            goto Lec
        Ldd:
            boolean r1 = r14.f3606n
            if (r1 == 0) goto Lec
            int r15 = r15.getChildCount()
            if (r15 <= 0) goto Lec
            d.a0 r15 = r14.f3597e
            r15.removeAllViews()
        Lec:
            android.view.View r15 = r14.f3599g
            if (r15 == 0) goto Lf3
            r14.f3598f = r15
            goto L14f
        Lf3:
            i.o r15 = r14.f3600h
            if (r15 != 0) goto Lf9
            goto L1c9
        Lf9:
            d.t r15 = r13.E
            if (r15 != 0) goto L105
            d.t r15 = new d.t
            r1 = 5
            r15.<init>(r13, r1)
            r13.E = r15
        L105:
            d.t r15 = r13.E
            i.k r1 = r14.f3601i
            if (r1 != 0) goto L11d
            i.k r1 = new i.k
            h.f r5 = r14.f3602j
            r1.<init>(r5)
            r14.f3601i = r1
            r1.f5068w = r15
            i.o r15 = r14.f3600h
            android.content.Context r5 = r15.f5077a
            r15.b(r1, r5)
        L11d:
            i.k r15 = r14.f3601i
            d.a0 r1 = r14.f3597e
            androidx.appcompat.view.menu.ExpandedMenuView r5 = r15.f5067v
            if (r5 != 0) goto L149
            android.view.LayoutInflater r5 = r15.f5065t
            r6 = 2131492877(0x7f0c000d, float:1.8609218E38)
            android.view.View r1 = r5.inflate(r6, r1, r2)
            androidx.appcompat.view.menu.ExpandedMenuView r1 = (androidx.appcompat.view.menu.ExpandedMenuView) r1
            r15.f5067v = r1
            i.j r1 = r15.f5069x
            if (r1 != 0) goto L13d
            i.j r1 = new i.j
            r1.<init>(r15)
            r15.f5069x = r1
        L13d:
            androidx.appcompat.view.menu.ExpandedMenuView r1 = r15.f5067v
            i.j r5 = r15.f5069x
            r1.setAdapter(r5)
            androidx.appcompat.view.menu.ExpandedMenuView r1 = r15.f5067v
            r1.setOnItemClickListener(r15)
        L149:
            androidx.appcompat.view.menu.ExpandedMenuView r15 = r15.f5067v
            r14.f3598f = r15
            if (r15 == 0) goto L1c9
        L14f:
            android.view.View r15 = r14.f3598f
            if (r15 != 0) goto L155
            goto L1c9
        L155:
            android.view.View r15 = r14.f3599g
            if (r15 == 0) goto L15a
            goto L16f
        L15a:
            i.k r15 = r14.f3601i
            i.j r1 = r15.f5069x
            if (r1 != 0) goto L167
            i.j r1 = new i.j
            r1.<init>(r15)
            r15.f5069x = r1
        L167:
            i.j r15 = r15.f5069x
            int r15 = r15.getCount()
            if (r15 <= 0) goto L1c9
        L16f:
            android.view.View r15 = r14.f3598f
            android.view.ViewGroup$LayoutParams r15 = r15.getLayoutParams()
            if (r15 != 0) goto L17c
            android.view.ViewGroup$LayoutParams r15 = new android.view.ViewGroup$LayoutParams
            r15.<init>(r4, r4)
        L17c:
            int r1 = r14.f3594b
            d.a0 r5 = r14.f3597e
            r5.setBackgroundResource(r1)
            android.view.View r1 = r14.f3598f
            android.view.ViewParent r1 = r1.getParent()
            boolean r5 = r1 instanceof android.view.ViewGroup
            if (r5 == 0) goto L194
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            android.view.View r5 = r14.f3598f
            r1.removeView(r5)
        L194:
            d.a0 r1 = r14.f3597e
            android.view.View r5 = r14.f3598f
            r1.addView(r5, r15)
            android.view.View r15 = r14.f3598f
            boolean r15 = r15.hasFocus()
            if (r15 != 0) goto L1a8
            android.view.View r15 = r14.f3598f
            r15.requestFocus()
        L1a8:
            r6 = -2
        L1a9:
            r14.f3604l = r2
            android.view.WindowManager$LayoutParams r15 = new android.view.WindowManager$LayoutParams
            r7 = -2
            r8 = 0
            r9 = 0
            r10 = 1002(0x3ea, float:1.404E-42)
            r11 = 8519680(0x820000, float:1.1938615E-38)
            r12 = -3
            r5 = r15
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            int r1 = r14.f3595c
            r15.gravity = r1
            int r1 = r14.f3596d
            r15.windowAnimations = r1
            d.a0 r1 = r14.f3597e
            r0.addView(r1, r15)
            r14.f3605m = r3
            return
        L1c9:
            r14.f3606n = r3
        L1cb:
            return
    }

    public final boolean D(d.b0 r3, int r4, android.view.KeyEvent r5) {
            r2 = this;
            boolean r0 = r5.isSystem()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            boolean r0 = r3.f3603k
            if (r0 != 0) goto L12
            boolean r0 = r2.E(r3, r5)
            if (r0 == 0) goto L1b
        L12:
            i.o r3 = r3.f3600h
            if (r3 == 0) goto L1b
            r0 = 1
            boolean r1 = r3.performShortcut(r4, r5, r0)
        L1b:
            return r1
    }

    public final boolean E(d.b0 r13, android.view.KeyEvent r14) {
            r12 = this;
            boolean r0 = r12.f3614b0
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            boolean r0 = r13.f3603k
            r2 = 1
            if (r0 == 0) goto Lc
            return r2
        Lc:
            d.b0 r0 = r12.X
            if (r0 == 0) goto L15
            if (r0 == r13) goto L15
            r12.r(r0, r1)
        L15:
            android.view.Window r0 = r12.f3631w
            android.view.Window$Callback r0 = r0.getCallback()
            int r3 = r13.f3593a
            if (r0 == 0) goto L25
            android.view.View r4 = r0.onCreatePanelView(r3)
            r13.f3599g = r4
        L25:
            r4 = 108(0x6c, float:1.51E-43)
            if (r3 == 0) goto L2e
            if (r3 != r4) goto L2c
            goto L2e
        L2c:
            r5 = 0
            goto L2f
        L2e:
            r5 = 1
        L2f:
            if (r5 == 0) goto L40
            j.p1 r6 = r12.C
            if (r6 == 0) goto L40
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.k()
            j.q1 r6 = r6.f638w
            j.z3 r6 = (j.z3) r6
            r6.f5605l = r2
        L40:
            android.view.View r6 = r13.f3599g
            if (r6 != 0) goto L169
            if (r5 == 0) goto L4c
            d.b r6 = r12.z
            boolean r6 = r6 instanceof d.k0
            if (r6 != 0) goto L169
        L4c:
            i.o r6 = r13.f3600h
            r7 = 0
            if (r6 == 0) goto L55
            boolean r8 = r13.f3607o
            if (r8 == 0) goto L11d
        L55:
            if (r6 != 0) goto Ld7
            android.content.Context r6 = r12.f3630v
            if (r3 == 0) goto L5d
            if (r3 != r4) goto Lb4
        L5d:
            j.p1 r4 = r12.C
            if (r4 == 0) goto Lb4
            android.util.TypedValue r4 = new android.util.TypedValue
            r4.<init>()
            android.content.res.Resources$Theme r8 = r6.getTheme()
            r9 = 2130903052(0x7f03000c, float:1.7412911E38)
            r8.resolveAttribute(r9, r4, r2)
            int r9 = r4.resourceId
            r10 = 2130903053(0x7f03000d, float:1.7412913E38)
            if (r9 == 0) goto L8b
            android.content.res.Resources r9 = r6.getResources()
            android.content.res.Resources$Theme r9 = r9.newTheme()
            r9.setTo(r8)
            int r11 = r4.resourceId
            r9.applyStyle(r11, r2)
            r9.resolveAttribute(r10, r4, r2)
            goto L8f
        L8b:
            r8.resolveAttribute(r10, r4, r2)
            r9 = r7
        L8f:
            int r10 = r4.resourceId
            if (r10 == 0) goto La5
            if (r9 != 0) goto La0
            android.content.res.Resources r9 = r6.getResources()
            android.content.res.Resources$Theme r9 = r9.newTheme()
            r9.setTo(r8)
        La0:
            int r4 = r4.resourceId
            r9.applyStyle(r4, r2)
        La5:
            if (r9 == 0) goto Lb4
            h.f r4 = new h.f
            r4.<init>(r6, r1)
            android.content.res.Resources$Theme r6 = r4.getTheme()
            r6.setTo(r9)
            r6 = r4
        Lb4:
            i.o r4 = new i.o
            r4.<init>(r6)
            r4.f5081e = r12
            i.o r6 = r13.f3600h
            if (r4 != r6) goto Lc0
            goto Ld2
        Lc0:
            if (r6 == 0) goto Lc7
            i.k r8 = r13.f3601i
            r6.r(r8)
        Lc7:
            r13.f3600h = r4
            i.k r6 = r13.f3601i
            if (r6 == 0) goto Ld2
            android.content.Context r8 = r4.f5077a
            r4.b(r6, r8)
        Ld2:
            i.o r4 = r13.f3600h
            if (r4 != 0) goto Ld7
            return r1
        Ld7:
            if (r5 == 0) goto Lf2
            j.p1 r4 = r12.C
            if (r4 == 0) goto Lf2
            d.t r6 = r12.D
            if (r6 != 0) goto Le9
            d.t r6 = new d.t
            r8 = 4
            r6.<init>(r12, r8)
            r12.D = r6
        Le9:
            i.o r6 = r13.f3600h
            d.t r8 = r12.D
            androidx.appcompat.widget.ActionBarOverlayLayout r4 = (androidx.appcompat.widget.ActionBarOverlayLayout) r4
            r4.l(r6, r8)
        Lf2:
            i.o r4 = r13.f3600h
            r4.w()
            i.o r4 = r13.f3600h
            boolean r3 = r0.onCreatePanelMenu(r3, r4)
            if (r3 != 0) goto L11b
            i.o r14 = r13.f3600h
            if (r14 != 0) goto L104
            goto L10d
        L104:
            if (r14 == 0) goto L10b
            i.k r0 = r13.f3601i
            r14.r(r0)
        L10b:
            r13.f3600h = r7
        L10d:
            if (r5 == 0) goto L11a
            j.p1 r13 = r12.C
            if (r13 == 0) goto L11a
            d.t r14 = r12.D
            androidx.appcompat.widget.ActionBarOverlayLayout r13 = (androidx.appcompat.widget.ActionBarOverlayLayout) r13
            r13.l(r7, r14)
        L11a:
            return r1
        L11b:
            r13.f3607o = r1
        L11d:
            i.o r3 = r13.f3600h
            r3.w()
            android.os.Bundle r3 = r13.f3608p
            if (r3 == 0) goto L12d
            i.o r4 = r13.f3600h
            r4.s(r3)
            r13.f3608p = r7
        L12d:
            android.view.View r3 = r13.f3599g
            i.o r4 = r13.f3600h
            boolean r0 = r0.onPreparePanel(r1, r3, r4)
            if (r0 != 0) goto L14a
            if (r5 == 0) goto L144
            j.p1 r14 = r12.C
            if (r14 == 0) goto L144
            d.t r0 = r12.D
            androidx.appcompat.widget.ActionBarOverlayLayout r14 = (androidx.appcompat.widget.ActionBarOverlayLayout) r14
            r14.l(r7, r0)
        L144:
            i.o r13 = r13.f3600h
            r13.v()
            return r1
        L14a:
            if (r14 == 0) goto L151
            int r14 = r14.getDeviceId()
            goto L152
        L151:
            r14 = -1
        L152:
            android.view.KeyCharacterMap r14 = android.view.KeyCharacterMap.load(r14)
            int r14 = r14.getKeyboardType()
            if (r14 == r2) goto L15e
            r14 = 1
            goto L15f
        L15e:
            r14 = 0
        L15f:
            i.o r0 = r13.f3600h
            r0.setQwertyMode(r14)
            i.o r14 = r13.f3600h
            r14.v()
        L169:
            r13.f3603k = r2
            r13.f3604l = r1
            r12.X = r13
            return r2
    }

    public final void F() {
            r2 = this;
            boolean r0 = r2.K
            if (r0 != 0) goto L5
            return
        L5:
            android.util.AndroidRuntimeException r0 = new android.util.AndroidRuntimeException
            java.lang.String r1 = "Window feature must be requested before adding content"
            r0.<init>(r1)
            throw r0
    }

    public final int G(r2.i2 r12, android.graphics.Rect r13) {
            r11 = this;
            r0 = 0
            if (r12 == 0) goto L8
            int r1 = r12.d()
            goto Le
        L8:
            if (r13 == 0) goto Ld
            int r1 = r13.top
            goto Le
        Ld:
            r1 = 0
        Le:
            androidx.appcompat.widget.ActionBarContextView r2 = r11.G
            r3 = 8
            if (r2 == 0) goto L135
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            boolean r2 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r2 == 0) goto L135
            androidx.appcompat.widget.ActionBarContextView r2 = r11.G
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            androidx.appcompat.widget.ActionBarContextView r4 = r11.G
            boolean r4 = r4.isShown()
            r5 = 1
            if (r4 == 0) goto L123
            android.graphics.Rect r4 = r11.f3626n0
            if (r4 != 0) goto L3f
            android.graphics.Rect r4 = new android.graphics.Rect
            r4.<init>()
            r11.f3626n0 = r4
            android.graphics.Rect r4 = new android.graphics.Rect
            r4.<init>()
            r11.f3627o0 = r4
        L3f:
            android.graphics.Rect r4 = r11.f3626n0
            android.graphics.Rect r6 = r11.f3627o0
            if (r12 != 0) goto L49
            r4.set(r13)
            goto L5c
        L49:
            int r13 = r12.b()
            int r7 = r12.d()
            int r8 = r12.c()
            int r12 = r12.a()
            r4.set(r13, r7, r8, r12)
        L5c:
            android.view.ViewGroup r12 = r11.L
            java.lang.reflect.Method r13 = j.g4.f5358a
            if (r13 == 0) goto L75
            r7 = 2
            java.lang.Object[] r7 = new java.lang.Object[r7]     // Catch: java.lang.Exception -> L6d
            r7[r0] = r4     // Catch: java.lang.Exception -> L6d
            r7[r5] = r6     // Catch: java.lang.Exception -> L6d
            r13.invoke(r12, r7)     // Catch: java.lang.Exception -> L6d
            goto L75
        L6d:
            r12 = move-exception
            java.lang.String r13 = "ViewUtils"
            java.lang.String r6 = "Could not invoke computeFitSystemWindows"
            android.util.Log.d(r13, r6, r12)
        L75:
            int r12 = r4.top
            int r13 = r4.left
            int r4 = r4.right
            android.view.ViewGroup r6 = r11.L
            r2.i2 r6 = r2.y0.h(r6)
            if (r6 != 0) goto L85
            r7 = 0
            goto L89
        L85:
            int r7 = r6.b()
        L89:
            if (r6 != 0) goto L8d
            r6 = 0
            goto L91
        L8d:
            int r6 = r6.c()
        L91:
            int r8 = r2.topMargin
            if (r8 != r12) goto La0
            int r8 = r2.leftMargin
            if (r8 != r13) goto La0
            int r8 = r2.rightMargin
            if (r8 == r4) goto L9e
            goto La0
        L9e:
            r13 = 0
            goto La7
        La0:
            r2.topMargin = r12
            r2.leftMargin = r13
            r2.rightMargin = r4
            r13 = 1
        La7:
            android.content.Context r4 = r11.f3630v
            if (r12 <= 0) goto Lcf
            android.view.View r12 = r11.N
            if (r12 != 0) goto Lcf
            android.view.View r12 = new android.view.View
            r12.<init>(r4)
            r11.N = r12
            r12.setVisibility(r3)
            android.widget.FrameLayout$LayoutParams r12 = new android.widget.FrameLayout$LayoutParams
            int r8 = r2.topMargin
            r9 = -1
            r10 = 51
            r12.<init>(r9, r8, r10)
            r12.leftMargin = r7
            r12.rightMargin = r6
            android.view.ViewGroup r6 = r11.L
            android.view.View r7 = r11.N
            r6.addView(r7, r9, r12)
            goto Lf2
        Lcf:
            android.view.View r12 = r11.N
            if (r12 == 0) goto Lf2
            android.view.ViewGroup$LayoutParams r12 = r12.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r12 = (android.view.ViewGroup.MarginLayoutParams) r12
            int r8 = r12.height
            int r9 = r2.topMargin
            if (r8 != r9) goto Le7
            int r8 = r12.leftMargin
            if (r8 != r7) goto Le7
            int r8 = r12.rightMargin
            if (r8 == r6) goto Lf2
        Le7:
            r12.height = r9
            r12.leftMargin = r7
            r12.rightMargin = r6
            android.view.View r6 = r11.N
            r6.setLayoutParams(r12)
        Lf2:
            android.view.View r12 = r11.N
            if (r12 == 0) goto Lf7
            goto Lf8
        Lf7:
            r5 = 0
        Lf8:
            if (r5 == 0) goto L119
            int r12 = r12.getVisibility()
            if (r12 == 0) goto L119
            android.view.View r12 = r11.N
            int r6 = r2.h0.g(r12)
            r6 = r6 & 8192(0x2000, float:1.148E-41)
            if (r6 == 0) goto L112
            r6 = 2131034118(0x7f050006, float:1.7678745E38)
        L10d:
            int r4 = i2.h.b(r4, r6)
            goto L116
        L112:
            r6 = 2131034117(0x7f050005, float:1.7678742E38)
            goto L10d
        L116:
            r12.setBackgroundColor(r4)
        L119:
            boolean r12 = r11.S
            if (r12 != 0) goto L120
            if (r5 == 0) goto L120
            r1 = 0
        L120:
            r12 = r5
            r5 = r13
            goto L12d
        L123:
            int r12 = r2.topMargin
            if (r12 == 0) goto L12b
            r2.topMargin = r0
            r12 = 0
            goto L12d
        L12b:
            r12 = 0
            r5 = 0
        L12d:
            if (r5 == 0) goto L136
            androidx.appcompat.widget.ActionBarContextView r13 = r11.G
            r13.setLayoutParams(r2)
            goto L136
        L135:
            r12 = 0
        L136:
            android.view.View r13 = r11.N
            if (r13 == 0) goto L142
            if (r12 == 0) goto L13d
            goto L13f
        L13d:
            r0 = 8
        L13f:
            r13.setVisibility(r0)
        L142:
            return r1
    }

    @Override // d.r
    public final void a() {
            r2 = this;
            android.content.Context r0 = r2.f3630v
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            android.view.LayoutInflater$Factory r1 = r0.getFactory()
            if (r1 != 0) goto L10
            r0.setFactory2(r2)
            goto L1f
        L10:
            android.view.LayoutInflater$Factory2 r0 = r0.getFactory2()
            boolean r0 = r0 instanceof d.c0
            if (r0 != 0) goto L1f
            java.lang.String r0 = "AppCompatDelegate"
            java.lang.String r1 = "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's"
            android.util.Log.i(r0, r1)
        L1f:
            return
    }

    @Override // i.m
    public final void b(i.o r6) {
            r5 = this;
            j.p1 r6 = r5.C
            r0 = 1
            r1 = 0
            if (r6 == 0) goto Ld3
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.k()
            j.q1 r6 = r6.f638w
            j.z3 r6 = (j.z3) r6
            androidx.appcompat.widget.Toolbar r6 = r6.f5594a
            int r2 = r6.getVisibility()
            if (r2 != 0) goto Ld3
            androidx.appcompat.widget.ActionMenuView r6 = r6.f694s
            if (r6 == 0) goto Ld3
            boolean r6 = r6.K
            if (r6 == 0) goto Ld3
            android.content.Context r6 = r5.f3630v
            android.view.ViewConfiguration r6 = android.view.ViewConfiguration.get(r6)
            boolean r6 = r6.hasPermanentMenuKey()
            if (r6 == 0) goto L4a
            j.p1 r6 = r5.C
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.k()
            j.q1 r6 = r6.f638w
            j.z3 r6 = (j.z3) r6
            androidx.appcompat.widget.Toolbar r6 = r6.f5594a
            androidx.appcompat.widget.ActionMenuView r6 = r6.f694s
            if (r6 == 0) goto Ld3
            j.m r6 = r6.L
            if (r6 == 0) goto Ld3
            j.j r2 = r6.M
            if (r2 != 0) goto L4a
            boolean r6 = r6.k()
            if (r6 == 0) goto Ld3
        L4a:
            android.view.Window r6 = r5.f3631w
            android.view.Window$Callback r6 = r6.getCallback()
            j.p1 r2 = r5.C
            androidx.appcompat.widget.ActionBarOverlayLayout r2 = (androidx.appcompat.widget.ActionBarOverlayLayout) r2
            r2.k()
            j.q1 r2 = r2.f638w
            j.z3 r2 = (j.z3) r2
            androidx.appcompat.widget.Toolbar r2 = r2.f5594a
            boolean r2 = r2.q()
            r3 = 108(0x6c, float:1.51E-43)
            if (r2 == 0) goto L8c
            j.p1 r0 = r5.C
            androidx.appcompat.widget.ActionBarOverlayLayout r0 = (androidx.appcompat.widget.ActionBarOverlayLayout) r0
            r0.k()
            j.q1 r0 = r0.f638w
            j.z3 r0 = (j.z3) r0
            androidx.appcompat.widget.Toolbar r0 = r0.f5594a
            androidx.appcompat.widget.ActionMenuView r0 = r0.f694s
            if (r0 == 0) goto L7e
            j.m r0 = r0.L
            if (r0 == 0) goto L7e
            boolean r0 = r0.i()
        L7e:
            boolean r0 = r5.f3614b0
            if (r0 != 0) goto Le0
            d.b0 r0 = r5.y(r1)
            i.o r0 = r0.f3600h
            r6.onPanelClosed(r3, r0)
            goto Le0
        L8c:
            if (r6 == 0) goto Le0
            boolean r2 = r5.f3614b0
            if (r2 != 0) goto Le0
            boolean r2 = r5.f3622j0
            if (r2 == 0) goto La9
            int r2 = r5.f3623k0
            r0 = r0 & r2
            if (r0 == 0) goto La9
            android.view.Window r0 = r5.f3631w
            android.view.View r0 = r0.getDecorView()
            d.s r2 = r5.f3624l0
            r0.removeCallbacks(r2)
            r2.run()
        La9:
            d.b0 r0 = r5.y(r1)
            i.o r2 = r0.f3600h
            if (r2 == 0) goto Le0
            boolean r4 = r0.f3607o
            if (r4 != 0) goto Le0
            android.view.View r4 = r0.f3599g
            boolean r1 = r6.onPreparePanel(r1, r4, r2)
            if (r1 == 0) goto Le0
            i.o r0 = r0.f3600h
            r6.onMenuOpened(r3, r0)
            j.p1 r6 = r5.C
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.k()
            j.q1 r6 = r6.f638w
            j.z3 r6 = (j.z3) r6
            androidx.appcompat.widget.Toolbar r6 = r6.f5594a
            r6.w()
            goto Le0
        Ld3:
            d.b0 r6 = r5.y(r1)
            r6.f3606n = r0
            r5.r(r6, r1)
            r0 = 0
            r5.C(r6, r0)
        Le0:
            return
    }

    @Override // d.r
    public final void c() {
            r1 = this;
            d.b r0 = r1.z
            if (r0 == 0) goto L14
            r1.z()
            d.b r0 = r1.z
            boolean r0 = r0.f()
            if (r0 == 0) goto L10
            goto L14
        L10:
            r0 = 0
            r1.A(r0)
        L14:
            return
    }

    @Override // d.r
    public final void d() {
            r4 = this;
            r0 = 1
            r4.Z = r0
            r1 = 0
            r4.n(r1)
            r4.w()
            java.lang.Object r1 = r4.f3629u
            boolean r2 = r1 instanceof android.app.Activity
            if (r2 == 0) goto L44
            android.app.Activity r1 = (android.app.Activity) r1     // Catch: java.lang.IllegalArgumentException -> L22
            android.content.ComponentName r2 = r1.getComponentName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1b java.lang.IllegalArgumentException -> L22
            java.lang.String r1 = q4.a.V(r1, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1b java.lang.IllegalArgumentException -> L22
            goto L23
        L1b:
            r1 = move-exception
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException     // Catch: java.lang.IllegalArgumentException -> L22
            r2.<init>(r1)     // Catch: java.lang.IllegalArgumentException -> L22
            throw r2     // Catch: java.lang.IllegalArgumentException -> L22
        L22:
            r1 = 0
        L23:
            if (r1 == 0) goto L2f
            d.b r1 = r4.z
            if (r1 != 0) goto L2c
            r4.f3625m0 = r0
            goto L2f
        L2c:
            r1.l(r0)
        L2f:
            java.lang.Object r1 = d.r.f3767t
            monitor-enter(r1)
            d.r.f(r4)     // Catch: java.lang.Throwable -> L41
            o.c r2 = d.r.f3766s     // Catch: java.lang.Throwable -> L41
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference     // Catch: java.lang.Throwable -> L41
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L41
            r2.add(r3)     // Catch: java.lang.Throwable -> L41
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L41
            goto L44
        L41:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L41
            throw r0
        L44:
            android.content.res.Configuration r1 = new android.content.res.Configuration
            android.content.Context r2 = r4.f3630v
            android.content.res.Resources r2 = r2.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
            r1.<init>(r2)
            r4.f3615c0 = r1
            r4.f3613a0 = r0
            return
    }

    @Override // d.r
    public final void e() {
            r3 = this;
            java.lang.Object r0 = r3.f3629u
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L11
            java.lang.Object r0 = d.r.f3767t
            monitor-enter(r0)
            d.r.f(r3)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            goto L11
        Le:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r1
        L11:
            boolean r0 = r3.f3622j0
            if (r0 == 0) goto L20
            android.view.Window r0 = r3.f3631w
            android.view.View r0 = r0.getDecorView()
            d.s r1 = r3.f3624l0
            r0.removeCallbacks(r1)
        L20:
            r0 = 1
            r3.f3614b0 = r0
            int r0 = r3.f3616d0
            r1 = -100
            if (r0 == r1) goto L4d
            java.lang.Object r0 = r3.f3629u
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L4d
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L4d
            o.k r0 = d.c0.f3609q0
            java.lang.Object r1 = r3.f3629u
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.f3616d0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L5c
        L4d:
            o.k r0 = d.c0.f3609q0
            java.lang.Object r1 = r3.f3629u
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L5c:
            d.b r0 = r3.z
            if (r0 == 0) goto L63
            r0.h()
        L63:
            d.x r0 = r3.f3620h0
            if (r0 == 0) goto L6a
            r0.a()
        L6a:
            d.x r0 = r3.f3621i0
            if (r0 == 0) goto L71
            r0.a()
        L71:
            return
    }

    @Override // d.r
    public final boolean g(int r6) {
            r5 = this;
            r0 = 109(0x6d, float:1.53E-43)
            r1 = 108(0x6c, float:1.51E-43)
            r2 = 8
            java.lang.String r3 = "AppCompatDelegate"
            if (r6 != r2) goto L12
            java.lang.String r6 = "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature."
            android.util.Log.i(r3, r6)
            r6 = 108(0x6c, float:1.51E-43)
            goto L1d
        L12:
            r2 = 9
            if (r6 != r2) goto L1d
            java.lang.String r6 = "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature."
            android.util.Log.i(r3, r6)
            r6 = 109(0x6d, float:1.53E-43)
        L1d:
            boolean r2 = r5.U
            r3 = 0
            if (r2 == 0) goto L25
            if (r6 != r1) goto L25
            return r3
        L25:
            boolean r2 = r5.Q
            r4 = 1
            if (r2 == 0) goto L2e
            if (r6 != r4) goto L2e
            r5.Q = r3
        L2e:
            if (r6 == r4) goto L63
            r2 = 2
            if (r6 == r2) goto L5d
            r2 = 5
            if (r6 == r2) goto L57
            r2 = 10
            if (r6 == r2) goto L51
            if (r6 == r1) goto L4b
            if (r6 == r0) goto L45
            android.view.Window r0 = r5.f3631w
            boolean r6 = r0.requestFeature(r6)
            return r6
        L45:
            r5.F()
            r5.R = r4
            return r4
        L4b:
            r5.F()
            r5.Q = r4
            return r4
        L51:
            r5.F()
            r5.S = r4
            return r4
        L57:
            r5.F()
            r5.P = r4
            return r4
        L5d:
            r5.F()
            r5.O = r4
            return r4
        L63:
            r5.F()
            r5.U = r4
            return r4
    }

    @Override // d.r
    public final void h(int r3) {
            r2 = this;
            r2.v()
            android.view.ViewGroup r0 = r2.L
            r1 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r0 = r0.findViewById(r1)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r0.removeAllViews()
            android.content.Context r1 = r2.f3630v
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r1)
            r1.inflate(r3, r0)
            d.w r3 = r2.f3632x
            android.view.Window r0 = r2.f3631w
            android.view.Window$Callback r0 = r0.getCallback()
            r3.a(r0)
            return
    }

    @Override // d.r
    public final void i(android.view.View r3) {
            r2 = this;
            r2.v()
            android.view.ViewGroup r0 = r2.L
            r1 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r0 = r0.findViewById(r1)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r0.removeAllViews()
            r0.addView(r3)
            d.w r3 = r2.f3632x
            android.view.Window r0 = r2.f3631w
            android.view.Window$Callback r0 = r0.getCallback()
            r3.a(r0)
            return
    }

    @Override // d.r
    public final void j(android.view.View r3, android.view.ViewGroup.LayoutParams r4) {
            r2 = this;
            r2.v()
            android.view.ViewGroup r0 = r2.L
            r1 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r0 = r0.findViewById(r1)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r0.removeAllViews()
            r0.addView(r3, r4)
            d.w r3 = r2.f3632x
            android.view.Window r4 = r2.f3631w
            android.view.Window$Callback r4 = r4.getCallback()
            r3.a(r4)
            return
    }

    @Override // d.r
    public final void k(java.lang.CharSequence r2) {
            r1 = this;
            r1.B = r2
            j.p1 r0 = r1.C
            if (r0 == 0) goto La
            r0.setWindowTitle(r2)
            goto L19
        La:
            d.b r0 = r1.z
            if (r0 == 0) goto L12
            r0.n(r2)
            goto L19
        L12:
            android.widget.TextView r0 = r1.M
            if (r0 == 0) goto L19
            r0.setText(r2)
        L19:
            return
    }

    @Override // d.r
    public final h.c l(h.b r9) {
            r8 = this;
            if (r9 == 0) goto L1b8
            h.c r0 = r8.F
            if (r0 == 0) goto L9
            r0.a()
        L9:
            d.v r0 = new d.v
            r0.<init>(r8, r9)
            r8.z()
            d.b r9 = r8.z
            d.q r1 = r8.f3633y
            if (r9 == 0) goto L24
            h.c r9 = r9.o(r0)
            r8.F = r9
            if (r9 == 0) goto L24
            if (r1 == 0) goto L24
            r1.onSupportActionModeStarted(r9)
        L24:
            h.c r9 = r8.F
            if (r9 != 0) goto L1b5
            r2.i1 r9 = r8.J
            if (r9 == 0) goto L2f
            r9.b()
        L2f:
            h.c r9 = r8.F
            if (r9 == 0) goto L36
            r9.a()
        L36:
            r9 = 0
            if (r1 == 0) goto L43
            boolean r2 = r8.f3614b0
            if (r2 != 0) goto L43
            h.c r2 = r1.onWindowStartingSupportActionMode(r0)     // Catch: java.lang.AbstractMethodError -> L42
            goto L44
        L42:
        L43:
            r2 = r9
        L44:
            if (r2 == 0) goto L4a
            r8.F = r2
            goto L1a8
        L4a:
            androidx.appcompat.widget.ActionBarContextView r2 = r8.G
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L100
            boolean r2 = r8.T
            android.content.Context r5 = r8.f3630v
            if (r2 == 0) goto Ld3
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            android.content.res.Resources$Theme r6 = r5.getTheme()
            r7 = 2130903052(0x7f03000c, float:1.7412911E38)
            r6.resolveAttribute(r7, r2, r3)
            int r7 = r2.resourceId
            if (r7 == 0) goto L86
            android.content.res.Resources r7 = r5.getResources()
            android.content.res.Resources$Theme r7 = r7.newTheme()
            r7.setTo(r6)
            int r6 = r2.resourceId
            r7.applyStyle(r6, r3)
            h.f r6 = new h.f
            r6.<init>(r5, r4)
            android.content.res.Resources$Theme r5 = r6.getTheme()
            r5.setTo(r7)
            r5 = r6
        L86:
            androidx.appcompat.widget.ActionBarContextView r6 = new androidx.appcompat.widget.ActionBarContextView
            r6.<init>(r5, r9)
            r8.G = r6
            android.widget.PopupWindow r6 = new android.widget.PopupWindow
            r7 = 2130903067(0x7f03001b, float:1.7412942E38)
            r6.<init>(r5, r9, r7)
            r8.H = r6
            r7 = 2
            i8.l.E(r6, r7)
            android.widget.PopupWindow r6 = r8.H
            androidx.appcompat.widget.ActionBarContextView r7 = r8.G
            r6.setContentView(r7)
            android.widget.PopupWindow r6 = r8.H
            r7 = -1
            r6.setWidth(r7)
            android.content.res.Resources$Theme r6 = r5.getTheme()
            r7 = 2130903046(0x7f030006, float:1.7412899E38)
            r6.resolveAttribute(r7, r2, r3)
            int r2 = r2.data
            android.content.res.Resources r5 = r5.getResources()
            android.util.DisplayMetrics r5 = r5.getDisplayMetrics()
            int r2 = android.util.TypedValue.complexToDimensionPixelSize(r2, r5)
            androidx.appcompat.widget.ActionBarContextView r5 = r8.G
            r5.setContentHeight(r2)
            android.widget.PopupWindow r2 = r8.H
            r5 = -2
            r2.setHeight(r5)
            d.s r2 = new d.s
            r2.<init>(r8, r3)
            r8.I = r2
            goto L100
        Ld3:
            android.view.ViewGroup r2 = r8.L
            r6 = 2131296321(0x7f090041, float:1.8210555E38)
            android.view.View r2 = r2.findViewById(r6)
            androidx.appcompat.widget.ViewStubCompat r2 = (androidx.appcompat.widget.ViewStubCompat) r2
            if (r2 == 0) goto L100
            r8.z()
            d.b r6 = r8.z
            if (r6 == 0) goto Lec
            android.content.Context r6 = r6.e()
            goto Led
        Lec:
            r6 = r9
        Led:
            if (r6 != 0) goto Lf0
            goto Lf1
        Lf0:
            r5 = r6
        Lf1:
            android.view.LayoutInflater r5 = android.view.LayoutInflater.from(r5)
            r2.setLayoutInflater(r5)
            android.view.View r2 = r2.a()
            androidx.appcompat.widget.ActionBarContextView r2 = (androidx.appcompat.widget.ActionBarContextView) r2
            r8.G = r2
        L100:
            androidx.appcompat.widget.ActionBarContextView r2 = r8.G
            if (r2 == 0) goto L1a8
            r2.i1 r2 = r8.J
            if (r2 == 0) goto L10b
            r2.b()
        L10b:
            androidx.appcompat.widget.ActionBarContextView r2 = r8.G
            r2.e()
            h.g r2 = new h.g
            androidx.appcompat.widget.ActionBarContextView r5 = r8.G
            android.content.Context r5 = r5.getContext()
            androidx.appcompat.widget.ActionBarContextView r6 = r8.G
            r2.<init>()
            r2.f4727u = r5
            r2.f4728v = r6
            r2.f4729w = r0
            i.o r5 = new i.o
            android.content.Context r6 = r6.getContext()
            r5.<init>(r6)
            r5.f5088l = r3
            r2.z = r5
            r5.f5081e = r2
            h.b r0 = r0.f3774a
            boolean r0 = r0.d(r2, r5)
            if (r0 == 0) goto L1a6
            r2.h()
            androidx.appcompat.widget.ActionBarContextView r9 = r8.G
            r9.c(r2)
            r8.F = r2
            boolean r9 = r8.K
            if (r9 == 0) goto L156
            android.view.ViewGroup r9 = r8.L
            if (r9 == 0) goto L156
            java.util.WeakHashMap r0 = r2.y0.f7923a
            boolean r9 = r2.k0.c(r9)
            if (r9 == 0) goto L156
            r9 = 1
            goto L157
        L156:
            r9 = 0
        L157:
            r0 = 1065353216(0x3f800000, float:1.0)
            if (r9 == 0) goto L175
            androidx.appcompat.widget.ActionBarContextView r9 = r8.G
            r2 = 0
            r9.setAlpha(r2)
            androidx.appcompat.widget.ActionBarContextView r9 = r8.G
            r2.i1 r9 = r2.y0.a(r9)
            r9.a(r0)
            r8.J = r9
            d.u r0 = new d.u
            r0.<init>(r3, r8)
            r9.d(r0)
            goto L196
        L175:
            androidx.appcompat.widget.ActionBarContextView r9 = r8.G
            r9.setAlpha(r0)
            androidx.appcompat.widget.ActionBarContextView r9 = r8.G
            r9.setVisibility(r4)
            androidx.appcompat.widget.ActionBarContextView r9 = r8.G
            android.view.ViewParent r9 = r9.getParent()
            boolean r9 = r9 instanceof android.view.View
            if (r9 == 0) goto L196
            androidx.appcompat.widget.ActionBarContextView r9 = r8.G
            android.view.ViewParent r9 = r9.getParent()
            android.view.View r9 = (android.view.View) r9
            java.util.WeakHashMap r0 = r2.y0.f7923a
            r2.l0.c(r9)
        L196:
            android.widget.PopupWindow r9 = r8.H
            if (r9 == 0) goto L1a8
            android.view.Window r9 = r8.f3631w
            android.view.View r9 = r9.getDecorView()
            d.s r0 = r8.I
            r9.post(r0)
            goto L1a8
        L1a6:
            r8.F = r9
        L1a8:
            h.c r9 = r8.F
            if (r9 == 0) goto L1b1
            if (r1 == 0) goto L1b1
            r1.onSupportActionModeStarted(r9)
        L1b1:
            h.c r9 = r8.F
            r8.F = r9
        L1b5:
            h.c r9 = r8.F
            return r9
        L1b8:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "ActionMode callback can not be null."
            r9.<init>(r0)
            throw r9
    }

    @Override // i.m
    public final boolean m(i.o r8, android.view.MenuItem r9) {
            r7 = this;
            android.view.Window r0 = r7.f3631w
            android.view.Window$Callback r0 = r0.getCallback()
            r1 = 0
            if (r0 == 0) goto L31
            boolean r2 = r7.f3614b0
            if (r2 != 0) goto L31
            i.o r8 = r8.k()
            d.b0[] r2 = r7.W
            if (r2 == 0) goto L17
            int r3 = r2.length
            goto L18
        L17:
            r3 = 0
        L18:
            r4 = 0
        L19:
            if (r4 >= r3) goto L27
            r5 = r2[r4]
            if (r5 == 0) goto L24
            i.o r6 = r5.f3600h
            if (r6 != r8) goto L24
            goto L28
        L24:
            int r4 = r4 + 1
            goto L19
        L27:
            r5 = 0
        L28:
            if (r5 == 0) goto L31
            int r8 = r5.f3593a
            boolean r8 = r0.onMenuItemSelected(r8, r9)
            return r8
        L31:
            return r1
    }

    public final boolean n(boolean r17) {
            r16 = this;
            r1 = r16
            boolean r0 = r1.f3614b0
            r2 = 0
            if (r0 == 0) goto L8
            return r2
        L8:
            int r0 = r1.f3616d0
            r3 = -100
            if (r0 == r3) goto Lf
            r3 = r0
        Lf:
            android.content.Context r4 = r1.f3630v
            int r5 = r1.B(r4, r3)
            r6 = 0
            android.content.res.Configuration r7 = s(r4, r5, r6, r2)
            boolean r0 = r1.f3619g0
            r8 = 24
            r9 = 1
            java.lang.Object r10 = r1.f3629u
            if (r0 != 0) goto L64
            boolean r0 = r10 instanceof android.app.Activity
            if (r0 == 0) goto L64
            android.content.pm.PackageManager r0 = r4.getPackageManager()
            if (r0 != 0) goto L2f
            r11 = 0
            goto L69
        L2f:
            int r11 = android.os.Build.VERSION.SDK_INT     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L55
            r12 = 29
            if (r11 < r12) goto L38
            r11 = 269221888(0x100c0000, float:2.7610132E-29)
            goto L3e
        L38:
            if (r11 < r8) goto L3d
            r11 = 786432(0xc0000, float:1.102026E-39)
            goto L3e
        L3d:
            r11 = 0
        L3e:
            android.content.ComponentName r12 = new android.content.ComponentName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L55
            java.lang.Class r13 = r10.getClass()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L55
            r12.<init>(r4, r13)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L55
            android.content.pm.ActivityInfo r0 = r0.getActivityInfo(r12, r11)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L55
            if (r0 == 0) goto L57
            int r0 = r0.configChanges     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L55
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L57
            r0 = 1
            goto L58
        L55:
            r0 = move-exception
            goto L5b
        L57:
            r0 = 0
        L58:
            r1.f3618f0 = r0     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L55
            goto L64
        L5b:
            java.lang.String r11 = "AppCompatDelegate"
            java.lang.String r12 = "Exception while getting ActivityInfo"
            android.util.Log.d(r11, r12, r0)
            r1.f3618f0 = r2
        L64:
            r1.f3619g0 = r9
            boolean r0 = r1.f3618f0
            r11 = r0
        L69:
            android.content.res.Configuration r0 = r1.f3615c0
            if (r0 != 0) goto L75
            android.content.res.Resources r0 = r4.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
        L75:
            int r0 = r0.uiMode
            r0 = r0 & 48
            int r7 = r7.uiMode
            r7 = r7 & 48
            r12 = 28
            if (r0 == r7) goto Lbc
            if (r17 == 0) goto Lbc
            if (r11 != 0) goto Lbc
            boolean r13 = r1.Z
            if (r13 == 0) goto Lbc
            boolean r13 = d.c0.f3611s0
            if (r13 != 0) goto L91
            boolean r13 = r1.f3613a0
            if (r13 == 0) goto Lbc
        L91:
            boolean r13 = r10 instanceof android.app.Activity
            if (r13 == 0) goto Lbc
            r13 = r10
            android.app.Activity r13 = (android.app.Activity) r13
            boolean r14 = r13.isChild()
            if (r14 != 0) goto Lbc
            int r2 = h2.g.f4794b
            int r2 = android.os.Build.VERSION.SDK_INT
            if (r2 < r12) goto La8
            r13.recreate()
            goto Lbb
        La8:
            android.os.Handler r2 = new android.os.Handler
            android.os.Looper r14 = r13.getMainLooper()
            r2.<init>(r14)
            androidx.activity.b r14 = new androidx.activity.b
            r15 = 9
            r14.<init>(r15, r13)
            r2.post(r14)
        Lbb:
            r2 = 1
        Lbc:
            if (r2 != 0) goto L1ea
            if (r0 == r7) goto L1ea
            android.content.res.Resources r2 = r4.getResources()
            android.content.res.Configuration r13 = new android.content.res.Configuration
            android.content.res.Configuration r0 = r2.getConfiguration()
            r13.<init>(r0)
            android.content.res.Configuration r0 = r2.getConfiguration()
            int r0 = r0.uiMode
            r0 = r0 & (-49)
            r0 = r0 | r7
            r13.uiMode = r0
            r2.updateConfiguration(r13, r6)
            int r0 = android.os.Build.VERSION.SDK_INT
            r7 = 26
            r14 = 23
            if (r0 >= r7) goto L1a9
            if (r0 < r12) goto Le7
            goto L1a9
        Le7:
            java.lang.String r7 = "mDrawableCache"
            java.lang.Class<android.content.res.Resources> r12 = android.content.res.Resources.class
            java.lang.String r15 = "ResourcesFlusher"
            if (r0 < r8) goto L14f
            boolean r0 = q4.a.f7442j
            if (r0 != 0) goto L107
            java.lang.String r0 = "mResourcesImpl"
            java.lang.reflect.Field r0 = r12.getDeclaredField(r0)     // Catch: java.lang.NoSuchFieldException -> Lff
            q4.a.f7441i = r0     // Catch: java.lang.NoSuchFieldException -> Lff
            r0.setAccessible(r9)     // Catch: java.lang.NoSuchFieldException -> Lff
            goto L105
        Lff:
            r0 = move-exception
            java.lang.String r8 = "Could not retrieve Resources#mResourcesImpl field"
            android.util.Log.e(r15, r8, r0)
        L105:
            q4.a.f7442j = r9
        L107:
            java.lang.reflect.Field r0 = q4.a.f7441i
            if (r0 != 0) goto L10d
            goto L1a9
        L10d:
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.IllegalAccessException -> L113
            r2 = r0
            goto L11b
        L113:
            r0 = move-exception
            r2 = r0
            java.lang.String r0 = "Could not retrieve value from Resources#mResourcesImpl"
            android.util.Log.e(r15, r0, r2)
            r2 = r6
        L11b:
            if (r2 != 0) goto L11f
            goto L1a9
        L11f:
            boolean r0 = q4.a.f7436d
            if (r0 != 0) goto L139
            java.lang.Class r0 = r2.getClass()     // Catch: java.lang.NoSuchFieldException -> L131
            java.lang.reflect.Field r0 = r0.getDeclaredField(r7)     // Catch: java.lang.NoSuchFieldException -> L131
            q4.a.f7435c = r0     // Catch: java.lang.NoSuchFieldException -> L131
            r0.setAccessible(r9)     // Catch: java.lang.NoSuchFieldException -> L131
            goto L137
        L131:
            r0 = move-exception
            java.lang.String r7 = "Could not retrieve ResourcesImpl#mDrawableCache field"
            android.util.Log.e(r15, r7, r0)
        L137:
            q4.a.f7436d = r9
        L139:
            java.lang.reflect.Field r0 = q4.a.f7435c
            if (r0 == 0) goto L149
            java.lang.Object r6 = r0.get(r2)     // Catch: java.lang.IllegalAccessException -> L142
            goto L149
        L142:
            r0 = move-exception
            r2 = r0
            java.lang.String r0 = "Could not retrieve value from ResourcesImpl#mDrawableCache"
            android.util.Log.e(r15, r0, r2)
        L149:
            if (r6 == 0) goto L1a9
            q4.a.P(r6)
            goto L1a9
        L14f:
            java.lang.String r8 = "Could not retrieve value from Resources#mDrawableCache"
            java.lang.String r6 = "Could not retrieve Resources#mDrawableCache field"
            if (r0 < r14) goto L17f
            boolean r0 = q4.a.f7436d
            if (r0 != 0) goto L169
            java.lang.reflect.Field r0 = r12.getDeclaredField(r7)     // Catch: java.lang.NoSuchFieldException -> L163
            q4.a.f7435c = r0     // Catch: java.lang.NoSuchFieldException -> L163
            r0.setAccessible(r9)     // Catch: java.lang.NoSuchFieldException -> L163
            goto L167
        L163:
            r0 = move-exception
            android.util.Log.e(r15, r6, r0)
        L167:
            q4.a.f7436d = r9
        L169:
            java.lang.reflect.Field r0 = q4.a.f7435c
            if (r0 == 0) goto L177
            java.lang.Object r6 = r0.get(r2)     // Catch: java.lang.IllegalAccessException -> L172
            goto L178
        L172:
            r0 = move-exception
            r2 = r0
            android.util.Log.e(r15, r8, r2)
        L177:
            r6 = 0
        L178:
            if (r6 != 0) goto L17b
            goto L1a9
        L17b:
            q4.a.P(r6)
            goto L1a9
        L17f:
            boolean r0 = q4.a.f7436d
            if (r0 != 0) goto L193
            java.lang.reflect.Field r0 = r12.getDeclaredField(r7)     // Catch: java.lang.NoSuchFieldException -> L18d
            q4.a.f7435c = r0     // Catch: java.lang.NoSuchFieldException -> L18d
            r0.setAccessible(r9)     // Catch: java.lang.NoSuchFieldException -> L18d
            goto L191
        L18d:
            r0 = move-exception
            android.util.Log.e(r15, r6, r0)
        L191:
            q4.a.f7436d = r9
        L193:
            java.lang.reflect.Field r0 = q4.a.f7435c
            if (r0 == 0) goto L1a9
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.IllegalAccessException -> L19f
            java.util.Map r0 = (java.util.Map) r0     // Catch: java.lang.IllegalAccessException -> L19f
            r6 = r0
            goto L1a4
        L19f:
            r0 = move-exception
            android.util.Log.e(r15, r8, r0)
            r6 = 0
        L1a4:
            if (r6 == 0) goto L1a9
            r6.clear()
        L1a9:
            int r0 = r1.f3617e0
            if (r0 == 0) goto L1bd
            r4.setTheme(r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r14) goto L1bd
            android.content.res.Resources$Theme r0 = r4.getTheme()
            int r2 = r1.f3617e0
            r0.applyStyle(r2, r9)
        L1bd:
            if (r11 == 0) goto L1eb
            boolean r0 = r10 instanceof android.app.Activity
            if (r0 == 0) goto L1eb
            r0 = r10
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r2 = r0 instanceof androidx.lifecycle.v
            if (r2 == 0) goto L1e1
            r2 = r0
            androidx.lifecycle.v r2 = (androidx.lifecycle.v) r2
            androidx.lifecycle.p r2 = r2.getLifecycle()
            androidx.lifecycle.x r2 = (androidx.lifecycle.x) r2
            androidx.lifecycle.o r2 = r2.f1608c
            androidx.lifecycle.o r6 = androidx.lifecycle.o.f1575u
            int r2 = r2.compareTo(r6)
            if (r2 < 0) goto L1eb
        L1dd:
            r0.onConfigurationChanged(r13)
            goto L1eb
        L1e1:
            boolean r2 = r1.f3613a0
            if (r2 == 0) goto L1eb
            boolean r2 = r1.f3614b0
            if (r2 != 0) goto L1eb
            goto L1dd
        L1ea:
            r9 = r2
        L1eb:
            if (r9 == 0) goto L1f6
            boolean r0 = r10 instanceof d.p
            if (r0 == 0) goto L1f6
            d.p r10 = (d.p) r10
            r10.onNightModeChanged(r5)
        L1f6:
            if (r3 != 0) goto L200
            d.z r0 = r1.x(r4)
            r0.g()
            goto L207
        L200:
            d.x r0 = r1.f3620h0
            if (r0 == 0) goto L207
            r0.a()
        L207:
            r0 = 3
            if (r3 != r0) goto L21b
            d.x r0 = r1.f3621i0
            if (r0 != 0) goto L215
            d.x r0 = new d.x
            r0.<init>(r1, r4)
            r1.f3621i0 = r0
        L215:
            d.x r0 = r1.f3621i0
            r0.g()
            goto L222
        L21b:
            d.x r0 = r1.f3621i0
            if (r0 == 0) goto L222
            r0.a()
        L222:
            return r9
    }

    public final void o(android.view.Window r7) {
            r6 = this;
            android.view.Window r0 = r6.f3631w
            java.lang.String r1 = "AppCompat has already installed itself into the Window"
            if (r0 != 0) goto L51
            android.view.Window$Callback r0 = r7.getCallback()
            boolean r2 = r0 instanceof d.w
            if (r2 != 0) goto L4b
            d.w r1 = new d.w
            r1.<init>(r6, r0)
            r6.f3632x = r1
            r7.setCallback(r1)
            int[] r0 = d.c0.f3610r0
            android.content.Context r1 = r6.f3630v
            r2 = 0
            android.content.res.TypedArray r0 = r1.obtainStyledAttributes(r2, r0)
            r3 = 0
            boolean r4 = r0.hasValue(r3)
            if (r4 == 0) goto L40
            int r3 = r0.getResourceId(r3, r3)
            if (r3 == 0) goto L40
            j.x r2 = j.x.a()
            monitor-enter(r2)
            j.u2 r4 = r2.f5562a     // Catch: java.lang.Throwable -> L3d
            r5 = 1
            android.graphics.drawable.Drawable r1 = r4.g(r1, r3, r5)     // Catch: java.lang.Throwable -> L3d
            monitor-exit(r2)
            r2 = r1
            goto L40
        L3d:
            r7 = move-exception
            monitor-exit(r2)
            throw r7
        L40:
            if (r2 == 0) goto L45
            r7.setBackgroundDrawable(r2)
        L45:
            r0.recycle()
            r6.f3631w = r7
            return
        L4b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r1)
            throw r7
        L51:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r1)
            throw r7
    }

    @Override // android.view.LayoutInflater.Factory2
    public final android.view.View onCreateView(android.view.View r9, java.lang.String r10, android.content.Context r11, android.util.AttributeSet r12) {
            r8 = this;
            d.f0 r9 = r8.f3628p0
            r0 = 0
            if (r9 != 0) goto L55
            int[] r9 = c.a.f2362j
            android.content.Context r1 = r8.f3630v
            android.content.res.TypedArray r9 = r1.obtainStyledAttributes(r9)
            r2 = 116(0x74, float:1.63E-43)
            java.lang.String r9 = r9.getString(r2)
            if (r9 != 0) goto L1d
            d.f0 r9 = new d.f0
            r9.<init>()
        L1a:
            r8.f3628p0 = r9
            goto L55
        L1d:
            java.lang.ClassLoader r1 = r1.getClassLoader()     // Catch: java.lang.Throwable -> L36
            java.lang.Class r1 = r1.loadClass(r9)     // Catch: java.lang.Throwable -> L36
            java.lang.Class[] r2 = new java.lang.Class[r0]     // Catch: java.lang.Throwable -> L36
            java.lang.reflect.Constructor r1 = r1.getDeclaredConstructor(r2)     // Catch: java.lang.Throwable -> L36
            java.lang.Object[] r2 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L36
            java.lang.Object r1 = r1.newInstance(r2)     // Catch: java.lang.Throwable -> L36
            d.f0 r1 = (d.f0) r1     // Catch: java.lang.Throwable -> L36
            r8.f3628p0 = r1     // Catch: java.lang.Throwable -> L36
            goto L55
        L36:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to instantiate custom view inflater "
            r2.<init>(r3)
            r2.append(r9)
            java.lang.String r9 = ". Falling back to default."
            r2.append(r9)
            java.lang.String r9 = r2.toString()
            java.lang.String r2 = "AppCompatDelegate"
            android.util.Log.i(r2, r9, r1)
            d.f0 r9 = new d.f0
            r9.<init>()
            goto L1a
        L55:
            d.f0 r9 = r8.f3628p0
            int r1 = j.e4.f5348a
            r9.getClass()
            int[] r1 = c.a.z
            android.content.res.TypedArray r1 = r11.obtainStyledAttributes(r12, r1, r0, r0)
            r2 = 4
            int r3 = r1.getResourceId(r2, r0)
            if (r3 == 0) goto L70
            java.lang.String r4 = "AppCompatViewInflater"
            java.lang.String r5 = "app:theme is now deprecated. Please move to using android:theme instead."
            android.util.Log.i(r4, r5)
        L70:
            r1.recycle()
            if (r3 == 0) goto L86
            boolean r1 = r11 instanceof h.f
            if (r1 == 0) goto L80
            r1 = r11
            h.f r1 = (h.f) r1
            int r1 = r1.f4722a
            if (r1 == r3) goto L86
        L80:
            h.f r1 = new h.f
            r1.<init>(r11, r3)
            goto L87
        L86:
            r1 = r11
        L87:
            r10.getClass()
            int r3 = r10.hashCode()
            r4 = 3
            r5 = 1
            r6 = -1
            switch(r3) {
                case -1946472170: goto L132;
                case -1455429095: goto L126;
                case -1346021293: goto L11a;
                case -938935918: goto L10e;
                case -937446323: goto L105;
                case -658531749: goto Lfa;
                case -339785223: goto Lef;
                case 776382189: goto Le4;
                case 799298502: goto Ld8;
                case 1125864064: goto Lcb;
                case 1413872058: goto Lbe;
                case 1601505219: goto Lb1;
                case 1666676343: goto La4;
                case 2001146706: goto L97;
                default: goto L94;
            }
        L94:
            r2 = -1
            goto L13d
        L97:
            java.lang.String r2 = "Button"
            boolean r2 = r10.equals(r2)
            if (r2 != 0) goto La0
            goto L94
        La0:
            r2 = 13
            goto L13d
        La4:
            java.lang.String r2 = "EditText"
            boolean r2 = r10.equals(r2)
            if (r2 != 0) goto Lad
            goto L94
        Lad:
            r2 = 12
            goto L13d
        Lb1:
            java.lang.String r2 = "CheckBox"
            boolean r2 = r10.equals(r2)
            if (r2 != 0) goto Lba
            goto L94
        Lba:
            r2 = 11
            goto L13d
        Lbe:
            java.lang.String r2 = "AutoCompleteTextView"
            boolean r2 = r10.equals(r2)
            if (r2 != 0) goto Lc7
            goto L94
        Lc7:
            r2 = 10
            goto L13d
        Lcb:
            java.lang.String r2 = "ImageView"
            boolean r2 = r10.equals(r2)
            if (r2 != 0) goto Ld4
            goto L94
        Ld4:
            r2 = 9
            goto L13d
        Ld8:
            java.lang.String r2 = "ToggleButton"
            boolean r2 = r10.equals(r2)
            if (r2 != 0) goto Le1
            goto L94
        Le1:
            r2 = 8
            goto L13d
        Le4:
            java.lang.String r2 = "RadioButton"
            boolean r2 = r10.equals(r2)
            if (r2 != 0) goto Led
            goto L94
        Led:
            r2 = 7
            goto L13d
        Lef:
            java.lang.String r2 = "Spinner"
            boolean r2 = r10.equals(r2)
            if (r2 != 0) goto Lf8
            goto L94
        Lf8:
            r2 = 6
            goto L13d
        Lfa:
            java.lang.String r2 = "SeekBar"
            boolean r2 = r10.equals(r2)
            if (r2 != 0) goto L103
            goto L94
        L103:
            r2 = 5
            goto L13d
        L105:
            java.lang.String r3 = "ImageButton"
            boolean r3 = r10.equals(r3)
            if (r3 != 0) goto L13d
            goto L94
        L10e:
            java.lang.String r2 = "TextView"
            boolean r2 = r10.equals(r2)
            if (r2 != 0) goto L118
            goto L94
        L118:
            r2 = 3
            goto L13d
        L11a:
            java.lang.String r2 = "MultiAutoCompleteTextView"
            boolean r2 = r10.equals(r2)
            if (r2 != 0) goto L124
            goto L94
        L124:
            r2 = 2
            goto L13d
        L126:
            java.lang.String r2 = "CheckedTextView"
            boolean r2 = r10.equals(r2)
            if (r2 != 0) goto L130
            goto L94
        L130:
            r2 = 1
            goto L13d
        L132:
            java.lang.String r2 = "RatingBar"
            boolean r2 = r10.equals(r2)
            if (r2 != 0) goto L13c
            goto L94
        L13c:
            r2 = 0
        L13d:
            r3 = 0
            switch(r2) {
                case 0: goto L192;
                case 1: goto L18c;
                case 2: goto L186;
                case 3: goto L181;
                case 4: goto L178;
                case 5: goto L172;
                case 6: goto L16c;
                case 7: goto L167;
                case 8: goto L161;
                case 9: goto L15b;
                case 10: goto L156;
                case 11: goto L151;
                case 12: goto L14b;
                case 13: goto L143;
                default: goto L141;
            }
        L141:
            r2 = r3
            goto L197
        L143:
            j.s r2 = r9.b(r1, r12)
        L147:
            r9.g(r2, r10)
            goto L197
        L14b:
            j.y r2 = new j.y
            r2.<init>(r1, r12)
            goto L197
        L151:
            j.t r2 = r9.c(r1, r12)
            goto L147
        L156:
            j.q r2 = r9.a(r1, r12)
            goto L147
        L15b:
            j.c0 r2 = new j.c0
            r2.<init>(r1, r12, r0)
            goto L197
        L161:
            j.n1 r2 = new j.n1
            r2.<init>(r1, r12)
            goto L197
        L167:
            j.h0 r2 = r9.d(r1, r12)
            goto L147
        L16c:
            j.v0 r2 = new j.v0
            r2.<init>(r1, r12)
            goto L197
        L172:
            j.k0 r2 = new j.k0
            r2.<init>(r1, r12)
            goto L197
        L178:
            j.a0 r2 = new j.a0
            r7 = 2130903605(0x7f030235, float:1.7414033E38)
            r2.<init>(r1, r12, r7)
            goto L197
        L181:
            j.f1 r2 = r9.e(r1, r12)
            goto L147
        L186:
            j.d0 r2 = new j.d0
            r2.<init>(r1, r12)
            goto L197
        L18c:
            j.u r2 = new j.u
            r2.<init>(r1, r12)
            goto L197
        L192:
            j.i0 r2 = new j.i0
            r2.<init>(r1, r12)
        L197:
            if (r2 != 0) goto L1e8
            if (r11 == r1) goto L1e8
            java.lang.Object[] r11 = r9.f3657a
            java.lang.String r2 = "view"
            boolean r2 = r10.equals(r2)
            if (r2 == 0) goto L1ab
            java.lang.String r10 = "class"
            java.lang.String r10 = r12.getAttributeValue(r3, r10)
        L1ab:
            r11[r0] = r1     // Catch: java.lang.Throwable -> L1cd java.lang.Exception -> L1e3
            r11[r5] = r12     // Catch: java.lang.Throwable -> L1cd java.lang.Exception -> L1e3
            r2 = 46
            int r2 = r10.indexOf(r2)     // Catch: java.lang.Throwable -> L1cd java.lang.Exception -> L1e3
            if (r6 != r2) goto L1d4
            r2 = 0
        L1b8:
            java.lang.String[] r6 = d.f0.f3655g     // Catch: java.lang.Throwable -> L1cd java.lang.Exception -> L1e3
            if (r2 >= r4) goto L1cf
            r6 = r6[r2]     // Catch: java.lang.Throwable -> L1cd java.lang.Exception -> L1e3
            android.view.View r6 = r9.f(r1, r10, r6)     // Catch: java.lang.Throwable -> L1cd java.lang.Exception -> L1e3
            if (r6 == 0) goto L1ca
            r11[r0] = r3
            r11[r5] = r3
            r3 = r6
            goto L1e7
        L1ca:
            int r2 = r2 + 1
            goto L1b8
        L1cd:
            r9 = move-exception
            goto L1de
        L1cf:
            r11[r0] = r3
            r11[r5] = r3
            goto L1e7
        L1d4:
            android.view.View r9 = r9.f(r1, r10, r3)     // Catch: java.lang.Throwable -> L1cd java.lang.Exception -> L1e3
            r11[r0] = r3
            r11[r5] = r3
            r3 = r9
            goto L1e7
        L1de:
            r11[r0] = r3
            r11[r5] = r3
            throw r9
        L1e3:
            r11[r0] = r3
            r11[r5] = r3
        L1e7:
            r2 = r3
        L1e8:
            if (r2 == 0) goto L277
            android.content.Context r9 = r2.getContext()
            boolean r10 = r9 instanceof android.content.ContextWrapper
            if (r10 == 0) goto L212
            java.util.WeakHashMap r10 = r2.y0.f7923a
            boolean r10 = r2.g0.a(r2)
            if (r10 != 0) goto L1fb
            goto L212
        L1fb:
            int[] r10 = d.f0.f3651c
            android.content.res.TypedArray r9 = r9.obtainStyledAttributes(r12, r10)
            java.lang.String r10 = r9.getString(r0)
            if (r10 == 0) goto L20f
            d.e0 r11 = new d.e0
            r11.<init>(r2, r10)
            r2.setOnClickListener(r11)
        L20f:
            r9.recycle()
        L212:
            int r9 = android.os.Build.VERSION.SDK_INT
            r10 = 28
            if (r9 <= r10) goto L219
            goto L277
        L219:
            int[] r9 = d.f0.f3652d
            android.content.res.TypedArray r9 = r1.obtainStyledAttributes(r12, r9)
            boolean r10 = r9.hasValue(r0)
            if (r10 == 0) goto L23a
            boolean r10 = r9.getBoolean(r0, r0)
            java.util.WeakHashMap r11 = r2.y0.f7923a
            r2.d0 r11 = new r2.d0
            r3 = 2131296863(0x7f09025f, float:1.8211655E38)
            r11.<init>(r3, r4)
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            r11.b(r2, r10)
        L23a:
            r9.recycle()
            int[] r9 = d.f0.f3653e
            android.content.res.TypedArray r9 = r1.obtainStyledAttributes(r12, r9)
            boolean r10 = r9.hasValue(r0)
            if (r10 == 0) goto L250
            java.lang.String r10 = r9.getString(r0)
            r2.y0.q(r2, r10)
        L250:
            r9.recycle()
            int[] r9 = d.f0.f3654f
            android.content.res.TypedArray r9 = r1.obtainStyledAttributes(r12, r9)
            boolean r10 = r9.hasValue(r0)
            if (r10 == 0) goto L274
            boolean r10 = r9.getBoolean(r0, r0)
            java.util.WeakHashMap r11 = r2.y0.f7923a
            r2.d0 r11 = new r2.d0
            r12 = 2131296868(0x7f090264, float:1.8211665E38)
            r11.<init>(r12, r0)
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            r11.b(r2, r10)
        L274:
            r9.recycle()
        L277:
            return r2
    }

    @Override // android.view.LayoutInflater.Factory
    public final android.view.View onCreateView(java.lang.String r2, android.content.Context r3, android.util.AttributeSet r4) {
            r1 = this;
            r0 = 0
            android.view.View r2 = r1.onCreateView(r0, r2, r3, r4)
            return r2
    }

    public final void p(int r4, d.b0 r5, i.o r6) {
            r3 = this;
            if (r6 != 0) goto L11
            if (r5 != 0) goto Ld
            if (r4 < 0) goto Ld
            d.b0[] r0 = r3.W
            int r1 = r0.length
            if (r4 >= r1) goto Ld
            r5 = r0[r4]
        Ld:
            if (r5 == 0) goto L11
            i.o r6 = r5.f3600h
        L11:
            if (r5 == 0) goto L18
            boolean r5 = r5.f3605m
            if (r5 != 0) goto L18
            return
        L18:
            boolean r5 = r3.f3614b0
            if (r5 != 0) goto L35
            d.w r5 = r3.f3632x
            android.view.Window r0 = r3.f3631w
            android.view.Window$Callback r0 = r0.getCallback()
            r5.getClass()
            r1 = 1
            r2 = 0
            r5.f3780w = r1     // Catch: java.lang.Throwable -> L31
            r0.onPanelClosed(r4, r6)     // Catch: java.lang.Throwable -> L31
            r5.f3780w = r2
            goto L35
        L31:
            r4 = move-exception
            r5.f3780w = r2
            throw r4
        L35:
            return
    }

    public final void q(i.o r3) {
            r2 = this;
            boolean r0 = r2.V
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r2.V = r0
            j.p1 r0 = r2.C
            androidx.appcompat.widget.ActionBarOverlayLayout r0 = (androidx.appcompat.widget.ActionBarOverlayLayout) r0
            r0.k()
            j.q1 r0 = r0.f638w
            j.z3 r0 = (j.z3) r0
            androidx.appcompat.widget.Toolbar r0 = r0.f5594a
            androidx.appcompat.widget.ActionMenuView r0 = r0.f694s
            if (r0 == 0) goto L2f
            j.m r0 = r0.L
            if (r0 == 0) goto L2f
            r0.i()
            j.h r0 = r0.L
            if (r0 == 0) goto L2f
            boolean r1 = r0.b()
            if (r1 == 0) goto L2f
            i.x r0 = r0.f5031j
            r0.dismiss()
        L2f:
            android.view.Window r0 = r2.f3631w
            android.view.Window$Callback r0 = r0.getCallback()
            if (r0 == 0) goto L40
            boolean r1 = r2.f3614b0
            if (r1 != 0) goto L40
            r1 = 108(0x6c, float:1.51E-43)
            r0.onPanelClosed(r1, r3)
        L40:
            r3 = 0
            r2.V = r3
            return
    }

    public final void r(d.b0 r4, boolean r5) {
            r3 = this;
            if (r5 == 0) goto L21
            int r0 = r4.f3593a
            if (r0 != 0) goto L21
            j.p1 r0 = r3.C
            if (r0 == 0) goto L21
            androidx.appcompat.widget.ActionBarOverlayLayout r0 = (androidx.appcompat.widget.ActionBarOverlayLayout) r0
            r0.k()
            j.q1 r0 = r0.f638w
            j.z3 r0 = (j.z3) r0
            androidx.appcompat.widget.Toolbar r0 = r0.f5594a
            boolean r0 = r0.q()
            if (r0 == 0) goto L21
            i.o r4 = r4.f3600h
            r3.q(r4)
            return
        L21:
            android.content.Context r0 = r3.f3630v
            java.lang.String r1 = "window"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            r1 = 0
            if (r0 == 0) goto L40
            boolean r2 = r4.f3605m
            if (r2 == 0) goto L40
            d.a0 r2 = r4.f3597e
            if (r2 == 0) goto L40
            r0.removeView(r2)
            if (r5 == 0) goto L40
            int r5 = r4.f3593a
            r3.p(r5, r4, r1)
        L40:
            r5 = 0
            r4.f3603k = r5
            r4.f3604l = r5
            r4.f3605m = r5
            r4.f3598f = r1
            r5 = 1
            r4.f3606n = r5
            d.b0 r5 = r3.X
            if (r5 != r4) goto L52
            r3.X = r1
        L52:
            return
    }

    public final boolean t(android.view.KeyEvent r7) {
            r6 = this;
            java.lang.Object r0 = r6.f3629u
            boolean r1 = r0 instanceof r2.l
            r2 = 1
            if (r1 != 0) goto Lb
            boolean r0 = r0 instanceof d.m
            if (r0 == 0) goto L1a
        Lb:
            android.view.Window r0 = r6.f3631w
            android.view.View r0 = r0.getDecorView()
            if (r0 == 0) goto L1a
            boolean r0 = i8.d.t(r0, r7)
            if (r0 == 0) goto L1a
            return r2
        L1a:
            int r0 = r7.getKeyCode()
            r1 = 0
            r3 = 82
            if (r0 != r3) goto L3d
            d.w r0 = r6.f3632x
            android.view.Window r4 = r6.f3631w
            android.view.Window$Callback r4 = r4.getCallback()
            r0.getClass()
            r0.f3779v = r2     // Catch: java.lang.Throwable -> L39
            boolean r4 = r4.dispatchKeyEvent(r7)     // Catch: java.lang.Throwable -> L39
            r0.f3779v = r1
            if (r4 == 0) goto L3d
            return r2
        L39:
            r7 = move-exception
            r0.f3779v = r1
            throw r7
        L3d:
            int r0 = r7.getKeyCode()
            int r4 = r7.getAction()
            r5 = 4
            if (r4 != 0) goto L6f
            if (r0 == r5) goto L60
            if (r0 == r3) goto L4d
            goto L6c
        L4d:
            int r0 = r7.getRepeatCount()
            if (r0 != 0) goto L156
            d.b0 r0 = r6.y(r1)
            boolean r1 = r0.f3605m
            if (r1 != 0) goto L156
            r6.E(r0, r7)
            goto L156
        L60:
            int r7 = r7.getFlags()
            r7 = r7 & 128(0x80, float:1.8E-43)
            if (r7 == 0) goto L69
            goto L6a
        L69:
            r2 = 0
        L6a:
            r6.Y = r2
        L6c:
            r2 = 0
            goto L156
        L6f:
            if (r0 == r5) goto L12f
            if (r0 == r3) goto L74
            goto L6c
        L74:
            h.c r0 = r6.F
            if (r0 == 0) goto L7a
            goto L156
        L7a:
            d.b0 r0 = r6.y(r1)
            j.p1 r3 = r6.C
            android.content.Context r4 = r6.f3630v
            if (r3 == 0) goto Lf2
            androidx.appcompat.widget.ActionBarOverlayLayout r3 = (androidx.appcompat.widget.ActionBarOverlayLayout) r3
            r3.k()
            j.q1 r3 = r3.f638w
            j.z3 r3 = (j.z3) r3
            androidx.appcompat.widget.Toolbar r3 = r3.f5594a
            int r5 = r3.getVisibility()
            if (r5 != 0) goto Lf2
            androidx.appcompat.widget.ActionMenuView r3 = r3.f694s
            if (r3 == 0) goto Lf2
            boolean r3 = r3.K
            if (r3 == 0) goto Lf2
            android.view.ViewConfiguration r3 = android.view.ViewConfiguration.get(r4)
            boolean r3 = r3.hasPermanentMenuKey()
            if (r3 != 0) goto Lf2
            j.p1 r3 = r6.C
            androidx.appcompat.widget.ActionBarOverlayLayout r3 = (androidx.appcompat.widget.ActionBarOverlayLayout) r3
            r3.k()
            j.q1 r3 = r3.f638w
            j.z3 r3 = (j.z3) r3
            androidx.appcompat.widget.Toolbar r3 = r3.f5594a
            boolean r3 = r3.q()
            if (r3 != 0) goto Ld6
            boolean r3 = r6.f3614b0
            if (r3 != 0) goto L156
            boolean r7 = r6.E(r0, r7)
            if (r7 == 0) goto L156
            j.p1 r7 = r6.C
            androidx.appcompat.widget.ActionBarOverlayLayout r7 = (androidx.appcompat.widget.ActionBarOverlayLayout) r7
            r7.k()
            j.q1 r7 = r7.f638w
            j.z3 r7 = (j.z3) r7
            androidx.appcompat.widget.Toolbar r7 = r7.f5594a
            boolean r7 = r7.w()
            goto L113
        Ld6:
            j.p1 r7 = r6.C
            androidx.appcompat.widget.ActionBarOverlayLayout r7 = (androidx.appcompat.widget.ActionBarOverlayLayout) r7
            r7.k()
            j.q1 r7 = r7.f638w
            j.z3 r7 = (j.z3) r7
            androidx.appcompat.widget.Toolbar r7 = r7.f5594a
            androidx.appcompat.widget.ActionMenuView r7 = r7.f694s
            if (r7 == 0) goto L156
            j.m r7 = r7.L
            if (r7 == 0) goto L156
            boolean r7 = r7.i()
            if (r7 == 0) goto L156
            goto L115
        Lf2:
            boolean r3 = r0.f3605m
            if (r3 != 0) goto L10f
            boolean r5 = r0.f3604l
            if (r5 == 0) goto Lfb
            goto L10f
        Lfb:
            boolean r3 = r0.f3603k
            if (r3 == 0) goto L156
            boolean r3 = r0.f3607o
            if (r3 == 0) goto L10b
            r0.f3603k = r1
            boolean r3 = r6.E(r0, r7)
            if (r3 == 0) goto L156
        L10b:
            r6.C(r0, r7)
            goto L115
        L10f:
            r6.r(r0, r2)
            r7 = r3
        L113:
            if (r7 == 0) goto L156
        L115:
            android.content.Context r7 = r4.getApplicationContext()
            java.lang.String r0 = "audio"
            java.lang.Object r7 = r7.getSystemService(r0)
            android.media.AudioManager r7 = (android.media.AudioManager) r7
            if (r7 == 0) goto L127
            r7.playSoundEffect(r1)
            goto L156
        L127:
            java.lang.String r7 = "AppCompatDelegate"
            java.lang.String r0 = "Couldn't get audio manager"
            android.util.Log.w(r7, r0)
            goto L156
        L12f:
            boolean r7 = r6.Y
            r6.Y = r1
            d.b0 r0 = r6.y(r1)
            boolean r3 = r0.f3605m
            if (r3 == 0) goto L141
            if (r7 != 0) goto L156
            r6.r(r0, r2)
            goto L156
        L141:
            h.c r7 = r6.F
            if (r7 == 0) goto L149
            r7.a()
            goto L156
        L149:
            r6.z()
            d.b r7 = r6.z
            if (r7 == 0) goto L6c
            boolean r7 = r7.b()
            if (r7 == 0) goto L6c
        L156:
            return r2
    }

    public final void u(int r4) {
            r3 = this;
            d.b0 r0 = r3.y(r4)
            i.o r1 = r0.f3600h
            if (r1 == 0) goto L24
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            i.o r2 = r0.f3600h
            r2.t(r1)
            int r2 = r1.size()
            if (r2 <= 0) goto L1a
            r0.f3608p = r1
        L1a:
            i.o r1 = r0.f3600h
            r1.w()
            i.o r1 = r0.f3600h
            r1.clear()
        L24:
            r1 = 1
            r0.f3607o = r1
            r0.f3606n = r1
            r0 = 108(0x6c, float:1.51E-43)
            if (r4 == r0) goto L2f
            if (r4 != 0) goto L3e
        L2f:
            j.p1 r4 = r3.C
            if (r4 == 0) goto L3e
            r4 = 0
            d.b0 r0 = r3.y(r4)
            r0.f3603k = r4
            r4 = 0
            r3.E(r0, r4)
        L3e:
            return
    }

    public final void v() {
            r13 = this;
            boolean r0 = r13.K
            if (r0 != 0) goto L28f
            int[] r0 = c.a.f2362j
            android.content.Context r1 = r13.f3630v
            android.content.res.TypedArray r2 = r1.obtainStyledAttributes(r0)
            r3 = 117(0x75, float:1.64E-43)
            boolean r4 = r2.hasValue(r3)
            if (r4 == 0) goto L284
            r4 = 126(0x7e, float:1.77E-43)
            r5 = 0
            boolean r4 = r2.getBoolean(r4, r5)
            r6 = 108(0x6c, float:1.51E-43)
            r7 = 1
            if (r4 == 0) goto L24
            r13.g(r7)
            goto L2d
        L24:
            boolean r3 = r2.getBoolean(r3, r5)
            if (r3 == 0) goto L2d
            r13.g(r6)
        L2d:
            r3 = 118(0x76, float:1.65E-43)
            boolean r3 = r2.getBoolean(r3, r5)
            r4 = 109(0x6d, float:1.53E-43)
            if (r3 == 0) goto L3a
            r13.g(r4)
        L3a:
            r3 = 119(0x77, float:1.67E-43)
            boolean r3 = r2.getBoolean(r3, r5)
            if (r3 == 0) goto L47
            r3 = 10
            r13.g(r3)
        L47:
            boolean r3 = r2.getBoolean(r5, r5)
            r13.T = r3
            r2.recycle()
            r13.w()
            android.view.Window r2 = r13.f3631w
            r2.getDecorView()
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r1)
            boolean r3 = r13.U
            r8 = 2
            r9 = 0
            if (r3 != 0) goto Ldb
            boolean r3 = r13.T
            if (r3 == 0) goto L75
            r3 = 2131492876(0x7f0c000c, float:1.8609216E38)
            android.view.View r2 = r2.inflate(r3, r9)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r13.R = r5
            r13.Q = r5
            goto Led
        L75:
            boolean r2 = r13.Q
            if (r2 == 0) goto Ld9
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            android.content.res.Resources$Theme r3 = r1.getTheme()
            r10 = 2130903052(0x7f03000c, float:1.7412911E38)
            r3.resolveAttribute(r10, r2, r7)
            int r3 = r2.resourceId
            if (r3 == 0) goto L94
            h.f r3 = new h.f
            int r2 = r2.resourceId
            r3.<init>(r1, r2)
            goto L95
        L94:
            r3 = r1
        L95:
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r3)
            r3 = 2131492887(0x7f0c0017, float:1.8609239E38)
            android.view.View r2 = r2.inflate(r3, r9)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r3 = 2131296443(0x7f0900bb, float:1.8210803E38)
            android.view.View r3 = r2.findViewById(r3)
            j.p1 r3 = (j.p1) r3
            r13.C = r3
            android.view.Window r10 = r13.f3631w
            android.view.Window$Callback r10 = r10.getCallback()
            r3.setWindowCallback(r10)
            boolean r3 = r13.R
            if (r3 == 0) goto Lc1
            j.p1 r3 = r13.C
            androidx.appcompat.widget.ActionBarOverlayLayout r3 = (androidx.appcompat.widget.ActionBarOverlayLayout) r3
            r3.j(r4)
        Lc1:
            boolean r3 = r13.O
            if (r3 == 0) goto Lcc
            j.p1 r3 = r13.C
            androidx.appcompat.widget.ActionBarOverlayLayout r3 = (androidx.appcompat.widget.ActionBarOverlayLayout) r3
            r3.j(r8)
        Lcc:
            boolean r3 = r13.P
            if (r3 == 0) goto Led
            j.p1 r3 = r13.C
            r4 = 5
            androidx.appcompat.widget.ActionBarOverlayLayout r3 = (androidx.appcompat.widget.ActionBarOverlayLayout) r3
            r3.j(r4)
            goto Led
        Ld9:
            r2 = r9
            goto Led
        Ldb:
            boolean r3 = r13.S
            if (r3 == 0) goto Le9
            r3 = 2131492886(0x7f0c0016, float:1.8609237E38)
        Le2:
            android.view.View r2 = r2.inflate(r3, r9)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            goto Led
        Le9:
            r3 = 2131492885(0x7f0c0015, float:1.8609235E38)
            goto Le2
        Led:
            if (r2 == 0) goto L241
            d.t r3 = new d.t
            r3.<init>(r13, r5)
            java.util.WeakHashMap r4 = r2.y0.f7923a
            r2.n0.u(r2, r3)
            j.p1 r3 = r13.C
            if (r3 != 0) goto L108
            r3 = 2131296893(0x7f09027d, float:1.8211716E38)
            android.view.View r3 = r2.findViewById(r3)
            android.widget.TextView r3 = (android.widget.TextView) r3
            r13.M = r3
        L108:
            java.lang.reflect.Method r3 = j.g4.f5358a
            java.lang.String r3 = "Could not invoke makeOptionalFitsSystemWindows"
            java.lang.String r4 = "ViewUtils"
            java.lang.Class r10 = r2.getClass()     // Catch: java.lang.IllegalAccessException -> L124 java.lang.reflect.InvocationTargetException -> L126 java.lang.NoSuchMethodException -> L132
            java.lang.String r11 = "makeOptionalFitsSystemWindows"
            java.lang.Class[] r12 = new java.lang.Class[r5]     // Catch: java.lang.IllegalAccessException -> L124 java.lang.reflect.InvocationTargetException -> L126 java.lang.NoSuchMethodException -> L132
            java.lang.reflect.Method r10 = r10.getMethod(r11, r12)     // Catch: java.lang.IllegalAccessException -> L124 java.lang.reflect.InvocationTargetException -> L126 java.lang.NoSuchMethodException -> L132
            boolean r11 = r10.isAccessible()     // Catch: java.lang.IllegalAccessException -> L124 java.lang.reflect.InvocationTargetException -> L126 java.lang.NoSuchMethodException -> L132
            if (r11 != 0) goto L128
            r10.setAccessible(r7)     // Catch: java.lang.IllegalAccessException -> L124 java.lang.reflect.InvocationTargetException -> L126 java.lang.NoSuchMethodException -> L132
            goto L128
        L124:
            r10 = move-exception
            goto L12e
        L126:
            r10 = move-exception
            goto L12e
        L128:
            java.lang.Object[] r11 = new java.lang.Object[r5]     // Catch: java.lang.IllegalAccessException -> L124 java.lang.reflect.InvocationTargetException -> L126 java.lang.NoSuchMethodException -> L132
            r10.invoke(r2, r11)     // Catch: java.lang.IllegalAccessException -> L124 java.lang.reflect.InvocationTargetException -> L126 java.lang.NoSuchMethodException -> L132
            goto L137
        L12e:
            android.util.Log.d(r4, r3, r10)
            goto L137
        L132:
            java.lang.String r3 = "Could not find method makeOptionalFitsSystemWindows. Oh well..."
            android.util.Log.d(r4, r3)
        L137:
            r3 = 2131296308(0x7f090034, float:1.821053E38)
            android.view.View r3 = r2.findViewById(r3)
            androidx.appcompat.widget.ContentFrameLayout r3 = (androidx.appcompat.widget.ContentFrameLayout) r3
            android.view.Window r4 = r13.f3631w
            r10 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r4 = r4.findViewById(r10)
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            if (r4 == 0) goto L16e
        L14d:
            int r11 = r4.getChildCount()
            if (r11 <= 0) goto L15e
            android.view.View r11 = r4.getChildAt(r5)
            r4.removeViewAt(r5)
            r3.addView(r11)
            goto L14d
        L15e:
            r11 = -1
            r4.setId(r11)
            r3.setId(r10)
            boolean r11 = r4 instanceof android.widget.FrameLayout
            if (r11 == 0) goto L16e
            android.widget.FrameLayout r4 = (android.widget.FrameLayout) r4
            r4.setForeground(r9)
        L16e:
            android.view.Window r4 = r13.f3631w
            r4.setContentView(r2)
            d.t r4 = new d.t
            r4.<init>(r13, r8)
            r3.setAttachListener(r4)
            r13.L = r2
            java.lang.Object r2 = r13.f3629u
            boolean r3 = r2 instanceof android.app.Activity
            if (r3 == 0) goto L18a
            android.app.Activity r2 = (android.app.Activity) r2
            java.lang.CharSequence r2 = r2.getTitle()
            goto L18c
        L18a:
            java.lang.CharSequence r2 = r13.B
        L18c:
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L1a9
            j.p1 r3 = r13.C
            if (r3 == 0) goto L19a
            r3.setWindowTitle(r2)
            goto L1a9
        L19a:
            d.b r3 = r13.z
            if (r3 == 0) goto L1a2
            r3.n(r2)
            goto L1a9
        L1a2:
            android.widget.TextView r3 = r13.M
            if (r3 == 0) goto L1a9
            r3.setText(r2)
        L1a9:
            android.view.ViewGroup r2 = r13.L
            android.view.View r2 = r2.findViewById(r10)
            androidx.appcompat.widget.ContentFrameLayout r2 = (androidx.appcompat.widget.ContentFrameLayout) r2
            android.view.Window r3 = r13.f3631w
            android.view.View r3 = r3.getDecorView()
            int r4 = r3.getPaddingLeft()
            int r8 = r3.getPaddingTop()
            int r9 = r3.getPaddingRight()
            int r3 = r3.getPaddingBottom()
            android.graphics.Rect r10 = r2.f651y
            r10.set(r4, r8, r9, r3)
            java.util.WeakHashMap r3 = r2.y0.f7923a
            boolean r3 = r2.k0.c(r2)
            if (r3 == 0) goto L1d7
            r2.requestLayout()
        L1d7:
            android.content.res.TypedArray r0 = r1.obtainStyledAttributes(r0)
            r1 = 124(0x7c, float:1.74E-43)
            android.util.TypedValue r3 = r2.getMinWidthMajor()
            r0.getValue(r1, r3)
            r1 = 125(0x7d, float:1.75E-43)
            android.util.TypedValue r3 = r2.getMinWidthMinor()
            r0.getValue(r1, r3)
            r1 = 122(0x7a, float:1.71E-43)
            boolean r3 = r0.hasValue(r1)
            if (r3 == 0) goto L1fc
            android.util.TypedValue r3 = r2.getFixedWidthMajor()
            r0.getValue(r1, r3)
        L1fc:
            r1 = 123(0x7b, float:1.72E-43)
            boolean r3 = r0.hasValue(r1)
            if (r3 == 0) goto L20b
            android.util.TypedValue r3 = r2.getFixedWidthMinor()
            r0.getValue(r1, r3)
        L20b:
            r1 = 120(0x78, float:1.68E-43)
            boolean r3 = r0.hasValue(r1)
            if (r3 == 0) goto L21a
            android.util.TypedValue r3 = r2.getFixedHeightMajor()
            r0.getValue(r1, r3)
        L21a:
            r1 = 121(0x79, float:1.7E-43)
            boolean r3 = r0.hasValue(r1)
            if (r3 == 0) goto L229
            android.util.TypedValue r3 = r2.getFixedHeightMinor()
            r0.getValue(r1, r3)
        L229:
            r0.recycle()
            r2.requestLayout()
            r13.K = r7
            d.b0 r0 = r13.y(r5)
            boolean r1 = r13.f3614b0
            if (r1 != 0) goto L28f
            i.o r0 = r0.f3600h
            if (r0 != 0) goto L28f
            r13.A(r6)
            goto L28f
        L241:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "AppCompat does not support the current theme features: { windowActionBar: "
            r1.<init>(r2)
            boolean r2 = r13.Q
            r1.append(r2)
            java.lang.String r2 = ", windowActionBarOverlay: "
            r1.append(r2)
            boolean r2 = r13.R
            r1.append(r2)
            java.lang.String r2 = ", android:windowIsFloating: "
            r1.append(r2)
            boolean r2 = r13.T
            r1.append(r2)
            java.lang.String r2 = ", windowActionModeOverlay: "
            r1.append(r2)
            boolean r2 = r13.S
            r1.append(r2)
            java.lang.String r2 = ", windowNoTitle: "
            r1.append(r2)
            boolean r2 = r13.U
            r1.append(r2)
            java.lang.String r2 = " }"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L284:
            r2.recycle()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "You need to use a Theme.AppCompat theme (or descendant) with this activity."
            r0.<init>(r1)
            throw r0
        L28f:
            return
    }

    public final void w() {
            r2 = this;
            android.view.Window r0 = r2.f3631w
            if (r0 != 0) goto L13
            java.lang.Object r0 = r2.f3629u
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L13
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.Window r0 = r0.getWindow()
            r2.o(r0)
        L13:
            android.view.Window r0 = r2.f3631w
            if (r0 == 0) goto L18
            return
        L18:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "We have not been given a Window"
            r0.<init>(r1)
            throw r0
    }

    public final d.z x(android.content.Context r4) {
            r3 = this;
            d.x r0 = r3.f3620h0
            if (r0 != 0) goto L24
            d.x r0 = new d.x
            d.e r1 = d.e.f3637w
            if (r1 != 0) goto L1d
            android.content.Context r4 = r4.getApplicationContext()
            d.e r1 = new d.e
            java.lang.String r2 = "location"
            java.lang.Object r2 = r4.getSystemService(r2)
            android.location.LocationManager r2 = (android.location.LocationManager) r2
            r1.<init>(r4, r2)
            d.e.f3637w = r1
        L1d:
            d.e r4 = d.e.f3637w
            r0.<init>(r3, r4)
            r3.f3620h0 = r0
        L24:
            d.x r4 = r3.f3620h0
            return r4
    }

    public final d.b0 y(int r5) {
            r4 = this;
            d.b0[] r0 = r4.W
            r1 = 0
            if (r0 == 0) goto L8
            int r2 = r0.length
            if (r2 > r5) goto L15
        L8:
            int r2 = r5 + 1
            d.b0[] r2 = new d.b0[r2]
            if (r0 == 0) goto L12
            int r3 = r0.length
            java.lang.System.arraycopy(r0, r1, r2, r1, r3)
        L12:
            r4.W = r2
            r0 = r2
        L15:
            r2 = r0[r5]
            if (r2 != 0) goto L24
            d.b0 r2 = new d.b0
            r2.<init>()
            r2.f3593a = r5
            r2.f3606n = r1
            r0[r5] = r2
        L24:
            return r2
    }

    public final void z() {
            r3 = this;
            r3.v()
            boolean r0 = r3.Q
            if (r0 == 0) goto L33
            d.b r0 = r3.z
            if (r0 == 0) goto Lc
            goto L33
        Lc:
            java.lang.Object r0 = r3.f3629u
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L1e
            d.p0 r1 = new d.p0
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r2 = r3.R
            r1.<init>(r0, r2)
        L1b:
            r3.z = r1
            goto L2a
        L1e:
            boolean r1 = r0 instanceof android.app.Dialog
            if (r1 == 0) goto L2a
            d.p0 r1 = new d.p0
            android.app.Dialog r0 = (android.app.Dialog) r0
            r1.<init>(r0)
            goto L1b
        L2a:
            d.b r0 = r3.z
            if (r0 == 0) goto L33
            boolean r1 = r3.f3625m0
            r0.l(r1)
        L33:
            return
    }
}
