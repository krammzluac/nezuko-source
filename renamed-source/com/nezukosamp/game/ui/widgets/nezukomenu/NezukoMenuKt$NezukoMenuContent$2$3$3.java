// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import recovered.androidx.compose.ui.platform.AndroidCompositionLocalsKtHolder;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.runtime.ComposerImpl;
import recovered.c0.AndroidxComposeRuntimeCompositionLocalKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.StaticCompositionLocal;
import androidx.compose.ui.layout.MeasurePolicy;
import recovered.g1.SetterLayoutNodeMerged;
import recovered.g1.FactoryLayoutNodeMerged;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import recovered.r.DpTextUnitLayoutNodeEmit;
import recovered.s7.KBCoroutinesJobChannel;
import recovered.u.LayoutWeightImpl;
import recovered.u.AndroidxComposeFoundationLayout;
import recovered.u.RowKt;
import recovered.u.SizeModifierKtModifierSizeWidth;
import recovered.w.RoundedCornerShapeFactory;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final class NezukoMenuKt$NezukoMenuContent$2$3$3 extends i implements e {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ j1 $activeDraggingSlider$delegate;
    final /* synthetic */ kotlin.jvm.functions.Function0 $onClose;
    final /* synthetic */ c $onSave;
    final /* synthetic */ j1 $selectedSidebarTab$delegate;
    final /* synthetic */ NezukoSettingsState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NezukoMenuKt$NezukoMenuContent$2$3$3(j1 j1Var, c cVar, int i9, kotlin.jvm.functions.Function0 aVar, j1 j1Var2, NezukoSettingsState nezukoSettingsState) {
        super(2);
        this.$activeDraggingSlider$delegate = j1Var;
        this.$onSave = cVar;
        this.$$dirty = i9;
        this.$onClose = aVar;
        this.$selectedSidebarTab$delegate = j1Var2;
        this.$state = nezukoSettingsState;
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
        o oVarG = z.G(recovered.k0.DisposableUnregisterSaveableEntry(), 10);
        j1 j1Var = this.$activeDraggingSlider$delegate;
        c cVar = this.$onSave;
        int i10 = this.$$dirty;
        kotlin.jvm.functions.Function0 aVar = this.$onClose;
        j1 j1Var2 = this.$selectedSidebarTab$delegate;
        NezukoSettingsState nezukoSettingsState = this.$state;
        d0 d0Var2 = (d0) mVar;
        d0Var2.U(-483455358);
        u.a aVar2 = h.f8866b;
        v vVarA = recovered.u.ColumnKt.a(aVar2, d0Var2);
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
        e0.G(d0Var2, vVarA, jVar);
        j jVar2 = recovered.g1.CompanionLayoutNodeFactorySetter.f4537d;
        e0.G(d0Var2, bVar, jVar2);
        j jVar3 = recovered.g1.CompanionLayoutNodeFactorySetter.f4539f;
        e0.G(d0Var2, iVar, jVar3);
        j jVar4 = recovered.g1.CompanionLayoutNodeFactorySetter.f4540g;
        y1.l(0, bVarG, y1.h(d0Var2, h2Var, jVar4, d0Var2), d0Var2, 2058660585);
        o oVarA = androidx.compose.ui.draw.a.a(lVar, NezukoMenuKt.NezukoMenuContent$lambda$4(j1Var) != null ? 0.05f : 1.0f);
        d0Var2.U(733328855);
        g gVar = androidx.compose.ui.Alignment_Companion.f6621s;
        v vVarB = recovered.u.BoxKt.b(gVar, false, d0Var2);
        d0Var2.U(-1323940314);
        androidx.compose.ui.unit.Density bVar2 = (androidx.compose.ui.unit.Density) d0Var2.k(t2Var);
        androidx.compose.ui.unit.LayoutDirection iVar2 = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(t2Var2);
        h2 h2Var2 = (h2) d0Var2.k(t2Var3);
        androidx.compose.runtime.internal.ComposableLambdaImpl bVarG2 = androidx.compose.ui.layout.a.g(oVarA);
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
        e0.G(d0Var2, vVarB, jVar);
        e0.G(d0Var2, bVar2, jVar2);
        e0.G(d0Var2, iVar2, jVar3);
        y1.l(0, bVarG2, y1.h(d0Var2, h2Var2, jVar4, d0Var2), d0Var2, 2058660585);
        d0Var2.U(-483455358);
        v vVarA2 = recovered.u.ColumnKt.a(aVar2, d0Var2);
        d0Var2.U(-1323940314);
        androidx.compose.ui.unit.Density bVar3 = (androidx.compose.ui.unit.Density) d0Var2.k(t2Var);
        androidx.compose.ui.unit.LayoutDirection iVar3 = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(t2Var2);
        h2 h2Var3 = (h2) d0Var2.k(t2Var3);
        androidx.compose.runtime.internal.ComposableLambdaImpl bVarG3 = androidx.compose.ui.layout.a.g(lVar);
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
        e0.G(d0Var2, vVarA2, jVar);
        e0.G(d0Var2, bVar3, jVar2);
        e0.G(d0Var2, iVar3, jVar3);
        y1.l(0, bVarG3, y1.h(d0Var2, h2Var3, jVar4, d0Var2), d0Var2, 2058660585);
        int i11 = i10 >> 3;
        d0Var2.U(1157296644);
        boolean zE = d0Var2.e(cVar);
        Object objA = d0Var2.A();
        recovered.s5.CaseComposerEmptySentinel eVar = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
        if (zE || objA == eVar) {
            objA = new NezukoMenuKt$NezukoMenuContent$2$3$3$1$1$1$1$1(cVar);
            d0Var2.e0(objA);
        }
        d0Var2.q(false);
        NezukoComponentsKt.HeaderSection((kotlin.jvm.functions.Function0) objA, aVar, d0Var2, i11 & 112);
        float f9 = 6;
        recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.d(recovered.k0.RememberSaveable(lVar, f9), d0Var2);
        z.d(null, (float) 0.8d, NezukoStateKt.getNezukoBorder(), d0Var2, 432, 1);
        float f10 = 8;
        recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.d(recovered.k0.RememberSaveable(lVar, f10), d0Var2);
        d0Var2.q(false);
        d0Var2.q(true);
        recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var2, false, false, false, true);
        d0Var2.q(false);
        d0Var2.q(false);
        o oVarB = androidx.compose.runtime.saveable.SaverScope(y1.p(), 1.0f);
        recovered.u.ArrangementSpacedAligned eVar2 = new recovered.u.ArrangementSpacedAligned(f10);
        d0Var2.U(693286680);
        v vVarA3 = recovererecovered.d.HandlerAppCompatDialogHandler0.AndroidxComposeRuntimeInternal(eVar2, androidx.compose.ui.Alignment_Companion.f6626x, d0Var2);
        d0Var2.U(-1323940314);
        androidx.compose.ui.unit.Density bVar4 = (androidx.compose.ui.unit.Density) d0Var2.k(t2Var);
        androidx.compose.ui.unit.LayoutDirection iVar4 = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(t2Var2);
        h2 h2Var4 = (h2) d0Var2.k(t2Var3);
        androidx.compose.runtime.internal.ComposableLambdaImpl bVarG4 = androidx.compose.ui.layout.a.g(oVarB);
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
        e0.G(d0Var2, vVarA3, jVar);
        e0.G(d0Var2, bVar4, jVar2);
        e0.G(d0Var2, iVar4, jVar3);
        y1.l(0, bVarG4, y1.h(d0Var2, h2Var4, jVar4, d0Var2), d0Var2, 2058660585);
        o oVarA2 = androidx.compose.ui.draw.a.a(lVar, NezukoMenuKt.NezukoMenuContent$lambda$4(j1Var) != null ? 0.05f : 1.0f);
        d0Var2.U(733328855);
        v vVarB2 = recovered.u.BoxKt.b(gVar, false, d0Var2);
        d0Var2.U(-1323940314);
        androidx.compose.ui.unit.Density bVar5 = (androidx.compose.ui.unit.Density) d0Var2.k(t2Var);
        androidx.compose.ui.unit.LayoutDirection iVar5 = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(t2Var2);
        h2 h2Var5 = (h2) d0Var2.k(t2Var3);
        androidx.compose.runtime.internal.ComposableLambdaImpl bVarG5 = androidx.compose.ui.layout.a.g(oVarA2);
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
        e0.G(d0Var2, vVarB2, jVar);
        e0.G(d0Var2, bVar5, jVar2);
        e0.G(d0Var2, iVar5, jVar3);
        y1.l(0, bVarG5, y1.h(d0Var2, h2Var5, jVar4, d0Var2), d0Var2, 2058660585);
        NezukoSidebarTab nezukoSidebarTabNezukoMenuContent$lambda$1 = NezukoMenuKt.NezukoMenuContent$lambda$1(j1Var2);
        d0Var2.U(1157296644);
        boolean zE2 = d0Var2.e(j1Var2);
        Object objA2 = d0Var2.A();
        if (zE2 || objA2 == eVar) {
            objA2 = new NezukoMenuKt$NezukoMenuContent$2$3$3$1$2$1$1$1(j1Var2);
            d0Var2.e0(objA2);
        }
        d0Var2.q(false);
        SidebarViewKt.NezukoSidebar(nezukoSidebarTabNezukoMenuContent$lambda$1, (c) objA2, null, d0Var2, 0, 4);
        d0Var2.q(false);
        d0Var2.q(true);
        d0Var2.q(false);
        d0Var2.q(false);
        o oVarG2 = z.G(z.q(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(androidx.compose.ui.draw.a.b(((b0) y1.q()).c(k0.f8888b), f.a(f9)), NezukoStateKt.getNezukoCardInner(), recovered.s0.GraphicsShapeHolderCanvas.f8414a), 1, NezukoStateKt.getNezukoBorder(), f.a(f9)), f10);
        d0Var2.U(733328855);
        v vVarB3 = recovered.u.BoxKt.b(gVar, false, d0Var2);
        d0Var2.U(-1323940314);
        androidx.compose.ui.unit.Density bVar6 = (androidx.compose.ui.unit.Density) d0Var2.k(t2Var);
        androidx.compose.ui.unit.LayoutDirection iVar6 = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(t2Var2);
        h2 h2Var6 = (h2) d0Var2.k(t2Var3);
        androidx.compose.runtime.internal.ComposableLambdaImpl bVarG6 = androidx.compose.ui.layout.a.g(oVarG2);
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
        e0.G(d0Var2, vVarB3, jVar);
        e0.G(d0Var2, bVar6, jVar2);
        e0.G(d0Var2, iVar6, jVar3);
        y1.l(0, bVarG6, y1.h(d0Var2, h2Var6, jVar4, d0Var2), d0Var2, 2058660585);
        recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.b(NezukoMenuKt.NezukoMenuContent$lambda$1(j1Var2), null, null, "SidebarTransition", recovered.q4.KBComposeRuntimeAndroidX.C(d0Var2, -163246172, new NezukoMenuKt$NezukoMenuContent$2$3$3$1$2$2$1(nezukoSettingsState, cVar, i10)), d0Var2, 27648, 6);
        recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var2, false, true, false, false);
        recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var2, false, true, false, false);
        recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var2, false, true, false, false);
    }
}
