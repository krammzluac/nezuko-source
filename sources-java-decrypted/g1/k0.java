package g1;

import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class k0 implements u0.h {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final u0.c f4532s = new u0.c();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public o f4533t;

    @Override // u0.h
    public final u0.b A() {
        return this.f4532s.f8943t;
    }

    @Override // w1.b
    public final float D(int i9) {
        return this.f4532s.D(i9);
    }

    @Override // w1.b
    public final float E(float f9) {
        return f9 / this.f4532s.getDensity();
    }

    @Override // u0.h
    public final void G(s0.d dVar, long j5, long j9, long j10, long j11, float f9, u0.e eVar, s0.s sVar, int i9, int i10) {
        v4.d.m(dVar, "image");
        v4.d.m(eVar, "style");
        this.f4532s.G(dVar, j5, j9, j10, j11, f9, eVar, sVar, i9, i10);
    }

    public final void a(s0.p pVar, long j5, c1 c1Var, o oVar) {
        v4.d.m(pVar, "canvas");
        v4.d.m(c1Var, "coordinator");
        o oVar2 = this.f4533t;
        this.f4533t = oVar;
        w1.i iVar = c1Var.f4491y.I;
        u0.c cVar = this.f4532s;
        u0.a aVar = cVar.f8942s;
        w1.b bVar = aVar.f8936a;
        w1.i iVar2 = aVar.f8937b;
        s0.p pVar2 = aVar.f8938c;
        long j9 = aVar.f8939d;
        aVar.f8936a = c1Var;
        v4.d.m(iVar, "<set-?>");
        aVar.f8937b = iVar;
        aVar.f8938c = pVar;
        aVar.f8939d = j5;
        pVar.e();
        oVar.a(this);
        pVar.a();
        u0.a aVar2 = cVar.f8942s;
        aVar2.getClass();
        v4.d.m(bVar, "<set-?>");
        aVar2.f8936a = bVar;
        v4.d.m(iVar2, "<set-?>");
        aVar2.f8937b = iVar2;
        v4.d.m(pVar2, "<set-?>");
        aVar2.f8938c = pVar2;
        aVar2.f8939d = j9;
        this.f4533t = oVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        n0.n nVar;
        o oVar;
        s0.p pVarA = this.f4532s.f8943t.a();
        n nVar2 = this.f4533t;
        v4.d.j(nVar2);
        n0.n nVar3 = ((n0.n) nVar2).f6639s.f6643w;
        if (nVar3 != null && (nVar3.f6641u & 4) != 0) {
            while (true) {
                if (nVar != 0) {
                    int i9 = nVar.f6640t;
                    if ((i9 & 2) == 0) {
                        if ((i9 & 4) != 0) {
                            oVar = (o) nVar;
                            break;
                        }
                        nVar = nVar.f6643w;
                    }
                }
                nVar = nVar3;
                oVar = null;
                break;
            }
        } else {
            nVar = nVar3;
            oVar = null;
            break;
        }
        if (oVar == null) {
            c1 c1VarP = h.p(nVar2, 4);
            if (c1VarP.l0() == nVar2) {
                c1VarP = c1VarP.z;
                v4.d.j(c1VarP);
            }
            c1VarP.x0(pVarA);
            return;
        }
        v4.d.m(pVarA, "canvas");
        c1 c1VarP2 = h.p(oVar, 4);
        long jG0 = q4.a.G0(c1VarP2.f4110u);
        i0 i0Var = c1VarP2.f4491y;
        i0Var.getClass();
        h.s(i0Var).getSharedDrawScope().a(pVarA, jG0, c1VarP2, oVar);
    }

    public final void c(s0.g gVar, long j5, float f9, u0.e eVar, s0.s sVar, int i9) {
        v4.d.m(eVar, "style");
        this.f4532s.h(gVar, j5, f9, eVar, sVar, i9);
    }

    @Override // u0.h
    public final long d() {
        return this.f4532s.d();
    }

    @Override // u0.h
    public final void e(long j5, float f9, long j9, float f10, u0.e eVar, s0.s sVar, int i9) {
        v4.d.m(eVar, "style");
        this.f4532s.e(j5, f9, j9, f10, eVar, sVar, i9);
    }

    @Override // w1.b
    public final int g(float f9) {
        u0.c cVar = this.f4532s;
        cVar.getClass();
        return y1.b(f9, cVar);
    }

    @Override // w1.b
    public final float getDensity() {
        return this.f4532s.getDensity();
    }

    @Override // u0.h
    public final w1.i getLayoutDirection() {
        return this.f4532s.f8942s.f8937b;
    }

    public final void h(long j5, long j9, long j10, long j11, u0.e eVar, float f9, s0.s sVar, int i9) {
        u0.c cVar = this.f4532s;
        cVar.f8942s.f8938c.b(r0.c.c(j9), r0.c.d(j9), r0.f.d(j10) + r0.c.c(j9), r0.f.b(j10) + r0.c.d(j9), r0.a.b(j11), r0.a.c(j11), u0.c.a(cVar, j5, eVar, f9, sVar, i9));
    }

    @Override // w1.b
    public final float k() {
        return this.f4532s.k();
    }

    @Override // u0.h
    public final long l() {
        return this.f4532s.l();
    }

    @Override // u0.h
    public final void o(s0.n nVar, long j5, long j9, long j10, float f9, u0.e eVar, s0.s sVar, int i9) {
        v4.d.m(nVar, "brush");
        v4.d.m(eVar, "style");
        this.f4532s.o(nVar, j5, j9, j10, f9, eVar, sVar, i9);
    }

    @Override // w1.b
    public final long p(long j5) {
        u0.c cVar = this.f4532s;
        cVar.getClass();
        return y1.e(j5, cVar);
    }

    @Override // w1.b
    public final float r(float f9) {
        return this.f4532s.getDensity() * f9;
    }

    @Override // w1.b
    public final float s(long j5) {
        u0.c cVar = this.f4532s;
        cVar.getClass();
        return y1.d(j5, cVar);
    }

    @Override // u0.h
    public final void t(s0.x xVar, s0.n nVar, float f9, u0.e eVar, s0.s sVar, int i9) {
        v4.d.m(xVar, "path");
        v4.d.m(nVar, "brush");
        v4.d.m(eVar, "style");
        this.f4532s.t(xVar, nVar, f9, eVar, sVar, i9);
    }

    @Override // u0.h
    public final void u(long j5, long j9, long j10, float f9, u0.e eVar, s0.s sVar, int i9) {
        v4.d.m(eVar, "style");
        this.f4532s.u(j5, j9, j10, f9, eVar, sVar, i9);
    }

    @Override // u0.h
    public final void y(s0.n nVar, long j5, long j9, float f9, u0.e eVar, s0.s sVar, int i9) {
        v4.d.m(nVar, "brush");
        v4.d.m(eVar, "style");
        this.f4532s.y(nVar, j5, j9, f9, eVar, sVar, i9);
    }
}
