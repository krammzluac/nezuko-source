package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r0 f8310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c0.s2 f8312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r1 f8313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f8314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r.b2 f8315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c0.m1 f8316g;

    public x1(r0 r0Var, boolean z, c0.j1 j1Var, r1 r1Var, h hVar, r.b2 b2Var) {
        v4.d.m(r0Var, "orientation");
        v4.d.m(j1Var, "nestedScrollDispatcher");
        v4.d.m(r1Var, "scrollableState");
        v4.d.m(hVar, "flingBehavior");
        this.f8310a = r0Var;
        this.f8311b = z;
        this.f8312c = j1Var;
        this.f8313d = r1Var;
        this.f8314e = hVar;
        this.f8315f = b2Var;
        this.f8316g = c0.e0.z(Boolean.FALSE, c0.v2.f2645a);
    }

    public final long a(d1 d1Var, long j5, int i9) {
        v4.d.m(d1Var, "$this$dispatchScroll");
        long jF = this.f8310a == r0.f8223t ? s7.z.f(r0.c.c(j5), 0.0f) : s7.z.f(0.0f, r0.c.d(j5));
        r.k2 k2Var = new r.k2(i9, 1, this, d1Var);
        r.b2 b2Var = this.f8315f;
        if (b2Var != null) {
            r1 r1Var = this.f8313d;
            if (r1Var.a() || r1Var.c()) {
                return b2Var.c(jF, i9, k2Var);
            }
        }
        return ((r0.c) k2Var.invoke(new r0.c(jF))).f7787a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j5, c7.e eVar) {
        s1 s1Var;
        j7.r rVar;
        if (eVar instanceof s1) {
            s1Var = (s1) eVar;
            int i9 = s1Var.f8231v;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                s1Var.f8231v = i9 - Integer.MIN_VALUE;
            } else {
                s1Var = new s1(this, eVar);
            }
        } else {
            s1Var = new s1(this, eVar);
        }
        Object obj = s1Var.f8229t;
        d7.a aVar = d7.a.f4017s;
        int i10 = s1Var.f8231v;
        if (i10 == 0) {
            c6.w(obj);
            j7.r rVar2 = new j7.r();
            rVar2.f5714s = j5;
            u1 u1Var = new u1(this, rVar2, j5, null);
            s1Var.f8228s = rVar2;
            s1Var.f8231v = 1;
            if (this.f8313d.d(1, u1Var, s1Var) == aVar) {
                return aVar;
            }
            rVar = rVar2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rVar = s1Var.f8228s;
            c6.w(obj);
        }
        return new w1.l(rVar.f5714s);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x0083 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(long j5, c7.e eVar) {
        v1 v1Var;
        w1.l lVar;
        x1 x1Var;
        if (eVar instanceof v1) {
            v1Var = (v1) eVar;
            int i9 = v1Var.f8284v;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                v1Var.f8284v = i9 - Integer.MIN_VALUE;
            } else {
                v1Var = new v1(this, eVar);
            }
        } else {
            v1Var = new v1(this, eVar);
        }
        Object obj = v1Var.f8282t;
        d7.a aVar = d7.a.f4017s;
        int i10 = v1Var.f8284v;
        if (i10 == 0) {
            c6.w(obj);
            this.f8316g.a(Boolean.TRUE);
            long jA = this.f8310a == r0.f8223t ? w1.l.a(j5, 0.0f, 0.0f, 1) : w1.l.a(j5, 0.0f, 0.0f, 2);
            w1 w1Var = new w1(this, null);
            r.b2 b2Var = this.f8315f;
            if (b2Var != null) {
                r1 r1Var = this.f8313d;
                if (r1Var.a() || r1Var.c()) {
                    v1Var.f8281s = this;
                    v1Var.f8284v = 1;
                    if (b2Var.a(jA, w1Var, v1Var) == aVar) {
                        return aVar;
                    }
                } else {
                    lVar = new w1.l(jA);
                    v1Var.f8281s = this;
                    v1Var.f8284v = 2;
                    if (w1Var.invoke(lVar, v1Var) == aVar) {
                        return aVar;
                    }
                }
            } else {
                lVar = new w1.l(jA);
                v1Var.f8281s = this;
                v1Var.f8284v = 2;
                if (w1Var.invoke(lVar, v1Var) == aVar) {
                    return aVar;
                }
            }
            x1Var = this;
        } else {
            if (i10 != 1 && i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x1Var = v1Var.f8281s;
            c6.w(obj);
        }
        x1Var.f8316g.a(Boolean.FALSE);
        return y6.l.f10897a;
    }

    public final float d(float f9) {
        return this.f8311b ? f9 * (-1) : f9;
    }

    public final float e(long j5) {
        return this.f8310a == r0.f8223t ? r0.c.c(j5) : r0.c.d(j5);
    }

    public final long f(float f9) {
        if (f9 != 0.0f) {
            return this.f8310a == r0.f8223t ? s7.z.f(f9, 0.0f) : s7.z.f(0.0f, f9);
        }
        int i9 = r0.c.f7786e;
        return r0.c.f7783b;
    }
}
