package com.nezukosamp.game.ui.widgets.nezukomenu;

import androidx.compose.material3.n;
import c0.d0;
import c0.m;
import c0.r1;
import i7.e;
import j7.i;
import s0.g0;
import s0.r;
import u.k0;
import w0.b1;
import w0.d;
import y6.l;

/* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.ComposableSingletons$NezukoComponentsKt$lambda-2$1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class ComposableSingletons$NezukoComponentsKt$lambda2$1 extends i implements e {
    public static final ComposableSingletons$NezukoComponentsKt$lambda2$1 INSTANCE = new ComposableSingletons$NezukoComponentsKt$lambda2$1();

    public ComposableSingletons$NezukoComponentsKt$lambda2$1() {
        super(2);
    }

    @Override // i7.e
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
        w0.e eVarB = a6.b.f331a;
        if (eVarB == null) {
            d dVar = new d("Filled.Close");
            int i10 = b1.f9434a;
            g0 g0Var = new g0(r.f8397b);
            r1 r1Var = new r1(0);
            r1Var.i(19.0f, 6.41f);
            r1Var.g(17.59f, 5.0f);
            r1Var.g(12.0f, 10.59f);
            r1Var.g(6.41f, 5.0f);
            r1Var.g(5.0f, 6.41f);
            r1Var.g(10.59f, 12.0f);
            r1Var.g(5.0f, 17.59f);
            r1Var.g(6.41f, 19.0f);
            r1Var.g(12.0f, 13.41f);
            r1Var.g(17.59f, 19.0f);
            r1Var.g(19.0f, 17.59f);
            r1Var.g(13.41f, 12.0f);
            r1Var.b();
            d.a(dVar, r1Var.f2607a, g0Var);
            eVarB = dVar.b();
            a6.b.f331a = eVarB;
        }
        n.b(eVarB, "Close", k0.d(n0.l.f6638s, 15), NezukoStateKt.getNezukoPinkPrimary(), mVar, 3504, 0);
    }
}
