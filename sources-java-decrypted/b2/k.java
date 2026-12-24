package b2;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f2281k = new int[2];

    public static void m(int[] iArr, int i9, int i10, int i11, int i12, float f9, int i13) {
        int i14 = i10 - i9;
        int i15 = i12 - i11;
        if (i13 != -1) {
            if (i13 == 0) {
                iArr[0] = (int) ((i15 * f9) + 0.5f);
                iArr[1] = i15;
                return;
            } else {
                if (i13 != 1) {
                    return;
                }
                iArr[0] = i14;
                iArr[1] = (int) ((i14 * f9) + 0.5f);
                return;
            }
        }
        int i16 = (int) ((i15 * f9) + 0.5f);
        int i17 = (int) ((i14 / f9) + 0.5f);
        if (i16 <= i14) {
            iArr[0] = i16;
            iArr[1] = i15;
        } else if (i17 <= i15) {
            iArr[0] = i14;
            iArr[1] = i17;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x0236, code lost:
    
        if (r3 != 1) goto L128;
     */
    @Override // b2.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(d dVar) {
        int iG;
        int iG2;
        float f9;
        int iG3;
        int iG4;
        float f10;
        float f11;
        float f12;
        int i9;
        if (q.i.e(this.f2309j) == 3) {
            a2.e eVar = this.f2301b;
            l(eVar.H, eVar.J, 0);
            return;
        }
        g gVar = this.f2304e;
        boolean z = gVar.f2276j;
        f fVar = this.f2307h;
        f fVar2 = this.f2308i;
        if (!z && this.f2303d == 3) {
            a2.e eVar2 = this.f2301b;
            int i10 = eVar2.f198q;
            if (i10 == 2) {
                a2.e eVar3 = eVar2.S;
                if (eVar3 != null) {
                    g gVar2 = eVar3.f173d.f2304e;
                    if (gVar2.f2276j) {
                        gVar.d((int) ((gVar2.f2273g * eVar2.f203v) + 0.5f));
                    }
                }
            } else if (i10 == 3) {
                int i11 = eVar2.f199r;
                if (i11 == 0 || i11 == 3) {
                    m mVar = eVar2.f175e;
                    f fVar3 = mVar.f2307h;
                    f fVar4 = mVar.f2308i;
                    boolean z8 = eVar2.H.f163f != null;
                    boolean z9 = eVar2.I.f163f != null;
                    boolean z10 = eVar2.J.f163f != null;
                    boolean z11 = eVar2.K.f163f != null;
                    int i12 = eVar2.W;
                    if (z8 && z9 && z10 && z11) {
                        float f13 = eVar2.V;
                        boolean z12 = fVar3.f2276j;
                        int[] iArr = f2281k;
                        if (z12 && fVar4.f2276j) {
                            if (fVar.f2269c && fVar2.f2269c) {
                                m(iArr, ((f) fVar.f2278l.get(0)).f2273g + fVar.f2272f, ((f) fVar2.f2278l.get(0)).f2273g - fVar2.f2272f, fVar3.f2273g + fVar3.f2272f, fVar4.f2273g - fVar4.f2272f, f13, i12);
                                gVar.d(iArr[0]);
                                this.f2301b.f175e.f2304e.d(iArr[1]);
                                return;
                            }
                            return;
                        }
                        boolean z13 = fVar.f2276j;
                        ArrayList arrayList = fVar3.f2278l;
                        if (z13 && fVar2.f2276j) {
                            if (!fVar3.f2269c || !fVar4.f2269c) {
                                return;
                            }
                            m(iArr, fVar.f2273g + fVar.f2272f, fVar2.f2273g - fVar2.f2272f, ((f) arrayList.get(0)).f2273g + fVar3.f2272f, ((f) fVar4.f2278l.get(0)).f2273g - fVar4.f2272f, f13, i12);
                            gVar.d(iArr[0]);
                            this.f2301b.f175e.f2304e.d(iArr[1]);
                        }
                        if (!fVar.f2269c || !fVar2.f2269c || !fVar3.f2269c || !fVar4.f2269c) {
                            return;
                        }
                        m(iArr, ((f) fVar.f2278l.get(0)).f2273g + fVar.f2272f, ((f) fVar2.f2278l.get(0)).f2273g - fVar2.f2272f, ((f) arrayList.get(0)).f2273g + fVar3.f2272f, ((f) fVar4.f2278l.get(0)).f2273g - fVar4.f2272f, f13, i12);
                        gVar.d(iArr[0]);
                        this.f2301b.f175e.f2304e.d(iArr[1]);
                    } else if (z8 && z10) {
                        if (!fVar.f2269c || !fVar2.f2269c) {
                            return;
                        }
                        float f14 = eVar2.V;
                        int i13 = ((f) fVar.f2278l.get(0)).f2273g + fVar.f2272f;
                        int i14 = ((f) fVar2.f2278l.get(0)).f2273g - fVar2.f2272f;
                        if (i12 == -1 || i12 == 0) {
                            iG3 = g(i14 - i13, 0);
                            int i15 = (int) ((iG3 * f14) + 0.5f);
                            iG4 = g(i15, 1);
                            if (i15 != iG4) {
                                f10 = iG4 / f14;
                                iG3 = (int) (f10 + 0.5f);
                            }
                            gVar.d(iG3);
                            this.f2301b.f175e.f2304e.d(iG4);
                        } else if (i12 == 1) {
                            iG3 = g(i14 - i13, 0);
                            int i16 = (int) ((iG3 / f14) + 0.5f);
                            iG4 = g(i16, 1);
                            if (i16 != iG4) {
                                f10 = iG4 * f14;
                                iG3 = (int) (f10 + 0.5f);
                            }
                            gVar.d(iG3);
                            this.f2301b.f175e.f2304e.d(iG4);
                        }
                    } else if (z9 && z11) {
                        if (!fVar3.f2269c || !fVar4.f2269c) {
                            return;
                        }
                        float f15 = eVar2.V;
                        int i17 = ((f) fVar3.f2278l.get(0)).f2273g + fVar3.f2272f;
                        int i18 = ((f) fVar4.f2278l.get(0)).f2273g - fVar4.f2272f;
                        if (i12 == -1) {
                            iG = g(i18 - i17, 1);
                            int i19 = (int) ((iG / f15) + 0.5f);
                            iG2 = g(i19, 0);
                            if (i19 != iG2) {
                                f9 = iG2 * f15;
                                iG = (int) (f9 + 0.5f);
                            }
                            gVar.d(iG2);
                            this.f2301b.f175e.f2304e.d(iG);
                        } else if (i12 == 0) {
                            iG = g(i18 - i17, 1);
                            int i20 = (int) ((iG * f15) + 0.5f);
                            iG2 = g(i20, 0);
                            if (i20 != iG2) {
                                f9 = iG2 / f15;
                                iG = (int) (f9 + 0.5f);
                            }
                            gVar.d(iG2);
                            this.f2301b.f175e.f2304e.d(iG);
                        }
                    }
                } else {
                    int i21 = eVar2.W;
                    if (i21 != -1) {
                        if (i21 == 0) {
                            f12 = eVar2.f175e.f2304e.f2273g / eVar2.V;
                            i9 = (int) (f12 + 0.5f);
                        } else if (i21 != 1) {
                            i9 = 0;
                        } else {
                            f11 = eVar2.f175e.f2304e.f2273g;
                        }
                        gVar.d(i9);
                    } else {
                        f11 = eVar2.f175e.f2304e.f2273g;
                    }
                    f12 = f11 * eVar2.V;
                    i9 = (int) (f12 + 0.5f);
                    gVar.d(i9);
                }
            }
        }
        if (fVar.f2269c && fVar2.f2269c) {
            if (fVar.f2276j && fVar2.f2276j && gVar.f2276j) {
                return;
            }
            if (!gVar.f2276j && this.f2303d == 3) {
                a2.e eVar4 = this.f2301b;
                if (eVar4.f198q == 0 && !eVar4.v()) {
                    f fVar5 = (f) fVar.f2278l.get(0);
                    f fVar6 = (f) fVar2.f2278l.get(0);
                    int i22 = fVar5.f2273g + fVar.f2272f;
                    int i23 = fVar6.f2273g + fVar2.f2272f;
                    fVar.d(i22);
                    fVar2.d(i23);
                    gVar.d(i23 - i22);
                    return;
                }
            }
            if (!gVar.f2276j && this.f2303d == 3 && this.f2300a == 1 && fVar.f2278l.size() > 0 && fVar2.f2278l.size() > 0) {
                int iMin = Math.min((((f) fVar2.f2278l.get(0)).f2273g + fVar2.f2272f) - (((f) fVar.f2278l.get(0)).f2273g + fVar.f2272f), gVar.f2279m);
                a2.e eVar5 = this.f2301b;
                int i24 = eVar5.f202u;
                int iMax = Math.max(eVar5.f201t, iMin);
                if (i24 > 0) {
                    iMax = Math.min(i24, iMax);
                }
                gVar.d(iMax);
            }
            if (gVar.f2276j) {
                f fVar7 = (f) fVar.f2278l.get(0);
                f fVar8 = (f) fVar2.f2278l.get(0);
                int i25 = fVar7.f2273g;
                int i26 = fVar.f2272f + i25;
                int i27 = fVar8.f2273g;
                int i28 = fVar2.f2272f + i27;
                float f16 = this.f2301b.f172c0;
                if (fVar7 == fVar8) {
                    f16 = 0.5f;
                } else {
                    i25 = i26;
                    i27 = i28;
                }
                fVar.d((int) ((((i27 - i25) - gVar.f2273g) * f16) + i25 + 0.5f));
                fVar2.d(fVar.f2273g + gVar.f2273g);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:102:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:104:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:106:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:107:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0177  */
    /* JADX WARN: Code duplicated, block: B:66:0x017b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0182  */
    /* JADX WARN: Code duplicated, block: B:70:0x0186  */
    /* JADX WARN: Code duplicated, block: B:72:0x018a  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:76:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:79:0x0207  */
    /* JADX WARN: Code duplicated, block: B:80:0x0210  */
    /* JADX WARN: Code duplicated, block: B:81:0x0248  */
    /* JADX WARN: Code duplicated, block: B:84:0x024d  */
    /* JADX WARN: Code duplicated, block: B:99:0x02b4  */
    @Override // b2.p
    public final void d() {
        a2.e eVar;
        a2.e eVar2;
        int i9;
        a2.e eVar3;
        a2.d[] dVarArr;
        a2.d dVar;
        a2.d dVar2;
        a2.d dVar3;
        a2.e eVar4;
        f fVarH;
        f fVarH2;
        a2.d dVar4;
        a2.e eVar5;
        int i10;
        a2.e eVar6;
        ArrayList arrayList;
        a2.e eVar7;
        int i11;
        a2.e eVar8 = this.f2301b;
        boolean z = eVar8.f167a;
        g gVar = this.f2304e;
        if (z) {
            gVar.d(eVar8.o());
        }
        boolean z8 = gVar.f2276j;
        f fVar = this.f2308i;
        f fVar2 = this.f2307h;
        if (!z8) {
            a2.e eVar9 = this.f2301b;
            int i12 = eVar9.f196o0[0];
            this.f2303d = i12;
            if (i12 != 3) {
                if (i12 == 4 && (eVar7 = eVar9.S) != null && ((i11 = eVar7.f196o0[0]) == 1 || i11 == 4)) {
                    int iO = (eVar7.o() - this.f2301b.H.e()) - this.f2301b.J.e();
                    p.b(fVar2, eVar7.f173d.f2307h, this.f2301b.H.e());
                    p.b(fVar, eVar7.f173d.f2308i, -this.f2301b.J.e());
                    gVar.d(iO);
                    return;
                }
                if (i12 == 1) {
                    gVar.d(eVar9.o());
                }
            }
        } else if (this.f2303d == 4 && (eVar2 = (eVar = this.f2301b).S) != null && ((i9 = eVar2.f196o0[0]) == 1 || i9 == 4)) {
            p.b(fVar2, eVar2.f173d.f2307h, eVar.H.e());
            p.b(fVar, eVar2.f173d.f2308i, -this.f2301b.J.e());
            return;
        }
        if (!gVar.f2276j) {
            if (this.f2303d == 3) {
                eVar5 = this.f2301b;
                i10 = eVar5.f198q;
                if (i10 != 2) {
                    eVar6 = eVar5.S;
                    if (eVar6 != null) {
                        g gVar2 = eVar6.f175e.f2304e;
                        gVar.f2278l.add(gVar2);
                        gVar2.f2277k.add(gVar);
                        gVar.f2268b = true;
                        gVar.f2277k.add(fVar2);
                        gVar.f2277k.add(fVar);
                    }
                } else if (i10 == 3) {
                    if (eVar5.f199r == 3) {
                        fVar2.f2267a = this;
                        fVar.f2267a = this;
                        m mVar = eVar5.f175e;
                        mVar.f2307h.f2267a = this;
                        mVar.f2308i.f2267a = this;
                        gVar.f2267a = this;
                        if (eVar5.w()) {
                            gVar.f2278l.add(this.f2301b.f175e.f2304e);
                            this.f2301b.f175e.f2304e.f2277k.add(gVar);
                            m mVar2 = this.f2301b.f175e;
                            mVar2.f2304e.f2267a = this;
                            gVar.f2278l.add(mVar2.f2307h);
                            gVar.f2278l.add(this.f2301b.f175e.f2308i);
                            this.f2301b.f175e.f2307h.f2277k.add(gVar);
                            arrayList = this.f2301b.f175e.f2308i.f2277k;
                        } else if (this.f2301b.v()) {
                            this.f2301b.f175e.f2304e.f2278l.add(gVar);
                            gVar.f2277k.add(this.f2301b.f175e.f2304e);
                        } else {
                            arrayList = this.f2301b.f175e.f2304e.f2278l;
                        }
                    } else {
                        g gVar3 = eVar5.f175e.f2304e;
                        gVar.f2278l.add(gVar3);
                        gVar3.f2277k.add(gVar);
                        this.f2301b.f175e.f2307h.f2277k.add(gVar);
                        this.f2301b.f175e.f2308i.f2277k.add(gVar);
                        gVar.f2268b = true;
                        gVar.f2277k.add(fVar2);
                        gVar.f2277k.add(fVar);
                        fVar2.f2278l.add(gVar);
                        arrayList = fVar.f2278l;
                    }
                    arrayList.add(gVar);
                }
            }
            eVar3 = this.f2301b;
            dVarArr = eVar3.P;
            dVar = dVarArr[0];
            dVar2 = dVar.f163f;
            if (dVar2 != null) {
            }
            if (dVar2 == null) {
                dVar3 = dVarArr[1];
                if (dVar3.f163f == null) {
                    if (eVar3 instanceof a2.j) {
                        return;
                    } else {
                        return;
                    }
                }
                fVarH = p.h(dVar3);
                if (fVarH != null) {
                    p.b(fVar, fVarH, -this.f2301b.P[1].e());
                    c(fVar2, fVar, -1, gVar);
                    return;
                }
                return;
            }
            fVarH2 = p.h(dVar);
            if (fVarH2 != null) {
                return;
            } else {
                p.b(fVar2, fVarH2, this.f2301b.P[0].e());
            }
            c(fVar, fVar2, 1, gVar);
            return;
        }
        a2.e eVar10 = this.f2301b;
        if (eVar10.f167a) {
            a2.d[] dVarArr2 = eVar10.P;
            a2.d dVar5 = dVarArr2[0];
            a2.d dVar6 = dVar5.f163f;
            if (dVar6 == null || dVarArr2[1].f163f == null) {
                if (dVar6 != null) {
                    f fVarH3 = p.h(dVar5);
                    if (fVarH3 == null) {
                        return;
                    } else {
                        p.b(fVar2, fVarH3, this.f2301b.P[0].e());
                    }
                } else {
                    a2.d dVar7 = dVarArr2[1];
                    if (dVar7.f163f != null) {
                        f fVarH4 = p.h(dVar7);
                        if (fVarH4 != null) {
                            p.b(fVar, fVarH4, -this.f2301b.P[1].e());
                            p.b(fVar2, fVar, -gVar.f2273g);
                            return;
                        }
                        return;
                    }
                    if ((eVar10 instanceof a2.j) || eVar10.S == null || eVar10.j(7).f163f != null) {
                        return;
                    }
                    a2.e eVar11 = this.f2301b;
                    p.b(fVar2, eVar11.S.f173d.f2307h, eVar11.p());
                }
                p.b(fVar, fVar2, gVar.f2273g);
                return;
            }
            if (!eVar10.v()) {
                f fVarH5 = p.h(this.f2301b.P[0]);
                if (fVarH5 != null) {
                    p.b(fVar2, fVarH5, this.f2301b.P[0].e());
                }
                f fVarH6 = p.h(this.f2301b.P[1]);
                if (fVarH6 != null) {
                    p.b(fVar, fVarH6, -this.f2301b.P[1].e());
                }
                fVar2.f2268b = true;
                fVar.f2268b = true;
                return;
            }
            fVar2.f2272f = this.f2301b.P[0].e();
            dVar4 = this.f2301b.P[1];
        } else {
            if (this.f2303d == 3) {
                eVar5 = this.f2301b;
                i10 = eVar5.f198q;
                if (i10 != 2) {
                    eVar6 = eVar5.S;
                    if (eVar6 != null) {
                        g gVar4 = eVar6.f175e.f2304e;
                        gVar.f2278l.add(gVar4);
                        gVar4.f2277k.add(gVar);
                        gVar.f2268b = true;
                        gVar.f2277k.add(fVar2);
                        gVar.f2277k.add(fVar);
                    }
                } else if (i10 == 3) {
                    if (eVar5.f199r == 3) {
                        fVar2.f2267a = this;
                        fVar.f2267a = this;
                        m mVar3 = eVar5.f175e;
                        mVar3.f2307h.f2267a = this;
                        mVar3.f2308i.f2267a = this;
                        gVar.f2267a = this;
                        if (eVar5.w()) {
                            gVar.f2278l.add(this.f2301b.f175e.f2304e);
                            this.f2301b.f175e.f2304e.f2277k.add(gVar);
                            m mVar4 = this.f2301b.f175e;
                            mVar4.f2304e.f2267a = this;
                            gVar.f2278l.add(mVar4.f2307h);
                            gVar.f2278l.add(this.f2301b.f175e.f2308i);
                            this.f2301b.f175e.f2307h.f2277k.add(gVar);
                            arrayList = this.f2301b.f175e.f2308i.f2277k;
                        } else if (this.f2301b.v()) {
                            this.f2301b.f175e.f2304e.f2278l.add(gVar);
                            gVar.f2277k.add(this.f2301b.f175e.f2304e);
                        } else {
                            arrayList = this.f2301b.f175e.f2304e.f2278l;
                        }
                    } else {
                        g gVar5 = eVar5.f175e.f2304e;
                        gVar.f2278l.add(gVar5);
                        gVar5.f2277k.add(gVar);
                        this.f2301b.f175e.f2307h.f2277k.add(gVar);
                        this.f2301b.f175e.f2308i.f2277k.add(gVar);
                        gVar.f2268b = true;
                        gVar.f2277k.add(fVar2);
                        gVar.f2277k.add(fVar);
                        fVar2.f2278l.add(gVar);
                        arrayList = fVar.f2278l;
                    }
                    arrayList.add(gVar);
                }
            }
            eVar3 = this.f2301b;
            dVarArr = eVar3.P;
            dVar = dVarArr[0];
            dVar2 = dVar.f163f;
            if (dVar2 != null || dVarArr[1].f163f == null) {
                if (dVar2 == null) {
                    fVarH2 = p.h(dVar);
                    if (fVarH2 != null) {
                        return;
                    } else {
                        p.b(fVar2, fVarH2, this.f2301b.P[0].e());
                    }
                } else {
                    dVar3 = dVarArr[1];
                    if (dVar3.f163f == null) {
                        fVarH = p.h(dVar3);
                        if (fVarH != null) {
                            p.b(fVar, fVarH, -this.f2301b.P[1].e());
                            c(fVar2, fVar, -1, gVar);
                            return;
                        }
                        return;
                    }
                    if ((eVar3 instanceof a2.j) || (eVar4 = eVar3.S) == null) {
                        return;
                    } else {
                        p.b(fVar2, eVar4.f173d.f2307h, eVar3.p());
                    }
                }
                c(fVar, fVar2, 1, gVar);
                return;
            }
            if (!eVar3.v()) {
                f fVarH7 = p.h(this.f2301b.P[0]);
                f fVarH8 = p.h(this.f2301b.P[1]);
                if (fVarH7 != null) {
                    fVarH7.b(this);
                }
                if (fVarH8 != null) {
                    fVarH8.b(this);
                }
                this.f2309j = 4;
                return;
            }
            fVar2.f2272f = this.f2301b.P[0].e();
            dVar4 = this.f2301b.P[1];
        }
        fVar.f2272f = -dVar4.e();
    }

    @Override // b2.p
    public final void e() {
        f fVar = this.f2307h;
        if (fVar.f2276j) {
            this.f2301b.X = fVar.f2273g;
        }
    }

    @Override // b2.p
    public final void f() {
        this.f2302c = null;
        this.f2307h.c();
        this.f2308i.c();
        this.f2304e.c();
        this.f2306g = false;
    }

    @Override // b2.p
    public final boolean k() {
        return this.f2303d != 3 || this.f2301b.f198q == 0;
    }

    public final void n() {
        this.f2306g = false;
        f fVar = this.f2307h;
        fVar.c();
        fVar.f2276j = false;
        f fVar2 = this.f2308i;
        fVar2.c();
        fVar2.f2276j = false;
        this.f2304e.f2276j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f2301b.f180g0;
    }
}
