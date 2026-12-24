package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class x0 implements t0, w1.b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ w1.b f8306s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f8307t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f8308u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final z7.d f8309v;

    public x0(b1.w wVar) {
        v4.d.m(wVar, "density");
        this.f8306s = wVar;
        this.f8309v = new z7.d(false);
    }

    @Override // w1.b
    public final float D(int i9) {
        return this.f8306s.D(i9);
    }

    @Override // w1.b
    public final float E(float f9) {
        return this.f8306s.E(f9);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(c7.e eVar) {
        u0 u0Var;
        if (eVar instanceof u0) {
            u0Var = (u0) eVar;
            int i9 = u0Var.f8256u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                u0Var.f8256u = i9 - Integer.MIN_VALUE;
            } else {
                u0Var = new u0(this, eVar);
            }
        } else {
            u0Var = new u0(this, eVar);
        }
        Object objC = u0Var.f8254s;
        Object obj = d7.a.f4017s;
        int i10 = u0Var.f8256u;
        if (i10 == 0) {
            c6.w(objC);
            u0Var.f8256u = 1;
            objC = c(u0Var);
            if (objC == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w(objC);
        }
        if (((Boolean) objC).booleanValue()) {
            return y6.l.f10897a;
        }
        throw new p0("The press gesture was canceled.");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(c7.e eVar) {
        v0 v0Var;
        x0 x0Var;
        if (eVar instanceof v0) {
            v0Var = (v0) eVar;
            int i9 = v0Var.f8280v;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                v0Var.f8280v = i9 - Integer.MIN_VALUE;
            } else {
                v0Var = new v0(this, eVar);
            }
        } else {
            v0Var = new v0(this, eVar);
        }
        Object obj = v0Var.f8278t;
        d7.a aVar = d7.a.f4017s;
        int i10 = v0Var.f8280v;
        if (i10 == 0) {
            c6.w(obj);
            v0Var.f8277s = this;
            v0Var.f8280v = 1;
            if (this.f8309v.d(null, v0Var) == aVar) {
                return aVar;
            }
            x0Var = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x0Var = v0Var.f8277s;
            c6.w(obj);
        }
        x0Var.f8307t = false;
        x0Var.f8308u = false;
        return y6.l.f10897a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(c7.e eVar) {
        w0 w0Var;
        x0 x0Var;
        if (eVar instanceof w0) {
            w0Var = (w0) eVar;
            int i9 = w0Var.f8295v;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                w0Var.f8295v = i9 - Integer.MIN_VALUE;
            } else {
                w0Var = new w0(this, eVar);
            }
        } else {
            w0Var = new w0(this, eVar);
        }
        Object obj = w0Var.f8293t;
        d7.a aVar = d7.a.f4017s;
        int i10 = w0Var.f8295v;
        if (i10 == 0) {
            c6.w(obj);
            if (this.f8307t || this.f8308u) {
                x0Var = this;
            } else {
                w0Var.f8292s = this;
                w0Var.f8295v = 1;
                if (this.f8309v.d(null, w0Var) == aVar) {
                    return aVar;
                }
                x0Var = this;
            }
            return Boolean.valueOf(x0Var.f8307t);
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        x0Var = w0Var.f8292s;
        c6.w(obj);
        x0Var.f8309v.e(null);
        return Boolean.valueOf(x0Var.f8307t);
    }

    @Override // w1.b
    public final int g(float f9) {
        return this.f8306s.g(f9);
    }

    @Override // w1.b
    public final float getDensity() {
        return this.f8306s.getDensity();
    }

    @Override // w1.b
    public final float k() {
        return this.f8306s.k();
    }

    @Override // w1.b
    public final long p(long j5) {
        return this.f8306s.p(j5);
    }

    @Override // w1.b
    public final float r(float f9) {
        return this.f8306s.r(f9);
    }

    @Override // w1.b
    public final float s(long j5) {
        return this.f8306s.s(j5);
    }
}
