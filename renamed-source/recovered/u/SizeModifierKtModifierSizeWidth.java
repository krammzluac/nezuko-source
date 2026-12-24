// [reconstructed] Original obfuscated name: u.k0
// [reconstructed] Recovered name: recovered.u.SizeModifierKtModifierSizeWidth (confidence: Tinggi (bucket))
// [reconstructed] Evidence: string `$this$height`, `$this$size`, `$this$width`; `k0.c(modifier,2)`=height(2.dp) Spacer, `k0.d(modifier,12)`=size(12.dp) ikon
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.u;

import recovered.r.DpTextUnitLayoutNodeEmit;

/* JADX INFO: loaded from: classes.dex */
public abstract class SizeModifierKtModifierSizeWidth {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f8887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a0 f8888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a0 f8889c;

    static {
        float f9 = 1.0f;
        f8887a = new a0(2, 1.0f, new d0(3, f9));
        f8888b = new a0(1, 1.0f, new d0(1, f9));
        f8889c = new a0(3, 1.0f, new d0(2, f9));
        y1.m(2, "direction");
        y1.m(2, "direction");
        y1.m(1, "direction");
        y1.m(1, "direction");
        y1.m(3, "direction");
        y1.m(3, "direction");
    }

    public static androidx.compose.ui.Modifier a() {
        a0 a0Var = f8889c;
        recovered.v4.DiDalamnyaXLong.m(a0Var, "other");
        return a0Var;
    }

    public static final androidx.compose.ui.Modifier b(androidx.compose.ui.Modifier oVar, float f9) {
        recovered.v4.DiDalamnyaXLong.m(oVar, "<this>");
        return oVar.c(f9 == 1.0f ? f8887a : new a0(2, f9, new d0(3, f9)));
    }

    public static final androidx.compose.ui.Modifier c(androidx.compose.ui.Modifier oVar, float f9) {
        recovered.v4.DiDalamnyaXLong.m(oVar, "$this$height");
        return oVar.c(new l0(0.0f, f9, 0.0f, f9, 5));
    }

    public static final androidx.compose.ui.Modifier d(androidx.compose.ui.Modifier oVar, float f9) {
        recovered.v4.DiDalamnyaXLong.m(oVar, "$this$size");
        return oVar.c(new l0(f9, f9, f9, f9));
    }

    public static final androidx.compose.ui.Modifier e(androidx.compose.ui.Modifier oVar, float f9) {
        recovered.v4.DiDalamnyaXLong.m(oVar, "$this$width");
        return oVar.c(new l0(f9, 0.0f, f9, 0.0f, 10));
    }
}
