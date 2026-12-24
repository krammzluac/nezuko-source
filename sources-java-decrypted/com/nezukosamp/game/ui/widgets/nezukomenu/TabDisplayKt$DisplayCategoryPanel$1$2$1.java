package com.nezukosamp.game.ui.widgets.nezukomenu;

import androidx.compose.ui.platform.f1;
import androidx.compose.ui.platform.t;
import c0.d0;
import c0.e0;
import c0.m;
import c0.u0;
import e1.v;
import i7.c;
import i7.f;
import j7.i;
import java.util.Arrays;
import k0.h;
import k0.k;
import n0.o;
import r.c2;
import r.h2;
import r.j2;
import r.y1;
import s5.e;
import u.k0;
import v4.d;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
public final class TabDisplayKt$DisplayCategoryPanel$1$2$1 extends i implements f {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ c $onSave;
    final /* synthetic */ NezukoSettingsState $state;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DisplaySubTab.values().length];
            try {
                iArr[DisplaySubTab.GENERAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DisplaySubTab.CHAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DisplaySubTab.VOICE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabDisplayKt$DisplayCategoryPanel$1$2$1(NezukoSettingsState nezukoSettingsState, c cVar, int i9) {
        super(3);
        this.$state = nezukoSettingsState;
        this.$onSave = cVar;
        this.$$dirty = i9;
    }

    @Override // i7.f
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((DisplaySubTab) obj, (m) obj2, ((Number) obj3).intValue());
        return l.f10897a;
    }

    public final void invoke(DisplaySubTab displaySubTab, m mVar, int i9) {
        Object objC;
        d.m(displaySubTab, "subTab");
        if ((((i9 & 14) == 0 ? i9 | (((d0) mVar).e(displaySubTab) ? 4 : 2) : i9) & 91) == 18) {
            d0 d0Var = (d0) mVar;
            if (d0Var.x()) {
                d0Var.P();
                return;
            }
        }
        o oVarA = k0.a();
        d0 d0Var2 = (d0) mVar;
        d0Var2.U(-1464256199);
        Object[] objArr = new Object[0];
        k kVar = j2.f7626i;
        d0Var2.U(1157296644);
        boolean zE = d0Var2.e(0);
        Object objA = d0Var2.A();
        e eVar = c0.l.f2533s;
        if (zE || objA == eVar) {
            objA = new c2(0);
            d0Var2.e0(objA);
        }
        d0Var2.q(false);
        i7.a aVar = (i7.a) objA;
        d.m(aVar, "init");
        d0Var2.U(441892779);
        d0Var2.U(1059366469);
        int i10 = d0Var2.M;
        d.q(36);
        String string = Integer.toString(i10, 36);
        d.l(string, "toString(this, checkRadix(radix))");
        d0Var2.q(false);
        d.k(kVar, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>");
        k0.d dVar = (k0.d) d0Var2.k(h.f5748a);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 0);
        d0Var2.U(-568225417);
        boolean zE2 = false;
        for (Object obj : objArrCopyOf) {
            zE2 |= d0Var2.e(obj);
        }
        Object objA2 = d0Var2.A();
        if (zE2 || objA2 == eVar) {
            objA2 = (dVar == null || (objC = dVar.c(string)) == null) ? null : kVar.f5752b.invoke(objC);
            if (objA2 == null) {
                objA2 = aVar.invoke();
            }
            d0Var2.e0(objA2);
        }
        d0Var2.q(false);
        if (dVar != null) {
            q.a aVar2 = new q.a(dVar, string, e0.C(kVar, d0Var2), e0.C(objA2, d0Var2), 2);
            d0Var2.U(1429097729);
            d0Var2.U(511388516);
            boolean zE3 = d0Var2.e(dVar) | d0Var2.e(string);
            Object objA3 = d0Var2.A();
            if (zE3 || objA3 == eVar) {
                d0Var2.e0(new u0(aVar2));
            }
            d0Var2.q(false);
            d0Var2.q(false);
        }
        d0Var2.q(false);
        j2 j2Var = (j2) objA2;
        d0Var2.q(false);
        d.m(j2Var, "state");
        o oVarM = j7.h.m(oVarA, t.M, new h2(j2Var, 0, false, true));
        u.c cVar = u.h.f8865a;
        u.e eVar2 = new u.e(8);
        NezukoSettingsState nezukoSettingsState = this.$state;
        c cVar2 = this.$onSave;
        int i11 = this.$$dirty;
        d0Var2.U(-483455358);
        v vVarA = u.v.a(eVar2, d0Var2);
        d0Var2.U(-1323940314);
        w1.b bVar = (w1.b) d0Var2.k(f1.f973e);
        w1.i iVar = (w1.i) d0Var2.k(f1.f979k);
        androidx.compose.ui.platform.h2 h2Var = (androidx.compose.ui.platform.h2) d0Var2.k(f1.f984p);
        g1.m.f4551k.getClass();
        g1.k kVar2 = g1.l.f4535b;
        j0.b bVarG = androidx.compose.ui.layout.a.g(oVarM);
        if (!(d0Var2.f2429a instanceof c0.e)) {
            e0.w();
            throw r15;
        }
        d0Var2.W();
        if (d0Var2.L) {
            d0Var2.l(kVar2);
        } else {
            d0Var2.g0();
        }
        d0Var2.f2452x = false;
        e0.G(d0Var2, vVarA, g1.l.f4538e);
        e0.G(d0Var2, bVar, g1.l.f4537d);
        e0.G(d0Var2, iVar, g1.l.f4539f);
        y1.l(0, bVarG, y1.h(d0Var2, h2Var, g1.l.f4540g, d0Var2), d0Var2, 2058660585);
        int i12 = WhenMappings.$EnumSwitchMapping$0[displaySubTab.ordinal()];
        if (i12 == 1) {
            d0Var2.U(127731147);
            TabDisplayKt.GeneralSubTabContent(nezukoSettingsState, cVar2, d0Var2, (i11 & 14) | (i11 & 112));
        } else if (i12 == 2) {
            d0Var2.U(127731229);
            TabChatWindowKt.ChatTabContent(nezukoSettingsState, cVar2, d0Var2, (i11 & 14) | (i11 & 112));
        } else if (i12 != 3) {
            d0Var2.U(127731358);
        } else {
            d0Var2.U(127731306);
            TabVoiceChatKt.VoiceTabContent(nezukoSettingsState, cVar2, d0Var2, (i11 & 14) | (i11 & 112));
        }
        d0Var2.q(false);
        a2.a.t(d0Var2, false, true, false, false);
    }
}
