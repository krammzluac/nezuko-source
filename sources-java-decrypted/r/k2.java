package r;

import c0.p2;

/* JADX INFO: loaded from: classes.dex */
public final class k2 extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7646s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f7647t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f7648u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Object f7649v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k2(int i9, int i10, Object obj, Object obj2) {
        super(1);
        this.f7646s = i10;
        this.f7648u = obj;
        this.f7647t = i9;
        this.f7649v = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009c  */
    @Override // i7.c
    public final Object invoke(Object obj) {
        d0.b bVar;
        y6.l lVar = y6.l.f10897a;
        int i9 = this.f7646s;
        Object obj2 = this.f7649v;
        int i10 = this.f7647t;
        Object obj3 = this.f7648u;
        switch (i9) {
            case 0:
                e1.h0 h0Var = (e1.h0) obj;
                v4.d.m(h0Var, "$this$layout");
                l2 l2Var = (l2) obj3;
                int iU = v4.d.u(l2Var.f7659s.f(), 0, i10);
                int i11 = l2Var.f7660t ? iU - i10 : -iU;
                boolean z = l2Var.f7661u;
                e1.h0.d(h0Var, (e1.i0) obj2, z ? 0 : i11, z ? i11 : 0);
                return lVar;
            case 1:
                long j5 = ((r0.c) obj).f7787a;
                s.x1 x1Var = (s.x1) obj3;
                a1.d dVar = (a1.d) x1Var.f8312c.getValue();
                a1.a aVar = dVar.f120c;
                long jE = aVar != null ? aVar.e(j5, i10) : r0.c.f7783b;
                long jE2 = r0.c.e(j5, jE);
                s.d1 d1Var = (s.d1) obj2;
                boolean z8 = x1Var.f8311b;
                long jF = x1Var.f(d1Var.a(x1Var.e(z8 ? r0.c.g(-1.0f, jE2) : jE2)));
                if (z8) {
                    jF = r0.c.g(-1.0f, jF);
                }
                long jE3 = r0.c.e(jE2, jF);
                int i12 = this.f7647t;
                a1.a aVar2 = dVar.f120c;
                return new r0.c(r0.c.f(r0.c.f(jE, jF), aVar2 != null ? aVar2.g(i12, jF, jE3) : r0.c.f7783b));
            case 2:
                v4.d.m(obj, "it");
                if (obj == ((c0.t0) obj3)) {
                    throw new IllegalStateException("A derived state calculation cannot read itself".toString());
                }
                if (obj instanceof l0.e0) {
                    Object objS = p2.f2583a.s();
                    v4.d.j(objS);
                    d0.b bVar2 = (d0.b) obj2;
                    int iIntValue = ((Number) objS).intValue() - i10;
                    Integer num = (Integer) bVar2.c(obj);
                    bVar2.f(obj, Integer.valueOf(Math.min(iIntValue, num != null ? num.intValue() : Integer.MAX_VALUE)));
                }
                return lVar;
            default:
                c0.f0 f0Var = (c0.f0) obj;
                v4.d.m(f0Var, "composition");
                c0.u1 u1Var = (c0.u1) obj3;
                if (u1Var.f2633e == i10) {
                    d0.a aVar3 = (d0.a) obj2;
                    if (v4.d.c(aVar3, u1Var.f2634f) && (f0Var instanceof c0.j0)) {
                        int i13 = aVar3.f3789a;
                        int i14 = 0;
                        int i15 = 0;
                        while (i14 < i13) {
                            Object obj4 = aVar3.f3790b[i14];
                            v4.d.k(obj4, "null cannot be cast to non-null type kotlin.Any");
                            int i16 = aVar3.f3791c[i14];
                            boolean z9 = i16 != i10;
                            if (z9) {
                                c0.j0 j0Var = (c0.j0) f0Var;
                                d0.d dVar2 = j0Var.f2523y;
                                dVar2.e(obj4, u1Var);
                                c0.t0 t0Var = obj4 instanceof c0.t0 ? (c0.t0) obj4 : null;
                                if (t0Var == null) {
                                    f0Var = f0Var;
                                    i13 = i13;
                                } else {
                                    if (!dVar2.c(t0Var)) {
                                        j0Var.A.f(t0Var);
                                    }
                                    d0.b bVar3 = u1Var.f2635g;
                                    if (bVar3 != null) {
                                        int iB = bVar3.b(t0Var);
                                        if (iB >= 0) {
                                            Object[] objArr = (Object[]) bVar3.f3794c;
                                            Object obj5 = objArr[iB];
                                            int i17 = bVar3.f3792a;
                                            Object[] objArr2 = (Object[]) bVar3.f3793b;
                                            int i18 = iB + 1;
                                            z6.k.D(iB, i18, i17, objArr2, objArr2);
                                            z6.k.D(iB, i18, i17, objArr, objArr);
                                            int i19 = i17 - 1;
                                            bVar = null;
                                            objArr2[i19] = null;
                                            objArr[i19] = null;
                                            bVar3.f3792a = i19;
                                        } else {
                                            bVar = null;
                                        }
                                        if (bVar3.f3792a == 0) {
                                            u1Var.f2635g = bVar;
                                        }
                                    } else {
                                        f0Var = f0Var;
                                        i13 = i13;
                                    }
                                }
                            } else {
                                f0Var = f0Var;
                                i13 = i13;
                            }
                            if (!z9) {
                                if (i15 != i14) {
                                    aVar3.f3790b[i15] = obj4;
                                    aVar3.f3791c[i15] = i16;
                                }
                                i15++;
                            }
                            i14++;
                            f0Var = f0Var;
                            i13 = i13;
                        }
                        int i20 = aVar3.f3789a;
                        for (int i21 = i15; i21 < i20; i21++) {
                            aVar3.f3790b[i21] = null;
                        }
                        aVar3.f3789a = i15;
                        if (i15 == 0) {
                            u1Var.f2634f = null;
                        }
                    }
                }
                return lVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(c0.t0 t0Var, d0.b bVar, int i9) {
        super(1);
        this.f7646s = 2;
        this.f7648u = t0Var;
        this.f7649v = bVar;
        this.f7647t = i9;
    }
}
