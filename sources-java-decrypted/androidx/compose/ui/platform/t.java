package androidx.compose.ui.platform;

import android.content.res.Configuration;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class t extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f1095s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final t f1089t = new t(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final t f1090u = new t(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final t f1091v = new t(2);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final t f1092w = new t(3);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final t f1093x = new t(4);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final t f1094y = new t(5);
    public static final t z = new t(6);
    public static final t A = new t(7);
    public static final t B = new t(8);
    public static final t C = new t(9);
    public static final t D = new t(10);
    public static final t E = new t(11);
    public static final t F = new t(12);
    public static final t G = new t(13);
    public static final t H = new t(14);
    public static final t I = new t(15);
    public static final t J = new t(16);
    public static final t K = new t(17);
    public static final t L = new t(18);
    public static final t M = new t(19);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(int i9) {
        super(1);
        this.f1095s = i9;
    }

    public final Boolean a(g1.i0 i0Var) {
        i1.f fVarI;
        i1.f fVarI2;
        boolean z8 = false;
        switch (this.f1095s) {
            case 3:
                v4.d.m(i0Var, "it");
                g1.q1 q1VarJ = s4.h.J(i0Var);
                if (q1VarJ != null && (fVarI = g1.h.i(q1VarJ)) != null && fVarI.f5173t) {
                    z8 = true;
                }
                return Boolean.valueOf(z8);
            case 12:
                v4.d.m(i0Var, "it");
                g1.q1 q1VarJ2 = s4.h.J(i0Var);
                if (q1VarJ2 != null && (fVarI2 = g1.h.i(q1VarJ2)) != null && fVarI2.f5173t) {
                    z8 = true;
                }
                return Boolean.valueOf(z8);
            case 13:
                v4.d.m(i0Var, "it");
                return Boolean.valueOf(s4.h.J(i0Var) != null);
            default:
                v4.d.m(i0Var, "it");
                g1.q1 q1VarJ3 = s4.h.J(i0Var);
                i1.f fVarI3 = q1VarJ3 != null ? g1.h.i(q1VarJ3) : null;
                if (fVarI3 != null && fVarI3.f5173t && fVarI3.b(i1.e.f5159g)) {
                    z8 = true;
                }
                return Boolean.valueOf(z8);
        }
    }

    public final Float b(i1.k kVar) {
        switch (this.f1095s) {
            case 4:
                v4.d.m(kVar, "it");
                return Float.valueOf(kVar.e().f7791c);
            case 5:
                v4.d.m(kVar, "it");
                return Float.valueOf(kVar.e().f7790b);
            case 6:
                v4.d.m(kVar, "it");
                return Float.valueOf(kVar.e().f7792d);
            case 7:
                v4.d.m(kVar, "it");
                return Float.valueOf(kVar.e().f7789a);
            case NezukoMenu.$stable /* 8 */:
                v4.d.m(kVar, "it");
                return Float.valueOf(kVar.e().f7789a);
            case 9:
                v4.d.m(kVar, "it");
                return Float.valueOf(kVar.e().f7790b);
            case 10:
                v4.d.m(kVar, "it");
                return Float.valueOf(kVar.e().f7792d);
            default:
                v4.d.m(kVar, "it");
                return Float.valueOf(kVar.e().f7791c);
        }
    }

    public final Float c(y6.e eVar) {
        switch (this.f1095s) {
            case 14:
                v4.d.m(eVar, "it");
                return Float.valueOf(((r0.d) eVar.f10885s).f7790b);
            default:
                v4.d.m(eVar, "it");
                return Float.valueOf(((r0.d) eVar.f10885s).f7792d);
        }
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f1095s) {
            case 0:
                v4.d.m((Configuration) obj, "it");
                return lVar;
            case 1:
                v4.d.m((d1.c) obj, "it");
                return Boolean.FALSE;
            case 2:
                v4.d.m((i1.r) obj, "$this$$receiver");
                return lVar;
            case 3:
                return a((g1.i0) obj);
            case 4:
                return b((i1.k) obj);
            case 5:
                return b((i1.k) obj);
            case 6:
                return b((i1.k) obj);
            case 7:
                return b((i1.k) obj);
            case NezukoMenu.$stable /* 8 */:
                return b((i1.k) obj);
            case 9:
                return b((i1.k) obj);
            case 10:
                return b((i1.k) obj);
            case 11:
                return b((i1.k) obj);
            case 12:
                return a((g1.i0) obj);
            case 13:
                return a((g1.i0) obj);
            case 14:
                return c((y6.e) obj);
            case 15:
                return c((y6.e) obj);
            case 16:
                return a((g1.i0) obj);
            case 17:
                v4.d.m((q1.r) obj, "it");
                q1.a0 a0Var = new q1.a0();
                new AtomicReference(null);
                return a0Var;
            case 18:
                v4.d.m(obj, "it");
                return Boolean.valueOf(j1.g(obj));
            default:
                a2.a.v(obj);
                v4.d.m(null, "$this$null");
                return lVar;
        }
    }
}
