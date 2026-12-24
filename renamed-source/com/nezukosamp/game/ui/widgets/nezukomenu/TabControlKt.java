// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import androidx.compose.runtime.ComposerImpl;
import recovered.c0.AndroidxComposeRuntimeCompositionLocalKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.State;
import androidx.compose.runtime.RecomposeScopeImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import androidx.compose.foundation.layout.ColumnScope;
import recovered.v4.DiDalamnyaXLong;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final class TabControlKt {

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.TabControlKt$ControlCategoryPanel$1, reason: invalid class name */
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
            boolean fastJigglePC = TabControlKt.ControlCategoryPanel$lambda$0(this.$currentState$delegate).getFastJigglePC();
            c cVar = this.$onSave;
            s2 s2Var = this.$currentState$delegate;
            d0 d0Var2 = (d0) mVar;
            d0Var2.U(511388516);
            boolean zE = d0Var2.e(cVar) | d0Var2.e(s2Var);
            Object objA = d0Var2.A();
            if (zE || objA == recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s) {
                objA = new TabControlKt$ControlCategoryPanel$1$1$1(cVar, s2Var);
                d0Var2.e0(objA);
            }
            d0Var2.q(false);
            NezukoComponentsKt.ToggleItem("Jiggle PC", "Increases pc jiggle", fastJigglePC, (c) objA, d0Var2, 54);
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.TabControlKt$ControlCategoryPanel$2, reason: invalid class name */
    public static final class AnonymousClass2 extends i implements e {
        final /* synthetic */ int $$changed;
        final /* synthetic */ c $onSave;
        final /* synthetic */ NezukoSettingsState $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(NezukoSettingsState nezukoSettingsState, c cVar, int i9) {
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
            TabControlKt.ControlCategoryPanel(this.$state, this.$onSave, mVar, e0.H(this.$$changed | 1));
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.TabControlKt$ControlCategoryPanelPreview$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00121 extends i implements e {
        final /* synthetic */ int $$changed;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00121(int i9) {
            super(2);
            this.$$changed = i9;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((m) obj, ((Number) obj2).intValue());
            return l.f10897a;
        }

        public final void invoke(m mVar, int i9) {
            TabControlKt.ControlCategoryPanelPreview(mVar, e0.H(this.$$changed | 1));
        }
    }

    public static final void ControlCategoryPanel(NezukoSettingsState nezukoSettingsState, c cVar, m mVar, int i9) {
        int i10;
        androidx.appcompat.app.AppCompatDialog(nezukoSettingsState, "state");
        androidx.appcompat.app.AppCompatDialog(cVar, "onSave");
        d0 d0Var = (d0) mVar;
        d0Var.V(214068504);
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
            NezukoComponentsKt.SectionCard("Gameplay", recovererecovered.d.AndroidxAppcompatAppAlertDialog8.DatabindingParcelZipOkHttp.m(), recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, -1959620864, new AnonymousClass1(cVar, e0.C(nezukoSettingsState, d0Var), i10)), d0Var, 390);
        }
        u1 u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new AnonymousClass2(nezukoSettingsState, cVar, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NezukoSettingsState ControlCategoryPanel$lambda$0(s2 s2Var) {
        return (NezukoSettingsState) s2Var.getValue();
    }

    public static final void ControlCategoryPanelPreview(m mVar, int i9) {
        d0 d0Var = (d0) mVar;
        d0Var.V(-1520903525);
        if (i9 == 0 && d0Var.x()) {
            d0Var.P();
        } else {
            NezukoStateKt.NezukoTheme(ComposableSingletons$TabControlKt.INSTANCE.m36getLambda1$app_release(), d0Var, 6);
        }
        u1 u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new C00121(i9);
    }
}
