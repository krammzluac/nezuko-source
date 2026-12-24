package s;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends j7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8031s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f8032t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f8033u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(Object obj, int i9, Object obj2) {
        super(2);
        this.f8031s = i9;
        this.f8032t = obj;
        this.f8033u = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0076  */
    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        y6.l lVar = y6.l.f10897a;
        int i9 = this.f8031s;
        Object obj3 = this.f8033u;
        Object obj4 = this.f8032t;
        switch (i9) {
            case 0:
                b1.q qVar = (b1.q) obj;
                long j5 = ((r0.c) obj2).f7787a;
                v4.d.m(qVar, "event");
                q4.a.j((c1.c) obj4, qVar);
                qVar.a();
                ((j7.r) obj3).f5714s = j5;
                return lVar;
            case 1:
                float fFloatValue = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                j7.p pVar = (j7.p) obj4;
                float f9 = pVar.f5712s;
                pVar.f5712s = ((d1) obj3).a(fFloatValue - f9) + f9;
                return lVar;
            case 2:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                return lVar;
            case 3:
                ((Number) obj2).intValue();
                c0.d0 d0Var = (c0.d0) ((c0.m) obj);
                d0Var.U(935231726);
                e0.e eVar = (e0.e) obj3;
                d0Var.U(721128344);
                g0.c cVar = g0.c.f4432u;
                g0.e eVar2 = new g0.e(j6.d.f());
                for (c0.t1 t1Var : (c0.t1[]) obj4) {
                    d0Var.U(680853375);
                    boolean z = t1Var.f2624c;
                    c0.l0 l0Var = t1Var.f2622a;
                    if (z) {
                        v4.d.k(l0Var, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
                        eVar2.put(l0Var, l0Var.a(t1Var.f2623b, d0Var));
                    } else {
                        v4.d.m(eVar, "<this>");
                        v4.d.m(l0Var, "key");
                        if (!eVar.containsKey(l0Var)) {
                            v4.d.k(l0Var, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
                            eVar2.put(l0Var, l0Var.a(t1Var.f2623b, d0Var));
                        }
                    }
                    d0Var.q(false);
                }
                g0.c cVarA = eVar2.a();
                d0Var.q(false);
                d0Var.q(false);
                return cVarA;
            case 4:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                return lVar;
            case 5:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                return lVar;
            default:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                return lVar;
        }
    }

    public final void invoke(c0.m mVar, int i9) {
        int i10;
        int i11 = 0;
        int i12 = this.f8031s;
        Object obj = this.f8033u;
        Object obj2 = this.f8032t;
        switch (i12) {
            case 2:
                if ((i9 & 11) == 2) {
                    c0.d0 d0Var = (c0.d0) mVar;
                    if (d0Var.x()) {
                        d0Var.P();
                        return;
                    }
                }
                a2.a.v(obj2);
                throw null;
            case 3:
            default:
                if ((i9 & 11) == 2) {
                    c0.d0 d0Var2 = (c0.d0) mVar;
                    if (d0Var2.x()) {
                        d0Var2.P();
                        return;
                    }
                }
                boolean zBooleanValue = ((Boolean) ((e1.o) obj2).f4129e.getValue()).booleanValue();
                i7.e eVar = (i7.e) obj;
                Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
                c0.d0 d0Var3 = (c0.d0) mVar;
                if (d0Var3.D.f() == 207 && !v4.d.c(d0Var3.D.e(), boolValueOf) && d0Var3.f2453y < 0) {
                    d0Var3.f2453y = d0Var3.D.f2497g;
                    d0Var3.f2452x = true;
                }
                d0Var3.Q(207, 0, null, boolValueOf);
                boolean zF = d0Var3.f(zBooleanValue);
                if (zBooleanValue) {
                    eVar.invoke(mVar, 0);
                } else if (d0Var3.f2440l == 0) {
                    if (!d0Var3.L) {
                        if (!zF) {
                            d0Var3.O();
                        } else {
                            c0.h2 h2Var = d0Var3.D;
                            int i13 = h2Var.f2497g;
                            int i14 = h2Var.f2498h;
                            int i15 = i13;
                            while (i15 < i14) {
                                if (c0.e0.i(d0Var3.D.f2492b, i15)) {
                                    Object objH = d0Var3.D.h(i15);
                                    if (objH instanceof c0.j) {
                                        d0Var3.H(new c0.r(i11, objH));
                                    }
                                }
                                c0.h2 h2Var2 = d0Var3.D;
                                c0.t tVar = new c0.t(d0Var3, i15);
                                h2Var2.getClass();
                                int iN = c0.e0.n(h2Var2.f2492b, i15);
                                i15++;
                                c0.i2 i2Var = h2Var2.f2491a;
                                if (i15 < i2Var.f2511t) {
                                    i10 = i2Var.f2510s[(i15 * 5) + 4];
                                } else {
                                    i10 = i2Var.f2513v;
                                }
                                for (int i16 = iN; i16 < i10; i16++) {
                                    tVar.invoke(Integer.valueOf(i16 - iN), h2Var2.f2494d[i16]);
                                }
                            }
                            c0.e0.m(i13, i14, d0Var3.f2446r);
                            d0Var3.D.j(i13);
                            d0Var3.D.l();
                        }
                    }
                } else {
                    c0.e0.q("No nodes can be emitted before calling dactivateToEndGroup".toString());
                    throw null;
                }
                if (d0Var3.f2452x && d0Var3.D.f2499i == d0Var3.f2453y) {
                    d0Var3.f2453y = -1;
                    d0Var3.f2452x = false;
                }
                d0Var3.q(false);
                return;
            case 4:
                if ((i9 & 11) == 2) {
                    c0.d0 d0Var4 = (c0.d0) mVar;
                    if (d0Var4.x()) {
                        d0Var4.P();
                        return;
                    }
                }
                w0.e1 e1Var = (w0.e1) obj;
                ((i7.g) obj2).z(Float.valueOf(e1Var.f9476f.f9582g), Float.valueOf(e1Var.f9476f.f9583h), mVar, 0);
                return;
            case 5:
                if ((i9 & 11) == 2) {
                    c0.d0 d0Var5 = (c0.d0) mVar;
                    if (d0Var5.x()) {
                        d0Var5.P();
                        return;
                    }
                }
                q4.a.h((w0.a1) ((w0.c1) obj2), (Map) obj, mVar, 64, 0);
                return;
        }
    }
}
