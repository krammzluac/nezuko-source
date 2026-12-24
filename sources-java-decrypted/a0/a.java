package a0;

import android.content.Context;
import android.graphics.Canvas;
import c0.d2;
import c0.e0;
import c0.j1;
import c0.m1;
import c0.s2;
import c0.v2;
import com.google.android.gms.internal.measurement.r4;
import g1.k0;
import java.util.ArrayList;
import java.util.Map;
import r.j0;

/* JADX INFO: loaded from: classes.dex */
public final class a extends t implements d2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f13c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s2 f14d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s2 f15e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f16f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m1 f17g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m1 f18h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f19i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f20j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j0 f21k;

    public a(boolean z, float f9, j1 j1Var, j1 j1Var2, r rVar) {
        super(j1Var2, z);
        this.f12b = z;
        this.f13c = f9;
        this.f14d = j1Var;
        this.f15e = j1Var2;
        this.f16f = rVar;
        v2 v2Var = v2.f2645a;
        this.f17g = e0.z(null, v2Var);
        this.f18h = e0.z(Boolean.TRUE, v2Var);
        this.f19i = r0.f.f7801b;
        this.f20j = -1;
        this.f21k = new j0(3, this);
    }

    @Override // c0.d2
    public final void a() {
        h();
    }

    @Override // c0.d2
    public final void b() {
    }

    @Override // c0.d2
    public final void c() {
        h();
    }

    @Override // r.o1
    public final void d(k0 k0Var) {
        int iG;
        v4.d.m(k0Var, "<this>");
        u0.c cVar = k0Var.f4532s;
        this.f19i = cVar.d();
        float f9 = this.f13c;
        if (Float.isNaN(f9)) {
            iG = i8.d.X(q.a(k0Var, this.f12b, cVar.d()));
        } else {
            iG = k0Var.g(f9);
        }
        this.f20j = iG;
        long j5 = ((s0.r) this.f14d.getValue()).f8404a;
        float f10 = ((h) this.f15e.getValue()).f57d;
        k0Var.b();
        f(k0Var, f9, j5);
        s0.p pVarA = cVar.f8943t.a();
        ((Boolean) this.f18h.getValue()).booleanValue();
        s sVar = (s) this.f17g.getValue();
        if (sVar != null) {
            sVar.e(cVar.d(), this.f20j, j5, f10);
            Canvas canvas = s0.c.f8366a;
            v4.d.m(pVarA, "<this>");
            sVar.draw(((s0.b) pVarA).f8356a);
        }
    }

    @Override // a0.t
    public final void e(t.o oVar, s7.y yVar) {
        v4.d.m(oVar, "interaction");
        v4.d.m(yVar, "scope");
        r rVar = this.f16f;
        rVar.getClass();
        r4 r4Var = rVar.f90v;
        r4Var.getClass();
        s sVar = (s) ((Map) r4Var.f3123t).get(this);
        if (sVar == null) {
            ArrayList arrayList = rVar.f89u;
            v4.d.m(arrayList, "<this>");
            sVar = (s) (arrayList.isEmpty() ? null : arrayList.remove(0));
            if (sVar == null) {
                int i9 = rVar.f91w;
                ArrayList arrayList2 = rVar.f88t;
                if (i9 > v4.d.K(arrayList2)) {
                    Context context = rVar.getContext();
                    v4.d.l(context, "context");
                    sVar = new s(context);
                    rVar.addView(sVar);
                    arrayList2.add(sVar);
                } else {
                    sVar = (s) arrayList2.get(rVar.f91w);
                    v4.d.m(sVar, "rippleHostView");
                    a aVar = (a) ((Map) r4Var.f3124u).get(sVar);
                    if (aVar != null) {
                        aVar.f17g.a(null);
                        r4Var.i(aVar);
                        sVar.c();
                    }
                }
                int i10 = rVar.f91w;
                if (i10 < rVar.f87s - 1) {
                    rVar.f91w = i10 + 1;
                } else {
                    rVar.f91w = 0;
                }
            }
            ((Map) r4Var.f3123t).put(this, sVar);
            ((Map) r4Var.f3124u).put(sVar, this);
        }
        sVar.b(oVar, this.f12b, this.f19i, this.f20j, ((s0.r) this.f14d.getValue()).f8404a, ((h) this.f15e.getValue()).f57d, this.f21k);
        this.f17g.a(sVar);
    }

    @Override // a0.t
    public final void g(t.o oVar) {
        v4.d.m(oVar, "interaction");
        s sVar = (s) this.f17g.getValue();
        if (sVar != null) {
            sVar.d();
        }
    }

    public final void h() {
        r rVar = this.f16f;
        rVar.getClass();
        this.f17g.a(null);
        r4 r4Var = rVar.f90v;
        r4Var.getClass();
        s sVar = (s) ((Map) r4Var.f3123t).get(this);
        if (sVar != null) {
            sVar.c();
            r4Var.i(this);
            rVar.f89u.add(sVar);
        }
    }
}
