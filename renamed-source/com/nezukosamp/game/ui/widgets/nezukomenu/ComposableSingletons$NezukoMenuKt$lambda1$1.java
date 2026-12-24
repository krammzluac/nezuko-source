// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Composer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import recovered.v4.DiDalamnyaXLong;
import kotlin.Unit;

/* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.ComposableSingletons$NezukoMenuKt$lambda-1$1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class ComposableSingletons$NezukoMenuKt$lambda1$1 extends i implements e {
    public static final ComposableSingletons$NezukoMenuKt$lambda1$1 INSTANCE = new ComposableSingletons$NezukoMenuKt$lambda1$1();

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.ComposableSingletons$NezukoMenuKt$lambda-1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends i implements c {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((NezukoSettingsState) obj);
            return l.f10897a;
        }

        public final void invoke(NezukoSettingsState nezukoSettingsState) {
            androidx.appcompat.app.AppCompatDialog(nezukoSettingsState, "it");
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.ComposableSingletons$NezukoMenuKt$lambda-1$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends i implements kotlin.jvm.functions.Function0 {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m33invoke();
            return l.f10897a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m33invoke() {
        }
    }

    public ComposableSingletons$NezukoMenuKt$lambda1$1() {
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
        NezukoMenuKt.NezukoMenuContent(new NezukoSettingsState(0, false, false, false, false, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 4095, null), AnonymousClass1.INSTANCE, AnonymousClass2.INSTANCE, mVar, 432);
    }
}
