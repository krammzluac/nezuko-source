package com.nezukosamp.game.ui.widgets.nezukomenu;

import androidx.compose.ui.platform.f1;
import androidx.compose.ui.platform.h2;
import c0.d0;
import c0.e0;
import c0.j1;
import c0.m;
import c0.t2;
import e1.v;
import g1.j;
import g1.k;
import i7.c;
import i7.e;
import j7.i;
import n0.g;
import n0.o;
import r.y1;
import s7.z;
import u.b0;
import u.h;
import u.j0;
import u.k0;
import w.f;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
public final class NezukoMenuKt$NezukoMenuContent$2$3$3 extends i implements e {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ j1 $activeDraggingSlider$delegate;
    final /* synthetic */ i7.a $onClose;
    final /* synthetic */ c $onSave;
    final /* synthetic */ j1 $selectedSidebarTab$delegate;
    final /* synthetic */ NezukoSettingsState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NezukoMenuKt$NezukoMenuContent$2$3$3(j1 j1Var, c cVar, int i9, i7.a aVar, j1 j1Var2, NezukoSettingsState nezukoSettingsState) {
        super(2);
        this.$activeDraggingSlider$delegate = j1Var;
        this.$onSave = cVar;
        this.$$dirty = i9;
        this.$onClose = aVar;
        this.$selectedSidebarTab$delegate = j1Var2;
        this.$state = nezukoSettingsState;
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
        o oVarG = z.G(k0.a(), 10);
        j1 j1Var = this.$activeDraggingSlider$delegate;
        c cVar = this.$onSave;
        int i10 = this.$$dirty;
        i7.a aVar = this.$onClose;
        j1 j1Var2 = this.$selectedSidebarTab$delegate;
        NezukoSettingsState nezukoSettingsState = this.$state;
        d0 d0Var2 = (d0) mVar;
        d0Var2.U(-483455358);
        u.a aVar2 = h.f8866b;
        v vVarA = u.v.a(aVar2, d0Var2);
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
        e0.G(d0Var2, vVarA, jVar);
        j jVar2 = g1.l.f4537d;
        e0.G(d0Var2, bVar, jVar2);
        j jVar3 = g1.l.f4539f;
        e0.G(d0Var2, iVar, jVar3);
        j jVar4 = g1.l.f4540g;
        y1.l(0, bVarG, y1.h(d0Var2, h2Var, jVar4, d0Var2), d0Var2, 2058660585);
        o oVarA = androidx.compose.ui.draw.a.a(lVar, NezukoMenuKt.NezukoMenuContent$lambda$4(j1Var) != null ? 0.05f : 1.0f);
        d0Var2.U(733328855);
        g gVar = n0.a.f6621s;
        v vVarB = u.o.b(gVar, false, d0Var2);
        d0Var2.U(-1323940314);
        w1.b bVar2 = (w1.b) d0Var2.k(t2Var);
        w1.i iVar2 = (w1.i) d0Var2.k(t2Var2);
        h2 h2Var2 = (h2) d0Var2.k(t2Var3);
        j0.b bVarG2 = androidx.compose.ui.layout.a.g(oVarA);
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
        e0.G(d0Var2, vVarB, jVar);
        e0.G(d0Var2, bVar2, jVar2);
        e0.G(d0Var2, iVar2, jVar3);
        y1.l(0, bVarG2, y1.h(d0Var2, h2Var2, jVar4, d0Var2), d0Var2, 2058660585);
        d0Var2.U(-483455358);
        v vVarA2 = u.v.a(aVar2, d0Var2);
        d0Var2.U(-1323940314);
        w1.b bVar3 = (w1.b) d0Var2.k(t2Var);
        w1.i iVar3 = (w1.i) d0Var2.k(t2Var2);
        h2 h2Var3 = (h2) d0Var2.k(t2Var3);
        j0.b bVarG3 = androidx.compose.ui.layout.a.g(lVar);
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
        e0.G(d0Var2, vVarA2, jVar);
        e0.G(d0Var2, bVar3, jVar2);
        e0.G(d0Var2, iVar3, jVar3);
        y1.l(0, bVarG3, y1.h(d0Var2, h2Var3, jVar4, d0Var2), d0Var2, 2058660585);
        int i11 = i10 >> 3;
        d0Var2.U(1157296644);
        boolean zE = d0Var2.e(cVar);
        Object objA = d0Var2.A();
        s5.e eVar = c0.l.f2533s;
        if (zE || objA == eVar) {
            objA = new NezukoMenuKt$NezukoMenuContent$2$3$3$1$1$1$1$1(cVar);
            d0Var2.e0(objA);
        }
        d0Var2.q(false);
        NezukoComponentsKt.HeaderSection((i7.a) objA, aVar, d0Var2, i11 & 112);
        float f9 = 6;
        j7.h.d(k0.c(lVar, f9), d0Var2);
        z.d(null, (float) 0.8d, NezukoStateKt.getNezukoBorder(), d0Var2, 432, 1);
        float f10 = 8;
        j7.h.d(k0.c(lVar, f10), d0Var2);
        d0Var2.q(false);
        d0Var2.q(true);
        a2.a.t(d0Var2, false, false, false, true);
        d0Var2.q(false);
        d0Var2.q(false);
        o oVarB = k0.b(y1.p(), 1.0f);
        u.e eVar2 = new u.e(f10);
        d0Var2.U(693286680);
        v vVarA3 = j0.a(eVar2, n0.a.f6626x, d0Var2);
        d0Var2.U(-1323940314);
        w1.b bVar4 = (w1.b) d0Var2.k(t2Var);
        w1.i iVar4 = (w1.i) d0Var2.k(t2Var2);
        h2 h2Var4 = (h2) d0Var2.k(t2Var3);
        j0.b bVarG4 = androidx.compose.ui.layout.a.g(oVarB);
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
        e0.G(d0Var2, vVarA3, jVar);
        e0.G(d0Var2, bVar4, jVar2);
        e0.G(d0Var2, iVar4, jVar3);
        y1.l(0, bVarG4, y1.h(d0Var2, h2Var4, jVar4, d0Var2), d0Var2, 2058660585);
        o oVarA2 = androidx.compose.ui.draw.a.a(lVar, NezukoMenuKt.NezukoMenuContent$lambda$4(j1Var) != null ? 0.05f : 1.0f);
        d0Var2.U(733328855);
        v vVarB2 = u.o.b(gVar, false, d0Var2);
        d0Var2.U(-1323940314);
        w1.b bVar5 = (w1.b) d0Var2.k(t2Var);
        w1.i iVar5 = (w1.i) d0Var2.k(t2Var2);
        h2 h2Var5 = (h2) d0Var2.k(t2Var3);
        j0.b bVarG5 = androidx.compose.ui.layout.a.g(oVarA2);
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
        e0.G(d0Var2, vVarB2, jVar);
        e0.G(d0Var2, bVar5, jVar2);
        e0.G(d0Var2, iVar5, jVar3);
        y1.l(0, bVarG5, y1.h(d0Var2, h2Var5, jVar4, d0Var2), d0Var2, 2058660585);
        NezukoSidebarTab nezukoSidebarTabNezukoMenuContent$lambda$1 = NezukoMenuKt.NezukoMenuContent$lambda$1(j1Var2);
        d0Var2.U(1157296644);
        boolean zE2 = d0Var2.e(j1Var2);
        Object objA2 = d0Var2.A();
        if (zE2 || objA2 == eVar) {
            objA2 = new NezukoMenuKt$NezukoMenuContent$2$3$3$1$2$1$1$1(j1Var2);
            d0Var2.e0(objA2);
        }
        d0Var2.q(false);
        SidebarViewKt.NezukoSidebar(nezukoSidebarTabNezukoMenuContent$lambda$1, (c) objA2, null, d0Var2, 0, 4);
        d0Var2.q(false);
        d0Var2.q(true);
        d0Var2.q(false);
        d0Var2.q(false);
        o oVarG2 = z.G(z.q(j7.h.l(androidx.compose.ui.draw.a.b(((b0) y1.q()).c(k0.f8888b), f.a(f9)), NezukoStateKt.getNezukoCardInner(), s0.z.f8414a), 1, NezukoStateKt.getNezukoBorder(), f.a(f9)), f10);
        d0Var2.U(733328855);
        v vVarB3 = u.o.b(gVar, false, d0Var2);
        d0Var2.U(-1323940314);
        w1.b bVar6 = (w1.b) d0Var2.k(t2Var);
        w1.i iVar6 = (w1.i) d0Var2.k(t2Var2);
        h2 h2Var6 = (h2) d0Var2.k(t2Var3);
        j0.b bVarG6 = androidx.compose.ui.layout.a.g(oVarG2);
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
        e0.G(d0Var2, vVarB3, jVar);
        e0.G(d0Var2, bVar6, jVar2);
        e0.G(d0Var2, iVar6, jVar3);
        y1.l(0, bVarG6, y1.h(d0Var2, h2Var6, jVar4, d0Var2), d0Var2, 2058660585);
        j7.h.b(NezukoMenuKt.NezukoMenuContent$lambda$1(j1Var2), null, null, "SidebarTransition", q4.a.C(d0Var2, -163246172, new NezukoMenuKt$NezukoMenuContent$2$3$3$1$2$2$1(nezukoSettingsState, cVar, i10)), d0Var2, 27648, 6);
        a2.a.t(d0Var2, false, true, false, false);
        a2.a.t(d0Var2, false, true, false, false);
        a2.a.t(d0Var2, false, true, false, false);
    }
}
