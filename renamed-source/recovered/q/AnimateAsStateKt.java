// [reconstructed] Original obfuscated name: q.g
// [reconstructed] Recovered name: recovered.q.AnimateAsStateKt (confidence: Tinggi (bucket))
// [reconstructed] Evidence: string `typeConverter`; `g.a(0.05f/1f, tween(150), "WindowFade", composer)` = animateFloatAsState
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.q;

import androidx.compose.runtime.SnapshotMutableStateImpl;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StructuralEqualityPolicy;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class AnimateAsStateKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m0 f7179a = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(0.0f, null, 7);

    static {
        Map map = o1.f7267a;
        int i9 = r0.f.f7803d;
        recovered.s7.KBCoroutinesJobChannel.i(0.5f, 0.5f);
        int i10 = r0.c.f7786e;
        recovered.s7.KBCoroutinesJobChannel.f(0.5f, 0.5f);
        int i11 = w1.g.f9610c;
        recovered.a6.OkHttpHeadersComposeText.c(1, 1);
    }

    public static final s2 a(float f9, f1 f1Var, String str, androidx.compose.runtime.Composer mVar) {
        l m0Var;
        androidx.compose.runtime.ComposerImpl d0Var = (androidx.compose.runtime.ComposerImpl) mVar;
        d0Var.U(668842840);
        d0Var.U(841393662);
        recovered.s5.CaseComposerEmptySentinel eVar = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
        if (f1Var == f7179a) {
            Float fValueOf = Float.valueOf(0.01f);
            d0Var.U(1157296644);
            boolean zE = d0Var.e(fValueOf);
            Object objA = d0Var.A();
            if (zE || objA == eVar) {
                objA = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(0.0f, Float.valueOf(0.01f), 3);
                d0Var.e0(objA);
            }
            d0Var.q(false);
            m0Var = (l) objA;
        } else {
            m0Var = f1Var;
        }
        d0Var.q(false);
        Float fValueOf2 = Float.valueOf(f9);
        g1 g1Var = h1.f7191a;
        Float fValueOf3 = Float.valueOf(0.01f);
        recovered.v4.DiDalamnyaXLong.m(g1Var, "typeConverter");
        d0Var.U(-1994373980);
        d0Var.U(-492369756);
        Object objA2 = d0Var.A();
        if (objA2 == eVar) {
            objA2 = recovered.c0.AndroidxComposeRuntimeCompositionLocalKt.z(null, v2.f2645a);
            d0Var.e0(objA2);
        }
        d0Var.q(false);
        androidx.compose.runtime.MutableState j1Var = (androidx.compose.runtime.MutableState) objA2;
        d0Var.U(-492369756);
        Object objA3 = d0Var.A();
        if (objA3 == eVar) {
            objA3 = new c(fValueOf2, g1Var, fValueOf3, str);
            d0Var.e0(objA3);
        }
        d0Var.q(false);
        c cVar = (c) objA3;
        androidx.compose.runtime.MutableState j1VarC = recovered.c0.AndroidxComposeRuntimeCompositionLocalKt.C(null, d0Var);
        if (fValueOf3 != null && (m0Var instanceof m0)) {
            m0 m0Var2 = (m0) m0Var;
            if (!recovered.v4.DiDalamnyaXLong.c(m0Var2.f7250c, fValueOf3)) {
                m0Var = new m0(m0Var2.f7248a, m0Var2.f7249b, fValueOf3);
            }
        }
        androidx.compose.runtime.MutableState j1VarC2 = recovered.c0.AndroidxComposeRuntimeCompositionLocalKt.C(m0Var, d0Var);
        d0Var.U(-492369756);
        Object objA4 = d0Var.A();
        if (objA4 == eVar) {
            objA4 = recovered.s7.KBCoroutinesJobChannel.b(-1, null, 6);
            d0Var.e0(objA4);
        }
        d0Var.q(false);
        u7.g gVar = (u7.g) objA4;
        d dVar = new d(gVar, fValueOf2);
        d0Var.U(-1288466761);
        d0Var.H(new c0.b0(0, dVar));
        d0Var.q(false);
        recovered.c0.AndroidxComposeRuntimeCompositionLocalKt.c(gVar, new f(gVar, cVar, j1VarC2, j1VarC, null), d0Var);
        s2 s2Var = (s2) ((n2) j1Var).getValue();
        if (s2Var == null) {
            s2Var = cVar.f7127c;
        }
        d0Var.q(false);
        d0Var.q(false);
        return s2Var;
    }
}
