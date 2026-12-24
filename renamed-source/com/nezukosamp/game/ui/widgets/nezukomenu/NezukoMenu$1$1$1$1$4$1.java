// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.SnapshotMutableStateImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import androidx.compose.animation.AnimatedVisibilityScope;
import recovered.v4.DiDalamnyaXLong;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final class NezukoMenu$1$1$1$1$4$1 extends i implements f {
    final /* synthetic */ NezukoMenu this$0;

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu$1$1$1$1$4$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends i implements c {
        final /* synthetic */ NezukoMenu this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(NezukoMenu nezukoMenu) {
            super(1);
            this.this$0 = nezukoMenu;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((NezukoSettingsState) obj);
            return l.f10897a;
        }

        public final void invoke(NezukoSettingsState nezukoSettingsState) {
            androidx.appcompat.app.AppCompatDialog(nezukoSettingsState, "updatedState");
            ((n2) this.this$0.getCurrentState()).a(nezukoSettingsState);
            NezukoMenuListener nezukoMenuListener = this.this$0.listener;
            if (nezukoMenuListener != null) {
                nezukoMenuListener.onSettingsSaved(nezukoSettingsState);
            }
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu$1$1$1$1$4$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends i implements kotlin.jvm.functions.Function0 {
        final /* synthetic */ NezukoMenu this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(NezukoMenu nezukoMenu) {
            super(0);
            this.this$0 = nezukoMenu;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m48invoke();
            return l.f10897a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m48invoke() {
            this.this$0.hide();
            NezukoMenuListener nezukoMenuListener = this.this$0.listener;
            if (nezukoMenuListener != null) {
                nezukoMenuListener.onMenuClosed();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NezukoMenu$1$1$1$1$4$1(NezukoMenu nezukoMenu) {
        super(3);
        this.this$0 = nezukoMenu;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((k) obj, (m) obj2, ((Number) obj3).intValue());
        return l.f10897a;
    }

    public final void invoke(k kVar, m mVar, int i9) {
        androidx.appcompat.app.AppCompatDialog(kVar, "$this$AnimatedVisibility");
        NezukoMenuKt.NezukoMenuContent((NezukoSettingsState) ((n2) this.this$0.getCurrentState()).getValue(), new AnonymousClass1(this.this$0), new AnonymousClass2(this.this$0), mVar, 0);
    }
}
