// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import recovered.androidx.compose.ui.platform.AndroidCompositionLocalsKtHolder;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.runtime.ComposerImpl;
import recovered.c0.AndroidxComposeRuntimeCompositionLocalKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.StaticCompositionLocal;
import androidx.compose.ui.layout.MeasurePolicy;
import recovered.g1.SetterLayoutNodeMerged;
import recovered.g1.FactoryLayoutNodeMerged;
import kotlin.jvm.functions.Function2;
import recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections;
import kotlin.jvm.internal.Lambda;
import androidx.compose.ui.Modifier;
import recovered.r.DpTextUnitLayoutNodeEmit;
import recovered.s7.KBCoroutinesJobChannel;
import recovered.u.ArrangementStart;
import kotlin.Unit;

/* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.ComposableSingletons$TabChatWindowKt$lambda-1$1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class ComposableSingletons$TabChatWindowKt$lambda1$1 extends i implements e {
    public static final ComposableSingletons$TabChatWindowKt$lambda1$1 INSTANCE = new ComposableSingletons$TabChatWindowKt$lambda1$1();

    public ComposableSingletons$TabChatWindowKt$lambda1$1() {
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
        recovered.n0.AndroidxComposeUiModifier lVar = recovered.n0.AndroidxComposeUiModifier.f6638s;
        o oVarG = z.G(h.l(lVar, NezukoStateKt.getNezukoCardInner(), recovered.s0.GraphicsShapeHolderCanvas.f8414a), 10);
        d0 d0Var2 = (d0) mVar;
        d0Var2.U(733328855);
        v vVarB = recovered.u.BoxKt.b(androidx.compose.ui.Alignment_Companion.f6621s, false, d0Var2);
        d0Var2.U(-1323940314);
        t2 t2Var = f1.f973e;
        androidx.compose.ui.unit.Density bVar = (androidx.compose.ui.unit.Density) d0Var2.k(t2Var);
        t2 t2Var2 = f1.f979k;
        androidx.compose.ui.unit.LayoutDirection iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(t2Var2);
        t2 t2Var3 = f1.f984p;
        h2 h2Var = (h2) d0Var2.k(t2Var3);
        recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
        k kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
        androidx.compose.runtime.internal.ComposableLambdaImpl bVarG = androidx.compose.ui.layout.a.g(oVarG);
        boolean z = d0Var2.f2429a instanceof androidx.compose.runtime.Applier;
        if (!z) {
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
        j jVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4538e;
        e0.G(d0Var2, vVarB, jVar);
        j jVar2 = recovered.g1.CompanionLayoutNodeFactorySetter.f4537d;
        e0.G(d0Var2, bVar, jVar2);
        j jVar3 = recovered.g1.CompanionLayoutNodeFactorySetter.f4539f;
        e0.G(d0Var2, iVar, jVar3);
        j jVar4 = recovered.g1.CompanionLayoutNodeFactorySetter.f4540g;
        y1.l(0, bVarG, y1.h(d0Var2, h2Var, jVar4, d0Var2), d0Var2, 2058660585);
        c cVar = recovered.u.AndroidxComposeFoundationLayout.f8865a;
        recovered.u.ArrangementSpacedAligned eVar = new recovered.u.ArrangementSpacedAligned(8);
        d0Var2.U(-483455358);
        v vVarA = recovered.u.ColumnKt.a(eVar, d0Var2);
        d0Var2.U(-1323940314);
        androidx.compose.ui.unit.Density bVar2 = (androidx.compose.ui.unit.Density) d0Var2.k(t2Var);
        androidx.compose.ui.unit.LayoutDirection iVar2 = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(t2Var2);
        h2 h2Var2 = (h2) d0Var2.k(t2Var3);
        androidx.compose.runtime.internal.ComposableLambdaImpl bVarG2 = androidx.compose.ui.layout.a.g(lVar);
        if (!z) {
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
        e0.G(d0Var2, vVarA, jVar);
        e0.G(d0Var2, bVar2, jVar2);
        e0.G(d0Var2, iVar2, jVar3);
        bVarG2.invoke(y1.h(d0Var2, h2Var2, jVar4, d0Var2), d0Var2, 0);
        d0Var2.U(2058660585);
        TabChatWindowKt.ChatTabContent(new NezukoSettingsState(0, false, false, false, false, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 4095, null), ComposableSingletons$TabChatWindowKt$lambda1$1$1$1$1.INSTANCE, d0Var2, 48);
        recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var2, false, true, false, false);
        recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var2, false, true, false, false);
    }
}
