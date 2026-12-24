package b2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a2.f f2259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a2.f f2262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f2263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public n f2264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f2265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f2266h;

    public final void a(f fVar, int i9, ArrayList arrayList, l lVar) {
        p pVar = fVar.f2270d;
        if (pVar.f2302c == null) {
            a2.f fVar2 = this.f2259a;
            if (pVar == fVar2.f173d || pVar == fVar2.f175e) {
                return;
            }
            if (lVar == null) {
                lVar = new l();
                lVar.f2282a = null;
                lVar.f2283b = new ArrayList();
                lVar.f2282a = pVar;
                arrayList.add(lVar);
            }
            pVar.f2302c = lVar;
            lVar.f2283b.add(pVar);
            f fVar3 = pVar.f2307h;
            for (d dVar : fVar3.f2277k) {
                if (dVar instanceof f) {
                    a((f) dVar, i9, arrayList, lVar);
                }
            }
            f fVar4 = pVar.f2308i;
            for (d dVar2 : fVar4.f2277k) {
                if (dVar2 instanceof f) {
                    a((f) dVar2, i9, arrayList, lVar);
                }
            }
            if (i9 == 1 && (pVar instanceof m)) {
                for (d dVar3 : ((m) pVar).f2284k.f2277k) {
                    if (dVar3 instanceof f) {
                        a((f) dVar3, i9, arrayList, lVar);
                    }
                }
            }
            Iterator it = fVar3.f2278l.iterator();
            while (it.hasNext()) {
                a((f) it.next(), i9, arrayList, lVar);
            }
            Iterator it2 = fVar4.f2278l.iterator();
            while (it2.hasNext()) {
                a((f) it2.next(), i9, arrayList, lVar);
            }
            if (i9 == 1 && (pVar instanceof m)) {
                Iterator it3 = ((m) pVar).f2284k.f2278l.iterator();
                while (it3.hasNext()) {
                    a((f) it3.next(), i9, arrayList, lVar);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0055  */
    public final void b(a2.f fVar) {
        int iO;
        int iL;
        int iO2;
        int i9;
        g gVar;
        int iL2;
        for (a2.e eVar : fVar.f254p0) {
            int[] iArr = eVar.f196o0;
            int i10 = iArr[0];
            int i11 = iArr[1];
            if (eVar.f178f0 == 8) {
                eVar.f167a = true;
            } else {
                float f9 = eVar.f203v;
                if (f9 < 1.0f && i10 == 3) {
                    eVar.f198q = 2;
                }
                float f10 = eVar.f206y;
                if (f10 < 1.0f && i11 == 3) {
                    eVar.f199r = 2;
                }
                int i12 = 1;
                if (eVar.V > 0.0f) {
                    if (i10 == 3 && (i11 == 2 || i11 == 1)) {
                        eVar.f198q = 3;
                    } else if (i11 == 3 && (i10 == 2 || i10 == 1)) {
                        eVar.f199r = 3;
                    } else if (i10 == 3 && i11 == 3) {
                        if (eVar.f198q == 0) {
                            eVar.f198q = 3;
                        }
                        if (eVar.f199r == 0) {
                            eVar.f199r = 3;
                        }
                    }
                }
                a2.d dVar = eVar.J;
                a2.d dVar2 = eVar.H;
                if (i10 == 3 && eVar.f198q == 1 && (dVar2.f163f == null || dVar.f163f == null)) {
                    i10 = 2;
                }
                a2.d dVar3 = eVar.K;
                a2.d dVar4 = eVar.I;
                int i13 = (i11 == 3 && eVar.f199r == 1 && (dVar4.f163f == null || dVar3.f163f == null)) ? 2 : i11;
                k kVar = eVar.f173d;
                kVar.f2303d = i10;
                int i14 = eVar.f198q;
                kVar.f2300a = i14;
                m mVar = eVar.f175e;
                mVar.f2303d = i13;
                int i15 = eVar.f199r;
                mVar.f2300a = i15;
                if ((i10 == 4 || i10 == 1 || i10 == 2) && (i13 == 4 || i13 == 1 || i13 == 2)) {
                    int iO3 = eVar.o();
                    if (i10 == 4) {
                        iO = (fVar.o() - dVar2.f164g) - dVar.f164g;
                        i10 = 1;
                    } else {
                        iO = iO3;
                    }
                    int iL3 = eVar.l();
                    if (i13 == 4) {
                        iL3 = (fVar.l() - dVar4.f164g) - dVar3.f164g;
                    } else {
                        i12 = i13;
                    }
                    iL = iL3;
                    iO2 = iO;
                    i9 = i12;
                    this.f(eVar, i10, iO2, i9, iL);
                    eVar.f173d.f2304e.d(eVar.o());
                    eVar.f175e.f2304e.d(eVar.l());
                    eVar.f167a = true;
                } else {
                    int[] iArr2 = fVar.f196o0;
                    a2.d[] dVarArr = eVar.P;
                    if (i10 == 3 && (i13 == 2 || i13 == 1)) {
                        if (i14 == 3) {
                            if (i13 == 2) {
                                f(eVar, 2, 0, 2, 0);
                            }
                            int iL4 = eVar.l();
                            f(eVar, 1, (int) ((iL4 * eVar.V) + 0.5f), 1, iL4);
                            eVar.f173d.f2304e.d(eVar.o());
                            eVar.f175e.f2304e.d(eVar.l());
                            eVar.f167a = true;
                        } else if (i14 == 1) {
                            f(eVar, 2, 0, i13, 0);
                            gVar = eVar.f173d.f2304e;
                            iL2 = eVar.o();
                            gVar.f2279m = iL2;
                        } else if (i14 == 2) {
                            int i16 = iArr2[0];
                            if (i16 == 1 || i16 == 4) {
                                f(eVar, 1, (int) ((f9 * fVar.o()) + 0.5f), i13, eVar.l());
                                eVar.f173d.f2304e.d(eVar.o());
                                eVar.f175e.f2304e.d(eVar.l());
                                eVar.f167a = true;
                            }
                        } else {
                            if (dVarArr[0].f163f == null || dVarArr[1].f163f == null) {
                            }
                            iO2 = 0;
                            this = this;
                            eVar = eVar;
                            i10 = 2;
                            i9 = i13;
                            iL = 0;
                            this.f(eVar, i10, iO2, i9, iL);
                            eVar.f173d.f2304e.d(eVar.o());
                            eVar.f175e.f2304e.d(eVar.l());
                            eVar.f167a = true;
                        }
                    }
                    if (i13 == 3 && (i10 == 2 || i10 == 1)) {
                        if (i15 == 3) {
                            if (i10 == 2) {
                                f(eVar, 2, 0, 2, 0);
                            }
                            iO2 = eVar.o();
                            float f11 = eVar.V;
                            if (eVar.W == -1) {
                                f11 = 1.0f / f11;
                            }
                            iL = (int) ((iO2 * f11) + 0.5f);
                            i10 = 1;
                        } else {
                            if (i15 == 1) {
                                f(eVar, i10, 0, 2, 0);
                            } else {
                                if (i15 == 2) {
                                    int i17 = iArr2[1];
                                    if (i17 == 1 || i17 == 4) {
                                        iO2 = eVar.o();
                                        iL = (int) ((f10 * fVar.l()) + 0.5f);
                                    }
                                } else if (dVarArr[2].f163f == null || dVarArr[3].f163f == null) {
                                    iO2 = 0;
                                    this = this;
                                    eVar = eVar;
                                    i10 = 2;
                                    i9 = i13;
                                    iL = 0;
                                    this.f(eVar, i10, iO2, i9, iL);
                                    eVar.f173d.f2304e.d(eVar.o());
                                    eVar.f175e.f2304e.d(eVar.l());
                                    eVar.f167a = true;
                                }
                                if (i10 != 3) {
                                }
                            }
                            gVar = eVar.f175e.f2304e;
                            iL2 = eVar.l();
                            gVar.f2279m = iL2;
                        }
                        i9 = i12;
                        this.f(eVar, i10, iO2, i9, iL);
                        eVar.f173d.f2304e.d(eVar.o());
                        eVar.f175e.f2304e.d(eVar.l());
                        eVar.f167a = true;
                    } else if (i10 != 3 && i13 == 3) {
                        if (i14 == 1 || i15 == 1) {
                            f(eVar, 2, 0, 2, 0);
                            eVar.f173d.f2304e.f2279m = eVar.o();
                            gVar = eVar.f175e.f2304e;
                            iL2 = eVar.l();
                            gVar.f2279m = iL2;
                        } else if (i15 == 2 && i14 == 2 && iArr2[0] == 1 && iArr2[1] == 1) {
                            iO2 = (int) ((f9 * fVar.o()) + 0.5f);
                            iL = (int) ((f10 * fVar.l()) + 0.5f);
                            i10 = 1;
                            i9 = i12;
                            this.f(eVar, i10, iO2, i9, iL);
                            eVar.f173d.f2304e.d(eVar.o());
                            eVar.f175e.f2304e.d(eVar.l());
                            eVar.f167a = true;
                        }
                    }
                }
            }
        }
    }

    public final void c() {
        p iVar;
        ArrayList<p> arrayList = this.f2263e;
        arrayList.clear();
        a2.f fVar = this.f2262d;
        fVar.f173d.f();
        fVar.f175e.f();
        arrayList.add(fVar.f173d);
        arrayList.add(fVar.f175e);
        HashSet hashSet = null;
        for (a2.e eVar : fVar.f254p0) {
            if (eVar instanceof a2.i) {
                iVar = new i(eVar);
                eVar.f173d.f();
                eVar.f175e.f();
                iVar.f2305f = ((a2.i) eVar).f249t0;
            } else {
                if (eVar.v()) {
                    if (eVar.f169b == null) {
                        eVar.f169b = new c(0, eVar);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f169b);
                } else {
                    arrayList.add(eVar.f173d);
                }
                if (eVar.w()) {
                    if (eVar.f171c == null) {
                        eVar.f171c = new c(1, eVar);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f171c);
                } else {
                    arrayList.add(eVar.f175e);
                }
                if (eVar instanceof a2.k) {
                    iVar = new j(eVar);
                }
            }
            arrayList.add(iVar);
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((p) it.next()).f();
        }
        for (p pVar : arrayList) {
            if (pVar.f2301b != fVar) {
                pVar.d();
            }
        }
        ArrayList arrayList2 = this.f2266h;
        arrayList2.clear();
        a2.f fVar2 = this.f2259a;
        e(fVar2.f173d, 0, arrayList2);
        e(fVar2.f175e, 1, arrayList2);
        this.f2260b = false;
    }

    public final int d(a2.f fVar, int i9) {
        ArrayList arrayList;
        int i10;
        int i11;
        long j5;
        long j9;
        long jB;
        float f9;
        long j10;
        ArrayList arrayList2 = this.f2266h;
        int size = arrayList2.size();
        int i12 = 0;
        long jMax = 0;
        while (i12 < size) {
            p pVar = ((l) arrayList2.get(i12)).f2282a;
            if (!(pVar instanceof c) ? !(i9 != 0 ? (pVar instanceof m) : (pVar instanceof k)) : ((c) pVar).f2305f != i9) {
                f fVar2 = (i9 == 0 ? fVar.f173d : fVar.f175e).f2307h;
                f fVar3 = (i9 == 0 ? fVar.f173d : fVar.f175e).f2308i;
                boolean zContains = pVar.f2307h.f2278l.contains(fVar2);
                f fVar4 = pVar.f2308i;
                boolean zContains2 = fVar4.f2278l.contains(fVar3);
                long j11 = pVar.j();
                f fVar5 = pVar.f2307h;
                if (zContains && zContains2) {
                    long jB2 = l.b(fVar5, 0L);
                    ArrayList arrayList3 = arrayList2;
                    i10 = size;
                    long jA = l.a(fVar4, 0L);
                    long j12 = jB2 - j11;
                    int i13 = fVar4.f2272f;
                    arrayList = arrayList3;
                    i11 = i12;
                    if (j12 >= (-i13)) {
                        j12 += (long) i13;
                    }
                    long j13 = (-jA) - j11;
                    long j14 = fVar5.f2272f;
                    long j15 = j13 - j14;
                    if (j15 >= j14) {
                        j15 -= j14;
                    }
                    a2.e eVar = pVar.f2301b;
                    if (i9 == 0) {
                        f9 = eVar.f172c0;
                    } else if (i9 == 1) {
                        f9 = eVar.f174d0;
                    } else {
                        eVar.getClass();
                        f9 = -1.0f;
                    }
                    if (f9 > 0.0f) {
                        j10 = (long) ((j12 / (1.0f - f9)) + (j15 / f9));
                    } else {
                        j10 = 0;
                    }
                    float f10 = j10;
                    j5 = (((long) fVar5.f2272f) + ((((long) ((f10 * f9) + 0.5f)) + j11) + ((long) (((1.0f - f9) * f10) + 0.5f)))) - ((long) fVar4.f2272f);
                } else {
                    arrayList = arrayList2;
                    i10 = size;
                    i11 = i12;
                    if (zContains) {
                        jB = l.b(fVar5, fVar5.f2272f);
                        j9 = ((long) fVar5.f2272f) + j11;
                    } else if (zContains2) {
                        long jA2 = l.a(fVar4, fVar4.f2272f);
                        j9 = ((long) (-fVar4.f2272f)) + j11;
                        jB = -jA2;
                    } else {
                        j5 = (pVar.j() + ((long) fVar5.f2272f)) - ((long) fVar4.f2272f);
                    }
                    j5 = Math.max(jB, j9);
                }
            } else {
                arrayList = arrayList2;
                i10 = size;
                i11 = i12;
                j5 = 0;
            }
            jMax = Math.max(jMax, j5);
            i12 = i11 + 1;
            size = i10;
            arrayList2 = arrayList;
        }
        return (int) jMax;
    }

    public final void e(p pVar, int i9, ArrayList arrayList) {
        f fVar;
        f fVar2;
        f fVar3;
        Iterator it = pVar.f2307h.f2277k.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            fVar = pVar.f2308i;
            if (!zHasNext) {
                break;
            }
            d dVar = (d) it.next();
            if (dVar instanceof f) {
                fVar3 = (f) dVar;
            } else if (dVar instanceof p) {
                fVar3 = ((p) dVar).f2307h;
            }
            a(fVar3, i9, arrayList, null);
        }
        for (d dVar2 : fVar.f2277k) {
            if (dVar2 instanceof f) {
                fVar2 = (f) dVar2;
            } else if (dVar2 instanceof p) {
                fVar2 = ((p) dVar2).f2308i;
            }
            a(fVar2, i9, arrayList, null);
        }
        if (i9 == 1) {
            for (d dVar3 : ((m) pVar).f2284k.f2277k) {
                if (dVar3 instanceof f) {
                    a((f) dVar3, i9, arrayList, null);
                }
            }
        }
    }

    public final void f(a2.e eVar, int i9, int i10, int i11, int i12) {
        b bVar = this.f2265g;
        bVar.f2247a = i9;
        bVar.f2248b = i11;
        bVar.f2249c = i10;
        bVar.f2250d = i12;
        this.f2264f.b(eVar, bVar);
        eVar.K(bVar.f2251e);
        eVar.H(bVar.f2252f);
        eVar.D = bVar.f2254h;
        eVar.E(bVar.f2253g);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006f A[PHI: r2 r3
      0x006f: PHI (r2v9 b2.g) = (r2v7 b2.g), (r2v12 b2.g) binds: [B:33:0x008d, B:27:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x006f: PHI (r3v6 int) = (r3v4 int), (r3v8 int) binds: [B:33:0x008d, B:27:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x0072 A[PHI: r2 r3
      0x0072: PHI (r2v8 b2.g) = (r2v7 b2.g), (r2v12 b2.g) binds: [B:33:0x008d, B:27:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x0072: PHI (r3v5 int) = (r3v4 int), (r3v8 int) binds: [B:33:0x008d, B:27:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    public final void g() {
        g gVar;
        int iO;
        a aVar;
        for (a2.e eVar : this.f2259a.f254p0) {
            if (!eVar.f167a) {
                int[] iArr = eVar.f196o0;
                boolean z = false;
                int i9 = iArr[0];
                int i10 = iArr[1];
                int i11 = eVar.f198q;
                int i12 = eVar.f199r;
                boolean z8 = i9 == 2 || (i9 == 3 && i11 == 1);
                if (i10 == 2 || (i10 == 3 && i12 == 1)) {
                    z = true;
                }
                g gVar2 = eVar.f173d.f2304e;
                boolean z9 = gVar2.f2276j;
                g gVar3 = eVar.f175e.f2304e;
                boolean z10 = gVar3.f2276j;
                if (z9 && z10) {
                    f(eVar, 1, gVar2.f2273g, 1, gVar3.f2273g);
                } else {
                    if (z9 && z) {
                        f(eVar, 1, gVar2.f2273g, 2, gVar3.f2273g);
                        gVar = eVar.f175e.f2304e;
                        iO = eVar.l();
                        if (i10 == 3) {
                            gVar.f2279m = iO;
                        } else {
                            gVar.d(iO);
                        }
                    } else if (z10 && z8) {
                        f(eVar, 2, gVar2.f2273g, 1, gVar3.f2273g);
                        gVar = eVar.f173d.f2304e;
                        iO = eVar.o();
                        if (i9 == 3) {
                            gVar.f2279m = iO;
                        } else {
                            gVar.d(iO);
                        }
                    }
                    if (!eVar.f167a && (aVar = eVar.f175e.f2285l) != null) {
                        aVar.d(eVar.Z);
                    }
                }
                eVar.f167a = true;
                if (!eVar.f167a) {
                }
            }
        }
    }
}
