// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import recovered.androidx.compose.material3.IconKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Composer;
import recovered.c0.PathBuilderVector;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import androidx.compose.ui.graphics.SolidColor;
import recovered.s0.AndroidxComposeUiGraphics;
import recovered.s4.ComposeUnitParcelFirebase;
import recovered.u.SizeModifierKtModifierSizeWidth;
import recovered.w0.VectorStatikKosong;
import recovered.w0.ImageVectorBuilder;
import kotlin.Unit;

/* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.ComposableSingletons$NezukoComponentsKt$lambda-1$1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class ComposableSingletons$NezukoComponentsKt$lambda1$1 extends i implements e {
    public static final ComposableSingletons$NezukoComponentsKt$lambda1$1 INSTANCE = new ComposableSingletons$NezukoComponentsKt$lambda1$1();

    public ComposableSingletons$NezukoComponentsKt$lambda1$1() {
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
        androidx.compose.ui.graphics.vector.ImageVector eVarB = h.f8499l;
        if (eVarB == null) {
            d dVar = new d("Filled.Refresh");
            int i10 = b1.f9434a;
            g0 g0Var = new g0(r.f8397b);
            r1 r1Var = new r1(0);
            r1Var.i(17.65f, 6.35f);
            r1Var.c(16.2f, 4.9f, 14.21f, 4.0f, 12.0f, 4.0f);
            r1Var.d(-4.42f, 0.0f, -7.99f, 3.58f, -7.99f, 8.0f);
            r1Var.j(3.57f, 8.0f, 7.99f, 8.0f);
            r1Var.d(3.73f, 0.0f, 6.84f, -2.55f, 7.73f, -6.0f);
            r1Var.f(-2.08f);
            r1Var.d(-0.82f, 2.33f, -3.04f, 4.0f, -5.65f, 4.0f);
            r1Var.d(-3.31f, 0.0f, -6.0f, -2.69f, -6.0f, -6.0f);
            r1Var.j(2.69f, -6.0f, 6.0f, -6.0f);
            r1Var.d(1.66f, 0.0f, 3.14f, 0.69f, 4.22f, 1.78f);
            r1Var.g(13.0f, 11.0f);
            r1Var.f(7.0f);
            r1Var.l(4.0f);
            r1Var.h(-2.35f, 2.35f);
            r1Var.b();
            d.a(dVar, r1Var.f2607a, g0Var);
            eVarB = dVar.b();
            h.f8499l = eVarB;
        }
        n.b(eVarB, "Reset", androidx.compose.runtime.saveable.SaveableStateRegistry(recovered.n0.AndroidxComposeUiModifier.f6638s, 15), NezukoStateKt.getNezukoPinkLight(), mVar, 3504, 0);
    }
}
