package b1;

import androidx.compose.ui.platform.h2;
import s7.s0;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements v, w, w1.b {
    public s7.y A;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public e1.l f2163s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final h2 f2164t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ w1.b f2165u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public i f2166v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final d0.h f2167w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final d0.h f2168x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public i f2169y;
    public long z;

    public d0(h2 h2Var, w1.b bVar) {
        v4.d.m(h2Var, "viewConfiguration");
        v4.d.m(bVar, "density");
        this.f2164t = h2Var;
        this.f2165u = bVar;
        this.f2166v = h0.f2198a;
        d0.h hVar = new d0.h();
        hVar.f3807s = new c0[16];
        hVar.f3809u = 0;
        this.f2167w = hVar;
        d0.h hVar2 = new d0.h();
        hVar2.f3807s = new c0[16];
        hVar2.f3809u = 0;
        this.f2168x = hVar2;
        this.z = 0L;
        this.A = s0.f8663s;
    }

    @Override // w1.b
    public final float D(int i9) {
        return this.f2165u.D(i9);
    }

    @Override // w1.b
    public final float E(float f9) {
        return this.f2165u.E(f9);
    }

    @Override // n0.o
    public final /* synthetic */ n0.o c(n0.o oVar) {
        return a2.a.b(this, oVar);
    }

    @Override // w1.b
    public final int g(float f9) {
        return this.f2165u.g(f9);
    }

    @Override // w1.b
    public final float getDensity() {
        return this.f2165u.getDensity();
    }

    @Override // n0.o
    public final Object h(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }

    public final Object i(i7.e eVar, c7.e eVar2) {
        s7.h hVar = new s7.h(1, v4.d.N(eVar2));
        hVar.q();
        c0 c0Var = new c0(this, hVar);
        synchronized (this.f2167w) {
            this.f2167w.b(c0Var);
            new c7.l(v4.d.N(v4.d.z(c0Var, c0Var, eVar))).resumeWith(y6.l.f10897a);
        }
        hVar.n(new p.d0(13, c0Var));
        return hVar.p();
    }

    @Override // w1.b
    public final float k() {
        return this.f2165u.k();
    }

    @Override // n0.o
    public final /* synthetic */ boolean n(i7.c cVar) {
        return a2.a.a(this, cVar);
    }

    @Override // w1.b
    public final long p(long j5) {
        return this.f2165u.p(j5);
    }

    @Override // w1.b
    public final float r(float f9) {
        return this.f2165u.r(f9);
    }

    @Override // w1.b
    public final float s(long j5) {
        return this.f2165u.s(j5);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x003c A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:6:0x000d, B:13:0x001b, B:15:0x0021, B:16:0x0024, B:18:0x002c, B:20:0x0030, B:21:0x0035, B:26:0x003c, B:28:0x0042, B:29:0x0045, B:31:0x004d, B:33:0x0051), top: B:45:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0042 A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:6:0x000d, B:13:0x001b, B:15:0x0021, B:16:0x0024, B:18:0x002c, B:20:0x0030, B:21:0x0035, B:26:0x003c, B:28:0x0042, B:29:0x0045, B:31:0x004d, B:33:0x0051), top: B:45:0x000d }] */
    public final void w(i iVar, j jVar) {
        d0.h hVar;
        int i9;
        Object[] objArr;
        int i10;
        c0 c0Var;
        s7.g gVar;
        s7.g gVar2;
        synchronized (this.f2167w) {
            d0.h hVar2 = this.f2168x;
            hVar2.d(hVar2.f3809u, this.f2167w);
        }
        try {
            int iOrdinal = jVar.ordinal();
            if (iOrdinal == 0) {
                hVar = this.f2168x;
                i9 = hVar.f3809u;
                if (i9 > 0) {
                    objArr = hVar.f3807s;
                    i10 = 0;
                    do {
                        c0Var = (c0) objArr[i10];
                        if (jVar == c0Var.f2157v && (gVar = c0Var.f2156u) != null) {
                            c0Var.f2156u = null;
                            gVar.resumeWith(iVar);
                        }
                        i10++;
                    } while (i10 < i9);
                }
            } else if (iOrdinal == 1) {
                d0.h hVar3 = this.f2168x;
                int i11 = hVar3.f3809u;
                if (i11 > 0) {
                    int i12 = i11 - 1;
                    Object[] objArr2 = hVar3.f3807s;
                    do {
                        c0 c0Var2 = (c0) objArr2[i12];
                        if (jVar == c0Var2.f2157v && (gVar2 = c0Var2.f2156u) != null) {
                            c0Var2.f2156u = null;
                            gVar2.resumeWith(iVar);
                        }
                        i12--;
                    } while (i12 >= 0);
                }
            } else if (iOrdinal == 2) {
                hVar = this.f2168x;
                i9 = hVar.f3809u;
                if (i9 > 0) {
                    objArr = hVar.f3807s;
                    i10 = 0;
                    do {
                        c0Var = (c0) objArr[i10];
                        if (jVar == c0Var.f2157v) {
                            c0Var.f2156u = null;
                            gVar.resumeWith(iVar);
                        }
                        i10++;
                    } while (i10 < i9);
                }
            }
        } finally {
            this.f2168x.g();
        }
    }
}
