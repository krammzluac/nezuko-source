package a2;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f217a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f222f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d f223g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f224h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f225i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f226j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f227k;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f233q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ h f234r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f218b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f219c = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f228l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f229m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f230n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f231o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f232p = 0;

    public g(h hVar, int i9, d dVar, d dVar2, d dVar3, d dVar4, int i10) {
        this.f234r = hVar;
        this.f224h = 0;
        this.f225i = 0;
        this.f226j = 0;
        this.f227k = 0;
        this.f233q = 0;
        this.f217a = i9;
        this.f220d = dVar;
        this.f221e = dVar2;
        this.f222f = dVar3;
        this.f223g = dVar4;
        this.f224h = hVar.f240v0;
        this.f225i = hVar.f236r0;
        this.f226j = hVar.f241w0;
        this.f227k = hVar.f237s0;
        this.f233q = i10;
    }

    public final void a(e eVar) {
        int i9 = this.f217a;
        h hVar = this.f234r;
        if (i9 == 0) {
            int iP = hVar.P(this.f233q, eVar);
            if (eVar.f196o0[0] == 3) {
                this.f232p++;
                iP = 0;
            }
            this.f228l = iP + (eVar.f178f0 != 8 ? hVar.O0 : 0) + this.f228l;
            int iO = hVar.O(this.f233q, eVar);
            if (this.f218b == null || this.f219c < iO) {
                this.f218b = eVar;
                this.f219c = iO;
                this.f229m = iO;
            }
        } else {
            int iP2 = hVar.P(this.f233q, eVar);
            int iO2 = hVar.O(this.f233q, eVar);
            if (eVar.f196o0[1] == 3) {
                this.f232p++;
                iO2 = 0;
            }
            this.f229m = iO2 + (eVar.f178f0 != 8 ? hVar.P0 : 0) + this.f229m;
            if (this.f218b == null || this.f219c < iP2) {
                this.f218b = eVar;
                this.f219c = iP2;
                this.f228l = iP2;
            }
        }
        this.f231o++;
    }

    public final void b(int i9, boolean z, boolean z8) {
        h hVar;
        int i10;
        int i11;
        int i12;
        int i13;
        e eVar;
        int i14;
        int i15;
        float f9;
        int i16;
        int i17;
        int i18 = this.f231o;
        int i19 = 0;
        while (true) {
            hVar = this.f234r;
            if (i19 >= i18 || (i17 = this.f230n + i19) >= hVar.f235a1) {
                break;
            }
            e eVar2 = hVar.Z0[i17];
            if (eVar2 != null) {
                eVar2.B();
            }
            i19++;
        }
        if (i18 == 0 || this.f218b == null) {
            return;
        }
        boolean z9 = z8 && i9 == 0;
        int i20 = -1;
        int i21 = -1;
        for (int i22 = 0; i22 < i18; i22++) {
            int i23 = this.f230n + (z ? (i18 - 1) - i22 : i22);
            if (i23 >= hVar.f235a1) {
                break;
            }
            e eVar3 = hVar.Z0[i23];
            if (eVar3 != null && eVar3.f178f0 == 0) {
                if (i20 == -1) {
                    i20 = i22;
                }
                i21 = i22;
            }
        }
        if (this.f217a != 0) {
            e eVar4 = this.f218b;
            eVar4.f182h0 = hVar.C0;
            int i24 = this.f224h;
            if (i9 > 0) {
                i24 += hVar.O0;
            }
            d dVar = eVar4.H;
            d dVar2 = eVar4.J;
            if (z) {
                dVar2.a(this.f222f, i24);
                if (z8) {
                    dVar.a(this.f220d, this.f226j);
                }
                if (i9 > 0) {
                    this.f222f.f161d.H.a(dVar2, 0);
                }
            } else {
                dVar.a(this.f220d, i24);
                if (z8) {
                    dVar2.a(this.f222f, this.f226j);
                }
                if (i9 > 0) {
                    this.f220d.f161d.J.a(dVar, 0);
                }
            }
            e eVar5 = null;
            for (int i25 = 0; i25 < i18; i25++) {
                int i26 = this.f230n + i25;
                if (i26 >= hVar.f235a1) {
                    return;
                }
                e eVar6 = hVar.Z0[i26];
                if (eVar6 != null) {
                    d dVar3 = eVar6.I;
                    if (i25 == 0) {
                        eVar6.g(dVar3, this.f221e, this.f225i);
                        int i27 = hVar.D0;
                        float f10 = hVar.J0;
                        if (this.f230n == 0) {
                            i13 = hVar.F0;
                            i12 = -1;
                            if (i13 != -1) {
                                f10 = hVar.L0;
                            }
                            eVar6.f184i0 = i13;
                            eVar6.f174d0 = f10;
                        } else {
                            i12 = -1;
                        }
                        if (!z8 || (i13 = hVar.H0) == i12) {
                            i13 = i27;
                        } else {
                            f10 = hVar.N0;
                        }
                        eVar6.f184i0 = i13;
                        eVar6.f174d0 = f10;
                    }
                    if (i25 == i18 - 1) {
                        eVar6.g(eVar6.K, this.f223g, this.f227k);
                    }
                    if (eVar5 != null) {
                        int i28 = hVar.P0;
                        d dVar4 = eVar5.K;
                        dVar3.a(dVar4, i28);
                        if (i25 == i20) {
                            int i29 = this.f225i;
                            if (dVar3.h()) {
                                dVar3.f165h = i29;
                            }
                        }
                        dVar4.a(dVar3, 0);
                        if (i25 == i21 + 1) {
                            int i30 = this.f227k;
                            if (dVar4.h()) {
                                dVar4.f165h = i30;
                            }
                        }
                    }
                    if (eVar6 != eVar4) {
                        d dVar5 = eVar6.J;
                        d dVar6 = eVar6.H;
                        if (z) {
                            int i31 = hVar.Q0;
                            if (i31 == 0) {
                                i11 = 0;
                            } else if (i31 == 1) {
                                dVar6.a(dVar, 0);
                            } else if (i31 == 2) {
                                i11 = 0;
                                dVar6.a(dVar, 0);
                            }
                            dVar5.a(dVar2, i11);
                        } else {
                            int i32 = hVar.Q0;
                            if (i32 != 0) {
                                if (i32 == 1) {
                                    i10 = 0;
                                } else if (i32 == 2) {
                                    if (z9) {
                                        dVar6.a(this.f220d, this.f224h);
                                        dVar5.a(this.f222f, this.f226j);
                                    } else {
                                        i10 = 0;
                                        dVar6.a(dVar, 0);
                                    }
                                }
                                dVar5.a(dVar2, i10);
                            } else {
                                dVar6.a(dVar, 0);
                            }
                        }
                    }
                    eVar5 = eVar6;
                }
            }
            return;
        }
        e eVar7 = this.f218b;
        eVar7.f184i0 = hVar.D0;
        int i33 = this.f225i;
        if (i9 > 0) {
            i33 += hVar.P0;
        }
        d dVar7 = this.f221e;
        d dVar8 = eVar7.I;
        dVar8.a(dVar7, i33);
        d dVar9 = eVar7.K;
        if (z8) {
            dVar9.a(this.f223g, this.f227k);
        }
        if (i9 > 0) {
            this.f221e.f161d.K.a(dVar8, 0);
        }
        if (hVar.R0 != 3 || eVar7.D) {
            eVar = eVar7;
            break;
        }
        int i34 = 0;
        while (true) {
            if (i34 < i18) {
                int i35 = this.f230n + (z ? (i18 - 1) - i34 : i34);
                if (i35 < hVar.f235a1) {
                    eVar = hVar.Z0[i35];
                    if (eVar.D) {
                        break;
                    } else {
                        i34++;
                    }
                }
            }
            eVar = eVar7;
            break;
        }
        e eVar8 = null;
        int i36 = 0;
        while (i36 < i18) {
            int i37 = z ? (i18 - 1) - i36 : i36;
            int i38 = this.f230n + i37;
            if (i38 >= hVar.f235a1) {
                return;
            }
            e eVar9 = hVar.Z0[i38];
            if (eVar9 == null) {
                i18 = i18;
            } else {
                d dVar10 = eVar9.H;
                if (i36 == 0) {
                    eVar9.g(dVar10, this.f220d, this.f224h);
                }
                if (i37 == 0) {
                    int i39 = hVar.C0;
                    float f11 = z ? 1.0f - hVar.I0 : hVar.I0;
                    if (this.f230n == 0 && (i16 = hVar.E0) != -1) {
                        f9 = z ? 1.0f - hVar.K0 : hVar.K0;
                        i15 = i16;
                    } else if (!z8 || (i15 = hVar.G0) == -1) {
                        i15 = i39;
                        f9 = f11;
                    } else {
                        f9 = z ? 1.0f - hVar.M0 : hVar.M0;
                    }
                    eVar9.f182h0 = i15;
                    eVar9.f172c0 = f9;
                }
                if (i36 == i18 - 1) {
                    eVar9.g(eVar9.J, this.f222f, this.f226j);
                }
                if (eVar8 != null) {
                    int i40 = hVar.O0;
                    d dVar11 = eVar8.J;
                    dVar10.a(dVar11, i40);
                    if (i36 == i20) {
                        int i41 = this.f224h;
                        if (dVar10.h()) {
                            dVar10.f165h = i41;
                        }
                    }
                    dVar11.a(dVar10, 0);
                    if (i36 == i21 + 1) {
                        int i42 = this.f226j;
                        if (dVar11.h()) {
                            dVar11.f165h = i42;
                        }
                    }
                }
                if (eVar9 != eVar7) {
                    int i43 = hVar.R0;
                    if (i43 == 3 && eVar.D && eVar9 != eVar && eVar9.D) {
                        eVar9.L.a(eVar.L, 0);
                    } else {
                        d dVar12 = eVar9.I;
                        if (i43 != 0) {
                            d dVar13 = eVar9.K;
                            if (i43 == 1) {
                                i14 = 0;
                            } else if (z9) {
                                dVar12.a(this.f221e, this.f225i);
                                dVar13.a(this.f223g, this.f227k);
                            } else {
                                i14 = 0;
                                dVar12.a(dVar8, 0);
                            }
                            dVar13.a(dVar9, i14);
                        } else {
                            dVar12.a(dVar8, 0);
                        }
                    }
                }
                eVar8 = eVar9;
            }
            i36++;
            i18 = i18;
        }
    }

    public final int c() {
        return this.f217a == 1 ? this.f229m - this.f234r.P0 : this.f229m;
    }

    public final int d() {
        return this.f217a == 0 ? this.f228l - this.f234r.O0 : this.f228l;
    }

    public final void e(int i9) {
        h hVar;
        int i10;
        int i11;
        int iO;
        int iL;
        int i12 = this.f232p;
        if (i12 == 0) {
            return;
        }
        int i13 = this.f231o;
        int i14 = i9 / i12;
        int i15 = 0;
        while (true) {
            hVar = this.f234r;
            if (i15 >= i13 || (i10 = this.f230n + i15) >= hVar.f235a1) {
                break;
            }
            e eVar = hVar.Z0[i10];
            int i16 = 1;
            if (this.f217a == 0) {
                if (eVar != null) {
                    int[] iArr = eVar.f196o0;
                    if (iArr[0] == 3 && eVar.f198q == 0) {
                        int i17 = iArr[1];
                        i11 = 1;
                        iO = i14;
                        i16 = i17;
                        iL = eVar.l();
                        hVar.Q(eVar, i11, iO, i16, iL);
                    }
                }
            } else if (eVar != null) {
                int[] iArr2 = eVar.f196o0;
                if (iArr2[1] == 3 && eVar.f199r == 0) {
                    i11 = iArr2[0];
                    iO = eVar.o();
                    iL = i14;
                    hVar.Q(eVar, i11, iO, i16, iL);
                }
            }
            i15++;
        }
        this.f228l = 0;
        this.f229m = 0;
        this.f218b = null;
        this.f219c = 0;
        int i18 = this.f231o;
        for (int i19 = 0; i19 < i18; i19++) {
            int i20 = this.f230n + i19;
            if (i20 >= hVar.f235a1) {
                return;
            }
            e eVar2 = hVar.Z0[i20];
            if (this.f217a == 0) {
                int iO2 = eVar2.o();
                int i21 = hVar.O0;
                if (eVar2.f178f0 == 8) {
                    i21 = 0;
                }
                this.f228l = iO2 + i21 + this.f228l;
                int iO3 = hVar.O(this.f233q, eVar2);
                if (this.f218b == null || this.f219c < iO3) {
                    this.f218b = eVar2;
                    this.f219c = iO3;
                    this.f229m = iO3;
                }
            } else {
                int iP = hVar.P(this.f233q, eVar2);
                int iO4 = hVar.O(this.f233q, eVar2);
                int i22 = hVar.P0;
                if (eVar2.f178f0 == 8) {
                    i22 = 0;
                }
                this.f229m = iO4 + i22 + this.f229m;
                if (this.f218b == null || this.f219c < iP) {
                    this.f218b = eVar2;
                    this.f219c = iP;
                    this.f228l = iP;
                }
            }
        }
    }

    public final void f(int i9, d dVar, d dVar2, d dVar3, d dVar4, int i10, int i11, int i12, int i13, int i14) {
        this.f217a = i9;
        this.f220d = dVar;
        this.f221e = dVar2;
        this.f222f = dVar3;
        this.f223g = dVar4;
        this.f224h = i10;
        this.f225i = i11;
        this.f226j = i12;
        this.f227k = i13;
        this.f233q = i14;
    }
}
