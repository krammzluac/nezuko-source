// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import recovered.androidx.compose.ui.platform.AndroidCompositionLocalsKtHolder;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.runtime.ComposerImpl;
import recovered.c0.AndroidxComposeRuntimeCompositionLocalKt;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.layout.MeasurePolicy;
import recovered.g1.FactoryLayoutNodeMerged;
import kotlin.jvm.functions.Function2;
import recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections;
import kotlin.jvm.internal.Lambda;
import androidx.compose.ui.Modifier;
import recovered.r.DpTextUnitLayoutNodeEmit;
import recovered.s7.KBCoroutinesJobChannel;
import recovered.u.ArrangementStart;
import kotlin.Unit;

/* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.ComposableSingletons$NezukoComponentsKt$lambda-4$1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class ComposableSingletons$NezukoComponentsKt$lambda4$1 extends i implements e {
    public static final ComposableSingletons$NezukoComponentsKt$lambda4$1 INSTANCE = new ComposableSingletons$NezukoComponentsKt$lambda4$1();

    public ComposableSingletons$NezukoComponentsKt$lambda4$1() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((m) obj, ((Number) obj2).intValue());
        return l.f10897a;
    }

    public final void invoke(m mVar, int i9) {
        if ((i9 & 11) == 2) {
            d0 d0Var = (d0) mVar;
            if (d0Var.x()) {
                d0Var.P();
                return;
            }
        }
        float f9 = 10;
        o oVarG = z.G(h.l(recovered.n0.AndroidxComposeUiModifier.f6638s, NezukoStateKt.getNezukoCardBg(), recovered.s0.GraphicsShapeHolderCanvas.f8414a), f9);
        c cVar = recovered.u.AndroidxComposeFoundationLayout.f8865a;
        recovered.u.ArrangementSpacedAligned eVar = new recovered.u.ArrangementSpacedAligned(f9);
        d0 d0Var2 = (d0) mVar;
        d0Var2.U(-483455358);
        v vVarA = recovered.u.ColumnKt.a(eVar, d0Var2);
        d0Var2.U(-1323940314);
        androidx.compose.ui.unit.Density bVar = (androidx.compose.ui.unit.Density) d0Var2.k(f1.f973e);
        androidx.compose.ui.unit.LayoutDirection iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(f1.f979k);
        h2 h2Var = (h2) d0Var2.k(f1.f984p);
        recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
        k kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
        androidx.compose.runtime.internal.ComposableLambdaImpl bVarG = androidx.compose.ui.layout.a.g(oVarG);
        if (!(d0Var2.f2429a instanceof androidx.compose.runtime.Applier)) {
            e0.w();
            throw null;
        }
        d0Var2.W();
        if (d0Var2.L) {
            d0Var2.l(kVar);
        } else {
            d0Var2.g0();
        }
        d0Var2.f2452x = false;
        e0.G(d0Var2, vVarA, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
        e0.G(d0Var2, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
        e0.G(d0Var2, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
        y1.l(0, bVarG, y1.h(d0Var2, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var2), d0Var2, 2058660585);
        NezukoComponentsKt.HeaderSection(ComposableSingletons$NezukoComponentsKt$lambda4$1$1$1.INSTANCE, ComposableSingletons$NezukoComponentsKt$lambda4$1$1$2.INSTANCE, d0Var2, 54);
        NezukoComponentsKt.SectionCard("SAMPLE SECTION", recovered.a6.OkHttpHeadersComposeText.y(), ComposableSingletons$NezukoComponentsKt.INSTANCE.m28getLambda3$app_release(), d0Var2, 390);
        recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var2, false, true, false, false);
    }
}
