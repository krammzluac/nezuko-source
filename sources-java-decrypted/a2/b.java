package a2;

/* JADX INFO: loaded from: classes.dex */
public final class b extends k {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f137r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f138s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f139t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f140u0;

    public final boolean O() {
        int i9;
        d dVarJ;
        d dVarJ2;
        d dVarJ3;
        int i10;
        int i11;
        int i12 = 0;
        boolean z = true;
        while (true) {
            i9 = this.f252q0;
            if (i12 >= i9) {
                break;
            }
            e eVar = this.f251p0[i12];
            if ((this.f138s0 || eVar.d()) && ((((i10 = this.f137r0) == 0 || i10 == 1) && !eVar.y()) || (((i11 = this.f137r0) == 2 || i11 == 3) && !eVar.z()))) {
                z = false;
            }
            i12++;
        }
        if (!z || i9 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z8 = false;
        for (int i13 = 0; i13 < this.f252q0; i13++) {
            e eVar2 = this.f251p0[i13];
            if (this.f138s0 || eVar2.d()) {
                if (!z8) {
                    int i14 = this.f137r0;
                    if (i14 == 0) {
                        dVarJ3 = eVar2.j(2);
                    } else if (i14 == 1) {
                        dVarJ3 = eVar2.j(4);
                    } else if (i14 == 2) {
                        dVarJ3 = eVar2.j(3);
                    } else {
                        if (i14 == 3) {
                            dVarJ3 = eVar2.j(5);
                        }
                        z8 = true;
                    }
                    iMax = dVarJ3.d();
                    z8 = true;
                }
                int i15 = this.f137r0;
                if (i15 == 0) {
                    dVarJ2 = eVar2.j(2);
                } else {
                    if (i15 == 1) {
                        dVarJ = eVar2.j(4);
                    } else if (i15 == 2) {
                        dVarJ2 = eVar2.j(3);
                    } else if (i15 == 3) {
                        dVarJ = eVar2.j(5);
                    }
                    iMax = Math.max(iMax, dVarJ.d());
                }
                iMax = Math.min(iMax, dVarJ2.d());
            }
        }
        int i16 = iMax + this.f139t0;
        int i17 = this.f137r0;
        if (i17 == 0 || i17 == 1) {
            F(i16, i16);
        } else {
            G(i16, i16);
        }
        this.f140u0 = true;
        return true;
    }

    public final int P() {
        int i9 = this.f137r0;
        if (i9 == 0 || i9 == 1) {
            return 0;
        }
        return (i9 == 2 || i9 == 3) ? 1 : -1;
    }

    @Override // a2.e
    public final void c(y1.d dVar, boolean z) {
        boolean z8;
        y1.g gVar;
        d dVar2;
        int i9;
        int i10;
        y1.g gVar2;
        int i11;
        d[] dVarArr = this.P;
        d dVar3 = this.H;
        dVarArr[0] = dVar3;
        d dVar4 = this.I;
        int i12 = 2;
        dVarArr[2] = dVar4;
        d dVar5 = this.J;
        dVarArr[1] = dVar5;
        d dVar6 = this.K;
        dVarArr[3] = dVar6;
        for (d dVar7 : dVarArr) {
            dVar7.f166i = dVar.k(dVar7);
        }
        int i13 = this.f137r0;
        if (i13 < 0 || i13 >= 4) {
            return;
        }
        d dVar8 = dVarArr[i13];
        if (!this.f140u0) {
            O();
        }
        if (this.f140u0) {
            this.f140u0 = false;
            int i14 = this.f137r0;
            if (i14 == 0 || i14 == 1) {
                dVar.d(dVar3.f166i, this.X);
                gVar2 = dVar5.f166i;
                i11 = this.X;
            } else {
                if (i14 != 2 && i14 != 3) {
                    return;
                }
                dVar.d(dVar4.f166i, this.Y);
                gVar2 = dVar6.f166i;
                i11 = this.Y;
            }
            dVar.d(gVar2, i11);
            return;
        }
        int i15 = 0;
        while (true) {
            if (i15 >= this.f252q0) {
                z8 = false;
                break;
            }
            e eVar = this.f251p0[i15];
            if ((this.f138s0 || eVar.d()) && ((((i10 = this.f137r0) == 0 || i10 == 1) && eVar.f196o0[0] == 3 && eVar.H.f163f != null && eVar.J.f163f != null) || ((i10 == 2 || i10 == 3) && eVar.f196o0[1] == 3 && eVar.I.f163f != null && eVar.K.f163f != null))) {
                z8 = true;
                break;
            }
            i15++;
        }
        boolean z9 = dVar3.g() || dVar5.g();
        boolean z10 = dVar4.g() || dVar6.g();
        int i16 = (z8 || !(((i9 = this.f137r0) == 0 && z9) || ((i9 == 2 && z10) || ((i9 == 1 && z9) || (i9 == 3 && z10))))) ? 4 : 5;
        int i17 = 0;
        while (i17 < this.f252q0) {
            e eVar2 = this.f251p0[i17];
            if (this.f138s0 || eVar2.d()) {
                y1.g gVarK = dVar.k(eVar2.P[this.f137r0]);
                int i18 = this.f137r0;
                d dVar9 = eVar2.P[i18];
                dVar9.f166i = gVarK;
                d dVar10 = dVar9.f163f;
                int i19 = (dVar10 == null || dVar10.f161d != this) ? 0 : dVar9.f164g;
                if (i18 == 0 || i18 == i12) {
                    y1.g gVar3 = dVar8.f166i;
                    int i20 = this.f139t0 - i19;
                    y1.c cVarL = dVar.l();
                    y1.g gVarM = dVar.m();
                    gVarM.f10738v = 0;
                    cVarL.c(gVar3, gVarK, gVarM, i20);
                    dVar.c(cVarL);
                } else {
                    y1.g gVar4 = dVar8.f166i;
                    int i21 = this.f139t0 + i19;
                    y1.c cVarL2 = dVar.l();
                    y1.g gVarM2 = dVar.m();
                    gVarM2.f10738v = 0;
                    cVarL2.b(gVar4, gVarK, gVarM2, i21);
                    dVar.c(cVarL2);
                }
                dVar.e(dVar8.f166i, gVarK, this.f139t0 + i19, i16);
            }
            i17++;
            i12 = 2;
        }
        int i22 = this.f137r0;
        if (i22 == 0) {
            dVar.e(dVar5.f166i, dVar3.f166i, 0, 8);
            dVar.e(dVar3.f166i, this.S.J.f166i, 0, 4);
            gVar = dVar3.f166i;
            dVar2 = this.S.H;
        } else if (i22 == 1) {
            dVar.e(dVar3.f166i, dVar5.f166i, 0, 8);
            dVar.e(dVar3.f166i, this.S.H.f166i, 0, 4);
            gVar = dVar3.f166i;
            dVar2 = this.S.J;
        } else if (i22 == 2) {
            dVar.e(dVar6.f166i, dVar4.f166i, 0, 8);
            dVar.e(dVar4.f166i, this.S.K.f166i, 0, 4);
            gVar = dVar4.f166i;
            dVar2 = this.S.I;
        } else {
            if (i22 != 3) {
                return;
            }
            dVar.e(dVar4.f166i, dVar6.f166i, 0, 8);
            dVar.e(dVar4.f166i, this.S.I.f166i, 0, 4);
            gVar = dVar4.f166i;
            dVar2 = this.S.K;
        }
        dVar.e(gVar, dVar2.f166i, 0, 0);
    }

    @Override // a2.e
    public final boolean d() {
        return true;
    }

    @Override // a2.e
    public final String toString() {
        String strQ = a.q(new StringBuilder("[Barrier] "), this.f180g0, " {");
        for (int i9 = 0; i9 < this.f252q0; i9++) {
            e eVar = this.f251p0[i9];
            if (i9 > 0) {
                strQ = a.n(strQ, ", ");
            }
            StringBuilder sbR = a.r(strQ);
            sbR.append(eVar.f180g0);
            strQ = sbR.toString();
        }
        return a.n(strQ, "}");
    }

    @Override // a2.e
    public final boolean y() {
        return this.f140u0;
    }

    @Override // a2.e
    public final boolean z() {
        return this.f140u0;
    }
}
