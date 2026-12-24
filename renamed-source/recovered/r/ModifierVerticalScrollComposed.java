// [reconstructed] Original obfuscated name: r.h2
// [reconstructed] Recovered name: recovered.r.ModifierVerticalScrollComposed (confidence: Sedang (synthetic))
// [reconstructed] Evidence: string `$this$composed`, `overscrollEffect`; dipasang `h.m(modifier, t.M, new h2(scrollState,...))`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.r;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class ModifierVerticalScrollComposed extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ boolean f7595s = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ boolean f7596t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ j2 f7597u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ boolean f7598v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ s.h f7599w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModifierVerticalScrollComposed(j2 j2Var, s.h hVar, boolean z, boolean z8) {
        super(3);
        this.f7596t = z;
        this.f7597u = j2Var;
        this.f7598v = z8;
        this.f7599w = hVar;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        b2 b2Var;
        ((Number) obj3).intValue();
        recovered.v4.DiDalamnyaXLong.m((androidx.compose.ui.Modifier) obj, "$this$composed");
        androidx.compose.runtime.ComposerImpl d0Var = (androidx.compose.runtime.ComposerImpl) ((androidx.compose.runtime.Composer) obj2);
        d0Var.U(1478351300);
        d0Var.U(1809802212);
        androidx.compose.ui.Modifier oVar = h.f7585a;
        d0Var.U(-81138291);
        Context context = (Context) d0Var.k(androidx.compose.ui.platform.o0.f1055b);
        z1 z1Var = (z1) d0Var.k(a2.f7500a);
        recovered.s5.CaseComposerEmptySentinel eVar = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
        if (z1Var != null) {
            d0Var.U(511388516);
            boolean zE = d0Var.e(context) | d0Var.e(z1Var);
            Object objA = d0Var.A();
            if (zE || objA == eVar) {
                objA = new e(context, z1Var);
                d0Var.e0(objA);
            }
            d0Var.q(false);
            b2Var = (b2) objA;
        } else {
            b2Var = x1.f7760a;
        }
        d0Var.q(false);
        d0Var.q(false);
        d0Var.U(773894976);
        d0Var.U(-492369756);
        Object objA2 = d0Var.A();
        if (objA2 == eVar) {
            androidx.compose.runtime.Composer0 m0Var = new androidx.compose.runtime.Composer0(recovered.c0.AndroidxComposeRuntimeCompositionLocalKt.t(d0Var));
            d0Var.e0(m0Var);
            objA2 = m0Var;
        }
        d0Var.q(false);
        kotlinx.coroutines.CoroutineScope yVar = ((androidx.compose.runtime.Composer0) objA2).f2558a;
        d0Var.q(false);
        recovered.n0.AndroidxComposeUiModifier lVar = recovered.n0.AndroidxComposeUiModifier.f6638s;
        androidx.compose.ui.Modifier oVarV0 = recovered.q4.KBComposeRuntimeAndroidX.v0(lVar, false, new d2(this.f7596t, this.f7595s, this.f7598v, this.f7597u, yVar));
        s.r0 r0Var = s.r0.f8222s;
        boolean z = this.f7595s;
        s.r0 r0Var2 = z ? r0Var : s.r0.f8223t;
        androidx.compose.ui.unit.LayoutDirection iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(recovered.recovered.androidx.compose.ui.platform.AndroidCompositionLocalsKtHolder.LocalLayoutDirection);
        recovered.v4.DiDalamnyaXLong.m(iVar, "layoutDirection");
        boolean z8 = this.f7596t;
        boolean z9 = (iVar != androidx.compose.ui.unit.LayoutDirection.f9614t || r0Var2 == r0Var) ? !z8 : z8;
        j2 j2Var = this.f7597u;
        kotlinx.coroutines.sync.MutexImpl mVar = j2Var.f7629c;
        boolean z10 = this.f7598v;
        s.h hVar = this.f7599w;
        s.g1 g1Var = recovered.s.SyntheticGestureVelocityOffset1.f8211a;
        boolean z11 = z9;
        b2 b2Var2 = b2Var;
        s.r0 r0Var3 = r0Var2;
        androidx.compose.ui.Modifier oVarM = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(lVar, recovered.androidx.compose.ui.platform.MergedPlatform.M, new s.n1(b2Var, hVar, r0Var2, j2Var, mVar, z11, z10));
        l2 l2Var = new l2(j2Var, z8, z);
        float f9 = m0.f7665a;
        recovered.v4.DiDalamnyaXLong.m(oVarV0, "<this>");
        androidx.compose.ui.Modifier oVarC = oVarV0.c(r0Var3 == r0Var ? m0.f7667c : m0.f7666b);
        recovered.v4.DiDalamnyaXLong.m(oVarC, "<this>");
        recovered.v4.DiDalamnyaXLong.m(b2Var2, "overscrollEffect");
        androidx.compose.ui.Modifier oVarC2 = oVarC.c(b2Var2.b()).c(oVarM).c(l2Var);
        d0Var.q(false);
        return oVarC2;
    }
}
