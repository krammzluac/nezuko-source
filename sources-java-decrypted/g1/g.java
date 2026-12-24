package g1;

import androidx.compose.ui.platform.AndroidComposeView;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;

/* JADX INFO: loaded from: classes.dex */
public final class g extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f4502s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final g f4496t = new g(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final g f4497u = new g(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final g f4498v = new g(2);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final g f4499w = new g(3);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final g f4500x = new g(4);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final g f4501y = new g(5);
    public static final g z = new g(6);
    public static final g A = new g(7);
    public static final g B = new g(8);
    public static final g C = new g(9);
    public static final g D = new g(10);
    public static final g E = new g(11);
    public static final g F = new g(12);
    public static final g G = new g(13);
    public static final g H = new g(14);
    public static final g I = new g(15);
    public static final g J = new g(16);
    public static final g K = new g(17);
    public static final g L = new g(18);
    public static final g M = new g(19);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(int i9) {
        super(1);
        this.f4502s = i9;
    }

    public final void a(b bVar) {
        switch (this.f4502s) {
            case 3:
                v4.d.m(bVar, "child");
                bVar.c().f4469d = false;
                break;
            case 4:
                v4.d.m(bVar, "child");
                bVar.c().f4470e = bVar.c().f4469d;
                break;
            case 5:
                v4.d.m(bVar, "it");
                bVar.c().f4468c = false;
                break;
            case 6:
            default:
                v4.d.m(bVar, "it");
                bVar.c().f4468c = false;
                break;
            case 7:
                v4.d.m(bVar, "it");
                bVar.c().getClass();
                break;
            case NezukoMenu.$stable /* 8 */:
                v4.d.m(bVar, "it");
                bVar.c().f4470e = bVar.c().f4469d;
                break;
        }
    }

    public final void b(i0 i0Var) {
        j1 j1Var;
        j1 j1Var2;
        switch (this.f4502s) {
            case 14:
                v4.d.m(i0Var, "layoutNode");
                if (i0Var.u()) {
                    i0Var.G(false);
                }
                break;
            case 15:
                v4.d.m(i0Var, "layoutNode");
                if (i0Var.u()) {
                    i0Var.G(false);
                }
                break;
            case 16:
                v4.d.m(i0Var, "layoutNode");
                if (i0Var.u() && !i0Var.f4514s && (j1Var = i0Var.z) != null) {
                    ((AndroidComposeView) j1Var).x(i0Var, true, false);
                    break;
                }
                break;
            case 17:
                v4.d.m(i0Var, "layoutNode");
                if (i0Var.u() && !i0Var.f4514s && (j1Var2 = i0Var.z) != null) {
                    ((AndroidComposeView) j1Var2).x(i0Var, true, false);
                    break;
                }
                break;
            case 18:
                v4.d.m(i0Var, "layoutNode");
                if (i0Var.u()) {
                    i0Var.F(false);
                }
                break;
            default:
                v4.d.m(i0Var, "layoutNode");
                if (i0Var.u()) {
                    i0Var.H(false);
                }
                break;
        }
    }

    public final void c(c1 c1Var) {
        switch (this.f4502s) {
            case 11:
                v4.d.m(c1Var, "coordinator");
                g1 g1Var = c1Var.Q;
                if (g1Var != null) {
                    g1Var.invalidate();
                }
                break;
            default:
                v4.d.m(c1Var, "coordinator");
                if (c1Var.q()) {
                    y yVar = c1Var.N;
                    if (yVar != null) {
                        y yVar2 = c1.S;
                        yVar2.getClass();
                        yVar2.f4615a = yVar.f4615a;
                        yVar2.f4616b = yVar.f4616b;
                        yVar2.f4617c = yVar.f4617c;
                        yVar2.f4618d = yVar.f4618d;
                        yVar2.f4619e = yVar.f4619e;
                        yVar2.f4620f = yVar.f4620f;
                        yVar2.f4621g = yVar.f4621g;
                        yVar2.f4622h = yVar.f4622h;
                        yVar2.f4623i = yVar.f4623i;
                        c1Var.C0();
                        if (yVar2.f4615a != yVar.f4615a || yVar2.f4616b != yVar.f4616b || yVar2.f4617c != yVar.f4617c || yVar2.f4618d != yVar.f4618d || yVar2.f4619e != yVar.f4619e || yVar2.f4620f != yVar.f4620f || yVar2.f4621g != yVar.f4621g || yVar2.f4622h != yVar.f4622h || yVar2.f4623i != yVar.f4623i) {
                            i0 i0Var = c1Var.f4491y;
                            p0 p0Var = i0Var.Q;
                            if (p0Var.f4572j > 0) {
                                if (p0Var.f4571i) {
                                    i0Var.G(false);
                                }
                                p0Var.f4573k.O();
                            }
                            j1 j1Var = i0Var.z;
                            if (j1Var != null) {
                                AndroidComposeView androidComposeView = (AndroidComposeView) j1Var;
                                t0 t0Var = androidComposeView.U;
                                t0Var.getClass();
                                t0Var.f4595d.f4495a.b(i0Var);
                                i0Var.W = true;
                                androidComposeView.C(null);
                            }
                        }
                    } else {
                        c1Var.C0();
                    }
                }
                break;
        }
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        y6.l lVar = y6.l.f10897a;
        int i9 = this.f4502s;
        switch (i9) {
            case 0:
                e eVar = (e) obj;
                switch (i9) {
                    case 0:
                        v4.d.m(eVar, "it");
                        eVar.D = true;
                        h.l(eVar);
                        return lVar;
                    default:
                        v4.d.m(eVar, "it");
                        eVar.s();
                        return lVar;
                }
            case 1:
                e eVar2 = (e) obj;
                switch (i9) {
                    case 0:
                        v4.d.m(eVar2, "it");
                        eVar2.D = true;
                        h.l(eVar2);
                        return lVar;
                    default:
                        v4.d.m(eVar2, "it");
                        eVar2.s();
                        return lVar;
                }
            case 2:
                i0 i0Var = (i0) obj;
                switch (i9) {
                    case 2:
                        v4.d.m(i0Var, "it");
                        m0 m0Var = i0Var.Q.f4574l;
                        v4.d.j(m0Var);
                        return m0Var;
                    default:
                        v4.d.m(i0Var, "it");
                        return i0Var.Q.f4573k;
                }
            case 3:
                a((b) obj);
                return lVar;
            case 4:
                a((b) obj);
                return lVar;
            case 5:
                a((b) obj);
                return lVar;
            case 6:
                i0 i0Var2 = (i0) obj;
                switch (i9) {
                    case 2:
                        v4.d.m(i0Var2, "it");
                        m0 m0Var2 = i0Var2.Q.f4574l;
                        v4.d.j(m0Var2);
                        return m0Var2;
                    default:
                        v4.d.m(i0Var2, "it");
                        return i0Var2.Q.f4573k;
                }
            case 7:
                a((b) obj);
                return lVar;
            case NezukoMenu.$stable /* 8 */:
                a((b) obj);
                return lVar;
            case 9:
                a((b) obj);
                return lVar;
            case 10:
                v0 v0Var = (v0) obj;
                v4.d.m(v0Var, "it");
                if (v0Var.q()) {
                    q0.q qVar = (q0.q) v0Var.f4600s;
                    q0.p pVar = qVar.C;
                    qVar.o();
                    if (!v4.d.c(pVar, qVar.C)) {
                        androidx.compose.ui.focus.a.x(qVar);
                    }
                }
                return lVar;
            case 11:
                c((c1) obj);
                return lVar;
            case 12:
                c((c1) obj);
                return lVar;
            case 13:
                v4.d.m(obj, "it");
                return Boolean.valueOf(!((k1) obj).q());
            case 14:
                b((i0) obj);
                return lVar;
            case 15:
                b((i0) obj);
                return lVar;
            case 16:
                b((i0) obj);
                return lVar;
            case 17:
                b((i0) obj);
                return lVar;
            case 18:
                b((i0) obj);
                return lVar;
            default:
                b((i0) obj);
                return lVar;
        }
    }
}
