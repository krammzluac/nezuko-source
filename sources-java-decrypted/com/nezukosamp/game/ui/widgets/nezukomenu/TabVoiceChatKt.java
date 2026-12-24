package com.nezukosamp.game.ui.widgets.nezukomenu;

import c0.d0;
import c0.e0;
import c0.j1;
import c0.m;
import c0.s2;
import c0.u1;
import i7.c;
import i7.f;
import j7.h;
import j7.i;
import java.util.List;
import s5.e;
import u.k0;
import u.w;
import v4.d;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
public final class TabVoiceChatKt {

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.TabVoiceChatKt$VoiceTabContent$1, reason: invalid class name */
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
            h.d(k0.c(n0.l.f6638s, 4), mVar);
            List listU = d.U("Hold", "Toggle");
            int voiceMode = TabVoiceChatKt.VoiceTabContent$lambda$0(this.$currentState$delegate).getVoiceMode();
            c cVar = this.$onSave;
            s2 s2Var = this.$currentState$delegate;
            d0 d0Var2 = (d0) mVar;
            d0Var2.U(511388516);
            boolean zE = d0Var2.e(cVar) | d0Var2.e(s2Var);
            Object objA = d0Var2.A();
            if (zE || objA == c0.l.f2533s) {
                objA = new TabVoiceChatKt$VoiceTabContent$1$1$1(cVar, s2Var);
                d0Var2.e0(objA);
            }
            d0Var2.q(false);
            NezukoComponentsKt.AspectRatioSelector(listU, voiceMode, (c) objA, d0Var2, 6);
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.TabVoiceChatKt$VoiceTabContent$2, reason: invalid class name */
    public static final class AnonymousClass2 extends i implements f {
        final /* synthetic */ int $$dirty;
        final /* synthetic */ s2 $currentState$delegate;
        final /* synthetic */ c $onSave;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(c cVar, s2 s2Var, int i9) {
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
            float voicePosX = TabVoiceChatKt.VoiceTabContent$lambda$0(this.$currentState$delegate).getVoicePosX();
            o7.a aVar = new o7.a(0.0f, 1920.0f);
            c cVar = this.$onSave;
            s2 s2Var = this.$currentState$delegate;
            d0 d0Var2 = (d0) mVar;
            d0Var2.U(511388516);
            boolean zE = d0Var2.e(cVar) | d0Var2.e(s2Var);
            Object objA = d0Var2.A();
            e eVar = c0.l.f2533s;
            if (zE || objA == eVar) {
                objA = new TabVoiceChatKt$VoiceTabContent$2$1$1(cVar, s2Var);
                d0Var2.e0(objA);
            }
            d0Var2.q(false);
            NezukoComponentsKt.PrecisionSliderItem("Position X", voicePosX, aVar, 1.0f, "px", false, (c) objA, null, d0Var2, 27654, 160);
            n0.l lVar = n0.l.f6638s;
            float f9 = 2;
            h.d(k0.c(lVar, f9), d0Var2);
            float voicePosY = TabVoiceChatKt.VoiceTabContent$lambda$0(this.$currentState$delegate).getVoicePosY();
            o7.a aVar2 = new o7.a(0.0f, 1080.0f);
            c cVar2 = this.$onSave;
            s2 s2Var2 = this.$currentState$delegate;
            d0Var2.U(511388516);
            boolean zE2 = d0Var2.e(cVar2) | d0Var2.e(s2Var2);
            Object objA2 = d0Var2.A();
            if (zE2 || objA2 == eVar) {
                objA2 = new TabVoiceChatKt$VoiceTabContent$2$2$1(cVar2, s2Var2);
                d0Var2.e0(objA2);
            }
            d0Var2.q(false);
            NezukoComponentsKt.PrecisionSliderItem("Position Y", voicePosY, aVar2, 1.0f, "px", false, (c) objA2, null, d0Var2, 27654, 160);
            h.d(k0.c(lVar, f9), d0Var2);
            float voiceScale = TabVoiceChatKt.VoiceTabContent$lambda$0(this.$currentState$delegate).getVoiceScale();
            o7.a aVar3 = new o7.a(0.5f, 2.5f);
            c cVar3 = this.$onSave;
            s2 s2Var3 = this.$currentState$delegate;
            d0Var2.U(511388516);
            boolean zE3 = d0Var2.e(cVar3) | d0Var2.e(s2Var3);
            Object objA3 = d0Var2.A();
            if (zE3 || objA3 == eVar) {
                objA3 = new TabVoiceChatKt$VoiceTabContent$2$3$1(cVar3, s2Var3);
                d0Var2.e0(objA3);
            }
            d0Var2.q(false);
            NezukoComponentsKt.PrecisionSliderItem("Icon Scale", voiceScale, aVar3, 0.05f, "x", true, (c) objA3, null, d0Var2, 224262, 128);
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.TabVoiceChatKt$VoiceTabContent$3, reason: invalid class name */
    public static final class AnonymousClass3 extends i implements i7.e {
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
            TabVoiceChatKt.VoiceTabContent(this.$state, this.$onSave, mVar, e0.H(this.$$changed | 1));
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.TabVoiceChatKt$VoiceTabContentPreview$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00151 extends i implements i7.e {
        final /* synthetic */ int $$changed;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00151(int i9) {
            super(2);
            this.$$changed = i9;
        }

        @Override // i7.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((m) obj, ((Number) obj2).intValue());
            return l.f10897a;
        }

        public final void invoke(m mVar, int i9) {
            TabVoiceChatKt.VoiceTabContentPreview(mVar, e0.H(this.$$changed | 1));
        }
    }

    public static final void VoiceTabContent(NezukoSettingsState nezukoSettingsState, c cVar, m mVar, int i9) {
        int i10;
        d.m(nezukoSettingsState, "state");
        d.m(cVar, "onSave");
        d0 d0Var = (d0) mVar;
        d0Var.V(-1202008068);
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
            j1 j1VarC = e0.C(nezukoSettingsState, d0Var);
            NezukoComponentsKt.SectionCard("Voice Activation", a6.b.y(), q4.a.C(d0Var, -911722732, new AnonymousClass1(cVar, j1VarC, i10)), d0Var, 390);
            NezukoComponentsKt.SectionCard("Voice Position & Scale", q4.a.R(), q4.a.C(d0Var, 350668235, new AnonymousClass2(cVar, j1VarC, i10)), d0Var, 390);
        }
        u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new AnonymousClass3(nezukoSettingsState, cVar, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NezukoSettingsState VoiceTabContent$lambda$0(s2 s2Var) {
        return (NezukoSettingsState) s2Var.getValue();
    }

    public static final void VoiceTabContentPreview(m mVar, int i9) {
        d0 d0Var = (d0) mVar;
        d0Var.V(486054783);
        if (i9 == 0 && d0Var.x()) {
            d0Var.P();
        } else {
            NezukoStateKt.NezukoTheme(ComposableSingletons$TabVoiceChatKt.INSTANCE.m38getLambda1$app_release(), d0Var, 6);
        }
        u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new C00151(i9);
    }
}
