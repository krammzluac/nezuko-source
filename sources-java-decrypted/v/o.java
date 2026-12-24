package v;

import a8.r;
import androidx.compose.ui.platform.n1;
import c0.d0;
import c0.e0;
import c0.h2;
import c0.l1;
import g1.i0;
import g1.m0;
import g1.o0;
import g1.p0;
import g1.r0;
import j7.v;
import java.net.Proxy;
import java.net.URI;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import s7.z;

/* JADX INFO: loaded from: classes.dex */
public final class o extends j7.i implements i7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f9084s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f9085t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f9086u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Object f9087v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(Object obj, Object obj2, Object obj3, int i9) {
        super(0);
        this.f9084s = i9;
        this.f9085t = obj;
        this.f9086u = obj2;
        this.f9087v = obj3;
    }

    public final List a() {
        List listP;
        int i9 = this.f9084s;
        Object obj = this.f9085t;
        Object obj2 = this.f9087v;
        Object obj3 = this.f9086u;
        switch (i9) {
            case 5:
                s4.h hVar = ((a8.f) obj).f407b;
                if (hVar == null || (listP = hVar.p((String) obj2, (List) obj3)) == null) {
                    listP = (List) obj3;
                }
                List<Certificate> list = listP;
                ArrayList arrayList = new ArrayList(r7.e.y0(list));
                for (Certificate certificate : list) {
                    if (certificate == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                    }
                    arrayList.add((X509Certificate) certificate);
                }
                return arrayList;
            case 6:
                s4.h hVar2 = ((a8.f) obj).f407b;
                v4.d.j(hVar2);
                return hVar2.p(((a8.a) obj2).f369a.f473e, ((a8.n) obj3).a());
            default:
                Proxy proxy = (Proxy) obj3;
                if (proxy != null) {
                    return v4.d.T(proxy);
                }
                URI uriG = ((r) obj2).g();
                if (uriG.getHost() == null) {
                    return b8.c.j(Proxy.NO_PROXY);
                }
                List<Proxy> listSelect = ((e8.o) obj).f4289e.f379k.select(uriG);
                List<Proxy> list2 = listSelect;
                return (list2 == null || list2.isEmpty()) ? b8.c.j(Proxy.NO_PROXY) : b8.c.u(listSelect);
        }
    }

    @Override // i7.a
    public final Object invoke() {
        y6.l lVar = y6.l.f10897a;
        switch (this.f9084s) {
            case 0:
                p pVar = (p) this.f9085t;
                r0.d dVarF = p.f(pVar, (e1.l) this.f9086u, (i7.a) this.f9087v);
                if (dVarF == null) {
                    return null;
                }
                j jVar = pVar.f9088v;
                if (jVar == null) {
                    v4.d.q0("responder");
                    throw null;
                }
                s.f fVar = (s.f) jVar;
                if (!(!w1.h.a(fVar.B, 0L))) {
                    throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.".toString());
                }
                long jI = fVar.i(dVarF, fVar.B);
                return dVarF.f(z.f(-r0.c.c(jI), -r0.c.d(jI)));
            case 1:
                m57invoke();
                return lVar;
            case 2:
                m57invoke();
                return lVar;
            case 3:
                m57invoke();
                return lVar;
            case 4:
                m57invoke();
                return lVar;
            case 5:
                return a();
            case 6:
                return a();
            default:
                return a();
        }
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m57invoke() {
        d0 d0Var;
        int i9 = this.f9084s;
        int i10 = 0;
        Object obj = this.f9087v;
        Object obj2 = this.f9086u;
        Object obj3 = this.f9085t;
        switch (i9) {
            case 1:
                i7.e eVar = (i7.e) obj3;
                l1 l1Var = e0.f2458a;
                if (eVar != null) {
                    d0Var = (d0) obj2;
                    d0Var.S(200, l1Var);
                    e0.x(d0Var, eVar);
                } else {
                    d0Var = (d0) obj2;
                    d0Var.getClass();
                    if (d0Var.f2450v && obj != null && !v4.d.c(obj, c0.l.f2533s)) {
                        d0Var.S(200, l1Var);
                        v.e(2, obj);
                        e0.x(d0Var, (i7.e) obj);
                    } else if (!d0Var.f2446r.isEmpty()) {
                        h2 h2Var = d0Var.D;
                        int iF = h2Var.f();
                        int i11 = h2Var.f2497g;
                        int i12 = h2Var.f2498h;
                        int[] iArr = h2Var.f2492b;
                        Object objI = i11 < i12 ? h2Var.i(iArr, i11) : null;
                        Object objE = h2Var.e();
                        d0Var.Z(objI, iF, objE);
                        d0Var.T(null, e0.i(iArr, h2Var.f2497g));
                        d0Var.G();
                        h2Var.d();
                        d0Var.a0(objI, iF, objE);
                    } else {
                        d0Var.f2440l = d0Var.D.k() + d0Var.f2440l;
                    }
                }
                d0Var.q(false);
                break;
            case 2:
                m0 m0Var = (m0) obj3;
                d0.h hVarM = m0Var.G.f4563a.m();
                int i13 = hVarM.f3809u;
                if (i13 > 0) {
                    Object[] objArr = hVarM.f3807s;
                    int i14 = 0;
                    do {
                        m0 m0Var2 = ((i0) objArr[i14]).Q.f4574l;
                        v4.d.j(m0Var2);
                        m0Var2.A = m0Var2.z;
                        m0Var2.z = false;
                        i14++;
                    } while (i14 < i13);
                }
                d0.h hVarM2 = ((p0) obj2).f4563a.m();
                int i15 = hVarM2.f3809u;
                if (i15 > 0) {
                    Object[] objArr2 = hVarM2.f3807s;
                    int i16 = 0;
                    do {
                        i0 i0Var = (i0) objArr2[i16];
                        if (i0Var.f4511a0 == 2) {
                            i0Var.f4511a0 = 3;
                        }
                        i16++;
                    } while (i16 < i15);
                }
                m0Var.F(g1.g.f4499w);
                ((r0) obj).U().d();
                m0Var.F(g1.g.f4500x);
                d0.h hVarM3 = m0Var.G.f4563a.m();
                int i17 = hVarM3.f3809u;
                if (i17 > 0) {
                    Object[] objArr3 = hVarM3.f3807s;
                    do {
                        m0 m0Var3 = ((i0) objArr3[i10]).Q.f4574l;
                        v4.d.j(m0Var3);
                        if (!m0Var3.z) {
                            m0Var3.O();
                        }
                        i10++;
                    } while (i10 < i17);
                }
                break;
            case 3:
                p0 p0Var = (p0) obj3;
                i0 i0Var2 = p0Var.f4563a;
                i0Var2.N = 0;
                d0.h hVarM4 = i0Var2.m();
                int i18 = hVarM4.f3809u;
                if (i18 > 0) {
                    Object[] objArr4 = hVarM4.f3807s;
                    int i19 = 0;
                    do {
                        i0 i0Var3 = (i0) objArr4[i19];
                        i0Var3.M = i0Var3.L;
                        i0Var3.L = Integer.MAX_VALUE;
                        if (i0Var3.Z == 2) {
                            i0Var3.Z = 3;
                        }
                        i19++;
                    } while (i19 < i18);
                }
                o0 o0Var = (o0) obj2;
                o0Var.F(g1.g.A);
                ((i0) obj).P.f4608b.U().d();
                i0 i0Var4 = p0Var.f4563a;
                d0.h hVarM5 = i0Var4.m();
                int i20 = hVarM5.f3809u;
                if (i20 > 0) {
                    Object[] objArr5 = hVarM5.f3807s;
                    do {
                        i0 i0Var5 = (i0) objArr5[i10];
                        if (i0Var5.M != i0Var5.L) {
                            i0Var4.A();
                            i0Var4.p();
                            if (i0Var5.L == Integer.MAX_VALUE) {
                                i0Var5.x();
                            }
                        }
                        i10++;
                    } while (i10 < i20);
                }
                o0Var.F(g1.g.B);
                break;
            default:
                androidx.compose.ui.platform.a aVar = (androidx.compose.ui.platform.a) obj3;
                aVar.removeOnAttachStateChangeListener((i.f) obj2);
                n1 n1Var = (n1) obj;
                v4.d.m(n1Var, "listener");
                a6.b.x(aVar).f10574a.remove(n1Var);
                break;
        }
    }
}
