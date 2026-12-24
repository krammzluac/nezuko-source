package androidx.compose.material3;

import androidx.compose.ui.platform.f1;
import c0.u1;
import u.k0;
import w0.e1;
import w0.g1;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n0.o f804a;

    static {
        n0.l lVar = n0.l.f6638s;
        float f9 = b0.f.f2044a;
        f804a = k0.d(lVar, b0.f.f2044a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0099  */
    public static final void a(v0.a aVar, String str, n0.o oVar, long j5, c0.m mVar, int i9, int i10) {
        s0.s sVarF;
        n0.o oVarV0;
        v4.d.m(aVar, "painter");
        c0.d0 d0Var = (c0.d0) mVar;
        d0Var.V(-2142239481);
        int i11 = i10 & 4;
        n0.o oVar2 = n0.l.f6638s;
        n0.o oVar3 = i11 != 0 ? oVar2 : oVar;
        long j9 = (i10 & 8) != 0 ? ((s0.r) d0Var.k(f.f775a)).f8404a : j5;
        if (s0.r.c(j9, s0.r.f8402g)) {
            sVarF = null;
        } else {
            int i12 = s0.s.f8405b;
            sVarF = s5.e.f(j9, 5);
        }
        d0Var.U(69356817);
        int i13 = 0;
        if (str != null) {
            d0Var.U(1157296644);
            boolean zE = d0Var.e(str);
            Object objA = d0Var.A();
            if (zE || objA == c0.l.f2533s) {
                objA = new m(i13, str);
                d0Var.e0(objA);
            }
            d0Var.q(false);
            oVarV0 = q4.a.v0(oVar2, false, (i7.c) objA);
        } else {
            oVarV0 = oVar2;
        }
        d0Var.q(false);
        v4.d.m(oVar3, "<this>");
        if (r0.f.a(aVar.a(), r0.f.f7802c)) {
            oVar2 = f804a;
        } else {
            long jA = aVar.a();
            if (Float.isInfinite(r0.f.d(jA)) && Float.isInfinite(r0.f.b(jA))) {
                oVar2 = f804a;
            }
        }
        u.o.a(androidx.compose.ui.draw.a.d(oVar3.c(oVar2), aVar, sVarF).c(oVarV0), d0Var, 0);
        u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new l(aVar, str, oVar3, j9, i9, i10, 1);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0096  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:73:0x0103  */
    /* JADX WARN: Code duplicated, block: B:76:0x012b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:77:0x012d  */
    /* JADX WARN: Code duplicated, block: B:82:0x013c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0144  */
    /* JADX WARN: Code duplicated, block: B:88:0x015b  */
    /* JADX WARN: Code duplicated, block: B:93:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    public static final void b(w0.e eVar, String str, n0.o oVar, long j5, c0.m mVar, int i9, int i10) {
        int i11;
        int i12;
        n0.o oVar2;
        int i13;
        long j9;
        n0.o oVar3;
        float fR;
        float fR2;
        float f9;
        float f10;
        long j10;
        int i14;
        boolean zE;
        Object objA;
        s5.e eVar2;
        s0.s sVarF;
        Object objA2;
        n0.o oVar4;
        long j11;
        u1 u1VarS;
        v4.d.m(eVar, "imageVector");
        c0.d0 d0Var = (c0.d0) mVar;
        d0Var.V(-126890956);
        if ((i10 & 1) != 0) {
            i11 = i9 | 6;
        } else if ((i9 & 14) == 0) {
            i11 = (d0Var.e(eVar) ? 4 : 2) | i9;
        } else {
            i11 = i9;
        }
        if ((i10 & 2) == 0) {
            if ((i9 & 112) == 0) {
                i11 |= d0Var.e(str) ? 32 : 16;
            }
            i12 = i10 & 4;
            if (i12 != 0) {
                if ((i9 & 896) == 0) {
                    oVar2 = oVar;
                    if (d0Var.e(oVar2)) {
                        i13 = 256;
                    } else {
                        i13 = 128;
                    }
                    i11 |= i13;
                }
                if ((i9 & 7168) == 0) {
                    if ((i10 & 8) == 0) {
                        j9 = j5;
                        int i15 = d0Var.d(j9) ? 2048 : 1024;
                        i11 |= i15;
                    } else {
                        j9 = j5;
                    }
                    i11 |= i15;
                } else {
                    j9 = j5;
                }
                if ((i11 & 5851) == 1170 || !d0Var.x()) {
                    d0Var.R();
                    if ((i9 & 1) != 0 || d0Var.w()) {
                        if (i12 != 0) {
                            oVar3 = n0.l.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        if ((i10 & 8) != 0) {
                            j9 = ((s0.r) d0Var.k(f.f775a)).f8404a;
                            i11 &= -7169;
                        }
                    } else {
                        d0Var.P();
                        if ((i10 & 8) != 0) {
                            i11 &= -7169;
                        }
                        oVar3 = oVar2;
                    }
                    long j12 = j9;
                    d0Var.r();
                    d0Var.U(1413834416);
                    String str2 = eVar.f9464a;
                    j0.b bVarC = q4.a.C(d0Var, 1873274766, new g1(0, eVar));
                    d0Var.U(1068590786);
                    w1.b bVar = (w1.b) d0Var.k(f1.f973e);
                    fR = bVar.r(eVar.f9465b);
                    fR2 = bVar.r(eVar.f9466c);
                    f9 = eVar.f9467d;
                    if (Float.isNaN(f9)) {
                        f9 = fR;
                    }
                    f10 = eVar.f9468e;
                    if (Float.isNaN(f10)) {
                        f10 = fR2;
                    }
                    j10 = eVar.f9470g;
                    s0.r rVar = new s0.r(j10);
                    i14 = eVar.f9471h;
                    s0.k kVar = new s0.k(i14);
                    d0Var.U(511388516);
                    zE = d0Var.e(rVar) | d0Var.e(kVar);
                    objA = d0Var.A();
                    eVar2 = c0.l.f2533s;
                    if (zE || objA == eVar2) {
                        if (s0.r.c(j10, s0.r.f8402g)) {
                            sVarF = null;
                        } else {
                            int i16 = s0.s.f8405b;
                            sVarF = s5.e.f(j10, i14);
                        }
                        objA = sVarF;
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    s0.s sVar = (s0.s) objA;
                    d0Var.U(-492369756);
                    objA2 = d0Var.A();
                    if (objA2 == eVar2) {
                        objA2 = new e1();
                        d0Var.e0(objA2);
                    }
                    d0Var.q(false);
                    e1 e1Var = (e1) objA2;
                    e1Var.f9474d.a(new r0.f(s7.z.i(fR, fR2)));
                    e1Var.f9475e.a(Boolean.valueOf(eVar.f9472i));
                    e1Var.f9476f.f9581f.a(sVar);
                    e1Var.c(str2, f9, f10, bVarC, d0Var, 35840);
                    d0Var.q(false);
                    d0Var.q(false);
                    a(e1Var, str, oVar3, j12, d0Var, (i11 & 112) | 8 | (i11 & 896) | (i11 & 7168), 0);
                    oVar4 = oVar3;
                    j11 = j12;
                } else {
                    d0Var.P();
                    oVar4 = oVar2;
                    j11 = j9;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new l(eVar, str, oVar4, j11, i9, i10, 0);
            }
            i11 |= 384;
            oVar2 = oVar;
            if ((i9 & 7168) == 0) {
                if ((i10 & 8) == 0) {
                    j9 = j5;
                    if (d0Var.d(j9)) {
                    }
                    i11 |= i15;
                } else {
                    j9 = j5;
                }
                i11 |= i15;
            } else {
                j9 = j5;
            }
            if ((i11 & 5851) == 1170) {
                d0Var.R();
                if ((i9 & 1) != 0) {
                    if (i12 != 0) {
                        oVar3 = n0.l.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if ((i10 & 8) != 0) {
                        j9 = ((s0.r) d0Var.k(f.f775a)).f8404a;
                        i11 &= -7169;
                    }
                } else {
                    if (i12 != 0) {
                        oVar3 = n0.l.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if ((i10 & 8) != 0) {
                        j9 = ((s0.r) d0Var.k(f.f775a)).f8404a;
                        i11 &= -7169;
                    }
                }
                long j13 = j9;
                d0Var.r();
                d0Var.U(1413834416);
                String str3 = eVar.f9464a;
                j0.b bVarC2 = q4.a.C(d0Var, 1873274766, new g1(0, eVar));
                d0Var.U(1068590786);
                w1.b bVar2 = (w1.b) d0Var.k(f1.f973e);
                fR = bVar2.r(eVar.f9465b);
                fR2 = bVar2.r(eVar.f9466c);
                f9 = eVar.f9467d;
                if (Float.isNaN(f9)) {
                    f9 = fR;
                }
                f10 = eVar.f9468e;
                if (Float.isNaN(f10)) {
                    f10 = fR2;
                }
                j10 = eVar.f9470g;
                s0.r rVar2 = new s0.r(j10);
                i14 = eVar.f9471h;
                s0.k kVar2 = new s0.k(i14);
                d0Var.U(511388516);
                zE = d0Var.e(rVar2) | d0Var.e(kVar2);
                objA = d0Var.A();
                eVar2 = c0.l.f2533s;
                if (zE) {
                    if (s0.r.c(j10, s0.r.f8402g)) {
                        int i17 = s0.s.f8405b;
                        sVarF = s5.e.f(j10, i14);
                    } else {
                        sVarF = null;
                    }
                    objA = sVarF;
                    d0Var.e0(objA);
                } else {
                    if (s0.r.c(j10, s0.r.f8402g)) {
                        int i18 = s0.s.f8405b;
                        sVarF = s5.e.f(j10, i14);
                    } else {
                        sVarF = null;
                    }
                    objA = sVarF;
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                s0.s sVar2 = (s0.s) objA;
                d0Var.U(-492369756);
                objA2 = d0Var.A();
                if (objA2 == eVar2) {
                    objA2 = new e1();
                    d0Var.e0(objA2);
                }
                d0Var.q(false);
                e1 e1Var2 = (e1) objA2;
                e1Var2.f9474d.a(new r0.f(s7.z.i(fR, fR2)));
                e1Var2.f9475e.a(Boolean.valueOf(eVar.f9472i));
                e1Var2.f9476f.f9581f.a(sVar2);
                e1Var2.c(str3, f9, f10, bVarC2, d0Var, 35840);
                d0Var.q(false);
                d0Var.q(false);
                a(e1Var2, str, oVar3, j13, d0Var, (i11 & 112) | 8 | (i11 & 896) | (i11 & 7168), 0);
                oVar4 = oVar3;
                j11 = j13;
            } else {
                d0Var.R();
                if ((i9 & 1) != 0) {
                    if (i12 != 0) {
                        oVar3 = n0.l.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if ((i10 & 8) != 0) {
                        j9 = ((s0.r) d0Var.k(f.f775a)).f8404a;
                        i11 &= -7169;
                    }
                } else {
                    if (i12 != 0) {
                        oVar3 = n0.l.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if ((i10 & 8) != 0) {
                        j9 = ((s0.r) d0Var.k(f.f775a)).f8404a;
                        i11 &= -7169;
                    }
                }
                long j14 = j9;
                d0Var.r();
                d0Var.U(1413834416);
                String str4 = eVar.f9464a;
                j0.b bVarC3 = q4.a.C(d0Var, 1873274766, new g1(0, eVar));
                d0Var.U(1068590786);
                w1.b bVar3 = (w1.b) d0Var.k(f1.f973e);
                fR = bVar3.r(eVar.f9465b);
                fR2 = bVar3.r(eVar.f9466c);
                f9 = eVar.f9467d;
                if (Float.isNaN(f9)) {
                    f9 = fR;
                }
                f10 = eVar.f9468e;
                if (Float.isNaN(f10)) {
                    f10 = fR2;
                }
                j10 = eVar.f9470g;
                s0.r rVar3 = new s0.r(j10);
                i14 = eVar.f9471h;
                s0.k kVar3 = new s0.k(i14);
                d0Var.U(511388516);
                zE = d0Var.e(rVar3) | d0Var.e(kVar3);
                objA = d0Var.A();
                eVar2 = c0.l.f2533s;
                if (zE) {
                    if (s0.r.c(j10, s0.r.f8402g)) {
                        int i19 = s0.s.f8405b;
                        sVarF = s5.e.f(j10, i14);
                    } else {
                        sVarF = null;
                    }
                    objA = sVarF;
                    d0Var.e0(objA);
                } else {
                    if (s0.r.c(j10, s0.r.f8402g)) {
                        int i110 = s0.s.f8405b;
                        sVarF = s5.e.f(j10, i14);
                    } else {
                        sVarF = null;
                    }
                    objA = sVarF;
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                s0.s sVar3 = (s0.s) objA;
                d0Var.U(-492369756);
                objA2 = d0Var.A();
                if (objA2 == eVar2) {
                    objA2 = new e1();
                    d0Var.e0(objA2);
                }
                d0Var.q(false);
                e1 e1Var3 = (e1) objA2;
                e1Var3.f9474d.a(new r0.f(s7.z.i(fR, fR2)));
                e1Var3.f9475e.a(Boolean.valueOf(eVar.f9472i));
                e1Var3.f9476f.f9581f.a(sVar3);
                e1Var3.c(str4, f9, f10, bVarC3, d0Var, 35840);
                d0Var.q(false);
                d0Var.q(false);
                a(e1Var3, str, oVar3, j14, d0Var, (i11 & 112) | 8 | (i11 & 896) | (i11 & 7168), 0);
                oVar4 = oVar3;
                j11 = j14;
            }
            u1VarS = d0Var.s();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new l(eVar, str, oVar4, j11, i9, i10, 0);
        }
        i11 |= 48;
        i12 = i10 & 4;
        if (i12 != 0) {
            if ((i9 & 896) == 0) {
                oVar2 = oVar;
                if (d0Var.e(oVar2)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i11 |= i13;
            }
            if ((i9 & 7168) == 0) {
                if ((i10 & 8) == 0) {
                    j9 = j5;
                    if (d0Var.d(j9)) {
                    }
                    i11 |= i15;
                } else {
                    j9 = j5;
                }
                i11 |= i15;
            } else {
                j9 = j5;
            }
            if ((i11 & 5851) == 1170) {
                d0Var.R();
                if ((i9 & 1) != 0) {
                    if (i12 != 0) {
                        oVar3 = n0.l.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if ((i10 & 8) != 0) {
                        j9 = ((s0.r) d0Var.k(f.f775a)).f8404a;
                        i11 &= -7169;
                    }
                } else {
                    if (i12 != 0) {
                        oVar3 = n0.l.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if ((i10 & 8) != 0) {
                        j9 = ((s0.r) d0Var.k(f.f775a)).f8404a;
                        i11 &= -7169;
                    }
                }
                long j15 = j9;
                d0Var.r();
                d0Var.U(1413834416);
                String str5 = eVar.f9464a;
                j0.b bVarC4 = q4.a.C(d0Var, 1873274766, new g1(0, eVar));
                d0Var.U(1068590786);
                w1.b bVar4 = (w1.b) d0Var.k(f1.f973e);
                fR = bVar4.r(eVar.f9465b);
                fR2 = bVar4.r(eVar.f9466c);
                f9 = eVar.f9467d;
                if (Float.isNaN(f9)) {
                    f9 = fR;
                }
                f10 = eVar.f9468e;
                if (Float.isNaN(f10)) {
                    f10 = fR2;
                }
                j10 = eVar.f9470g;
                s0.r rVar4 = new s0.r(j10);
                i14 = eVar.f9471h;
                s0.k kVar4 = new s0.k(i14);
                d0Var.U(511388516);
                zE = d0Var.e(rVar4) | d0Var.e(kVar4);
                objA = d0Var.A();
                eVar2 = c0.l.f2533s;
                if (zE) {
                    if (s0.r.c(j10, s0.r.f8402g)) {
                        int i111 = s0.s.f8405b;
                        sVarF = s5.e.f(j10, i14);
                    } else {
                        sVarF = null;
                    }
                    objA = sVarF;
                    d0Var.e0(objA);
                } else {
                    if (s0.r.c(j10, s0.r.f8402g)) {
                        int i112 = s0.s.f8405b;
                        sVarF = s5.e.f(j10, i14);
                    } else {
                        sVarF = null;
                    }
                    objA = sVarF;
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                s0.s sVar4 = (s0.s) objA;
                d0Var.U(-492369756);
                objA2 = d0Var.A();
                if (objA2 == eVar2) {
                    objA2 = new e1();
                    d0Var.e0(objA2);
                }
                d0Var.q(false);
                e1 e1Var4 = (e1) objA2;
                e1Var4.f9474d.a(new r0.f(s7.z.i(fR, fR2)));
                e1Var4.f9475e.a(Boolean.valueOf(eVar.f9472i));
                e1Var4.f9476f.f9581f.a(sVar4);
                e1Var4.c(str5, f9, f10, bVarC4, d0Var, 35840);
                d0Var.q(false);
                d0Var.q(false);
                a(e1Var4, str, oVar3, j15, d0Var, (i11 & 112) | 8 | (i11 & 896) | (i11 & 7168), 0);
                oVar4 = oVar3;
                j11 = j15;
            } else {
                d0Var.R();
                if ((i9 & 1) != 0) {
                    if (i12 != 0) {
                        oVar3 = n0.l.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if ((i10 & 8) != 0) {
                        j9 = ((s0.r) d0Var.k(f.f775a)).f8404a;
                        i11 &= -7169;
                    }
                } else {
                    if (i12 != 0) {
                        oVar3 = n0.l.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if ((i10 & 8) != 0) {
                        j9 = ((s0.r) d0Var.k(f.f775a)).f8404a;
                        i11 &= -7169;
                    }
                }
                long j16 = j9;
                d0Var.r();
                d0Var.U(1413834416);
                String str6 = eVar.f9464a;
                j0.b bVarC5 = q4.a.C(d0Var, 1873274766, new g1(0, eVar));
                d0Var.U(1068590786);
                w1.b bVar5 = (w1.b) d0Var.k(f1.f973e);
                fR = bVar5.r(eVar.f9465b);
                fR2 = bVar5.r(eVar.f9466c);
                f9 = eVar.f9467d;
                if (Float.isNaN(f9)) {
                    f9 = fR;
                }
                f10 = eVar.f9468e;
                if (Float.isNaN(f10)) {
                    f10 = fR2;
                }
                j10 = eVar.f9470g;
                s0.r rVar5 = new s0.r(j10);
                i14 = eVar.f9471h;
                s0.k kVar5 = new s0.k(i14);
                d0Var.U(511388516);
                zE = d0Var.e(rVar5) | d0Var.e(kVar5);
                objA = d0Var.A();
                eVar2 = c0.l.f2533s;
                if (zE) {
                    if (s0.r.c(j10, s0.r.f8402g)) {
                        int i113 = s0.s.f8405b;
                        sVarF = s5.e.f(j10, i14);
                    } else {
                        sVarF = null;
                    }
                    objA = sVarF;
                    d0Var.e0(objA);
                } else {
                    if (s0.r.c(j10, s0.r.f8402g)) {
                        int i114 = s0.s.f8405b;
                        sVarF = s5.e.f(j10, i14);
                    } else {
                        sVarF = null;
                    }
                    objA = sVarF;
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                s0.s sVar5 = (s0.s) objA;
                d0Var.U(-492369756);
                objA2 = d0Var.A();
                if (objA2 == eVar2) {
                    objA2 = new e1();
                    d0Var.e0(objA2);
                }
                d0Var.q(false);
                e1 e1Var5 = (e1) objA2;
                e1Var5.f9474d.a(new r0.f(s7.z.i(fR, fR2)));
                e1Var5.f9475e.a(Boolean.valueOf(eVar.f9472i));
                e1Var5.f9476f.f9581f.a(sVar5);
                e1Var5.c(str6, f9, f10, bVarC5, d0Var, 35840);
                d0Var.q(false);
                d0Var.q(false);
                a(e1Var5, str, oVar3, j16, d0Var, (i11 & 112) | 8 | (i11 & 896) | (i11 & 7168), 0);
                oVar4 = oVar3;
                j11 = j16;
            }
            u1VarS = d0Var.s();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new l(eVar, str, oVar4, j11, i9, i10, 0);
        }
        i11 |= 384;
        oVar2 = oVar;
        if ((i9 & 7168) == 0) {
            if ((i10 & 8) == 0) {
                j9 = j5;
                if (d0Var.d(j9)) {
                }
                i11 |= i15;
            } else {
                j9 = j5;
            }
            i11 |= i15;
        } else {
            j9 = j5;
        }
        if ((i11 & 5851) == 1170) {
            d0Var.R();
            if ((i9 & 1) != 0) {
                if (i12 != 0) {
                    oVar3 = n0.l.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                if ((i10 & 8) != 0) {
                    j9 = ((s0.r) d0Var.k(f.f775a)).f8404a;
                    i11 &= -7169;
                }
            } else {
                if (i12 != 0) {
                    oVar3 = n0.l.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                if ((i10 & 8) != 0) {
                    j9 = ((s0.r) d0Var.k(f.f775a)).f8404a;
                    i11 &= -7169;
                }
            }
            long j17 = j9;
            d0Var.r();
            d0Var.U(1413834416);
            String str7 = eVar.f9464a;
            j0.b bVarC6 = q4.a.C(d0Var, 1873274766, new g1(0, eVar));
            d0Var.U(1068590786);
            w1.b bVar6 = (w1.b) d0Var.k(f1.f973e);
            fR = bVar6.r(eVar.f9465b);
            fR2 = bVar6.r(eVar.f9466c);
            f9 = eVar.f9467d;
            if (Float.isNaN(f9)) {
                f9 = fR;
            }
            f10 = eVar.f9468e;
            if (Float.isNaN(f10)) {
                f10 = fR2;
            }
            j10 = eVar.f9470g;
            s0.r rVar6 = new s0.r(j10);
            i14 = eVar.f9471h;
            s0.k kVar6 = new s0.k(i14);
            d0Var.U(511388516);
            zE = d0Var.e(rVar6) | d0Var.e(kVar6);
            objA = d0Var.A();
            eVar2 = c0.l.f2533s;
            if (zE) {
                if (s0.r.c(j10, s0.r.f8402g)) {
                    int i115 = s0.s.f8405b;
                    sVarF = s5.e.f(j10, i14);
                } else {
                    sVarF = null;
                }
                objA = sVarF;
                d0Var.e0(objA);
            } else {
                if (s0.r.c(j10, s0.r.f8402g)) {
                    int i116 = s0.s.f8405b;
                    sVarF = s5.e.f(j10, i14);
                } else {
                    sVarF = null;
                }
                objA = sVarF;
                d0Var.e0(objA);
            }
            d0Var.q(false);
            s0.s sVar6 = (s0.s) objA;
            d0Var.U(-492369756);
            objA2 = d0Var.A();
            if (objA2 == eVar2) {
                objA2 = new e1();
                d0Var.e0(objA2);
            }
            d0Var.q(false);
            e1 e1Var6 = (e1) objA2;
            e1Var6.f9474d.a(new r0.f(s7.z.i(fR, fR2)));
            e1Var6.f9475e.a(Boolean.valueOf(eVar.f9472i));
            e1Var6.f9476f.f9581f.a(sVar6);
            e1Var6.c(str7, f9, f10, bVarC6, d0Var, 35840);
            d0Var.q(false);
            d0Var.q(false);
            a(e1Var6, str, oVar3, j17, d0Var, (i11 & 112) | 8 | (i11 & 896) | (i11 & 7168), 0);
            oVar4 = oVar3;
            j11 = j17;
        } else {
            d0Var.R();
            if ((i9 & 1) != 0) {
                if (i12 != 0) {
                    oVar3 = n0.l.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                if ((i10 & 8) != 0) {
                    j9 = ((s0.r) d0Var.k(f.f775a)).f8404a;
                    i11 &= -7169;
                }
            } else {
                if (i12 != 0) {
                    oVar3 = n0.l.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                if ((i10 & 8) != 0) {
                    j9 = ((s0.r) d0Var.k(f.f775a)).f8404a;
                    i11 &= -7169;
                }
            }
            long j18 = j9;
            d0Var.r();
            d0Var.U(1413834416);
            String str8 = eVar.f9464a;
            j0.b bVarC7 = q4.a.C(d0Var, 1873274766, new g1(0, eVar));
            d0Var.U(1068590786);
            w1.b bVar7 = (w1.b) d0Var.k(f1.f973e);
            fR = bVar7.r(eVar.f9465b);
            fR2 = bVar7.r(eVar.f9466c);
            f9 = eVar.f9467d;
            if (Float.isNaN(f9)) {
                f9 = fR;
            }
            f10 = eVar.f9468e;
            if (Float.isNaN(f10)) {
                f10 = fR2;
            }
            j10 = eVar.f9470g;
            s0.r rVar7 = new s0.r(j10);
            i14 = eVar.f9471h;
            s0.k kVar7 = new s0.k(i14);
            d0Var.U(511388516);
            zE = d0Var.e(rVar7) | d0Var.e(kVar7);
            objA = d0Var.A();
            eVar2 = c0.l.f2533s;
            if (zE) {
                if (s0.r.c(j10, s0.r.f8402g)) {
                    int i117 = s0.s.f8405b;
                    sVarF = s5.e.f(j10, i14);
                } else {
                    sVarF = null;
                }
                objA = sVarF;
                d0Var.e0(objA);
            } else {
                if (s0.r.c(j10, s0.r.f8402g)) {
                    int i118 = s0.s.f8405b;
                    sVarF = s5.e.f(j10, i14);
                } else {
                    sVarF = null;
                }
                objA = sVarF;
                d0Var.e0(objA);
            }
            d0Var.q(false);
            s0.s sVar7 = (s0.s) objA;
            d0Var.U(-492369756);
            objA2 = d0Var.A();
            if (objA2 == eVar2) {
                objA2 = new e1();
                d0Var.e0(objA2);
            }
            d0Var.q(false);
            e1 e1Var7 = (e1) objA2;
            e1Var7.f9474d.a(new r0.f(s7.z.i(fR, fR2)));
            e1Var7.f9475e.a(Boolean.valueOf(eVar.f9472i));
            e1Var7.f9476f.f9581f.a(sVar7);
            e1Var7.c(str8, f9, f10, bVarC7, d0Var, 35840);
            d0Var.q(false);
            d0Var.q(false);
            a(e1Var7, str, oVar3, j18, d0Var, (i11 & 112) | 8 | (i11 & 896) | (i11 & 7168), 0);
            oVar4 = oVar3;
            j11 = j18;
        }
        u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new l(eVar, str, oVar4, j11, i9, i10, 0);
    }
}
