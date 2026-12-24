// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import recovered.v4.DiDalamnyaXLong;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final class NezukoMenuKt$LocalDraggingChanged$1 extends i implements kotlin.jvm.functions.Function0 {
    public static final NezukoMenuKt$LocalDraggingChanged$1 INSTANCE = new NezukoMenuKt$LocalDraggingChanged$1();

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenuKt$LocalDraggingChanged$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends i implements e {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((String) obj, ((Boolean) obj2).booleanValue());
            return l.f10897a;
        }

        public final void invoke(String str, boolean z) {
            androidx.appcompat.app.AppCompatDialog(str, "<anonymous parameter 0>");
        }
    }

    public NezukoMenuKt$LocalDraggingChanged$1() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final e invoke() {
        return AnonymousClass1.INSTANCE;
    }
}
