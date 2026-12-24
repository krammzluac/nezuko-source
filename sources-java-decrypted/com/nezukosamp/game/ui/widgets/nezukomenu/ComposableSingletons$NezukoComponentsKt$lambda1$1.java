package com.nezukosamp.game.ui.widgets.nezukomenu;

import androidx.compose.material3.n;
import c0.d0;
import c0.m;
import c0.r1;
import i7.e;
import j7.i;
import s0.g0;
import s0.r;
import s4.h;
import u.k0;
import w0.b1;
import w0.d;
import y6.l;

/* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.ComposableSingletons$NezukoComponentsKt$lambda-1$1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class ComposableSingletons$NezukoComponentsKt$lambda1$1 extends i implements e {
    public static final ComposableSingletons$NezukoComponentsKt$lambda1$1 INSTANCE = new ComposableSingletons$NezukoComponentsKt$lambda1$1();

    public ComposableSingletons$NezukoComponentsKt$lambda1$1() {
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
        w0.e eVarB = h.f8499l;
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
        n.b(eVarB, "Reset", k0.d(n0.l.f6638s, 15), NezukoStateKt.getNezukoPinkLight(), mVar, 3504, 0);
    }
}
