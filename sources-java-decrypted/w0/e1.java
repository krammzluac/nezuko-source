package w0;

import c0.m1;
import c0.u1;
import c0.v2;

/* JADX INFO: loaded from: classes.dex */
public final class e1 extends v0.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m1 f9474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m1 f9475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final x f9476f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c0.f0 f9477g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m1 f9478h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9479i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public s0.s f9480j;

    public e1() {
        this.f9090b = 1.0f;
        this.f9091c = w1.i.f9613s;
        r0.f fVar = new r0.f(r0.f.f7801b);
        v2 v2Var = v2.f2645a;
        this.f9474d = c0.e0.z(fVar, v2Var);
        this.f9475e = c0.e0.z(Boolean.FALSE, v2Var);
        x xVar = new x();
        xVar.f9580e = new r.j0(8, this);
        this.f9476f = xVar;
        this.f9478h = c0.e0.z(Boolean.TRUE, v2Var);
        this.f9479i = 1.0f;
    }

    @Override // v0.a
    public final long a() {
        return ((r0.f) this.f9474d.getValue()).f7804a;
    }

    @Override // v0.a
    public final void b(u0.h hVar) {
        v4.d.m(hVar, "<this>");
        s0.s sVar = this.f9480j;
        x xVar = this.f9476f;
        if (sVar == null) {
            sVar = (s0.s) xVar.f9581f.getValue();
        }
        if (((Boolean) this.f9475e.getValue()).booleanValue() && hVar.getLayoutDirection() == w1.i.f9614t) {
            long jL = hVar.l();
            u0.b bVarA = hVar.A();
            long jB = bVarA.b();
            bVarA.a().e();
            s0.p pVarA = bVarA.f8940a.f8946a.a();
            pVarA.o(r0.c.c(jL), r0.c.d(jL));
            pVarA.l();
            pVarA.o(-r0.c.c(jL), -r0.c.d(jL));
            xVar.e(hVar, this.f9479i, sVar);
            bVarA.a().a();
            bVarA.c(jB);
        } else {
            xVar.e(hVar, this.f9479i, sVar);
        }
        m1 m1Var = this.f9478h;
        if (((Boolean) m1Var.getValue()).booleanValue()) {
            m1Var.a(Boolean.FALSE);
        }
    }

    public final void c(String str, float f9, float f10, i7.g gVar, c0.m mVar, int i9) {
        v4.d.m(str, "name");
        v4.d.m(gVar, "content");
        c0.d0 d0Var = (c0.d0) mVar;
        d0Var.V(1264894527);
        x xVar = this.f9476f;
        xVar.getClass();
        b bVar = xVar.f9577b;
        bVar.getClass();
        bVar.f9424i = str;
        bVar.c();
        if (xVar.f9582g != f9) {
            xVar.f9582g = f9;
            xVar.f9578c = true;
            xVar.f9580e.invoke();
        }
        if (xVar.f9583h != f10) {
            xVar.f9583h = f10;
            xVar.f9578c = true;
            xVar.f9580e.invoke();
        }
        c0.o oVarB = c0.e0.B(d0Var);
        c0.f0 j0Var = this.f9477g;
        if (j0Var == null || j0Var.g()) {
            v4.d.m(bVar, "root");
            w wVar = new w(bVar);
            Object obj = c0.k0.f2528a;
            j0Var = new c0.j0(oVarB, wVar);
        }
        this.f9477g = j0Var;
        j0Var.e(q4.a.D(new s.c0(gVar, 4, this), true, -1916507005));
        c0.e0.b(j0Var, new p.d0(12, j0Var), d0Var);
        u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new d1(this, str, f9, f10, gVar, i9);
    }
}
