package b1;

import s.z1;
import s7.n1;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements w1.b, c7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final c7.e f2154s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ d0 f2155t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public s7.g f2156u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public j f2157v = j.f2202t;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final c7.k f2158w = c7.k.f2744s;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ d0 f2159x;

    public c0(d0 d0Var, s7.h hVar) {
        this.f2159x = d0Var;
        this.f2154s = hVar;
        this.f2155t = d0Var;
    }

    @Override // w1.b
    public final float D(int i9) {
        return this.f2155t.f2165u.D(i9);
    }

    @Override // w1.b
    public final float E(float f9) {
        return this.f2155t.f2165u.E(f9);
    }

    public final Object a(j jVar, e7.a aVar) {
        s7.h hVar = new s7.h(1, v4.d.N(aVar));
        hVar.q();
        this.f2157v = jVar;
        this.f2156u = hVar;
        return hVar.p();
    }

    public final long b() {
        d0 d0Var = this.f2159x;
        long jP = d0Var.f2165u.p(d0Var.f2164t.e());
        e1.l lVar = d0Var.f2163s;
        long jV = lVar != null ? lVar.v() : 0L;
        return s7.z.i(Math.max(0.0f, r0.f.d(jP) - ((int) (jV >> 32))) / 2.0f, Math.max(0.0f, r0.f.b(jP) - ((int) (jV & 4294967295L))) / 2.0f);
    }

    @Override // w1.b
    public final int g(float f9) {
        return this.f2155t.f2165u.g(f9);
    }

    @Override // c7.e
    public final c7.j getContext() {
        return this.f2158w;
    }

    @Override // w1.b
    public final float getDensity() {
        return this.f2155t.f2165u.getDensity();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [i7.e] */
    /* JADX WARN: Type inference failed for: r8v0, types: [long] */
    /* JADX WARN: Type inference failed for: r8v1, types: [s7.x0] */
    /* JADX WARN: Type inference failed for: r8v4, types: [s7.x0] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    public final Object h(long j5, i7.e eVar, c7.e eVar2) {
        z zVar;
        s7.g gVar;
        if (eVar2 instanceof z) {
            zVar = (z) eVar2;
            int i9 = zVar.f2246v;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zVar.f2246v = i9 - Integer.MIN_VALUE;
            } else {
                zVar = new z(this, eVar2);
            }
        } else {
            zVar = new z(this, eVar2);
        }
        Object objInvoke = zVar.f2244t;
        d7.a aVar = d7.a.f4017s;
        int i10 = zVar.f2246v;
        try {
            if (i10 == 0) {
                c6.w(objInvoke);
                if (j5 <= 0 && (gVar = this.f2156u) != null) {
                    gVar.resumeWith(c6.i(new k(j5)));
                }
                n1 n1VarO = j7.v.o(this.f2159x.A, null, 0, new a0(j5, this, null), 3);
                zVar.f2243s = n1VarO;
                zVar.f2246v = 1;
                objInvoke = eVar.invoke(this, zVar);
                j5 = n1VarO;
                if (objInvoke == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n1 n1Var = zVar.f2243s;
                c6.w(objInvoke);
                j5 = n1Var;
            }
            j5.a(null);
            return objInvoke;
        } catch (Throwable th) {
            j5.a(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(long j5, z1 z1Var, c7.e eVar) {
        b0 b0Var;
        if (eVar instanceof b0) {
            b0Var = (b0) eVar;
            int i9 = b0Var.f2151u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                b0Var.f2151u = i9 - Integer.MIN_VALUE;
            } else {
                b0Var = new b0(this, eVar);
            }
        } else {
            b0Var = new b0(this, eVar);
        }
        Object objH = b0Var.f2149s;
        Object obj = d7.a.f4017s;
        int i10 = b0Var.f2151u;
        try {
            if (i10 == 0) {
                c6.w(objH);
                b0Var.f2151u = 1;
                objH = h(j5, z1Var, b0Var);
                if (objH == obj) {
                    return obj;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6.w(objH);
            }
            return objH;
        } catch (k unused) {
            return null;
        }
    }

    @Override // w1.b
    public final float k() {
        return this.f2155t.f2165u.k();
    }

    @Override // w1.b
    public final long p(long j5) {
        return this.f2155t.f2165u.p(j5);
    }

    @Override // w1.b
    public final float r(float f9) {
        return this.f2155t.f2165u.r(f9);
    }

    @Override // c7.e
    public final void resumeWith(Object obj) {
        d0 d0Var = this.f2159x;
        synchronized (d0Var.f2167w) {
            d0Var.f2167w.l(this);
        }
        this.f2154s.resumeWith(obj);
    }

    @Override // w1.b
    public final float s(long j5) {
        return this.f2155t.f2165u.s(j5);
    }
}
