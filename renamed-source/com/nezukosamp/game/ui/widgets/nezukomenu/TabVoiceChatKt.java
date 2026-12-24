// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import androidx.compose.runtime.ComposerImpl;
import recovered.c0.AndroidxComposeRuntimeCompositionLocalKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.State;
import androidx.compose.runtime.RecomposeScopeImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections;
import kotlin.jvm.internal.Lambda;
import java.util.List;
import recovered.s5.CaseComposerEmptySentinel;
import recovered.u.SizeModifierKtModifierSizeWidth;
import androidx.compose.foundation.layout.ColumnScope;
import recovered.v4.DiDalamnyaXLong;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final class TabVoiceChatKt {

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.TabVoiceChatKt$VoiceTabContent$1, reason: invalid class name */
    public static final class AnonymousClass1 extends i implements f {
        final /* synthetic */ int $$dirty;
        final /* synthetic */ s2 $currentState$delegate;
        final /* synthetic */ c $onSave;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(c cVar, s2 s2Var, int i9) {
            super(3);
            this.$onSave = cVar;
            this.$currentState$delegate = s2Var;
            this.$$dirty = i9;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((w) obj, (m) obj2, ((Number) obj3).intValue());
            return l.f10897a;
        }

        public final void invoke(w wVar, m mVar, int i9) {
            androidx.appcompat.app.AppCompatDialog(wVar, "$this$SectionCard");
            if ((i9 & 81) == 16) {
                d0 d0Var = (d0) mVar;
                if (d0Var.x()) {
                    d0Var.P();
                    return;
                }
            }
            h.d(recovered.k0.RememberSaveable(recovered.n0.AndroidxComposeUiModifier.f6638s, 4), mVar);
            List listU = d.U("Hold", "Toggle");
            int voiceMode = TabVoiceChatKt.VoiceTabContent$lambda$0(this.$currentState$delegate).getVoiceMode();
            c cVar = this.$onSave;
            s2 s2Var = this.$currentState$delegate;
            d0 d0Var2 = (d0) mVar;
            d0Var2.U(511388516);
            boolean zE = d0Var2.e(cVar) | d0Var2.e(s2Var);
            Object objA = d0Var2.A();
            if (zE || objA == recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s) {
                objA = new TabVoiceChatKt$VoiceTabContent$1$1$1(cVar, s2Var);
                d0Var2.e0(objA);
            }
            d0Var2.q(false);
            NezukoComponentsKt.AspectRatioSelector(listU, voiceMode, (c) objA, d0Var2, 6);
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.TabVoiceChatKt$VoiceTabContent$2, reason: invalid class name */
    public static final class AnonymousClass2 extends i implements f {
        final /* synthetic */ int $$dirty;
        final /* synthetic */ s2 $currentState$delegate;
        final /* synthetic */ c $onSave;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(c cVar, s2 s2Var, int i9) {
            super(3);
            this.$onSave = cVar;
            this.$currentState$delegate = s2Var;
            this.$$dirty = i9;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((w) obj, (m) obj2, ((Number) obj3).intValue());
            return l.f10897a;
        }

        public final void invoke(w wVar, m mVar, int i9) {
            androidx.appcompat.app.AppCompatDialog(wVar, "$this$SectionCard");
            if ((i9 & 81) == 16) {
                d0 d0Var = (d0) mVar;
                if (d0Var.x()) {
                    d0Var.P();
                    return;
                }
            }
            float voicePosX = TabVoiceChatKt.VoiceTabContent$lambda$0(this.$currentState$delegate).getVoicePosX();
            kotlin.ranges.ClosedFloatingPointRange aVar = new kotlin.ranges.ClosedFloatingPointRange(0.0f, 1920.0f);
            c cVar = this.$onSave;
            s2 s2Var = this.$currentState$delegate;
            d0 d0Var2 = (d0) mVar;
            d0Var2.U(511388516);
            boolean zE = d0Var2.e(cVar) | d0Var2.e(s2Var);
            Object objA = d0Var2.A();
            e eVar = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
            if (zE || objA == eVar) {
                objA = new TabVoiceChatKt$VoiceTabContent$2$1$1(cVar, s2Var);
                d0Var2.e0(objA);
            }
            d0Var2.q(false);
            NezukoComponentsKt.PrecisionSliderItem("Position X", voicePosX, aVar, 1.0f, "px", false, (c) objA, null, d0Var2, 27654, 160);
            recovered.n0.AndroidxComposeUiModifier lVar = recovered.n0.AndroidxComposeUiModifier.f6638s;
            float f9 = 2;
            h.d(recovered.k0.RememberSaveable(lVar, f9), d0Var2);
            float voicePosY = TabVoiceChatKt.VoiceTabContent$lambda$0(this.$currentState$delegate).getVoicePosY();
            kotlin.ranges.ClosedFloatingPointRange aVar2 = new kotlin.ranges.ClosedFloatingPointRange(0.0f, 1080.0f);
            c cVar2 = this.$onSave;
            s2 s2Var2 = this.$currentState$delegate;
            d0Var2.U(511388516);
            boolean zE2 = d0Var2.e(cVar2) | d0Var2.e(s2Var2);
            Object objA2 = d0Var2.A();
            if (zE2 || objA2 == eVar) {
                objA2 = new TabVoiceChatKt$VoiceTabContent$2$2$1(cVar2, s2Var2);
                d0Var2.e0(objA2);
            }
            d0Var2.q(false);
            NezukoComponentsKt.PrecisionSliderItem("Position Y", voicePosY, aVar2, 1.0f, "px", false, (c) objA2, null, d0Var2, 27654, 160);
            h.d(recovered.k0.RememberSaveable(lVar, f9), d0Var2);
            float voiceScale = TabVoiceChatKt.VoiceTabContent$lambda$0(this.$currentState$delegate).getVoiceScale();
            kotlin.ranges.ClosedFloatingPointRange aVar3 = new kotlin.ranges.ClosedFloatingPointRange(0.5f, 2.5f);
            c cVar3 = this.$onSave;
            s2 s2Var3 = this.$currentState$delegate;
            d0Var2.U(511388516);
            boolean zE3 = d0Var2.e(cVar3) | d0Var2.e(s2Var3);
            Object objA3 = d0Var2.A();
            if (zE3 || objA3 == eVar) {
                objA3 = new TabVoiceChatKt$VoiceTabContent$2$3$1(cVar3, s2Var3);
                d0Var2.e0(objA3);
            }
            d0Var2.q(false);
            NezukoComponentsKt.PrecisionSliderItem("Icon Scale", voiceScale, aVar3, 0.05f, "x", true, (c) objA3, null, d0Var2, 224262, 128);
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.TabVoiceChatKt$VoiceTabContent$3, reason: invalid class name */
    public static final class AnonymousClass3 extends i implements kotlin.jvm.functions.Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ c $onSave;
        final /* synthetic */ NezukoSettingsState $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(NezukoSettingsState nezukoSettingsState, c cVar, int i9) {
            super(2);
            this.$state = nezukoSettingsState;
            this.$onSave = cVar;
            this.$$changed = i9;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((m) obj, ((Number) obj2).intValue());
            return l.f10897a;
        }

        public final void invoke(m mVar, int i9) {
            TabVoiceChatKt.VoiceTabContent(this.$state, this.$onSave, mVar, e0.H(this.$$changed | 1));
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.TabVoiceChatKt$VoiceTabContentPreview$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00151 extends i implements kotlin.jvm.functions.Function2 {
        final /* synthetic */ int $$changed;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00151(int i9) {
            super(2);
            this.$$changed = i9;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((m) obj, ((Number) obj2).intValue());
            return l.f10897a;
        }

        public final void invoke(m mVar, int i9) {
            TabVoiceChatKt.VoiceTabContentPreview(mVar, e0.H(this.$$changed | 1));
        }
    }

    public static final void VoiceTabContent(NezukoSettingsState nezukoSettingsState, c cVar, m mVar, int i9) {
        int i10;
        androidx.appcompat.app.AppCompatDialog(nezukoSettingsState, "state");
        androidx.appcompat.app.AppCompatDialog(cVar, "onSave");
        d0 d0Var = (d0) mVar;
        d0Var.V(-1202008068);
        if ((i9 & 14) == 0) {
            i10 = (d0Var.e(nezukoSettingsState) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        if ((i9 & 112) == 0) {
            i10 |= d0Var.g(cVar) ? 32 : 16;
        }
        if ((i10 & 91) == 18 && d0Var.x()) {
            d0Var.P();
        } else {
            j1 j1VarC = e0.C(nezukoSettingsState, d0Var);
            NezukoComponentsKt.SectionCard("Voice Activation", recovered.a6.OkHttpHeadersComposeText.y(), recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, -911722732, new AnonymousClass1(cVar, j1VarC, i10)), d0Var, 390);
            NezukoComponentsKt.SectionCard("Voice Position & Scale", recovered.q4.KBComposeRuntimeAndroidX.R(), recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, 350668235, new AnonymousClass2(cVar, j1VarC, i10)), d0Var, 390);
        }
        u1 u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new AnonymousClass3(nezukoSettingsState, cVar, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NezukoSettingsState VoiceTabContent$lambda$0(s2 s2Var) {
        return (NezukoSettingsState) s2Var.getValue();
    }

    public static final void VoiceTabContentPreview(m mVar, int i9) {
        d0 d0Var = (d0) mVar;
        d0Var.V(486054783);
        if (i9 == 0 && d0Var.x()) {
            d0Var.P();
        } else {
            NezukoStateKt.NezukoTheme(ComposableSingletons$TabVoiceChatKt.INSTANCE.m38getLambda1$app_release(), d0Var, 6);
        }
        u1 u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new C00151(i9);
    }
}
