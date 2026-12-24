// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Composer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import androidx.compose.foundation.layout.ColumnScope;
import recovered.v4.DiDalamnyaXLong;
import kotlin.Unit;

/* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.ComposableSingletons$NezukoComponentsKt$lambda-3$1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class ComposableSingletons$NezukoComponentsKt$lambda3$1 extends i implements f {
    public static final ComposableSingletons$NezukoComponentsKt$lambda3$1 INSTANCE = new ComposableSingletons$NezukoComponentsKt$lambda3$1();

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.ComposableSingletons$NezukoComponentsKt$lambda-3$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends i implements c {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return l.f10897a;
        }

        public final void invoke(boolean z) {
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.ComposableSingletons$NezukoComponentsKt$lambda-3$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends i implements c {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Number) obj).floatValue());
            return l.f10897a;
        }

        public final void invoke(float f9) {
        }
    }

    public ComposableSingletons$NezukoComponentsKt$lambda3$1() {
        super(3);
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
        NezukoComponentsKt.ToggleItem("Sample Toggle", "Toggle description", true, AnonymousClass1.INSTANCE, mVar, 3510);
        NezukoComponentsKt.PrecisionSliderItem("Position X", 350.0f, new kotlin.ranges.ClosedFloatingPointRange(0.0f, 1920.0f), 1.0f, "px", false, AnonymousClass2.INSTANCE, null, mVar, 1600566, 160);
    }
}
