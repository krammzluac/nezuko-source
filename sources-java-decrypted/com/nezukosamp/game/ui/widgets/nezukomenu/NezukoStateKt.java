package com.nezukosamp.game.ui.widgets.nezukomenu;

import androidx.compose.material3.c;
import androidx.compose.material3.g;
import c0.d0;
import c0.e0;
import c0.m;
import c0.t2;
import c0.u1;
import i7.e;
import j7.i;
import s0.r;
import v4.d;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
public final class NezukoStateKt {
    private static final long NezukoBorder;
    private static final long NezukoBgDark = androidx.compose.ui.graphics.a.b(4278190080L);
    private static final long NezukoCardBg = androidx.compose.ui.graphics.a.b(3423670549L);
    private static final long NezukoCardInner = androidx.compose.ui.graphics.a.b(3004963876L);
    private static final long NezukoPinkPrimary = androidx.compose.ui.graphics.a.b(4294913635L);
    private static final long NezukoPinkSecondary = androidx.compose.ui.graphics.a.b(4294922871L);
    private static final long NezukoPinkLight = androidx.compose.ui.graphics.a.b(4294935970L);
    private static final long NezukoTextWhite = androidx.compose.ui.graphics.a.b(4294967295L);
    private static final long NezukoTextMuted = androidx.compose.ui.graphics.a.b(4289769664L);

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoStateKt$NezukoTheme$1, reason: invalid class name */
    public static final class AnonymousClass1 extends i implements e {
        final /* synthetic */ int $$changed;
        final /* synthetic */ e $content;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(e eVar, int i9) {
            super(2);
            this.$content = eVar;
            this.$$changed = i9;
        }

        @Override // i7.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((m) obj, ((Number) obj2).intValue());
            return l.f10897a;
        }

        public final void invoke(m mVar, int i9) {
            NezukoStateKt.NezukoTheme(this.$content, mVar, e0.H(this.$$changed | 1));
        }
    }

    static {
        int i9 = r.f8403h;
        NezukoBorder = ((long) 872415231) << 32;
    }

    public static final void NezukoTheme(e eVar, m mVar, int i9) {
        int i10;
        d.m(eVar, "content");
        d0 d0Var = (d0) mVar;
        d0Var.V(-938726894);
        if ((i9 & 14) == 0) {
            i10 = (d0Var.g(eVar) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        if ((i10 & 11) == 2 && d0Var.x()) {
            d0Var.P();
        } else {
            long j5 = NezukoPinkPrimary;
            long j9 = NezukoPinkSecondary;
            long j10 = NezukoBgDark;
            long j11 = NezukoCardBg;
            long j12 = r.f8398c;
            long j13 = NezukoTextWhite;
            t2 t2Var = androidx.compose.material3.e.f773a;
            g.a(new c(j5, j12, b0.a.f2001p, b0.a.f1993h, b0.a.f1989d, j9, b0.a.f1994i, b0.a.f2003r, b0.a.f1995j, b0.a.f2005t, b0.a.f1997l, b0.a.f2006u, b0.a.f1998m, j10, j13, j11, j13, b0.a.f2004s, b0.a.f1996k, j5, b0.a.f1990e, b0.a.f1988c, b0.a.f1986a, b0.a.f1991f, b0.a.f1987b, b0.a.f1992g, b0.a.f1999n, b0.a.f2000o, b0.a.f2002q), null, null, eVar, d0Var, (i10 << 9) & 7168, 6);
        }
        u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new AnonymousClass1(eVar, i9);
    }

    public static final long getNezukoBgDark() {
        return NezukoBgDark;
    }

    public static final long getNezukoBorder() {
        return NezukoBorder;
    }

    public static final long getNezukoCardBg() {
        return NezukoCardBg;
    }

    public static final long getNezukoCardInner() {
        return NezukoCardInner;
    }

    public static final long getNezukoPinkLight() {
        return NezukoPinkLight;
    }

    public static final long getNezukoPinkPrimary() {
        return NezukoPinkPrimary;
    }

    public static final long getNezukoPinkSecondary() {
        return NezukoPinkSecondary;
    }

    public static final long getNezukoTextMuted() {
        return NezukoTextMuted;
    }

    public static final long getNezukoTextWhite() {
        return NezukoTextWhite;
    }
}
