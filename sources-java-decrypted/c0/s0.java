package c0;

/* JADX INFO: loaded from: classes.dex */
public final class s0 extends l0.f0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f2613f = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d0.b f2614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2615d = f2613f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2616e;

    @Override // l0.f0
    public final void a(l0.f0 f0Var) {
        v4.d.m(f0Var, "value");
        s0 s0Var = (s0) f0Var;
        this.f2614c = s0Var.f2614c;
        this.f2615d = s0Var.f2615d;
        this.f2616e = s0Var.f2616e;
    }

    @Override // l0.f0
    public final l0.f0 b() {
        return new s0();
    }

    public final boolean c(t0 t0Var, l0.i iVar) {
        v4.d.m(t0Var, "derivedState");
        return this.f2615d != f2613f && this.f2616e == d(t0Var, iVar);
    }

    public final int d(t0 t0Var, l0.i iVar) {
        d0.b bVar;
        l0.f0 f0VarQ;
        v4.d.m(t0Var, "derivedState");
        synchronized (l0.o.f6211b) {
            bVar = this.f2614c;
        }
        int iIdentityHashCode = 7;
        if (bVar != null) {
            d0.h hVar = (d0.h) p2.f2584b.s();
            int i9 = 0;
            if (hVar == null) {
                hVar = new d0.h();
                hVar.f3807s = new y6.e[0];
                hVar.f3809u = 0;
            }
            int i10 = hVar.f3809u;
            if (i10 > 0) {
                Object[] objArr = hVar.f3807s;
                int i11 = 0;
                do {
                    ((i7.c) ((y6.e) objArr[i11]).f10885s).invoke(t0Var);
                    i11++;
                } while (i11 < i10);
            }
            try {
                int i12 = bVar.f3792a;
                for (int i13 = 0; i13 < i12; i13++) {
                    Object obj = ((Object[]) bVar.f3793b)[i13];
                    v4.d.k(obj, "null cannot be cast to non-null type Key of androidx.compose.runtime.collection.IdentityArrayMap");
                    l0.e0 e0Var = (l0.e0) obj;
                    if (((Number) ((Object[]) bVar.f3794c)[i13]).intValue() == 1) {
                        if (e0Var instanceof t0) {
                            t0 t0Var2 = (t0) e0Var;
                            s0 s0Var = t0Var2.f2621u;
                            v4.d.m(s0Var, "r");
                            l0.f0 f0VarQ2 = l0.o.q(s0Var, iVar.d(), iVar.e());
                            if (f0VarQ2 == null) {
                                l0.o.p();
                                throw null;
                            }
                            f0VarQ = t0Var2.a((s0) f0VarQ2, iVar, false, t0Var2.f2619s);
                        } else {
                            l0.f0 f0VarB = e0Var.b();
                            v4.d.m(f0VarB, "r");
                            f0VarQ = l0.o.q(f0VarB, iVar.d(), iVar.e());
                            if (f0VarQ == null) {
                                l0.o.p();
                                throw null;
                            }
                        }
                        iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(f0VarQ)) * 31) + f0VarQ.f6172a;
                    }
                }
                int i14 = hVar.f3809u;
                if (i14 > 0) {
                    Object[] objArr2 = hVar.f3807s;
                    do {
                        ((i7.c) ((y6.e) objArr2[i9]).f10886t).invoke(t0Var);
                        i9++;
                    } while (i9 < i14);
                }
            } catch (Throwable th) {
                int i15 = hVar.f3809u;
                if (i15 > 0) {
                    Object[] objArr3 = hVar.f3807s;
                    do {
                        ((i7.c) ((y6.e) objArr3[i9]).f10886t).invoke(t0Var);
                        i9++;
                    } while (i9 < i15);
                }
                throw th;
            }
        }
        return iIdentityHashCode;
    }
}
