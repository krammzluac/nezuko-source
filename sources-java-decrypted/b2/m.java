package b2;

/* JADX INFO: loaded from: classes.dex */
public final class m extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f2284k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f2285l;

    @Override // b2.d
    public final void a(d dVar) {
        float f9;
        int i9;
        float f10;
        if (q.i.e(this.f2309j) == 3) {
            a2.e eVar = this.f2301b;
            l(eVar.I, eVar.K, 1);
            return;
        }
        g gVar = this.f2304e;
        if (gVar.f2269c && !gVar.f2276j && this.f2303d == 3) {
            a2.e eVar2 = this.f2301b;
            int i10 = eVar2.f199r;
            if (i10 == 2) {
                a2.e eVar3 = eVar2.S;
                if (eVar3 != null) {
                    g gVar2 = eVar3.f175e.f2304e;
                    if (gVar2.f2276j) {
                        f9 = gVar2.f2273g * eVar2.f206y;
                        i9 = (int) (f9 + 0.5f);
                        gVar.d(i9);
                    }
                }
            } else if (i10 == 3) {
                g gVar3 = eVar2.f173d.f2304e;
                if (gVar3.f2276j) {
                    int i11 = eVar2.W;
                    if (i11 != -1) {
                        if (i11 == 0) {
                            f9 = gVar3.f2273g * eVar2.V;
                            i9 = (int) (f9 + 0.5f);
                        } else if (i11 != 1) {
                            i9 = 0;
                        } else {
                            f10 = gVar3.f2273g;
                        }
                        gVar.d(i9);
                    } else {
                        f10 = gVar3.f2273g;
                    }
                    f9 = f10 / eVar2.V;
                    i9 = (int) (f9 + 0.5f);
                    gVar.d(i9);
                }
            }
        }
        f fVar = this.f2307h;
        if (fVar.f2269c) {
            f fVar2 = this.f2308i;
            if (fVar2.f2269c) {
                if (fVar.f2276j && fVar2.f2276j && gVar.f2276j) {
                    return;
                }
                if (!gVar.f2276j && this.f2303d == 3) {
                    a2.e eVar4 = this.f2301b;
                    if (eVar4.f198q == 0 && !eVar4.w()) {
                        f fVar3 = (f) fVar.f2278l.get(0);
                        f fVar4 = (f) fVar2.f2278l.get(0);
                        int i12 = fVar3.f2273g + fVar.f2272f;
                        int i13 = fVar4.f2273g + fVar2.f2272f;
                        fVar.d(i12);
                        fVar2.d(i13);
                        gVar.d(i13 - i12);
                        return;
                    }
                }
                if (!gVar.f2276j && this.f2303d == 3 && this.f2300a == 1 && fVar.f2278l.size() > 0 && fVar2.f2278l.size() > 0) {
                    f fVar5 = (f) fVar.f2278l.get(0);
                    int i14 = (((f) fVar2.f2278l.get(0)).f2273g + fVar2.f2272f) - (fVar5.f2273g + fVar.f2272f);
                    int i15 = gVar.f2279m;
                    if (i14 < i15) {
                        gVar.d(i14);
                    } else {
                        gVar.d(i15);
                    }
                }
                if (gVar.f2276j && fVar.f2278l.size() > 0 && fVar2.f2278l.size() > 0) {
                    f fVar6 = (f) fVar.f2278l.get(0);
                    f fVar7 = (f) fVar2.f2278l.get(0);
                    int i16 = fVar6.f2273g;
                    int i17 = fVar.f2272f + i16;
                    int i18 = fVar7.f2273g;
                    int i19 = fVar2.f2272f + i18;
                    float f11 = this.f2301b.f174d0;
                    if (fVar6 == fVar7) {
                        f11 = 0.5f;
                    } else {
                        i16 = i17;
                        i18 = i19;
                    }
                    fVar.d((int) ((((i18 - i16) - gVar.f2273g) * f11) + i16 + 0.5f));
                    fVar2.d(fVar.f2273g + gVar.f2273g);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x025d  */
    /* JADX WARN: Code duplicated, block: B:152:0x030c A[PHI: r0
      0x030c: PHI (r0v22 b2.k) = (r0v15 b2.k), (r0v31 b2.k) binds: [B:151:0x030a, B:125:0x0298] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // b2.p
    public final void d() {
        a2.e eVar;
        a2.e eVar2;
        a2.e eVar3;
        k kVar;
        p pVar;
        a2.e eVar4;
        a2.e eVar5;
        a2.e eVar6 = this.f2301b;
        boolean z = eVar6.f167a;
        g gVar = this.f2304e;
        if (z) {
            gVar.d(eVar6.l());
        }
        boolean z8 = gVar.f2276j;
        f fVar = this.f2308i;
        f fVar2 = this.f2307h;
        if (!z8) {
            a2.e eVar7 = this.f2301b;
            this.f2303d = eVar7.f196o0[1];
            if (eVar7.D) {
                this.f2285l = new a(this);
            }
            int i9 = this.f2303d;
            if (i9 != 3) {
                if (i9 == 4 && (eVar5 = this.f2301b.S) != null && eVar5.f196o0[1] == 1) {
                    int iL = (eVar5.l() - this.f2301b.I.e()) - this.f2301b.K.e();
                    p.b(fVar2, eVar5.f175e.f2307h, this.f2301b.I.e());
                    p.b(fVar, eVar5.f175e.f2308i, -this.f2301b.K.e());
                    gVar.d(iL);
                    return;
                }
                if (i9 == 1) {
                    gVar.d(this.f2301b.l());
                }
            }
        } else if (this.f2303d == 4 && (eVar2 = (eVar = this.f2301b).S) != null && eVar2.f196o0[1] == 1) {
            p.b(fVar2, eVar2.f175e.f2307h, eVar.I.e());
            p.b(fVar, eVar2.f175e.f2308i, -this.f2301b.K.e());
            return;
        }
        boolean z9 = gVar.f2276j;
        f fVar3 = this.f2284k;
        if (z9) {
            a2.e eVar8 = this.f2301b;
            if (eVar8.f167a) {
                a2.d[] dVarArr = eVar8.P;
                a2.d dVar = dVarArr[2];
                a2.d dVar2 = dVar.f163f;
                if (dVar2 != null && dVarArr[3].f163f != null) {
                    if (eVar8.w()) {
                        fVar2.f2272f = this.f2301b.P[2].e();
                        fVar.f2272f = -this.f2301b.P[3].e();
                    } else {
                        f fVarH = p.h(this.f2301b.P[2]);
                        if (fVarH != null) {
                            p.b(fVar2, fVarH, this.f2301b.P[2].e());
                        }
                        f fVarH2 = p.h(this.f2301b.P[3]);
                        if (fVarH2 != null) {
                            p.b(fVar, fVarH2, -this.f2301b.P[3].e());
                        }
                        fVar2.f2268b = true;
                        fVar.f2268b = true;
                    }
                    eVar4 = this.f2301b;
                    if (!eVar4.D) {
                        return;
                    }
                } else if (dVar2 != null) {
                    f fVarH3 = p.h(dVar);
                    if (fVarH3 == null) {
                        return;
                    }
                    p.b(fVar2, fVarH3, this.f2301b.P[2].e());
                    p.b(fVar, fVar2, gVar.f2273g);
                    eVar4 = this.f2301b;
                    if (!eVar4.D) {
                        return;
                    }
                } else {
                    a2.d dVar3 = dVarArr[3];
                    if (dVar3.f163f != null) {
                        f fVarH4 = p.h(dVar3);
                        if (fVarH4 != null) {
                            p.b(fVar, fVarH4, -this.f2301b.P[3].e());
                            p.b(fVar2, fVar, -gVar.f2273g);
                        }
                        eVar4 = this.f2301b;
                        if (!eVar4.D) {
                            return;
                        }
                    } else {
                        a2.d dVar4 = dVarArr[4];
                        if (dVar4.f163f != null) {
                            f fVarH5 = p.h(dVar4);
                            if (fVarH5 != null) {
                                p.b(fVar3, fVarH5, 0);
                                p.b(fVar2, fVar3, -this.f2301b.Z);
                                p.b(fVar, fVar2, gVar.f2273g);
                                return;
                            }
                            return;
                        }
                        if ((eVar8 instanceof a2.j) || eVar8.S == null || eVar8.j(7).f163f != null) {
                            return;
                        }
                        a2.e eVar9 = this.f2301b;
                        p.b(fVar2, eVar9.S.f175e.f2307h, eVar9.q());
                        p.b(fVar, fVar2, gVar.f2273g);
                        eVar4 = this.f2301b;
                        if (!eVar4.D) {
                            return;
                        }
                    }
                }
                p.b(fVar3, fVar2, eVar4.Z);
                return;
            }
        }
        if (z9 || this.f2303d != 3) {
            gVar.b(this);
        } else {
            a2.e eVar10 = this.f2301b;
            int i10 = eVar10.f199r;
            if (i10 == 2) {
                a2.e eVar11 = eVar10.S;
                if (eVar11 != null) {
                    pVar = eVar11.f175e;
                    g gVar2 = pVar.f2304e;
                    gVar.f2278l.add(gVar2);
                    gVar2.f2277k.add(gVar);
                    gVar.f2268b = true;
                    gVar.f2277k.add(fVar2);
                    gVar.f2277k.add(fVar);
                }
            } else if (i10 == 3 && !eVar10.w()) {
                a2.e eVar12 = this.f2301b;
                if (eVar12.f198q != 3) {
                    pVar = eVar12.f173d;
                    g gVar3 = pVar.f2304e;
                    gVar.f2278l.add(gVar3);
                    gVar3.f2277k.add(gVar);
                    gVar.f2268b = true;
                    gVar.f2277k.add(fVar2);
                    gVar.f2277k.add(fVar);
                }
            }
        }
        a2.e eVar13 = this.f2301b;
        a2.d[] dVarArr2 = eVar13.P;
        a2.d dVar5 = dVarArr2[2];
        a2.d dVar6 = dVar5.f163f;
        if (dVar6 != null && dVarArr2[3].f163f != null) {
            if (eVar13.w()) {
                fVar2.f2272f = this.f2301b.P[2].e();
                fVar.f2272f = -this.f2301b.P[3].e();
            } else {
                f fVarH6 = p.h(this.f2301b.P[2]);
                f fVarH7 = p.h(this.f2301b.P[3]);
                if (fVarH6 != null) {
                    fVarH6.b(this);
                }
                if (fVarH7 != null) {
                    fVarH7.b(this);
                }
                this.f2309j = 4;
            }
            if (this.f2301b.D) {
                c(fVar3, fVar2, 1, this.f2285l);
            }
        } else if (dVar6 != null) {
            f fVarH8 = p.h(dVar5);
            if (fVarH8 != null) {
                p.b(fVar2, fVarH8, this.f2301b.P[2].e());
                c(fVar, fVar2, 1, gVar);
                if (this.f2301b.D) {
                    c(fVar3, fVar2, 1, this.f2285l);
                }
                if (this.f2303d == 3) {
                    a2.e eVar14 = this.f2301b;
                    if (eVar14.V > 0.0f) {
                        kVar = eVar14.f173d;
                        if (kVar.f2303d == 3) {
                            kVar.f2304e.f2277k.add(gVar);
                            gVar.f2278l.add(this.f2301b.f173d.f2304e);
                            gVar.f2267a = this;
                        }
                    }
                }
            }
        } else {
            a2.d dVar7 = dVarArr2[3];
            if (dVar7.f163f != null) {
                f fVarH9 = p.h(dVar7);
                if (fVarH9 != null) {
                    p.b(fVar, fVarH9, -this.f2301b.P[3].e());
                    c(fVar2, fVar, -1, gVar);
                    if (this.f2301b.D) {
                        c(fVar3, fVar2, 1, this.f2285l);
                    }
                }
            } else {
                a2.d dVar8 = dVarArr2[4];
                if (dVar8.f163f != null) {
                    f fVarH10 = p.h(dVar8);
                    if (fVarH10 != null) {
                        p.b(fVar3, fVarH10, 0);
                        c(fVar2, fVar3, -1, this.f2285l);
                        c(fVar, fVar2, 1, gVar);
                    }
                } else if (!(eVar13 instanceof a2.j) && (eVar3 = eVar13.S) != null) {
                    p.b(fVar2, eVar3.f175e.f2307h, eVar13.q());
                    c(fVar, fVar2, 1, gVar);
                    if (this.f2301b.D) {
                        c(fVar3, fVar2, 1, this.f2285l);
                    }
                    if (this.f2303d == 3) {
                        a2.e eVar15 = this.f2301b;
                        if (eVar15.V > 0.0f) {
                            kVar = eVar15.f173d;
                            if (kVar.f2303d == 3) {
                                kVar.f2304e.f2277k.add(gVar);
                                gVar.f2278l.add(this.f2301b.f173d.f2304e);
                                gVar.f2267a = this;
                            }
                        }
                    }
                }
            }
        }
        if (gVar.f2278l.size() == 0) {
            gVar.f2269c = true;
        }
    }

    @Override // b2.p
    public final void e() {
        f fVar = this.f2307h;
        if (fVar.f2276j) {
            this.f2301b.Y = fVar.f2273g;
        }
    }

    @Override // b2.p
    public final void f() {
        this.f2302c = null;
        this.f2307h.c();
        this.f2308i.c();
        this.f2284k.c();
        this.f2304e.c();
        this.f2306g = false;
    }

    @Override // b2.p
    public final boolean k() {
        return this.f2303d != 3 || this.f2301b.f199r == 0;
    }

    public final void m() {
        this.f2306g = false;
        f fVar = this.f2307h;
        fVar.c();
        fVar.f2276j = false;
        f fVar2 = this.f2308i;
        fVar2.c();
        fVar2.f2276j = false;
        f fVar3 = this.f2284k;
        fVar3.c();
        fVar3.f2276j = false;
        this.f2304e.f2276j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.f2301b.f180g0;
    }
}
