package r;

/* JADX INFO: loaded from: classes.dex */
public final class l extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ float f7650s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ s0.d0 f7651t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ g1.o1 f7652u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ s0.n f7653v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(float f9, s0.d0 d0Var, g1.o1 o1Var, s0.n nVar) {
        super(1);
        this.f7650s = f9;
        this.f7651t = d0Var;
        this.f7652u = o1Var;
        this.f7653v = nVar;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        p0.f fVar;
        p0.f fVar2;
        p0.b bVar = (p0.b) obj;
        v4.d.m(bVar, "$this$drawWithCache");
        float density = bVar.getDensity();
        float f9 = this.f7650s;
        if (density * f9 < 0.0f || r0.f.c(bVar.f7002s.d()) <= 0.0f) {
            o oVar = o.f7677t;
            fVar = new p0.f();
            fVar.f7006a = oVar;
            bVar.f7003t = fVar;
        } else {
            float f10 = 2;
            float fMin = Math.min(w1.d.a(f9, 0.0f) ? 1.0f : (float) Math.ceil(bVar.getDensity() * f9), (float) Math.ceil(r0.f.c(bVar.f7002s.d()) / f10));
            float f11 = fMin / f10;
            long jF = s7.z.f(f11, f11);
            long jI = s7.z.i(r0.f.d(bVar.f7002s.d()) - fMin, r0.f.b(bVar.f7002s.d()) - fMin);
            boolean z = f10 * fMin > r0.f.c(bVar.f7002s.d());
            s0.z zVarA = this.f7651t.a(bVar.f7002s.d(), bVar.f7002s.getLayoutDirection(), bVar);
            if (zVarA instanceof s0.w) {
                s0.n nVar = this.f7653v;
                s0.w wVar = (s0.w) zVarA;
                boolean zQ = j7.h.q(wVar.f8411h);
                r0.e eVar = wVar.f8411h;
                if (zQ) {
                    r rVar = new r(z, nVar, eVar.f7797e, f11, fMin, jF, jI, new u0.k(fMin, 0.0f, 0, 0, 30));
                    fVar2 = new p0.f();
                    fVar2.f7006a = rVar;
                } else {
                    g1.o1 o1Var = this.f7652u;
                    k kVar = (k) o1Var.f4562a;
                    if (kVar == null) {
                        kVar = new k();
                        kVar.f7635a = null;
                        kVar.f7636b = null;
                        kVar.f7637c = null;
                        kVar.f7638d = null;
                        o1Var.f4562a = kVar;
                    }
                    s0.x xVarE = kVar.f7638d;
                    if (xVarE == null) {
                        xVarE = androidx.compose.ui.graphics.a.e();
                        kVar.f7638d = xVarE;
                    }
                    s0.g gVar = (s0.g) xVarE;
                    gVar.c();
                    gVar.a(eVar);
                    if (!z) {
                        s0.g gVarE = androidx.compose.ui.graphics.a.e();
                        gVarE.a(new r0.e(fMin, fMin, eVar.b() - fMin, eVar.a() - fMin, s7.z.J(fMin, eVar.f7797e), s7.z.J(fMin, eVar.f7798f), s7.z.J(fMin, eVar.f7799g), s7.z.J(fMin, eVar.f7800h)));
                        gVar.b(gVar, gVarE, 0);
                    }
                    p pVar = new p(gVar, 1, nVar);
                    fVar2 = new p0.f();
                    fVar2.f7006a = pVar;
                }
                bVar.f7003t = fVar2;
                return fVar2;
            }
            if (!(zVarA instanceof s0.v)) {
                throw new androidx.fragment.app.q();
            }
            s0.n nVar2 = this.f7653v;
            if (z) {
                jF = r0.c.f7783b;
            }
            if (z) {
                jI = bVar.f7002s.d();
            }
            q qVar = new q(nVar2, jF, jI, z ? u0.j.f8953b : new u0.k(fMin, 0.0f, 0, 0, 30));
            fVar = new p0.f();
            fVar.f7006a = qVar;
            bVar.f7003t = fVar;
        }
        return fVar;
    }
}
