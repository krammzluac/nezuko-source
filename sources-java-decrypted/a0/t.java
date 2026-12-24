package a0;

import c0.j1;
import r.o1;

/* JADX INFO: loaded from: classes.dex */
public abstract class t implements o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f99a;

    public t(j1 j1Var, boolean z) {
        this.f99a = new a0(j1Var, z);
    }

    public abstract void e(t.o oVar, s7.y yVar);

    public final void f(u0.h hVar, float f9, long j5) {
        v4.d.m(hVar, "$this$drawStateLayer");
        a0 a0Var = this.f99a;
        a0Var.getClass();
        float fA = Float.isNaN(f9) ? q.a(hVar, a0Var.f22a, hVar.d()) : hVar.r(f9);
        float fFloatValue = ((Number) ((q.c) a0Var.f24c).c()).floatValue();
        if (fFloatValue > 0.0f) {
            long jB = s0.r.b(j5, fFloatValue);
            if (!a0Var.f22a) {
                u0.f.b(hVar, jB, fA, 0L, 124);
                return;
            }
            float fD = r0.f.d(hVar.d());
            float fB = r0.f.b(hVar.d());
            u0.b bVarA = hVar.A();
            long jB2 = bVarA.b();
            bVarA.a().e();
            bVarA.f8940a.f8946a.a().n(0.0f, 0.0f, fD, fB, 1);
            u0.f.b(hVar, jB, fA, 0L, 124);
            bVarA.a().a();
            bVarA.c(jB2);
        }
    }

    public abstract void g(t.o oVar);
}
