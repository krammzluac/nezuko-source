package p;

import android.content.res.Configuration;
import androidx.compose.ui.platform.c2;
import androidx.compose.ui.platform.h1;
import c0.j1;
import c0.n2;
import c0.v0;
import c0.w0;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import g1.c1;
import java.util.Map;
import q.x0;
import r.j2;
import r.u0;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6899s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f6900t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d0(int i9, Object obj) {
        super(1);
        this.f6899s = i9;
        this.f6900t = obj;
    }

    public final v0 a(w0 w0Var) {
        int i9 = this.f6899s;
        Object obj = this.f6900t;
        switch (i9) {
            case 12:
                v4.d.m(w0Var, "$this$DisposableEffect");
                return new u0(1, (c0.f0) obj);
            default:
                v4.d.m(w0Var, "$this$DisposableEffect");
                return new u0(3, (h1) obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004f A[PHI: r7
      0x004f: PHI (r7v5 p.m) = (r7v4 p.m), (r7v8 p.m) binds: [B:20:0x0062, B:15:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    public final q.z b(x0 x0Var) {
        m mVar;
        t tVar = t.f6975u;
        t tVar2 = t.f6974t;
        t tVar3 = t.f6973s;
        int i9 = this.f6899s;
        Object obj = this.f6900t;
        switch (i9) {
            case 0:
                v4.d.m(x0Var, "$this$null");
                q.z zVar = null;
                if (x0Var.a(tVar3, tVar2)) {
                    mVar = (m) ((e0) obj).f6905u.getValue();
                    if (mVar != null) {
                        zVar = mVar.f6947c;
                    }
                } else if (x0Var.a(tVar2, tVar)) {
                    mVar = (m) ((e0) obj).f6906v.getValue();
                    if (mVar != null) {
                        zVar = mVar.f6947c;
                    }
                } else {
                    zVar = y.f6999e;
                }
                return zVar == null ? y.f6999e : zVar;
            default:
                v4.d.m(x0Var, "$this$null");
                if (x0Var.a(tVar3, tVar2)) {
                    a2.a.v(((l0) obj).f6942t.getValue());
                } else if (x0Var.a(tVar2, tVar)) {
                    a2.a.v(((l0) obj).f6943u.getValue());
                }
                return y.f6998d;
        }
    }

    public final void c(Object obj) {
        switch (this.f6899s) {
            case NezukoMenu.$stable /* 8 */:
                v4.d.m(obj, "state");
                l0.z zVar = (l0.z) this.f6900t;
                if (zVar.f6253h) {
                    return;
                }
                synchronized (zVar.f6251f) {
                    l0.y yVar = zVar.f6254i;
                    v4.d.j(yVar);
                    yVar.c(obj);
                }
                return;
            default:
                v4.d.m(obj, "it");
                ((u7.g) this.f6900t).k(y6.l.f10897a);
                return;
        }
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        y6.l lVar = y6.l.f10897a;
        int i9 = this.f6899s;
        Object obj2 = this.f6900t;
        switch (i9) {
            case 0:
                return b((x0) obj);
            case 1:
                return b((x0) obj);
            case 2:
                q0.h hVar = (q0.h) obj;
                v4.d.m(hVar, "$this$focusProperties");
                hVar.b(!(((y0.a) ((y0.c) ((y0.b) obj2)).f10695a.getValue()).f10694a == 1));
                return lVar;
            case 3:
                float fFloatValue = ((Number) obj).floatValue();
                j2 j2Var = (j2) obj2;
                float f9 = j2Var.f() + fFloatValue + j2Var.f7631e;
                float fT = v4.d.t(f9, 0.0f, ((Number) j2Var.f7630d.getValue()).intValue());
                boolean z = !(f9 == fT);
                float f10 = fT - j2Var.f();
                int iX = i8.d.X(f10);
                j2Var.f7627a.a(Integer.valueOf(j2Var.f() + iX));
                j2Var.f7631e = f10 - iX;
                if (z) {
                    fFloatValue = f10;
                }
                return Float.valueOf(fFloatValue);
            case 4:
                ((s.f) obj2).f8062y = (e1.l) obj;
                return lVar;
            case 5:
            case 6:
            case 7:
            case 10:
            case 22:
            default:
                Throwable th = (Throwable) obj;
                switch (i9) {
                    case 13:
                        b1.c0 c0Var = (b1.c0) obj2;
                        s7.g gVar = c0Var.f2156u;
                        if (gVar != null) {
                            gVar.w(th);
                        }
                        c0Var.f2156u = null;
                        return lVar;
                    default:
                        ((z7.h) obj2).b();
                        return lVar;
                }
            case NezukoMenu.$stable /* 8 */:
                c(obj);
                return lVar;
            case 9:
                q0.q qVar = (q0.q) obj;
                v4.d.m(qVar, "destination");
                if (v4.d.c(qVar, (q0.q) obj2)) {
                    return Boolean.FALSE;
                }
                n0.n nVarN = g1.h.n(qVar, 1024);
                if (((q0.q) (nVarN instanceof q0.q ? nVarN : null)) != null) {
                    return Boolean.valueOf(androidx.compose.ui.focus.a.y(qVar));
                }
                throw new IllegalStateException("Focus search landed at the root.".toString());
            case 11:
                u0.h hVar2 = (u0.h) obj;
                v4.d.m(hVar2, "$this$null");
                ((w0.x) obj2).f9577b.a(hVar2);
                return lVar;
            case 12:
                return a((w0) obj);
            case 13:
                Throwable th2 = (Throwable) obj;
                switch (i9) {
                    case 13:
                        b1.c0 c0Var2 = (b1.c0) obj2;
                        s7.g gVar2 = c0Var2.f2156u;
                        if (gVar2 != null) {
                            gVar2.w(th2);
                        }
                        c0Var2.f2156u = null;
                        return lVar;
                    default:
                        ((z7.h) obj2).b();
                        return lVar;
                }
            case 14:
                g1.b bVar = (g1.b) obj;
                v4.d.m(bVar, "childOwner");
                if (bVar.j()) {
                    if (bVar.c().f4467b) {
                        bVar.h();
                    }
                    g1.a aVar = (g1.a) obj2;
                    for (Map.Entry entry : bVar.c().f4474i.entrySet()) {
                        g1.a.a(aVar, (e1.a) entry.getKey(), ((Number) entry.getValue()).intValue(), bVar.B());
                    }
                    c1 c1Var = bVar.B().A;
                    while (true) {
                        v4.d.j(c1Var);
                        if (!v4.d.c(c1Var, aVar.f4466a.B())) {
                            for (e1.a aVar2 : aVar.b(c1Var).keySet()) {
                                g1.a.a(aVar, aVar2, aVar.c(c1Var, aVar2), c1Var);
                            }
                            c1Var = c1Var.A;
                        }
                    }
                }
                return lVar;
            case 15:
                n0.m mVar = (n0.m) obj;
                v4.d.m(mVar, "it");
                ((d0.h) obj2).b(mVar);
                return Boolean.TRUE;
            case 16:
                c2 c2Var = (c2) obj;
                v4.d.m(c2Var, "it");
                androidx.compose.ui.platform.h0 h0Var = (androidx.compose.ui.platform.h0) obj2;
                int[] iArr = androidx.compose.ui.platform.h0.G;
                h0Var.getClass();
                if (c2Var.f936t.contains(c2Var)) {
                    h0Var.f993d.getSnapshotObserver().a(c2Var, h0Var.F, new androidx.compose.ui.platform.g0(h0Var, c2Var));
                }
                return lVar;
            case 17:
                Configuration configuration = (Configuration) obj;
                v4.d.m(configuration, "it");
                c0.x0 x0Var = androidx.compose.ui.platform.o0.f1054a;
                ((n2) ((j1) obj2)).a(configuration);
                return lVar;
            case 18:
                return a((w0) obj);
            case 19:
                c(obj);
                return lVar;
            case 20:
                i1.r rVar = (i1.r) obj;
                v4.d.m(rVar, "$this$fakeSemanticsNode");
                i1.p.a(rVar, ((i1.c) obj2).f5149a);
                return lVar;
            case 21:
                p1.q qVar2 = (p1.q) obj;
                v4.d.m(qVar2, "it");
                int i10 = qVar2.f7040c;
                int i11 = qVar2.f7041d;
                Object obj3 = qVar2.f7042e;
                p1.l lVar2 = qVar2.f7039b;
                v4.d.m(lVar2, "fontWeight");
                return ((p1.r) ((p1.f) obj2).a(new p1.q(null, lVar2, i10, i11, obj3))).f7043s;
            case 23:
                return obj == ((z6.a) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 24:
                Map.Entry entry2 = (Map.Entry) obj;
                v4.d.m(entry2, "it");
                z6.e eVar = (z6.e) obj2;
                eVar.getClass();
                StringBuilder sb = new StringBuilder();
                Object key = entry2.getKey();
                sb.append(key == eVar ? "(this Map)" : String.valueOf(key));
                sb.append('=');
                Object value = entry2.getValue();
                sb.append(value != eVar ? String.valueOf(value) : "(this Map)");
                return sb.toString();
            case 25:
                o7.e eVar2 = (o7.e) obj;
                v4.d.m(eVar2, "it");
                return r7.i.V0((CharSequence) obj2, eVar2);
        }
    }
}
