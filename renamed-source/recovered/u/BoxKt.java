// [reconstructed] Original obfuscated name: u.o
// [reconstructed] Recovered name: recovered.u.BoxKt (confidence: Tinggi (bucket))
// [reconstructed] Evidence: string `modifier`, `alignment`; `o.b(alignment, propagate, composer)`, `o.a(modifier,composer,0)`=Box
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.u;

import recovered.androidx.compose.ui.platform.AndroidCompositionLocalsKtHolder;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.runtime.RecomposeScopeImpl;
import recovered.r.DpTextUnitLayoutNodeEmit;

/* JADX INFO: loaded from: classes.dex */
public abstract class BoxKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f8911a = new n(androidx.compose.ui.Alignment_Companion.f6621s, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f8912b = k.f8886a;

    public static final void a(androidx.compose.ui.Modifier oVar, androidx.compose.runtime.Composer mVar, int i9) {
        int i10;
        recovered.v4.DiDalamnyaXLong.m(oVar, "modifier");
        androidx.compose.runtime.ComposerImpl d0Var = (androidx.compose.runtime.ComposerImpl) mVar;
        d0Var.V(-211209833);
        if ((i9 & 14) == 0) {
            i10 = (d0Var.e(oVar) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        int i11 = 0;
        if ((i10 & 11) == 2 && d0Var.x()) {
            d0Var.P();
        } else {
            d0Var.U(-1323940314);
            androidx.compose.ui.unit.Density bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
            androidx.compose.ui.unit.LayoutDirection iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
            h2 h2Var = (h2) d0Var.k(f1.f984p);
            recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
            recovered.g1.FactoryLayoutNodeMerged kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
            androidx.compose.runtime.internal.ComposableLambdaImpl bVarG = androidx.compose.ui.layout.a.g(oVar);
            int i12 = (((((i10 << 3) & 112) | 384) << 9) & 7168) | 6;
            if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                recovered.c0.AndroidxComposeRuntimeCompositionLocalKt.w();
                throw null;
            }
            d0Var.W();
            if (d0Var.L) {
                d0Var.l(kVar);
            } else {
                d0Var.g0();
            }
            d0Var.f2452x = false;
            recovered.c0.AndroidxComposeRuntimeCompositionLocalKt.G(d0Var, f8912b, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
            recovered.c0.AndroidxComposeRuntimeCompositionLocalKt.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
            recovered.c0.AndroidxComposeRuntimeCompositionLocalKt.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
            y1.l((i12 >> 3) & 112, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
            d0Var.q(false);
            d0Var.q(true);
            d0Var.q(false);
        }
        u1 u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new i(i9, i11, oVar);
    }

    public static final androidx.compose.ui.layout.MeasurePolicy b(n0.d dVar, boolean z, androidx.compose.runtime.Composer mVar) {
        androidx.compose.ui.layout.MeasurePolicy vVar;
        recovered.v4.DiDalamnyaXLong.m(dVar, "alignment");
        androidx.compose.runtime.ComposerImpl d0Var = (androidx.compose.runtime.ComposerImpl) mVar;
        d0Var.U(56522820);
        if (!recovered.v4.DiDalamnyaXLong.c(dVar, androidx.compose.ui.Alignment_Companion.f6621s) || z) {
            Boolean boolValueOf = Boolean.valueOf(z);
            d0Var.U(511388516);
            boolean zE = d0Var.e(boolValueOf) | d0Var.e(dVar);
            Object objA = d0Var.A();
            if (zE || objA == recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s) {
                objA = new n(dVar, z);
                d0Var.e0(objA);
            }
            d0Var.q(false);
            vVar = (androidx.compose.ui.layout.MeasurePolicy) objA;
        } else {
            vVar = f8911a;
        }
        d0Var.q(false);
        return vVar;
    }
}
