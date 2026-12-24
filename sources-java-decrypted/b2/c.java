package b2;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f2257k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2258l;

    public c(int i9, a2.e eVar) {
        a2.e eVarM;
        super(eVar);
        this.f2257k = new ArrayList();
        this.f2305f = i9;
        a2.e eVarN = this.f2301b;
        while (true) {
            a2.e eVar2 = eVarN;
            eVarN = eVarN.n(i9);
            eVarM = eVar2;
            if (eVarN == null) {
                break;
            } else {
                i9 = this.f2305f;
            }
        }
        this.f2301b = eVarM;
        int i10 = this.f2305f;
        Object obj = i10 == 0 ? eVarM.f173d : i10 == 1 ? eVarM.f175e : null;
        ArrayList<p> arrayList = this.f2257k;
        while (true) {
            arrayList.add(obj);
            eVarM = eVarM.m(this.f2305f);
            if (eVarM == null) {
                break;
            }
            int i11 = this.f2305f;
            obj = i11 == 0 ? eVarM.f173d : i11 == 1 ? eVarM.f175e : null;
        }
        for (p pVar : arrayList) {
            int i12 = this.f2305f;
            if (i12 == 0) {
                pVar.f2301b.f169b = this;
            } else if (i12 == 1) {
                pVar.f2301b.f171c = this;
            }
        }
        if (this.f2305f == 0 && ((a2.f) this.f2301b.S).f211u0 && arrayList.size() > 1) {
            this.f2301b = ((p) arrayList.get(arrayList.size() - 1)).f2301b;
        }
        this.f2258l = this.f2305f == 0 ? this.f2301b.f182h0 : this.f2301b.f184i0;
    }

    /* JADX WARN: Code duplicated, block: B:301:0x00e5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00da  */
    /* JADX WARN: Code duplicated, block: B:67:0x00dd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:91:0x014d  */
    @Override // b2.d
    public final void a(d dVar) {
        int i9;
        int i10;
        ArrayList arrayList;
        int i11;
        int i12;
        int i13;
        int i14;
        float f9;
        int i15;
        boolean z;
        ArrayList arrayList2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        float f10;
        f fVar = this.f2307h;
        if (fVar.f2276j) {
            f fVar2 = this.f2308i;
            if (fVar2.f2276j) {
                a2.e eVar = this.f2301b.S;
                boolean z8 = eVar instanceof a2.f ? ((a2.f) eVar).f211u0 : false;
                int i23 = fVar2.f2273g - fVar.f2273g;
                ArrayList arrayList3 = this.f2257k;
                int size = arrayList3.size();
                int i24 = 0;
                while (true) {
                    i9 = -1;
                    i10 = 8;
                    if (i24 >= size) {
                        i24 = -1;
                        break;
                    } else if (((p) arrayList3.get(i24)).f2301b.f178f0 != 8) {
                        break;
                    } else {
                        i24++;
                    }
                }
                int i25 = size - 1;
                for (int i26 = i25; i26 >= 0; i26--) {
                    if (((p) arrayList3.get(i26)).f2301b.f178f0 != 8) {
                        i9 = i26;
                        break;
                    }
                }
                int i27 = 0;
                while (true) {
                    if (i27 >= 2) {
                        arrayList = arrayList3;
                        i11 = i24;
                        i12 = 0;
                        i13 = 0;
                        i14 = 0;
                        f9 = 0.0f;
                        break;
                    }
                    int i28 = 0;
                    i14 = 0;
                    int i29 = 0;
                    int i30 = 0;
                    f9 = 0.0f;
                    while (i28 < size) {
                        p pVar = (p) arrayList3.get(i28);
                        a2.e eVar2 = pVar.f2301b;
                        ArrayList arrayList4 = arrayList3;
                        if (eVar2.f178f0 == i10) {
                            i21 = i24;
                        } else {
                            i30++;
                            if (i28 > 0 && i28 >= i24) {
                                i14 += pVar.f2307h.f2272f;
                            }
                            g gVar = pVar.f2304e;
                            int i31 = gVar.f2273g;
                            i21 = i24;
                            boolean z9 = pVar.f2303d != 3;
                            if (z9) {
                                int i32 = this.f2305f;
                                if (i32 == 0 && !eVar2.f173d.f2304e.f2276j) {
                                    return;
                                }
                                if (i32 == 1 && !eVar2.f175e.f2304e.f2276j) {
                                    return;
                                }
                            } else {
                                if (pVar.f2300a == 1 && i27 == 0) {
                                    i22 = gVar.f2279m;
                                    i29++;
                                } else {
                                    if (gVar.f2276j) {
                                        i22 = i31;
                                    }
                                    if (z9) {
                                        i14 += i22;
                                    } else {
                                        i29++;
                                        f10 = eVar2.f186j0[this.f2305f];
                                        if (f10 >= 0.0f) {
                                            f9 += f10;
                                        }
                                    }
                                    if (i28 >= i25 && i28 < i9) {
                                        i14 += -pVar.f2308i.f2272f;
                                    }
                                }
                                z9 = true;
                                if (z9) {
                                    i29++;
                                    f10 = eVar2.f186j0[this.f2305f];
                                    if (f10 >= 0.0f) {
                                        f9 += f10;
                                    }
                                } else {
                                    i14 += i22;
                                }
                                if (i28 >= i25) {
                                }
                            }
                            i22 = i31;
                            if (z9) {
                                i29++;
                                f10 = eVar2.f186j0[this.f2305f];
                                if (f10 >= 0.0f) {
                                    f9 += f10;
                                }
                            } else {
                                i14 += i22;
                            }
                            if (i28 >= i25) {
                            }
                        }
                        i28++;
                        arrayList3 = arrayList4;
                        i24 = i21;
                        i10 = 8;
                    }
                    arrayList = arrayList3;
                    i11 = i24;
                    if (i14 < i23 || i29 == 0) {
                        i12 = i29;
                        i13 = i30;
                        break;
                    } else {
                        i27++;
                        arrayList3 = arrayList;
                        i24 = i11;
                        i10 = 8;
                    }
                }
                int i33 = fVar.f2273g;
                if (z8) {
                    i33 = fVar2.f2273g;
                }
                if (i14 > i23) {
                    int i34 = (int) (((i14 - i23) / 2.0f) + 0.5f);
                    i33 = z8 ? i33 + i34 : i33 - i34;
                }
                if (i12 > 0) {
                    float f11 = i23 - i14;
                    int i35 = (int) ((f11 / i12) + 0.5f);
                    int i36 = 0;
                    int i37 = 0;
                    while (i36 < size) {
                        ArrayList arrayList5 = arrayList;
                        p pVar2 = (p) arrayList5.get(i36);
                        int i38 = i35;
                        a2.e eVar3 = pVar2.f2301b;
                        int i39 = i14;
                        int i40 = i33;
                        if (eVar3.f178f0 != 8 && pVar2.f2303d == 3) {
                            g gVar2 = pVar2.f2304e;
                            if (gVar2.f2276j) {
                                z8 = z8;
                            } else {
                                int i41 = f9 > 0.0f ? (int) (((eVar3.f186j0[this.f2305f] * f11) / f9) + 0.5f) : i38;
                                if (this.f2305f == 0) {
                                    i19 = eVar3.f202u;
                                    i20 = eVar3.f201t;
                                } else {
                                    i19 = eVar3.f205x;
                                    i20 = eVar3.f204w;
                                }
                                int iMax = Math.max(i20, pVar2.f2300a == 1 ? Math.min(i41, gVar2.f2279m) : i41);
                                if (i19 > 0) {
                                    iMax = Math.min(i19, iMax);
                                }
                                if (iMax != i41) {
                                    i37++;
                                    i41 = iMax;
                                }
                                gVar2.d(i41);
                            }
                        } else {
                            z8 = z8;
                        }
                        i36++;
                        i35 = i38;
                        i14 = i39;
                        i33 = i40;
                        z8 = z8;
                        f11 = f11;
                        arrayList = arrayList5;
                    }
                    i15 = i33;
                    z = z8;
                    arrayList2 = arrayList;
                    int i42 = i14;
                    if (i37 > 0) {
                        i12 -= i37;
                        int i43 = 0;
                        i14 = 0;
                        while (i43 < size) {
                            p pVar3 = (p) arrayList2.get(i43);
                            if (pVar3.f2301b.f178f0 == 8) {
                                i18 = i11;
                            } else {
                                i18 = i11;
                                if (i43 > 0 && i43 >= i18) {
                                    i14 += pVar3.f2307h.f2272f;
                                }
                                i14 += pVar3.f2304e.f2273g;
                                if (i43 < i25 && i43 < i9) {
                                    i14 += -pVar3.f2308i.f2272f;
                                }
                            }
                            i43++;
                            i11 = i18;
                        }
                        i16 = i11;
                    } else {
                        i16 = i11;
                        i14 = i42;
                    }
                    i17 = 2;
                    if (this.f2258l == 2 && i37 == 0) {
                        this.f2258l = 0;
                    }
                } else {
                    i15 = i33;
                    z = z8;
                    arrayList2 = arrayList;
                    i16 = i11;
                    i17 = 2;
                }
                if (i14 > i23) {
                    this.f2258l = i17;
                }
                if (i13 > 0 && i12 == 0 && i16 == i9) {
                    this.f2258l = i17;
                }
                int i44 = this.f2258l;
                if (i44 == 1) {
                    int i45 = i13 > 1 ? (i23 - i14) / (i13 - 1) : i13 == 1 ? (i23 - i14) / 2 : 0;
                    if (i12 > 0) {
                        i45 = 0;
                    }
                    int i46 = i15;
                    for (int i47 = 0; i47 < size; i47++) {
                        p pVar4 = (p) arrayList2.get(z ? size - (i47 + 1) : i47);
                        int i48 = pVar4.f2301b.f178f0;
                        f fVar3 = pVar4.f2308i;
                        f fVar4 = pVar4.f2307h;
                        if (i48 == 8) {
                            fVar4.d(i46);
                            fVar3.d(i46);
                        } else {
                            if (i47 > 0) {
                                i46 = z ? i46 - i45 : i46 + i45;
                            }
                            if (i47 > 0 && i47 >= i16) {
                                int i49 = fVar4.f2272f;
                                i46 = z ? i46 - i49 : i46 + i49;
                            }
                            if (z) {
                                fVar3.d(i46);
                            } else {
                                fVar4.d(i46);
                            }
                            g gVar3 = pVar4.f2304e;
                            int i50 = gVar3.f2273g;
                            if (pVar4.f2303d == 3 && pVar4.f2300a == 1) {
                                i50 = gVar3.f2279m;
                            }
                            i46 = z ? i46 - i50 : i46 + i50;
                            if (z) {
                                fVar4.d(i46);
                            } else {
                                fVar3.d(i46);
                            }
                            pVar4.f2306g = true;
                            if (i47 < i25 && i47 < i9) {
                                int i51 = -fVar3.f2272f;
                                i46 = z ? i46 - i51 : i46 + i51;
                            }
                        }
                    }
                    return;
                }
                if (i44 == 0) {
                    int i52 = (i23 - i14) / (i13 + 1);
                    if (i12 > 0) {
                        i52 = 0;
                    }
                    int i53 = i15;
                    for (int i54 = 0; i54 < size; i54++) {
                        p pVar5 = (p) arrayList2.get(z ? size - (i54 + 1) : i54);
                        int i55 = pVar5.f2301b.f178f0;
                        f fVar5 = pVar5.f2308i;
                        f fVar6 = pVar5.f2307h;
                        if (i55 == 8) {
                            fVar6.d(i53);
                            fVar5.d(i53);
                        } else {
                            int i56 = z ? i53 - i52 : i53 + i52;
                            if (i54 > 0 && i54 >= i16) {
                                int i57 = fVar6.f2272f;
                                i56 = z ? i56 - i57 : i56 + i57;
                            }
                            if (z) {
                                fVar5.d(i56);
                            } else {
                                fVar6.d(i56);
                            }
                            g gVar4 = pVar5.f2304e;
                            int iMin = gVar4.f2273g;
                            if (pVar5.f2303d == 3 && pVar5.f2300a == 1) {
                                iMin = Math.min(iMin, gVar4.f2279m);
                            }
                            i53 = z ? i56 - iMin : i56 + iMin;
                            if (z) {
                                fVar6.d(i53);
                            } else {
                                fVar5.d(i53);
                            }
                            if (i54 < i25 && i54 < i9) {
                                int i58 = -fVar5.f2272f;
                                i53 = z ? i53 - i58 : i53 + i58;
                            }
                        }
                    }
                    return;
                }
                if (i44 == 2) {
                    float f12 = this.f2305f == 0 ? this.f2301b.f172c0 : this.f2301b.f174d0;
                    if (z) {
                        f12 = 1.0f - f12;
                    }
                    int i59 = (int) (((i23 - i14) * f12) + 0.5f);
                    if (i59 < 0 || i12 > 0) {
                        i59 = 0;
                    }
                    int i60 = z ? i15 - i59 : i15 + i59;
                    for (int i61 = 0; i61 < size; i61++) {
                        p pVar6 = (p) arrayList2.get(z ? size - (i61 + 1) : i61);
                        int i62 = pVar6.f2301b.f178f0;
                        f fVar7 = pVar6.f2308i;
                        f fVar8 = pVar6.f2307h;
                        if (i62 == 8) {
                            fVar8.d(i60);
                            fVar7.d(i60);
                        } else {
                            if (i61 > 0 && i61 >= i16) {
                                int i63 = fVar8.f2272f;
                                i60 = z ? i60 - i63 : i60 + i63;
                            }
                            if (z) {
                                fVar7.d(i60);
                            } else {
                                fVar8.d(i60);
                            }
                            g gVar5 = pVar6.f2304e;
                            int i64 = gVar5.f2273g;
                            if (pVar6.f2303d == 3 && pVar6.f2300a == 1) {
                                i64 = gVar5.f2279m;
                            }
                            i60 = z ? i60 - i64 : i60 + i64;
                            if (z) {
                                fVar8.d(i60);
                            } else {
                                fVar7.d(i60);
                            }
                            if (i61 < i25 && i61 < i9) {
                                int i65 = -fVar7.f2272f;
                                i60 = z ? i60 - i65 : i60 + i65;
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009f A[PHI: r0 r1
      0x009f: PHI (r0v9 int) = (r0v6 int), (r0v13 int) binds: [B:29:0x009d, B:19:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x009f: PHI (r1v10 b2.f) = (r1v7 b2.f), (r1v14 b2.f) binds: [B:29:0x009d, B:19:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // b2.p
    public final void d() {
        f fVarI;
        int iE;
        ArrayList arrayList = this.f2257k;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((p) it.next()).d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        a2.e eVar = ((p) arrayList.get(0)).f2301b;
        a2.e eVar2 = ((p) arrayList.get(size - 1)).f2301b;
        int i9 = this.f2305f;
        f fVar = this.f2308i;
        f fVar2 = this.f2307h;
        if (i9 == 0) {
            a2.d dVar = eVar.H;
            a2.d dVar2 = eVar2.J;
            f fVarI2 = p.i(dVar, 0);
            int iE2 = dVar.e();
            a2.e eVarM = m();
            if (eVarM != null) {
                iE2 = eVarM.H.e();
            }
            if (fVarI2 != null) {
                p.b(fVar2, fVarI2, iE2);
            }
            fVarI = p.i(dVar2, 0);
            iE = dVar2.e();
            a2.e eVarN = n();
            if (eVarN != null) {
                iE = eVarN.J.e();
            }
            if (fVarI != null) {
                p.b(fVar, fVarI, -iE);
            }
        } else {
            a2.d dVar3 = eVar.I;
            a2.d dVar4 = eVar2.K;
            f fVarI3 = p.i(dVar3, 1);
            int iE3 = dVar3.e();
            a2.e eVarM2 = m();
            if (eVarM2 != null) {
                iE3 = eVarM2.I.e();
            }
            if (fVarI3 != null) {
                p.b(fVar2, fVarI3, iE3);
            }
            fVarI = p.i(dVar4, 1);
            iE = dVar4.e();
            a2.e eVarN2 = n();
            if (eVarN2 != null) {
                iE = eVarN2.K.e();
            }
            if (fVarI != null) {
                p.b(fVar, fVarI, -iE);
            }
        }
        fVar2.f2267a = this;
        fVar.f2267a = this;
    }

    @Override // b2.p
    public final void e() {
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f2257k;
            if (i9 >= arrayList.size()) {
                return;
            }
            ((p) arrayList.get(i9)).e();
            i9++;
        }
    }

    @Override // b2.p
    public final void f() {
        this.f2302c = null;
        Iterator it = this.f2257k.iterator();
        while (it.hasNext()) {
            ((p) it.next()).f();
        }
    }

    @Override // b2.p
    public final long j() {
        ArrayList arrayList = this.f2257k;
        int size = arrayList.size();
        long j5 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            p pVar = (p) arrayList.get(i9);
            j5 = ((long) pVar.f2308i.f2272f) + pVar.j() + j5 + ((long) pVar.f2307h.f2272f);
        }
        return j5;
    }

    @Override // b2.p
    public final boolean k() {
        ArrayList arrayList = this.f2257k;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            if (!((p) arrayList.get(i9)).k()) {
                return false;
            }
        }
        return true;
    }

    public final a2.e m() {
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f2257k;
            if (i9 >= arrayList.size()) {
                return null;
            }
            a2.e eVar = ((p) arrayList.get(i9)).f2301b;
            if (eVar.f178f0 != 8) {
                return eVar;
            }
            i9++;
        }
    }

    public final a2.e n() {
        ArrayList arrayList = this.f2257k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a2.e eVar = ((p) arrayList.get(size)).f2301b;
            if (eVar.f178f0 != 8) {
                return eVar;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f2305f == 0 ? "horizontal : " : "vertical : ");
        for (p pVar : this.f2257k) {
            sb.append("<");
            sb.append(pVar);
            sb.append("> ");
        }
        return sb.toString();
    }
}
