package r;

/* JADX INFO: loaded from: classes.dex */
public final class j extends androidx.compose.ui.platform.j1 implements p0.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final s0.r f7612t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final s0.n f7613u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final float f7614v = 1.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final s0.d0 f7615w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public r0.f f7616x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public w1.i f7617y;
    public s0.z z;

    public j(s0.r rVar, s0.d0 d0Var) {
        this.f7612t = rVar;
        this.f7615w = d0Var;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0107  */
    /* JADX WARN: Code duplicated, block: B:37:0x011a  */
    /* JADX WARN: Code duplicated, block: B:38:0x013f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0143  */
    /* JADX WARN: Code duplicated, block: B:42:0x014a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0156  */
    /* JADX WARN: Code duplicated, block: B:44:0x017f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0185  */
    @Override // p0.e
    public final void a(g1.k0 k0Var) {
        s0.z zVarA;
        String str;
        s0.z zVar;
        float f9;
        int i9;
        s0.w wVar;
        s0.g gVar;
        v4.d.m(k0Var, "<this>");
        l0 l0Var = s0.z.f8414a;
        s0.n nVar = this.f7613u;
        s0.r rVar = this.f7612t;
        s0.d0 d0Var = this.f7615w;
        if (d0Var == l0Var) {
            if (rVar != null) {
                u0.f.e(k0Var, rVar.f8404a, 0L, 126);
            }
            if (nVar != null) {
                u0.f.d(k0Var, nVar, 0L, 0L, this.f7614v, null, 118);
            }
        } else {
            u0.c cVar = k0Var.f4532s;
            long jD = cVar.d();
            r0.f fVar = this.f7616x;
            int i10 = r0.f.f7803d;
            if ((fVar instanceof r0.f) && jD == fVar.f7804a && k0Var.getLayoutDirection() == this.f7617y) {
                zVarA = this.z;
                v4.d.j(zVarA);
            } else {
                zVarA = d0Var.a(cVar.d(), k0Var.getLayoutDirection(), k0Var);
            }
            s0.z zVar2 = zVarA;
            u0.j jVar = u0.j.f8953b;
            if (rVar != null) {
                long j5 = rVar.f8404a;
                u0.h.f8952p.getClass();
                int i11 = u0.g.f8950b;
                v4.d.m(zVar2, "outline");
                if (zVar2 instanceof s0.v) {
                    r0.d dVar = ((s0.v) zVar2).f8410h;
                    str = "outline";
                    k0Var.u(j5, s7.z.f(dVar.f7789a, dVar.f7790b), s7.z.i(dVar.c(), dVar.b()), 1.0f, jVar, null, i11);
                } else {
                    str = "outline";
                    if (!(zVar2 instanceof s0.w)) {
                        throw new androidx.fragment.app.q();
                    }
                    s0.w wVar2 = (s0.w) zVar2;
                    s0.g gVar2 = wVar2.f8412i;
                    if (gVar2 != null) {
                        k0Var.c(gVar2, j5, 1.0f, jVar, null, i11);
                    } else {
                        r0.e eVar = wVar2.f8411h;
                        float fB = r0.a.b(eVar.f7800h);
                        k0Var.h(j5, s7.z.f(eVar.f7793a, eVar.f7794b), s7.z.i(eVar.b(), eVar.a()), s7.z.c(fB, fB), jVar, 1.0f, null, i11);
                    }
                    if (nVar != null) {
                        f9 = this.f7614v;
                        u0.h.f8952p.getClass();
                        i9 = u0.g.f8950b;
                        zVar = zVar2;
                        v4.d.m(zVar, str);
                        if (zVar instanceof s0.v) {
                            r0.d dVar2 = ((s0.v) zVar).f8410h;
                            k0Var.y(nVar, s7.z.f(dVar2.f7789a, dVar2.f7790b), s7.z.i(dVar2.c(), dVar2.b()), f9, jVar, null, i9);
                        } else {
                            if (zVar instanceof s0.w) {
                                throw new androidx.fragment.app.q();
                            }
                            wVar = (s0.w) zVar;
                            gVar = wVar.f8412i;
                            if (gVar != null) {
                                k0Var.t(gVar, nVar, f9, jVar, null, i9);
                            } else {
                                r0.e eVar2 = wVar.f8411h;
                                float fB2 = r0.a.b(eVar2.f7800h);
                                k0Var.o(nVar, s7.z.f(eVar2.f7793a, eVar2.f7794b), s7.z.i(eVar2.b(), eVar2.a()), s7.z.c(fB2, fB2), f9, jVar, null, i9);
                            }
                        }
                    } else {
                        zVar = zVar2;
                    }
                    this.z = zVar;
                    this.f7616x = new r0.f(cVar.d());
                    this.f7617y = k0Var.getLayoutDirection();
                }
            } else {
                str = "outline";
            }
            if (nVar != null) {
                f9 = this.f7614v;
                u0.h.f8952p.getClass();
                i9 = u0.g.f8950b;
                zVar = zVar2;
                v4.d.m(zVar, str);
                if (zVar instanceof s0.v) {
                    r0.d dVar3 = ((s0.v) zVar).f8410h;
                    k0Var.y(nVar, s7.z.f(dVar3.f7789a, dVar3.f7790b), s7.z.i(dVar3.c(), dVar3.b()), f9, jVar, null, i9);
                } else {
                    if (zVar instanceof s0.w) {
                        throw new androidx.fragment.app.q();
                    }
                    wVar = (s0.w) zVar;
                    gVar = wVar.f8412i;
                    if (gVar != null) {
                        k0Var.t(gVar, nVar, f9, jVar, null, i9);
                    } else {
                        r0.e eVar3 = wVar.f8411h;
                        float fB3 = r0.a.b(eVar3.f7800h);
                        k0Var.o(nVar, s7.z.f(eVar3.f7793a, eVar3.f7794b), s7.z.i(eVar3.b(), eVar3.a()), s7.z.c(fB3, fB3), f9, jVar, null, i9);
                    }
                }
            } else {
                zVar = zVar2;
            }
            this.z = zVar;
            this.f7616x = new r0.f(cVar.d());
            this.f7617y = k0Var.getLayoutDirection();
        }
        k0Var.b();
    }

    @Override // n0.o
    public final /* synthetic */ n0.o c(n0.o oVar) {
        return a2.a.b(this, oVar);
    }

    public final boolean equals(Object obj) {
        j jVar = obj instanceof j ? (j) obj : null;
        return jVar != null && v4.d.c(this.f7612t, jVar.f7612t) && v4.d.c(this.f7613u, jVar.f7613u) && this.f7614v == jVar.f7614v && v4.d.c(this.f7615w, jVar.f7615w);
    }

    @Override // n0.o
    public final Object h(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }

    public final int hashCode() {
        s0.r rVar = this.f7612t;
        int iA = (rVar != null ? y6.j.a(rVar.f8404a) : 0) * 31;
        s0.n nVar = this.f7613u;
        return this.f7615w.hashCode() + a2.a.i(this.f7614v, (iA + (nVar != null ? nVar.hashCode() : 0)) * 31, 31);
    }

    @Override // n0.o
    public final /* synthetic */ boolean n(i7.c cVar) {
        return a2.a.a(this, cVar);
    }

    public final String toString() {
        return "Background(color=" + this.f7612t + ", brush=" + this.f7613u + ", alpha = " + this.f7614v + ", shape=" + this.f7615w + ')';
    }
}
