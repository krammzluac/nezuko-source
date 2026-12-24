package a2;

import b2.n;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class h extends k {
    public b2.b A0;
    public n B0;
    public int C0;
    public int D0;
    public int E0;
    public int F0;
    public int G0;
    public int H0;
    public float I0;
    public float J0;
    public float K0;
    public float L0;
    public float M0;
    public float N0;
    public int O0;
    public int P0;
    public int Q0;
    public int R0;
    public int S0;
    public int T0;
    public int U0;
    public ArrayList V0;
    public e[] W0;
    public e[] X0;
    public int[] Y0;
    public e[] Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public int f235a1;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f236r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f237s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f238t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f239u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f240v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f241w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f242x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f243y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f244z0;

    public final int O(int i9, e eVar) {
        if (eVar == null) {
            return 0;
        }
        int[] iArr = eVar.f196o0;
        if (iArr[1] == 3) {
            int i10 = eVar.f199r;
            if (i10 == 0) {
                return 0;
            }
            if (i10 == 2) {
                int i11 = (int) (eVar.f206y * i9);
                if (i11 != eVar.l()) {
                    eVar.f179g = true;
                    Q(eVar, iArr[0], eVar.o(), 1, i11);
                }
                return i11;
            }
            if (i10 == 1) {
                return eVar.l();
            }
            if (i10 == 3) {
                return (int) ((eVar.o() * eVar.V) + 0.5f);
            }
        }
        return eVar.l();
    }

    public final int P(int i9, e eVar) {
        if (eVar == null) {
            return 0;
        }
        int[] iArr = eVar.f196o0;
        if (iArr[0] == 3) {
            int i10 = eVar.f198q;
            if (i10 == 0) {
                return 0;
            }
            if (i10 == 2) {
                int i11 = (int) (eVar.f203v * i9);
                if (i11 != eVar.o()) {
                    eVar.f179g = true;
                    Q(eVar, 1, i11, iArr[1], eVar.l());
                }
                return i11;
            }
            if (i10 == 1) {
                return eVar.o();
            }
            if (i10 == 3) {
                return (int) ((eVar.l() * eVar.V) + 0.5f);
            }
        }
        return eVar.o();
    }

    public final void Q(e eVar, int i9, int i10, int i11, int i12) {
        n nVar;
        e eVar2;
        while (true) {
            nVar = this.B0;
            if (nVar != null || (eVar2 = this.S) == null) {
                break;
            } else {
                this.B0 = ((f) eVar2).f210t0;
            }
        }
        b2.b bVar = this.A0;
        bVar.f2247a = i9;
        bVar.f2248b = i11;
        bVar.f2249c = i10;
        bVar.f2250d = i12;
        nVar.b(eVar, bVar);
        eVar.K(this.A0.f2251e);
        eVar.H(this.A0.f2252f);
        b2.b bVar2 = this.A0;
        eVar.D = bVar2.f2254h;
        eVar.E(bVar2.f2253g);
    }

    @Override // a2.k, a2.j
    public final void a() {
        for (int i9 = 0; i9 < this.f252q0; i9++) {
            e eVar = this.f251p0[i9];
            if (eVar != null) {
                eVar.E = true;
            }
        }
    }

    @Override // a2.e
    public final void c(y1.d dVar, boolean z) {
        e eVar;
        float f9;
        int i9;
        super.c(dVar, z);
        e eVar2 = this.S;
        boolean z8 = eVar2 != null && ((f) eVar2).f211u0;
        int i10 = this.S0;
        ArrayList arrayList = this.V0;
        if (i10 != 0) {
            if (i10 == 1) {
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    ((g) arrayList.get(i11)).b(i11, z8, i11 == size + (-1));
                    i11++;
                }
            } else if (i10 == 2 && this.Y0 != null && this.X0 != null && this.W0 != null) {
                for (int i12 = 0; i12 < this.f235a1; i12++) {
                    this.Z0[i12].B();
                }
                int[] iArr = this.Y0;
                int i13 = iArr[0];
                int i14 = iArr[1];
                float f10 = this.I0;
                e eVar3 = null;
                int i15 = 0;
                while (i15 < i13) {
                    if (z8) {
                        i9 = (i13 - i15) - 1;
                        f9 = 1.0f - this.I0;
                    } else {
                        f9 = f10;
                        i9 = i15;
                    }
                    e eVar4 = this.X0[i9];
                    if (eVar4 != null && eVar4.f178f0 != 8) {
                        d dVar2 = eVar4.H;
                        if (i15 == 0) {
                            eVar4.g(dVar2, this.H, this.f240v0);
                            eVar4.f182h0 = this.C0;
                            eVar4.f172c0 = f9;
                        }
                        if (i15 == i13 - 1) {
                            eVar4.g(eVar4.J, this.J, this.f241w0);
                        }
                        if (i15 > 0 && eVar3 != null) {
                            int i16 = this.O0;
                            d dVar3 = eVar3.J;
                            eVar4.g(dVar2, dVar3, i16);
                            eVar3.g(dVar3, dVar2, 0);
                        }
                        eVar3 = eVar4;
                    }
                    i15++;
                    f10 = f9;
                }
                for (int i17 = 0; i17 < i14; i17++) {
                    e eVar5 = this.W0[i17];
                    if (eVar5 != null && eVar5.f178f0 != 8) {
                        d dVar4 = eVar5.I;
                        if (i17 == 0) {
                            eVar5.g(dVar4, this.I, this.f236r0);
                            eVar5.f184i0 = this.D0;
                            eVar5.f174d0 = this.J0;
                        }
                        if (i17 == i14 - 1) {
                            eVar5.g(eVar5.K, this.K, this.f237s0);
                        }
                        if (i17 > 0 && eVar3 != null) {
                            int i18 = this.P0;
                            d dVar5 = eVar3.K;
                            eVar5.g(dVar4, dVar5, i18);
                            eVar3.g(dVar5, dVar4, 0);
                        }
                        eVar3 = eVar5;
                    }
                }
                for (int i19 = 0; i19 < i13; i19++) {
                    for (int i20 = 0; i20 < i14; i20++) {
                        int i21 = (i20 * i13) + i19;
                        if (this.U0 == 1) {
                            i21 = (i19 * i14) + i20;
                        }
                        e[] eVarArr = this.Z0;
                        if (i21 < eVarArr.length && (eVar = eVarArr[i21]) != null && eVar.f178f0 != 8) {
                            e eVar6 = this.X0[i19];
                            e eVar7 = this.W0[i20];
                            if (eVar != eVar6) {
                                eVar.g(eVar.H, eVar6.H, 0);
                                eVar.g(eVar.J, eVar6.J, 0);
                            }
                            if (eVar != eVar7) {
                                eVar.g(eVar.I, eVar7.I, 0);
                                eVar.g(eVar.K, eVar7.K, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((g) arrayList.get(0)).b(0, z8, true);
        }
        this.f242x0 = false;
    }
}
