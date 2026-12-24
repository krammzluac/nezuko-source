// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Composer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import recovered.v4.DiDalamnyaXLong;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final class NezukoMenuKt$NezukoMenuContent$2$3$3$1$2$2$1 extends i implements f {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ c $onSave;
    final /* synthetic */ NezukoSettingsState $state;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NezukoSidebarTab.values().length];
            try {
                iArr[NezukoSidebarTab.DISPLAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NezukoSidebarTab.CONTROL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NezukoMenuKt$NezukoMenuContent$2$3$3$1$2$2$1(NezukoSettingsState nezukoSettingsState, c cVar, int i9) {
        super(3);
        this.$state = nezukoSettingsState;
        this.$onSave = cVar;
        this.$$dirty = i9;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((NezukoSidebarTab) obj, (m) obj2, ((Number) obj3).intValue());
        return l.f10897a;
    }

    public final void invoke(NezukoSidebarTab nezukoSidebarTab, m mVar, int i9) {
        d0 d0Var;
        androidx.appcompat.app.AppCompatDialog(nezukoSidebarTab, "sidebarTab");
        if ((i9 & 14) == 0) {
            i9 |= ((d0) mVar).e(nezukoSidebarTab) ? 4 : 2;
        }
        if ((i9 & 91) == 18) {
            d0 d0Var2 = (d0) mVar;
            if (d0Var2.x()) {
                d0Var2.P();
                return;
            }
        }
        int i10 = WhenMappings.$EnumSwitchMapping$0[nezukoSidebarTab.ordinal()];
        if (i10 == 1) {
            d0Var = (d0) mVar;
            d0Var.U(1498236949);
            NezukoSettingsState nezukoSettingsState = this.$state;
            c cVar = this.$onSave;
            int i11 = this.$$dirty;
            TabDisplayKt.DisplayCategoryPanel(nezukoSettingsState, cVar, d0Var, (i11 & 112) | (i11 & 14));
        } else if (i10 != 2) {
            d0Var = (d0) mVar;
            d0Var.U(1498237118);
        } else {
            d0Var = (d0) mVar;
            d0Var.U(1498237049);
            NezukoSettingsState nezukoSettingsState2 = this.$state;
            c cVar2 = this.$onSave;
            int i12 = this.$$dirty;
            TabControlKt.ControlCategoryPanel(nezukoSettingsState2, cVar2, d0Var, (i12 & 112) | (i12 & 14));
        }
        d0Var.q(false);
    }
}
