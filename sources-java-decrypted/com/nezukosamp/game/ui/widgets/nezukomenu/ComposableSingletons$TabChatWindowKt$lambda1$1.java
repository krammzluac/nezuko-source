package com.nezukosamp.game.ui.widgets.nezukomenu;

import androidx.compose.ui.platform.f1;
import androidx.compose.ui.platform.h2;
import c0.d0;
import c0.e0;
import c0.m;
import c0.t2;
import e1.v;
import g1.j;
import g1.k;
import i7.e;
import j7.h;
import j7.i;
import n0.o;
import r.y1;
import s7.z;
import u.c;
import y6.l;

/* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.ComposableSingletons$TabChatWindowKt$lambda-1$1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class ComposableSingletons$TabChatWindowKt$lambda1$1 extends i implements e {
    public static final ComposableSingletons$TabChatWindowKt$lambda1$1 INSTANCE = new ComposableSingletons$TabChatWindowKt$lambda1$1();

    public ComposableSingletons$TabChatWindowKt$lambda1$1() {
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
        n0.l lVar = n0.l.f6638s;
        o oVarG = z.G(h.l(lVar, NezukoStateKt.getNezukoCardInner(), s0.z.f8414a), 10);
        d0 d0Var2 = (d0) mVar;
        d0Var2.U(733328855);
        v vVarB = u.o.b(n0.a.f6621s, false, d0Var2);
        d0Var2.U(-1323940314);
        t2 t2Var = f1.f973e;
        w1.b bVar = (w1.b) d0Var2.k(t2Var);
        t2 t2Var2 = f1.f979k;
        w1.i iVar = (w1.i) d0Var2.k(t2Var2);
        t2 t2Var3 = f1.f984p;
        h2 h2Var = (h2) d0Var2.k(t2Var3);
        g1.m.f4551k.getClass();
        k kVar = g1.l.f4535b;
        j0.b bVarG = androidx.compose.ui.layout.a.g(oVarG);
        boolean z = d0Var2.f2429a instanceof c0.e;
        if (!z) {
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
        j jVar = g1.l.f4538e;
        e0.G(d0Var2, vVarB, jVar);
        j jVar2 = g1.l.f4537d;
        e0.G(d0Var2, bVar, jVar2);
        j jVar3 = g1.l.f4539f;
        e0.G(d0Var2, iVar, jVar3);
        j jVar4 = g1.l.f4540g;
        y1.l(0, bVarG, y1.h(d0Var2, h2Var, jVar4, d0Var2), d0Var2, 2058660585);
        c cVar = u.h.f8865a;
        u.e eVar = new u.e(8);
        d0Var2.U(-483455358);
        v vVarA = u.v.a(eVar, d0Var2);
        d0Var2.U(-1323940314);
        w1.b bVar2 = (w1.b) d0Var2.k(t2Var);
        w1.i iVar2 = (w1.i) d0Var2.k(t2Var2);
        h2 h2Var2 = (h2) d0Var2.k(t2Var3);
        j0.b bVarG2 = androidx.compose.ui.layout.a.g(lVar);
        if (!z) {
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
        e0.G(d0Var2, vVarA, jVar);
        e0.G(d0Var2, bVar2, jVar2);
        e0.G(d0Var2, iVar2, jVar3);
        bVarG2.invoke(y1.h(d0Var2, h2Var2, jVar4, d0Var2), d0Var2, 0);
        d0Var2.U(2058660585);
        TabChatWindowKt.ChatTabContent(new NezukoSettingsState(0, false, false, false, false, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 4095, null), ComposableSingletons$TabChatWindowKt$lambda1$1$1$1$1.INSTANCE, d0Var2, 48);
        a2.a.t(d0Var2, false, true, false, false);
        a2.a.t(d0Var2, false, true, false, false);
    }
}
