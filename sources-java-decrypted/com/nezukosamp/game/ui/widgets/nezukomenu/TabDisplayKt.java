package com.nezukosamp.game.ui.widgets.nezukomenu;

import androidx.compose.material3.c0;
import androidx.compose.material3.n;
import androidx.compose.ui.platform.f1;
import androidx.compose.ui.platform.h2;
import c0.d0;
import c0.e0;
import c0.j1;
import c0.m;
import c0.n2;
import c0.t2;
import c0.u1;
import c0.v2;
import e1.v;
import g1.j;
import g1.k;
import i7.c;
import i7.e;
import i7.f;
import j7.h;
import j7.i;
import java.util.List;
import n0.g;
import n0.o;
import r.l0;
import r.y1;
import s0.r;
import s0.z;
import u.j0;
import u.k0;
import u.w;
import v4.d;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
public final class TabDisplayKt {

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.TabDisplayKt$DisplayCategoryPanel$2, reason: invalid class name */
    public static final class AnonymousClass2 extends i implements e {
        final /* synthetic */ int $$changed;
        final /* synthetic */ c $onSave;
        final /* synthetic */ NezukoSettingsState $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(NezukoSettingsState nezukoSettingsState, c cVar, int i9) {
            super(2);
            this.$state = nezukoSettingsState;
            this.$onSave = cVar;
            this.$$changed = i9;
        }

        @Override // i7.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((m) obj, ((Number) obj2).intValue());
            return l.f10897a;
        }

        public final void invoke(m mVar, int i9) {
            TabDisplayKt.DisplayCategoryPanel(this.$state, this.$onSave, mVar, e0.H(this.$$changed | 1));
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.TabDisplayKt$DisplayCategoryPanelPreview$1, reason: invalid class name */
    public static final class AnonymousClass1 extends i implements e {
        final /* synthetic */ int $$changed;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i9) {
            super(2);
            this.$$changed = i9;
        }

        @Override // i7.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((m) obj, ((Number) obj2).intValue());
            return l.f10897a;
        }

        public final void invoke(m mVar, int i9) {
            TabDisplayKt.DisplayCategoryPanelPreview(mVar, e0.H(this.$$changed | 1));
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.TabDisplayKt$GeneralSubTabContent$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00131 extends i implements f {
        final /* synthetic */ int $$dirty;
        final /* synthetic */ c $onSave;
        final /* synthetic */ NezukoSettingsState $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00131(NezukoSettingsState nezukoSettingsState, c cVar, int i9) {
            super(3);
            this.$state = nezukoSettingsState;
            this.$onSave = cVar;
            this.$$dirty = i9;
        }

        @Override // i7.f
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((w) obj, (m) obj2, ((Number) obj3).intValue());
            return l.f10897a;
        }

        public final void invoke(w wVar, m mVar, int i9) {
            d.m(wVar, "$this$SectionCard");
            if ((i9 & 81) == 16) {
                d0 d0Var = (d0) mVar;
                if (d0Var.x()) {
                    d0Var.P();
                    return;
                }
            }
            h.d(k0.c(n0.l.f6638s, 4), mVar);
            List listU = d.U("4:3", "16:9", "16:10", "5:4", "Auto");
            int aspectRatio = this.$state.getAspectRatio();
            c cVar = this.$onSave;
            NezukoSettingsState nezukoSettingsState = this.$state;
            d0 d0Var2 = (d0) mVar;
            d0Var2.U(511388516);
            boolean zE = d0Var2.e(cVar) | d0Var2.e(nezukoSettingsState);
            Object objA = d0Var2.A();
            if (zE || objA == c0.l.f2533s) {
                objA = new TabDisplayKt$GeneralSubTabContent$1$1$1(cVar, nezukoSettingsState);
                d0Var2.e0(objA);
            }
            d0Var2.q(false);
            NezukoComponentsKt.AspectRatioSelector(listU, aspectRatio, (c) objA, d0Var2, 6);
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.TabDisplayKt$GeneralSubTabContent$2, reason: invalid class name and case insensitive filesystem */
    public static final class C00142 extends i implements f {
        final /* synthetic */ int $$dirty;
        final /* synthetic */ c $onSave;
        final /* synthetic */ NezukoSettingsState $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00142(NezukoSettingsState nezukoSettingsState, c cVar, int i9) {
            super(3);
            this.$state = nezukoSettingsState;
            this.$onSave = cVar;
            this.$$dirty = i9;
        }

        @Override // i7.f
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((w) obj, (m) obj2, ((Number) obj3).intValue());
            return l.f10897a;
        }

        public final void invoke(w wVar, m mVar, int i9) {
            d.m(wVar, "$this$SectionCard");
            if ((i9 & 81) == 16) {
                d0 d0Var = (d0) mVar;
                if (d0Var.x()) {
                    d0Var.P();
                    return;
                }
            }
            boolean chatVisible = this.$state.getChatVisible();
            c cVar = this.$onSave;
            NezukoSettingsState nezukoSettingsState = this.$state;
            d0 d0Var2 = (d0) mVar;
            d0Var2.U(511388516);
            boolean zE = d0Var2.e(cVar) | d0Var2.e(nezukoSettingsState);
            Object objA = d0Var2.A();
            s5.e eVar = c0.l.f2533s;
            if (zE || objA == eVar) {
                objA = new TabDisplayKt$GeneralSubTabContent$2$1$1(cVar, nezukoSettingsState);
                d0Var2.e0(objA);
            }
            d0Var2.q(false);
            NezukoComponentsKt.ToggleItem("Chat Window", "Show chat overlay on screen", chatVisible, (c) objA, d0Var2, 54);
            boolean deathWindowVisible = this.$state.getDeathWindowVisible();
            c cVar2 = this.$onSave;
            NezukoSettingsState nezukoSettingsState2 = this.$state;
            d0Var2.U(511388516);
            boolean zE2 = d0Var2.e(cVar2) | d0Var2.e(nezukoSettingsState2);
            Object objA2 = d0Var2.A();
            if (zE2 || objA2 == eVar) {
                objA2 = new TabDisplayKt$GeneralSubTabContent$2$2$1(cVar2, nezukoSettingsState2);
                d0Var2.e0(objA2);
            }
            d0Var2.q(false);
            NezukoComponentsKt.ToggleItem("Death Window", "Show kill feed overlay on screen", deathWindowVisible, (c) objA2, d0Var2, 54);
            boolean playerTagsVisible = this.$state.getPlayerTagsVisible();
            c cVar3 = this.$onSave;
            NezukoSettingsState nezukoSettingsState3 = this.$state;
            d0Var2.U(511388516);
            boolean zE3 = d0Var2.e(cVar3) | d0Var2.e(nezukoSettingsState3);
            Object objA3 = d0Var2.A();
            if (zE3 || objA3 == eVar) {
                objA3 = new TabDisplayKt$GeneralSubTabContent$2$3$1(cVar3, nezukoSettingsState3);
                d0Var2.e0(objA3);
            }
            d0Var2.q(false);
            NezukoComponentsKt.ToggleItem("Player Tags", "Show nametags and health above players", playerTagsVisible, (c) objA3, d0Var2, 54);
            boolean buttonPanelVisible = this.$state.getButtonPanelVisible();
            c cVar4 = this.$onSave;
            NezukoSettingsState nezukoSettingsState4 = this.$state;
            d0Var2.U(511388516);
            boolean zE4 = d0Var2.e(cVar4) | d0Var2.e(nezukoSettingsState4);
            Object objA4 = d0Var2.A();
            if (zE4 || objA4 == eVar) {
                objA4 = new TabDisplayKt$GeneralSubTabContent$2$4$1(cVar4, nezukoSettingsState4);
                d0Var2.e0(objA4);
            }
            d0Var2.q(false);
            NezukoComponentsKt.ToggleItem("Button Panel", "Show button ALT, TAB, F, and other", buttonPanelVisible, (c) objA4, d0Var2, 54);
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.TabDisplayKt$GeneralSubTabContent$3, reason: invalid class name */
    public static final class AnonymousClass3 extends i implements e {
        final /* synthetic */ int $$changed;
        final /* synthetic */ c $onSave;
        final /* synthetic */ NezukoSettingsState $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(NezukoSettingsState nezukoSettingsState, c cVar, int i9) {
            super(2);
            this.$state = nezukoSettingsState;
            this.$onSave = cVar;
            this.$$changed = i9;
        }

        @Override // i7.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((m) obj, ((Number) obj2).intValue());
            return l.f10897a;
        }

        public final void invoke(m mVar, int i9) {
            TabDisplayKt.GeneralSubTabContent(this.$state, this.$onSave, mVar, e0.H(this.$$changed | 1));
        }
    }

    public static final void DisplayCategoryPanel(NezukoSettingsState nezukoSettingsState, c cVar, m mVar, int i9) {
        int i10;
        d0 d0Var;
        NezukoSettingsState nezukoSettingsState2;
        c cVar2;
        d.m(nezukoSettingsState, "state");
        d.m(cVar, "onSave");
        d0 d0Var2 = (d0) mVar;
        d0Var2.V(-839671090);
        if ((i9 & 14) == 0) {
            i10 = (d0Var2.e(nezukoSettingsState) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        if ((i9 & 112) == 0) {
            i10 |= d0Var2.g(cVar) ? 32 : 16;
        }
        int i11 = i10;
        if ((i11 & 91) == 18 && d0Var2.x()) {
            d0Var2.P();
            nezukoSettingsState2 = nezukoSettingsState;
            cVar2 = cVar;
            d0Var = d0Var2;
        } else {
            d0Var2.U(-492369756);
            Object objA = d0Var2.A();
            s5.e eVar = c0.l.f2533s;
            if (objA == eVar) {
                objA = e0.z(DisplaySubTab.GENERAL, v2.f2645a);
                d0Var2.e0(objA);
            }
            d0Var2.q(false);
            j1 j1Var = (j1) objA;
            n0.l lVar = n0.l.f6638s;
            o oVarA = k0.a();
            d0Var2.U(-483455358);
            v vVarA = u.v.a(u.h.f8866b, d0Var2);
            d0Var2.U(-1323940314);
            t2 t2Var = f1.f973e;
            w1.b bVar = (w1.b) d0Var2.k(t2Var);
            t2 t2Var2 = f1.f979k;
            w1.i iVar = (w1.i) d0Var2.k(t2Var2);
            t2 t2Var3 = f1.f984p;
            h2 h2Var = (h2) d0Var2.k(t2Var3);
            g1.m.f4551k.getClass();
            int i12 = i11;
            k kVar = g1.l.f4535b;
            j0.b bVarG = androidx.compose.ui.layout.a.g(oVarA);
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
            s5.e eVar2 = eVar;
            y1.l(0, bVarG, y1.h(d0Var2, h2Var, jVar4, d0Var2), d0Var2, 2058660585);
            float f9 = 6;
            o oVarB = androidx.compose.ui.draw.a.b(k0.b(lVar, 1.0f), w.f.a(f9));
            long nezukoCardBg = NezukoStateKt.getNezukoCardBg();
            l0 l0Var = z.f8414a;
            n0.l lVar2 = lVar;
            float f10 = 2;
            o oVarG = s7.z.G(s7.z.q(h.l(oVarB, nezukoCardBg, l0Var), 1, NezukoStateKt.getNezukoBorder(), w.f.a(f9)), f10);
            u.e eVar3 = new u.e(f10);
            d0Var2.U(693286680);
            v vVarA2 = j0.a(eVar3, n0.a.f6626x, d0Var2);
            d0Var2.U(-1323940314);
            w1.b bVar2 = (w1.b) d0Var2.k(t2Var);
            w1.i iVar2 = (w1.i) d0Var2.k(t2Var2);
            h2 h2Var2 = (h2) d0Var2.k(t2Var3);
            j0.b bVarG2 = androidx.compose.ui.layout.a.g(oVarG);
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
            e0.G(d0Var2, bVar2, jVar2);
            e0.G(d0Var2, iVar2, jVar3);
            y1.l(0, bVarG2, y1.h(d0Var2, h2Var2, jVar4, d0Var2), d0Var2, 2058660585);
            d0Var2.U(-626506419);
            DisplaySubTab[] displaySubTabArrValues = DisplaySubTab.values();
            int length = displaySubTabArrValues.length;
            int i13 = 0;
            while (i13 < length) {
                DisplaySubTab displaySubTab = displaySubTabArrValues[i13];
                boolean z8 = displaySubTab == DisplayCategoryPanel$lambda$1(j1Var);
                float f11 = 5;
                o oVarL = h.l(androidx.compose.ui.draw.a.b(y1.q(), w.f.a(f11)), z8 ? NezukoStateKt.getNezukoPinkPrimary() : r.f8401f, l0Var);
                d0Var2.U(511388516);
                boolean zE = d0Var2.e(j1Var) | d0Var2.e(displaySubTab);
                Object objA2 = d0Var2.A();
                s5.e eVar4 = eVar2;
                if (zE || objA2 == eVar4) {
                    objA2 = new TabDisplayKt$DisplayCategoryPanel$1$1$1$1$1(displaySubTab, j1Var);
                    d0Var2.e0(objA2);
                }
                d0Var2.q(false);
                o oVarH = s7.z.H(s7.z.w(oVarL, (i7.a) objA2), 0, f11);
                g gVar = n0.a.f6623u;
                d0Var2.U(733328855);
                v vVarB = u.o.b(gVar, false, d0Var2);
                d0Var2.U(-1323940314);
                t2 t2Var4 = f1.f973e;
                w1.b bVar3 = (w1.b) d0Var2.k(t2Var4);
                t2 t2Var5 = f1.f979k;
                w1.i iVar3 = (w1.i) d0Var2.k(t2Var5);
                t2 t2Var6 = f1.f984p;
                DisplaySubTab[] displaySubTabArr = displaySubTabArrValues;
                h2 h2Var3 = (h2) d0Var2.k(t2Var6);
                g1.m.f4551k.getClass();
                int i14 = length;
                k kVar2 = g1.l.f4535b;
                j0.b bVarG3 = androidx.compose.ui.layout.a.g(oVarH);
                if (!z) {
                    e0.w();
                    throw null;
                }
                d0Var2.W();
                if (d0Var2.L) {
                    d0Var2.l(kVar2);
                } else {
                    d0Var2.g0();
                }
                d0Var2.f2452x = false;
                j jVar5 = g1.l.f4538e;
                e0.G(d0Var2, vVarB, jVar5);
                j jVar6 = g1.l.f4537d;
                e0.G(d0Var2, bVar3, jVar6);
                j jVar7 = g1.l.f4539f;
                e0.G(d0Var2, iVar3, jVar7);
                j jVar8 = g1.l.f4540g;
                j1 j1Var2 = j1Var;
                l0 l0Var2 = l0Var;
                y1.l(0, bVarG3, y1.h(d0Var2, h2Var3, jVar8, d0Var2), d0Var2, 2058660585);
                n0.f fVar = n0.a.f6627y;
                u.c cVar3 = u.h.f8865a;
                u.e eVar5 = new u.e(4);
                d0Var2.U(693286680);
                v vVarA3 = j0.a(eVar5, fVar, d0Var2);
                d0Var2.U(-1323940314);
                w1.b bVar4 = (w1.b) d0Var2.k(t2Var4);
                w1.i iVar4 = (w1.i) d0Var2.k(t2Var5);
                h2 h2Var4 = (h2) d0Var2.k(t2Var6);
                j0.b bVarG4 = androidx.compose.ui.layout.a.g(lVar2);
                if (!z) {
                    e0.w();
                    throw null;
                }
                d0Var2.W();
                if (d0Var2.L) {
                    d0Var2.l(kVar2);
                } else {
                    d0Var2.g0();
                }
                d0Var2.f2452x = false;
                e0.G(d0Var2, vVarA3, jVar5);
                e0.G(d0Var2, bVar4, jVar6);
                e0.G(d0Var2, iVar4, jVar7);
                y1.l(0, bVarG4, y1.h(d0Var2, h2Var4, jVar8, d0Var2), d0Var2, 2058660585);
                n0.l lVar3 = lVar2;
                n.b(displaySubTab.getIcon(), null, k0.d(lVar3, 12), z8 ? r.f8398c : NezukoStateKt.getNezukoTextMuted(), d0Var2, 432, 0);
                d0 d0Var3 = d0Var2;
                c0.b(displaySubTab.getTitle(), null, z8 ? r.f8398c : NezukoStateKt.getNezukoTextMuted(), s4.h.K(9.5d), null, z8 ? p1.l.f7034x : p1.l.f7031u, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var3, 3072, 0, 131026);
                a2.a.t(d0Var3, false, true, false, false);
                d0Var3.q(false);
                d0Var3.q(true);
                d0Var3.q(false);
                d0Var3.q(false);
                i13++;
                lVar2 = lVar3;
                i12 = i12;
                d0Var2 = d0Var3;
                displaySubTabArrValues = displaySubTabArr;
                length = i14;
                j1Var = j1Var2;
                eVar2 = eVar4;
                l0Var = l0Var2;
            }
            j1 j1Var3 = j1Var;
            d0Var = d0Var2;
            int i15 = i12;
            a2.a.t(d0Var, false, false, true, false);
            d0Var.q(false);
            h.d(k0.c(lVar2, 8), d0Var);
            o oVarB2 = k0.b(y1.p(), 1.0f);
            d0Var.U(733328855);
            v vVarB2 = u.o.b(n0.a.f6621s, false, d0Var);
            d0Var.U(-1323940314);
            w1.b bVar5 = (w1.b) d0Var.k(f1.f973e);
            w1.i iVar5 = (w1.i) d0Var.k(f1.f979k);
            h2 h2Var5 = (h2) d0Var.k(f1.f984p);
            g1.m.f4551k.getClass();
            k kVar3 = g1.l.f4535b;
            j0.b bVarG5 = androidx.compose.ui.layout.a.g(oVarB2);
            if (!z) {
                e0.w();
                throw null;
            }
            d0Var.W();
            if (d0Var.L) {
                d0Var.l(kVar3);
            } else {
                d0Var.g0();
            }
            d0Var.f2452x = false;
            e0.G(d0Var, vVarB2, g1.l.f4538e);
            e0.G(d0Var, bVar5, g1.l.f4537d);
            e0.G(d0Var, iVar5, g1.l.f4539f);
            y1.l(0, bVarG5, y1.h(d0Var, h2Var5, g1.l.f4540g, d0Var), d0Var, 2058660585);
            nezukoSettingsState2 = nezukoSettingsState;
            cVar2 = cVar;
            h.b(DisplayCategoryPanel$lambda$1(j1Var3), null, null, "SubTabTransition", q4.a.C(d0Var, -704830940, new TabDisplayKt$DisplayCategoryPanel$1$2$1(nezukoSettingsState2, cVar2, i15)), d0Var, 27648, 6);
            a2.a.t(d0Var, false, true, false, false);
            a2.a.t(d0Var, false, true, false, false);
        }
        u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new AnonymousClass2(nezukoSettingsState2, cVar2, i9);
    }

    private static final DisplaySubTab DisplayCategoryPanel$lambda$1(j1 j1Var) {
        return (DisplaySubTab) j1Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DisplayCategoryPanel$lambda$2(j1 j1Var, DisplaySubTab displaySubTab) {
        ((n2) j1Var).a(displaySubTab);
    }

    public static final void DisplayCategoryPanelPreview(m mVar, int i9) {
        d0 d0Var = (d0) mVar;
        d0Var.V(977350289);
        if (i9 == 0 && d0Var.x()) {
            d0Var.P();
        } else {
            NezukoStateKt.NezukoTheme(ComposableSingletons$TabDisplayKt.INSTANCE.m37getLambda1$app_release(), d0Var, 6);
        }
        u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new AnonymousClass1(i9);
    }

    public static final void GeneralSubTabContent(NezukoSettingsState nezukoSettingsState, c cVar, m mVar, int i9) {
        int i10;
        d.m(nezukoSettingsState, "state");
        d.m(cVar, "onSave");
        d0 d0Var = (d0) mVar;
        d0Var.V(517590598);
        if ((i9 & 14) == 0) {
            i10 = (d0Var.e(nezukoSettingsState) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        if ((i9 & 112) == 0) {
            i10 |= d0Var.g(cVar) ? 32 : 16;
        }
        if ((i10 & 91) == 18 && d0Var.x()) {
            d0Var.P();
        } else {
            NezukoComponentsKt.SectionCard("Aspect Ratio", i8.d.B(), q4.a.C(d0Var, -1656098770, new C00131(nezukoSettingsState, cVar, i10)), d0Var, 390);
            NezukoComponentsKt.SectionCard("Visibility", a6.b.y(), q4.a.C(d0Var, -500444649, new C00142(nezukoSettingsState, cVar, i10)), d0Var, 390);
        }
        u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new AnonymousClass3(nezukoSettingsState, cVar, i9);
    }
}
