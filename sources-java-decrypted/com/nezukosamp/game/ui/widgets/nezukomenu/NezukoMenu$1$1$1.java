package com.nezukosamp.game.ui.widgets.nezukomenu;

import androidx.compose.ui.platform.f1;
import androidx.compose.ui.platform.h2;
import c0.d0;
import c0.m;
import c0.m1;
import c0.n2;
import c0.s2;
import e1.v;
import g1.k;
import i7.e;
import i8.d;
import j7.h;
import j7.i;
import n0.o;
import q.e0;
import q.g;
import r.y1;
import s0.r;
import s0.z;
import s7.y;
import u.k0;
import w4.c6;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
public final class NezukoMenu$1$1$1 extends i implements e {
    final /* synthetic */ NezukoMenu this$0;

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu$1$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends i implements e {
        final /* synthetic */ NezukoMenu this$0;

        /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
        @e7.e(c = "com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu$1$1$1$1$1", f = "NezukoMenu.kt", l = {}, m = "invokeSuspend")
        public static final class C00001 extends e7.i implements e {
            final /* synthetic */ e0 $transitionState;
            int label;
            final /* synthetic */ NezukoMenu this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00001(e0 e0Var, NezukoMenu nezukoMenu, c7.e eVar) {
                super(2, eVar);
                this.$transitionState = e0Var;
                this.this$0 = nezukoMenu;
            }

            @Override // e7.a
            public final c7.e create(Object obj, c7.e eVar) {
                return new C00001(this.$transitionState, this.this$0, eVar);
            }

            @Override // e7.a
            public final Object invokeSuspend(Object obj) {
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6.w(obj);
                e0 e0Var = this.$transitionState;
                e0Var.f7163b.a(((n2) this.this$0.isVisibleState).getValue());
                return l.f10897a;
            }

            @Override // i7.e
            public final Object invoke(y yVar, c7.e eVar) {
                return ((C00001) create(yVar, eVar)).invokeSuspend(l.f10897a);
            }
        }

        /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu$1$1$1$1$3, reason: invalid class name */
        public static final class AnonymousClass3 extends i implements i7.a {
            final /* synthetic */ NezukoMenu this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(NezukoMenu nezukoMenu) {
                super(0);
                this.this$0 = nezukoMenu;
            }

            @Override // i7.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m47invoke();
                return l.f10897a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m47invoke() {
                this.this$0.hide();
                NezukoMenuListener nezukoMenuListener = this.this$0.listener;
                if (nezukoMenuListener != null) {
                    nezukoMenuListener.onMenuClosed();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(NezukoMenu nezukoMenu) {
            super(2);
            this.this$0 = nezukoMenu;
        }

        private static final float invoke$lambda$2(s2 s2Var) {
            return ((Number) s2Var.getValue()).floatValue();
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
            NezukoMenu nezukoMenu = this.this$0;
            d0 d0Var2 = (d0) mVar;
            d0Var2.U(-492369756);
            Object objA = d0Var2.A();
            s5.e eVar = c0.l.f2533s;
            Object obj = objA;
            if (objA == eVar) {
                e0 e0Var = new e0(((n2) nezukoMenu.isVisibleState).getValue());
                e0Var.f7163b.a(((n2) nezukoMenu.isVisibleState).getValue());
                d0Var2.e0(e0Var);
                obj = e0Var;
            }
            d0Var2.q(false);
            e0 e0Var2 = (e0) obj;
            c0.e0.c(((n2) this.this$0.isVisibleState).getValue(), new C00001(e0Var2, this.this$0, null), d0Var2);
            boolean zBooleanValue = ((Boolean) e0Var2.f7162a.getValue()).booleanValue();
            m1 m1Var = e0Var2.f7163b;
            if (zBooleanValue || ((Boolean) m1Var.getValue()).booleanValue()) {
                o oVarL = h.l(k0.a(), r.b(r.f8397b, invoke$lambda$2(g.a(((Boolean) m1Var.getValue()).booleanValue() ? 0.5f : 0.0f, d.Z(250, null, 6), "BgAlpha", d0Var2))), z.f8414a);
                d0Var2.U(-492369756);
                Object objA2 = d0Var2.A();
                if (objA2 == eVar) {
                    objA2 = new t.m();
                    d0Var2.e0(objA2);
                }
                d0Var2.q(false);
                o oVarV = s7.z.v(oVarL, (t.m) objA2, null, false, null, new AnonymousClass3(this.this$0), 28);
                n0.g gVar = n0.a.f6623u;
                NezukoMenu nezukoMenu2 = this.this$0;
                d0Var2.U(733328855);
                v vVarB = u.o.b(gVar, false, d0Var2);
                d0Var2.U(-1323940314);
                w1.b bVar = (w1.b) d0Var2.k(f1.f973e);
                w1.i iVar = (w1.i) d0Var2.k(f1.f979k);
                h2 h2Var = (h2) d0Var2.k(f1.f984p);
                g1.m.f4551k.getClass();
                k kVar = g1.l.f4535b;
                j0.b bVarG = androidx.compose.ui.layout.a.g(oVarV);
                if (!(d0Var2.f2429a instanceof c0.e)) {
                    c0.e0.w();
                    throw null;
                }
                d0Var2.W();
                if (d0Var2.L) {
                    d0Var2.l(kVar);
                } else {
                    d0Var2.g0();
                }
                d0Var2.f2452x = false;
                c0.e0.G(d0Var2, vVarB, g1.l.f4538e);
                c0.e0.G(d0Var2, bVar, g1.l.f4537d);
                c0.e0.G(d0Var2, iVar, g1.l.f4539f);
                y1.l(0, bVarG, y1.h(d0Var2, h2Var, g1.l.f4540g, d0Var2), d0Var2, 2058660585);
                q4.a.b(e0Var2, null, p.y.a(d.Z(250, null, 6), 2), p.y.b(d.Z(200, null, 6), 2), null, q4.a.C(d0Var2, -114961462, new NezukoMenu$1$1$1$1$4$1(nezukoMenu2)), d0Var2, 200064, 18);
                a2.a.t(d0Var2, false, true, false, false);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NezukoMenu$1$1$1(NezukoMenu nezukoMenu) {
        super(2);
        this.this$0 = nezukoMenu;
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
        NezukoStateKt.NezukoTheme(q4.a.C(mVar, -1262209903, new AnonymousClass1(this.this$0)), mVar, 6);
    }
}
