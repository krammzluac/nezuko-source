package com.nezukosamp.game.ui.widgets.nezukomenu;

import c0.d0;
import c0.e0;
import c0.m;
import c0.s2;
import c0.u1;
import i7.c;
import i7.f;
import j7.h;
import j7.i;
import s5.e;
import u.k0;
import u.w;
import v4.d;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
public final class TabChatWindowKt {

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.TabChatWindowKt$ChatTabContent$1, reason: invalid class name */
    public static final class AnonymousClass1 extends i implements f {
        final /* synthetic */ int $$dirty;
        final /* synthetic */ s2 $currentState$delegate;
        final /* synthetic */ c $onSave;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(c cVar, s2 s2Var, int i9) {
            super(3);
            this.$onSave = cVar;
            this.$currentState$delegate = s2Var;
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
            float chatPosX = TabChatWindowKt.ChatTabContent$lambda$0(this.$currentState$delegate).getChatPosX();
            o7.a aVar = new o7.a(0.0f, 1920.0f);
            c cVar = this.$onSave;
            s2 s2Var = this.$currentState$delegate;
            d0 d0Var2 = (d0) mVar;
            d0Var2.U(511388516);
            boolean zE = d0Var2.e(cVar) | d0Var2.e(s2Var);
            Object objA = d0Var2.A();
            e eVar = c0.l.f2533s;
            if (zE || objA == eVar) {
                objA = new TabChatWindowKt$ChatTabContent$1$1$1(cVar, s2Var);
                d0Var2.e0(objA);
            }
            d0Var2.q(false);
            NezukoComponentsKt.PrecisionSliderItem("Position X", chatPosX, aVar, 1.0f, "px", false, (c) objA, null, d0Var2, 27654, 160);
            h.d(k0.c(n0.l.f6638s, 2), d0Var2);
            float chatPosY = TabChatWindowKt.ChatTabContent$lambda$0(this.$currentState$delegate).getChatPosY();
            o7.a aVar2 = new o7.a(0.0f, 1080.0f);
            c cVar2 = this.$onSave;
            s2 s2Var2 = this.$currentState$delegate;
            d0Var2.U(511388516);
            boolean zE2 = d0Var2.e(cVar2) | d0Var2.e(s2Var2);
            Object objA2 = d0Var2.A();
            if (zE2 || objA2 == eVar) {
                objA2 = new TabChatWindowKt$ChatTabContent$1$2$1(cVar2, s2Var2);
                d0Var2.e0(objA2);
            }
            d0Var2.q(false);
            NezukoComponentsKt.PrecisionSliderItem("Position Y", chatPosY, aVar2, 1.0f, "px", false, (c) objA2, null, d0Var2, 27654, 160);
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.TabChatWindowKt$ChatTabContent$2, reason: invalid class name */
    public static final class AnonymousClass2 extends i implements i7.e {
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
            TabChatWindowKt.ChatTabContent(this.$state, this.$onSave, mVar, e0.H(this.$$changed | 1));
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.TabChatWindowKt$ChatTabContentPreview$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00111 extends i implements i7.e {
        final /* synthetic */ int $$changed;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00111(int i9) {
            super(2);
            this.$$changed = i9;
        }

        @Override // i7.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((m) obj, ((Number) obj2).intValue());
            return l.f10897a;
        }

        public final void invoke(m mVar, int i9) {
            TabChatWindowKt.ChatTabContentPreview(mVar, e0.H(this.$$changed | 1));
        }
    }

    public static final void ChatTabContent(NezukoSettingsState nezukoSettingsState, c cVar, m mVar, int i9) {
        int i10;
        d.m(nezukoSettingsState, "state");
        d.m(cVar, "onSave");
        d0 d0Var = (d0) mVar;
        d0Var.V(-1485517762);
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
            NezukoComponentsKt.SectionCard("Chat Position", d.I(), q4.a.C(d0Var, -1195232426, new AnonymousClass1(cVar, e0.C(nezukoSettingsState, d0Var), i10)), d0Var, 390);
        }
        u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new AnonymousClass2(nezukoSettingsState, cVar, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NezukoSettingsState ChatTabContent$lambda$0(s2 s2Var) {
        return (NezukoSettingsState) s2Var.getValue();
    }

    public static final void ChatTabContentPreview(m mVar, int i9) {
        d0 d0Var = (d0) mVar;
        d0Var.V(1852695451);
        if (i9 == 0 && d0Var.x()) {
            d0Var.P();
        } else {
            NezukoStateKt.NezukoTheme(ComposableSingletons$TabChatWindowKt.INSTANCE.m35getLambda1$app_release(), d0Var, 6);
        }
        u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new C00111(i9);
    }
}
