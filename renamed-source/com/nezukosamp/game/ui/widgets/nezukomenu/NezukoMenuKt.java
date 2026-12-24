// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import recovered.androidx.compose.ui.platform.AndroidCompositionLocalsKtHolder;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.runtime.ComposerImpl;
import recovered.c0.AndroidxComposeRuntimeCompositionLocalKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.SnapshotMutableStateImpl;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.State;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.ui.layout.MeasurePolicy;
import recovered.g1.FactoryLayoutNodeMerged;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections;
import kotlin.jvm.internal.Lambda;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import recovered.r.DpTextUnitLayoutNodeEmit;
import recovered.s0.AndroidxComposeUiGraphics;
import recovered.s0.GraphicsShapeHolderCanvas;
import recovered.u.ModifierWeightFillElement;
import recovered.u.SizeModifierKtModifierSizeWidth;
import recovered.v4.DiDalamnyaXLong;
import recovered.w.RoundedCornerShapeFactory;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final class NezukoMenuKt {
    private static final s1 LocalActiveDraggingSlider = e0.r(NezukoMenuKt$LocalActiveDraggingSlider$1.INSTANCE);
    private static final s1 LocalDraggingChanged = e0.r(NezukoMenuKt$LocalDraggingChanged$1.INSTANCE);

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenuKt$NezukoMenuContent$2, reason: invalid class name */
    public static final class AnonymousClass2 extends i implements e {
        final /* synthetic */ int $$dirty;
        final /* synthetic */ j1 $activeDraggingSlider$delegate;
        final /* synthetic */ kotlin.jvm.functions.Function0 $onClose;
        final /* synthetic */ c $onSave;
        final /* synthetic */ j1 $selectedSidebarTab$delegate;
        final /* synthetic */ NezukoSettingsState $state;
        final /* synthetic */ s2 $windowFadeAlpha$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(kotlin.jvm.functions.Function0 aVar, int i9, s2 s2Var, j1 j1Var, c cVar, j1 j1Var2, NezukoSettingsState nezukoSettingsState) {
            super(2);
            this.$onClose = aVar;
            this.$$dirty = i9;
            this.$windowFadeAlpha$delegate = s2Var;
            this.$activeDraggingSlider$delegate = j1Var;
            this.$onSave = cVar;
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
            o oVarL = h.l(recovered.k0.DisposableUnregisterSaveableEntry(), r.f8401f, z.f8414a);
            d0 d0Var2 = (d0) mVar;
            d0Var2.U(-492369756);
            Object objA = d0Var2.A();
            recovered.s5.CaseComposerEmptySentinel eVar = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
            if (objA == eVar) {
                objA = new kotlinx.coroutines.sync.MutexImpl();
                d0Var2.e0(objA);
            }
            d0Var2.q(false);
            kotlinx.coroutines.sync.MutexImpl mVar2 = (kotlinx.coroutines.sync.MutexImpl) objA;
            kotlin.jvm.functions.Function0 aVar = this.$onClose;
            d0Var2.U(1157296644);
            boolean zE = d0Var2.e(aVar);
            Object objA2 = d0Var2.A();
            if (zE || objA2 == eVar) {
                objA2 = new NezukoMenuKt$NezukoMenuContent$2$2$1(aVar);
                d0Var2.e0(objA2);
            }
            d0Var2.q(false);
            o oVarV = recovered.s7.KBCoroutinesJobChannel.v(oVarL, mVar2, null, false, null, (kotlin.jvm.functions.Function0) objA2, 28);
            g gVar = androidx.compose.ui.Alignment_Companion.f6623u;
            s2 s2Var = this.$windowFadeAlpha$delegate;
            j1 j1Var = this.$activeDraggingSlider$delegate;
            c cVar = this.$onSave;
            int i10 = this.$$dirty;
            kotlin.jvm.functions.Function0 aVar2 = this.$onClose;
            j1 j1Var2 = this.$selectedSidebarTab$delegate;
            NezukoSettingsState nezukoSettingsState = this.$state;
            d0Var2.U(733328855);
            v vVarB = recovered.u.BoxKt.b(gVar, false, d0Var2);
            d0Var2.U(-1323940314);
            androidx.compose.ui.unit.Density bVar = (androidx.compose.ui.unit.Density) d0Var2.k(f1.f973e);
            androidx.compose.ui.unit.LayoutDirection iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(f1.f979k);
            h2 h2Var = (h2) d0Var2.k(f1.f984p);
            recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
            k kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
            androidx.compose.runtime.internal.ComposableLambdaImpl bVarG = androidx.compose.ui.layout.a.g(oVarV);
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
            e0.G(d0Var2, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
            e0.G(d0Var2, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
            e0.G(d0Var2, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
            y1.l(0, bVarG, y1.h(d0Var2, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var2), d0Var2, 2058660585);
            o oVarB = androidx.compose.runtime.saveable.SaverScope(lVar, 0.8f);
            androidx.appcompat.app.AppCompatDialog(oVarB, "<this>");
            float f9 = 8;
            o oVarQ = recovered.s7.KBCoroutinesJobChannel.q(androidx.compose.ui.draw.a.e(androidx.compose.ui.draw.a.a(oVarB.c(new a0(1, 0.8f, new recovered.u.ModifierThen(1, 0.8f))), NezukoMenuKt.NezukoMenuContent$lambda$6(s2Var) < 0.2f ? 0.05f : 1.0f), 12, f.a(f9), 28), 1, r.b(NezukoStateKt.getNezukoPinkPrimary(), 0.5f), f.a(f9));
            d0Var2.U(-492369756);
            Object objA3 = d0Var2.A();
            if (objA3 == eVar) {
                objA3 = new kotlinx.coroutines.sync.MutexImpl();
                d0Var2.e0(objA3);
            }
            d0Var2.q(false);
            androidx.compose.material3.z.a(recovered.s7.KBCoroutinesJobChannel.v(oVarQ, (kotlinx.coroutines.sync.MutexImpl) objA3, null, false, null, NezukoMenuKt$NezukoMenuContent$2$3$2.INSTANCE, 28), f.a(f9), NezukoStateKt.getNezukoCardBg(), 0L, 0.0f, 0.0f, null, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var2, 1435085079, new NezukoMenuKt$NezukoMenuContent$2$3$3(j1Var, cVar, i10, aVar2, j1Var2, nezukoSettingsState)), d0Var2, 12583296, 120);
            recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var2, false, true, false, false);
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenuKt$NezukoMenuContent$3, reason: invalid class name */
    public static final class AnonymousClass3 extends i implements e {
        final /* synthetic */ int $$changed;
        final /* synthetic */ kotlin.jvm.functions.Function0 $onClose;
        final /* synthetic */ c $onSave;
        final /* synthetic */ NezukoSettingsState $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(NezukoSettingsState nezukoSettingsState, c cVar, kotlin.jvm.functions.Function0 aVar, int i9) {
            super(2);
            this.$state = nezukoSettingsState;
            this.$onSave = cVar;
            this.$onClose = aVar;
            this.$$changed = i9;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((m) obj, ((Number) obj2).intValue());
            return l.f10897a;
        }

        public final void invoke(m mVar, int i9) {
            NezukoMenuKt.NezukoMenuContent(this.$state, this.$onSave, this.$onClose, mVar, e0.H(this.$$changed | 1));
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenuKt$NezukoMenuPreview$1, reason: invalid class name */
    public static final class AnonymousClass1 extends i implements e {
        final /* synthetic */ int $$changed;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i9) {
            super(2);
            this.$$changed = i9;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((m) obj, ((Number) obj2).intValue());
            return l.f10897a;
        }

        public final void invoke(m mVar, int i9) {
            NezukoMenuKt.NezukoMenuPreview(mVar, e0.H(this.$$changed | 1));
        }
    }

    public static final void NezukoMenuContent(NezukoSettingsState nezukoSettingsState, c cVar, kotlin.jvm.functions.Function0 aVar, m mVar, int i9) {
        int i10;
        androidx.appcompat.app.AppCompatDialog(nezukoSettingsState, "state");
        androidx.appcompat.app.AppCompatDialog(cVar, "onSave");
        androidx.appcompat.app.AppCompatDialog(aVar, "onClose");
        d0 d0Var = (d0) mVar;
        d0Var.V(-830162442);
        if ((i9 & 14) == 0) {
            i10 = (d0Var.e(nezukoSettingsState) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        if ((i9 & 112) == 0) {
            i10 |= d0Var.g(cVar) ? 32 : 16;
        }
        if ((i9 & 896) == 0) {
            i10 |= d0Var.g(aVar) ? 256 : 128;
        }
        int i11 = i10;
        if ((i11 & 731) == 146 && d0Var.x()) {
            d0Var.P();
        } else {
            d0Var.U(-492369756);
            Object objA = d0Var.A();
            recovered.s5.CaseComposerEmptySentinel eVar = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
            v2 v2Var = v2.f2645a;
            if (objA == eVar) {
                objA = e0.z(NezukoSidebarTab.DISPLAY, v2Var);
                d0Var.e0(objA);
            }
            d0Var.q(false);
            j1 j1Var = (j1) objA;
            d0Var.U(-492369756);
            Object objA2 = d0Var.A();
            if (objA2 == eVar) {
                objA2 = e0.z(null, v2Var);
                d0Var.e0(objA2);
            }
            d0Var.q(false);
            j1 j1Var2 = (j1) objA2;
            s2 s2VarA = recovered.q.AnimateAsStateKt.a(NezukoMenuContent$lambda$4(j1Var2) != null ? 0.05f : 1.0f, recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(150, null, 6), "WindowFade", d0Var);
            t1[] t1VarArr = new t1[2];
            t1VarArr[0] = LocalActiveDraggingSlider.b(NezukoMenuContent$lambda$4(j1Var2));
            s1 s1Var = LocalDraggingChanged;
            d0Var.U(1157296644);
            boolean zE = d0Var.e(j1Var2);
            Object objA3 = d0Var.A();
            if (zE || objA3 == eVar) {
                objA3 = new NezukoMenuKt$NezukoMenuContent$1$1(j1Var2);
                d0Var.e0(objA3);
            }
            d0Var.q(false);
            t1VarArr[1] = s1Var.b(objA3);
            e0.a(t1VarArr, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, -711278922, new AnonymousClass2(aVar, i11, s2VarA, j1Var2, cVar, j1Var, nezukoSettingsState)), d0Var, 56);
        }
        u1 u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new AnonymousClass3(nezukoSettingsState, cVar, aVar, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NezukoSidebarTab NezukoMenuContent$lambda$1(j1 j1Var) {
        return (NezukoSidebarTab) j1Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NezukoMenuContent$lambda$2(j1 j1Var, NezukoSidebarTab nezukoSidebarTab) {
        ((n2) j1Var).a(nezukoSidebarTab);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String NezukoMenuContent$lambda$4(j1 j1Var) {
        return (String) j1Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NezukoMenuContent$lambda$5(j1 j1Var, String str) {
        ((n2) j1Var).a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float NezukoMenuContent$lambda$6(s2 s2Var) {
        return ((Number) s2Var.getValue()).floatValue();
    }

    public static final void NezukoMenuPreview(m mVar, int i9) {
        d0 d0Var = (d0) mVar;
        d0Var.V(721462970);
        if (i9 == 0 && d0Var.x()) {
            d0Var.P();
        } else {
            NezukoStateKt.NezukoTheme(ComposableSingletons$NezukoMenuKt.INSTANCE.m32getLambda1$app_release(), d0Var, 6);
        }
        u1 u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new AnonymousClass1(i9);
    }

    public static final s1 getLocalActiveDraggingSlider() {
        return LocalActiveDraggingSlider;
    }

    public static final s1 getLocalDraggingChanged() {
        return LocalDraggingChanged;
    }
}
