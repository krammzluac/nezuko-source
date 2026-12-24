// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import recovered.androidx.compose.ui.platform.AndroidCompositionLocalsKtHolder;
import recovered.androidx.compose.ui.platform.MergedPlatform;
import androidx.compose.runtime.ComposerImpl;
import recovered.c0.AndroidxComposeRuntimeCompositionLocalKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.DisposableEffectImpl;
import androidx.compose.ui.layout.MeasurePolicy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import java.util.Arrays;
import recovered.k0.LocalSaveableStateRegistry;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Modifier;
import recovered.r.ScrollRemember;
import recovered.r.ModifierVerticalScrollComposed;
import androidx.compose.foundation.ScrollState;
import recovered.r.DpTextUnitLayoutNodeEmit;
import recovered.s5.CaseComposerEmptySentinel;
import recovered.u.SizeModifierKtModifierSizeWidth;
import recovered.v4.DiDalamnyaXLong;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final class TabDisplayKt$DisplayCategoryPanel$1$2$1 extends i implements f {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ c $onSave;
    final /* synthetic */ NezukoSettingsState $state;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DisplaySubTab.values().length];
            try {
                iArr[DisplaySubTab.GENERAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DisplaySubTab.CHAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DisplaySubTab.VOICE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabDisplayKt$DisplayCategoryPanel$1$2$1(NezukoSettingsState nezukoSettingsState, c cVar, int i9) {
        super(3);
        this.$state = nezukoSettingsState;
        this.$onSave = cVar;
        this.$$dirty = i9;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((DisplaySubTab) obj, (m) obj2, ((Number) obj3).intValue());
        return l.f10897a;
    }

    public final void invoke(DisplaySubTab displaySubTab, m mVar, int i9) {
        Object objC;
        androidx.appcompat.app.AppCompatDialog(displaySubTab, "subTab");
        if ((((i9 & 14) == 0 ? i9 | (((d0) mVar).e(displaySubTab) ? 4 : 2) : i9) & 91) == 18) {
            d0 d0Var = (d0) mVar;
            if (d0Var.x()) {
                d0Var.P();
                return;
            }
        }
        o oVarA = recovered.k0.DisposableUnregisterSaveableEntry();
        d0 d0Var2 = (d0) mVar;
        d0Var2.U(-1464256199);
        Object[] objArr = new Object[0];
        k kVar = j2.f7626i;
        d0Var2.U(1157296644);
        boolean zE = d0Var2.e(0);
        Object objA = d0Var2.A();
        e eVar = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
        if (zE || objA == eVar) {
            objA = new c2(0);
            d0Var2.e0(objA);
        }
        d0Var2.q(false);
        kotlin.jvm.functions.Function0 aVar = (kotlin.jvm.functions.Function0) objA;
        androidx.appcompat.app.AppCompatDialog(aVar, "init");
        d0Var2.U(441892779);
        d0Var2.U(1059366469);
        int i10 = d0Var2.M;
        d.q(36);
        String string = Integer.toString(i10, 36);
        d.l(string, "toString(this, checkRadix(radix))");
        d0Var2.q(false);
        d.k(kVar, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>");
        androidx.compose.runtime.saveable.SaveableStateRegistry dVar = (androidx.compose.runtime.saveable.SaveableStateRegistry) d0Var2.k(h.f5748a);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 0);
        d0Var2.U(-568225417);
        boolean zE2 = false;
        for (Object obj : objArrCopyOf) {
            zE2 |= d0Var2.e(obj);
        }
        Object objA2 = d0Var2.A();
        if (zE2 || objA2 == eVar) {
            objA2 = (dVar == null || (objC = dVar.c(string)) == null) ? null : kVar.f5752b.invoke(objC);
            if (objA2 == null) {
                objA2 = aVar.invoke();
            }
            d0Var2.e0(objA2);
        }
        d0Var2.q(false);
        if (dVar != null) {
            q.a aVar2 = new q.a(dVar, string, e0.C(kVar, d0Var2), e0.C(objA2, d0Var2), 2);
            d0Var2.U(1429097729);
            d0Var2.U(511388516);
            boolean zE3 = d0Var2.e(dVar) | d0Var2.e(string);
            Object objA3 = d0Var2.A();
            if (zE3 || objA3 == eVar) {
                d0Var2.e0(new u0(aVar2));
            }
            d0Var2.q(false);
            d0Var2.q(false);
        }
        d0Var2.q(false);
        j2 j2Var = (j2) objA2;
        d0Var2.q(false);
        androidx.appcompat.app.AppCompatDialog(j2Var, "state");
        o oVarM = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVarA, t.M, new h2(j2Var, 0, false, true));
        recovered.u.ArrangementStart cVar = recovered.u.AndroidxComposeFoundationLayout.f8865a;
        recovered.u.ArrangementSpacedAligned eVar2 = new recovered.u.ArrangementSpacedAligned(8);
        NezukoSettingsState nezukoSettingsState = this.$state;
        c cVar2 = this.$onSave;
        int i11 = this.$$dirty;
        d0Var2.U(-483455358);
        v vVarA = recovered.u.ColumnKt.a(eVar2, d0Var2);
        d0Var2.U(-1323940314);
        androidx.compose.ui.unit.Density bVar = (androidx.compose.ui.unit.Density) d0Var2.k(f1.f973e);
        androidx.compose.ui.unit.LayoutDirection iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(f1.f979k);
        androidx.compose.ui.platform.ViewConfiguration h2Var = (androidx.compose.ui.platform.ViewConfiguration) d0Var2.k(f1.f984p);
        recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
        recovered.g1.FactoryLayoutNodeMerged kVar2 = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
        androidx.compose.runtime.internal.ComposableLambdaImpl bVarG = androidx.compose.ui.layout.a.g(oVarM);
        if (!(d0Var2.f2429a instanceof androidx.compose.runtime.Applier)) {
            e0.w();
            throw r15;
        }
        d0Var2.W();
        if (d0Var2.L) {
            d0Var2.l(kVar2);
        } else {
            d0Var2.g0();
        }
        d0Var2.f2452x = false;
        e0.G(d0Var2, vVarA, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
        e0.G(d0Var2, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
        e0.G(d0Var2, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
        y1.l(0, bVarG, y1.h(d0Var2, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var2), d0Var2, 2058660585);
        int i12 = WhenMappings.$EnumSwitchMapping$0[displaySubTab.ordinal()];
        if (i12 == 1) {
            d0Var2.U(127731147);
            TabDisplayKt.GeneralSubTabContent(nezukoSettingsState, cVar2, d0Var2, (i11 & 14) | (i11 & 112));
        } else if (i12 == 2) {
            d0Var2.U(127731229);
            TabChatWindowKt.ChatTabContent(nezukoSettingsState, cVar2, d0Var2, (i11 & 14) | (i11 & 112));
        } else if (i12 != 3) {
            d0Var2.U(127731358);
        } else {
            d0Var2.U(127731306);
            TabVoiceChatKt.VoiceTabContent(nezukoSettingsState, cVar2, d0Var2, (i11 & 14) | (i11 & 112));
        }
        d0Var2.q(false);
        recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var2, false, true, false, false);
    }
}
