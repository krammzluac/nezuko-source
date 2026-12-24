package b2;

import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f2280a = new b();

    public static boolean a(a2.e eVar) {
        int[] iArr = eVar.f196o0;
        int i9 = iArr[0];
        int i10 = iArr[1];
        a2.e eVar2 = eVar.S;
        a2.f fVar = eVar2 != null ? (a2.f) eVar2 : null;
        if (fVar != null) {
            int i11 = fVar.f196o0[0];
        }
        if (fVar != null) {
            int i12 = fVar.f196o0[1];
        }
        boolean z = i9 == 1 || eVar.y() || i9 == 2 || (i9 == 3 && eVar.f198q == 0 && eVar.V == 0.0f && eVar.r(0)) || (i9 == 3 && eVar.f198q == 1 && eVar.s(0, eVar.o()));
        boolean z8 = i10 == 1 || eVar.z() || i10 == 2 || (i10 == 3 && eVar.f199r == 0 && eVar.V == 0.0f && eVar.r(1)) || (i9 == 3 && eVar.f199r == 1 && eVar.s(1, eVar.l()));
        if (eVar.V <= 0.0f || !(z || z8)) {
            return z && z8;
        }
        return true;
    }

    public static void b(int i9, a2.e eVar, n nVar, boolean z) {
        a2.d dVar;
        a2.d dVar2;
        a2.d dVar3;
        a2.d dVar4;
        a2.d dVar5;
        if (eVar.f189l) {
            return;
        }
        if (!(eVar instanceof a2.f) && eVar.x() && a(eVar)) {
            a2.f.R(eVar, nVar, new b());
        }
        a2.d dVarJ = eVar.j(2);
        a2.d dVarJ2 = eVar.j(4);
        int iD = dVarJ.d();
        int iD2 = dVarJ2.d();
        HashSet<a2.d> hashSet = dVarJ.f158a;
        char c9 = 0;
        if (hashSet != null && dVarJ.f160c) {
            for (a2.d dVar6 : hashSet) {
                a2.e eVar2 = dVar6.f161d;
                int i10 = i9 + 1;
                boolean zA = a(eVar2);
                if (eVar2.x() && zA) {
                    a2.f.R(eVar2, nVar, new b());
                }
                int i11 = eVar2.f196o0[c9];
                a2.d dVar7 = eVar2.H;
                a2.d dVar8 = eVar2.J;
                if (i11 != 3 || zA) {
                    if (!eVar2.x()) {
                        if (dVar6 == dVar7 && dVar8.f163f == null) {
                            int iE = dVar7.e() + iD;
                            eVar2.F(iE, eVar2.o() + iE);
                        } else if (dVar6 == dVar8 && dVar7.f163f == null) {
                            int iE2 = iD - dVar8.e();
                            eVar2.F(iE2 - eVar2.o(), iE2);
                        } else if (dVar6 == dVar7 && (dVar3 = dVar8.f163f) != null && dVar3.f160c && !eVar2.v()) {
                            c(i10, eVar2, nVar, z);
                        }
                        b(i10, eVar2, nVar, z);
                    }
                } else if (i11 == 3 && eVar2.f202u >= 0 && eVar2.f201t >= 0 && ((eVar2.f178f0 == 8 || (eVar2.f198q == 0 && eVar2.V == 0.0f)) && !eVar2.v() && !eVar2.E && (((dVar6 == dVar7 && (dVar5 = dVar8.f163f) != null && dVar5.f160c) || (dVar6 == dVar8 && (dVar4 = dVar7.f163f) != null && dVar4.f160c)) && !eVar2.v()))) {
                    d(i10, eVar, nVar, eVar2, z);
                }
                c9 = 0;
            }
        }
        if (eVar instanceof a2.i) {
            return;
        }
        HashSet<a2.d> hashSet2 = dVarJ2.f158a;
        if (hashSet2 != null && dVarJ2.f160c) {
            for (a2.d dVar9 : hashSet2) {
                a2.e eVar3 = dVar9.f161d;
                int i12 = i9 + 1;
                boolean zA2 = a(eVar3);
                if (eVar3.x() && zA2) {
                    a2.f.R(eVar3, nVar, new b());
                }
                a2.d dVar10 = eVar3.H;
                a2.d dVar11 = eVar3.J;
                boolean z8 = (dVar9 == dVar10 && (dVar2 = dVar11.f163f) != null && dVar2.f160c) || (dVar9 == dVar11 && (dVar = dVar10.f163f) != null && dVar.f160c);
                int i13 = eVar3.f196o0[0];
                if (i13 != 3 || zA2) {
                    if (!eVar3.x()) {
                        if (dVar9 == dVar10 && dVar11.f163f == null) {
                            int iE3 = dVar10.e() + iD2;
                            eVar3.F(iE3, eVar3.o() + iE3);
                        } else if (dVar9 == dVar11 && dVar10.f163f == null) {
                            int iE4 = iD2 - dVar11.e();
                            eVar3.F(iE4 - eVar3.o(), iE4);
                        } else if (z8 && !eVar3.v()) {
                            c(i12, eVar3, nVar, z);
                        }
                        b(i12, eVar3, nVar, z);
                    }
                } else if (i13 == 3 && eVar3.f202u >= 0 && eVar3.f201t >= 0) {
                    if (eVar3.f178f0 != 8) {
                        if (eVar3.f198q == 0) {
                            if (eVar3.V == 0.0f) {
                            }
                        }
                    }
                    if (!eVar3.v() && !eVar3.E && z8 && !eVar3.v()) {
                        d(i12, eVar, nVar, eVar3, z);
                    }
                }
            }
        }
        eVar.f189l = true;
    }

    public static void c(int i9, a2.e eVar, n nVar, boolean z) {
        float f9 = eVar.f172c0;
        a2.d dVar = eVar.H;
        int iD = dVar.f163f.d();
        a2.d dVar2 = eVar.J;
        int iD2 = dVar2.f163f.d();
        int iE = dVar.e() + iD;
        int iE2 = iD2 - dVar2.e();
        if (iD == iD2) {
            f9 = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iO = eVar.o();
        int i10 = (iD2 - iD) - iO;
        if (iD > iD2) {
            i10 = (iD - iD2) - iO;
        }
        int i11 = ((int) (i10 > 0 ? (f9 * i10) + 0.5f : f9 * i10)) + iD;
        int i12 = i11 + iO;
        if (iD > iD2) {
            i12 = i11 - iO;
        }
        eVar.F(i11, i12);
        b(i9 + 1, eVar, nVar, z);
    }

    public static void d(int i9, a2.e eVar, n nVar, a2.e eVar2, boolean z) {
        float f9 = eVar2.f172c0;
        a2.d dVar = eVar2.H;
        int iE = dVar.e() + dVar.f163f.d();
        a2.d dVar2 = eVar2.J;
        int iD = dVar2.f163f.d() - dVar2.e();
        if (iD >= iE) {
            int iO = eVar2.o();
            if (eVar2.f178f0 != 8) {
                int i10 = eVar2.f198q;
                if (i10 == 2) {
                    if (!(eVar instanceof a2.f)) {
                        eVar = eVar.S;
                    }
                    iO = (int) (eVar2.f172c0 * 0.5f * eVar.o());
                } else if (i10 == 0) {
                    iO = iD - iE;
                }
                iO = Math.max(eVar2.f201t, iO);
                int i11 = eVar2.f202u;
                if (i11 > 0) {
                    iO = Math.min(i11, iO);
                }
            }
            int i12 = iE + ((int) ((f9 * ((iD - iE) - iO)) + 0.5f));
            eVar2.F(i12, iO + i12);
            b(i9 + 1, eVar2, nVar, z);
        }
    }

    public static void e(int i9, a2.e eVar, n nVar) {
        float f9 = eVar.f174d0;
        a2.d dVar = eVar.I;
        int iD = dVar.f163f.d();
        a2.d dVar2 = eVar.K;
        int iD2 = dVar2.f163f.d();
        int iE = dVar.e() + iD;
        int iE2 = iD2 - dVar2.e();
        if (iD == iD2) {
            f9 = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iL = eVar.l();
        int i10 = (iD2 - iD) - iL;
        if (iD > iD2) {
            i10 = (iD - iD2) - iL;
        }
        int i11 = (int) (i10 > 0 ? (f9 * i10) + 0.5f : f9 * i10);
        int i12 = iD + i11;
        int i13 = i12 + iL;
        if (iD > iD2) {
            i12 = iD - i11;
            i13 = i12 - iL;
        }
        eVar.G(i12, i13);
        g(i9 + 1, eVar, nVar);
    }

    public static void f(int i9, a2.e eVar, n nVar, a2.e eVar2) {
        float f9 = eVar2.f174d0;
        a2.d dVar = eVar2.I;
        int iE = dVar.e() + dVar.f163f.d();
        a2.d dVar2 = eVar2.K;
        int iD = dVar2.f163f.d() - dVar2.e();
        if (iD >= iE) {
            int iL = eVar2.l();
            if (eVar2.f178f0 != 8) {
                int i10 = eVar2.f199r;
                if (i10 == 2) {
                    if (!(eVar instanceof a2.f)) {
                        eVar = eVar.S;
                    }
                    iL = (int) (f9 * 0.5f * eVar.l());
                } else if (i10 == 0) {
                    iL = iD - iE;
                }
                iL = Math.max(eVar2.f204w, iL);
                int i11 = eVar2.f205x;
                if (i11 > 0) {
                    iL = Math.min(i11, iL);
                }
            }
            int i12 = iE + ((int) ((f9 * ((iD - iE) - iL)) + 0.5f));
            eVar2.G(i12, iL + i12);
            g(i9 + 1, eVar2, nVar);
        }
    }

    public static void g(int i9, a2.e eVar, n nVar) {
        a2.d dVar;
        a2.d dVar2;
        a2.d dVar3;
        a2.d dVar4;
        a2.d dVar5;
        a2.d dVar6;
        if (eVar.f191m) {
            return;
        }
        if (!(eVar instanceof a2.f) && eVar.x() && a(eVar)) {
            a2.f.R(eVar, nVar, new b());
        }
        a2.d dVarJ = eVar.j(3);
        a2.d dVarJ2 = eVar.j(5);
        int iD = dVarJ.d();
        int iD2 = dVarJ2.d();
        HashSet<a2.d> hashSet = dVarJ.f158a;
        char c9 = 1;
        if (hashSet != null && dVarJ.f160c) {
            for (a2.d dVar7 : hashSet) {
                a2.e eVar2 = dVar7.f161d;
                int i10 = i9 + 1;
                boolean zA = a(eVar2);
                if (eVar2.x() && zA) {
                    a2.f.R(eVar2, nVar, new b());
                }
                int i11 = eVar2.f196o0[c9];
                a2.d dVar8 = eVar2.I;
                a2.d dVar9 = eVar2.K;
                if (i11 != 3 || zA) {
                    if (!eVar2.x()) {
                        if (dVar7 == dVar8 && dVar9.f163f == null) {
                            int iE = dVar8.e() + iD;
                            eVar2.G(iE, eVar2.l() + iE);
                        } else if (dVar7 == dVar9 && dVar9.f163f == null) {
                            int iE2 = iD - dVar9.e();
                            eVar2.G(iE2 - eVar2.l(), iE2);
                        } else if (dVar7 == dVar8 && (dVar4 = dVar9.f163f) != null && dVar4.f160c) {
                            e(i10, eVar2, nVar);
                        }
                        g(i10, eVar2, nVar);
                    }
                } else if (i11 == 3 && eVar2.f205x >= 0 && eVar2.f204w >= 0 && ((eVar2.f178f0 == 8 || (eVar2.f199r == 0 && eVar2.V == 0.0f)) && !eVar2.w() && !eVar2.E && (((dVar7 == dVar8 && (dVar6 = dVar9.f163f) != null && dVar6.f160c) || (dVar7 == dVar9 && (dVar5 = dVar8.f163f) != null && dVar5.f160c)) && !eVar2.w()))) {
                    f(i10, eVar, nVar, eVar2);
                }
                c9 = 1;
            }
        }
        if (eVar instanceof a2.i) {
            return;
        }
        HashSet<a2.d> hashSet2 = dVarJ2.f158a;
        if (hashSet2 != null && dVarJ2.f160c) {
            for (a2.d dVar10 : hashSet2) {
                a2.e eVar3 = dVar10.f161d;
                int i12 = i9 + 1;
                boolean zA2 = a(eVar3);
                if (eVar3.x() && zA2) {
                    a2.f.R(eVar3, nVar, new b());
                }
                a2.d dVar11 = eVar3.I;
                a2.d dVar12 = eVar3.K;
                boolean z = (dVar10 == dVar11 && (dVar3 = dVar12.f163f) != null && dVar3.f160c) || (dVar10 == dVar12 && (dVar2 = dVar11.f163f) != null && dVar2.f160c);
                int i13 = eVar3.f196o0[1];
                if (i13 != 3 || zA2) {
                    if (!eVar3.x()) {
                        if (dVar10 == dVar11 && dVar12.f163f == null) {
                            int iE3 = dVar11.e() + iD2;
                            eVar3.G(iE3, eVar3.l() + iE3);
                        } else if (dVar10 == dVar12 && dVar11.f163f == null) {
                            int iE4 = iD2 - dVar12.e();
                            eVar3.G(iE4 - eVar3.l(), iE4);
                        } else if (z && !eVar3.w()) {
                            e(i12, eVar3, nVar);
                        }
                        g(i12, eVar3, nVar);
                    }
                } else if (i13 == 3 && eVar3.f205x >= 0 && eVar3.f204w >= 0 && (eVar3.f178f0 == 8 || (eVar3.f199r == 0 && eVar3.V == 0.0f))) {
                    if (!eVar3.w() && !eVar3.E && z && !eVar3.w()) {
                        f(i12, eVar, nVar, eVar3);
                    }
                }
            }
        }
        a2.d dVarJ3 = eVar.j(6);
        if (dVarJ3.f158a != null && dVarJ3.f160c) {
            int iD3 = dVarJ3.d();
            for (a2.d dVar13 : dVarJ3.f158a) {
                a2.e eVar4 = dVar13.f161d;
                int i14 = i9 + 1;
                boolean zA3 = a(eVar4);
                if (eVar4.x() && zA3) {
                    a2.f.R(eVar4, nVar, new b());
                }
                if (eVar4.f196o0[1] != 3 || zA3) {
                    if (!eVar4.x() && dVar13 == (dVar = eVar4.L)) {
                        int iE5 = dVar13.e() + iD3;
                        if (eVar4.D) {
                            int i15 = iE5 - eVar4.Z;
                            int i16 = eVar4.U + i15;
                            eVar4.Y = i15;
                            eVar4.I.l(i15);
                            eVar4.K.l(i16);
                            dVar.l(iE5);
                            eVar4.f187k = true;
                        }
                        g(i14, eVar4, nVar);
                    }
                }
            }
        }
        eVar.f191m = true;
    }
}
