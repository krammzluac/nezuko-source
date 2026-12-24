// [reconstructed] Original obfuscated name: androidx.compose.ui.platform.f1
// [reconstructed] Recovered name: recovered.androidx.compose.ui.platform.AndroidCompositionLocalsKtHolder (confidence: Tinggi)
// [reconstructed] Evidence: 18 field StaticCompositionLocal; string `owner`, `uriHandler`, `CompositionLocal ... not present`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.androidx.compose.ui.platform;

/* JADX INFO: loaded from: classes.dex */
public abstract class AndroidCompositionLocalsKtHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.StaticCompositionLocal f969a = new androidx.compose.runtime.StaticCompositionLocal(m0.A);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.compose.runtime.StaticCompositionLocal f970b = new androidx.compose.runtime.StaticCompositionLocal(m0.B);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.compose.runtime.StaticCompositionLocal f971c = new androidx.compose.runtime.StaticCompositionLocal(m0.C);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.compose.runtime.StaticCompositionLocal f972d = new androidx.compose.runtime.StaticCompositionLocal(m0.D);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.compose.runtime.StaticCompositionLocal f973e = new androidx.compose.runtime.StaticCompositionLocal(m0.E);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.compose.runtime.StaticCompositionLocal f974f = new androidx.compose.runtime.StaticCompositionLocal(m0.F);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final androidx.compose.runtime.StaticCompositionLocal f975g = new androidx.compose.runtime.StaticCompositionLocal(m0.H);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final androidx.compose.runtime.StaticCompositionLocal f976h = new androidx.compose.runtime.StaticCompositionLocal(m0.G);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final androidx.compose.runtime.StaticCompositionLocal f977i = new androidx.compose.runtime.StaticCompositionLocal(m0.I);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final androidx.compose.runtime.StaticCompositionLocal f978j = new androidx.compose.runtime.StaticCompositionLocal(m0.J);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final androidx.compose.runtime.StaticCompositionLocal f979k = new androidx.compose.runtime.StaticCompositionLocal(m0.K);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final androidx.compose.runtime.StaticCompositionLocal f980l = new androidx.compose.runtime.StaticCompositionLocal(m0.N);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final androidx.compose.runtime.StaticCompositionLocal f981m = new androidx.compose.runtime.StaticCompositionLocal(m0.L);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final androidx.compose.runtime.StaticCompositionLocal f982n = new androidx.compose.runtime.StaticCompositionLocal(m0.O);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final androidx.compose.runtime.StaticCompositionLocal f983o = new androidx.compose.runtime.StaticCompositionLocal(m0.P);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final androidx.compose.runtime.StaticCompositionLocal f984p = new androidx.compose.runtime.StaticCompositionLocal(m0.Q);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final androidx.compose.runtime.StaticCompositionLocal f985q = new androidx.compose.runtime.StaticCompositionLocal(m0.R);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final androidx.compose.runtime.StaticCompositionLocal f986r = new androidx.compose.runtime.StaticCompositionLocal(m0.M);

    public static final void a(recovered.g1.SetterLayoutNodeMerged1 j1Var, f2 f2Var, kotlin.jvm.functions.Function2 eVar, androidx.compose.runtime.Composer mVar, int i9) {
        int i10;
        recovered.v4.DiDalamnyaXLong.m(j1Var, "owner");
        recovered.v4.DiDalamnyaXLong.m(f2Var, "uriHandler");
        recovered.v4.DiDalamnyaXLong.m(eVar, "content");
        androidx.compose.runtime.ComposerImpl d0Var = (androidx.compose.runtime.ComposerImpl) mVar;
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
            androidx.compose.runtime.StaticCompositionLocal t2Var = f975g;
            t2Var.getClass();
            p1.d fontFamilyResolver = j1Var.getFontFamilyResolver();
            androidx.compose.runtime.StaticCompositionLocal t2Var2 = f976h;
            t2Var2.getClass();
            recovered.c0.AndroidxComposeRuntimeCompositionLocalKt.a(new androidx.compose.runtime.ProvidedValue[]{f969a.b(j1Var.getAccessibilityManager()), f970b.b(j1Var.getAutofill()), f971c.b(j1Var.getAutofillTree()), f972d.b(j1Var.getClipboardManager()), f973e.b(j1Var.getDensity()), f974f.b(j1Var.getFocusOwner()), new androidx.compose.runtime.ProvidedValue(t2Var, fontLoader, false), new androidx.compose.runtime.ProvidedValue(t2Var2, fontFamilyResolver, false), f977i.b(j1Var.getHapticFeedBack()), f978j.b(j1Var.getInputModeManager()), f979k.b(j1Var.getLayoutDirection()), f980l.b(j1Var.getTextInputService()), f981m.b(j1Var.getPlatformTextInputPluginRegistry()), f982n.b(j1Var.getTextToolbar()), f983o.b(f2Var), f984p.b(j1Var.getViewConfiguration()), f985q.b(j1Var.getWindowInfo()), f986r.b(j1Var.getPointerIconService())}, eVar, d0Var, ((i10 >> 3) & 112) | 8);
        }
        androidx.compose.runtime.RecomposeScopeImpl u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new r.u(j1Var, f2Var, eVar, i9, 3);
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
