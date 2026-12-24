package androidx.compose.ui.platform;

/* JADX INFO: loaded from: classes.dex */
public abstract class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c0.t2 f969a = new c0.t2(m0.A);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c0.t2 f970b = new c0.t2(m0.B);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c0.t2 f971c = new c0.t2(m0.C);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c0.t2 f972d = new c0.t2(m0.D);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c0.t2 f973e = new c0.t2(m0.E);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c0.t2 f974f = new c0.t2(m0.F);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c0.t2 f975g = new c0.t2(m0.H);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c0.t2 f976h = new c0.t2(m0.G);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c0.t2 f977i = new c0.t2(m0.I);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c0.t2 f978j = new c0.t2(m0.J);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c0.t2 f979k = new c0.t2(m0.K);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final c0.t2 f980l = new c0.t2(m0.N);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final c0.t2 f981m = new c0.t2(m0.L);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final c0.t2 f982n = new c0.t2(m0.O);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final c0.t2 f983o = new c0.t2(m0.P);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final c0.t2 f984p = new c0.t2(m0.Q);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final c0.t2 f985q = new c0.t2(m0.R);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final c0.t2 f986r = new c0.t2(m0.M);

    public static final void a(g1.j1 j1Var, f2 f2Var, i7.e eVar, c0.m mVar, int i9) {
        int i10;
        v4.d.m(j1Var, "owner");
        v4.d.m(f2Var, "uriHandler");
        v4.d.m(eVar, "content");
        c0.d0 d0Var = (c0.d0) mVar;
        d0Var.V(874662829);
        if ((i9 & 14) == 0) {
            i10 = (d0Var.e(j1Var) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        if ((i9 & 112) == 0) {
            i10 |= d0Var.e(f2Var) ? 32 : 16;
        }
        if ((i9 & 896) == 0) {
            i10 |= d0Var.g(eVar) ? 256 : 128;
        }
        if ((i10 & 731) == 146 && d0Var.x()) {
            d0Var.P();
        } else {
            p1.c fontLoader = j1Var.getFontLoader();
            c0.t2 t2Var = f975g;
            t2Var.getClass();
            p1.d fontFamilyResolver = j1Var.getFontFamilyResolver();
            c0.t2 t2Var2 = f976h;
            t2Var2.getClass();
            c0.e0.a(new c0.t1[]{f969a.b(j1Var.getAccessibilityManager()), f970b.b(j1Var.getAutofill()), f971c.b(j1Var.getAutofillTree()), f972d.b(j1Var.getClipboardManager()), f973e.b(j1Var.getDensity()), f974f.b(j1Var.getFocusOwner()), new c0.t1(t2Var, fontLoader, false), new c0.t1(t2Var2, fontFamilyResolver, false), f977i.b(j1Var.getHapticFeedBack()), f978j.b(j1Var.getInputModeManager()), f979k.b(j1Var.getLayoutDirection()), f980l.b(j1Var.getTextInputService()), f981m.b(j1Var.getPlatformTextInputPluginRegistry()), f982n.b(j1Var.getTextToolbar()), f983o.b(f2Var), f984p.b(j1Var.getViewConfiguration()), f985q.b(j1Var.getWindowInfo()), f986r.b(j1Var.getPointerIconService())}, eVar, d0Var, ((i10 >> 3) & 112) | 8);
        }
        c0.u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new r.u(j1Var, f2Var, eVar, i9, 3);
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
