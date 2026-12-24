package c0;

/* JADX INFO: loaded from: classes.dex */
public final class t0 implements l0.e0, s2 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final i7.a f2619s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final o2 f2620t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public s0 f2621u = new s0();

    public t0(i7.a aVar) {
        this.f2619s = aVar;
    }

    public final s0 a(s0 s0Var, l0.i iVar, boolean z, i7.a aVar) {
        o2 o2Var;
        int i9 = 0;
        if (s0Var.c(this, iVar)) {
            if (z) {
                d0.h hVar = (d0.h) p2.f2584b.s();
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
                        ((i7.c) ((y6.e) objArr[i11]).f10885s).invoke(this);
                        i11++;
                    } while (i11 < i10);
                }
                try {
                    d0.b bVar = s0Var.f2614c;
                    Integer num = (Integer) p2.f2583a.s();
                    int iIntValue = num != null ? num.intValue() : 0;
                    if (bVar != null) {
                        int i12 = bVar.f3792a;
                        for (int i13 = 0; i13 < i12; i13++) {
                            Object obj = ((Object[]) bVar.f3793b)[i13];
                            v4.d.k(obj, "null cannot be cast to non-null type Key of androidx.compose.runtime.collection.IdentityArrayMap");
                            l0.e0 e0Var = (l0.e0) obj;
                            p2.f2583a.B(Integer.valueOf(((Number) ((Object[]) bVar.f3794c)[i13]).intValue() + iIntValue));
                            i7.c cVarF = iVar.f();
                            if (cVarF != null) {
                                cVarF.invoke(e0Var);
                            }
                        }
                    }
                    p2.f2583a.B(Integer.valueOf(iIntValue));
                    int i14 = hVar.f3809u;
                    if (i14 > 0) {
                        Object[] objArr2 = hVar.f3807s;
                        do {
                            ((i7.c) ((y6.e) objArr2[i9]).f10886t).invoke(this);
                            i9++;
                        } while (i9 < i14);
                    }
                } catch (Throwable th) {
                    int i15 = hVar.f3809u;
                    if (i15 > 0) {
                        Object[] objArr3 = hVar.f3807s;
                        do {
                            ((i7.c) ((y6.e) objArr3[i9]).f10886t).invoke(this);
                            i9++;
                        } while (i9 < i15);
                    }
                    throw th;
                }
            }
            return s0Var;
        }
        Integer num2 = (Integer) p2.f2583a.s();
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        d0.b bVar2 = new d0.b();
        d0.h hVar2 = (d0.h) p2.f2584b.s();
        if (hVar2 == null) {
            hVar2 = new d0.h();
            hVar2.f3807s = new y6.e[0];
            hVar2.f3809u = 0;
        }
        int i16 = hVar2.f3809u;
        if (i16 > 0) {
            Object[] objArr4 = hVar2.f3807s;
            int i17 = 0;
            do {
                ((i7.c) ((y6.e) objArr4[i17]).f10885s).invoke(this);
                i17++;
            } while (i17 < i16);
        }
        try {
            g4.b bVar3 = p2.f2583a;
            bVar3.B(Integer.valueOf(iIntValue2 + 1));
            Object objH = j6.d.h(new r.k2(this, bVar2, iIntValue2), aVar);
            bVar3.B(Integer.valueOf(iIntValue2));
            int i18 = hVar2.f3809u;
            if (i18 > 0) {
                Object[] objArr5 = hVar2.f3807s;
                do {
                    ((i7.c) ((y6.e) objArr5[i9]).f10886t).invoke(this);
                    i9++;
                } while (i9 < i18);
            }
            synchronized (l0.o.f6211b) {
                try {
                    l0.i iVarI = l0.o.i();
                    Object obj2 = s0Var.f2615d;
                    if (obj2 == s0.f2613f || (o2Var = this.f2620t) == null || !o2Var.a(objH, obj2)) {
                        s0Var = (s0) l0.o.l(this.f2621u, this, iVarI);
                        s0Var.f2614c = bVar2;
                        s0Var.f2616e = s0Var.d(this, iVarI);
                        s0Var.f2615d = objH;
                    } else {
                        s0Var.f2614c = bVar2;
                        s0Var.f2616e = s0Var.d(this, iVarI);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (iIntValue2 == 0) {
                l0.o.i().l();
            }
            return s0Var;
        } catch (Throwable th3) {
            int i19 = hVar2.f3809u;
            if (i19 > 0) {
                Object[] objArr6 = hVar2.f3807s;
                do {
                    ((i7.c) ((y6.e) objArr6[i9]).f10886t).invoke(this);
                    i9++;
                } while (i9 < i19);
            }
            throw th3;
        }
    }

    @Override // l0.e0
    public final l0.f0 b() {
        return this.f2621u;
    }

    public final Object c() {
        return a((s0) l0.o.h(this.f2621u), l0.o.i(), false, this.f2619s).f2615d;
    }

    @Override // l0.e0
    public final void d(l0.f0 f0Var) {
        this.f2621u = (s0) f0Var;
    }

    public final Object[] e() {
        Object[] objArr;
        d0.b bVar = a((s0) l0.o.h(this.f2621u), l0.o.i(), false, this.f2619s).f2614c;
        return (bVar == null || (objArr = (Object[]) bVar.f3793b) == null) ? new Object[0] : objArr;
    }

    @Override // l0.e0
    public final /* synthetic */ l0.f0 f(l0.f0 f0Var, l0.f0 f0Var2, l0.f0 f0Var3) {
        return null;
    }

    @Override // c0.s2
    public final Object getValue() {
        i7.c cVarF = l0.o.i().f();
        if (cVarF != null) {
            cVarF.invoke(this);
        }
        return a((s0) l0.o.h(this.f2621u), l0.o.i(), true, this.f2619s).f2615d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        s0 s0Var = (s0) l0.o.h(this.f2621u);
        sb.append(s0Var.c(this, l0.o.i()) ? String.valueOf(s0Var.f2615d) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
