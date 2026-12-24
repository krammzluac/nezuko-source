package com.nezukosamp.game.ui.widgets.nezukomenu;

import androidx.compose.ui.platform.f1;
import androidx.compose.ui.platform.h2;
import c0.d0;
import c0.e0;
import c0.m;
import e1.v;
import g1.k;
import i7.e;
import j7.h;
import j7.i;
import n0.o;
import r.y1;
import s7.z;
import u.c;
import y6.l;

/* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.ComposableSingletons$NezukoComponentsKt$lambda-4$1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class ComposableSingletons$NezukoComponentsKt$lambda4$1 extends i implements e {
    public static final ComposableSingletons$NezukoComponentsKt$lambda4$1 INSTANCE = new ComposableSingletons$NezukoComponentsKt$lambda4$1();

    public ComposableSingletons$NezukoComponentsKt$lambda4$1() {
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
        float f9 = 10;
        o oVarG = z.G(h.l(n0.l.f6638s, NezukoStateKt.getNezukoCardBg(), s0.z.f8414a), f9);
        c cVar = u.h.f8865a;
        u.e eVar = new u.e(f9);
        d0 d0Var2 = (d0) mVar;
        d0Var2.U(-483455358);
        v vVarA = u.v.a(eVar, d0Var2);
        d0Var2.U(-1323940314);
        w1.b bVar = (w1.b) d0Var2.k(f1.f973e);
        w1.i iVar = (w1.i) d0Var2.k(f1.f979k);
        h2 h2Var = (h2) d0Var2.k(f1.f984p);
        g1.m.f4551k.getClass();
        k kVar = g1.l.f4535b;
        j0.b bVarG = androidx.compose.ui.layout.a.g(oVarG);
        if (!(d0Var2.f2429a instanceof c0.e)) {
            e0.w();
            throw null;
        }
        d0Var2.W();
        if (d0Var2.L) {
            d0Var2.l(kVar);
        } else {
            d0Var2.g0();
        }
        d0Var2.f2452x = false;
        e0.G(d0Var2, vVarA, g1.l.f4538e);
        e0.G(d0Var2, bVar, g1.l.f4537d);
        e0.G(d0Var2, iVar, g1.l.f4539f);
        y1.l(0, bVarG, y1.h(d0Var2, h2Var, g1.l.f4540g, d0Var2), d0Var2, 2058660585);
        NezukoComponentsKt.HeaderSection(ComposableSingletons$NezukoComponentsKt$lambda4$1$1$1.INSTANCE, ComposableSingletons$NezukoComponentsKt$lambda4$1$1$2.INSTANCE, d0Var2, 54);
        NezukoComponentsKt.SectionCard("SAMPLE SECTION", a6.b.y(), ComposableSingletons$NezukoComponentsKt.INSTANCE.m28getLambda3$app_release(), d0Var2, 390);
        a2.a.t(d0Var2, false, true, false, false);
    }
}
