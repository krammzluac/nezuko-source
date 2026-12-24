package com.nezukosamp.game.ui.widgets.nezukomenu;

import androidx.compose.material3.c0;
import androidx.compose.material3.n;
import androidx.compose.ui.platform.f1;
import androidx.compose.ui.platform.h2;
import c0.d0;
import c0.e0;
import c0.m;
import c0.s2;
import c0.u1;
import e1.v;
import g1.k;
import i7.c;
import i7.e;
import j7.h;
import j7.i;
import n0.o;
import q.g;
import r.l0;
import r.y1;
import s0.r;
import s0.z;
import u.j0;
import u.k0;
import v4.d;
import w.f;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
public final class SidebarViewKt {

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.SidebarViewKt$NezukoSidebar$2, reason: invalid class name */
    public static final class AnonymousClass2 extends i implements e {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ o $modifier;
        final /* synthetic */ c $onTabSelected;
        final /* synthetic */ NezukoSidebarTab $selectedTab;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(NezukoSidebarTab nezukoSidebarTab, c cVar, o oVar, int i9, int i10) {
            super(2);
            this.$selectedTab = nezukoSidebarTab;
            this.$onTabSelected = cVar;
            this.$modifier = oVar;
            this.$$changed = i9;
            this.$$default = i10;
        }

        @Override // i7.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((m) obj, ((Number) obj2).intValue());
            return l.f10897a;
        }

        public final void invoke(m mVar, int i9) {
            SidebarViewKt.NezukoSidebar(this.$selectedTab, this.$onTabSelected, this.$modifier, mVar, e0.H(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.SidebarViewKt$NezukoSidebarPreview$1, reason: invalid class name */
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
            SidebarViewKt.NezukoSidebarPreview(mVar, e0.H(this.$$changed | 1));
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:46:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0090  */
    /* JADX WARN: Code duplicated, block: B:50:0x0122  */
    /* JADX WARN: Code duplicated, block: B:52:0x0129  */
    /* JADX WARN: Code duplicated, block: B:53:0x012d  */
    /* JADX WARN: Code duplicated, block: B:56:0x015c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0160  */
    /* JADX WARN: Code duplicated, block: B:59:0x0163  */
    /* JADX WARN: Code duplicated, block: B:62:0x0175  */
    /* JADX WARN: Code duplicated, block: B:64:0x017c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0198  */
    /* JADX WARN: Code duplicated, block: B:69:0x019c  */
    /* JADX WARN: Code duplicated, block: B:72:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:76:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:79:0x0226  */
    /* JADX WARN: Code duplicated, block: B:81:0x022b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0260  */
    /* JADX WARN: Code duplicated, block: B:85:0x0263  */
    /* JADX WARN: Code duplicated, block: B:88:0x0270  */
    /* JADX WARN: Code duplicated, block: B:89:0x0273  */
    /* JADX WARN: Code duplicated, block: B:97:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:99:0x02f1  */
    public static final void NezukoSidebar(NezukoSidebarTab nezukoSidebarTab, c cVar, o oVar, m mVar, int i9, int i10) {
        int i11;
        o oVar2;
        n0.l lVar;
        o oVar3;
        float f9;
        float f10;
        l0 l0Var;
        o oVar4;
        v vVarA;
        int i12;
        w1.b bVar;
        w1.i iVar;
        h2 h2Var;
        k kVar;
        j0.b bVarG;
        boolean z;
        boolean z8;
        NezukoSidebarTab[] nezukoSidebarTabArrValues;
        int length;
        int i13;
        o oVar5;
        NezukoSidebarTab nezukoSidebarTab2;
        boolean z9;
        long nezukoPinkPrimary;
        boolean zE;
        Object objA;
        v vVarA2;
        w1.b bVar2;
        w1.i iVar2;
        h2 h2Var2;
        k kVar2;
        j0.b bVarG2;
        long nezukoTextMuted;
        long nezukoTextMuted2;
        p1.l lVar2;
        u1 u1VarS;
        NezukoSidebarTab nezukoSidebarTab3 = nezukoSidebarTab;
        c cVar2 = cVar;
        d.m(nezukoSidebarTab3, "selectedTab");
        d.m(cVar2, "onTabSelected");
        d0 d0Var = (d0) mVar;
        d0Var.V(-1676434678);
        if ((i10 & 1) != 0) {
            i11 = i9 | 6;
        } else if ((i9 & 14) == 0) {
            i11 = (d0Var.e(nezukoSidebarTab3) ? 4 : 2) | i9;
        } else {
            i11 = i9;
        }
        if ((i10 & 2) != 0) {
            i11 |= 48;
        } else if ((i9 & 112) == 0) {
            i11 |= d0Var.g(cVar2) ? 32 : 16;
        }
        int i14 = i10 & 4;
        if (i14 == 0) {
            if ((i9 & 896) == 0) {
                oVar2 = oVar;
                i11 |= d0Var.e(oVar2) ? 256 : 128;
            }
            if ((i11 & 731) == 146 || !d0Var.x()) {
                lVar = n0.l.f6638s;
                if (i14 != 0) {
                    oVar3 = lVar;
                } else {
                    oVar3 = oVar2;
                }
                f9 = 1.0f;
                if (((String) d0Var.k(NezukoMenuKt.getLocalActiveDraggingSlider())) != null) {
                    f10 = 0.05f;
                } else {
                    f10 = 1.0f;
                }
                s2 s2VarA = g.a(f10, i8.d.Z(150, null, 6), "SidebarFade", d0Var);
                o oVarE = k0.e(oVar3, 130);
                d.m(oVarE, "<this>");
                o oVarA = androidx.compose.ui.draw.a.a(oVarE.c(k0.f8888b), NezukoSidebar$lambda$0(s2VarA));
                float f11 = 6;
                o oVarB = androidx.compose.ui.draw.a.b(oVarA, f.a(f11));
                long nezukoCardInner = NezukoStateKt.getNezukoCardInner();
                l0Var = z.f8414a;
                oVar4 = oVar3;
                o oVarG = s7.z.G(s7.z.q(h.l(oVarB, nezukoCardInner, l0Var), 1, NezukoStateKt.getNezukoBorder(), f.a(f11)), f11);
                u.c cVar3 = u.h.f8865a;
                u.e eVar = new u.e(4);
                d0Var.U(-483455358);
                vVarA = u.v.a(eVar, d0Var);
                i12 = -1323940314;
                d0Var.U(-1323940314);
                bVar = (w1.b) d0Var.k(f1.f973e);
                iVar = (w1.i) d0Var.k(f1.f979k);
                h2Var = (h2) d0Var.k(f1.f984p);
                g1.m.f4551k.getClass();
                kVar = g1.l.f4535b;
                bVarG = androidx.compose.ui.layout.a.g(oVarG);
                z = d0Var.f2429a instanceof c0.e;
                if (!z) {
                    e0.w();
                    throw null;
                }
                d0Var.W();
                if (d0Var.L) {
                    d0Var.l(kVar);
                } else {
                    d0Var.g0();
                }
                z8 = false;
                d0Var.f2452x = false;
                e0.G(d0Var, vVarA, g1.l.f4538e);
                e0.G(d0Var, bVar, g1.l.f4537d);
                e0.G(d0Var, iVar, g1.l.f4539f);
                y1.l(0, bVarG, y1.h(d0Var, h2Var, g1.l.f4540g, d0Var), d0Var, 2058660585);
                d0Var.U(1592967562);
                nezukoSidebarTabArrValues = NezukoSidebarTab.values();
                length = nezukoSidebarTabArrValues.length;
                i13 = 0;
                while (i13 < length) {
                    nezukoSidebarTab2 = nezukoSidebarTabArrValues[i13];
                    if (nezukoSidebarTab2 == nezukoSidebarTab3) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    o oVarB2 = androidx.compose.ui.draw.a.b(k0.b(lVar, f9), f.a(5));
                    if (z9) {
                        nezukoPinkPrimary = NezukoStateKt.getNezukoPinkPrimary();
                    } else {
                        nezukoPinkPrimary = r.f8401f;
                    }
                    o oVarL = h.l(oVarB2, nezukoPinkPrimary, l0Var);
                    d0Var.U(511388516);
                    zE = d0Var.e(cVar2) | d0Var.e(nezukoSidebarTab2);
                    objA = d0Var.A();
                    if (zE || objA == c0.l.f2533s) {
                        objA = new SidebarViewKt$NezukoSidebar$1$1$1$1(cVar2, nezukoSidebarTab2);
                        d0Var.e0(objA);
                    }
                    d0Var.q(z8);
                    float f12 = 8;
                    o oVarH = s7.z.H(s7.z.w(oVarL, (i7.a) objA), 9, f12);
                    n0.f fVar = n0.a.f6627y;
                    u.c cVar4 = u.h.f8865a;
                    u.e eVar2 = new u.e(f12);
                    d0Var.U(693286680);
                    vVarA2 = j0.a(eVar2, fVar, d0Var);
                    d0Var.U(i12);
                    bVar2 = (w1.b) d0Var.k(f1.f973e);
                    iVar2 = (w1.i) d0Var.k(f1.f979k);
                    h2Var2 = (h2) d0Var.k(f1.f984p);
                    g1.m.f4551k.getClass();
                    kVar2 = g1.l.f4535b;
                    bVarG2 = androidx.compose.ui.layout.a.g(oVarH);
                    if (!z) {
                        e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(kVar2);
                    } else {
                        d0Var.g0();
                    }
                    d0Var.f2452x = false;
                    e0.G(d0Var, vVarA2, g1.l.f4538e);
                    e0.G(d0Var, bVar2, g1.l.f4537d);
                    e0.G(d0Var, iVar2, g1.l.f4539f);
                    y1.l(0, bVarG2, y1.h(d0Var, h2Var2, g1.l.f4540g, d0Var), d0Var, 2058660585);
                    w0.e icon = nezukoSidebarTab2.getIcon();
                    if (z9) {
                        nezukoTextMuted = r.f8398c;
                    } else {
                        nezukoTextMuted = NezukoStateKt.getNezukoTextMuted();
                    }
                    int i15 = i13;
                    NezukoSidebarTab[] nezukoSidebarTabArr = nezukoSidebarTabArrValues;
                    int i16 = length;
                    boolean z10 = z;
                    l0 l0Var2 = l0Var;
                    n.b(icon, null, k0.d(lVar, 16), nezukoTextMuted, d0Var, 432, 0);
                    String title = nezukoSidebarTab2.getTitle();
                    if (z9) {
                        nezukoTextMuted2 = r.f8398c;
                    } else {
                        nezukoTextMuted2 = NezukoStateKt.getNezukoTextMuted();
                    }
                    long jL = s4.h.L(11);
                    if (z9) {
                        lVar2 = p1.l.f7034x;
                    } else {
                        lVar2 = p1.l.f7032v;
                    }
                    c0.b(title, null, nezukoTextMuted2, jL, null, lVar2, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var, 3072, 0, 131026);
                    d0Var.q(false);
                    d0Var.q(true);
                    d0Var.q(false);
                    d0Var.q(false);
                    i13 = i15 + 1;
                    nezukoSidebarTab3 = nezukoSidebarTab;
                    oVar4 = oVar4;
                    nezukoSidebarTabArrValues = nezukoSidebarTabArr;
                    length = i16;
                    z = z10;
                    l0Var = l0Var2;
                    f9 = 1.0f;
                    i12 = -1323940314;
                    z8 = false;
                    cVar2 = cVar;
                }
                a2.a.t(d0Var, false, false, true, false);
                d0Var.q(false);
                oVar5 = oVar4;
            } else {
                d0Var.P();
                oVar5 = oVar2;
            }
            u1VarS = d0Var.s();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new AnonymousClass2(nezukoSidebarTab, cVar, oVar5, i9, i10);
        }
        i11 |= 384;
        oVar2 = oVar;
        if ((i11 & 731) == 146) {
            lVar = n0.l.f6638s;
            if (i14 != 0) {
                oVar3 = lVar;
            } else {
                oVar3 = oVar2;
            }
            f9 = 1.0f;
            if (((String) d0Var.k(NezukoMenuKt.getLocalActiveDraggingSlider())) != null) {
                f10 = 0.05f;
            } else {
                f10 = 1.0f;
            }
            s2 s2VarA2 = g.a(f10, i8.d.Z(150, null, 6), "SidebarFade", d0Var);
            o oVarE2 = k0.e(oVar3, 130);
            d.m(oVarE2, "<this>");
            o oVarA2 = androidx.compose.ui.draw.a.a(oVarE2.c(k0.f8888b), NezukoSidebar$lambda$0(s2VarA2));
            float f13 = 6;
            o oVarB3 = androidx.compose.ui.draw.a.b(oVarA2, f.a(f13));
            long nezukoCardInner2 = NezukoStateKt.getNezukoCardInner();
            l0Var = z.f8414a;
            oVar4 = oVar3;
            o oVarG2 = s7.z.G(s7.z.q(h.l(oVarB3, nezukoCardInner2, l0Var), 1, NezukoStateKt.getNezukoBorder(), f.a(f13)), f13);
            u.c cVar5 = u.h.f8865a;
            u.e eVar3 = new u.e(4);
            d0Var.U(-483455358);
            vVarA = u.v.a(eVar3, d0Var);
            i12 = -1323940314;
            d0Var.U(-1323940314);
            bVar = (w1.b) d0Var.k(f1.f973e);
            iVar = (w1.i) d0Var.k(f1.f979k);
            h2Var = (h2) d0Var.k(f1.f984p);
            g1.m.f4551k.getClass();
            kVar = g1.l.f4535b;
            bVarG = androidx.compose.ui.layout.a.g(oVarG2);
            z = d0Var.f2429a instanceof c0.e;
            if (!z) {
                e0.w();
                throw null;
            }
            d0Var.W();
            if (d0Var.L) {
                d0Var.l(kVar);
            } else {
                d0Var.g0();
            }
            z8 = false;
            d0Var.f2452x = false;
            e0.G(d0Var, vVarA, g1.l.f4538e);
            e0.G(d0Var, bVar, g1.l.f4537d);
            e0.G(d0Var, iVar, g1.l.f4539f);
            y1.l(0, bVarG, y1.h(d0Var, h2Var, g1.l.f4540g, d0Var), d0Var, 2058660585);
            d0Var.U(1592967562);
            nezukoSidebarTabArrValues = NezukoSidebarTab.values();
            length = nezukoSidebarTabArrValues.length;
            i13 = 0;
            while (i13 < length) {
                nezukoSidebarTab2 = nezukoSidebarTabArrValues[i13];
                if (nezukoSidebarTab2 == nezukoSidebarTab3) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                o oVarB4 = androidx.compose.ui.draw.a.b(k0.b(lVar, f9), f.a(5));
                if (z9) {
                    nezukoPinkPrimary = NezukoStateKt.getNezukoPinkPrimary();
                } else {
                    nezukoPinkPrimary = r.f8401f;
                }
                o oVarL2 = h.l(oVarB4, nezukoPinkPrimary, l0Var);
                d0Var.U(511388516);
                zE = d0Var.e(cVar2) | d0Var.e(nezukoSidebarTab2);
                objA = d0Var.A();
                if (zE) {
                    objA = new SidebarViewKt$NezukoSidebar$1$1$1$1(cVar2, nezukoSidebarTab2);
                    d0Var.e0(objA);
                } else {
                    objA = new SidebarViewKt$NezukoSidebar$1$1$1$1(cVar2, nezukoSidebarTab2);
                    d0Var.e0(objA);
                }
                d0Var.q(z8);
                float f14 = 8;
                o oVarH2 = s7.z.H(s7.z.w(oVarL2, (i7.a) objA), 9, f14);
                n0.f fVar2 = n0.a.f6627y;
                u.c cVar6 = u.h.f8865a;
                u.e eVar4 = new u.e(f14);
                d0Var.U(693286680);
                vVarA2 = j0.a(eVar4, fVar2, d0Var);
                d0Var.U(i12);
                bVar2 = (w1.b) d0Var.k(f1.f973e);
                iVar2 = (w1.i) d0Var.k(f1.f979k);
                h2Var2 = (h2) d0Var.k(f1.f984p);
                g1.m.f4551k.getClass();
                kVar2 = g1.l.f4535b;
                bVarG2 = androidx.compose.ui.layout.a.g(oVarH2);
                if (!z) {
                    e0.w();
                    throw null;
                }
                d0Var.W();
                if (d0Var.L) {
                    d0Var.l(kVar2);
                } else {
                    d0Var.g0();
                }
                d0Var.f2452x = false;
                e0.G(d0Var, vVarA2, g1.l.f4538e);
                e0.G(d0Var, bVar2, g1.l.f4537d);
                e0.G(d0Var, iVar2, g1.l.f4539f);
                y1.l(0, bVarG2, y1.h(d0Var, h2Var2, g1.l.f4540g, d0Var), d0Var, 2058660585);
                w0.e icon2 = nezukoSidebarTab2.getIcon();
                if (z9) {
                    nezukoTextMuted = r.f8398c;
                } else {
                    nezukoTextMuted = NezukoStateKt.getNezukoTextMuted();
                }
                int i17 = i13;
                NezukoSidebarTab[] nezukoSidebarTabArr2 = nezukoSidebarTabArrValues;
                int i18 = length;
                boolean z11 = z;
                l0 l0Var3 = l0Var;
                n.b(icon2, null, k0.d(lVar, 16), nezukoTextMuted, d0Var, 432, 0);
                String title2 = nezukoSidebarTab2.getTitle();
                if (z9) {
                    nezukoTextMuted2 = r.f8398c;
                } else {
                    nezukoTextMuted2 = NezukoStateKt.getNezukoTextMuted();
                }
                long jL2 = s4.h.L(11);
                if (z9) {
                    lVar2 = p1.l.f7034x;
                } else {
                    lVar2 = p1.l.f7032v;
                }
                c0.b(title2, null, nezukoTextMuted2, jL2, null, lVar2, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var, 3072, 0, 131026);
                d0Var.q(false);
                d0Var.q(true);
                d0Var.q(false);
                d0Var.q(false);
                i13 = i17 + 1;
                nezukoSidebarTab3 = nezukoSidebarTab;
                oVar4 = oVar4;
                nezukoSidebarTabArrValues = nezukoSidebarTabArr2;
                length = i18;
                z = z11;
                l0Var = l0Var3;
                f9 = 1.0f;
                i12 = -1323940314;
                z8 = false;
                cVar2 = cVar;
            }
            a2.a.t(d0Var, false, false, true, false);
            d0Var.q(false);
            oVar5 = oVar4;
        } else {
            lVar = n0.l.f6638s;
            if (i14 != 0) {
                oVar3 = lVar;
            } else {
                oVar3 = oVar2;
            }
            f9 = 1.0f;
            if (((String) d0Var.k(NezukoMenuKt.getLocalActiveDraggingSlider())) != null) {
                f10 = 0.05f;
            } else {
                f10 = 1.0f;
            }
            s2 s2VarA3 = g.a(f10, i8.d.Z(150, null, 6), "SidebarFade", d0Var);
            o oVarE3 = k0.e(oVar3, 130);
            d.m(oVarE3, "<this>");
            o oVarA3 = androidx.compose.ui.draw.a.a(oVarE3.c(k0.f8888b), NezukoSidebar$lambda$0(s2VarA3));
            float f15 = 6;
            o oVarB5 = androidx.compose.ui.draw.a.b(oVarA3, f.a(f15));
            long nezukoCardInner3 = NezukoStateKt.getNezukoCardInner();
            l0Var = z.f8414a;
            oVar4 = oVar3;
            o oVarG3 = s7.z.G(s7.z.q(h.l(oVarB5, nezukoCardInner3, l0Var), 1, NezukoStateKt.getNezukoBorder(), f.a(f15)), f15);
            u.c cVar7 = u.h.f8865a;
            u.e eVar5 = new u.e(4);
            d0Var.U(-483455358);
            vVarA = u.v.a(eVar5, d0Var);
            i12 = -1323940314;
            d0Var.U(-1323940314);
            bVar = (w1.b) d0Var.k(f1.f973e);
            iVar = (w1.i) d0Var.k(f1.f979k);
            h2Var = (h2) d0Var.k(f1.f984p);
            g1.m.f4551k.getClass();
            kVar = g1.l.f4535b;
            bVarG = androidx.compose.ui.layout.a.g(oVarG3);
            z = d0Var.f2429a instanceof c0.e;
            if (!z) {
                e0.w();
                throw null;
            }
            d0Var.W();
            if (d0Var.L) {
                d0Var.l(kVar);
            } else {
                d0Var.g0();
            }
            z8 = false;
            d0Var.f2452x = false;
            e0.G(d0Var, vVarA, g1.l.f4538e);
            e0.G(d0Var, bVar, g1.l.f4537d);
            e0.G(d0Var, iVar, g1.l.f4539f);
            y1.l(0, bVarG, y1.h(d0Var, h2Var, g1.l.f4540g, d0Var), d0Var, 2058660585);
            d0Var.U(1592967562);
            nezukoSidebarTabArrValues = NezukoSidebarTab.values();
            length = nezukoSidebarTabArrValues.length;
            i13 = 0;
            while (i13 < length) {
                nezukoSidebarTab2 = nezukoSidebarTabArrValues[i13];
                if (nezukoSidebarTab2 == nezukoSidebarTab3) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                o oVarB6 = androidx.compose.ui.draw.a.b(k0.b(lVar, f9), f.a(5));
                if (z9) {
                    nezukoPinkPrimary = NezukoStateKt.getNezukoPinkPrimary();
                } else {
                    nezukoPinkPrimary = r.f8401f;
                }
                o oVarL3 = h.l(oVarB6, nezukoPinkPrimary, l0Var);
                d0Var.U(511388516);
                zE = d0Var.e(cVar2) | d0Var.e(nezukoSidebarTab2);
                objA = d0Var.A();
                if (zE) {
                    objA = new SidebarViewKt$NezukoSidebar$1$1$1$1(cVar2, nezukoSidebarTab2);
                    d0Var.e0(objA);
                } else {
                    objA = new SidebarViewKt$NezukoSidebar$1$1$1$1(cVar2, nezukoSidebarTab2);
                    d0Var.e0(objA);
                }
                d0Var.q(z8);
                float f16 = 8;
                o oVarH3 = s7.z.H(s7.z.w(oVarL3, (i7.a) objA), 9, f16);
                n0.f fVar3 = n0.a.f6627y;
                u.c cVar8 = u.h.f8865a;
                u.e eVar6 = new u.e(f16);
                d0Var.U(693286680);
                vVarA2 = j0.a(eVar6, fVar3, d0Var);
                d0Var.U(i12);
                bVar2 = (w1.b) d0Var.k(f1.f973e);
                iVar2 = (w1.i) d0Var.k(f1.f979k);
                h2Var2 = (h2) d0Var.k(f1.f984p);
                g1.m.f4551k.getClass();
                kVar2 = g1.l.f4535b;
                bVarG2 = androidx.compose.ui.layout.a.g(oVarH3);
                if (!z) {
                    e0.w();
                    throw null;
                }
                d0Var.W();
                if (d0Var.L) {
                    d0Var.l(kVar2);
                } else {
                    d0Var.g0();
                }
                d0Var.f2452x = false;
                e0.G(d0Var, vVarA2, g1.l.f4538e);
                e0.G(d0Var, bVar2, g1.l.f4537d);
                e0.G(d0Var, iVar2, g1.l.f4539f);
                y1.l(0, bVarG2, y1.h(d0Var, h2Var2, g1.l.f4540g, d0Var), d0Var, 2058660585);
                w0.e icon3 = nezukoSidebarTab2.getIcon();
                if (z9) {
                    nezukoTextMuted = r.f8398c;
                } else {
                    nezukoTextMuted = NezukoStateKt.getNezukoTextMuted();
                }
                int i19 = i13;
                NezukoSidebarTab[] nezukoSidebarTabArr3 = nezukoSidebarTabArrValues;
                int i110 = length;
                boolean z12 = z;
                l0 l0Var4 = l0Var;
                n.b(icon3, null, k0.d(lVar, 16), nezukoTextMuted, d0Var, 432, 0);
                String title3 = nezukoSidebarTab2.getTitle();
                if (z9) {
                    nezukoTextMuted2 = r.f8398c;
                } else {
                    nezukoTextMuted2 = NezukoStateKt.getNezukoTextMuted();
                }
                long jL3 = s4.h.L(11);
                if (z9) {
                    lVar2 = p1.l.f7034x;
                } else {
                    lVar2 = p1.l.f7032v;
                }
                c0.b(title3, null, nezukoTextMuted2, jL3, null, lVar2, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var, 3072, 0, 131026);
                d0Var.q(false);
                d0Var.q(true);
                d0Var.q(false);
                d0Var.q(false);
                i13 = i19 + 1;
                nezukoSidebarTab3 = nezukoSidebarTab;
                oVar4 = oVar4;
                nezukoSidebarTabArrValues = nezukoSidebarTabArr3;
                length = i110;
                z = z12;
                l0Var = l0Var4;
                f9 = 1.0f;
                i12 = -1323940314;
                z8 = false;
                cVar2 = cVar;
            }
            a2.a.t(d0Var, false, false, true, false);
            d0Var.q(false);
            oVar5 = oVar4;
        }
        u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new AnonymousClass2(nezukoSidebarTab, cVar, oVar5, i9, i10);
    }

    private static final float NezukoSidebar$lambda$0(s2 s2Var) {
        return ((Number) s2Var.getValue()).floatValue();
    }

    public static final void NezukoSidebarPreview(m mVar, int i9) {
        d0 d0Var = (d0) mVar;
        d0Var.V(-126490967);
        if (i9 == 0 && d0Var.x()) {
            d0Var.P();
        } else {
            NezukoStateKt.NezukoTheme(ComposableSingletons$SidebarViewKt.INSTANCE.m34getLambda1$app_release(), d0Var, 6);
        }
        u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new AnonymousClass1(i9);
    }
}
