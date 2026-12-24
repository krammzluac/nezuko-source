package a0;

import c0.d2;
import c0.j1;
import c0.s2;
import g1.k0;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c extends t implements d2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f31b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f32c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s2 f33d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s2 f34e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l0.v f35f;

    public c(boolean z, float f9, j1 j1Var, j1 j1Var2) {
        super(j1Var2, z);
        this.f31b = z;
        this.f32c = f9;
        this.f33d = j1Var;
        this.f34e = j1Var2;
        this.f35f = new l0.v();
    }

    @Override // c0.d2
    public final void a() {
        this.f35f.clear();
    }

    @Override // c0.d2
    public final void b() {
    }

    @Override // c0.d2
    public final void c() {
        this.f35f.clear();
    }

    @Override // r.o1
    public final void d(k0 k0Var) {
        long j5;
        k0 k0Var2 = k0Var;
        v4.d.m(k0Var2, "<this>");
        long j9 = ((s0.r) this.f33d.getValue()).f8404a;
        k0Var.b();
        f(k0Var2, this.f32c, j9);
        Object it = this.f35f.f6228t.iterator();
        while (((l0.d0) it).hasNext()) {
            p pVar = (p) ((Map.Entry) ((l0.c0) it).next()).getValue();
            float f9 = ((h) this.f34e.getValue()).f57d;
            if (f9 == 0.0f) {
                j5 = j9;
            } else {
                long jB = s0.r.b(j9, f9);
                pVar.getClass();
                Float f10 = pVar.f77d;
                u0.c cVar = k0Var2.f4532s;
                if (f10 == null) {
                    long jD = cVar.d();
                    float f11 = q.f86a;
                    pVar.f77d = Float.valueOf(Math.max(r0.f.d(jD), r0.f.b(jD)) * 0.3f);
                }
                Float f12 = pVar.f78e;
                boolean z = pVar.f76c;
                if (f12 == null) {
                    float f13 = pVar.f75b;
                    pVar.f78e = Float.valueOf(Float.isNaN(f13) ? q.a(k0Var2, z, cVar.d()) : k0Var2.r(f13));
                }
                if (pVar.f74a == null) {
                    pVar.f74a = new r0.c(cVar.l());
                }
                if (pVar.f79f == null) {
                    pVar.f79f = new r0.c(s7.z.f(r0.f.d(cVar.d()) / 2.0f, r0.f.b(cVar.d()) / 2.0f));
                }
                float fFloatValue = (!((Boolean) pVar.f85l.getValue()).booleanValue() || ((Boolean) pVar.f84k.getValue()).booleanValue()) ? ((Number) pVar.f80g.c()).floatValue() : 1.0f;
                Float f14 = pVar.f77d;
                v4.d.j(f14);
                float fFloatValue2 = f14.floatValue();
                Float f15 = pVar.f78e;
                v4.d.j(f15);
                float fFloatValue3 = f15.floatValue();
                float fFloatValue4 = ((Number) pVar.f81h.c()).floatValue();
                float f16 = 1;
                float f17 = (fFloatValue4 * fFloatValue3) + ((f16 - fFloatValue4) * fFloatValue2);
                r0.c cVar2 = pVar.f74a;
                v4.d.j(cVar2);
                float fC = r0.c.c(cVar2.f7787a);
                r0.c cVar3 = pVar.f79f;
                v4.d.j(cVar3);
                j5 = j9;
                float fC2 = r0.c.c(cVar3.f7787a);
                q.c cVar4 = pVar.f82i;
                float fFloatValue5 = ((Number) cVar4.c()).floatValue();
                float f18 = (fFloatValue5 * fC2) + ((f16 - fFloatValue5) * fC);
                r0.c cVar5 = pVar.f74a;
                v4.d.j(cVar5);
                float fD = r0.c.d(cVar5.f7787a);
                r0.c cVar6 = pVar.f79f;
                v4.d.j(cVar6);
                float fD2 = r0.c.d(cVar6.f7787a);
                float fFloatValue6 = ((Number) cVar4.c()).floatValue();
                long jF = s7.z.f(f18, (fFloatValue6 * fD2) + ((f16 - fFloatValue6) * fD));
                long jB2 = s0.r.b(jB, s0.r.d(jB) * fFloatValue);
                if (z) {
                    float fD3 = r0.f.d(cVar.d());
                    float fB = r0.f.b(cVar.d());
                    u0.b bVar = cVar.f8943t;
                    long jB3 = bVar.b();
                    bVar.a().e();
                    bVar.f8940a.f8946a.a().n(0.0f, 0.0f, fD3, fB, 1);
                    u0.f.b(k0Var, jB2, f17, jF, 120);
                    bVar.a().a();
                    bVar.c(jB3);
                } else {
                    u0.f.b(k0Var, jB2, f17, jF, 120);
                }
            }
            k0Var2 = k0Var;
            j9 = j5;
        }
    }

    @Override // a0.t
    public final void e(t.o oVar, s7.y yVar) {
        Object objC0;
        v4.d.m(oVar, "interaction");
        v4.d.m(yVar, "scope");
        l0.v vVar = this.f35f;
        Iterator it = vVar.f6228t.iterator();
        while (it.hasNext()) {
            p pVar = (p) ((Map.Entry) it.next()).getValue();
            pVar.f85l.a(Boolean.TRUE);
            y6.l lVar = y6.l.f10897a;
            do {
                s7.n nVar = pVar.f83j;
                objC0 = nVar.c0(nVar.M(), lVar);
                if (objC0 == s7.z.f8681d || objC0 == s7.z.f8682e) {
                    break;
                }
            } while (objC0 == s7.z.f8683f);
        }
        boolean z = this.f31b;
        p pVar2 = new p(z ? new r0.c(oVar.f8703a) : null, this.f32c, z);
        vVar.put(oVar, pVar2);
        j7.v.o(yVar, null, 0, new b(pVar2, this, oVar, null), 3);
    }

    @Override // a0.t
    public final void g(t.o oVar) {
        Object objC0;
        v4.d.m(oVar, "interaction");
        p pVar = (p) this.f35f.get(oVar);
        if (pVar != null) {
            pVar.f85l.a(Boolean.TRUE);
            y6.l lVar = y6.l.f10897a;
            do {
                s7.n nVar = pVar.f83j;
                objC0 = nVar.c0(nVar.M(), lVar);
                if (objC0 == s7.z.f8681d || objC0 == s7.z.f8682e) {
                    return;
                }
            } while (objC0 == s7.z.f8683f);
        }
    }
}
