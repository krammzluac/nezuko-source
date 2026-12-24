package s7;

import androidx.compose.ui.platform.h2;
import c0.t2;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.logging.Logger;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public abstract class z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.emoji2.text.r f8679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.emoji2.text.r f8680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.emoji2.text.r f8681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.emoji2.text.r f8682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.emoji2.text.r f8683f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final androidx.emoji2.text.r f8684g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final androidx.emoji2.text.r f8685h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.emoji2.text.r f8678a = new androidx.emoji2.text.r(1, "RESUME_TOKEN");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final k0 f8686i = new k0(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final k0 f8687j = new k0(true);

    static {
        int i9 = 1;
        f8679b = new androidx.emoji2.text.r(i9, "REMOVED_TASK");
        f8680c = new androidx.emoji2.text.r(i9, "CLOSED_EMPTY");
        int i10 = 1;
        f8681d = new androidx.emoji2.text.r(i10, "COMPLETING_ALREADY");
        f8682e = new androidx.emoji2.text.r(i10, "COMPLETING_WAITING_CHILDREN");
        f8683f = new androidx.emoji2.text.r(i10, "COMPLETING_RETRY");
        f8684g = new androidx.emoji2.text.r(i10, "TOO_LATE_TO_CANCEL");
        f8685h = new androidx.emoji2.text.r(i10, "SEALED");
    }

    public static final e0 A(c7.j jVar) {
        c7.h hVarF = jVar.f(c7.f.f2742s);
        e0 e0Var = hVarF instanceof e0 ? (e0) hVarF : null;
        return e0Var == null ? b0.f8601a : e0Var;
    }

    public static final String B(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final x0 C(c7.j jVar) {
        x0 x0Var = (x0) jVar.f(v.f8670t);
        if (x0Var != null) {
            return x0Var;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + jVar).toString());
    }

    public static final void D(c7.j jVar, Throwable th) {
        try {
            w wVar = (w) jVar.f(v.f8669s);
            if (wVar != null) {
                wVar.e(jVar, th);
            } else {
                E(jVar, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                i8.d.b(runtimeException, th);
                th = runtimeException;
            }
            E(jVar, th);
        }
    }

    public static final void E(c7.j jVar, Throwable th) {
        Throwable runtimeException;
        Iterator it = x7.f.f10647a.iterator();
        while (it.hasNext()) {
            try {
                ((w) it.next()).e(jVar, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    i8.d.b(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            i8.d.b(th, new x7.g(jVar));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static final boolean F(c7.j jVar) {
        x0 x0Var = (x0) jVar.f(v.f8670t);
        if (x0Var != null) {
            return x0Var.b();
        }
        return true;
    }

    public static final n0.o G(n0.o oVar, float f9) {
        v4.d.m(oVar, "$this$padding");
        return oVar.c(new u.e0(f9, f9, f9, f9));
    }

    public static final n0.o H(n0.o oVar, float f9, float f10) {
        v4.d.m(oVar, "$this$padding");
        return oVar.c(new u.e0(f9, f10, f9, f10));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    /* JADX WARN: Code duplicated, block: B:21:? A[RETURN, SYNTHETIC] */
    public static final int I(m8.r rVar, int i9) {
        int i10;
        v4.d.m(rVar, "$this$segment");
        int i11 = i9 + 1;
        int length = rVar.f6596w.length;
        int[] iArr = rVar.f6597x;
        v4.d.m(iArr, "$this$binarySearch");
        int i12 = length - 1;
        int i13 = 0;
        while (i13 <= i12) {
            i10 = (i13 + i12) >>> 1;
            int i14 = iArr[i10];
            if (i14 < i11) {
                i13 = i10 + 1;
            } else {
                if (i14 <= i11) {
                    if (i10 >= 0) {
                        return i10;
                    }
                    return ~i10;
                }
                i12 = i10 - 1;
            }
        }
        i10 = (-i13) - 1;
        if (i10 >= 0) {
            return i10;
        }
        return ~i10;
    }

    public static final long J(float f9, long j5) {
        return c(Math.max(0.0f, r0.a.b(j5) - f9), Math.max(0.0f, r0.a.c(j5) - f9));
    }

    public static final Object K(x7.u uVar, x7.u uVar2, i7.e eVar) throws Throwable {
        Object pVar;
        Object objT;
        try {
            j7.v.e(2, eVar);
            pVar = eVar.invoke(uVar2, uVar);
        } catch (Throwable th) {
            pVar = new p(th, false);
        }
        d7.a aVar = d7.a.f4017s;
        if (pVar == aVar || (objT = uVar.T(pVar)) == f8682e) {
            return aVar;
        }
        if (objT instanceof p) {
            throw ((p) objT).f8648a;
        }
        return M(objT);
    }

    public static final String L(c7.e eVar) {
        Object objI;
        if (eVar instanceof x7.h) {
            return eVar.toString();
        }
        try {
            objI = eVar + '@' + B(eVar);
        } catch (Throwable th) {
            objI = c6.i(th);
        }
        if (y6.g.a(objI) != null) {
            objI = eVar.getClass().getName() + '@' + B(eVar);
        }
        return (String) objI;
    }

    public static final Object M(Object obj) {
        u0 u0Var;
        v0 v0Var = obj instanceof v0 ? (v0) obj : null;
        return (v0Var == null || (u0Var = v0Var.f8671a) == null) ? obj : u0Var;
    }

    public static final o.m N(o.l lVar) {
        if (lVar != null) {
            return new o.m(0, lVar);
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(v4.d.A("receiver$0"));
        v4.d.i0(v4.d.class.getName(), illegalArgumentException);
        throw illegalArgumentException;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0125  */
    /* JADX WARN: Code duplicated, block: B:102:0x0129  */
    /* JADX WARN: Code duplicated, block: B:103:0x012c  */
    /* JADX WARN: Code duplicated, block: B:105:0x012f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0132  */
    /* JADX WARN: Code duplicated, block: B:109:0x0135  */
    /* JADX WARN: Code duplicated, block: B:110:0x0139  */
    /* JADX WARN: Code duplicated, block: B:112:0x013d  */
    /* JADX WARN: Code duplicated, block: B:113:0x013f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0175  */
    /* JADX WARN: Code duplicated, block: B:118:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:121:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:123:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:137:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:141:0x021a  */
    /* JADX WARN: Code duplicated, block: B:144:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:146:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:147:0x02be  */
    /* JADX WARN: Code duplicated, block: B:152:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:154:0x0304  */
    /* JADX WARN: Code duplicated, block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:80:0x00db  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:90:0x0101  */
    /* JADX WARN: Code duplicated, block: B:94:0x0118  */
    /* JADX WARN: Code duplicated, block: B:96:0x011c  */
    /* JADX WARN: Code duplicated, block: B:97:0x011e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0122  */
    public static final void a(String str, n0.o oVar, k1.z zVar, i7.c cVar, int i9, boolean z, int i10, int i11, c0.m mVar, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        i7.c cVar2;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        boolean z8;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        n0.l lVar;
        n0.o oVar2;
        k1.z zVar2;
        i7.c cVar3;
        int i28;
        int i29;
        w1.b bVar;
        p1.d dVar;
        Object objA;
        x.i iVar;
        x.l lVar2;
        w1.b bVar2;
        w1.i iVar2;
        h2 h2Var;
        n0.o oVarR;
        g1.k kVar;
        n0.o oVar3;
        int i30;
        k1.z zVar3;
        i7.c cVar4;
        int i31;
        int i32;
        boolean z9;
        x.j jVar;
        c0.u1 u1VarS;
        v4.d.m(str, "text");
        c0.d0 d0Var = (c0.d0) mVar;
        d0Var.V(1542716361);
        if ((i13 & 1) != 0) {
            i14 = i12 | 6;
        } else if ((i12 & 14) == 0) {
            i14 = (d0Var.e(str) ? 4 : 2) | i12;
        } else {
            i14 = i12;
        }
        int i33 = i13 & 2;
        if (i33 == 0) {
            if ((i12 & 112) == 0) {
                i14 |= d0Var.e(oVar) ? 32 : 16;
            }
            i15 = i13 & 4;
            if (i15 != 0) {
                if ((i12 & 896) == 0) {
                    if (d0Var.e(zVar)) {
                        i16 = 256;
                    } else {
                        i16 = 128;
                    }
                    i14 |= i16;
                }
                i17 = i13 & 8;
                if (i17 != 0) {
                    if ((i12 & 7168) == 0) {
                        cVar2 = cVar;
                        if (d0Var.g(cVar2)) {
                            i18 = 2048;
                        } else {
                            i18 = 1024;
                        }
                        i14 |= i18;
                    }
                    i19 = i13 & 16;
                    if (i19 != 0) {
                        if ((57344 & i12) == 0) {
                            i20 = i9;
                            if (d0Var.c(i20)) {
                                i21 = 16384;
                            } else {
                                i21 = 8192;
                            }
                            i14 |= i21;
                        }
                        i22 = i13 & 32;
                        if (i22 != 0) {
                            if ((458752 & i12) == 0) {
                                z8 = z;
                                if (d0Var.f(z8)) {
                                    i23 = 131072;
                                } else {
                                    i23 = 65536;
                                }
                                i14 |= i23;
                            }
                            i24 = i13 & 64;
                            if (i24 != 0) {
                                i14 |= 1572864;
                            } else if ((i12 & 3670016) == 0) {
                                if (d0Var.c(i10)) {
                                    i25 = 1048576;
                                } else {
                                    i25 = 524288;
                                }
                                i14 |= i25;
                            }
                            i26 = i13 & 128;
                            if (i26 != 0) {
                                i14 |= 12582912;
                            } else if ((i12 & 29360128) == 0) {
                                if (d0Var.c(i11)) {
                                    i27 = 8388608;
                                } else {
                                    i27 = 4194304;
                                }
                                i14 |= i27;
                            }
                            if ((i14 & 23967451) == 4793490 || !d0Var.x()) {
                                lVar = n0.l.f6638s;
                                if (i33 != 0) {
                                    oVar2 = lVar;
                                } else {
                                    oVar2 = oVar;
                                }
                                if (i15 != 0) {
                                    zVar2 = k1.z.f5892d;
                                } else {
                                    zVar2 = zVar;
                                }
                                if (i17 != 0) {
                                    cVar3 = x.a.f10500s;
                                } else {
                                    cVar3 = cVar2;
                                }
                                if (i19 != 0) {
                                    i20 = 1;
                                }
                                if (i22 != 0) {
                                    z8 = true;
                                }
                                if (i24 != 0) {
                                    i28 = Integer.MAX_VALUE;
                                } else {
                                    i28 = i10;
                                }
                                if (i26 != 0) {
                                    i29 = 1;
                                } else {
                                    i29 = i11;
                                }
                                q4.a.J0(i29, i28);
                                a2.a.v(d0Var.k(y.b.f10689a));
                                t2 t2Var = androidx.compose.ui.platform.f1.f973e;
                                bVar = (w1.b) d0Var.k(t2Var);
                                dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                                d0Var.U(959238681);
                                d0Var.q(false);
                                d0Var.U(-492369756);
                                objA = d0Var.A();
                                if (objA == c0.l.f2533s) {
                                    objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                                    d0Var.e0(objA);
                                }
                                d0Var.q(false);
                                iVar = (x.i) objA;
                                lVar2 = iVar.f10521a;
                                if (!d0Var.L) {
                                    jVar = lVar2.f10539b;
                                    v4.d.m(jVar, "current");
                                    v4.d.m(zVar2, "style");
                                    v4.d.m(bVar, "density");
                                    v4.d.m(dVar, "fontFamilyResolver");
                                    if (v4.d.c(jVar.f10526a.f5765s, str) || !v4.d.c(jVar.f10527b, zVar2) || jVar.f10530e != z8 || !s4.h.y(jVar.f10531f, i20) || jVar.f10528c != i28 || jVar.f10529d != i29 || !v4.d.c(jVar.f10532g, bVar) || jVar.f10533h != dVar) {
                                        jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                                    }
                                    if (lVar2.f10539b != jVar) {
                                        lVar2.f10542e.a(y6.l.f10897a);
                                        lVar2.f10539b = jVar;
                                        iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                                    }
                                }
                                lVar2.getClass();
                                v4.d.m(cVar3, "<set-?>");
                                lVar2.f10538a = cVar3;
                                iVar.f10525e = lVar;
                                d0Var.U(959240076);
                                d0Var.q(false);
                                x.j jVar2 = lVar2.f10539b;
                                k1.z zVar4 = jVar2.f10527b;
                                n0.o oVar4 = iVar.f10523c;
                                v4.d.m(oVar4, "<this>");
                                v4.d.m(zVar4, "textStyle");
                                n0.o oVarC = oVar2.c(j7.h.m(oVar4, androidx.compose.ui.platform.t.M, new x.f(jVar2.f10529d, Integer.MAX_VALUE, zVar4)).c(iVar.f10524d).c(iVar.f10525e));
                                d0Var.U(544976794);
                                bVar2 = (w1.b) d0Var.k(t2Var);
                                iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                                h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                                oVarR = j7.h.r(d0Var, oVarC);
                                g1.m.f4551k.getClass();
                                kVar = g1.l.f4535b;
                                d0Var.U(1405779621);
                                if (!(d0Var.f2429a instanceof c0.e)) {
                                    c0.e0.w();
                                    throw null;
                                }
                                d0Var.W();
                                if (d0Var.L) {
                                    d0Var.l(new x.c(kVar));
                                } else {
                                    d0Var.g0();
                                }
                                c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                                c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                                c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                                c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                                c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                                d0Var.q(true);
                                d0Var.q(false);
                                d0Var.q(false);
                                oVar3 = oVar2;
                                i30 = i29;
                                zVar3 = zVar2;
                                cVar4 = cVar3;
                                i31 = i28;
                                i32 = i20;
                                z9 = z8;
                            } else {
                                d0Var.P();
                                oVar3 = oVar;
                                zVar3 = zVar;
                                i31 = i10;
                                cVar4 = cVar2;
                                i32 = i20;
                                z9 = z8;
                                i30 = i11;
                            }
                            u1VarS = d0Var.s();
                            if (u1VarS == null) {
                                return;
                            }
                            u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
                        }
                        i14 |= 196608;
                        z8 = z;
                        i24 = i13 & 64;
                        if (i24 != 0) {
                            i14 |= 1572864;
                        } else if ((i12 & 3670016) == 0) {
                            if (d0Var.c(i10)) {
                                i25 = 1048576;
                            } else {
                                i25 = 524288;
                            }
                            i14 |= i25;
                        }
                        i26 = i13 & 128;
                        if (i26 != 0) {
                            i14 |= 12582912;
                        } else if ((i12 & 29360128) == 0) {
                            if (d0Var.c(i11)) {
                                i27 = 8388608;
                            } else {
                                i27 = 4194304;
                            }
                            i14 |= i27;
                        }
                        if ((i14 & 23967451) == 4793490) {
                            lVar = n0.l.f6638s;
                            if (i33 != 0) {
                                oVar2 = lVar;
                            } else {
                                oVar2 = oVar;
                            }
                            if (i15 != 0) {
                                zVar2 = k1.z.f5892d;
                            } else {
                                zVar2 = zVar;
                            }
                            if (i17 != 0) {
                                cVar3 = x.a.f10500s;
                            } else {
                                cVar3 = cVar2;
                            }
                            if (i19 != 0) {
                                i20 = 1;
                            }
                            if (i22 != 0) {
                                z8 = true;
                            }
                            if (i24 != 0) {
                                i28 = Integer.MAX_VALUE;
                            } else {
                                i28 = i10;
                            }
                            if (i26 != 0) {
                                i29 = 1;
                            } else {
                                i29 = i11;
                            }
                            q4.a.J0(i29, i28);
                            a2.a.v(d0Var.k(y.b.f10689a));
                            t2 t2Var2 = androidx.compose.ui.platform.f1.f973e;
                            bVar = (w1.b) d0Var.k(t2Var2);
                            dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                            d0Var.U(959238681);
                            d0Var.q(false);
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == c0.l.f2533s) {
                                objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            iVar = (x.i) objA;
                            lVar2 = iVar.f10521a;
                            if (!d0Var.L) {
                                jVar = lVar2.f10539b;
                                v4.d.m(jVar, "current");
                                v4.d.m(zVar2, "style");
                                v4.d.m(bVar, "density");
                                v4.d.m(dVar, "fontFamilyResolver");
                                if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                    jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                                } else {
                                    jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                                }
                                if (lVar2.f10539b != jVar) {
                                    lVar2.f10542e.a(y6.l.f10897a);
                                    lVar2.f10539b = jVar;
                                    iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                                }
                            }
                            lVar2.getClass();
                            v4.d.m(cVar3, "<set-?>");
                            lVar2.f10538a = cVar3;
                            iVar.f10525e = lVar;
                            d0Var.U(959240076);
                            d0Var.q(false);
                            x.j jVar3 = lVar2.f10539b;
                            k1.z zVar5 = jVar3.f10527b;
                            n0.o oVar5 = iVar.f10523c;
                            v4.d.m(oVar5, "<this>");
                            v4.d.m(zVar5, "textStyle");
                            n0.o oVarC2 = oVar2.c(j7.h.m(oVar5, androidx.compose.ui.platform.t.M, new x.f(jVar3.f10529d, Integer.MAX_VALUE, zVar5)).c(iVar.f10524d).c(iVar.f10525e));
                            d0Var.U(544976794);
                            bVar2 = (w1.b) d0Var.k(t2Var2);
                            iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                            h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                            oVarR = j7.h.r(d0Var, oVarC2);
                            g1.m.f4551k.getClass();
                            kVar = g1.l.f4535b;
                            d0Var.U(1405779621);
                            if (!(d0Var.f2429a instanceof c0.e)) {
                                c0.e0.w();
                                throw null;
                            }
                            d0Var.W();
                            if (d0Var.L) {
                                d0Var.l(new x.c(kVar));
                            } else {
                                d0Var.g0();
                            }
                            c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                            c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                            c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                            c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                            c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                            d0Var.q(true);
                            d0Var.q(false);
                            d0Var.q(false);
                            oVar3 = oVar2;
                            i30 = i29;
                            zVar3 = zVar2;
                            cVar4 = cVar3;
                            i31 = i28;
                            i32 = i20;
                            z9 = z8;
                        } else {
                            lVar = n0.l.f6638s;
                            if (i33 != 0) {
                                oVar2 = lVar;
                            } else {
                                oVar2 = oVar;
                            }
                            if (i15 != 0) {
                                zVar2 = k1.z.f5892d;
                            } else {
                                zVar2 = zVar;
                            }
                            if (i17 != 0) {
                                cVar3 = x.a.f10500s;
                            } else {
                                cVar3 = cVar2;
                            }
                            if (i19 != 0) {
                                i20 = 1;
                            }
                            if (i22 != 0) {
                                z8 = true;
                            }
                            if (i24 != 0) {
                                i28 = Integer.MAX_VALUE;
                            } else {
                                i28 = i10;
                            }
                            if (i26 != 0) {
                                i29 = 1;
                            } else {
                                i29 = i11;
                            }
                            q4.a.J0(i29, i28);
                            a2.a.v(d0Var.k(y.b.f10689a));
                            t2 t2Var3 = androidx.compose.ui.platform.f1.f973e;
                            bVar = (w1.b) d0Var.k(t2Var3);
                            dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                            d0Var.U(959238681);
                            d0Var.q(false);
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == c0.l.f2533s) {
                                objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            iVar = (x.i) objA;
                            lVar2 = iVar.f10521a;
                            if (!d0Var.L) {
                                jVar = lVar2.f10539b;
                                v4.d.m(jVar, "current");
                                v4.d.m(zVar2, "style");
                                v4.d.m(bVar, "density");
                                v4.d.m(dVar, "fontFamilyResolver");
                                if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                    jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                                } else {
                                    jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                                }
                                if (lVar2.f10539b != jVar) {
                                    lVar2.f10542e.a(y6.l.f10897a);
                                    lVar2.f10539b = jVar;
                                    iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                                }
                            }
                            lVar2.getClass();
                            v4.d.m(cVar3, "<set-?>");
                            lVar2.f10538a = cVar3;
                            iVar.f10525e = lVar;
                            d0Var.U(959240076);
                            d0Var.q(false);
                            x.j jVar4 = lVar2.f10539b;
                            k1.z zVar6 = jVar4.f10527b;
                            n0.o oVar6 = iVar.f10523c;
                            v4.d.m(oVar6, "<this>");
                            v4.d.m(zVar6, "textStyle");
                            n0.o oVarC3 = oVar2.c(j7.h.m(oVar6, androidx.compose.ui.platform.t.M, new x.f(jVar4.f10529d, Integer.MAX_VALUE, zVar6)).c(iVar.f10524d).c(iVar.f10525e));
                            d0Var.U(544976794);
                            bVar2 = (w1.b) d0Var.k(t2Var3);
                            iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                            h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                            oVarR = j7.h.r(d0Var, oVarC3);
                            g1.m.f4551k.getClass();
                            kVar = g1.l.f4535b;
                            d0Var.U(1405779621);
                            if (!(d0Var.f2429a instanceof c0.e)) {
                                c0.e0.w();
                                throw null;
                            }
                            d0Var.W();
                            if (d0Var.L) {
                                d0Var.l(new x.c(kVar));
                            } else {
                                d0Var.g0();
                            }
                            c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                            c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                            c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                            c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                            c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                            d0Var.q(true);
                            d0Var.q(false);
                            d0Var.q(false);
                            oVar3 = oVar2;
                            i30 = i29;
                            zVar3 = zVar2;
                            cVar4 = cVar3;
                            i31 = i28;
                            i32 = i20;
                            z9 = z8;
                        }
                        u1VarS = d0Var.s();
                        if (u1VarS == null) {
                            return;
                        }
                        u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
                    }
                    i14 |= 24576;
                    i20 = i9;
                    i22 = i13 & 32;
                    if (i22 != 0) {
                        if ((458752 & i12) == 0) {
                            z8 = z;
                            if (d0Var.f(z8)) {
                                i23 = 131072;
                            } else {
                                i23 = 65536;
                            }
                            i14 |= i23;
                        }
                        i24 = i13 & 64;
                        if (i24 != 0) {
                            i14 |= 1572864;
                        } else if ((i12 & 3670016) == 0) {
                            if (d0Var.c(i10)) {
                                i25 = 1048576;
                            } else {
                                i25 = 524288;
                            }
                            i14 |= i25;
                        }
                        i26 = i13 & 128;
                        if (i26 != 0) {
                            i14 |= 12582912;
                        } else if ((i12 & 29360128) == 0) {
                            if (d0Var.c(i11)) {
                                i27 = 8388608;
                            } else {
                                i27 = 4194304;
                            }
                            i14 |= i27;
                        }
                        if ((i14 & 23967451) == 4793490) {
                            lVar = n0.l.f6638s;
                            if (i33 != 0) {
                                oVar2 = lVar;
                            } else {
                                oVar2 = oVar;
                            }
                            if (i15 != 0) {
                                zVar2 = k1.z.f5892d;
                            } else {
                                zVar2 = zVar;
                            }
                            if (i17 != 0) {
                                cVar3 = x.a.f10500s;
                            } else {
                                cVar3 = cVar2;
                            }
                            if (i19 != 0) {
                                i20 = 1;
                            }
                            if (i22 != 0) {
                                z8 = true;
                            }
                            if (i24 != 0) {
                                i28 = Integer.MAX_VALUE;
                            } else {
                                i28 = i10;
                            }
                            if (i26 != 0) {
                                i29 = 1;
                            } else {
                                i29 = i11;
                            }
                            q4.a.J0(i29, i28);
                            a2.a.v(d0Var.k(y.b.f10689a));
                            t2 t2Var4 = androidx.compose.ui.platform.f1.f973e;
                            bVar = (w1.b) d0Var.k(t2Var4);
                            dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                            d0Var.U(959238681);
                            d0Var.q(false);
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == c0.l.f2533s) {
                                objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            iVar = (x.i) objA;
                            lVar2 = iVar.f10521a;
                            if (!d0Var.L) {
                                jVar = lVar2.f10539b;
                                v4.d.m(jVar, "current");
                                v4.d.m(zVar2, "style");
                                v4.d.m(bVar, "density");
                                v4.d.m(dVar, "fontFamilyResolver");
                                if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                    jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                                } else {
                                    jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                                }
                                if (lVar2.f10539b != jVar) {
                                    lVar2.f10542e.a(y6.l.f10897a);
                                    lVar2.f10539b = jVar;
                                    iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                                }
                            }
                            lVar2.getClass();
                            v4.d.m(cVar3, "<set-?>");
                            lVar2.f10538a = cVar3;
                            iVar.f10525e = lVar;
                            d0Var.U(959240076);
                            d0Var.q(false);
                            x.j jVar5 = lVar2.f10539b;
                            k1.z zVar7 = jVar5.f10527b;
                            n0.o oVar7 = iVar.f10523c;
                            v4.d.m(oVar7, "<this>");
                            v4.d.m(zVar7, "textStyle");
                            n0.o oVarC4 = oVar2.c(j7.h.m(oVar7, androidx.compose.ui.platform.t.M, new x.f(jVar5.f10529d, Integer.MAX_VALUE, zVar7)).c(iVar.f10524d).c(iVar.f10525e));
                            d0Var.U(544976794);
                            bVar2 = (w1.b) d0Var.k(t2Var4);
                            iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                            h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                            oVarR = j7.h.r(d0Var, oVarC4);
                            g1.m.f4551k.getClass();
                            kVar = g1.l.f4535b;
                            d0Var.U(1405779621);
                            if (!(d0Var.f2429a instanceof c0.e)) {
                                c0.e0.w();
                                throw null;
                            }
                            d0Var.W();
                            if (d0Var.L) {
                                d0Var.l(new x.c(kVar));
                            } else {
                                d0Var.g0();
                            }
                            c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                            c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                            c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                            c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                            c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                            d0Var.q(true);
                            d0Var.q(false);
                            d0Var.q(false);
                            oVar3 = oVar2;
                            i30 = i29;
                            zVar3 = zVar2;
                            cVar4 = cVar3;
                            i31 = i28;
                            i32 = i20;
                            z9 = z8;
                        } else {
                            lVar = n0.l.f6638s;
                            if (i33 != 0) {
                                oVar2 = lVar;
                            } else {
                                oVar2 = oVar;
                            }
                            if (i15 != 0) {
                                zVar2 = k1.z.f5892d;
                            } else {
                                zVar2 = zVar;
                            }
                            if (i17 != 0) {
                                cVar3 = x.a.f10500s;
                            } else {
                                cVar3 = cVar2;
                            }
                            if (i19 != 0) {
                                i20 = 1;
                            }
                            if (i22 != 0) {
                                z8 = true;
                            }
                            if (i24 != 0) {
                                i28 = Integer.MAX_VALUE;
                            } else {
                                i28 = i10;
                            }
                            if (i26 != 0) {
                                i29 = 1;
                            } else {
                                i29 = i11;
                            }
                            q4.a.J0(i29, i28);
                            a2.a.v(d0Var.k(y.b.f10689a));
                            t2 t2Var5 = androidx.compose.ui.platform.f1.f973e;
                            bVar = (w1.b) d0Var.k(t2Var5);
                            dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                            d0Var.U(959238681);
                            d0Var.q(false);
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == c0.l.f2533s) {
                                objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            iVar = (x.i) objA;
                            lVar2 = iVar.f10521a;
                            if (!d0Var.L) {
                                jVar = lVar2.f10539b;
                                v4.d.m(jVar, "current");
                                v4.d.m(zVar2, "style");
                                v4.d.m(bVar, "density");
                                v4.d.m(dVar, "fontFamilyResolver");
                                if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                    jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                                } else {
                                    jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                                }
                                if (lVar2.f10539b != jVar) {
                                    lVar2.f10542e.a(y6.l.f10897a);
                                    lVar2.f10539b = jVar;
                                    iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                                }
                            }
                            lVar2.getClass();
                            v4.d.m(cVar3, "<set-?>");
                            lVar2.f10538a = cVar3;
                            iVar.f10525e = lVar;
                            d0Var.U(959240076);
                            d0Var.q(false);
                            x.j jVar6 = lVar2.f10539b;
                            k1.z zVar8 = jVar6.f10527b;
                            n0.o oVar8 = iVar.f10523c;
                            v4.d.m(oVar8, "<this>");
                            v4.d.m(zVar8, "textStyle");
                            n0.o oVarC5 = oVar2.c(j7.h.m(oVar8, androidx.compose.ui.platform.t.M, new x.f(jVar6.f10529d, Integer.MAX_VALUE, zVar8)).c(iVar.f10524d).c(iVar.f10525e));
                            d0Var.U(544976794);
                            bVar2 = (w1.b) d0Var.k(t2Var5);
                            iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                            h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                            oVarR = j7.h.r(d0Var, oVarC5);
                            g1.m.f4551k.getClass();
                            kVar = g1.l.f4535b;
                            d0Var.U(1405779621);
                            if (!(d0Var.f2429a instanceof c0.e)) {
                                c0.e0.w();
                                throw null;
                            }
                            d0Var.W();
                            if (d0Var.L) {
                                d0Var.l(new x.c(kVar));
                            } else {
                                d0Var.g0();
                            }
                            c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                            c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                            c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                            c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                            c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                            d0Var.q(true);
                            d0Var.q(false);
                            d0Var.q(false);
                            oVar3 = oVar2;
                            i30 = i29;
                            zVar3 = zVar2;
                            cVar4 = cVar3;
                            i31 = i28;
                            i32 = i20;
                            z9 = z8;
                        }
                        u1VarS = d0Var.s();
                        if (u1VarS == null) {
                            return;
                        }
                        u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
                    }
                    i14 |= 196608;
                    z8 = z;
                    i24 = i13 & 64;
                    if (i24 != 0) {
                        i14 |= 1572864;
                    } else if ((i12 & 3670016) == 0) {
                        if (d0Var.c(i10)) {
                            i25 = 1048576;
                        } else {
                            i25 = 524288;
                        }
                        i14 |= i25;
                    }
                    i26 = i13 & 128;
                    if (i26 != 0) {
                        i14 |= 12582912;
                    } else if ((i12 & 29360128) == 0) {
                        if (d0Var.c(i11)) {
                            i27 = 8388608;
                        } else {
                            i27 = 4194304;
                        }
                        i14 |= i27;
                    }
                    if ((i14 & 23967451) == 4793490) {
                        lVar = n0.l.f6638s;
                        if (i33 != 0) {
                            oVar2 = lVar;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i15 != 0) {
                            zVar2 = k1.z.f5892d;
                        } else {
                            zVar2 = zVar;
                        }
                        if (i17 != 0) {
                            cVar3 = x.a.f10500s;
                        } else {
                            cVar3 = cVar2;
                        }
                        if (i19 != 0) {
                            i20 = 1;
                        }
                        if (i22 != 0) {
                            z8 = true;
                        }
                        if (i24 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i10;
                        }
                        if (i26 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i11;
                        }
                        q4.a.J0(i29, i28);
                        a2.a.v(d0Var.k(y.b.f10689a));
                        t2 t2Var6 = androidx.compose.ui.platform.f1.f973e;
                        bVar = (w1.b) d0Var.k(t2Var6);
                        dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                        d0Var.U(959238681);
                        d0Var.q(false);
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == c0.l.f2533s) {
                            objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        iVar = (x.i) objA;
                        lVar2 = iVar.f10521a;
                        if (!d0Var.L) {
                            jVar = lVar2.f10539b;
                            v4.d.m(jVar, "current");
                            v4.d.m(zVar2, "style");
                            v4.d.m(bVar, "density");
                            v4.d.m(dVar, "fontFamilyResolver");
                            if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            } else {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            }
                            if (lVar2.f10539b != jVar) {
                                lVar2.f10542e.a(y6.l.f10897a);
                                lVar2.f10539b = jVar;
                                iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                            }
                        }
                        lVar2.getClass();
                        v4.d.m(cVar3, "<set-?>");
                        lVar2.f10538a = cVar3;
                        iVar.f10525e = lVar;
                        d0Var.U(959240076);
                        d0Var.q(false);
                        x.j jVar7 = lVar2.f10539b;
                        k1.z zVar9 = jVar7.f10527b;
                        n0.o oVar9 = iVar.f10523c;
                        v4.d.m(oVar9, "<this>");
                        v4.d.m(zVar9, "textStyle");
                        n0.o oVarC6 = oVar2.c(j7.h.m(oVar9, androidx.compose.ui.platform.t.M, new x.f(jVar7.f10529d, Integer.MAX_VALUE, zVar9)).c(iVar.f10524d).c(iVar.f10525e));
                        d0Var.U(544976794);
                        bVar2 = (w1.b) d0Var.k(t2Var6);
                        iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                        h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                        oVarR = j7.h.r(d0Var, oVarC6);
                        g1.m.f4551k.getClass();
                        kVar = g1.l.f4535b;
                        d0Var.U(1405779621);
                        if (!(d0Var.f2429a instanceof c0.e)) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(new x.c(kVar));
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                        c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                        c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                        c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                        c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                        d0Var.q(true);
                        d0Var.q(false);
                        d0Var.q(false);
                        oVar3 = oVar2;
                        i30 = i29;
                        zVar3 = zVar2;
                        cVar4 = cVar3;
                        i31 = i28;
                        i32 = i20;
                        z9 = z8;
                    } else {
                        lVar = n0.l.f6638s;
                        if (i33 != 0) {
                            oVar2 = lVar;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i15 != 0) {
                            zVar2 = k1.z.f5892d;
                        } else {
                            zVar2 = zVar;
                        }
                        if (i17 != 0) {
                            cVar3 = x.a.f10500s;
                        } else {
                            cVar3 = cVar2;
                        }
                        if (i19 != 0) {
                            i20 = 1;
                        }
                        if (i22 != 0) {
                            z8 = true;
                        }
                        if (i24 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i10;
                        }
                        if (i26 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i11;
                        }
                        q4.a.J0(i29, i28);
                        a2.a.v(d0Var.k(y.b.f10689a));
                        t2 t2Var7 = androidx.compose.ui.platform.f1.f973e;
                        bVar = (w1.b) d0Var.k(t2Var7);
                        dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                        d0Var.U(959238681);
                        d0Var.q(false);
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == c0.l.f2533s) {
                            objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        iVar = (x.i) objA;
                        lVar2 = iVar.f10521a;
                        if (!d0Var.L) {
                            jVar = lVar2.f10539b;
                            v4.d.m(jVar, "current");
                            v4.d.m(zVar2, "style");
                            v4.d.m(bVar, "density");
                            v4.d.m(dVar, "fontFamilyResolver");
                            if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            } else {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            }
                            if (lVar2.f10539b != jVar) {
                                lVar2.f10542e.a(y6.l.f10897a);
                                lVar2.f10539b = jVar;
                                iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                            }
                        }
                        lVar2.getClass();
                        v4.d.m(cVar3, "<set-?>");
                        lVar2.f10538a = cVar3;
                        iVar.f10525e = lVar;
                        d0Var.U(959240076);
                        d0Var.q(false);
                        x.j jVar8 = lVar2.f10539b;
                        k1.z zVar10 = jVar8.f10527b;
                        n0.o oVar10 = iVar.f10523c;
                        v4.d.m(oVar10, "<this>");
                        v4.d.m(zVar10, "textStyle");
                        n0.o oVarC7 = oVar2.c(j7.h.m(oVar10, androidx.compose.ui.platform.t.M, new x.f(jVar8.f10529d, Integer.MAX_VALUE, zVar10)).c(iVar.f10524d).c(iVar.f10525e));
                        d0Var.U(544976794);
                        bVar2 = (w1.b) d0Var.k(t2Var7);
                        iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                        h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                        oVarR = j7.h.r(d0Var, oVarC7);
                        g1.m.f4551k.getClass();
                        kVar = g1.l.f4535b;
                        d0Var.U(1405779621);
                        if (!(d0Var.f2429a instanceof c0.e)) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(new x.c(kVar));
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                        c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                        c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                        c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                        c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                        d0Var.q(true);
                        d0Var.q(false);
                        d0Var.q(false);
                        oVar3 = oVar2;
                        i30 = i29;
                        zVar3 = zVar2;
                        cVar4 = cVar3;
                        i31 = i28;
                        i32 = i20;
                        z9 = z8;
                    }
                    u1VarS = d0Var.s();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
                }
                i14 |= 3072;
                cVar2 = cVar;
                i19 = i13 & 16;
                if (i19 != 0) {
                    if ((57344 & i12) == 0) {
                        i20 = i9;
                        if (d0Var.c(i20)) {
                            i21 = 16384;
                        } else {
                            i21 = 8192;
                        }
                        i14 |= i21;
                    }
                    i22 = i13 & 32;
                    if (i22 != 0) {
                        if ((458752 & i12) == 0) {
                            z8 = z;
                            if (d0Var.f(z8)) {
                                i23 = 131072;
                            } else {
                                i23 = 65536;
                            }
                            i14 |= i23;
                        }
                        i24 = i13 & 64;
                        if (i24 != 0) {
                            i14 |= 1572864;
                        } else if ((i12 & 3670016) == 0) {
                            if (d0Var.c(i10)) {
                                i25 = 1048576;
                            } else {
                                i25 = 524288;
                            }
                            i14 |= i25;
                        }
                        i26 = i13 & 128;
                        if (i26 != 0) {
                            i14 |= 12582912;
                        } else if ((i12 & 29360128) == 0) {
                            if (d0Var.c(i11)) {
                                i27 = 8388608;
                            } else {
                                i27 = 4194304;
                            }
                            i14 |= i27;
                        }
                        if ((i14 & 23967451) == 4793490) {
                            lVar = n0.l.f6638s;
                            if (i33 != 0) {
                                oVar2 = lVar;
                            } else {
                                oVar2 = oVar;
                            }
                            if (i15 != 0) {
                                zVar2 = k1.z.f5892d;
                            } else {
                                zVar2 = zVar;
                            }
                            if (i17 != 0) {
                                cVar3 = x.a.f10500s;
                            } else {
                                cVar3 = cVar2;
                            }
                            if (i19 != 0) {
                                i20 = 1;
                            }
                            if (i22 != 0) {
                                z8 = true;
                            }
                            if (i24 != 0) {
                                i28 = Integer.MAX_VALUE;
                            } else {
                                i28 = i10;
                            }
                            if (i26 != 0) {
                                i29 = 1;
                            } else {
                                i29 = i11;
                            }
                            q4.a.J0(i29, i28);
                            a2.a.v(d0Var.k(y.b.f10689a));
                            t2 t2Var8 = androidx.compose.ui.platform.f1.f973e;
                            bVar = (w1.b) d0Var.k(t2Var8);
                            dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                            d0Var.U(959238681);
                            d0Var.q(false);
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == c0.l.f2533s) {
                                objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            iVar = (x.i) objA;
                            lVar2 = iVar.f10521a;
                            if (!d0Var.L) {
                                jVar = lVar2.f10539b;
                                v4.d.m(jVar, "current");
                                v4.d.m(zVar2, "style");
                                v4.d.m(bVar, "density");
                                v4.d.m(dVar, "fontFamilyResolver");
                                if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                    jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                                } else {
                                    jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                                }
                                if (lVar2.f10539b != jVar) {
                                    lVar2.f10542e.a(y6.l.f10897a);
                                    lVar2.f10539b = jVar;
                                    iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                                }
                            }
                            lVar2.getClass();
                            v4.d.m(cVar3, "<set-?>");
                            lVar2.f10538a = cVar3;
                            iVar.f10525e = lVar;
                            d0Var.U(959240076);
                            d0Var.q(false);
                            x.j jVar9 = lVar2.f10539b;
                            k1.z zVar11 = jVar9.f10527b;
                            n0.o oVar11 = iVar.f10523c;
                            v4.d.m(oVar11, "<this>");
                            v4.d.m(zVar11, "textStyle");
                            n0.o oVarC8 = oVar2.c(j7.h.m(oVar11, androidx.compose.ui.platform.t.M, new x.f(jVar9.f10529d, Integer.MAX_VALUE, zVar11)).c(iVar.f10524d).c(iVar.f10525e));
                            d0Var.U(544976794);
                            bVar2 = (w1.b) d0Var.k(t2Var8);
                            iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                            h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                            oVarR = j7.h.r(d0Var, oVarC8);
                            g1.m.f4551k.getClass();
                            kVar = g1.l.f4535b;
                            d0Var.U(1405779621);
                            if (!(d0Var.f2429a instanceof c0.e)) {
                                c0.e0.w();
                                throw null;
                            }
                            d0Var.W();
                            if (d0Var.L) {
                                d0Var.l(new x.c(kVar));
                            } else {
                                d0Var.g0();
                            }
                            c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                            c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                            c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                            c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                            c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                            d0Var.q(true);
                            d0Var.q(false);
                            d0Var.q(false);
                            oVar3 = oVar2;
                            i30 = i29;
                            zVar3 = zVar2;
                            cVar4 = cVar3;
                            i31 = i28;
                            i32 = i20;
                            z9 = z8;
                        } else {
                            lVar = n0.l.f6638s;
                            if (i33 != 0) {
                                oVar2 = lVar;
                            } else {
                                oVar2 = oVar;
                            }
                            if (i15 != 0) {
                                zVar2 = k1.z.f5892d;
                            } else {
                                zVar2 = zVar;
                            }
                            if (i17 != 0) {
                                cVar3 = x.a.f10500s;
                            } else {
                                cVar3 = cVar2;
                            }
                            if (i19 != 0) {
                                i20 = 1;
                            }
                            if (i22 != 0) {
                                z8 = true;
                            }
                            if (i24 != 0) {
                                i28 = Integer.MAX_VALUE;
                            } else {
                                i28 = i10;
                            }
                            if (i26 != 0) {
                                i29 = 1;
                            } else {
                                i29 = i11;
                            }
                            q4.a.J0(i29, i28);
                            a2.a.v(d0Var.k(y.b.f10689a));
                            t2 t2Var9 = androidx.compose.ui.platform.f1.f973e;
                            bVar = (w1.b) d0Var.k(t2Var9);
                            dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                            d0Var.U(959238681);
                            d0Var.q(false);
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == c0.l.f2533s) {
                                objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            iVar = (x.i) objA;
                            lVar2 = iVar.f10521a;
                            if (!d0Var.L) {
                                jVar = lVar2.f10539b;
                                v4.d.m(jVar, "current");
                                v4.d.m(zVar2, "style");
                                v4.d.m(bVar, "density");
                                v4.d.m(dVar, "fontFamilyResolver");
                                if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                    jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                                } else {
                                    jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                                }
                                if (lVar2.f10539b != jVar) {
                                    lVar2.f10542e.a(y6.l.f10897a);
                                    lVar2.f10539b = jVar;
                                    iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                                }
                            }
                            lVar2.getClass();
                            v4.d.m(cVar3, "<set-?>");
                            lVar2.f10538a = cVar3;
                            iVar.f10525e = lVar;
                            d0Var.U(959240076);
                            d0Var.q(false);
                            x.j jVar10 = lVar2.f10539b;
                            k1.z zVar12 = jVar10.f10527b;
                            n0.o oVar12 = iVar.f10523c;
                            v4.d.m(oVar12, "<this>");
                            v4.d.m(zVar12, "textStyle");
                            n0.o oVarC9 = oVar2.c(j7.h.m(oVar12, androidx.compose.ui.platform.t.M, new x.f(jVar10.f10529d, Integer.MAX_VALUE, zVar12)).c(iVar.f10524d).c(iVar.f10525e));
                            d0Var.U(544976794);
                            bVar2 = (w1.b) d0Var.k(t2Var9);
                            iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                            h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                            oVarR = j7.h.r(d0Var, oVarC9);
                            g1.m.f4551k.getClass();
                            kVar = g1.l.f4535b;
                            d0Var.U(1405779621);
                            if (!(d0Var.f2429a instanceof c0.e)) {
                                c0.e0.w();
                                throw null;
                            }
                            d0Var.W();
                            if (d0Var.L) {
                                d0Var.l(new x.c(kVar));
                            } else {
                                d0Var.g0();
                            }
                            c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                            c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                            c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                            c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                            c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                            d0Var.q(true);
                            d0Var.q(false);
                            d0Var.q(false);
                            oVar3 = oVar2;
                            i30 = i29;
                            zVar3 = zVar2;
                            cVar4 = cVar3;
                            i31 = i28;
                            i32 = i20;
                            z9 = z8;
                        }
                        u1VarS = d0Var.s();
                        if (u1VarS == null) {
                            return;
                        }
                        u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
                    }
                    i14 |= 196608;
                    z8 = z;
                    i24 = i13 & 64;
                    if (i24 != 0) {
                        i14 |= 1572864;
                    } else if ((i12 & 3670016) == 0) {
                        if (d0Var.c(i10)) {
                            i25 = 1048576;
                        } else {
                            i25 = 524288;
                        }
                        i14 |= i25;
                    }
                    i26 = i13 & 128;
                    if (i26 != 0) {
                        i14 |= 12582912;
                    } else if ((i12 & 29360128) == 0) {
                        if (d0Var.c(i11)) {
                            i27 = 8388608;
                        } else {
                            i27 = 4194304;
                        }
                        i14 |= i27;
                    }
                    if ((i14 & 23967451) == 4793490) {
                        lVar = n0.l.f6638s;
                        if (i33 != 0) {
                            oVar2 = lVar;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i15 != 0) {
                            zVar2 = k1.z.f5892d;
                        } else {
                            zVar2 = zVar;
                        }
                        if (i17 != 0) {
                            cVar3 = x.a.f10500s;
                        } else {
                            cVar3 = cVar2;
                        }
                        if (i19 != 0) {
                            i20 = 1;
                        }
                        if (i22 != 0) {
                            z8 = true;
                        }
                        if (i24 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i10;
                        }
                        if (i26 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i11;
                        }
                        q4.a.J0(i29, i28);
                        a2.a.v(d0Var.k(y.b.f10689a));
                        t2 t2Var10 = androidx.compose.ui.platform.f1.f973e;
                        bVar = (w1.b) d0Var.k(t2Var10);
                        dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                        d0Var.U(959238681);
                        d0Var.q(false);
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == c0.l.f2533s) {
                            objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        iVar = (x.i) objA;
                        lVar2 = iVar.f10521a;
                        if (!d0Var.L) {
                            jVar = lVar2.f10539b;
                            v4.d.m(jVar, "current");
                            v4.d.m(zVar2, "style");
                            v4.d.m(bVar, "density");
                            v4.d.m(dVar, "fontFamilyResolver");
                            if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            } else {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            }
                            if (lVar2.f10539b != jVar) {
                                lVar2.f10542e.a(y6.l.f10897a);
                                lVar2.f10539b = jVar;
                                iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                            }
                        }
                        lVar2.getClass();
                        v4.d.m(cVar3, "<set-?>");
                        lVar2.f10538a = cVar3;
                        iVar.f10525e = lVar;
                        d0Var.U(959240076);
                        d0Var.q(false);
                        x.j jVar11 = lVar2.f10539b;
                        k1.z zVar13 = jVar11.f10527b;
                        n0.o oVar13 = iVar.f10523c;
                        v4.d.m(oVar13, "<this>");
                        v4.d.m(zVar13, "textStyle");
                        n0.o oVarC10 = oVar2.c(j7.h.m(oVar13, androidx.compose.ui.platform.t.M, new x.f(jVar11.f10529d, Integer.MAX_VALUE, zVar13)).c(iVar.f10524d).c(iVar.f10525e));
                        d0Var.U(544976794);
                        bVar2 = (w1.b) d0Var.k(t2Var10);
                        iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                        h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                        oVarR = j7.h.r(d0Var, oVarC10);
                        g1.m.f4551k.getClass();
                        kVar = g1.l.f4535b;
                        d0Var.U(1405779621);
                        if (!(d0Var.f2429a instanceof c0.e)) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(new x.c(kVar));
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                        c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                        c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                        c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                        c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                        d0Var.q(true);
                        d0Var.q(false);
                        d0Var.q(false);
                        oVar3 = oVar2;
                        i30 = i29;
                        zVar3 = zVar2;
                        cVar4 = cVar3;
                        i31 = i28;
                        i32 = i20;
                        z9 = z8;
                    } else {
                        lVar = n0.l.f6638s;
                        if (i33 != 0) {
                            oVar2 = lVar;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i15 != 0) {
                            zVar2 = k1.z.f5892d;
                        } else {
                            zVar2 = zVar;
                        }
                        if (i17 != 0) {
                            cVar3 = x.a.f10500s;
                        } else {
                            cVar3 = cVar2;
                        }
                        if (i19 != 0) {
                            i20 = 1;
                        }
                        if (i22 != 0) {
                            z8 = true;
                        }
                        if (i24 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i10;
                        }
                        if (i26 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i11;
                        }
                        q4.a.J0(i29, i28);
                        a2.a.v(d0Var.k(y.b.f10689a));
                        t2 t2Var11 = androidx.compose.ui.platform.f1.f973e;
                        bVar = (w1.b) d0Var.k(t2Var11);
                        dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                        d0Var.U(959238681);
                        d0Var.q(false);
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == c0.l.f2533s) {
                            objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        iVar = (x.i) objA;
                        lVar2 = iVar.f10521a;
                        if (!d0Var.L) {
                            jVar = lVar2.f10539b;
                            v4.d.m(jVar, "current");
                            v4.d.m(zVar2, "style");
                            v4.d.m(bVar, "density");
                            v4.d.m(dVar, "fontFamilyResolver");
                            if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            } else {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            }
                            if (lVar2.f10539b != jVar) {
                                lVar2.f10542e.a(y6.l.f10897a);
                                lVar2.f10539b = jVar;
                                iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                            }
                        }
                        lVar2.getClass();
                        v4.d.m(cVar3, "<set-?>");
                        lVar2.f10538a = cVar3;
                        iVar.f10525e = lVar;
                        d0Var.U(959240076);
                        d0Var.q(false);
                        x.j jVar12 = lVar2.f10539b;
                        k1.z zVar14 = jVar12.f10527b;
                        n0.o oVar14 = iVar.f10523c;
                        v4.d.m(oVar14, "<this>");
                        v4.d.m(zVar14, "textStyle");
                        n0.o oVarC11 = oVar2.c(j7.h.m(oVar14, androidx.compose.ui.platform.t.M, new x.f(jVar12.f10529d, Integer.MAX_VALUE, zVar14)).c(iVar.f10524d).c(iVar.f10525e));
                        d0Var.U(544976794);
                        bVar2 = (w1.b) d0Var.k(t2Var11);
                        iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                        h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                        oVarR = j7.h.r(d0Var, oVarC11);
                        g1.m.f4551k.getClass();
                        kVar = g1.l.f4535b;
                        d0Var.U(1405779621);
                        if (!(d0Var.f2429a instanceof c0.e)) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(new x.c(kVar));
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                        c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                        c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                        c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                        c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                        d0Var.q(true);
                        d0Var.q(false);
                        d0Var.q(false);
                        oVar3 = oVar2;
                        i30 = i29;
                        zVar3 = zVar2;
                        cVar4 = cVar3;
                        i31 = i28;
                        i32 = i20;
                        z9 = z8;
                    }
                    u1VarS = d0Var.s();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
                }
                i14 |= 24576;
                i20 = i9;
                i22 = i13 & 32;
                if (i22 != 0) {
                    if ((458752 & i12) == 0) {
                        z8 = z;
                        if (d0Var.f(z8)) {
                            i23 = 131072;
                        } else {
                            i23 = 65536;
                        }
                        i14 |= i23;
                    }
                    i24 = i13 & 64;
                    if (i24 != 0) {
                        i14 |= 1572864;
                    } else if ((i12 & 3670016) == 0) {
                        if (d0Var.c(i10)) {
                            i25 = 1048576;
                        } else {
                            i25 = 524288;
                        }
                        i14 |= i25;
                    }
                    i26 = i13 & 128;
                    if (i26 != 0) {
                        i14 |= 12582912;
                    } else if ((i12 & 29360128) == 0) {
                        if (d0Var.c(i11)) {
                            i27 = 8388608;
                        } else {
                            i27 = 4194304;
                        }
                        i14 |= i27;
                    }
                    if ((i14 & 23967451) == 4793490) {
                        lVar = n0.l.f6638s;
                        if (i33 != 0) {
                            oVar2 = lVar;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i15 != 0) {
                            zVar2 = k1.z.f5892d;
                        } else {
                            zVar2 = zVar;
                        }
                        if (i17 != 0) {
                            cVar3 = x.a.f10500s;
                        } else {
                            cVar3 = cVar2;
                        }
                        if (i19 != 0) {
                            i20 = 1;
                        }
                        if (i22 != 0) {
                            z8 = true;
                        }
                        if (i24 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i10;
                        }
                        if (i26 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i11;
                        }
                        q4.a.J0(i29, i28);
                        a2.a.v(d0Var.k(y.b.f10689a));
                        t2 t2Var12 = androidx.compose.ui.platform.f1.f973e;
                        bVar = (w1.b) d0Var.k(t2Var12);
                        dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                        d0Var.U(959238681);
                        d0Var.q(false);
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == c0.l.f2533s) {
                            objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        iVar = (x.i) objA;
                        lVar2 = iVar.f10521a;
                        if (!d0Var.L) {
                            jVar = lVar2.f10539b;
                            v4.d.m(jVar, "current");
                            v4.d.m(zVar2, "style");
                            v4.d.m(bVar, "density");
                            v4.d.m(dVar, "fontFamilyResolver");
                            if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            } else {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            }
                            if (lVar2.f10539b != jVar) {
                                lVar2.f10542e.a(y6.l.f10897a);
                                lVar2.f10539b = jVar;
                                iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                            }
                        }
                        lVar2.getClass();
                        v4.d.m(cVar3, "<set-?>");
                        lVar2.f10538a = cVar3;
                        iVar.f10525e = lVar;
                        d0Var.U(959240076);
                        d0Var.q(false);
                        x.j jVar13 = lVar2.f10539b;
                        k1.z zVar15 = jVar13.f10527b;
                        n0.o oVar15 = iVar.f10523c;
                        v4.d.m(oVar15, "<this>");
                        v4.d.m(zVar15, "textStyle");
                        n0.o oVarC12 = oVar2.c(j7.h.m(oVar15, androidx.compose.ui.platform.t.M, new x.f(jVar13.f10529d, Integer.MAX_VALUE, zVar15)).c(iVar.f10524d).c(iVar.f10525e));
                        d0Var.U(544976794);
                        bVar2 = (w1.b) d0Var.k(t2Var12);
                        iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                        h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                        oVarR = j7.h.r(d0Var, oVarC12);
                        g1.m.f4551k.getClass();
                        kVar = g1.l.f4535b;
                        d0Var.U(1405779621);
                        if (!(d0Var.f2429a instanceof c0.e)) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(new x.c(kVar));
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                        c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                        c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                        c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                        c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                        d0Var.q(true);
                        d0Var.q(false);
                        d0Var.q(false);
                        oVar3 = oVar2;
                        i30 = i29;
                        zVar3 = zVar2;
                        cVar4 = cVar3;
                        i31 = i28;
                        i32 = i20;
                        z9 = z8;
                    } else {
                        lVar = n0.l.f6638s;
                        if (i33 != 0) {
                            oVar2 = lVar;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i15 != 0) {
                            zVar2 = k1.z.f5892d;
                        } else {
                            zVar2 = zVar;
                        }
                        if (i17 != 0) {
                            cVar3 = x.a.f10500s;
                        } else {
                            cVar3 = cVar2;
                        }
                        if (i19 != 0) {
                            i20 = 1;
                        }
                        if (i22 != 0) {
                            z8 = true;
                        }
                        if (i24 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i10;
                        }
                        if (i26 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i11;
                        }
                        q4.a.J0(i29, i28);
                        a2.a.v(d0Var.k(y.b.f10689a));
                        t2 t2Var13 = androidx.compose.ui.platform.f1.f973e;
                        bVar = (w1.b) d0Var.k(t2Var13);
                        dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                        d0Var.U(959238681);
                        d0Var.q(false);
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == c0.l.f2533s) {
                            objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        iVar = (x.i) objA;
                        lVar2 = iVar.f10521a;
                        if (!d0Var.L) {
                            jVar = lVar2.f10539b;
                            v4.d.m(jVar, "current");
                            v4.d.m(zVar2, "style");
                            v4.d.m(bVar, "density");
                            v4.d.m(dVar, "fontFamilyResolver");
                            if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            } else {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            }
                            if (lVar2.f10539b != jVar) {
                                lVar2.f10542e.a(y6.l.f10897a);
                                lVar2.f10539b = jVar;
                                iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                            }
                        }
                        lVar2.getClass();
                        v4.d.m(cVar3, "<set-?>");
                        lVar2.f10538a = cVar3;
                        iVar.f10525e = lVar;
                        d0Var.U(959240076);
                        d0Var.q(false);
                        x.j jVar14 = lVar2.f10539b;
                        k1.z zVar16 = jVar14.f10527b;
                        n0.o oVar16 = iVar.f10523c;
                        v4.d.m(oVar16, "<this>");
                        v4.d.m(zVar16, "textStyle");
                        n0.o oVarC13 = oVar2.c(j7.h.m(oVar16, androidx.compose.ui.platform.t.M, new x.f(jVar14.f10529d, Integer.MAX_VALUE, zVar16)).c(iVar.f10524d).c(iVar.f10525e));
                        d0Var.U(544976794);
                        bVar2 = (w1.b) d0Var.k(t2Var13);
                        iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                        h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                        oVarR = j7.h.r(d0Var, oVarC13);
                        g1.m.f4551k.getClass();
                        kVar = g1.l.f4535b;
                        d0Var.U(1405779621);
                        if (!(d0Var.f2429a instanceof c0.e)) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(new x.c(kVar));
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                        c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                        c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                        c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                        c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                        d0Var.q(true);
                        d0Var.q(false);
                        d0Var.q(false);
                        oVar3 = oVar2;
                        i30 = i29;
                        zVar3 = zVar2;
                        cVar4 = cVar3;
                        i31 = i28;
                        i32 = i20;
                        z9 = z8;
                    }
                    u1VarS = d0Var.s();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
                }
                i14 |= 196608;
                z8 = z;
                i24 = i13 & 64;
                if (i24 != 0) {
                    i14 |= 1572864;
                } else if ((i12 & 3670016) == 0) {
                    if (d0Var.c(i10)) {
                        i25 = 1048576;
                    } else {
                        i25 = 524288;
                    }
                    i14 |= i25;
                }
                i26 = i13 & 128;
                if (i26 != 0) {
                    i14 |= 12582912;
                } else if ((i12 & 29360128) == 0) {
                    if (d0Var.c(i11)) {
                        i27 = 8388608;
                    } else {
                        i27 = 4194304;
                    }
                    i14 |= i27;
                }
                if ((i14 & 23967451) == 4793490) {
                    lVar = n0.l.f6638s;
                    if (i33 != 0) {
                        oVar2 = lVar;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i15 != 0) {
                        zVar2 = k1.z.f5892d;
                    } else {
                        zVar2 = zVar;
                    }
                    if (i17 != 0) {
                        cVar3 = x.a.f10500s;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i19 != 0) {
                        i20 = 1;
                    }
                    if (i22 != 0) {
                        z8 = true;
                    }
                    if (i24 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i10;
                    }
                    if (i26 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i11;
                    }
                    q4.a.J0(i29, i28);
                    a2.a.v(d0Var.k(y.b.f10689a));
                    t2 t2Var14 = androidx.compose.ui.platform.f1.f973e;
                    bVar = (w1.b) d0Var.k(t2Var14);
                    dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                    d0Var.U(959238681);
                    d0Var.q(false);
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    if (objA == c0.l.f2533s) {
                        objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    iVar = (x.i) objA;
                    lVar2 = iVar.f10521a;
                    if (!d0Var.L) {
                        jVar = lVar2.f10539b;
                        v4.d.m(jVar, "current");
                        v4.d.m(zVar2, "style");
                        v4.d.m(bVar, "density");
                        v4.d.m(dVar, "fontFamilyResolver");
                        if (v4.d.c(jVar.f10526a.f5765s, str)) {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        } else {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        }
                        if (lVar2.f10539b != jVar) {
                            lVar2.f10542e.a(y6.l.f10897a);
                            lVar2.f10539b = jVar;
                            iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                        }
                    }
                    lVar2.getClass();
                    v4.d.m(cVar3, "<set-?>");
                    lVar2.f10538a = cVar3;
                    iVar.f10525e = lVar;
                    d0Var.U(959240076);
                    d0Var.q(false);
                    x.j jVar15 = lVar2.f10539b;
                    k1.z zVar17 = jVar15.f10527b;
                    n0.o oVar17 = iVar.f10523c;
                    v4.d.m(oVar17, "<this>");
                    v4.d.m(zVar17, "textStyle");
                    n0.o oVarC14 = oVar2.c(j7.h.m(oVar17, androidx.compose.ui.platform.t.M, new x.f(jVar15.f10529d, Integer.MAX_VALUE, zVar17)).c(iVar.f10524d).c(iVar.f10525e));
                    d0Var.U(544976794);
                    bVar2 = (w1.b) d0Var.k(t2Var14);
                    iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                    h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                    oVarR = j7.h.r(d0Var, oVarC14);
                    g1.m.f4551k.getClass();
                    kVar = g1.l.f4535b;
                    d0Var.U(1405779621);
                    if (!(d0Var.f2429a instanceof c0.e)) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(new x.c(kVar));
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                    c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                    c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                    c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                    c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                    d0Var.q(true);
                    d0Var.q(false);
                    d0Var.q(false);
                    oVar3 = oVar2;
                    i30 = i29;
                    zVar3 = zVar2;
                    cVar4 = cVar3;
                    i31 = i28;
                    i32 = i20;
                    z9 = z8;
                } else {
                    lVar = n0.l.f6638s;
                    if (i33 != 0) {
                        oVar2 = lVar;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i15 != 0) {
                        zVar2 = k1.z.f5892d;
                    } else {
                        zVar2 = zVar;
                    }
                    if (i17 != 0) {
                        cVar3 = x.a.f10500s;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i19 != 0) {
                        i20 = 1;
                    }
                    if (i22 != 0) {
                        z8 = true;
                    }
                    if (i24 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i10;
                    }
                    if (i26 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i11;
                    }
                    q4.a.J0(i29, i28);
                    a2.a.v(d0Var.k(y.b.f10689a));
                    t2 t2Var15 = androidx.compose.ui.platform.f1.f973e;
                    bVar = (w1.b) d0Var.k(t2Var15);
                    dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                    d0Var.U(959238681);
                    d0Var.q(false);
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    if (objA == c0.l.f2533s) {
                        objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    iVar = (x.i) objA;
                    lVar2 = iVar.f10521a;
                    if (!d0Var.L) {
                        jVar = lVar2.f10539b;
                        v4.d.m(jVar, "current");
                        v4.d.m(zVar2, "style");
                        v4.d.m(bVar, "density");
                        v4.d.m(dVar, "fontFamilyResolver");
                        if (v4.d.c(jVar.f10526a.f5765s, str)) {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        } else {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        }
                        if (lVar2.f10539b != jVar) {
                            lVar2.f10542e.a(y6.l.f10897a);
                            lVar2.f10539b = jVar;
                            iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                        }
                    }
                    lVar2.getClass();
                    v4.d.m(cVar3, "<set-?>");
                    lVar2.f10538a = cVar3;
                    iVar.f10525e = lVar;
                    d0Var.U(959240076);
                    d0Var.q(false);
                    x.j jVar16 = lVar2.f10539b;
                    k1.z zVar18 = jVar16.f10527b;
                    n0.o oVar18 = iVar.f10523c;
                    v4.d.m(oVar18, "<this>");
                    v4.d.m(zVar18, "textStyle");
                    n0.o oVarC15 = oVar2.c(j7.h.m(oVar18, androidx.compose.ui.platform.t.M, new x.f(jVar16.f10529d, Integer.MAX_VALUE, zVar18)).c(iVar.f10524d).c(iVar.f10525e));
                    d0Var.U(544976794);
                    bVar2 = (w1.b) d0Var.k(t2Var15);
                    iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                    h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                    oVarR = j7.h.r(d0Var, oVarC15);
                    g1.m.f4551k.getClass();
                    kVar = g1.l.f4535b;
                    d0Var.U(1405779621);
                    if (!(d0Var.f2429a instanceof c0.e)) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(new x.c(kVar));
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                    c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                    c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                    c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                    c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                    d0Var.q(true);
                    d0Var.q(false);
                    d0Var.q(false);
                    oVar3 = oVar2;
                    i30 = i29;
                    zVar3 = zVar2;
                    cVar4 = cVar3;
                    i31 = i28;
                    i32 = i20;
                    z9 = z8;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
            }
            i14 |= 384;
            i17 = i13 & 8;
            if (i17 != 0) {
                if ((i12 & 7168) == 0) {
                    cVar2 = cVar;
                    if (d0Var.g(cVar2)) {
                        i18 = 2048;
                    } else {
                        i18 = 1024;
                    }
                    i14 |= i18;
                }
                i19 = i13 & 16;
                if (i19 != 0) {
                    if ((57344 & i12) == 0) {
                        i20 = i9;
                        if (d0Var.c(i20)) {
                            i21 = 16384;
                        } else {
                            i21 = 8192;
                        }
                        i14 |= i21;
                    }
                    i22 = i13 & 32;
                    if (i22 != 0) {
                        if ((458752 & i12) == 0) {
                            z8 = z;
                            if (d0Var.f(z8)) {
                                i23 = 131072;
                            } else {
                                i23 = 65536;
                            }
                            i14 |= i23;
                        }
                        i24 = i13 & 64;
                        if (i24 != 0) {
                            i14 |= 1572864;
                        } else if ((i12 & 3670016) == 0) {
                            if (d0Var.c(i10)) {
                                i25 = 1048576;
                            } else {
                                i25 = 524288;
                            }
                            i14 |= i25;
                        }
                        i26 = i13 & 128;
                        if (i26 != 0) {
                            i14 |= 12582912;
                        } else if ((i12 & 29360128) == 0) {
                            if (d0Var.c(i11)) {
                                i27 = 8388608;
                            } else {
                                i27 = 4194304;
                            }
                            i14 |= i27;
                        }
                        if ((i14 & 23967451) == 4793490) {
                            lVar = n0.l.f6638s;
                            if (i33 != 0) {
                                oVar2 = lVar;
                            } else {
                                oVar2 = oVar;
                            }
                            if (i15 != 0) {
                                zVar2 = k1.z.f5892d;
                            } else {
                                zVar2 = zVar;
                            }
                            if (i17 != 0) {
                                cVar3 = x.a.f10500s;
                            } else {
                                cVar3 = cVar2;
                            }
                            if (i19 != 0) {
                                i20 = 1;
                            }
                            if (i22 != 0) {
                                z8 = true;
                            }
                            if (i24 != 0) {
                                i28 = Integer.MAX_VALUE;
                            } else {
                                i28 = i10;
                            }
                            if (i26 != 0) {
                                i29 = 1;
                            } else {
                                i29 = i11;
                            }
                            q4.a.J0(i29, i28);
                            a2.a.v(d0Var.k(y.b.f10689a));
                            t2 t2Var16 = androidx.compose.ui.platform.f1.f973e;
                            bVar = (w1.b) d0Var.k(t2Var16);
                            dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                            d0Var.U(959238681);
                            d0Var.q(false);
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == c0.l.f2533s) {
                                objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            iVar = (x.i) objA;
                            lVar2 = iVar.f10521a;
                            if (!d0Var.L) {
                                jVar = lVar2.f10539b;
                                v4.d.m(jVar, "current");
                                v4.d.m(zVar2, "style");
                                v4.d.m(bVar, "density");
                                v4.d.m(dVar, "fontFamilyResolver");
                                if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                    jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                                } else {
                                    jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                                }
                                if (lVar2.f10539b != jVar) {
                                    lVar2.f10542e.a(y6.l.f10897a);
                                    lVar2.f10539b = jVar;
                                    iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                                }
                            }
                            lVar2.getClass();
                            v4.d.m(cVar3, "<set-?>");
                            lVar2.f10538a = cVar3;
                            iVar.f10525e = lVar;
                            d0Var.U(959240076);
                            d0Var.q(false);
                            x.j jVar17 = lVar2.f10539b;
                            k1.z zVar19 = jVar17.f10527b;
                            n0.o oVar19 = iVar.f10523c;
                            v4.d.m(oVar19, "<this>");
                            v4.d.m(zVar19, "textStyle");
                            n0.o oVarC16 = oVar2.c(j7.h.m(oVar19, androidx.compose.ui.platform.t.M, new x.f(jVar17.f10529d, Integer.MAX_VALUE, zVar19)).c(iVar.f10524d).c(iVar.f10525e));
                            d0Var.U(544976794);
                            bVar2 = (w1.b) d0Var.k(t2Var16);
                            iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                            h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                            oVarR = j7.h.r(d0Var, oVarC16);
                            g1.m.f4551k.getClass();
                            kVar = g1.l.f4535b;
                            d0Var.U(1405779621);
                            if (!(d0Var.f2429a instanceof c0.e)) {
                                c0.e0.w();
                                throw null;
                            }
                            d0Var.W();
                            if (d0Var.L) {
                                d0Var.l(new x.c(kVar));
                            } else {
                                d0Var.g0();
                            }
                            c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                            c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                            c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                            c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                            c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                            d0Var.q(true);
                            d0Var.q(false);
                            d0Var.q(false);
                            oVar3 = oVar2;
                            i30 = i29;
                            zVar3 = zVar2;
                            cVar4 = cVar3;
                            i31 = i28;
                            i32 = i20;
                            z9 = z8;
                        } else {
                            lVar = n0.l.f6638s;
                            if (i33 != 0) {
                                oVar2 = lVar;
                            } else {
                                oVar2 = oVar;
                            }
                            if (i15 != 0) {
                                zVar2 = k1.z.f5892d;
                            } else {
                                zVar2 = zVar;
                            }
                            if (i17 != 0) {
                                cVar3 = x.a.f10500s;
                            } else {
                                cVar3 = cVar2;
                            }
                            if (i19 != 0) {
                                i20 = 1;
                            }
                            if (i22 != 0) {
                                z8 = true;
                            }
                            if (i24 != 0) {
                                i28 = Integer.MAX_VALUE;
                            } else {
                                i28 = i10;
                            }
                            if (i26 != 0) {
                                i29 = 1;
                            } else {
                                i29 = i11;
                            }
                            q4.a.J0(i29, i28);
                            a2.a.v(d0Var.k(y.b.f10689a));
                            t2 t2Var17 = androidx.compose.ui.platform.f1.f973e;
                            bVar = (w1.b) d0Var.k(t2Var17);
                            dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                            d0Var.U(959238681);
                            d0Var.q(false);
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == c0.l.f2533s) {
                                objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            iVar = (x.i) objA;
                            lVar2 = iVar.f10521a;
                            if (!d0Var.L) {
                                jVar = lVar2.f10539b;
                                v4.d.m(jVar, "current");
                                v4.d.m(zVar2, "style");
                                v4.d.m(bVar, "density");
                                v4.d.m(dVar, "fontFamilyResolver");
                                if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                    jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                                } else {
                                    jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                                }
                                if (lVar2.f10539b != jVar) {
                                    lVar2.f10542e.a(y6.l.f10897a);
                                    lVar2.f10539b = jVar;
                                    iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                                }
                            }
                            lVar2.getClass();
                            v4.d.m(cVar3, "<set-?>");
                            lVar2.f10538a = cVar3;
                            iVar.f10525e = lVar;
                            d0Var.U(959240076);
                            d0Var.q(false);
                            x.j jVar18 = lVar2.f10539b;
                            k1.z zVar110 = jVar18.f10527b;
                            n0.o oVar110 = iVar.f10523c;
                            v4.d.m(oVar110, "<this>");
                            v4.d.m(zVar110, "textStyle");
                            n0.o oVarC17 = oVar2.c(j7.h.m(oVar110, androidx.compose.ui.platform.t.M, new x.f(jVar18.f10529d, Integer.MAX_VALUE, zVar110)).c(iVar.f10524d).c(iVar.f10525e));
                            d0Var.U(544976794);
                            bVar2 = (w1.b) d0Var.k(t2Var17);
                            iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                            h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                            oVarR = j7.h.r(d0Var, oVarC17);
                            g1.m.f4551k.getClass();
                            kVar = g1.l.f4535b;
                            d0Var.U(1405779621);
                            if (!(d0Var.f2429a instanceof c0.e)) {
                                c0.e0.w();
                                throw null;
                            }
                            d0Var.W();
                            if (d0Var.L) {
                                d0Var.l(new x.c(kVar));
                            } else {
                                d0Var.g0();
                            }
                            c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                            c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                            c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                            c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                            c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                            d0Var.q(true);
                            d0Var.q(false);
                            d0Var.q(false);
                            oVar3 = oVar2;
                            i30 = i29;
                            zVar3 = zVar2;
                            cVar4 = cVar3;
                            i31 = i28;
                            i32 = i20;
                            z9 = z8;
                        }
                        u1VarS = d0Var.s();
                        if (u1VarS == null) {
                            return;
                        }
                        u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
                    }
                    i14 |= 196608;
                    z8 = z;
                    i24 = i13 & 64;
                    if (i24 != 0) {
                        i14 |= 1572864;
                    } else if ((i12 & 3670016) == 0) {
                        if (d0Var.c(i10)) {
                            i25 = 1048576;
                        } else {
                            i25 = 524288;
                        }
                        i14 |= i25;
                    }
                    i26 = i13 & 128;
                    if (i26 != 0) {
                        i14 |= 12582912;
                    } else if ((i12 & 29360128) == 0) {
                        if (d0Var.c(i11)) {
                            i27 = 8388608;
                        } else {
                            i27 = 4194304;
                        }
                        i14 |= i27;
                    }
                    if ((i14 & 23967451) == 4793490) {
                        lVar = n0.l.f6638s;
                        if (i33 != 0) {
                            oVar2 = lVar;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i15 != 0) {
                            zVar2 = k1.z.f5892d;
                        } else {
                            zVar2 = zVar;
                        }
                        if (i17 != 0) {
                            cVar3 = x.a.f10500s;
                        } else {
                            cVar3 = cVar2;
                        }
                        if (i19 != 0) {
                            i20 = 1;
                        }
                        if (i22 != 0) {
                            z8 = true;
                        }
                        if (i24 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i10;
                        }
                        if (i26 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i11;
                        }
                        q4.a.J0(i29, i28);
                        a2.a.v(d0Var.k(y.b.f10689a));
                        t2 t2Var18 = androidx.compose.ui.platform.f1.f973e;
                        bVar = (w1.b) d0Var.k(t2Var18);
                        dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                        d0Var.U(959238681);
                        d0Var.q(false);
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == c0.l.f2533s) {
                            objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        iVar = (x.i) objA;
                        lVar2 = iVar.f10521a;
                        if (!d0Var.L) {
                            jVar = lVar2.f10539b;
                            v4.d.m(jVar, "current");
                            v4.d.m(zVar2, "style");
                            v4.d.m(bVar, "density");
                            v4.d.m(dVar, "fontFamilyResolver");
                            if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            } else {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            }
                            if (lVar2.f10539b != jVar) {
                                lVar2.f10542e.a(y6.l.f10897a);
                                lVar2.f10539b = jVar;
                                iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                            }
                        }
                        lVar2.getClass();
                        v4.d.m(cVar3, "<set-?>");
                        lVar2.f10538a = cVar3;
                        iVar.f10525e = lVar;
                        d0Var.U(959240076);
                        d0Var.q(false);
                        x.j jVar19 = lVar2.f10539b;
                        k1.z zVar111 = jVar19.f10527b;
                        n0.o oVar111 = iVar.f10523c;
                        v4.d.m(oVar111, "<this>");
                        v4.d.m(zVar111, "textStyle");
                        n0.o oVarC18 = oVar2.c(j7.h.m(oVar111, androidx.compose.ui.platform.t.M, new x.f(jVar19.f10529d, Integer.MAX_VALUE, zVar111)).c(iVar.f10524d).c(iVar.f10525e));
                        d0Var.U(544976794);
                        bVar2 = (w1.b) d0Var.k(t2Var18);
                        iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                        h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                        oVarR = j7.h.r(d0Var, oVarC18);
                        g1.m.f4551k.getClass();
                        kVar = g1.l.f4535b;
                        d0Var.U(1405779621);
                        if (!(d0Var.f2429a instanceof c0.e)) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(new x.c(kVar));
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                        c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                        c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                        c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                        c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                        d0Var.q(true);
                        d0Var.q(false);
                        d0Var.q(false);
                        oVar3 = oVar2;
                        i30 = i29;
                        zVar3 = zVar2;
                        cVar4 = cVar3;
                        i31 = i28;
                        i32 = i20;
                        z9 = z8;
                    } else {
                        lVar = n0.l.f6638s;
                        if (i33 != 0) {
                            oVar2 = lVar;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i15 != 0) {
                            zVar2 = k1.z.f5892d;
                        } else {
                            zVar2 = zVar;
                        }
                        if (i17 != 0) {
                            cVar3 = x.a.f10500s;
                        } else {
                            cVar3 = cVar2;
                        }
                        if (i19 != 0) {
                            i20 = 1;
                        }
                        if (i22 != 0) {
                            z8 = true;
                        }
                        if (i24 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i10;
                        }
                        if (i26 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i11;
                        }
                        q4.a.J0(i29, i28);
                        a2.a.v(d0Var.k(y.b.f10689a));
                        t2 t2Var19 = androidx.compose.ui.platform.f1.f973e;
                        bVar = (w1.b) d0Var.k(t2Var19);
                        dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                        d0Var.U(959238681);
                        d0Var.q(false);
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == c0.l.f2533s) {
                            objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        iVar = (x.i) objA;
                        lVar2 = iVar.f10521a;
                        if (!d0Var.L) {
                            jVar = lVar2.f10539b;
                            v4.d.m(jVar, "current");
                            v4.d.m(zVar2, "style");
                            v4.d.m(bVar, "density");
                            v4.d.m(dVar, "fontFamilyResolver");
                            if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            } else {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            }
                            if (lVar2.f10539b != jVar) {
                                lVar2.f10542e.a(y6.l.f10897a);
                                lVar2.f10539b = jVar;
                                iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                            }
                        }
                        lVar2.getClass();
                        v4.d.m(cVar3, "<set-?>");
                        lVar2.f10538a = cVar3;
                        iVar.f10525e = lVar;
                        d0Var.U(959240076);
                        d0Var.q(false);
                        x.j jVar110 = lVar2.f10539b;
                        k1.z zVar112 = jVar110.f10527b;
                        n0.o oVar112 = iVar.f10523c;
                        v4.d.m(oVar112, "<this>");
                        v4.d.m(zVar112, "textStyle");
                        n0.o oVarC19 = oVar2.c(j7.h.m(oVar112, androidx.compose.ui.platform.t.M, new x.f(jVar110.f10529d, Integer.MAX_VALUE, zVar112)).c(iVar.f10524d).c(iVar.f10525e));
                        d0Var.U(544976794);
                        bVar2 = (w1.b) d0Var.k(t2Var19);
                        iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                        h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                        oVarR = j7.h.r(d0Var, oVarC19);
                        g1.m.f4551k.getClass();
                        kVar = g1.l.f4535b;
                        d0Var.U(1405779621);
                        if (!(d0Var.f2429a instanceof c0.e)) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(new x.c(kVar));
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                        c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                        c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                        c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                        c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                        d0Var.q(true);
                        d0Var.q(false);
                        d0Var.q(false);
                        oVar3 = oVar2;
                        i30 = i29;
                        zVar3 = zVar2;
                        cVar4 = cVar3;
                        i31 = i28;
                        i32 = i20;
                        z9 = z8;
                    }
                    u1VarS = d0Var.s();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
                }
                i14 |= 24576;
                i20 = i9;
                i22 = i13 & 32;
                if (i22 != 0) {
                    if ((458752 & i12) == 0) {
                        z8 = z;
                        if (d0Var.f(z8)) {
                            i23 = 131072;
                        } else {
                            i23 = 65536;
                        }
                        i14 |= i23;
                    }
                    i24 = i13 & 64;
                    if (i24 != 0) {
                        i14 |= 1572864;
                    } else if ((i12 & 3670016) == 0) {
                        if (d0Var.c(i10)) {
                            i25 = 1048576;
                        } else {
                            i25 = 524288;
                        }
                        i14 |= i25;
                    }
                    i26 = i13 & 128;
                    if (i26 != 0) {
                        i14 |= 12582912;
                    } else if ((i12 & 29360128) == 0) {
                        if (d0Var.c(i11)) {
                            i27 = 8388608;
                        } else {
                            i27 = 4194304;
                        }
                        i14 |= i27;
                    }
                    if ((i14 & 23967451) == 4793490) {
                        lVar = n0.l.f6638s;
                        if (i33 != 0) {
                            oVar2 = lVar;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i15 != 0) {
                            zVar2 = k1.z.f5892d;
                        } else {
                            zVar2 = zVar;
                        }
                        if (i17 != 0) {
                            cVar3 = x.a.f10500s;
                        } else {
                            cVar3 = cVar2;
                        }
                        if (i19 != 0) {
                            i20 = 1;
                        }
                        if (i22 != 0) {
                            z8 = true;
                        }
                        if (i24 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i10;
                        }
                        if (i26 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i11;
                        }
                        q4.a.J0(i29, i28);
                        a2.a.v(d0Var.k(y.b.f10689a));
                        t2 t2Var110 = androidx.compose.ui.platform.f1.f973e;
                        bVar = (w1.b) d0Var.k(t2Var110);
                        dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                        d0Var.U(959238681);
                        d0Var.q(false);
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == c0.l.f2533s) {
                            objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        iVar = (x.i) objA;
                        lVar2 = iVar.f10521a;
                        if (!d0Var.L) {
                            jVar = lVar2.f10539b;
                            v4.d.m(jVar, "current");
                            v4.d.m(zVar2, "style");
                            v4.d.m(bVar, "density");
                            v4.d.m(dVar, "fontFamilyResolver");
                            if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            } else {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            }
                            if (lVar2.f10539b != jVar) {
                                lVar2.f10542e.a(y6.l.f10897a);
                                lVar2.f10539b = jVar;
                                iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                            }
                        }
                        lVar2.getClass();
                        v4.d.m(cVar3, "<set-?>");
                        lVar2.f10538a = cVar3;
                        iVar.f10525e = lVar;
                        d0Var.U(959240076);
                        d0Var.q(false);
                        x.j jVar111 = lVar2.f10539b;
                        k1.z zVar113 = jVar111.f10527b;
                        n0.o oVar113 = iVar.f10523c;
                        v4.d.m(oVar113, "<this>");
                        v4.d.m(zVar113, "textStyle");
                        n0.o oVarC110 = oVar2.c(j7.h.m(oVar113, androidx.compose.ui.platform.t.M, new x.f(jVar111.f10529d, Integer.MAX_VALUE, zVar113)).c(iVar.f10524d).c(iVar.f10525e));
                        d0Var.U(544976794);
                        bVar2 = (w1.b) d0Var.k(t2Var110);
                        iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                        h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                        oVarR = j7.h.r(d0Var, oVarC110);
                        g1.m.f4551k.getClass();
                        kVar = g1.l.f4535b;
                        d0Var.U(1405779621);
                        if (!(d0Var.f2429a instanceof c0.e)) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(new x.c(kVar));
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                        c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                        c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                        c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                        c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                        d0Var.q(true);
                        d0Var.q(false);
                        d0Var.q(false);
                        oVar3 = oVar2;
                        i30 = i29;
                        zVar3 = zVar2;
                        cVar4 = cVar3;
                        i31 = i28;
                        i32 = i20;
                        z9 = z8;
                    } else {
                        lVar = n0.l.f6638s;
                        if (i33 != 0) {
                            oVar2 = lVar;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i15 != 0) {
                            zVar2 = k1.z.f5892d;
                        } else {
                            zVar2 = zVar;
                        }
                        if (i17 != 0) {
                            cVar3 = x.a.f10500s;
                        } else {
                            cVar3 = cVar2;
                        }
                        if (i19 != 0) {
                            i20 = 1;
                        }
                        if (i22 != 0) {
                            z8 = true;
                        }
                        if (i24 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i10;
                        }
                        if (i26 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i11;
                        }
                        q4.a.J0(i29, i28);
                        a2.a.v(d0Var.k(y.b.f10689a));
                        t2 t2Var111 = androidx.compose.ui.platform.f1.f973e;
                        bVar = (w1.b) d0Var.k(t2Var111);
                        dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                        d0Var.U(959238681);
                        d0Var.q(false);
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == c0.l.f2533s) {
                            objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        iVar = (x.i) objA;
                        lVar2 = iVar.f10521a;
                        if (!d0Var.L) {
                            jVar = lVar2.f10539b;
                            v4.d.m(jVar, "current");
                            v4.d.m(zVar2, "style");
                            v4.d.m(bVar, "density");
                            v4.d.m(dVar, "fontFamilyResolver");
                            if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            } else {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            }
                            if (lVar2.f10539b != jVar) {
                                lVar2.f10542e.a(y6.l.f10897a);
                                lVar2.f10539b = jVar;
                                iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                            }
                        }
                        lVar2.getClass();
                        v4.d.m(cVar3, "<set-?>");
                        lVar2.f10538a = cVar3;
                        iVar.f10525e = lVar;
                        d0Var.U(959240076);
                        d0Var.q(false);
                        x.j jVar112 = lVar2.f10539b;
                        k1.z zVar114 = jVar112.f10527b;
                        n0.o oVar114 = iVar.f10523c;
                        v4.d.m(oVar114, "<this>");
                        v4.d.m(zVar114, "textStyle");
                        n0.o oVarC111 = oVar2.c(j7.h.m(oVar114, androidx.compose.ui.platform.t.M, new x.f(jVar112.f10529d, Integer.MAX_VALUE, zVar114)).c(iVar.f10524d).c(iVar.f10525e));
                        d0Var.U(544976794);
                        bVar2 = (w1.b) d0Var.k(t2Var111);
                        iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                        h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                        oVarR = j7.h.r(d0Var, oVarC111);
                        g1.m.f4551k.getClass();
                        kVar = g1.l.f4535b;
                        d0Var.U(1405779621);
                        if (!(d0Var.f2429a instanceof c0.e)) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(new x.c(kVar));
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                        c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                        c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                        c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                        c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                        d0Var.q(true);
                        d0Var.q(false);
                        d0Var.q(false);
                        oVar3 = oVar2;
                        i30 = i29;
                        zVar3 = zVar2;
                        cVar4 = cVar3;
                        i31 = i28;
                        i32 = i20;
                        z9 = z8;
                    }
                    u1VarS = d0Var.s();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
                }
                i14 |= 196608;
                z8 = z;
                i24 = i13 & 64;
                if (i24 != 0) {
                    i14 |= 1572864;
                } else if ((i12 & 3670016) == 0) {
                    if (d0Var.c(i10)) {
                        i25 = 1048576;
                    } else {
                        i25 = 524288;
                    }
                    i14 |= i25;
                }
                i26 = i13 & 128;
                if (i26 != 0) {
                    i14 |= 12582912;
                } else if ((i12 & 29360128) == 0) {
                    if (d0Var.c(i11)) {
                        i27 = 8388608;
                    } else {
                        i27 = 4194304;
                    }
                    i14 |= i27;
                }
                if ((i14 & 23967451) == 4793490) {
                    lVar = n0.l.f6638s;
                    if (i33 != 0) {
                        oVar2 = lVar;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i15 != 0) {
                        zVar2 = k1.z.f5892d;
                    } else {
                        zVar2 = zVar;
                    }
                    if (i17 != 0) {
                        cVar3 = x.a.f10500s;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i19 != 0) {
                        i20 = 1;
                    }
                    if (i22 != 0) {
                        z8 = true;
                    }
                    if (i24 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i10;
                    }
                    if (i26 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i11;
                    }
                    q4.a.J0(i29, i28);
                    a2.a.v(d0Var.k(y.b.f10689a));
                    t2 t2Var112 = androidx.compose.ui.platform.f1.f973e;
                    bVar = (w1.b) d0Var.k(t2Var112);
                    dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                    d0Var.U(959238681);
                    d0Var.q(false);
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    if (objA == c0.l.f2533s) {
                        objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    iVar = (x.i) objA;
                    lVar2 = iVar.f10521a;
                    if (!d0Var.L) {
                        jVar = lVar2.f10539b;
                        v4.d.m(jVar, "current");
                        v4.d.m(zVar2, "style");
                        v4.d.m(bVar, "density");
                        v4.d.m(dVar, "fontFamilyResolver");
                        if (v4.d.c(jVar.f10526a.f5765s, str)) {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        } else {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        }
                        if (lVar2.f10539b != jVar) {
                            lVar2.f10542e.a(y6.l.f10897a);
                            lVar2.f10539b = jVar;
                            iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                        }
                    }
                    lVar2.getClass();
                    v4.d.m(cVar3, "<set-?>");
                    lVar2.f10538a = cVar3;
                    iVar.f10525e = lVar;
                    d0Var.U(959240076);
                    d0Var.q(false);
                    x.j jVar113 = lVar2.f10539b;
                    k1.z zVar115 = jVar113.f10527b;
                    n0.o oVar115 = iVar.f10523c;
                    v4.d.m(oVar115, "<this>");
                    v4.d.m(zVar115, "textStyle");
                    n0.o oVarC112 = oVar2.c(j7.h.m(oVar115, androidx.compose.ui.platform.t.M, new x.f(jVar113.f10529d, Integer.MAX_VALUE, zVar115)).c(iVar.f10524d).c(iVar.f10525e));
                    d0Var.U(544976794);
                    bVar2 = (w1.b) d0Var.k(t2Var112);
                    iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                    h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                    oVarR = j7.h.r(d0Var, oVarC112);
                    g1.m.f4551k.getClass();
                    kVar = g1.l.f4535b;
                    d0Var.U(1405779621);
                    if (!(d0Var.f2429a instanceof c0.e)) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(new x.c(kVar));
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                    c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                    c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                    c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                    c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                    d0Var.q(true);
                    d0Var.q(false);
                    d0Var.q(false);
                    oVar3 = oVar2;
                    i30 = i29;
                    zVar3 = zVar2;
                    cVar4 = cVar3;
                    i31 = i28;
                    i32 = i20;
                    z9 = z8;
                } else {
                    lVar = n0.l.f6638s;
                    if (i33 != 0) {
                        oVar2 = lVar;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i15 != 0) {
                        zVar2 = k1.z.f5892d;
                    } else {
                        zVar2 = zVar;
                    }
                    if (i17 != 0) {
                        cVar3 = x.a.f10500s;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i19 != 0) {
                        i20 = 1;
                    }
                    if (i22 != 0) {
                        z8 = true;
                    }
                    if (i24 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i10;
                    }
                    if (i26 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i11;
                    }
                    q4.a.J0(i29, i28);
                    a2.a.v(d0Var.k(y.b.f10689a));
                    t2 t2Var113 = androidx.compose.ui.platform.f1.f973e;
                    bVar = (w1.b) d0Var.k(t2Var113);
                    dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                    d0Var.U(959238681);
                    d0Var.q(false);
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    if (objA == c0.l.f2533s) {
                        objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    iVar = (x.i) objA;
                    lVar2 = iVar.f10521a;
                    if (!d0Var.L) {
                        jVar = lVar2.f10539b;
                        v4.d.m(jVar, "current");
                        v4.d.m(zVar2, "style");
                        v4.d.m(bVar, "density");
                        v4.d.m(dVar, "fontFamilyResolver");
                        if (v4.d.c(jVar.f10526a.f5765s, str)) {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        } else {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        }
                        if (lVar2.f10539b != jVar) {
                            lVar2.f10542e.a(y6.l.f10897a);
                            lVar2.f10539b = jVar;
                            iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                        }
                    }
                    lVar2.getClass();
                    v4.d.m(cVar3, "<set-?>");
                    lVar2.f10538a = cVar3;
                    iVar.f10525e = lVar;
                    d0Var.U(959240076);
                    d0Var.q(false);
                    x.j jVar114 = lVar2.f10539b;
                    k1.z zVar116 = jVar114.f10527b;
                    n0.o oVar116 = iVar.f10523c;
                    v4.d.m(oVar116, "<this>");
                    v4.d.m(zVar116, "textStyle");
                    n0.o oVarC113 = oVar2.c(j7.h.m(oVar116, androidx.compose.ui.platform.t.M, new x.f(jVar114.f10529d, Integer.MAX_VALUE, zVar116)).c(iVar.f10524d).c(iVar.f10525e));
                    d0Var.U(544976794);
                    bVar2 = (w1.b) d0Var.k(t2Var113);
                    iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                    h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                    oVarR = j7.h.r(d0Var, oVarC113);
                    g1.m.f4551k.getClass();
                    kVar = g1.l.f4535b;
                    d0Var.U(1405779621);
                    if (!(d0Var.f2429a instanceof c0.e)) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(new x.c(kVar));
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                    c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                    c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                    c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                    c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                    d0Var.q(true);
                    d0Var.q(false);
                    d0Var.q(false);
                    oVar3 = oVar2;
                    i30 = i29;
                    zVar3 = zVar2;
                    cVar4 = cVar3;
                    i31 = i28;
                    i32 = i20;
                    z9 = z8;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
            }
            i14 |= 3072;
            cVar2 = cVar;
            i19 = i13 & 16;
            if (i19 != 0) {
                if ((57344 & i12) == 0) {
                    i20 = i9;
                    if (d0Var.c(i20)) {
                        i21 = 16384;
                    } else {
                        i21 = 8192;
                    }
                    i14 |= i21;
                }
                i22 = i13 & 32;
                if (i22 != 0) {
                    if ((458752 & i12) == 0) {
                        z8 = z;
                        if (d0Var.f(z8)) {
                            i23 = 131072;
                        } else {
                            i23 = 65536;
                        }
                        i14 |= i23;
                    }
                    i24 = i13 & 64;
                    if (i24 != 0) {
                        i14 |= 1572864;
                    } else if ((i12 & 3670016) == 0) {
                        if (d0Var.c(i10)) {
                            i25 = 1048576;
                        } else {
                            i25 = 524288;
                        }
                        i14 |= i25;
                    }
                    i26 = i13 & 128;
                    if (i26 != 0) {
                        i14 |= 12582912;
                    } else if ((i12 & 29360128) == 0) {
                        if (d0Var.c(i11)) {
                            i27 = 8388608;
                        } else {
                            i27 = 4194304;
                        }
                        i14 |= i27;
                    }
                    if ((i14 & 23967451) == 4793490) {
                        lVar = n0.l.f6638s;
                        if (i33 != 0) {
                            oVar2 = lVar;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i15 != 0) {
                            zVar2 = k1.z.f5892d;
                        } else {
                            zVar2 = zVar;
                        }
                        if (i17 != 0) {
                            cVar3 = x.a.f10500s;
                        } else {
                            cVar3 = cVar2;
                        }
                        if (i19 != 0) {
                            i20 = 1;
                        }
                        if (i22 != 0) {
                            z8 = true;
                        }
                        if (i24 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i10;
                        }
                        if (i26 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i11;
                        }
                        q4.a.J0(i29, i28);
                        a2.a.v(d0Var.k(y.b.f10689a));
                        t2 t2Var114 = androidx.compose.ui.platform.f1.f973e;
                        bVar = (w1.b) d0Var.k(t2Var114);
                        dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                        d0Var.U(959238681);
                        d0Var.q(false);
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == c0.l.f2533s) {
                            objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        iVar = (x.i) objA;
                        lVar2 = iVar.f10521a;
                        if (!d0Var.L) {
                            jVar = lVar2.f10539b;
                            v4.d.m(jVar, "current");
                            v4.d.m(zVar2, "style");
                            v4.d.m(bVar, "density");
                            v4.d.m(dVar, "fontFamilyResolver");
                            if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            } else {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            }
                            if (lVar2.f10539b != jVar) {
                                lVar2.f10542e.a(y6.l.f10897a);
                                lVar2.f10539b = jVar;
                                iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                            }
                        }
                        lVar2.getClass();
                        v4.d.m(cVar3, "<set-?>");
                        lVar2.f10538a = cVar3;
                        iVar.f10525e = lVar;
                        d0Var.U(959240076);
                        d0Var.q(false);
                        x.j jVar115 = lVar2.f10539b;
                        k1.z zVar117 = jVar115.f10527b;
                        n0.o oVar117 = iVar.f10523c;
                        v4.d.m(oVar117, "<this>");
                        v4.d.m(zVar117, "textStyle");
                        n0.o oVarC114 = oVar2.c(j7.h.m(oVar117, androidx.compose.ui.platform.t.M, new x.f(jVar115.f10529d, Integer.MAX_VALUE, zVar117)).c(iVar.f10524d).c(iVar.f10525e));
                        d0Var.U(544976794);
                        bVar2 = (w1.b) d0Var.k(t2Var114);
                        iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                        h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                        oVarR = j7.h.r(d0Var, oVarC114);
                        g1.m.f4551k.getClass();
                        kVar = g1.l.f4535b;
                        d0Var.U(1405779621);
                        if (!(d0Var.f2429a instanceof c0.e)) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(new x.c(kVar));
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                        c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                        c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                        c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                        c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                        d0Var.q(true);
                        d0Var.q(false);
                        d0Var.q(false);
                        oVar3 = oVar2;
                        i30 = i29;
                        zVar3 = zVar2;
                        cVar4 = cVar3;
                        i31 = i28;
                        i32 = i20;
                        z9 = z8;
                    } else {
                        lVar = n0.l.f6638s;
                        if (i33 != 0) {
                            oVar2 = lVar;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i15 != 0) {
                            zVar2 = k1.z.f5892d;
                        } else {
                            zVar2 = zVar;
                        }
                        if (i17 != 0) {
                            cVar3 = x.a.f10500s;
                        } else {
                            cVar3 = cVar2;
                        }
                        if (i19 != 0) {
                            i20 = 1;
                        }
                        if (i22 != 0) {
                            z8 = true;
                        }
                        if (i24 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i10;
                        }
                        if (i26 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i11;
                        }
                        q4.a.J0(i29, i28);
                        a2.a.v(d0Var.k(y.b.f10689a));
                        t2 t2Var115 = androidx.compose.ui.platform.f1.f973e;
                        bVar = (w1.b) d0Var.k(t2Var115);
                        dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                        d0Var.U(959238681);
                        d0Var.q(false);
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == c0.l.f2533s) {
                            objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        iVar = (x.i) objA;
                        lVar2 = iVar.f10521a;
                        if (!d0Var.L) {
                            jVar = lVar2.f10539b;
                            v4.d.m(jVar, "current");
                            v4.d.m(zVar2, "style");
                            v4.d.m(bVar, "density");
                            v4.d.m(dVar, "fontFamilyResolver");
                            if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            } else {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            }
                            if (lVar2.f10539b != jVar) {
                                lVar2.f10542e.a(y6.l.f10897a);
                                lVar2.f10539b = jVar;
                                iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                            }
                        }
                        lVar2.getClass();
                        v4.d.m(cVar3, "<set-?>");
                        lVar2.f10538a = cVar3;
                        iVar.f10525e = lVar;
                        d0Var.U(959240076);
                        d0Var.q(false);
                        x.j jVar116 = lVar2.f10539b;
                        k1.z zVar118 = jVar116.f10527b;
                        n0.o oVar118 = iVar.f10523c;
                        v4.d.m(oVar118, "<this>");
                        v4.d.m(zVar118, "textStyle");
                        n0.o oVarC115 = oVar2.c(j7.h.m(oVar118, androidx.compose.ui.platform.t.M, new x.f(jVar116.f10529d, Integer.MAX_VALUE, zVar118)).c(iVar.f10524d).c(iVar.f10525e));
                        d0Var.U(544976794);
                        bVar2 = (w1.b) d0Var.k(t2Var115);
                        iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                        h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                        oVarR = j7.h.r(d0Var, oVarC115);
                        g1.m.f4551k.getClass();
                        kVar = g1.l.f4535b;
                        d0Var.U(1405779621);
                        if (!(d0Var.f2429a instanceof c0.e)) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(new x.c(kVar));
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                        c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                        c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                        c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                        c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                        d0Var.q(true);
                        d0Var.q(false);
                        d0Var.q(false);
                        oVar3 = oVar2;
                        i30 = i29;
                        zVar3 = zVar2;
                        cVar4 = cVar3;
                        i31 = i28;
                        i32 = i20;
                        z9 = z8;
                    }
                    u1VarS = d0Var.s();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
                }
                i14 |= 196608;
                z8 = z;
                i24 = i13 & 64;
                if (i24 != 0) {
                    i14 |= 1572864;
                } else if ((i12 & 3670016) == 0) {
                    if (d0Var.c(i10)) {
                        i25 = 1048576;
                    } else {
                        i25 = 524288;
                    }
                    i14 |= i25;
                }
                i26 = i13 & 128;
                if (i26 != 0) {
                    i14 |= 12582912;
                } else if ((i12 & 29360128) == 0) {
                    if (d0Var.c(i11)) {
                        i27 = 8388608;
                    } else {
                        i27 = 4194304;
                    }
                    i14 |= i27;
                }
                if ((i14 & 23967451) == 4793490) {
                    lVar = n0.l.f6638s;
                    if (i33 != 0) {
                        oVar2 = lVar;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i15 != 0) {
                        zVar2 = k1.z.f5892d;
                    } else {
                        zVar2 = zVar;
                    }
                    if (i17 != 0) {
                        cVar3 = x.a.f10500s;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i19 != 0) {
                        i20 = 1;
                    }
                    if (i22 != 0) {
                        z8 = true;
                    }
                    if (i24 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i10;
                    }
                    if (i26 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i11;
                    }
                    q4.a.J0(i29, i28);
                    a2.a.v(d0Var.k(y.b.f10689a));
                    t2 t2Var116 = androidx.compose.ui.platform.f1.f973e;
                    bVar = (w1.b) d0Var.k(t2Var116);
                    dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                    d0Var.U(959238681);
                    d0Var.q(false);
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    if (objA == c0.l.f2533s) {
                        objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    iVar = (x.i) objA;
                    lVar2 = iVar.f10521a;
                    if (!d0Var.L) {
                        jVar = lVar2.f10539b;
                        v4.d.m(jVar, "current");
                        v4.d.m(zVar2, "style");
                        v4.d.m(bVar, "density");
                        v4.d.m(dVar, "fontFamilyResolver");
                        if (v4.d.c(jVar.f10526a.f5765s, str)) {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        } else {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        }
                        if (lVar2.f10539b != jVar) {
                            lVar2.f10542e.a(y6.l.f10897a);
                            lVar2.f10539b = jVar;
                            iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                        }
                    }
                    lVar2.getClass();
                    v4.d.m(cVar3, "<set-?>");
                    lVar2.f10538a = cVar3;
                    iVar.f10525e = lVar;
                    d0Var.U(959240076);
                    d0Var.q(false);
                    x.j jVar117 = lVar2.f10539b;
                    k1.z zVar119 = jVar117.f10527b;
                    n0.o oVar119 = iVar.f10523c;
                    v4.d.m(oVar119, "<this>");
                    v4.d.m(zVar119, "textStyle");
                    n0.o oVarC116 = oVar2.c(j7.h.m(oVar119, androidx.compose.ui.platform.t.M, new x.f(jVar117.f10529d, Integer.MAX_VALUE, zVar119)).c(iVar.f10524d).c(iVar.f10525e));
                    d0Var.U(544976794);
                    bVar2 = (w1.b) d0Var.k(t2Var116);
                    iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                    h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                    oVarR = j7.h.r(d0Var, oVarC116);
                    g1.m.f4551k.getClass();
                    kVar = g1.l.f4535b;
                    d0Var.U(1405779621);
                    if (!(d0Var.f2429a instanceof c0.e)) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(new x.c(kVar));
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                    c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                    c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                    c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                    c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                    d0Var.q(true);
                    d0Var.q(false);
                    d0Var.q(false);
                    oVar3 = oVar2;
                    i30 = i29;
                    zVar3 = zVar2;
                    cVar4 = cVar3;
                    i31 = i28;
                    i32 = i20;
                    z9 = z8;
                } else {
                    lVar = n0.l.f6638s;
                    if (i33 != 0) {
                        oVar2 = lVar;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i15 != 0) {
                        zVar2 = k1.z.f5892d;
                    } else {
                        zVar2 = zVar;
                    }
                    if (i17 != 0) {
                        cVar3 = x.a.f10500s;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i19 != 0) {
                        i20 = 1;
                    }
                    if (i22 != 0) {
                        z8 = true;
                    }
                    if (i24 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i10;
                    }
                    if (i26 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i11;
                    }
                    q4.a.J0(i29, i28);
                    a2.a.v(d0Var.k(y.b.f10689a));
                    t2 t2Var117 = androidx.compose.ui.platform.f1.f973e;
                    bVar = (w1.b) d0Var.k(t2Var117);
                    dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                    d0Var.U(959238681);
                    d0Var.q(false);
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    if (objA == c0.l.f2533s) {
                        objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    iVar = (x.i) objA;
                    lVar2 = iVar.f10521a;
                    if (!d0Var.L) {
                        jVar = lVar2.f10539b;
                        v4.d.m(jVar, "current");
                        v4.d.m(zVar2, "style");
                        v4.d.m(bVar, "density");
                        v4.d.m(dVar, "fontFamilyResolver");
                        if (v4.d.c(jVar.f10526a.f5765s, str)) {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        } else {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        }
                        if (lVar2.f10539b != jVar) {
                            lVar2.f10542e.a(y6.l.f10897a);
                            lVar2.f10539b = jVar;
                            iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                        }
                    }
                    lVar2.getClass();
                    v4.d.m(cVar3, "<set-?>");
                    lVar2.f10538a = cVar3;
                    iVar.f10525e = lVar;
                    d0Var.U(959240076);
                    d0Var.q(false);
                    x.j jVar118 = lVar2.f10539b;
                    k1.z zVar1110 = jVar118.f10527b;
                    n0.o oVar1110 = iVar.f10523c;
                    v4.d.m(oVar1110, "<this>");
                    v4.d.m(zVar1110, "textStyle");
                    n0.o oVarC117 = oVar2.c(j7.h.m(oVar1110, androidx.compose.ui.platform.t.M, new x.f(jVar118.f10529d, Integer.MAX_VALUE, zVar1110)).c(iVar.f10524d).c(iVar.f10525e));
                    d0Var.U(544976794);
                    bVar2 = (w1.b) d0Var.k(t2Var117);
                    iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                    h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                    oVarR = j7.h.r(d0Var, oVarC117);
                    g1.m.f4551k.getClass();
                    kVar = g1.l.f4535b;
                    d0Var.U(1405779621);
                    if (!(d0Var.f2429a instanceof c0.e)) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(new x.c(kVar));
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                    c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                    c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                    c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                    c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                    d0Var.q(true);
                    d0Var.q(false);
                    d0Var.q(false);
                    oVar3 = oVar2;
                    i30 = i29;
                    zVar3 = zVar2;
                    cVar4 = cVar3;
                    i31 = i28;
                    i32 = i20;
                    z9 = z8;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
            }
            i14 |= 24576;
            i20 = i9;
            i22 = i13 & 32;
            if (i22 != 0) {
                if ((458752 & i12) == 0) {
                    z8 = z;
                    if (d0Var.f(z8)) {
                        i23 = 131072;
                    } else {
                        i23 = 65536;
                    }
                    i14 |= i23;
                }
                i24 = i13 & 64;
                if (i24 != 0) {
                    i14 |= 1572864;
                } else if ((i12 & 3670016) == 0) {
                    if (d0Var.c(i10)) {
                        i25 = 1048576;
                    } else {
                        i25 = 524288;
                    }
                    i14 |= i25;
                }
                i26 = i13 & 128;
                if (i26 != 0) {
                    i14 |= 12582912;
                } else if ((i12 & 29360128) == 0) {
                    if (d0Var.c(i11)) {
                        i27 = 8388608;
                    } else {
                        i27 = 4194304;
                    }
                    i14 |= i27;
                }
                if ((i14 & 23967451) == 4793490) {
                    lVar = n0.l.f6638s;
                    if (i33 != 0) {
                        oVar2 = lVar;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i15 != 0) {
                        zVar2 = k1.z.f5892d;
                    } else {
                        zVar2 = zVar;
                    }
                    if (i17 != 0) {
                        cVar3 = x.a.f10500s;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i19 != 0) {
                        i20 = 1;
                    }
                    if (i22 != 0) {
                        z8 = true;
                    }
                    if (i24 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i10;
                    }
                    if (i26 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i11;
                    }
                    q4.a.J0(i29, i28);
                    a2.a.v(d0Var.k(y.b.f10689a));
                    t2 t2Var118 = androidx.compose.ui.platform.f1.f973e;
                    bVar = (w1.b) d0Var.k(t2Var118);
                    dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                    d0Var.U(959238681);
                    d0Var.q(false);
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    if (objA == c0.l.f2533s) {
                        objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    iVar = (x.i) objA;
                    lVar2 = iVar.f10521a;
                    if (!d0Var.L) {
                        jVar = lVar2.f10539b;
                        v4.d.m(jVar, "current");
                        v4.d.m(zVar2, "style");
                        v4.d.m(bVar, "density");
                        v4.d.m(dVar, "fontFamilyResolver");
                        if (v4.d.c(jVar.f10526a.f5765s, str)) {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        } else {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        }
                        if (lVar2.f10539b != jVar) {
                            lVar2.f10542e.a(y6.l.f10897a);
                            lVar2.f10539b = jVar;
                            iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                        }
                    }
                    lVar2.getClass();
                    v4.d.m(cVar3, "<set-?>");
                    lVar2.f10538a = cVar3;
                    iVar.f10525e = lVar;
                    d0Var.U(959240076);
                    d0Var.q(false);
                    x.j jVar119 = lVar2.f10539b;
                    k1.z zVar1111 = jVar119.f10527b;
                    n0.o oVar1111 = iVar.f10523c;
                    v4.d.m(oVar1111, "<this>");
                    v4.d.m(zVar1111, "textStyle");
                    n0.o oVarC118 = oVar2.c(j7.h.m(oVar1111, androidx.compose.ui.platform.t.M, new x.f(jVar119.f10529d, Integer.MAX_VALUE, zVar1111)).c(iVar.f10524d).c(iVar.f10525e));
                    d0Var.U(544976794);
                    bVar2 = (w1.b) d0Var.k(t2Var118);
                    iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                    h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                    oVarR = j7.h.r(d0Var, oVarC118);
                    g1.m.f4551k.getClass();
                    kVar = g1.l.f4535b;
                    d0Var.U(1405779621);
                    if (!(d0Var.f2429a instanceof c0.e)) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(new x.c(kVar));
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                    c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                    c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                    c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                    c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                    d0Var.q(true);
                    d0Var.q(false);
                    d0Var.q(false);
                    oVar3 = oVar2;
                    i30 = i29;
                    zVar3 = zVar2;
                    cVar4 = cVar3;
                    i31 = i28;
                    i32 = i20;
                    z9 = z8;
                } else {
                    lVar = n0.l.f6638s;
                    if (i33 != 0) {
                        oVar2 = lVar;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i15 != 0) {
                        zVar2 = k1.z.f5892d;
                    } else {
                        zVar2 = zVar;
                    }
                    if (i17 != 0) {
                        cVar3 = x.a.f10500s;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i19 != 0) {
                        i20 = 1;
                    }
                    if (i22 != 0) {
                        z8 = true;
                    }
                    if (i24 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i10;
                    }
                    if (i26 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i11;
                    }
                    q4.a.J0(i29, i28);
                    a2.a.v(d0Var.k(y.b.f10689a));
                    t2 t2Var119 = androidx.compose.ui.platform.f1.f973e;
                    bVar = (w1.b) d0Var.k(t2Var119);
                    dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                    d0Var.U(959238681);
                    d0Var.q(false);
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    if (objA == c0.l.f2533s) {
                        objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    iVar = (x.i) objA;
                    lVar2 = iVar.f10521a;
                    if (!d0Var.L) {
                        jVar = lVar2.f10539b;
                        v4.d.m(jVar, "current");
                        v4.d.m(zVar2, "style");
                        v4.d.m(bVar, "density");
                        v4.d.m(dVar, "fontFamilyResolver");
                        if (v4.d.c(jVar.f10526a.f5765s, str)) {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        } else {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        }
                        if (lVar2.f10539b != jVar) {
                            lVar2.f10542e.a(y6.l.f10897a);
                            lVar2.f10539b = jVar;
                            iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                        }
                    }
                    lVar2.getClass();
                    v4.d.m(cVar3, "<set-?>");
                    lVar2.f10538a = cVar3;
                    iVar.f10525e = lVar;
                    d0Var.U(959240076);
                    d0Var.q(false);
                    x.j jVar1110 = lVar2.f10539b;
                    k1.z zVar1112 = jVar1110.f10527b;
                    n0.o oVar1112 = iVar.f10523c;
                    v4.d.m(oVar1112, "<this>");
                    v4.d.m(zVar1112, "textStyle");
                    n0.o oVarC119 = oVar2.c(j7.h.m(oVar1112, androidx.compose.ui.platform.t.M, new x.f(jVar1110.f10529d, Integer.MAX_VALUE, zVar1112)).c(iVar.f10524d).c(iVar.f10525e));
                    d0Var.U(544976794);
                    bVar2 = (w1.b) d0Var.k(t2Var119);
                    iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                    h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                    oVarR = j7.h.r(d0Var, oVarC119);
                    g1.m.f4551k.getClass();
                    kVar = g1.l.f4535b;
                    d0Var.U(1405779621);
                    if (!(d0Var.f2429a instanceof c0.e)) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(new x.c(kVar));
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                    c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                    c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                    c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                    c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                    d0Var.q(true);
                    d0Var.q(false);
                    d0Var.q(false);
                    oVar3 = oVar2;
                    i30 = i29;
                    zVar3 = zVar2;
                    cVar4 = cVar3;
                    i31 = i28;
                    i32 = i20;
                    z9 = z8;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
            }
            i14 |= 196608;
            z8 = z;
            i24 = i13 & 64;
            if (i24 != 0) {
                i14 |= 1572864;
            } else if ((i12 & 3670016) == 0) {
                if (d0Var.c(i10)) {
                    i25 = 1048576;
                } else {
                    i25 = 524288;
                }
                i14 |= i25;
            }
            i26 = i13 & 128;
            if (i26 != 0) {
                i14 |= 12582912;
            } else if ((i12 & 29360128) == 0) {
                if (d0Var.c(i11)) {
                    i27 = 8388608;
                } else {
                    i27 = 4194304;
                }
                i14 |= i27;
            }
            if ((i14 & 23967451) == 4793490) {
                lVar = n0.l.f6638s;
                if (i33 != 0) {
                    oVar2 = lVar;
                } else {
                    oVar2 = oVar;
                }
                if (i15 != 0) {
                    zVar2 = k1.z.f5892d;
                } else {
                    zVar2 = zVar;
                }
                if (i17 != 0) {
                    cVar3 = x.a.f10500s;
                } else {
                    cVar3 = cVar2;
                }
                if (i19 != 0) {
                    i20 = 1;
                }
                if (i22 != 0) {
                    z8 = true;
                }
                if (i24 != 0) {
                    i28 = Integer.MAX_VALUE;
                } else {
                    i28 = i10;
                }
                if (i26 != 0) {
                    i29 = 1;
                } else {
                    i29 = i11;
                }
                q4.a.J0(i29, i28);
                a2.a.v(d0Var.k(y.b.f10689a));
                t2 t2Var1110 = androidx.compose.ui.platform.f1.f973e;
                bVar = (w1.b) d0Var.k(t2Var1110);
                dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                d0Var.U(959238681);
                d0Var.q(false);
                d0Var.U(-492369756);
                objA = d0Var.A();
                if (objA == c0.l.f2533s) {
                    objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                iVar = (x.i) objA;
                lVar2 = iVar.f10521a;
                if (!d0Var.L) {
                    jVar = lVar2.f10539b;
                    v4.d.m(jVar, "current");
                    v4.d.m(zVar2, "style");
                    v4.d.m(bVar, "density");
                    v4.d.m(dVar, "fontFamilyResolver");
                    if (v4.d.c(jVar.f10526a.f5765s, str)) {
                        jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                    } else {
                        jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                    }
                    if (lVar2.f10539b != jVar) {
                        lVar2.f10542e.a(y6.l.f10897a);
                        lVar2.f10539b = jVar;
                        iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                    }
                }
                lVar2.getClass();
                v4.d.m(cVar3, "<set-?>");
                lVar2.f10538a = cVar3;
                iVar.f10525e = lVar;
                d0Var.U(959240076);
                d0Var.q(false);
                x.j jVar1111 = lVar2.f10539b;
                k1.z zVar1113 = jVar1111.f10527b;
                n0.o oVar1113 = iVar.f10523c;
                v4.d.m(oVar1113, "<this>");
                v4.d.m(zVar1113, "textStyle");
                n0.o oVarC1110 = oVar2.c(j7.h.m(oVar1113, androidx.compose.ui.platform.t.M, new x.f(jVar1111.f10529d, Integer.MAX_VALUE, zVar1113)).c(iVar.f10524d).c(iVar.f10525e));
                d0Var.U(544976794);
                bVar2 = (w1.b) d0Var.k(t2Var1110);
                iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                oVarR = j7.h.r(d0Var, oVarC1110);
                g1.m.f4551k.getClass();
                kVar = g1.l.f4535b;
                d0Var.U(1405779621);
                if (!(d0Var.f2429a instanceof c0.e)) {
                    c0.e0.w();
                    throw null;
                }
                d0Var.W();
                if (d0Var.L) {
                    d0Var.l(new x.c(kVar));
                } else {
                    d0Var.g0();
                }
                c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                d0Var.q(true);
                d0Var.q(false);
                d0Var.q(false);
                oVar3 = oVar2;
                i30 = i29;
                zVar3 = zVar2;
                cVar4 = cVar3;
                i31 = i28;
                i32 = i20;
                z9 = z8;
            } else {
                lVar = n0.l.f6638s;
                if (i33 != 0) {
                    oVar2 = lVar;
                } else {
                    oVar2 = oVar;
                }
                if (i15 != 0) {
                    zVar2 = k1.z.f5892d;
                } else {
                    zVar2 = zVar;
                }
                if (i17 != 0) {
                    cVar3 = x.a.f10500s;
                } else {
                    cVar3 = cVar2;
                }
                if (i19 != 0) {
                    i20 = 1;
                }
                if (i22 != 0) {
                    z8 = true;
                }
                if (i24 != 0) {
                    i28 = Integer.MAX_VALUE;
                } else {
                    i28 = i10;
                }
                if (i26 != 0) {
                    i29 = 1;
                } else {
                    i29 = i11;
                }
                q4.a.J0(i29, i28);
                a2.a.v(d0Var.k(y.b.f10689a));
                t2 t2Var1111 = androidx.compose.ui.platform.f1.f973e;
                bVar = (w1.b) d0Var.k(t2Var1111);
                dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                d0Var.U(959238681);
                d0Var.q(false);
                d0Var.U(-492369756);
                objA = d0Var.A();
                if (objA == c0.l.f2533s) {
                    objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                iVar = (x.i) objA;
                lVar2 = iVar.f10521a;
                if (!d0Var.L) {
                    jVar = lVar2.f10539b;
                    v4.d.m(jVar, "current");
                    v4.d.m(zVar2, "style");
                    v4.d.m(bVar, "density");
                    v4.d.m(dVar, "fontFamilyResolver");
                    if (v4.d.c(jVar.f10526a.f5765s, str)) {
                        jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                    } else {
                        jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                    }
                    if (lVar2.f10539b != jVar) {
                        lVar2.f10542e.a(y6.l.f10897a);
                        lVar2.f10539b = jVar;
                        iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                    }
                }
                lVar2.getClass();
                v4.d.m(cVar3, "<set-?>");
                lVar2.f10538a = cVar3;
                iVar.f10525e = lVar;
                d0Var.U(959240076);
                d0Var.q(false);
                x.j jVar1112 = lVar2.f10539b;
                k1.z zVar1114 = jVar1112.f10527b;
                n0.o oVar1114 = iVar.f10523c;
                v4.d.m(oVar1114, "<this>");
                v4.d.m(zVar1114, "textStyle");
                n0.o oVarC1111 = oVar2.c(j7.h.m(oVar1114, androidx.compose.ui.platform.t.M, new x.f(jVar1112.f10529d, Integer.MAX_VALUE, zVar1114)).c(iVar.f10524d).c(iVar.f10525e));
                d0Var.U(544976794);
                bVar2 = (w1.b) d0Var.k(t2Var1111);
                iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                oVarR = j7.h.r(d0Var, oVarC1111);
                g1.m.f4551k.getClass();
                kVar = g1.l.f4535b;
                d0Var.U(1405779621);
                if (!(d0Var.f2429a instanceof c0.e)) {
                    c0.e0.w();
                    throw null;
                }
                d0Var.W();
                if (d0Var.L) {
                    d0Var.l(new x.c(kVar));
                } else {
                    d0Var.g0();
                }
                c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                d0Var.q(true);
                d0Var.q(false);
                d0Var.q(false);
                oVar3 = oVar2;
                i30 = i29;
                zVar3 = zVar2;
                cVar4 = cVar3;
                i31 = i28;
                i32 = i20;
                z9 = z8;
            }
            u1VarS = d0Var.s();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
        }
        i14 |= 48;
        i15 = i13 & 4;
        if (i15 != 0) {
            if ((i12 & 896) == 0) {
                if (d0Var.e(zVar)) {
                    i16 = 256;
                } else {
                    i16 = 128;
                }
                i14 |= i16;
            }
            i17 = i13 & 8;
            if (i17 != 0) {
                if ((i12 & 7168) == 0) {
                    cVar2 = cVar;
                    if (d0Var.g(cVar2)) {
                        i18 = 2048;
                    } else {
                        i18 = 1024;
                    }
                    i14 |= i18;
                }
                i19 = i13 & 16;
                if (i19 != 0) {
                    if ((57344 & i12) == 0) {
                        i20 = i9;
                        if (d0Var.c(i20)) {
                            i21 = 16384;
                        } else {
                            i21 = 8192;
                        }
                        i14 |= i21;
                    }
                    i22 = i13 & 32;
                    if (i22 != 0) {
                        if ((458752 & i12) == 0) {
                            z8 = z;
                            if (d0Var.f(z8)) {
                                i23 = 131072;
                            } else {
                                i23 = 65536;
                            }
                            i14 |= i23;
                        }
                        i24 = i13 & 64;
                        if (i24 != 0) {
                            i14 |= 1572864;
                        } else if ((i12 & 3670016) == 0) {
                            if (d0Var.c(i10)) {
                                i25 = 1048576;
                            } else {
                                i25 = 524288;
                            }
                            i14 |= i25;
                        }
                        i26 = i13 & 128;
                        if (i26 != 0) {
                            i14 |= 12582912;
                        } else if ((i12 & 29360128) == 0) {
                            if (d0Var.c(i11)) {
                                i27 = 8388608;
                            } else {
                                i27 = 4194304;
                            }
                            i14 |= i27;
                        }
                        if ((i14 & 23967451) == 4793490) {
                            lVar = n0.l.f6638s;
                            if (i33 != 0) {
                                oVar2 = lVar;
                            } else {
                                oVar2 = oVar;
                            }
                            if (i15 != 0) {
                                zVar2 = k1.z.f5892d;
                            } else {
                                zVar2 = zVar;
                            }
                            if (i17 != 0) {
                                cVar3 = x.a.f10500s;
                            } else {
                                cVar3 = cVar2;
                            }
                            if (i19 != 0) {
                                i20 = 1;
                            }
                            if (i22 != 0) {
                                z8 = true;
                            }
                            if (i24 != 0) {
                                i28 = Integer.MAX_VALUE;
                            } else {
                                i28 = i10;
                            }
                            if (i26 != 0) {
                                i29 = 1;
                            } else {
                                i29 = i11;
                            }
                            q4.a.J0(i29, i28);
                            a2.a.v(d0Var.k(y.b.f10689a));
                            t2 t2Var1112 = androidx.compose.ui.platform.f1.f973e;
                            bVar = (w1.b) d0Var.k(t2Var1112);
                            dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                            d0Var.U(959238681);
                            d0Var.q(false);
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == c0.l.f2533s) {
                                objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            iVar = (x.i) objA;
                            lVar2 = iVar.f10521a;
                            if (!d0Var.L) {
                                jVar = lVar2.f10539b;
                                v4.d.m(jVar, "current");
                                v4.d.m(zVar2, "style");
                                v4.d.m(bVar, "density");
                                v4.d.m(dVar, "fontFamilyResolver");
                                if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                    jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                                } else {
                                    jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                                }
                                if (lVar2.f10539b != jVar) {
                                    lVar2.f10542e.a(y6.l.f10897a);
                                    lVar2.f10539b = jVar;
                                    iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                                }
                            }
                            lVar2.getClass();
                            v4.d.m(cVar3, "<set-?>");
                            lVar2.f10538a = cVar3;
                            iVar.f10525e = lVar;
                            d0Var.U(959240076);
                            d0Var.q(false);
                            x.j jVar1113 = lVar2.f10539b;
                            k1.z zVar1115 = jVar1113.f10527b;
                            n0.o oVar1115 = iVar.f10523c;
                            v4.d.m(oVar1115, "<this>");
                            v4.d.m(zVar1115, "textStyle");
                            n0.o oVarC1112 = oVar2.c(j7.h.m(oVar1115, androidx.compose.ui.platform.t.M, new x.f(jVar1113.f10529d, Integer.MAX_VALUE, zVar1115)).c(iVar.f10524d).c(iVar.f10525e));
                            d0Var.U(544976794);
                            bVar2 = (w1.b) d0Var.k(t2Var1112);
                            iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                            h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                            oVarR = j7.h.r(d0Var, oVarC1112);
                            g1.m.f4551k.getClass();
                            kVar = g1.l.f4535b;
                            d0Var.U(1405779621);
                            if (!(d0Var.f2429a instanceof c0.e)) {
                                c0.e0.w();
                                throw null;
                            }
                            d0Var.W();
                            if (d0Var.L) {
                                d0Var.l(new x.c(kVar));
                            } else {
                                d0Var.g0();
                            }
                            c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                            c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                            c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                            c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                            c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                            d0Var.q(true);
                            d0Var.q(false);
                            d0Var.q(false);
                            oVar3 = oVar2;
                            i30 = i29;
                            zVar3 = zVar2;
                            cVar4 = cVar3;
                            i31 = i28;
                            i32 = i20;
                            z9 = z8;
                        } else {
                            lVar = n0.l.f6638s;
                            if (i33 != 0) {
                                oVar2 = lVar;
                            } else {
                                oVar2 = oVar;
                            }
                            if (i15 != 0) {
                                zVar2 = k1.z.f5892d;
                            } else {
                                zVar2 = zVar;
                            }
                            if (i17 != 0) {
                                cVar3 = x.a.f10500s;
                            } else {
                                cVar3 = cVar2;
                            }
                            if (i19 != 0) {
                                i20 = 1;
                            }
                            if (i22 != 0) {
                                z8 = true;
                            }
                            if (i24 != 0) {
                                i28 = Integer.MAX_VALUE;
                            } else {
                                i28 = i10;
                            }
                            if (i26 != 0) {
                                i29 = 1;
                            } else {
                                i29 = i11;
                            }
                            q4.a.J0(i29, i28);
                            a2.a.v(d0Var.k(y.b.f10689a));
                            t2 t2Var1113 = androidx.compose.ui.platform.f1.f973e;
                            bVar = (w1.b) d0Var.k(t2Var1113);
                            dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                            d0Var.U(959238681);
                            d0Var.q(false);
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == c0.l.f2533s) {
                                objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            iVar = (x.i) objA;
                            lVar2 = iVar.f10521a;
                            if (!d0Var.L) {
                                jVar = lVar2.f10539b;
                                v4.d.m(jVar, "current");
                                v4.d.m(zVar2, "style");
                                v4.d.m(bVar, "density");
                                v4.d.m(dVar, "fontFamilyResolver");
                                if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                    jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                                } else {
                                    jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                                }
                                if (lVar2.f10539b != jVar) {
                                    lVar2.f10542e.a(y6.l.f10897a);
                                    lVar2.f10539b = jVar;
                                    iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                                }
                            }
                            lVar2.getClass();
                            v4.d.m(cVar3, "<set-?>");
                            lVar2.f10538a = cVar3;
                            iVar.f10525e = lVar;
                            d0Var.U(959240076);
                            d0Var.q(false);
                            x.j jVar1114 = lVar2.f10539b;
                            k1.z zVar1116 = jVar1114.f10527b;
                            n0.o oVar1116 = iVar.f10523c;
                            v4.d.m(oVar1116, "<this>");
                            v4.d.m(zVar1116, "textStyle");
                            n0.o oVarC1113 = oVar2.c(j7.h.m(oVar1116, androidx.compose.ui.platform.t.M, new x.f(jVar1114.f10529d, Integer.MAX_VALUE, zVar1116)).c(iVar.f10524d).c(iVar.f10525e));
                            d0Var.U(544976794);
                            bVar2 = (w1.b) d0Var.k(t2Var1113);
                            iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                            h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                            oVarR = j7.h.r(d0Var, oVarC1113);
                            g1.m.f4551k.getClass();
                            kVar = g1.l.f4535b;
                            d0Var.U(1405779621);
                            if (!(d0Var.f2429a instanceof c0.e)) {
                                c0.e0.w();
                                throw null;
                            }
                            d0Var.W();
                            if (d0Var.L) {
                                d0Var.l(new x.c(kVar));
                            } else {
                                d0Var.g0();
                            }
                            c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                            c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                            c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                            c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                            c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                            d0Var.q(true);
                            d0Var.q(false);
                            d0Var.q(false);
                            oVar3 = oVar2;
                            i30 = i29;
                            zVar3 = zVar2;
                            cVar4 = cVar3;
                            i31 = i28;
                            i32 = i20;
                            z9 = z8;
                        }
                        u1VarS = d0Var.s();
                        if (u1VarS == null) {
                            return;
                        }
                        u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
                    }
                    i14 |= 196608;
                    z8 = z;
                    i24 = i13 & 64;
                    if (i24 != 0) {
                        i14 |= 1572864;
                    } else if ((i12 & 3670016) == 0) {
                        if (d0Var.c(i10)) {
                            i25 = 1048576;
                        } else {
                            i25 = 524288;
                        }
                        i14 |= i25;
                    }
                    i26 = i13 & 128;
                    if (i26 != 0) {
                        i14 |= 12582912;
                    } else if ((i12 & 29360128) == 0) {
                        if (d0Var.c(i11)) {
                            i27 = 8388608;
                        } else {
                            i27 = 4194304;
                        }
                        i14 |= i27;
                    }
                    if ((i14 & 23967451) == 4793490) {
                        lVar = n0.l.f6638s;
                        if (i33 != 0) {
                            oVar2 = lVar;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i15 != 0) {
                            zVar2 = k1.z.f5892d;
                        } else {
                            zVar2 = zVar;
                        }
                        if (i17 != 0) {
                            cVar3 = x.a.f10500s;
                        } else {
                            cVar3 = cVar2;
                        }
                        if (i19 != 0) {
                            i20 = 1;
                        }
                        if (i22 != 0) {
                            z8 = true;
                        }
                        if (i24 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i10;
                        }
                        if (i26 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i11;
                        }
                        q4.a.J0(i29, i28);
                        a2.a.v(d0Var.k(y.b.f10689a));
                        t2 t2Var1114 = androidx.compose.ui.platform.f1.f973e;
                        bVar = (w1.b) d0Var.k(t2Var1114);
                        dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                        d0Var.U(959238681);
                        d0Var.q(false);
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == c0.l.f2533s) {
                            objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        iVar = (x.i) objA;
                        lVar2 = iVar.f10521a;
                        if (!d0Var.L) {
                            jVar = lVar2.f10539b;
                            v4.d.m(jVar, "current");
                            v4.d.m(zVar2, "style");
                            v4.d.m(bVar, "density");
                            v4.d.m(dVar, "fontFamilyResolver");
                            if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            } else {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            }
                            if (lVar2.f10539b != jVar) {
                                lVar2.f10542e.a(y6.l.f10897a);
                                lVar2.f10539b = jVar;
                                iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                            }
                        }
                        lVar2.getClass();
                        v4.d.m(cVar3, "<set-?>");
                        lVar2.f10538a = cVar3;
                        iVar.f10525e = lVar;
                        d0Var.U(959240076);
                        d0Var.q(false);
                        x.j jVar1115 = lVar2.f10539b;
                        k1.z zVar1117 = jVar1115.f10527b;
                        n0.o oVar1117 = iVar.f10523c;
                        v4.d.m(oVar1117, "<this>");
                        v4.d.m(zVar1117, "textStyle");
                        n0.o oVarC1114 = oVar2.c(j7.h.m(oVar1117, androidx.compose.ui.platform.t.M, new x.f(jVar1115.f10529d, Integer.MAX_VALUE, zVar1117)).c(iVar.f10524d).c(iVar.f10525e));
                        d0Var.U(544976794);
                        bVar2 = (w1.b) d0Var.k(t2Var1114);
                        iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                        h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                        oVarR = j7.h.r(d0Var, oVarC1114);
                        g1.m.f4551k.getClass();
                        kVar = g1.l.f4535b;
                        d0Var.U(1405779621);
                        if (!(d0Var.f2429a instanceof c0.e)) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(new x.c(kVar));
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                        c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                        c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                        c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                        c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                        d0Var.q(true);
                        d0Var.q(false);
                        d0Var.q(false);
                        oVar3 = oVar2;
                        i30 = i29;
                        zVar3 = zVar2;
                        cVar4 = cVar3;
                        i31 = i28;
                        i32 = i20;
                        z9 = z8;
                    } else {
                        lVar = n0.l.f6638s;
                        if (i33 != 0) {
                            oVar2 = lVar;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i15 != 0) {
                            zVar2 = k1.z.f5892d;
                        } else {
                            zVar2 = zVar;
                        }
                        if (i17 != 0) {
                            cVar3 = x.a.f10500s;
                        } else {
                            cVar3 = cVar2;
                        }
                        if (i19 != 0) {
                            i20 = 1;
                        }
                        if (i22 != 0) {
                            z8 = true;
                        }
                        if (i24 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i10;
                        }
                        if (i26 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i11;
                        }
                        q4.a.J0(i29, i28);
                        a2.a.v(d0Var.k(y.b.f10689a));
                        t2 t2Var1115 = androidx.compose.ui.platform.f1.f973e;
                        bVar = (w1.b) d0Var.k(t2Var1115);
                        dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                        d0Var.U(959238681);
                        d0Var.q(false);
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == c0.l.f2533s) {
                            objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        iVar = (x.i) objA;
                        lVar2 = iVar.f10521a;
                        if (!d0Var.L) {
                            jVar = lVar2.f10539b;
                            v4.d.m(jVar, "current");
                            v4.d.m(zVar2, "style");
                            v4.d.m(bVar, "density");
                            v4.d.m(dVar, "fontFamilyResolver");
                            if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            } else {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            }
                            if (lVar2.f10539b != jVar) {
                                lVar2.f10542e.a(y6.l.f10897a);
                                lVar2.f10539b = jVar;
                                iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                            }
                        }
                        lVar2.getClass();
                        v4.d.m(cVar3, "<set-?>");
                        lVar2.f10538a = cVar3;
                        iVar.f10525e = lVar;
                        d0Var.U(959240076);
                        d0Var.q(false);
                        x.j jVar1116 = lVar2.f10539b;
                        k1.z zVar1118 = jVar1116.f10527b;
                        n0.o oVar1118 = iVar.f10523c;
                        v4.d.m(oVar1118, "<this>");
                        v4.d.m(zVar1118, "textStyle");
                        n0.o oVarC1115 = oVar2.c(j7.h.m(oVar1118, androidx.compose.ui.platform.t.M, new x.f(jVar1116.f10529d, Integer.MAX_VALUE, zVar1118)).c(iVar.f10524d).c(iVar.f10525e));
                        d0Var.U(544976794);
                        bVar2 = (w1.b) d0Var.k(t2Var1115);
                        iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                        h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                        oVarR = j7.h.r(d0Var, oVarC1115);
                        g1.m.f4551k.getClass();
                        kVar = g1.l.f4535b;
                        d0Var.U(1405779621);
                        if (!(d0Var.f2429a instanceof c0.e)) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(new x.c(kVar));
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                        c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                        c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                        c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                        c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                        d0Var.q(true);
                        d0Var.q(false);
                        d0Var.q(false);
                        oVar3 = oVar2;
                        i30 = i29;
                        zVar3 = zVar2;
                        cVar4 = cVar3;
                        i31 = i28;
                        i32 = i20;
                        z9 = z8;
                    }
                    u1VarS = d0Var.s();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
                }
                i14 |= 24576;
                i20 = i9;
                i22 = i13 & 32;
                if (i22 != 0) {
                    if ((458752 & i12) == 0) {
                        z8 = z;
                        if (d0Var.f(z8)) {
                            i23 = 131072;
                        } else {
                            i23 = 65536;
                        }
                        i14 |= i23;
                    }
                    i24 = i13 & 64;
                    if (i24 != 0) {
                        i14 |= 1572864;
                    } else if ((i12 & 3670016) == 0) {
                        if (d0Var.c(i10)) {
                            i25 = 1048576;
                        } else {
                            i25 = 524288;
                        }
                        i14 |= i25;
                    }
                    i26 = i13 & 128;
                    if (i26 != 0) {
                        i14 |= 12582912;
                    } else if ((i12 & 29360128) == 0) {
                        if (d0Var.c(i11)) {
                            i27 = 8388608;
                        } else {
                            i27 = 4194304;
                        }
                        i14 |= i27;
                    }
                    if ((i14 & 23967451) == 4793490) {
                        lVar = n0.l.f6638s;
                        if (i33 != 0) {
                            oVar2 = lVar;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i15 != 0) {
                            zVar2 = k1.z.f5892d;
                        } else {
                            zVar2 = zVar;
                        }
                        if (i17 != 0) {
                            cVar3 = x.a.f10500s;
                        } else {
                            cVar3 = cVar2;
                        }
                        if (i19 != 0) {
                            i20 = 1;
                        }
                        if (i22 != 0) {
                            z8 = true;
                        }
                        if (i24 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i10;
                        }
                        if (i26 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i11;
                        }
                        q4.a.J0(i29, i28);
                        a2.a.v(d0Var.k(y.b.f10689a));
                        t2 t2Var1116 = androidx.compose.ui.platform.f1.f973e;
                        bVar = (w1.b) d0Var.k(t2Var1116);
                        dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                        d0Var.U(959238681);
                        d0Var.q(false);
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == c0.l.f2533s) {
                            objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        iVar = (x.i) objA;
                        lVar2 = iVar.f10521a;
                        if (!d0Var.L) {
                            jVar = lVar2.f10539b;
                            v4.d.m(jVar, "current");
                            v4.d.m(zVar2, "style");
                            v4.d.m(bVar, "density");
                            v4.d.m(dVar, "fontFamilyResolver");
                            if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            } else {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            }
                            if (lVar2.f10539b != jVar) {
                                lVar2.f10542e.a(y6.l.f10897a);
                                lVar2.f10539b = jVar;
                                iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                            }
                        }
                        lVar2.getClass();
                        v4.d.m(cVar3, "<set-?>");
                        lVar2.f10538a = cVar3;
                        iVar.f10525e = lVar;
                        d0Var.U(959240076);
                        d0Var.q(false);
                        x.j jVar1117 = lVar2.f10539b;
                        k1.z zVar1119 = jVar1117.f10527b;
                        n0.o oVar1119 = iVar.f10523c;
                        v4.d.m(oVar1119, "<this>");
                        v4.d.m(zVar1119, "textStyle");
                        n0.o oVarC1116 = oVar2.c(j7.h.m(oVar1119, androidx.compose.ui.platform.t.M, new x.f(jVar1117.f10529d, Integer.MAX_VALUE, zVar1119)).c(iVar.f10524d).c(iVar.f10525e));
                        d0Var.U(544976794);
                        bVar2 = (w1.b) d0Var.k(t2Var1116);
                        iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                        h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                        oVarR = j7.h.r(d0Var, oVarC1116);
                        g1.m.f4551k.getClass();
                        kVar = g1.l.f4535b;
                        d0Var.U(1405779621);
                        if (!(d0Var.f2429a instanceof c0.e)) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(new x.c(kVar));
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                        c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                        c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                        c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                        c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                        d0Var.q(true);
                        d0Var.q(false);
                        d0Var.q(false);
                        oVar3 = oVar2;
                        i30 = i29;
                        zVar3 = zVar2;
                        cVar4 = cVar3;
                        i31 = i28;
                        i32 = i20;
                        z9 = z8;
                    } else {
                        lVar = n0.l.f6638s;
                        if (i33 != 0) {
                            oVar2 = lVar;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i15 != 0) {
                            zVar2 = k1.z.f5892d;
                        } else {
                            zVar2 = zVar;
                        }
                        if (i17 != 0) {
                            cVar3 = x.a.f10500s;
                        } else {
                            cVar3 = cVar2;
                        }
                        if (i19 != 0) {
                            i20 = 1;
                        }
                        if (i22 != 0) {
                            z8 = true;
                        }
                        if (i24 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i10;
                        }
                        if (i26 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i11;
                        }
                        q4.a.J0(i29, i28);
                        a2.a.v(d0Var.k(y.b.f10689a));
                        t2 t2Var1117 = androidx.compose.ui.platform.f1.f973e;
                        bVar = (w1.b) d0Var.k(t2Var1117);
                        dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                        d0Var.U(959238681);
                        d0Var.q(false);
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == c0.l.f2533s) {
                            objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        iVar = (x.i) objA;
                        lVar2 = iVar.f10521a;
                        if (!d0Var.L) {
                            jVar = lVar2.f10539b;
                            v4.d.m(jVar, "current");
                            v4.d.m(zVar2, "style");
                            v4.d.m(bVar, "density");
                            v4.d.m(dVar, "fontFamilyResolver");
                            if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            } else {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            }
                            if (lVar2.f10539b != jVar) {
                                lVar2.f10542e.a(y6.l.f10897a);
                                lVar2.f10539b = jVar;
                                iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                            }
                        }
                        lVar2.getClass();
                        v4.d.m(cVar3, "<set-?>");
                        lVar2.f10538a = cVar3;
                        iVar.f10525e = lVar;
                        d0Var.U(959240076);
                        d0Var.q(false);
                        x.j jVar1118 = lVar2.f10539b;
                        k1.z zVar11110 = jVar1118.f10527b;
                        n0.o oVar11110 = iVar.f10523c;
                        v4.d.m(oVar11110, "<this>");
                        v4.d.m(zVar11110, "textStyle");
                        n0.o oVarC1117 = oVar2.c(j7.h.m(oVar11110, androidx.compose.ui.platform.t.M, new x.f(jVar1118.f10529d, Integer.MAX_VALUE, zVar11110)).c(iVar.f10524d).c(iVar.f10525e));
                        d0Var.U(544976794);
                        bVar2 = (w1.b) d0Var.k(t2Var1117);
                        iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                        h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                        oVarR = j7.h.r(d0Var, oVarC1117);
                        g1.m.f4551k.getClass();
                        kVar = g1.l.f4535b;
                        d0Var.U(1405779621);
                        if (!(d0Var.f2429a instanceof c0.e)) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(new x.c(kVar));
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                        c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                        c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                        c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                        c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                        d0Var.q(true);
                        d0Var.q(false);
                        d0Var.q(false);
                        oVar3 = oVar2;
                        i30 = i29;
                        zVar3 = zVar2;
                        cVar4 = cVar3;
                        i31 = i28;
                        i32 = i20;
                        z9 = z8;
                    }
                    u1VarS = d0Var.s();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
                }
                i14 |= 196608;
                z8 = z;
                i24 = i13 & 64;
                if (i24 != 0) {
                    i14 |= 1572864;
                } else if ((i12 & 3670016) == 0) {
                    if (d0Var.c(i10)) {
                        i25 = 1048576;
                    } else {
                        i25 = 524288;
                    }
                    i14 |= i25;
                }
                i26 = i13 & 128;
                if (i26 != 0) {
                    i14 |= 12582912;
                } else if ((i12 & 29360128) == 0) {
                    if (d0Var.c(i11)) {
                        i27 = 8388608;
                    } else {
                        i27 = 4194304;
                    }
                    i14 |= i27;
                }
                if ((i14 & 23967451) == 4793490) {
                    lVar = n0.l.f6638s;
                    if (i33 != 0) {
                        oVar2 = lVar;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i15 != 0) {
                        zVar2 = k1.z.f5892d;
                    } else {
                        zVar2 = zVar;
                    }
                    if (i17 != 0) {
                        cVar3 = x.a.f10500s;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i19 != 0) {
                        i20 = 1;
                    }
                    if (i22 != 0) {
                        z8 = true;
                    }
                    if (i24 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i10;
                    }
                    if (i26 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i11;
                    }
                    q4.a.J0(i29, i28);
                    a2.a.v(d0Var.k(y.b.f10689a));
                    t2 t2Var1118 = androidx.compose.ui.platform.f1.f973e;
                    bVar = (w1.b) d0Var.k(t2Var1118);
                    dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                    d0Var.U(959238681);
                    d0Var.q(false);
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    if (objA == c0.l.f2533s) {
                        objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    iVar = (x.i) objA;
                    lVar2 = iVar.f10521a;
                    if (!d0Var.L) {
                        jVar = lVar2.f10539b;
                        v4.d.m(jVar, "current");
                        v4.d.m(zVar2, "style");
                        v4.d.m(bVar, "density");
                        v4.d.m(dVar, "fontFamilyResolver");
                        if (v4.d.c(jVar.f10526a.f5765s, str)) {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        } else {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        }
                        if (lVar2.f10539b != jVar) {
                            lVar2.f10542e.a(y6.l.f10897a);
                            lVar2.f10539b = jVar;
                            iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                        }
                    }
                    lVar2.getClass();
                    v4.d.m(cVar3, "<set-?>");
                    lVar2.f10538a = cVar3;
                    iVar.f10525e = lVar;
                    d0Var.U(959240076);
                    d0Var.q(false);
                    x.j jVar1119 = lVar2.f10539b;
                    k1.z zVar11111 = jVar1119.f10527b;
                    n0.o oVar11111 = iVar.f10523c;
                    v4.d.m(oVar11111, "<this>");
                    v4.d.m(zVar11111, "textStyle");
                    n0.o oVarC1118 = oVar2.c(j7.h.m(oVar11111, androidx.compose.ui.platform.t.M, new x.f(jVar1119.f10529d, Integer.MAX_VALUE, zVar11111)).c(iVar.f10524d).c(iVar.f10525e));
                    d0Var.U(544976794);
                    bVar2 = (w1.b) d0Var.k(t2Var1118);
                    iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                    h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                    oVarR = j7.h.r(d0Var, oVarC1118);
                    g1.m.f4551k.getClass();
                    kVar = g1.l.f4535b;
                    d0Var.U(1405779621);
                    if (!(d0Var.f2429a instanceof c0.e)) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(new x.c(kVar));
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                    c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                    c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                    c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                    c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                    d0Var.q(true);
                    d0Var.q(false);
                    d0Var.q(false);
                    oVar3 = oVar2;
                    i30 = i29;
                    zVar3 = zVar2;
                    cVar4 = cVar3;
                    i31 = i28;
                    i32 = i20;
                    z9 = z8;
                } else {
                    lVar = n0.l.f6638s;
                    if (i33 != 0) {
                        oVar2 = lVar;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i15 != 0) {
                        zVar2 = k1.z.f5892d;
                    } else {
                        zVar2 = zVar;
                    }
                    if (i17 != 0) {
                        cVar3 = x.a.f10500s;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i19 != 0) {
                        i20 = 1;
                    }
                    if (i22 != 0) {
                        z8 = true;
                    }
                    if (i24 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i10;
                    }
                    if (i26 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i11;
                    }
                    q4.a.J0(i29, i28);
                    a2.a.v(d0Var.k(y.b.f10689a));
                    t2 t2Var1119 = androidx.compose.ui.platform.f1.f973e;
                    bVar = (w1.b) d0Var.k(t2Var1119);
                    dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                    d0Var.U(959238681);
                    d0Var.q(false);
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    if (objA == c0.l.f2533s) {
                        objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    iVar = (x.i) objA;
                    lVar2 = iVar.f10521a;
                    if (!d0Var.L) {
                        jVar = lVar2.f10539b;
                        v4.d.m(jVar, "current");
                        v4.d.m(zVar2, "style");
                        v4.d.m(bVar, "density");
                        v4.d.m(dVar, "fontFamilyResolver");
                        if (v4.d.c(jVar.f10526a.f5765s, str)) {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        } else {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        }
                        if (lVar2.f10539b != jVar) {
                            lVar2.f10542e.a(y6.l.f10897a);
                            lVar2.f10539b = jVar;
                            iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                        }
                    }
                    lVar2.getClass();
                    v4.d.m(cVar3, "<set-?>");
                    lVar2.f10538a = cVar3;
                    iVar.f10525e = lVar;
                    d0Var.U(959240076);
                    d0Var.q(false);
                    x.j jVar11110 = lVar2.f10539b;
                    k1.z zVar11112 = jVar11110.f10527b;
                    n0.o oVar11112 = iVar.f10523c;
                    v4.d.m(oVar11112, "<this>");
                    v4.d.m(zVar11112, "textStyle");
                    n0.o oVarC1119 = oVar2.c(j7.h.m(oVar11112, androidx.compose.ui.platform.t.M, new x.f(jVar11110.f10529d, Integer.MAX_VALUE, zVar11112)).c(iVar.f10524d).c(iVar.f10525e));
                    d0Var.U(544976794);
                    bVar2 = (w1.b) d0Var.k(t2Var1119);
                    iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                    h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                    oVarR = j7.h.r(d0Var, oVarC1119);
                    g1.m.f4551k.getClass();
                    kVar = g1.l.f4535b;
                    d0Var.U(1405779621);
                    if (!(d0Var.f2429a instanceof c0.e)) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(new x.c(kVar));
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                    c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                    c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                    c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                    c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                    d0Var.q(true);
                    d0Var.q(false);
                    d0Var.q(false);
                    oVar3 = oVar2;
                    i30 = i29;
                    zVar3 = zVar2;
                    cVar4 = cVar3;
                    i31 = i28;
                    i32 = i20;
                    z9 = z8;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
            }
            i14 |= 3072;
            cVar2 = cVar;
            i19 = i13 & 16;
            if (i19 != 0) {
                if ((57344 & i12) == 0) {
                    i20 = i9;
                    if (d0Var.c(i20)) {
                        i21 = 16384;
                    } else {
                        i21 = 8192;
                    }
                    i14 |= i21;
                }
                i22 = i13 & 32;
                if (i22 != 0) {
                    if ((458752 & i12) == 0) {
                        z8 = z;
                        if (d0Var.f(z8)) {
                            i23 = 131072;
                        } else {
                            i23 = 65536;
                        }
                        i14 |= i23;
                    }
                    i24 = i13 & 64;
                    if (i24 != 0) {
                        i14 |= 1572864;
                    } else if ((i12 & 3670016) == 0) {
                        if (d0Var.c(i10)) {
                            i25 = 1048576;
                        } else {
                            i25 = 524288;
                        }
                        i14 |= i25;
                    }
                    i26 = i13 & 128;
                    if (i26 != 0) {
                        i14 |= 12582912;
                    } else if ((i12 & 29360128) == 0) {
                        if (d0Var.c(i11)) {
                            i27 = 8388608;
                        } else {
                            i27 = 4194304;
                        }
                        i14 |= i27;
                    }
                    if ((i14 & 23967451) == 4793490) {
                        lVar = n0.l.f6638s;
                        if (i33 != 0) {
                            oVar2 = lVar;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i15 != 0) {
                            zVar2 = k1.z.f5892d;
                        } else {
                            zVar2 = zVar;
                        }
                        if (i17 != 0) {
                            cVar3 = x.a.f10500s;
                        } else {
                            cVar3 = cVar2;
                        }
                        if (i19 != 0) {
                            i20 = 1;
                        }
                        if (i22 != 0) {
                            z8 = true;
                        }
                        if (i24 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i10;
                        }
                        if (i26 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i11;
                        }
                        q4.a.J0(i29, i28);
                        a2.a.v(d0Var.k(y.b.f10689a));
                        t2 t2Var11110 = androidx.compose.ui.platform.f1.f973e;
                        bVar = (w1.b) d0Var.k(t2Var11110);
                        dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                        d0Var.U(959238681);
                        d0Var.q(false);
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == c0.l.f2533s) {
                            objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        iVar = (x.i) objA;
                        lVar2 = iVar.f10521a;
                        if (!d0Var.L) {
                            jVar = lVar2.f10539b;
                            v4.d.m(jVar, "current");
                            v4.d.m(zVar2, "style");
                            v4.d.m(bVar, "density");
                            v4.d.m(dVar, "fontFamilyResolver");
                            if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            } else {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            }
                            if (lVar2.f10539b != jVar) {
                                lVar2.f10542e.a(y6.l.f10897a);
                                lVar2.f10539b = jVar;
                                iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                            }
                        }
                        lVar2.getClass();
                        v4.d.m(cVar3, "<set-?>");
                        lVar2.f10538a = cVar3;
                        iVar.f10525e = lVar;
                        d0Var.U(959240076);
                        d0Var.q(false);
                        x.j jVar11111 = lVar2.f10539b;
                        k1.z zVar11113 = jVar11111.f10527b;
                        n0.o oVar11113 = iVar.f10523c;
                        v4.d.m(oVar11113, "<this>");
                        v4.d.m(zVar11113, "textStyle");
                        n0.o oVarC11110 = oVar2.c(j7.h.m(oVar11113, androidx.compose.ui.platform.t.M, new x.f(jVar11111.f10529d, Integer.MAX_VALUE, zVar11113)).c(iVar.f10524d).c(iVar.f10525e));
                        d0Var.U(544976794);
                        bVar2 = (w1.b) d0Var.k(t2Var11110);
                        iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                        h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                        oVarR = j7.h.r(d0Var, oVarC11110);
                        g1.m.f4551k.getClass();
                        kVar = g1.l.f4535b;
                        d0Var.U(1405779621);
                        if (!(d0Var.f2429a instanceof c0.e)) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(new x.c(kVar));
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                        c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                        c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                        c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                        c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                        d0Var.q(true);
                        d0Var.q(false);
                        d0Var.q(false);
                        oVar3 = oVar2;
                        i30 = i29;
                        zVar3 = zVar2;
                        cVar4 = cVar3;
                        i31 = i28;
                        i32 = i20;
                        z9 = z8;
                    } else {
                        lVar = n0.l.f6638s;
                        if (i33 != 0) {
                            oVar2 = lVar;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i15 != 0) {
                            zVar2 = k1.z.f5892d;
                        } else {
                            zVar2 = zVar;
                        }
                        if (i17 != 0) {
                            cVar3 = x.a.f10500s;
                        } else {
                            cVar3 = cVar2;
                        }
                        if (i19 != 0) {
                            i20 = 1;
                        }
                        if (i22 != 0) {
                            z8 = true;
                        }
                        if (i24 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i10;
                        }
                        if (i26 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i11;
                        }
                        q4.a.J0(i29, i28);
                        a2.a.v(d0Var.k(y.b.f10689a));
                        t2 t2Var11111 = androidx.compose.ui.platform.f1.f973e;
                        bVar = (w1.b) d0Var.k(t2Var11111);
                        dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                        d0Var.U(959238681);
                        d0Var.q(false);
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == c0.l.f2533s) {
                            objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        iVar = (x.i) objA;
                        lVar2 = iVar.f10521a;
                        if (!d0Var.L) {
                            jVar = lVar2.f10539b;
                            v4.d.m(jVar, "current");
                            v4.d.m(zVar2, "style");
                            v4.d.m(bVar, "density");
                            v4.d.m(dVar, "fontFamilyResolver");
                            if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            } else {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            }
                            if (lVar2.f10539b != jVar) {
                                lVar2.f10542e.a(y6.l.f10897a);
                                lVar2.f10539b = jVar;
                                iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                            }
                        }
                        lVar2.getClass();
                        v4.d.m(cVar3, "<set-?>");
                        lVar2.f10538a = cVar3;
                        iVar.f10525e = lVar;
                        d0Var.U(959240076);
                        d0Var.q(false);
                        x.j jVar11112 = lVar2.f10539b;
                        k1.z zVar11114 = jVar11112.f10527b;
                        n0.o oVar11114 = iVar.f10523c;
                        v4.d.m(oVar11114, "<this>");
                        v4.d.m(zVar11114, "textStyle");
                        n0.o oVarC11111 = oVar2.c(j7.h.m(oVar11114, androidx.compose.ui.platform.t.M, new x.f(jVar11112.f10529d, Integer.MAX_VALUE, zVar11114)).c(iVar.f10524d).c(iVar.f10525e));
                        d0Var.U(544976794);
                        bVar2 = (w1.b) d0Var.k(t2Var11111);
                        iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                        h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                        oVarR = j7.h.r(d0Var, oVarC11111);
                        g1.m.f4551k.getClass();
                        kVar = g1.l.f4535b;
                        d0Var.U(1405779621);
                        if (!(d0Var.f2429a instanceof c0.e)) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(new x.c(kVar));
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                        c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                        c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                        c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                        c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                        d0Var.q(true);
                        d0Var.q(false);
                        d0Var.q(false);
                        oVar3 = oVar2;
                        i30 = i29;
                        zVar3 = zVar2;
                        cVar4 = cVar3;
                        i31 = i28;
                        i32 = i20;
                        z9 = z8;
                    }
                    u1VarS = d0Var.s();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
                }
                i14 |= 196608;
                z8 = z;
                i24 = i13 & 64;
                if (i24 != 0) {
                    i14 |= 1572864;
                } else if ((i12 & 3670016) == 0) {
                    if (d0Var.c(i10)) {
                        i25 = 1048576;
                    } else {
                        i25 = 524288;
                    }
                    i14 |= i25;
                }
                i26 = i13 & 128;
                if (i26 != 0) {
                    i14 |= 12582912;
                } else if ((i12 & 29360128) == 0) {
                    if (d0Var.c(i11)) {
                        i27 = 8388608;
                    } else {
                        i27 = 4194304;
                    }
                    i14 |= i27;
                }
                if ((i14 & 23967451) == 4793490) {
                    lVar = n0.l.f6638s;
                    if (i33 != 0) {
                        oVar2 = lVar;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i15 != 0) {
                        zVar2 = k1.z.f5892d;
                    } else {
                        zVar2 = zVar;
                    }
                    if (i17 != 0) {
                        cVar3 = x.a.f10500s;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i19 != 0) {
                        i20 = 1;
                    }
                    if (i22 != 0) {
                        z8 = true;
                    }
                    if (i24 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i10;
                    }
                    if (i26 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i11;
                    }
                    q4.a.J0(i29, i28);
                    a2.a.v(d0Var.k(y.b.f10689a));
                    t2 t2Var11112 = androidx.compose.ui.platform.f1.f973e;
                    bVar = (w1.b) d0Var.k(t2Var11112);
                    dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                    d0Var.U(959238681);
                    d0Var.q(false);
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    if (objA == c0.l.f2533s) {
                        objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    iVar = (x.i) objA;
                    lVar2 = iVar.f10521a;
                    if (!d0Var.L) {
                        jVar = lVar2.f10539b;
                        v4.d.m(jVar, "current");
                        v4.d.m(zVar2, "style");
                        v4.d.m(bVar, "density");
                        v4.d.m(dVar, "fontFamilyResolver");
                        if (v4.d.c(jVar.f10526a.f5765s, str)) {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        } else {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        }
                        if (lVar2.f10539b != jVar) {
                            lVar2.f10542e.a(y6.l.f10897a);
                            lVar2.f10539b = jVar;
                            iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                        }
                    }
                    lVar2.getClass();
                    v4.d.m(cVar3, "<set-?>");
                    lVar2.f10538a = cVar3;
                    iVar.f10525e = lVar;
                    d0Var.U(959240076);
                    d0Var.q(false);
                    x.j jVar11113 = lVar2.f10539b;
                    k1.z zVar11115 = jVar11113.f10527b;
                    n0.o oVar11115 = iVar.f10523c;
                    v4.d.m(oVar11115, "<this>");
                    v4.d.m(zVar11115, "textStyle");
                    n0.o oVarC11112 = oVar2.c(j7.h.m(oVar11115, androidx.compose.ui.platform.t.M, new x.f(jVar11113.f10529d, Integer.MAX_VALUE, zVar11115)).c(iVar.f10524d).c(iVar.f10525e));
                    d0Var.U(544976794);
                    bVar2 = (w1.b) d0Var.k(t2Var11112);
                    iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                    h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                    oVarR = j7.h.r(d0Var, oVarC11112);
                    g1.m.f4551k.getClass();
                    kVar = g1.l.f4535b;
                    d0Var.U(1405779621);
                    if (!(d0Var.f2429a instanceof c0.e)) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(new x.c(kVar));
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                    c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                    c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                    c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                    c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                    d0Var.q(true);
                    d0Var.q(false);
                    d0Var.q(false);
                    oVar3 = oVar2;
                    i30 = i29;
                    zVar3 = zVar2;
                    cVar4 = cVar3;
                    i31 = i28;
                    i32 = i20;
                    z9 = z8;
                } else {
                    lVar = n0.l.f6638s;
                    if (i33 != 0) {
                        oVar2 = lVar;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i15 != 0) {
                        zVar2 = k1.z.f5892d;
                    } else {
                        zVar2 = zVar;
                    }
                    if (i17 != 0) {
                        cVar3 = x.a.f10500s;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i19 != 0) {
                        i20 = 1;
                    }
                    if (i22 != 0) {
                        z8 = true;
                    }
                    if (i24 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i10;
                    }
                    if (i26 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i11;
                    }
                    q4.a.J0(i29, i28);
                    a2.a.v(d0Var.k(y.b.f10689a));
                    t2 t2Var11113 = androidx.compose.ui.platform.f1.f973e;
                    bVar = (w1.b) d0Var.k(t2Var11113);
                    dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                    d0Var.U(959238681);
                    d0Var.q(false);
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    if (objA == c0.l.f2533s) {
                        objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    iVar = (x.i) objA;
                    lVar2 = iVar.f10521a;
                    if (!d0Var.L) {
                        jVar = lVar2.f10539b;
                        v4.d.m(jVar, "current");
                        v4.d.m(zVar2, "style");
                        v4.d.m(bVar, "density");
                        v4.d.m(dVar, "fontFamilyResolver");
                        if (v4.d.c(jVar.f10526a.f5765s, str)) {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        } else {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        }
                        if (lVar2.f10539b != jVar) {
                            lVar2.f10542e.a(y6.l.f10897a);
                            lVar2.f10539b = jVar;
                            iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                        }
                    }
                    lVar2.getClass();
                    v4.d.m(cVar3, "<set-?>");
                    lVar2.f10538a = cVar3;
                    iVar.f10525e = lVar;
                    d0Var.U(959240076);
                    d0Var.q(false);
                    x.j jVar11114 = lVar2.f10539b;
                    k1.z zVar11116 = jVar11114.f10527b;
                    n0.o oVar11116 = iVar.f10523c;
                    v4.d.m(oVar11116, "<this>");
                    v4.d.m(zVar11116, "textStyle");
                    n0.o oVarC11113 = oVar2.c(j7.h.m(oVar11116, androidx.compose.ui.platform.t.M, new x.f(jVar11114.f10529d, Integer.MAX_VALUE, zVar11116)).c(iVar.f10524d).c(iVar.f10525e));
                    d0Var.U(544976794);
                    bVar2 = (w1.b) d0Var.k(t2Var11113);
                    iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                    h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                    oVarR = j7.h.r(d0Var, oVarC11113);
                    g1.m.f4551k.getClass();
                    kVar = g1.l.f4535b;
                    d0Var.U(1405779621);
                    if (!(d0Var.f2429a instanceof c0.e)) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(new x.c(kVar));
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                    c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                    c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                    c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                    c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                    d0Var.q(true);
                    d0Var.q(false);
                    d0Var.q(false);
                    oVar3 = oVar2;
                    i30 = i29;
                    zVar3 = zVar2;
                    cVar4 = cVar3;
                    i31 = i28;
                    i32 = i20;
                    z9 = z8;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
            }
            i14 |= 24576;
            i20 = i9;
            i22 = i13 & 32;
            if (i22 != 0) {
                if ((458752 & i12) == 0) {
                    z8 = z;
                    if (d0Var.f(z8)) {
                        i23 = 131072;
                    } else {
                        i23 = 65536;
                    }
                    i14 |= i23;
                }
                i24 = i13 & 64;
                if (i24 != 0) {
                    i14 |= 1572864;
                } else if ((i12 & 3670016) == 0) {
                    if (d0Var.c(i10)) {
                        i25 = 1048576;
                    } else {
                        i25 = 524288;
                    }
                    i14 |= i25;
                }
                i26 = i13 & 128;
                if (i26 != 0) {
                    i14 |= 12582912;
                } else if ((i12 & 29360128) == 0) {
                    if (d0Var.c(i11)) {
                        i27 = 8388608;
                    } else {
                        i27 = 4194304;
                    }
                    i14 |= i27;
                }
                if ((i14 & 23967451) == 4793490) {
                    lVar = n0.l.f6638s;
                    if (i33 != 0) {
                        oVar2 = lVar;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i15 != 0) {
                        zVar2 = k1.z.f5892d;
                    } else {
                        zVar2 = zVar;
                    }
                    if (i17 != 0) {
                        cVar3 = x.a.f10500s;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i19 != 0) {
                        i20 = 1;
                    }
                    if (i22 != 0) {
                        z8 = true;
                    }
                    if (i24 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i10;
                    }
                    if (i26 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i11;
                    }
                    q4.a.J0(i29, i28);
                    a2.a.v(d0Var.k(y.b.f10689a));
                    t2 t2Var11114 = androidx.compose.ui.platform.f1.f973e;
                    bVar = (w1.b) d0Var.k(t2Var11114);
                    dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                    d0Var.U(959238681);
                    d0Var.q(false);
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    if (objA == c0.l.f2533s) {
                        objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    iVar = (x.i) objA;
                    lVar2 = iVar.f10521a;
                    if (!d0Var.L) {
                        jVar = lVar2.f10539b;
                        v4.d.m(jVar, "current");
                        v4.d.m(zVar2, "style");
                        v4.d.m(bVar, "density");
                        v4.d.m(dVar, "fontFamilyResolver");
                        if (v4.d.c(jVar.f10526a.f5765s, str)) {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        } else {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        }
                        if (lVar2.f10539b != jVar) {
                            lVar2.f10542e.a(y6.l.f10897a);
                            lVar2.f10539b = jVar;
                            iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                        }
                    }
                    lVar2.getClass();
                    v4.d.m(cVar3, "<set-?>");
                    lVar2.f10538a = cVar3;
                    iVar.f10525e = lVar;
                    d0Var.U(959240076);
                    d0Var.q(false);
                    x.j jVar11115 = lVar2.f10539b;
                    k1.z zVar11117 = jVar11115.f10527b;
                    n0.o oVar11117 = iVar.f10523c;
                    v4.d.m(oVar11117, "<this>");
                    v4.d.m(zVar11117, "textStyle");
                    n0.o oVarC11114 = oVar2.c(j7.h.m(oVar11117, androidx.compose.ui.platform.t.M, new x.f(jVar11115.f10529d, Integer.MAX_VALUE, zVar11117)).c(iVar.f10524d).c(iVar.f10525e));
                    d0Var.U(544976794);
                    bVar2 = (w1.b) d0Var.k(t2Var11114);
                    iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                    h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                    oVarR = j7.h.r(d0Var, oVarC11114);
                    g1.m.f4551k.getClass();
                    kVar = g1.l.f4535b;
                    d0Var.U(1405779621);
                    if (!(d0Var.f2429a instanceof c0.e)) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(new x.c(kVar));
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                    c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                    c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                    c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                    c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                    d0Var.q(true);
                    d0Var.q(false);
                    d0Var.q(false);
                    oVar3 = oVar2;
                    i30 = i29;
                    zVar3 = zVar2;
                    cVar4 = cVar3;
                    i31 = i28;
                    i32 = i20;
                    z9 = z8;
                } else {
                    lVar = n0.l.f6638s;
                    if (i33 != 0) {
                        oVar2 = lVar;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i15 != 0) {
                        zVar2 = k1.z.f5892d;
                    } else {
                        zVar2 = zVar;
                    }
                    if (i17 != 0) {
                        cVar3 = x.a.f10500s;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i19 != 0) {
                        i20 = 1;
                    }
                    if (i22 != 0) {
                        z8 = true;
                    }
                    if (i24 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i10;
                    }
                    if (i26 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i11;
                    }
                    q4.a.J0(i29, i28);
                    a2.a.v(d0Var.k(y.b.f10689a));
                    t2 t2Var11115 = androidx.compose.ui.platform.f1.f973e;
                    bVar = (w1.b) d0Var.k(t2Var11115);
                    dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                    d0Var.U(959238681);
                    d0Var.q(false);
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    if (objA == c0.l.f2533s) {
                        objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    iVar = (x.i) objA;
                    lVar2 = iVar.f10521a;
                    if (!d0Var.L) {
                        jVar = lVar2.f10539b;
                        v4.d.m(jVar, "current");
                        v4.d.m(zVar2, "style");
                        v4.d.m(bVar, "density");
                        v4.d.m(dVar, "fontFamilyResolver");
                        if (v4.d.c(jVar.f10526a.f5765s, str)) {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        } else {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        }
                        if (lVar2.f10539b != jVar) {
                            lVar2.f10542e.a(y6.l.f10897a);
                            lVar2.f10539b = jVar;
                            iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                        }
                    }
                    lVar2.getClass();
                    v4.d.m(cVar3, "<set-?>");
                    lVar2.f10538a = cVar3;
                    iVar.f10525e = lVar;
                    d0Var.U(959240076);
                    d0Var.q(false);
                    x.j jVar11116 = lVar2.f10539b;
                    k1.z zVar11118 = jVar11116.f10527b;
                    n0.o oVar11118 = iVar.f10523c;
                    v4.d.m(oVar11118, "<this>");
                    v4.d.m(zVar11118, "textStyle");
                    n0.o oVarC11115 = oVar2.c(j7.h.m(oVar11118, androidx.compose.ui.platform.t.M, new x.f(jVar11116.f10529d, Integer.MAX_VALUE, zVar11118)).c(iVar.f10524d).c(iVar.f10525e));
                    d0Var.U(544976794);
                    bVar2 = (w1.b) d0Var.k(t2Var11115);
                    iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                    h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                    oVarR = j7.h.r(d0Var, oVarC11115);
                    g1.m.f4551k.getClass();
                    kVar = g1.l.f4535b;
                    d0Var.U(1405779621);
                    if (!(d0Var.f2429a instanceof c0.e)) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(new x.c(kVar));
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                    c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                    c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                    c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                    c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                    d0Var.q(true);
                    d0Var.q(false);
                    d0Var.q(false);
                    oVar3 = oVar2;
                    i30 = i29;
                    zVar3 = zVar2;
                    cVar4 = cVar3;
                    i31 = i28;
                    i32 = i20;
                    z9 = z8;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
            }
            i14 |= 196608;
            z8 = z;
            i24 = i13 & 64;
            if (i24 != 0) {
                i14 |= 1572864;
            } else if ((i12 & 3670016) == 0) {
                if (d0Var.c(i10)) {
                    i25 = 1048576;
                } else {
                    i25 = 524288;
                }
                i14 |= i25;
            }
            i26 = i13 & 128;
            if (i26 != 0) {
                i14 |= 12582912;
            } else if ((i12 & 29360128) == 0) {
                if (d0Var.c(i11)) {
                    i27 = 8388608;
                } else {
                    i27 = 4194304;
                }
                i14 |= i27;
            }
            if ((i14 & 23967451) == 4793490) {
                lVar = n0.l.f6638s;
                if (i33 != 0) {
                    oVar2 = lVar;
                } else {
                    oVar2 = oVar;
                }
                if (i15 != 0) {
                    zVar2 = k1.z.f5892d;
                } else {
                    zVar2 = zVar;
                }
                if (i17 != 0) {
                    cVar3 = x.a.f10500s;
                } else {
                    cVar3 = cVar2;
                }
                if (i19 != 0) {
                    i20 = 1;
                }
                if (i22 != 0) {
                    z8 = true;
                }
                if (i24 != 0) {
                    i28 = Integer.MAX_VALUE;
                } else {
                    i28 = i10;
                }
                if (i26 != 0) {
                    i29 = 1;
                } else {
                    i29 = i11;
                }
                q4.a.J0(i29, i28);
                a2.a.v(d0Var.k(y.b.f10689a));
                t2 t2Var11116 = androidx.compose.ui.platform.f1.f973e;
                bVar = (w1.b) d0Var.k(t2Var11116);
                dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                d0Var.U(959238681);
                d0Var.q(false);
                d0Var.U(-492369756);
                objA = d0Var.A();
                if (objA == c0.l.f2533s) {
                    objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                iVar = (x.i) objA;
                lVar2 = iVar.f10521a;
                if (!d0Var.L) {
                    jVar = lVar2.f10539b;
                    v4.d.m(jVar, "current");
                    v4.d.m(zVar2, "style");
                    v4.d.m(bVar, "density");
                    v4.d.m(dVar, "fontFamilyResolver");
                    if (v4.d.c(jVar.f10526a.f5765s, str)) {
                        jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                    } else {
                        jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                    }
                    if (lVar2.f10539b != jVar) {
                        lVar2.f10542e.a(y6.l.f10897a);
                        lVar2.f10539b = jVar;
                        iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                    }
                }
                lVar2.getClass();
                v4.d.m(cVar3, "<set-?>");
                lVar2.f10538a = cVar3;
                iVar.f10525e = lVar;
                d0Var.U(959240076);
                d0Var.q(false);
                x.j jVar11117 = lVar2.f10539b;
                k1.z zVar11119 = jVar11117.f10527b;
                n0.o oVar11119 = iVar.f10523c;
                v4.d.m(oVar11119, "<this>");
                v4.d.m(zVar11119, "textStyle");
                n0.o oVarC11116 = oVar2.c(j7.h.m(oVar11119, androidx.compose.ui.platform.t.M, new x.f(jVar11117.f10529d, Integer.MAX_VALUE, zVar11119)).c(iVar.f10524d).c(iVar.f10525e));
                d0Var.U(544976794);
                bVar2 = (w1.b) d0Var.k(t2Var11116);
                iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                oVarR = j7.h.r(d0Var, oVarC11116);
                g1.m.f4551k.getClass();
                kVar = g1.l.f4535b;
                d0Var.U(1405779621);
                if (!(d0Var.f2429a instanceof c0.e)) {
                    c0.e0.w();
                    throw null;
                }
                d0Var.W();
                if (d0Var.L) {
                    d0Var.l(new x.c(kVar));
                } else {
                    d0Var.g0();
                }
                c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                d0Var.q(true);
                d0Var.q(false);
                d0Var.q(false);
                oVar3 = oVar2;
                i30 = i29;
                zVar3 = zVar2;
                cVar4 = cVar3;
                i31 = i28;
                i32 = i20;
                z9 = z8;
            } else {
                lVar = n0.l.f6638s;
                if (i33 != 0) {
                    oVar2 = lVar;
                } else {
                    oVar2 = oVar;
                }
                if (i15 != 0) {
                    zVar2 = k1.z.f5892d;
                } else {
                    zVar2 = zVar;
                }
                if (i17 != 0) {
                    cVar3 = x.a.f10500s;
                } else {
                    cVar3 = cVar2;
                }
                if (i19 != 0) {
                    i20 = 1;
                }
                if (i22 != 0) {
                    z8 = true;
                }
                if (i24 != 0) {
                    i28 = Integer.MAX_VALUE;
                } else {
                    i28 = i10;
                }
                if (i26 != 0) {
                    i29 = 1;
                } else {
                    i29 = i11;
                }
                q4.a.J0(i29, i28);
                a2.a.v(d0Var.k(y.b.f10689a));
                t2 t2Var11117 = androidx.compose.ui.platform.f1.f973e;
                bVar = (w1.b) d0Var.k(t2Var11117);
                dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                d0Var.U(959238681);
                d0Var.q(false);
                d0Var.U(-492369756);
                objA = d0Var.A();
                if (objA == c0.l.f2533s) {
                    objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                iVar = (x.i) objA;
                lVar2 = iVar.f10521a;
                if (!d0Var.L) {
                    jVar = lVar2.f10539b;
                    v4.d.m(jVar, "current");
                    v4.d.m(zVar2, "style");
                    v4.d.m(bVar, "density");
                    v4.d.m(dVar, "fontFamilyResolver");
                    if (v4.d.c(jVar.f10526a.f5765s, str)) {
                        jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                    } else {
                        jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                    }
                    if (lVar2.f10539b != jVar) {
                        lVar2.f10542e.a(y6.l.f10897a);
                        lVar2.f10539b = jVar;
                        iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                    }
                }
                lVar2.getClass();
                v4.d.m(cVar3, "<set-?>");
                lVar2.f10538a = cVar3;
                iVar.f10525e = lVar;
                d0Var.U(959240076);
                d0Var.q(false);
                x.j jVar11118 = lVar2.f10539b;
                k1.z zVar111110 = jVar11118.f10527b;
                n0.o oVar111110 = iVar.f10523c;
                v4.d.m(oVar111110, "<this>");
                v4.d.m(zVar111110, "textStyle");
                n0.o oVarC11117 = oVar2.c(j7.h.m(oVar111110, androidx.compose.ui.platform.t.M, new x.f(jVar11118.f10529d, Integer.MAX_VALUE, zVar111110)).c(iVar.f10524d).c(iVar.f10525e));
                d0Var.U(544976794);
                bVar2 = (w1.b) d0Var.k(t2Var11117);
                iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                oVarR = j7.h.r(d0Var, oVarC11117);
                g1.m.f4551k.getClass();
                kVar = g1.l.f4535b;
                d0Var.U(1405779621);
                if (!(d0Var.f2429a instanceof c0.e)) {
                    c0.e0.w();
                    throw null;
                }
                d0Var.W();
                if (d0Var.L) {
                    d0Var.l(new x.c(kVar));
                } else {
                    d0Var.g0();
                }
                c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                d0Var.q(true);
                d0Var.q(false);
                d0Var.q(false);
                oVar3 = oVar2;
                i30 = i29;
                zVar3 = zVar2;
                cVar4 = cVar3;
                i31 = i28;
                i32 = i20;
                z9 = z8;
            }
            u1VarS = d0Var.s();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
        }
        i14 |= 384;
        i17 = i13 & 8;
        if (i17 != 0) {
            if ((i12 & 7168) == 0) {
                cVar2 = cVar;
                if (d0Var.g(cVar2)) {
                    i18 = 2048;
                } else {
                    i18 = 1024;
                }
                i14 |= i18;
            }
            i19 = i13 & 16;
            if (i19 != 0) {
                if ((57344 & i12) == 0) {
                    i20 = i9;
                    if (d0Var.c(i20)) {
                        i21 = 16384;
                    } else {
                        i21 = 8192;
                    }
                    i14 |= i21;
                }
                i22 = i13 & 32;
                if (i22 != 0) {
                    if ((458752 & i12) == 0) {
                        z8 = z;
                        if (d0Var.f(z8)) {
                            i23 = 131072;
                        } else {
                            i23 = 65536;
                        }
                        i14 |= i23;
                    }
                    i24 = i13 & 64;
                    if (i24 != 0) {
                        i14 |= 1572864;
                    } else if ((i12 & 3670016) == 0) {
                        if (d0Var.c(i10)) {
                            i25 = 1048576;
                        } else {
                            i25 = 524288;
                        }
                        i14 |= i25;
                    }
                    i26 = i13 & 128;
                    if (i26 != 0) {
                        i14 |= 12582912;
                    } else if ((i12 & 29360128) == 0) {
                        if (d0Var.c(i11)) {
                            i27 = 8388608;
                        } else {
                            i27 = 4194304;
                        }
                        i14 |= i27;
                    }
                    if ((i14 & 23967451) == 4793490) {
                        lVar = n0.l.f6638s;
                        if (i33 != 0) {
                            oVar2 = lVar;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i15 != 0) {
                            zVar2 = k1.z.f5892d;
                        } else {
                            zVar2 = zVar;
                        }
                        if (i17 != 0) {
                            cVar3 = x.a.f10500s;
                        } else {
                            cVar3 = cVar2;
                        }
                        if (i19 != 0) {
                            i20 = 1;
                        }
                        if (i22 != 0) {
                            z8 = true;
                        }
                        if (i24 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i10;
                        }
                        if (i26 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i11;
                        }
                        q4.a.J0(i29, i28);
                        a2.a.v(d0Var.k(y.b.f10689a));
                        t2 t2Var11118 = androidx.compose.ui.platform.f1.f973e;
                        bVar = (w1.b) d0Var.k(t2Var11118);
                        dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                        d0Var.U(959238681);
                        d0Var.q(false);
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == c0.l.f2533s) {
                            objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        iVar = (x.i) objA;
                        lVar2 = iVar.f10521a;
                        if (!d0Var.L) {
                            jVar = lVar2.f10539b;
                            v4.d.m(jVar, "current");
                            v4.d.m(zVar2, "style");
                            v4.d.m(bVar, "density");
                            v4.d.m(dVar, "fontFamilyResolver");
                            if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            } else {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            }
                            if (lVar2.f10539b != jVar) {
                                lVar2.f10542e.a(y6.l.f10897a);
                                lVar2.f10539b = jVar;
                                iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                            }
                        }
                        lVar2.getClass();
                        v4.d.m(cVar3, "<set-?>");
                        lVar2.f10538a = cVar3;
                        iVar.f10525e = lVar;
                        d0Var.U(959240076);
                        d0Var.q(false);
                        x.j jVar11119 = lVar2.f10539b;
                        k1.z zVar111111 = jVar11119.f10527b;
                        n0.o oVar111111 = iVar.f10523c;
                        v4.d.m(oVar111111, "<this>");
                        v4.d.m(zVar111111, "textStyle");
                        n0.o oVarC11118 = oVar2.c(j7.h.m(oVar111111, androidx.compose.ui.platform.t.M, new x.f(jVar11119.f10529d, Integer.MAX_VALUE, zVar111111)).c(iVar.f10524d).c(iVar.f10525e));
                        d0Var.U(544976794);
                        bVar2 = (w1.b) d0Var.k(t2Var11118);
                        iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                        h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                        oVarR = j7.h.r(d0Var, oVarC11118);
                        g1.m.f4551k.getClass();
                        kVar = g1.l.f4535b;
                        d0Var.U(1405779621);
                        if (!(d0Var.f2429a instanceof c0.e)) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(new x.c(kVar));
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                        c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                        c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                        c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                        c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                        d0Var.q(true);
                        d0Var.q(false);
                        d0Var.q(false);
                        oVar3 = oVar2;
                        i30 = i29;
                        zVar3 = zVar2;
                        cVar4 = cVar3;
                        i31 = i28;
                        i32 = i20;
                        z9 = z8;
                    } else {
                        lVar = n0.l.f6638s;
                        if (i33 != 0) {
                            oVar2 = lVar;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i15 != 0) {
                            zVar2 = k1.z.f5892d;
                        } else {
                            zVar2 = zVar;
                        }
                        if (i17 != 0) {
                            cVar3 = x.a.f10500s;
                        } else {
                            cVar3 = cVar2;
                        }
                        if (i19 != 0) {
                            i20 = 1;
                        }
                        if (i22 != 0) {
                            z8 = true;
                        }
                        if (i24 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i10;
                        }
                        if (i26 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i11;
                        }
                        q4.a.J0(i29, i28);
                        a2.a.v(d0Var.k(y.b.f10689a));
                        t2 t2Var11119 = androidx.compose.ui.platform.f1.f973e;
                        bVar = (w1.b) d0Var.k(t2Var11119);
                        dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                        d0Var.U(959238681);
                        d0Var.q(false);
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == c0.l.f2533s) {
                            objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        iVar = (x.i) objA;
                        lVar2 = iVar.f10521a;
                        if (!d0Var.L) {
                            jVar = lVar2.f10539b;
                            v4.d.m(jVar, "current");
                            v4.d.m(zVar2, "style");
                            v4.d.m(bVar, "density");
                            v4.d.m(dVar, "fontFamilyResolver");
                            if (v4.d.c(jVar.f10526a.f5765s, str)) {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            } else {
                                jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                            }
                            if (lVar2.f10539b != jVar) {
                                lVar2.f10542e.a(y6.l.f10897a);
                                lVar2.f10539b = jVar;
                                iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                            }
                        }
                        lVar2.getClass();
                        v4.d.m(cVar3, "<set-?>");
                        lVar2.f10538a = cVar3;
                        iVar.f10525e = lVar;
                        d0Var.U(959240076);
                        d0Var.q(false);
                        x.j jVar111110 = lVar2.f10539b;
                        k1.z zVar111112 = jVar111110.f10527b;
                        n0.o oVar111112 = iVar.f10523c;
                        v4.d.m(oVar111112, "<this>");
                        v4.d.m(zVar111112, "textStyle");
                        n0.o oVarC11119 = oVar2.c(j7.h.m(oVar111112, androidx.compose.ui.platform.t.M, new x.f(jVar111110.f10529d, Integer.MAX_VALUE, zVar111112)).c(iVar.f10524d).c(iVar.f10525e));
                        d0Var.U(544976794);
                        bVar2 = (w1.b) d0Var.k(t2Var11119);
                        iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                        h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                        oVarR = j7.h.r(d0Var, oVarC11119);
                        g1.m.f4551k.getClass();
                        kVar = g1.l.f4535b;
                        d0Var.U(1405779621);
                        if (!(d0Var.f2429a instanceof c0.e)) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(new x.c(kVar));
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                        c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                        c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                        c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                        c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                        d0Var.q(true);
                        d0Var.q(false);
                        d0Var.q(false);
                        oVar3 = oVar2;
                        i30 = i29;
                        zVar3 = zVar2;
                        cVar4 = cVar3;
                        i31 = i28;
                        i32 = i20;
                        z9 = z8;
                    }
                    u1VarS = d0Var.s();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
                }
                i14 |= 196608;
                z8 = z;
                i24 = i13 & 64;
                if (i24 != 0) {
                    i14 |= 1572864;
                } else if ((i12 & 3670016) == 0) {
                    if (d0Var.c(i10)) {
                        i25 = 1048576;
                    } else {
                        i25 = 524288;
                    }
                    i14 |= i25;
                }
                i26 = i13 & 128;
                if (i26 != 0) {
                    i14 |= 12582912;
                } else if ((i12 & 29360128) == 0) {
                    if (d0Var.c(i11)) {
                        i27 = 8388608;
                    } else {
                        i27 = 4194304;
                    }
                    i14 |= i27;
                }
                if ((i14 & 23967451) == 4793490) {
                    lVar = n0.l.f6638s;
                    if (i33 != 0) {
                        oVar2 = lVar;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i15 != 0) {
                        zVar2 = k1.z.f5892d;
                    } else {
                        zVar2 = zVar;
                    }
                    if (i17 != 0) {
                        cVar3 = x.a.f10500s;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i19 != 0) {
                        i20 = 1;
                    }
                    if (i22 != 0) {
                        z8 = true;
                    }
                    if (i24 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i10;
                    }
                    if (i26 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i11;
                    }
                    q4.a.J0(i29, i28);
                    a2.a.v(d0Var.k(y.b.f10689a));
                    t2 t2Var111110 = androidx.compose.ui.platform.f1.f973e;
                    bVar = (w1.b) d0Var.k(t2Var111110);
                    dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                    d0Var.U(959238681);
                    d0Var.q(false);
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    if (objA == c0.l.f2533s) {
                        objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    iVar = (x.i) objA;
                    lVar2 = iVar.f10521a;
                    if (!d0Var.L) {
                        jVar = lVar2.f10539b;
                        v4.d.m(jVar, "current");
                        v4.d.m(zVar2, "style");
                        v4.d.m(bVar, "density");
                        v4.d.m(dVar, "fontFamilyResolver");
                        if (v4.d.c(jVar.f10526a.f5765s, str)) {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        } else {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        }
                        if (lVar2.f10539b != jVar) {
                            lVar2.f10542e.a(y6.l.f10897a);
                            lVar2.f10539b = jVar;
                            iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                        }
                    }
                    lVar2.getClass();
                    v4.d.m(cVar3, "<set-?>");
                    lVar2.f10538a = cVar3;
                    iVar.f10525e = lVar;
                    d0Var.U(959240076);
                    d0Var.q(false);
                    x.j jVar111111 = lVar2.f10539b;
                    k1.z zVar111113 = jVar111111.f10527b;
                    n0.o oVar111113 = iVar.f10523c;
                    v4.d.m(oVar111113, "<this>");
                    v4.d.m(zVar111113, "textStyle");
                    n0.o oVarC111110 = oVar2.c(j7.h.m(oVar111113, androidx.compose.ui.platform.t.M, new x.f(jVar111111.f10529d, Integer.MAX_VALUE, zVar111113)).c(iVar.f10524d).c(iVar.f10525e));
                    d0Var.U(544976794);
                    bVar2 = (w1.b) d0Var.k(t2Var111110);
                    iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                    h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                    oVarR = j7.h.r(d0Var, oVarC111110);
                    g1.m.f4551k.getClass();
                    kVar = g1.l.f4535b;
                    d0Var.U(1405779621);
                    if (!(d0Var.f2429a instanceof c0.e)) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(new x.c(kVar));
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                    c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                    c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                    c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                    c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                    d0Var.q(true);
                    d0Var.q(false);
                    d0Var.q(false);
                    oVar3 = oVar2;
                    i30 = i29;
                    zVar3 = zVar2;
                    cVar4 = cVar3;
                    i31 = i28;
                    i32 = i20;
                    z9 = z8;
                } else {
                    lVar = n0.l.f6638s;
                    if (i33 != 0) {
                        oVar2 = lVar;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i15 != 0) {
                        zVar2 = k1.z.f5892d;
                    } else {
                        zVar2 = zVar;
                    }
                    if (i17 != 0) {
                        cVar3 = x.a.f10500s;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i19 != 0) {
                        i20 = 1;
                    }
                    if (i22 != 0) {
                        z8 = true;
                    }
                    if (i24 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i10;
                    }
                    if (i26 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i11;
                    }
                    q4.a.J0(i29, i28);
                    a2.a.v(d0Var.k(y.b.f10689a));
                    t2 t2Var111111 = androidx.compose.ui.platform.f1.f973e;
                    bVar = (w1.b) d0Var.k(t2Var111111);
                    dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                    d0Var.U(959238681);
                    d0Var.q(false);
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    if (objA == c0.l.f2533s) {
                        objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    iVar = (x.i) objA;
                    lVar2 = iVar.f10521a;
                    if (!d0Var.L) {
                        jVar = lVar2.f10539b;
                        v4.d.m(jVar, "current");
                        v4.d.m(zVar2, "style");
                        v4.d.m(bVar, "density");
                        v4.d.m(dVar, "fontFamilyResolver");
                        if (v4.d.c(jVar.f10526a.f5765s, str)) {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        } else {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        }
                        if (lVar2.f10539b != jVar) {
                            lVar2.f10542e.a(y6.l.f10897a);
                            lVar2.f10539b = jVar;
                            iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                        }
                    }
                    lVar2.getClass();
                    v4.d.m(cVar3, "<set-?>");
                    lVar2.f10538a = cVar3;
                    iVar.f10525e = lVar;
                    d0Var.U(959240076);
                    d0Var.q(false);
                    x.j jVar111112 = lVar2.f10539b;
                    k1.z zVar111114 = jVar111112.f10527b;
                    n0.o oVar111114 = iVar.f10523c;
                    v4.d.m(oVar111114, "<this>");
                    v4.d.m(zVar111114, "textStyle");
                    n0.o oVarC111111 = oVar2.c(j7.h.m(oVar111114, androidx.compose.ui.platform.t.M, new x.f(jVar111112.f10529d, Integer.MAX_VALUE, zVar111114)).c(iVar.f10524d).c(iVar.f10525e));
                    d0Var.U(544976794);
                    bVar2 = (w1.b) d0Var.k(t2Var111111);
                    iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                    h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                    oVarR = j7.h.r(d0Var, oVarC111111);
                    g1.m.f4551k.getClass();
                    kVar = g1.l.f4535b;
                    d0Var.U(1405779621);
                    if (!(d0Var.f2429a instanceof c0.e)) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(new x.c(kVar));
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                    c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                    c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                    c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                    c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                    d0Var.q(true);
                    d0Var.q(false);
                    d0Var.q(false);
                    oVar3 = oVar2;
                    i30 = i29;
                    zVar3 = zVar2;
                    cVar4 = cVar3;
                    i31 = i28;
                    i32 = i20;
                    z9 = z8;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
            }
            i14 |= 24576;
            i20 = i9;
            i22 = i13 & 32;
            if (i22 != 0) {
                if ((458752 & i12) == 0) {
                    z8 = z;
                    if (d0Var.f(z8)) {
                        i23 = 131072;
                    } else {
                        i23 = 65536;
                    }
                    i14 |= i23;
                }
                i24 = i13 & 64;
                if (i24 != 0) {
                    i14 |= 1572864;
                } else if ((i12 & 3670016) == 0) {
                    if (d0Var.c(i10)) {
                        i25 = 1048576;
                    } else {
                        i25 = 524288;
                    }
                    i14 |= i25;
                }
                i26 = i13 & 128;
                if (i26 != 0) {
                    i14 |= 12582912;
                } else if ((i12 & 29360128) == 0) {
                    if (d0Var.c(i11)) {
                        i27 = 8388608;
                    } else {
                        i27 = 4194304;
                    }
                    i14 |= i27;
                }
                if ((i14 & 23967451) == 4793490) {
                    lVar = n0.l.f6638s;
                    if (i33 != 0) {
                        oVar2 = lVar;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i15 != 0) {
                        zVar2 = k1.z.f5892d;
                    } else {
                        zVar2 = zVar;
                    }
                    if (i17 != 0) {
                        cVar3 = x.a.f10500s;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i19 != 0) {
                        i20 = 1;
                    }
                    if (i22 != 0) {
                        z8 = true;
                    }
                    if (i24 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i10;
                    }
                    if (i26 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i11;
                    }
                    q4.a.J0(i29, i28);
                    a2.a.v(d0Var.k(y.b.f10689a));
                    t2 t2Var111112 = androidx.compose.ui.platform.f1.f973e;
                    bVar = (w1.b) d0Var.k(t2Var111112);
                    dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                    d0Var.U(959238681);
                    d0Var.q(false);
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    if (objA == c0.l.f2533s) {
                        objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    iVar = (x.i) objA;
                    lVar2 = iVar.f10521a;
                    if (!d0Var.L) {
                        jVar = lVar2.f10539b;
                        v4.d.m(jVar, "current");
                        v4.d.m(zVar2, "style");
                        v4.d.m(bVar, "density");
                        v4.d.m(dVar, "fontFamilyResolver");
                        if (v4.d.c(jVar.f10526a.f5765s, str)) {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        } else {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        }
                        if (lVar2.f10539b != jVar) {
                            lVar2.f10542e.a(y6.l.f10897a);
                            lVar2.f10539b = jVar;
                            iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                        }
                    }
                    lVar2.getClass();
                    v4.d.m(cVar3, "<set-?>");
                    lVar2.f10538a = cVar3;
                    iVar.f10525e = lVar;
                    d0Var.U(959240076);
                    d0Var.q(false);
                    x.j jVar111113 = lVar2.f10539b;
                    k1.z zVar111115 = jVar111113.f10527b;
                    n0.o oVar111115 = iVar.f10523c;
                    v4.d.m(oVar111115, "<this>");
                    v4.d.m(zVar111115, "textStyle");
                    n0.o oVarC111112 = oVar2.c(j7.h.m(oVar111115, androidx.compose.ui.platform.t.M, new x.f(jVar111113.f10529d, Integer.MAX_VALUE, zVar111115)).c(iVar.f10524d).c(iVar.f10525e));
                    d0Var.U(544976794);
                    bVar2 = (w1.b) d0Var.k(t2Var111112);
                    iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                    h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                    oVarR = j7.h.r(d0Var, oVarC111112);
                    g1.m.f4551k.getClass();
                    kVar = g1.l.f4535b;
                    d0Var.U(1405779621);
                    if (!(d0Var.f2429a instanceof c0.e)) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(new x.c(kVar));
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                    c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                    c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                    c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                    c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                    d0Var.q(true);
                    d0Var.q(false);
                    d0Var.q(false);
                    oVar3 = oVar2;
                    i30 = i29;
                    zVar3 = zVar2;
                    cVar4 = cVar3;
                    i31 = i28;
                    i32 = i20;
                    z9 = z8;
                } else {
                    lVar = n0.l.f6638s;
                    if (i33 != 0) {
                        oVar2 = lVar;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i15 != 0) {
                        zVar2 = k1.z.f5892d;
                    } else {
                        zVar2 = zVar;
                    }
                    if (i17 != 0) {
                        cVar3 = x.a.f10500s;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i19 != 0) {
                        i20 = 1;
                    }
                    if (i22 != 0) {
                        z8 = true;
                    }
                    if (i24 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i10;
                    }
                    if (i26 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i11;
                    }
                    q4.a.J0(i29, i28);
                    a2.a.v(d0Var.k(y.b.f10689a));
                    t2 t2Var111113 = androidx.compose.ui.platform.f1.f973e;
                    bVar = (w1.b) d0Var.k(t2Var111113);
                    dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                    d0Var.U(959238681);
                    d0Var.q(false);
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    if (objA == c0.l.f2533s) {
                        objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    iVar = (x.i) objA;
                    lVar2 = iVar.f10521a;
                    if (!d0Var.L) {
                        jVar = lVar2.f10539b;
                        v4.d.m(jVar, "current");
                        v4.d.m(zVar2, "style");
                        v4.d.m(bVar, "density");
                        v4.d.m(dVar, "fontFamilyResolver");
                        if (v4.d.c(jVar.f10526a.f5765s, str)) {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        } else {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        }
                        if (lVar2.f10539b != jVar) {
                            lVar2.f10542e.a(y6.l.f10897a);
                            lVar2.f10539b = jVar;
                            iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                        }
                    }
                    lVar2.getClass();
                    v4.d.m(cVar3, "<set-?>");
                    lVar2.f10538a = cVar3;
                    iVar.f10525e = lVar;
                    d0Var.U(959240076);
                    d0Var.q(false);
                    x.j jVar111114 = lVar2.f10539b;
                    k1.z zVar111116 = jVar111114.f10527b;
                    n0.o oVar111116 = iVar.f10523c;
                    v4.d.m(oVar111116, "<this>");
                    v4.d.m(zVar111116, "textStyle");
                    n0.o oVarC111113 = oVar2.c(j7.h.m(oVar111116, androidx.compose.ui.platform.t.M, new x.f(jVar111114.f10529d, Integer.MAX_VALUE, zVar111116)).c(iVar.f10524d).c(iVar.f10525e));
                    d0Var.U(544976794);
                    bVar2 = (w1.b) d0Var.k(t2Var111113);
                    iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                    h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                    oVarR = j7.h.r(d0Var, oVarC111113);
                    g1.m.f4551k.getClass();
                    kVar = g1.l.f4535b;
                    d0Var.U(1405779621);
                    if (!(d0Var.f2429a instanceof c0.e)) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(new x.c(kVar));
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                    c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                    c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                    c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                    c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                    d0Var.q(true);
                    d0Var.q(false);
                    d0Var.q(false);
                    oVar3 = oVar2;
                    i30 = i29;
                    zVar3 = zVar2;
                    cVar4 = cVar3;
                    i31 = i28;
                    i32 = i20;
                    z9 = z8;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
            }
            i14 |= 196608;
            z8 = z;
            i24 = i13 & 64;
            if (i24 != 0) {
                i14 |= 1572864;
            } else if ((i12 & 3670016) == 0) {
                if (d0Var.c(i10)) {
                    i25 = 1048576;
                } else {
                    i25 = 524288;
                }
                i14 |= i25;
            }
            i26 = i13 & 128;
            if (i26 != 0) {
                i14 |= 12582912;
            } else if ((i12 & 29360128) == 0) {
                if (d0Var.c(i11)) {
                    i27 = 8388608;
                } else {
                    i27 = 4194304;
                }
                i14 |= i27;
            }
            if ((i14 & 23967451) == 4793490) {
                lVar = n0.l.f6638s;
                if (i33 != 0) {
                    oVar2 = lVar;
                } else {
                    oVar2 = oVar;
                }
                if (i15 != 0) {
                    zVar2 = k1.z.f5892d;
                } else {
                    zVar2 = zVar;
                }
                if (i17 != 0) {
                    cVar3 = x.a.f10500s;
                } else {
                    cVar3 = cVar2;
                }
                if (i19 != 0) {
                    i20 = 1;
                }
                if (i22 != 0) {
                    z8 = true;
                }
                if (i24 != 0) {
                    i28 = Integer.MAX_VALUE;
                } else {
                    i28 = i10;
                }
                if (i26 != 0) {
                    i29 = 1;
                } else {
                    i29 = i11;
                }
                q4.a.J0(i29, i28);
                a2.a.v(d0Var.k(y.b.f10689a));
                t2 t2Var111114 = androidx.compose.ui.platform.f1.f973e;
                bVar = (w1.b) d0Var.k(t2Var111114);
                dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                d0Var.U(959238681);
                d0Var.q(false);
                d0Var.U(-492369756);
                objA = d0Var.A();
                if (objA == c0.l.f2533s) {
                    objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                iVar = (x.i) objA;
                lVar2 = iVar.f10521a;
                if (!d0Var.L) {
                    jVar = lVar2.f10539b;
                    v4.d.m(jVar, "current");
                    v4.d.m(zVar2, "style");
                    v4.d.m(bVar, "density");
                    v4.d.m(dVar, "fontFamilyResolver");
                    if (v4.d.c(jVar.f10526a.f5765s, str)) {
                        jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                    } else {
                        jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                    }
                    if (lVar2.f10539b != jVar) {
                        lVar2.f10542e.a(y6.l.f10897a);
                        lVar2.f10539b = jVar;
                        iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                    }
                }
                lVar2.getClass();
                v4.d.m(cVar3, "<set-?>");
                lVar2.f10538a = cVar3;
                iVar.f10525e = lVar;
                d0Var.U(959240076);
                d0Var.q(false);
                x.j jVar111115 = lVar2.f10539b;
                k1.z zVar111117 = jVar111115.f10527b;
                n0.o oVar111117 = iVar.f10523c;
                v4.d.m(oVar111117, "<this>");
                v4.d.m(zVar111117, "textStyle");
                n0.o oVarC111114 = oVar2.c(j7.h.m(oVar111117, androidx.compose.ui.platform.t.M, new x.f(jVar111115.f10529d, Integer.MAX_VALUE, zVar111117)).c(iVar.f10524d).c(iVar.f10525e));
                d0Var.U(544976794);
                bVar2 = (w1.b) d0Var.k(t2Var111114);
                iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                oVarR = j7.h.r(d0Var, oVarC111114);
                g1.m.f4551k.getClass();
                kVar = g1.l.f4535b;
                d0Var.U(1405779621);
                if (!(d0Var.f2429a instanceof c0.e)) {
                    c0.e0.w();
                    throw null;
                }
                d0Var.W();
                if (d0Var.L) {
                    d0Var.l(new x.c(kVar));
                } else {
                    d0Var.g0();
                }
                c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                d0Var.q(true);
                d0Var.q(false);
                d0Var.q(false);
                oVar3 = oVar2;
                i30 = i29;
                zVar3 = zVar2;
                cVar4 = cVar3;
                i31 = i28;
                i32 = i20;
                z9 = z8;
            } else {
                lVar = n0.l.f6638s;
                if (i33 != 0) {
                    oVar2 = lVar;
                } else {
                    oVar2 = oVar;
                }
                if (i15 != 0) {
                    zVar2 = k1.z.f5892d;
                } else {
                    zVar2 = zVar;
                }
                if (i17 != 0) {
                    cVar3 = x.a.f10500s;
                } else {
                    cVar3 = cVar2;
                }
                if (i19 != 0) {
                    i20 = 1;
                }
                if (i22 != 0) {
                    z8 = true;
                }
                if (i24 != 0) {
                    i28 = Integer.MAX_VALUE;
                } else {
                    i28 = i10;
                }
                if (i26 != 0) {
                    i29 = 1;
                } else {
                    i29 = i11;
                }
                q4.a.J0(i29, i28);
                a2.a.v(d0Var.k(y.b.f10689a));
                t2 t2Var111115 = androidx.compose.ui.platform.f1.f973e;
                bVar = (w1.b) d0Var.k(t2Var111115);
                dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                d0Var.U(959238681);
                d0Var.q(false);
                d0Var.U(-492369756);
                objA = d0Var.A();
                if (objA == c0.l.f2533s) {
                    objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                iVar = (x.i) objA;
                lVar2 = iVar.f10521a;
                if (!d0Var.L) {
                    jVar = lVar2.f10539b;
                    v4.d.m(jVar, "current");
                    v4.d.m(zVar2, "style");
                    v4.d.m(bVar, "density");
                    v4.d.m(dVar, "fontFamilyResolver");
                    if (v4.d.c(jVar.f10526a.f5765s, str)) {
                        jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                    } else {
                        jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                    }
                    if (lVar2.f10539b != jVar) {
                        lVar2.f10542e.a(y6.l.f10897a);
                        lVar2.f10539b = jVar;
                        iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                    }
                }
                lVar2.getClass();
                v4.d.m(cVar3, "<set-?>");
                lVar2.f10538a = cVar3;
                iVar.f10525e = lVar;
                d0Var.U(959240076);
                d0Var.q(false);
                x.j jVar111116 = lVar2.f10539b;
                k1.z zVar111118 = jVar111116.f10527b;
                n0.o oVar111118 = iVar.f10523c;
                v4.d.m(oVar111118, "<this>");
                v4.d.m(zVar111118, "textStyle");
                n0.o oVarC111115 = oVar2.c(j7.h.m(oVar111118, androidx.compose.ui.platform.t.M, new x.f(jVar111116.f10529d, Integer.MAX_VALUE, zVar111118)).c(iVar.f10524d).c(iVar.f10525e));
                d0Var.U(544976794);
                bVar2 = (w1.b) d0Var.k(t2Var111115);
                iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                oVarR = j7.h.r(d0Var, oVarC111115);
                g1.m.f4551k.getClass();
                kVar = g1.l.f4535b;
                d0Var.U(1405779621);
                if (!(d0Var.f2429a instanceof c0.e)) {
                    c0.e0.w();
                    throw null;
                }
                d0Var.W();
                if (d0Var.L) {
                    d0Var.l(new x.c(kVar));
                } else {
                    d0Var.g0();
                }
                c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                d0Var.q(true);
                d0Var.q(false);
                d0Var.q(false);
                oVar3 = oVar2;
                i30 = i29;
                zVar3 = zVar2;
                cVar4 = cVar3;
                i31 = i28;
                i32 = i20;
                z9 = z8;
            }
            u1VarS = d0Var.s();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
        }
        i14 |= 3072;
        cVar2 = cVar;
        i19 = i13 & 16;
        if (i19 != 0) {
            if ((57344 & i12) == 0) {
                i20 = i9;
                if (d0Var.c(i20)) {
                    i21 = 16384;
                } else {
                    i21 = 8192;
                }
                i14 |= i21;
            }
            i22 = i13 & 32;
            if (i22 != 0) {
                if ((458752 & i12) == 0) {
                    z8 = z;
                    if (d0Var.f(z8)) {
                        i23 = 131072;
                    } else {
                        i23 = 65536;
                    }
                    i14 |= i23;
                }
                i24 = i13 & 64;
                if (i24 != 0) {
                    i14 |= 1572864;
                } else if ((i12 & 3670016) == 0) {
                    if (d0Var.c(i10)) {
                        i25 = 1048576;
                    } else {
                        i25 = 524288;
                    }
                    i14 |= i25;
                }
                i26 = i13 & 128;
                if (i26 != 0) {
                    i14 |= 12582912;
                } else if ((i12 & 29360128) == 0) {
                    if (d0Var.c(i11)) {
                        i27 = 8388608;
                    } else {
                        i27 = 4194304;
                    }
                    i14 |= i27;
                }
                if ((i14 & 23967451) == 4793490) {
                    lVar = n0.l.f6638s;
                    if (i33 != 0) {
                        oVar2 = lVar;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i15 != 0) {
                        zVar2 = k1.z.f5892d;
                    } else {
                        zVar2 = zVar;
                    }
                    if (i17 != 0) {
                        cVar3 = x.a.f10500s;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i19 != 0) {
                        i20 = 1;
                    }
                    if (i22 != 0) {
                        z8 = true;
                    }
                    if (i24 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i10;
                    }
                    if (i26 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i11;
                    }
                    q4.a.J0(i29, i28);
                    a2.a.v(d0Var.k(y.b.f10689a));
                    t2 t2Var111116 = androidx.compose.ui.platform.f1.f973e;
                    bVar = (w1.b) d0Var.k(t2Var111116);
                    dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                    d0Var.U(959238681);
                    d0Var.q(false);
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    if (objA == c0.l.f2533s) {
                        objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    iVar = (x.i) objA;
                    lVar2 = iVar.f10521a;
                    if (!d0Var.L) {
                        jVar = lVar2.f10539b;
                        v4.d.m(jVar, "current");
                        v4.d.m(zVar2, "style");
                        v4.d.m(bVar, "density");
                        v4.d.m(dVar, "fontFamilyResolver");
                        if (v4.d.c(jVar.f10526a.f5765s, str)) {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        } else {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        }
                        if (lVar2.f10539b != jVar) {
                            lVar2.f10542e.a(y6.l.f10897a);
                            lVar2.f10539b = jVar;
                            iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                        }
                    }
                    lVar2.getClass();
                    v4.d.m(cVar3, "<set-?>");
                    lVar2.f10538a = cVar3;
                    iVar.f10525e = lVar;
                    d0Var.U(959240076);
                    d0Var.q(false);
                    x.j jVar111117 = lVar2.f10539b;
                    k1.z zVar111119 = jVar111117.f10527b;
                    n0.o oVar111119 = iVar.f10523c;
                    v4.d.m(oVar111119, "<this>");
                    v4.d.m(zVar111119, "textStyle");
                    n0.o oVarC111116 = oVar2.c(j7.h.m(oVar111119, androidx.compose.ui.platform.t.M, new x.f(jVar111117.f10529d, Integer.MAX_VALUE, zVar111119)).c(iVar.f10524d).c(iVar.f10525e));
                    d0Var.U(544976794);
                    bVar2 = (w1.b) d0Var.k(t2Var111116);
                    iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                    h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                    oVarR = j7.h.r(d0Var, oVarC111116);
                    g1.m.f4551k.getClass();
                    kVar = g1.l.f4535b;
                    d0Var.U(1405779621);
                    if (!(d0Var.f2429a instanceof c0.e)) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(new x.c(kVar));
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                    c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                    c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                    c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                    c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                    d0Var.q(true);
                    d0Var.q(false);
                    d0Var.q(false);
                    oVar3 = oVar2;
                    i30 = i29;
                    zVar3 = zVar2;
                    cVar4 = cVar3;
                    i31 = i28;
                    i32 = i20;
                    z9 = z8;
                } else {
                    lVar = n0.l.f6638s;
                    if (i33 != 0) {
                        oVar2 = lVar;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i15 != 0) {
                        zVar2 = k1.z.f5892d;
                    } else {
                        zVar2 = zVar;
                    }
                    if (i17 != 0) {
                        cVar3 = x.a.f10500s;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i19 != 0) {
                        i20 = 1;
                    }
                    if (i22 != 0) {
                        z8 = true;
                    }
                    if (i24 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i10;
                    }
                    if (i26 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i11;
                    }
                    q4.a.J0(i29, i28);
                    a2.a.v(d0Var.k(y.b.f10689a));
                    t2 t2Var111117 = androidx.compose.ui.platform.f1.f973e;
                    bVar = (w1.b) d0Var.k(t2Var111117);
                    dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                    d0Var.U(959238681);
                    d0Var.q(false);
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    if (objA == c0.l.f2533s) {
                        objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    iVar = (x.i) objA;
                    lVar2 = iVar.f10521a;
                    if (!d0Var.L) {
                        jVar = lVar2.f10539b;
                        v4.d.m(jVar, "current");
                        v4.d.m(zVar2, "style");
                        v4.d.m(bVar, "density");
                        v4.d.m(dVar, "fontFamilyResolver");
                        if (v4.d.c(jVar.f10526a.f5765s, str)) {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        } else {
                            jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                        }
                        if (lVar2.f10539b != jVar) {
                            lVar2.f10542e.a(y6.l.f10897a);
                            lVar2.f10539b = jVar;
                            iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                        }
                    }
                    lVar2.getClass();
                    v4.d.m(cVar3, "<set-?>");
                    lVar2.f10538a = cVar3;
                    iVar.f10525e = lVar;
                    d0Var.U(959240076);
                    d0Var.q(false);
                    x.j jVar111118 = lVar2.f10539b;
                    k1.z zVar1111110 = jVar111118.f10527b;
                    n0.o oVar1111110 = iVar.f10523c;
                    v4.d.m(oVar1111110, "<this>");
                    v4.d.m(zVar1111110, "textStyle");
                    n0.o oVarC111117 = oVar2.c(j7.h.m(oVar1111110, androidx.compose.ui.platform.t.M, new x.f(jVar111118.f10529d, Integer.MAX_VALUE, zVar1111110)).c(iVar.f10524d).c(iVar.f10525e));
                    d0Var.U(544976794);
                    bVar2 = (w1.b) d0Var.k(t2Var111117);
                    iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                    h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                    oVarR = j7.h.r(d0Var, oVarC111117);
                    g1.m.f4551k.getClass();
                    kVar = g1.l.f4535b;
                    d0Var.U(1405779621);
                    if (!(d0Var.f2429a instanceof c0.e)) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(new x.c(kVar));
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                    c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                    c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                    c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                    c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                    d0Var.q(true);
                    d0Var.q(false);
                    d0Var.q(false);
                    oVar3 = oVar2;
                    i30 = i29;
                    zVar3 = zVar2;
                    cVar4 = cVar3;
                    i31 = i28;
                    i32 = i20;
                    z9 = z8;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
            }
            i14 |= 196608;
            z8 = z;
            i24 = i13 & 64;
            if (i24 != 0) {
                i14 |= 1572864;
            } else if ((i12 & 3670016) == 0) {
                if (d0Var.c(i10)) {
                    i25 = 1048576;
                } else {
                    i25 = 524288;
                }
                i14 |= i25;
            }
            i26 = i13 & 128;
            if (i26 != 0) {
                i14 |= 12582912;
            } else if ((i12 & 29360128) == 0) {
                if (d0Var.c(i11)) {
                    i27 = 8388608;
                } else {
                    i27 = 4194304;
                }
                i14 |= i27;
            }
            if ((i14 & 23967451) == 4793490) {
                lVar = n0.l.f6638s;
                if (i33 != 0) {
                    oVar2 = lVar;
                } else {
                    oVar2 = oVar;
                }
                if (i15 != 0) {
                    zVar2 = k1.z.f5892d;
                } else {
                    zVar2 = zVar;
                }
                if (i17 != 0) {
                    cVar3 = x.a.f10500s;
                } else {
                    cVar3 = cVar2;
                }
                if (i19 != 0) {
                    i20 = 1;
                }
                if (i22 != 0) {
                    z8 = true;
                }
                if (i24 != 0) {
                    i28 = Integer.MAX_VALUE;
                } else {
                    i28 = i10;
                }
                if (i26 != 0) {
                    i29 = 1;
                } else {
                    i29 = i11;
                }
                q4.a.J0(i29, i28);
                a2.a.v(d0Var.k(y.b.f10689a));
                t2 t2Var111118 = androidx.compose.ui.platform.f1.f973e;
                bVar = (w1.b) d0Var.k(t2Var111118);
                dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                d0Var.U(959238681);
                d0Var.q(false);
                d0Var.U(-492369756);
                objA = d0Var.A();
                if (objA == c0.l.f2533s) {
                    objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                iVar = (x.i) objA;
                lVar2 = iVar.f10521a;
                if (!d0Var.L) {
                    jVar = lVar2.f10539b;
                    v4.d.m(jVar, "current");
                    v4.d.m(zVar2, "style");
                    v4.d.m(bVar, "density");
                    v4.d.m(dVar, "fontFamilyResolver");
                    if (v4.d.c(jVar.f10526a.f5765s, str)) {
                        jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                    } else {
                        jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                    }
                    if (lVar2.f10539b != jVar) {
                        lVar2.f10542e.a(y6.l.f10897a);
                        lVar2.f10539b = jVar;
                        iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                    }
                }
                lVar2.getClass();
                v4.d.m(cVar3, "<set-?>");
                lVar2.f10538a = cVar3;
                iVar.f10525e = lVar;
                d0Var.U(959240076);
                d0Var.q(false);
                x.j jVar111119 = lVar2.f10539b;
                k1.z zVar1111111 = jVar111119.f10527b;
                n0.o oVar1111111 = iVar.f10523c;
                v4.d.m(oVar1111111, "<this>");
                v4.d.m(zVar1111111, "textStyle");
                n0.o oVarC111118 = oVar2.c(j7.h.m(oVar1111111, androidx.compose.ui.platform.t.M, new x.f(jVar111119.f10529d, Integer.MAX_VALUE, zVar1111111)).c(iVar.f10524d).c(iVar.f10525e));
                d0Var.U(544976794);
                bVar2 = (w1.b) d0Var.k(t2Var111118);
                iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                oVarR = j7.h.r(d0Var, oVarC111118);
                g1.m.f4551k.getClass();
                kVar = g1.l.f4535b;
                d0Var.U(1405779621);
                if (!(d0Var.f2429a instanceof c0.e)) {
                    c0.e0.w();
                    throw null;
                }
                d0Var.W();
                if (d0Var.L) {
                    d0Var.l(new x.c(kVar));
                } else {
                    d0Var.g0();
                }
                c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                d0Var.q(true);
                d0Var.q(false);
                d0Var.q(false);
                oVar3 = oVar2;
                i30 = i29;
                zVar3 = zVar2;
                cVar4 = cVar3;
                i31 = i28;
                i32 = i20;
                z9 = z8;
            } else {
                lVar = n0.l.f6638s;
                if (i33 != 0) {
                    oVar2 = lVar;
                } else {
                    oVar2 = oVar;
                }
                if (i15 != 0) {
                    zVar2 = k1.z.f5892d;
                } else {
                    zVar2 = zVar;
                }
                if (i17 != 0) {
                    cVar3 = x.a.f10500s;
                } else {
                    cVar3 = cVar2;
                }
                if (i19 != 0) {
                    i20 = 1;
                }
                if (i22 != 0) {
                    z8 = true;
                }
                if (i24 != 0) {
                    i28 = Integer.MAX_VALUE;
                } else {
                    i28 = i10;
                }
                if (i26 != 0) {
                    i29 = 1;
                } else {
                    i29 = i11;
                }
                q4.a.J0(i29, i28);
                a2.a.v(d0Var.k(y.b.f10689a));
                t2 t2Var111119 = androidx.compose.ui.platform.f1.f973e;
                bVar = (w1.b) d0Var.k(t2Var111119);
                dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                d0Var.U(959238681);
                d0Var.q(false);
                d0Var.U(-492369756);
                objA = d0Var.A();
                if (objA == c0.l.f2533s) {
                    objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                iVar = (x.i) objA;
                lVar2 = iVar.f10521a;
                if (!d0Var.L) {
                    jVar = lVar2.f10539b;
                    v4.d.m(jVar, "current");
                    v4.d.m(zVar2, "style");
                    v4.d.m(bVar, "density");
                    v4.d.m(dVar, "fontFamilyResolver");
                    if (v4.d.c(jVar.f10526a.f5765s, str)) {
                        jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                    } else {
                        jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                    }
                    if (lVar2.f10539b != jVar) {
                        lVar2.f10542e.a(y6.l.f10897a);
                        lVar2.f10539b = jVar;
                        iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                    }
                }
                lVar2.getClass();
                v4.d.m(cVar3, "<set-?>");
                lVar2.f10538a = cVar3;
                iVar.f10525e = lVar;
                d0Var.U(959240076);
                d0Var.q(false);
                x.j jVar1111110 = lVar2.f10539b;
                k1.z zVar1111112 = jVar1111110.f10527b;
                n0.o oVar1111112 = iVar.f10523c;
                v4.d.m(oVar1111112, "<this>");
                v4.d.m(zVar1111112, "textStyle");
                n0.o oVarC111119 = oVar2.c(j7.h.m(oVar1111112, androidx.compose.ui.platform.t.M, new x.f(jVar1111110.f10529d, Integer.MAX_VALUE, zVar1111112)).c(iVar.f10524d).c(iVar.f10525e));
                d0Var.U(544976794);
                bVar2 = (w1.b) d0Var.k(t2Var111119);
                iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                oVarR = j7.h.r(d0Var, oVarC111119);
                g1.m.f4551k.getClass();
                kVar = g1.l.f4535b;
                d0Var.U(1405779621);
                if (!(d0Var.f2429a instanceof c0.e)) {
                    c0.e0.w();
                    throw null;
                }
                d0Var.W();
                if (d0Var.L) {
                    d0Var.l(new x.c(kVar));
                } else {
                    d0Var.g0();
                }
                c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                d0Var.q(true);
                d0Var.q(false);
                d0Var.q(false);
                oVar3 = oVar2;
                i30 = i29;
                zVar3 = zVar2;
                cVar4 = cVar3;
                i31 = i28;
                i32 = i20;
                z9 = z8;
            }
            u1VarS = d0Var.s();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
        }
        i14 |= 24576;
        i20 = i9;
        i22 = i13 & 32;
        if (i22 != 0) {
            if ((458752 & i12) == 0) {
                z8 = z;
                if (d0Var.f(z8)) {
                    i23 = 131072;
                } else {
                    i23 = 65536;
                }
                i14 |= i23;
            }
            i24 = i13 & 64;
            if (i24 != 0) {
                i14 |= 1572864;
            } else if ((i12 & 3670016) == 0) {
                if (d0Var.c(i10)) {
                    i25 = 1048576;
                } else {
                    i25 = 524288;
                }
                i14 |= i25;
            }
            i26 = i13 & 128;
            if (i26 != 0) {
                i14 |= 12582912;
            } else if ((i12 & 29360128) == 0) {
                if (d0Var.c(i11)) {
                    i27 = 8388608;
                } else {
                    i27 = 4194304;
                }
                i14 |= i27;
            }
            if ((i14 & 23967451) == 4793490) {
                lVar = n0.l.f6638s;
                if (i33 != 0) {
                    oVar2 = lVar;
                } else {
                    oVar2 = oVar;
                }
                if (i15 != 0) {
                    zVar2 = k1.z.f5892d;
                } else {
                    zVar2 = zVar;
                }
                if (i17 != 0) {
                    cVar3 = x.a.f10500s;
                } else {
                    cVar3 = cVar2;
                }
                if (i19 != 0) {
                    i20 = 1;
                }
                if (i22 != 0) {
                    z8 = true;
                }
                if (i24 != 0) {
                    i28 = Integer.MAX_VALUE;
                } else {
                    i28 = i10;
                }
                if (i26 != 0) {
                    i29 = 1;
                } else {
                    i29 = i11;
                }
                q4.a.J0(i29, i28);
                a2.a.v(d0Var.k(y.b.f10689a));
                t2 t2Var1111110 = androidx.compose.ui.platform.f1.f973e;
                bVar = (w1.b) d0Var.k(t2Var1111110);
                dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                d0Var.U(959238681);
                d0Var.q(false);
                d0Var.U(-492369756);
                objA = d0Var.A();
                if (objA == c0.l.f2533s) {
                    objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                iVar = (x.i) objA;
                lVar2 = iVar.f10521a;
                if (!d0Var.L) {
                    jVar = lVar2.f10539b;
                    v4.d.m(jVar, "current");
                    v4.d.m(zVar2, "style");
                    v4.d.m(bVar, "density");
                    v4.d.m(dVar, "fontFamilyResolver");
                    if (v4.d.c(jVar.f10526a.f5765s, str)) {
                        jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                    } else {
                        jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                    }
                    if (lVar2.f10539b != jVar) {
                        lVar2.f10542e.a(y6.l.f10897a);
                        lVar2.f10539b = jVar;
                        iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                    }
                }
                lVar2.getClass();
                v4.d.m(cVar3, "<set-?>");
                lVar2.f10538a = cVar3;
                iVar.f10525e = lVar;
                d0Var.U(959240076);
                d0Var.q(false);
                x.j jVar1111111 = lVar2.f10539b;
                k1.z zVar1111113 = jVar1111111.f10527b;
                n0.o oVar1111113 = iVar.f10523c;
                v4.d.m(oVar1111113, "<this>");
                v4.d.m(zVar1111113, "textStyle");
                n0.o oVarC1111110 = oVar2.c(j7.h.m(oVar1111113, androidx.compose.ui.platform.t.M, new x.f(jVar1111111.f10529d, Integer.MAX_VALUE, zVar1111113)).c(iVar.f10524d).c(iVar.f10525e));
                d0Var.U(544976794);
                bVar2 = (w1.b) d0Var.k(t2Var1111110);
                iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                oVarR = j7.h.r(d0Var, oVarC1111110);
                g1.m.f4551k.getClass();
                kVar = g1.l.f4535b;
                d0Var.U(1405779621);
                if (!(d0Var.f2429a instanceof c0.e)) {
                    c0.e0.w();
                    throw null;
                }
                d0Var.W();
                if (d0Var.L) {
                    d0Var.l(new x.c(kVar));
                } else {
                    d0Var.g0();
                }
                c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                d0Var.q(true);
                d0Var.q(false);
                d0Var.q(false);
                oVar3 = oVar2;
                i30 = i29;
                zVar3 = zVar2;
                cVar4 = cVar3;
                i31 = i28;
                i32 = i20;
                z9 = z8;
            } else {
                lVar = n0.l.f6638s;
                if (i33 != 0) {
                    oVar2 = lVar;
                } else {
                    oVar2 = oVar;
                }
                if (i15 != 0) {
                    zVar2 = k1.z.f5892d;
                } else {
                    zVar2 = zVar;
                }
                if (i17 != 0) {
                    cVar3 = x.a.f10500s;
                } else {
                    cVar3 = cVar2;
                }
                if (i19 != 0) {
                    i20 = 1;
                }
                if (i22 != 0) {
                    z8 = true;
                }
                if (i24 != 0) {
                    i28 = Integer.MAX_VALUE;
                } else {
                    i28 = i10;
                }
                if (i26 != 0) {
                    i29 = 1;
                } else {
                    i29 = i11;
                }
                q4.a.J0(i29, i28);
                a2.a.v(d0Var.k(y.b.f10689a));
                t2 t2Var1111111 = androidx.compose.ui.platform.f1.f973e;
                bVar = (w1.b) d0Var.k(t2Var1111111);
                dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
                d0Var.U(959238681);
                d0Var.q(false);
                d0Var.U(-492369756);
                objA = d0Var.A();
                if (objA == c0.l.f2533s) {
                    objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                iVar = (x.i) objA;
                lVar2 = iVar.f10521a;
                if (!d0Var.L) {
                    jVar = lVar2.f10539b;
                    v4.d.m(jVar, "current");
                    v4.d.m(zVar2, "style");
                    v4.d.m(bVar, "density");
                    v4.d.m(dVar, "fontFamilyResolver");
                    if (v4.d.c(jVar.f10526a.f5765s, str)) {
                        jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                    } else {
                        jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                    }
                    if (lVar2.f10539b != jVar) {
                        lVar2.f10542e.a(y6.l.f10897a);
                        lVar2.f10539b = jVar;
                        iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                    }
                }
                lVar2.getClass();
                v4.d.m(cVar3, "<set-?>");
                lVar2.f10538a = cVar3;
                iVar.f10525e = lVar;
                d0Var.U(959240076);
                d0Var.q(false);
                x.j jVar1111112 = lVar2.f10539b;
                k1.z zVar1111114 = jVar1111112.f10527b;
                n0.o oVar1111114 = iVar.f10523c;
                v4.d.m(oVar1111114, "<this>");
                v4.d.m(zVar1111114, "textStyle");
                n0.o oVarC1111111 = oVar2.c(j7.h.m(oVar1111114, androidx.compose.ui.platform.t.M, new x.f(jVar1111112.f10529d, Integer.MAX_VALUE, zVar1111114)).c(iVar.f10524d).c(iVar.f10525e));
                d0Var.U(544976794);
                bVar2 = (w1.b) d0Var.k(t2Var1111111);
                iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
                h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                oVarR = j7.h.r(d0Var, oVarC1111111);
                g1.m.f4551k.getClass();
                kVar = g1.l.f4535b;
                d0Var.U(1405779621);
                if (!(d0Var.f2429a instanceof c0.e)) {
                    c0.e0.w();
                    throw null;
                }
                d0Var.W();
                if (d0Var.L) {
                    d0Var.l(new x.c(kVar));
                } else {
                    d0Var.g0();
                }
                c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
                c0.e0.G(d0Var, bVar2, g1.l.f4537d);
                c0.e0.G(d0Var, iVar2, g1.l.f4539f);
                c0.e0.G(d0Var, h2Var, g1.l.f4540g);
                c0.e0.G(d0Var, oVarR, g1.l.f4536c);
                d0Var.q(true);
                d0Var.q(false);
                d0Var.q(false);
                oVar3 = oVar2;
                i30 = i29;
                zVar3 = zVar2;
                cVar4 = cVar3;
                i31 = i28;
                i32 = i20;
                z9 = z8;
            }
            u1VarS = d0Var.s();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
        }
        i14 |= 196608;
        z8 = z;
        i24 = i13 & 64;
        if (i24 != 0) {
            i14 |= 1572864;
        } else if ((i12 & 3670016) == 0) {
            if (d0Var.c(i10)) {
                i25 = 1048576;
            } else {
                i25 = 524288;
            }
            i14 |= i25;
        }
        i26 = i13 & 128;
        if (i26 != 0) {
            i14 |= 12582912;
        } else if ((i12 & 29360128) == 0) {
            if (d0Var.c(i11)) {
                i27 = 8388608;
            } else {
                i27 = 4194304;
            }
            i14 |= i27;
        }
        if ((i14 & 23967451) == 4793490) {
            lVar = n0.l.f6638s;
            if (i33 != 0) {
                oVar2 = lVar;
            } else {
                oVar2 = oVar;
            }
            if (i15 != 0) {
                zVar2 = k1.z.f5892d;
            } else {
                zVar2 = zVar;
            }
            if (i17 != 0) {
                cVar3 = x.a.f10500s;
            } else {
                cVar3 = cVar2;
            }
            if (i19 != 0) {
                i20 = 1;
            }
            if (i22 != 0) {
                z8 = true;
            }
            if (i24 != 0) {
                i28 = Integer.MAX_VALUE;
            } else {
                i28 = i10;
            }
            if (i26 != 0) {
                i29 = 1;
            } else {
                i29 = i11;
            }
            q4.a.J0(i29, i28);
            a2.a.v(d0Var.k(y.b.f10689a));
            t2 t2Var1111112 = androidx.compose.ui.platform.f1.f973e;
            bVar = (w1.b) d0Var.k(t2Var1111112);
            dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
            d0Var.U(959238681);
            d0Var.q(false);
            d0Var.U(-492369756);
            objA = d0Var.A();
            if (objA == c0.l.f2533s) {
                objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                d0Var.e0(objA);
            }
            d0Var.q(false);
            iVar = (x.i) objA;
            lVar2 = iVar.f10521a;
            if (!d0Var.L) {
                jVar = lVar2.f10539b;
                v4.d.m(jVar, "current");
                v4.d.m(zVar2, "style");
                v4.d.m(bVar, "density");
                v4.d.m(dVar, "fontFamilyResolver");
                if (v4.d.c(jVar.f10526a.f5765s, str)) {
                    jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                } else {
                    jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                }
                if (lVar2.f10539b != jVar) {
                    lVar2.f10542e.a(y6.l.f10897a);
                    lVar2.f10539b = jVar;
                    iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                }
            }
            lVar2.getClass();
            v4.d.m(cVar3, "<set-?>");
            lVar2.f10538a = cVar3;
            iVar.f10525e = lVar;
            d0Var.U(959240076);
            d0Var.q(false);
            x.j jVar1111113 = lVar2.f10539b;
            k1.z zVar1111115 = jVar1111113.f10527b;
            n0.o oVar1111115 = iVar.f10523c;
            v4.d.m(oVar1111115, "<this>");
            v4.d.m(zVar1111115, "textStyle");
            n0.o oVarC1111112 = oVar2.c(j7.h.m(oVar1111115, androidx.compose.ui.platform.t.M, new x.f(jVar1111113.f10529d, Integer.MAX_VALUE, zVar1111115)).c(iVar.f10524d).c(iVar.f10525e));
            d0Var.U(544976794);
            bVar2 = (w1.b) d0Var.k(t2Var1111112);
            iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
            h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
            oVarR = j7.h.r(d0Var, oVarC1111112);
            g1.m.f4551k.getClass();
            kVar = g1.l.f4535b;
            d0Var.U(1405779621);
            if (!(d0Var.f2429a instanceof c0.e)) {
                c0.e0.w();
                throw null;
            }
            d0Var.W();
            if (d0Var.L) {
                d0Var.l(new x.c(kVar));
            } else {
                d0Var.g0();
            }
            c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
            c0.e0.G(d0Var, bVar2, g1.l.f4537d);
            c0.e0.G(d0Var, iVar2, g1.l.f4539f);
            c0.e0.G(d0Var, h2Var, g1.l.f4540g);
            c0.e0.G(d0Var, oVarR, g1.l.f4536c);
            d0Var.q(true);
            d0Var.q(false);
            d0Var.q(false);
            oVar3 = oVar2;
            i30 = i29;
            zVar3 = zVar2;
            cVar4 = cVar3;
            i31 = i28;
            i32 = i20;
            z9 = z8;
        } else {
            lVar = n0.l.f6638s;
            if (i33 != 0) {
                oVar2 = lVar;
            } else {
                oVar2 = oVar;
            }
            if (i15 != 0) {
                zVar2 = k1.z.f5892d;
            } else {
                zVar2 = zVar;
            }
            if (i17 != 0) {
                cVar3 = x.a.f10500s;
            } else {
                cVar3 = cVar2;
            }
            if (i19 != 0) {
                i20 = 1;
            }
            if (i22 != 0) {
                z8 = true;
            }
            if (i24 != 0) {
                i28 = Integer.MAX_VALUE;
            } else {
                i28 = i10;
            }
            if (i26 != 0) {
                i29 = 1;
            } else {
                i29 = i11;
            }
            q4.a.J0(i29, i28);
            a2.a.v(d0Var.k(y.b.f10689a));
            t2 t2Var1111113 = androidx.compose.ui.platform.f1.f973e;
            bVar = (w1.b) d0Var.k(t2Var1111113);
            dVar = (p1.d) d0Var.k(androidx.compose.ui.platform.f1.f976h);
            d0Var.U(959238681);
            d0Var.q(false);
            d0Var.U(-492369756);
            objA = d0Var.A();
            if (objA == c0.l.f2533s) {
                objA = new x.i(new x.l(new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar)));
                d0Var.e0(objA);
            }
            d0Var.q(false);
            iVar = (x.i) objA;
            lVar2 = iVar.f10521a;
            if (!d0Var.L) {
                jVar = lVar2.f10539b;
                v4.d.m(jVar, "current");
                v4.d.m(zVar2, "style");
                v4.d.m(bVar, "density");
                v4.d.m(dVar, "fontFamilyResolver");
                if (v4.d.c(jVar.f10526a.f5765s, str)) {
                    jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                } else {
                    jVar = new x.j(new k1.c(str), zVar2, i28, i29, z8, i20, bVar, dVar);
                }
                if (lVar2.f10539b != jVar) {
                    lVar2.f10542e.a(y6.l.f10897a);
                    lVar2.f10539b = jVar;
                    iVar.f10524d = q4.a.v0(lVar, false, new r.p(jVar.f10526a, 8, iVar));
                }
            }
            lVar2.getClass();
            v4.d.m(cVar3, "<set-?>");
            lVar2.f10538a = cVar3;
            iVar.f10525e = lVar;
            d0Var.U(959240076);
            d0Var.q(false);
            x.j jVar1111114 = lVar2.f10539b;
            k1.z zVar1111116 = jVar1111114.f10527b;
            n0.o oVar1111116 = iVar.f10523c;
            v4.d.m(oVar1111116, "<this>");
            v4.d.m(zVar1111116, "textStyle");
            n0.o oVarC1111113 = oVar2.c(j7.h.m(oVar1111116, androidx.compose.ui.platform.t.M, new x.f(jVar1111114.f10529d, Integer.MAX_VALUE, zVar1111116)).c(iVar.f10524d).c(iVar.f10525e));
            d0Var.U(544976794);
            bVar2 = (w1.b) d0Var.k(t2Var1111113);
            iVar2 = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
            h2Var = (h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
            oVarR = j7.h.r(d0Var, oVarC1111113);
            g1.m.f4551k.getClass();
            kVar = g1.l.f4535b;
            d0Var.U(1405779621);
            if (!(d0Var.f2429a instanceof c0.e)) {
                c0.e0.w();
                throw null;
            }
            d0Var.W();
            if (d0Var.L) {
                d0Var.l(new x.c(kVar));
            } else {
                d0Var.g0();
            }
            c0.e0.G(d0Var, iVar.f10522b, g1.l.f4538e);
            c0.e0.G(d0Var, bVar2, g1.l.f4537d);
            c0.e0.G(d0Var, iVar2, g1.l.f4539f);
            c0.e0.G(d0Var, h2Var, g1.l.f4540g);
            c0.e0.G(d0Var, oVarR, g1.l.f4536c);
            d0Var.q(true);
            d0Var.q(false);
            d0Var.q(false);
            oVar3 = oVar2;
            i30 = i29;
            zVar3 = zVar2;
            cVar4 = cVar3;
            i31 = i28;
            i32 = i20;
            z9 = z8;
        }
        u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new x.b(str, oVar3, zVar3, cVar4, i32, z9, i31, i30, i12, i13);
    }

    public static u7.c b(int i9, u7.a aVar, int i10) {
        u7.c mVar;
        if ((i10 & 1) != 0) {
            i9 = 0;
        }
        int i11 = i10 & 2;
        u7.a aVar2 = u7.a.f9016s;
        if (i11 != 0) {
            aVar = aVar2;
        }
        if (i9 != -2) {
            if (i9 == -1) {
                if (aVar == aVar2) {
                    return new u7.m(1, u7.a.f9017t, null);
                }
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
            }
            if (i9 != 0) {
                if (i9 != Integer.MAX_VALUE) {
                    return aVar == aVar2 ? new u7.c(null, i9) : new u7.m(i9, aVar, null);
                }
                return new u7.c(null, Integer.MAX_VALUE);
            }
            mVar = aVar == aVar2 ? new u7.c(null, 0) : new u7.m(1, aVar, null);
        } else if (aVar == aVar2) {
            u7.g.f9051q.getClass();
            mVar = new u7.c(null, u7.f.f9050b);
        } else {
            mVar = new u7.m(1, aVar, null);
        }
        return mVar;
    }

    public static final long c(float f9, float f10) {
        long jFloatToIntBits = (((long) Float.floatToIntBits(f10)) & 4294967295L) | (Float.floatToIntBits(f9) << 32);
        int i9 = r0.a.f7778b;
        return jFloatToIntBits;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0042  */
    /* JADX WARN: Code duplicated, block: B:28:0x0046  */
    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0050  */
    /* JADX WARN: Code duplicated, block: B:34:0x0055  */
    /* JADX WARN: Code duplicated, block: B:42:0x006b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0073  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:53:0x008b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0090  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    public static final void d(n0.o oVar, float f9, long j5, c0.m mVar, int i9, int i10) {
        int i11;
        long j9;
        n0.o oVar2;
        float f10;
        float density;
        long j10;
        c0.u1 u1VarS;
        c0.d0 d0Var = (c0.d0) mVar;
        d0Var.V(1562471785);
        int i12 = i10 & 1;
        if (i12 != 0) {
            i11 = i9 | 6;
        } else if ((i9 & 14) == 0) {
            i11 = (d0Var.e(oVar) ? 4 : 2) | i9;
        } else {
            i11 = i9;
        }
        int i13 = i10 & 2;
        if (i13 == 0) {
            if ((i9 & 112) == 0) {
                i11 |= d0Var.b(f9) ? 32 : 16;
            }
            if ((i9 & 896) == 0) {
                if ((i10 & 4) == 0) {
                    j9 = j5;
                    int i14 = d0Var.d(j5) ? 256 : 128;
                    i11 |= i14;
                } else {
                    j9 = j5;
                }
                i11 |= i14;
            } else {
                j9 = j5;
            }
            if ((i11 & 731) == 146 || !d0Var.x()) {
                d0Var.R();
                if ((i9 & 1) != 0 || d0Var.w()) {
                    if (i12 != 0) {
                        oVar2 = n0.l.f6638s;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i13 != 0) {
                        f10 = androidx.compose.material3.h.f778a;
                    } else {
                        f10 = f9;
                    }
                    if ((i10 & 4) != 0) {
                        float f11 = androidx.compose.material3.h.f778a;
                        d0Var.U(77461041);
                        float f12 = b0.c.f2032a;
                        long jC = androidx.compose.material3.e.c(19, d0Var);
                        d0Var.q(false);
                        j9 = jC;
                    }
                } else {
                    d0Var.P();
                    oVar2 = oVar;
                    f10 = f9;
                }
                d0Var.r();
                d0Var.U(1232935509);
                if (w1.d.a(f10, 0.0f)) {
                    density = 1.0f / ((w1.b) d0Var.k(androidx.compose.ui.platform.f1.f973e)).getDensity();
                } else {
                    density = f10;
                }
                d0Var.q(false);
                u.o.a(j7.h.l(u.k0.c(u.k0.b(oVar2, 1.0f), density), j9, s0.z.f8414a), d0Var, 0);
            } else {
                d0Var.P();
                oVar2 = oVar;
                f10 = f9;
            }
            j10 = j9;
            u1VarS = d0Var.s();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new androidx.compose.material3.i(oVar2, f10, j10, i9, i10);
        }
        i11 |= 48;
        if ((i9 & 896) == 0) {
            if ((i10 & 4) == 0) {
                j9 = j5;
                if (d0Var.d(j5)) {
                }
                i11 |= i14;
            } else {
                j9 = j5;
            }
            i11 |= i14;
        } else {
            j9 = j5;
        }
        if ((i11 & 731) == 146) {
            d0Var.R();
            if ((i9 & 1) != 0) {
                if (i12 != 0) {
                    oVar2 = n0.l.f6638s;
                } else {
                    oVar2 = oVar;
                }
                if (i13 != 0) {
                    f10 = androidx.compose.material3.h.f778a;
                } else {
                    f10 = f9;
                }
                if ((i10 & 4) != 0) {
                    float f13 = androidx.compose.material3.h.f778a;
                    d0Var.U(77461041);
                    float f14 = b0.c.f2032a;
                    long jC2 = androidx.compose.material3.e.c(19, d0Var);
                    d0Var.q(false);
                    j9 = jC2;
                }
            } else {
                if (i12 != 0) {
                    oVar2 = n0.l.f6638s;
                } else {
                    oVar2 = oVar;
                }
                if (i13 != 0) {
                    f10 = androidx.compose.material3.h.f778a;
                } else {
                    f10 = f9;
                }
                if ((i10 & 4) != 0) {
                    float f15 = androidx.compose.material3.h.f778a;
                    d0Var.U(77461041);
                    float f16 = b0.c.f2032a;
                    long jC3 = androidx.compose.material3.e.c(19, d0Var);
                    d0Var.q(false);
                    j9 = jC3;
                }
            }
            d0Var.r();
            d0Var.U(1232935509);
            if (w1.d.a(f10, 0.0f)) {
                density = 1.0f / ((w1.b) d0Var.k(androidx.compose.ui.platform.f1.f973e)).getDensity();
            } else {
                density = f10;
            }
            d0Var.q(false);
            u.o.a(j7.h.l(u.k0.c(u.k0.b(oVar2, 1.0f), density), j9, s0.z.f8414a), d0Var, 0);
        } else {
            d0Var.R();
            if ((i9 & 1) != 0) {
                if (i12 != 0) {
                    oVar2 = n0.l.f6638s;
                } else {
                    oVar2 = oVar;
                }
                if (i13 != 0) {
                    f10 = androidx.compose.material3.h.f778a;
                } else {
                    f10 = f9;
                }
                if ((i10 & 4) != 0) {
                    float f17 = androidx.compose.material3.h.f778a;
                    d0Var.U(77461041);
                    float f18 = b0.c.f2032a;
                    long jC4 = androidx.compose.material3.e.c(19, d0Var);
                    d0Var.q(false);
                    j9 = jC4;
                }
            } else {
                if (i12 != 0) {
                    oVar2 = n0.l.f6638s;
                } else {
                    oVar2 = oVar;
                }
                if (i13 != 0) {
                    f10 = androidx.compose.material3.h.f778a;
                } else {
                    f10 = f9;
                }
                if ((i10 & 4) != 0) {
                    float f19 = androidx.compose.material3.h.f778a;
                    d0Var.U(77461041);
                    float f110 = b0.c.f2032a;
                    long jC5 = androidx.compose.material3.e.c(19, d0Var);
                    d0Var.q(false);
                    j9 = jC5;
                }
            }
            d0Var.r();
            d0Var.U(1232935509);
            if (w1.d.a(f10, 0.0f)) {
                density = 1.0f / ((w1.b) d0Var.k(androidx.compose.ui.platform.f1.f973e)).getDensity();
            } else {
                density = f10;
            }
            d0Var.q(false);
            u.o.a(j7.h.l(u.k0.c(u.k0.b(oVar2, 1.0f), density), j9, s0.z.f8414a), d0Var, 0);
        }
        j10 = j9;
        u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new androidx.compose.material3.i(oVar2, f10, j10, i9, i10);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0122  */
    /* JADX WARN: Code duplicated, block: B:102:0x0127  */
    /* JADX WARN: Code duplicated, block: B:108:0x014c  */
    /* JADX WARN: Code duplicated, block: B:110:0x0156  */
    /* JADX WARN: Code duplicated, block: B:117:0x016f A[PHI: r1 r3 r4 r6 r7 r9 r13 r14 r15
      0x016f: PHI (r1v6 java.lang.String) = (r1v3 java.lang.String), (r1v7 java.lang.String) binds: [B:142:0x019f, B:116:0x0163] A[DONT_GENERATE, DONT_INLINE]
      0x016f: PHI (r3v30 int) = (r3v22 int), (r3v31 int) binds: [B:142:0x019f, B:116:0x0163] A[DONT_GENERATE, DONT_INLINE]
      0x016f: PHI (r4v6 float) = (r4v2 float), (r4v7 float) binds: [B:142:0x019f, B:116:0x0163] A[DONT_GENERATE, DONT_INLINE]
      0x016f: PHI (r6v10 float) = (r6v6 float), (r6v11 float) binds: [B:142:0x019f, B:116:0x0163] A[DONT_GENERATE, DONT_INLINE]
      0x016f: PHI (r7v14 float) = (r7v10 float), (r7v16 float) binds: [B:142:0x019f, B:116:0x0163] A[DONT_GENERATE, DONT_INLINE]
      0x016f: PHI (r9v10 float) = (r9v6 float), (r9v11 float) binds: [B:142:0x019f, B:116:0x0163] A[DONT_GENERATE, DONT_INLINE]
      0x016f: PHI (r13v6 float) = (r13v3 float), (r13v2 float) binds: [B:142:0x019f, B:116:0x0163] A[DONT_GENERATE, DONT_INLINE]
      0x016f: PHI (r14v9 float) = (r14v6 float), (r14v10 float) binds: [B:142:0x019f, B:116:0x0163] A[DONT_GENERATE, DONT_INLINE]
      0x016f: PHI (r15v7 float) = (r15v4 float), (r15v3 float) binds: [B:142:0x019f, B:116:0x0163] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:118:0x0172 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0174  */
    /* JADX WARN: Code duplicated, block: B:120:0x0177  */
    /* JADX WARN: Code duplicated, block: B:123:0x017c  */
    /* JADX WARN: Code duplicated, block: B:124:0x017e  */
    /* JADX WARN: Code duplicated, block: B:126:0x0182  */
    /* JADX WARN: Code duplicated, block: B:127:0x0184  */
    /* JADX WARN: Code duplicated, block: B:129:0x0188  */
    /* JADX WARN: Code duplicated, block: B:132:0x018d  */
    /* JADX WARN: Code duplicated, block: B:135:0x0192  */
    /* JADX WARN: Code duplicated, block: B:137:0x0196  */
    /* JADX WARN: Code duplicated, block: B:138:0x0198  */
    /* JADX WARN: Code duplicated, block: B:141:0x019d  */
    /* JADX WARN: Code duplicated, block: B:143:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:146:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:148:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:154:0x0235  */
    /* JADX WARN: Code duplicated, block: B:156:0x0244  */
    /* JADX WARN: Code duplicated, block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0052  */
    /* JADX WARN: Code duplicated, block: B:28:0x0057  */
    /* JADX WARN: Code duplicated, block: B:30:0x005b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x007e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0081  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b  */
    /* JADX WARN: Code duplicated, block: B:55:0x009e  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:65:0x00be  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00db  */
    /* JADX WARN: Code duplicated, block: B:75:0x00de  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:89:0x0106  */
    /* JADX WARN: Code duplicated, block: B:92:0x010e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0114  */
    /* JADX WARN: Code duplicated, block: B:97:0x0119  */
    /* JADX WARN: Code duplicated, block: B:99:0x011f  */
    public static final void e(String str, float f9, float f10, float f11, float f12, float f13, float f14, float f15, List list, i7.e eVar, c0.m mVar, int i9, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        float f16;
        int i15;
        int i16;
        float f17;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        String str2;
        float f18;
        float f19;
        float f20;
        float f21;
        float f22;
        List list2;
        w0.y yVar;
        float f23;
        float f24;
        float f25;
        float f26;
        float f27;
        List list3;
        float f28;
        float f29;
        c0.u1 u1VarS;
        v4.d.m(eVar, "content");
        c0.d0 d0Var = (c0.d0) mVar;
        d0Var.V(-213417674);
        int i26 = i10 & 1;
        if (i26 != 0) {
            i11 = i9 | 6;
        } else if ((i9 & 14) == 0) {
            i11 = (d0Var.e(str) ? 4 : 2) | i9;
        } else {
            i11 = i9;
        }
        int i27 = i10 & 2;
        if (i27 == 0) {
            if ((i9 & 112) == 0) {
                i11 |= d0Var.b(f9) ? 32 : 16;
            }
            i12 = i10 & 4;
            if (i12 != 0) {
                if ((i9 & 896) == 0) {
                    if (d0Var.b(f10)) {
                        i13 = 256;
                    } else {
                        i13 = 128;
                    }
                    i11 |= i13;
                }
                i14 = i10 & 8;
                if (i14 != 0) {
                    if ((i9 & 7168) == 0) {
                        f16 = f11;
                        if (d0Var.b(f16)) {
                            i15 = 2048;
                        } else {
                            i15 = 1024;
                        }
                        i11 |= i15;
                    }
                    i16 = i10 & 16;
                    if (i16 != 0) {
                        if ((57344 & i9) == 0) {
                            f17 = f12;
                            if (d0Var.b(f17)) {
                                i17 = 16384;
                            } else {
                                i17 = 8192;
                            }
                            i11 |= i17;
                        }
                        i18 = i10 & 32;
                        if (i18 != 0) {
                            i11 |= 196608;
                        } else if ((i9 & 458752) == 0) {
                            if (d0Var.b(f13)) {
                                i19 = 131072;
                            } else {
                                i19 = 65536;
                            }
                            i11 |= i19;
                        }
                        i20 = i10 & 64;
                        if (i20 != 0) {
                            i11 |= 1572864;
                        } else if ((i9 & 3670016) == 0) {
                            if (d0Var.b(f14)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i11 |= i21;
                        }
                        i22 = i10 & 128;
                        if (i22 != 0) {
                            i11 |= 12582912;
                        } else if ((i9 & 29360128) == 0) {
                            if (d0Var.b(f15)) {
                                i23 = 8388608;
                            } else {
                                i23 = 4194304;
                            }
                            i11 |= i23;
                        }
                        i24 = i10 & 256;
                        if (i24 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i9) == 0) {
                                if (d0Var.g(eVar)) {
                                    i25 = 536870912;
                                } else {
                                    i25 = 268435456;
                                }
                            }
                            if (i24 != 256 && (1533916891 & i11) == 306783378 && d0Var.x()) {
                                d0Var.P();
                                str2 = str;
                                f28 = f9;
                                f23 = f10;
                                f25 = f13;
                                f26 = f14;
                                f24 = f15;
                                list3 = list;
                                f29 = f16;
                                f27 = f17;
                            } else {
                                d0Var.R();
                                if ((i9 & 1) != 0 || d0Var.w()) {
                                    if (i26 != 0) {
                                        str2 = "";
                                    } else {
                                        str2 = str;
                                    }
                                    if (i27 != 0) {
                                        f18 = 0.0f;
                                    } else {
                                        f18 = f9;
                                    }
                                    if (i12 != 0) {
                                        f19 = 0.0f;
                                    } else {
                                        f19 = f10;
                                    }
                                    if (i14 != 0) {
                                        f16 = 0.0f;
                                    }
                                    if (i16 != 0) {
                                        f17 = 1.0f;
                                    }
                                    f20 = i18 == 0 ? f13 : 1.0f;
                                    if (i20 != 0) {
                                        f21 = 0.0f;
                                    } else {
                                        f21 = f14;
                                    }
                                    f22 = i22 == 0 ? f15 : 0.0f;
                                    if (i24 != 0) {
                                        int i28 = w0.b1.f9434a;
                                        list2 = z6.q.f11103s;
                                        i11 &= -234881025;
                                    }
                                    d0Var.r();
                                    yVar = w0.y.f9587s;
                                    d0Var.U(-548224868);
                                    if (d0Var.f2429a instanceof w0.w) {
                                        c0.e0.w();
                                        throw null;
                                    }
                                    d0Var.Q(125, 1, null, null);
                                    d0Var.f2445q = true;
                                    if (d0Var.L) {
                                        d0Var.l(yVar);
                                    } else {
                                        d0Var.g0();
                                    }
                                    c0.e0.G(d0Var, str2, w0.z.f9595s);
                                    c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                                    c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                                    c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                                    c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                                    c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                                    c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                                    c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                                    c0.e0.G(d0Var, list2, w0.h0.f9514s);
                                    eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                                    d0Var.q(true);
                                    d0Var.q(false);
                                    f23 = f19;
                                    f24 = f22;
                                    f25 = f20;
                                    f26 = f21;
                                    f27 = f17;
                                    list3 = list2;
                                    f28 = f18;
                                    f29 = f16;
                                } else {
                                    d0Var.P();
                                    if (i24 != 0) {
                                        i11 &= -234881025;
                                    }
                                    str2 = str;
                                    f18 = f9;
                                    f19 = f10;
                                    f20 = f13;
                                    f21 = f14;
                                    f22 = f15;
                                }
                                list2 = list;
                                d0Var.r();
                                yVar = w0.y.f9587s;
                                d0Var.U(-548224868);
                                if (d0Var.f2429a instanceof w0.w) {
                                    c0.e0.w();
                                    throw null;
                                }
                                d0Var.Q(125, 1, null, null);
                                d0Var.f2445q = true;
                                if (d0Var.L) {
                                    d0Var.l(yVar);
                                } else {
                                    d0Var.g0();
                                }
                                c0.e0.G(d0Var, str2, w0.z.f9595s);
                                c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                                c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                                c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                                c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                                c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                                c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                                c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                                c0.e0.G(d0Var, list2, w0.h0.f9514s);
                                eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                                d0Var.q(true);
                                d0Var.q(false);
                                f23 = f19;
                                f24 = f22;
                                f25 = f20;
                                f26 = f21;
                                f27 = f17;
                                list3 = list2;
                                f28 = f18;
                                f29 = f16;
                            }
                            u1VarS = d0Var.s();
                            if (u1VarS == null) {
                                return;
                            }
                            u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
                        }
                        i25 = 805306368;
                        i11 |= i25;
                        if (i24 != 256) {
                            d0Var.R();
                            if ((i9 & 1) != 0) {
                                if (i26 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i27 != 0) {
                                    f18 = 0.0f;
                                } else {
                                    f18 = f9;
                                }
                                if (i12 != 0) {
                                    f19 = 0.0f;
                                } else {
                                    f19 = f10;
                                }
                                if (i14 != 0) {
                                    f16 = 0.0f;
                                }
                                if (i16 != 0) {
                                    f17 = 1.0f;
                                }
                                if (i18 == 0) {
                                }
                                if (i20 != 0) {
                                    f21 = 0.0f;
                                } else {
                                    f21 = f14;
                                }
                                if (i22 == 0) {
                                }
                                if (i24 != 0) {
                                    int i29 = w0.b1.f9434a;
                                    list2 = z6.q.f11103s;
                                    i11 &= -234881025;
                                } else {
                                    list2 = list;
                                }
                            } else {
                                if (i26 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i27 != 0) {
                                    f18 = 0.0f;
                                } else {
                                    f18 = f9;
                                }
                                if (i12 != 0) {
                                    f19 = 0.0f;
                                } else {
                                    f19 = f10;
                                }
                                if (i14 != 0) {
                                    f16 = 0.0f;
                                }
                                if (i16 != 0) {
                                    f17 = 1.0f;
                                }
                                if (i18 == 0) {
                                }
                                if (i20 != 0) {
                                    f21 = 0.0f;
                                } else {
                                    f21 = f14;
                                }
                                if (i22 == 0) {
                                }
                                if (i24 != 0) {
                                    int i210 = w0.b1.f9434a;
                                    list2 = z6.q.f11103s;
                                    i11 &= -234881025;
                                } else {
                                    list2 = list;
                                }
                            }
                            d0Var.r();
                            yVar = w0.y.f9587s;
                            d0Var.U(-548224868);
                            if (d0Var.f2429a instanceof w0.w) {
                                c0.e0.w();
                                throw null;
                            }
                            d0Var.Q(125, 1, null, null);
                            d0Var.f2445q = true;
                            if (d0Var.L) {
                                d0Var.l(yVar);
                            } else {
                                d0Var.g0();
                            }
                            c0.e0.G(d0Var, str2, w0.z.f9595s);
                            c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                            c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                            c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                            c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                            c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                            c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                            c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                            c0.e0.G(d0Var, list2, w0.h0.f9514s);
                            eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                            d0Var.q(true);
                            d0Var.q(false);
                            f23 = f19;
                            f24 = f22;
                            f25 = f20;
                            f26 = f21;
                            f27 = f17;
                            list3 = list2;
                            f28 = f18;
                            f29 = f16;
                        } else {
                            d0Var.R();
                            if ((i9 & 1) != 0) {
                                if (i26 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i27 != 0) {
                                    f18 = 0.0f;
                                } else {
                                    f18 = f9;
                                }
                                if (i12 != 0) {
                                    f19 = 0.0f;
                                } else {
                                    f19 = f10;
                                }
                                if (i14 != 0) {
                                    f16 = 0.0f;
                                }
                                if (i16 != 0) {
                                    f17 = 1.0f;
                                }
                                if (i18 == 0) {
                                }
                                if (i20 != 0) {
                                    f21 = 0.0f;
                                } else {
                                    f21 = f14;
                                }
                                if (i22 == 0) {
                                }
                                if (i24 != 0) {
                                    int i211 = w0.b1.f9434a;
                                    list2 = z6.q.f11103s;
                                    i11 &= -234881025;
                                } else {
                                    list2 = list;
                                }
                            } else {
                                if (i26 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i27 != 0) {
                                    f18 = 0.0f;
                                } else {
                                    f18 = f9;
                                }
                                if (i12 != 0) {
                                    f19 = 0.0f;
                                } else {
                                    f19 = f10;
                                }
                                if (i14 != 0) {
                                    f16 = 0.0f;
                                }
                                if (i16 != 0) {
                                    f17 = 1.0f;
                                }
                                if (i18 == 0) {
                                }
                                if (i20 != 0) {
                                    f21 = 0.0f;
                                } else {
                                    f21 = f14;
                                }
                                if (i22 == 0) {
                                }
                                if (i24 != 0) {
                                    int i212 = w0.b1.f9434a;
                                    list2 = z6.q.f11103s;
                                    i11 &= -234881025;
                                } else {
                                    list2 = list;
                                }
                            }
                            d0Var.r();
                            yVar = w0.y.f9587s;
                            d0Var.U(-548224868);
                            if (d0Var.f2429a instanceof w0.w) {
                                c0.e0.w();
                                throw null;
                            }
                            d0Var.Q(125, 1, null, null);
                            d0Var.f2445q = true;
                            if (d0Var.L) {
                                d0Var.l(yVar);
                            } else {
                                d0Var.g0();
                            }
                            c0.e0.G(d0Var, str2, w0.z.f9595s);
                            c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                            c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                            c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                            c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                            c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                            c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                            c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                            c0.e0.G(d0Var, list2, w0.h0.f9514s);
                            eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                            d0Var.q(true);
                            d0Var.q(false);
                            f23 = f19;
                            f24 = f22;
                            f25 = f20;
                            f26 = f21;
                            f27 = f17;
                            list3 = list2;
                            f28 = f18;
                            f29 = f16;
                        }
                        u1VarS = d0Var.s();
                        if (u1VarS == null) {
                            return;
                        }
                        u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
                    }
                    i11 |= 24576;
                    f17 = f12;
                    i18 = i10 & 32;
                    if (i18 != 0) {
                        i11 |= 196608;
                    } else if ((i9 & 458752) == 0) {
                        if (d0Var.b(f13)) {
                            i19 = 131072;
                        } else {
                            i19 = 65536;
                        }
                        i11 |= i19;
                    }
                    i20 = i10 & 64;
                    if (i20 != 0) {
                        i11 |= 1572864;
                    } else if ((i9 & 3670016) == 0) {
                        if (d0Var.b(f14)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i11 |= i21;
                    }
                    i22 = i10 & 128;
                    if (i22 != 0) {
                        i11 |= 12582912;
                    } else if ((i9 & 29360128) == 0) {
                        if (d0Var.b(f15)) {
                            i23 = 8388608;
                        } else {
                            i23 = 4194304;
                        }
                        i11 |= i23;
                    }
                    i24 = i10 & 256;
                    if (i24 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i9) == 0) {
                            if (d0Var.g(eVar)) {
                                i25 = 536870912;
                            } else {
                                i25 = 268435456;
                            }
                        }
                        if (i24 != 256) {
                            d0Var.R();
                            if ((i9 & 1) != 0) {
                                if (i26 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i27 != 0) {
                                    f18 = 0.0f;
                                } else {
                                    f18 = f9;
                                }
                                if (i12 != 0) {
                                    f19 = 0.0f;
                                } else {
                                    f19 = f10;
                                }
                                if (i14 != 0) {
                                    f16 = 0.0f;
                                }
                                if (i16 != 0) {
                                    f17 = 1.0f;
                                }
                                if (i18 == 0) {
                                }
                                if (i20 != 0) {
                                    f21 = 0.0f;
                                } else {
                                    f21 = f14;
                                }
                                if (i22 == 0) {
                                }
                                if (i24 != 0) {
                                    int i213 = w0.b1.f9434a;
                                    list2 = z6.q.f11103s;
                                    i11 &= -234881025;
                                } else {
                                    list2 = list;
                                }
                            } else {
                                if (i26 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i27 != 0) {
                                    f18 = 0.0f;
                                } else {
                                    f18 = f9;
                                }
                                if (i12 != 0) {
                                    f19 = 0.0f;
                                } else {
                                    f19 = f10;
                                }
                                if (i14 != 0) {
                                    f16 = 0.0f;
                                }
                                if (i16 != 0) {
                                    f17 = 1.0f;
                                }
                                if (i18 == 0) {
                                }
                                if (i20 != 0) {
                                    f21 = 0.0f;
                                } else {
                                    f21 = f14;
                                }
                                if (i22 == 0) {
                                }
                                if (i24 != 0) {
                                    int i214 = w0.b1.f9434a;
                                    list2 = z6.q.f11103s;
                                    i11 &= -234881025;
                                } else {
                                    list2 = list;
                                }
                            }
                            d0Var.r();
                            yVar = w0.y.f9587s;
                            d0Var.U(-548224868);
                            if (d0Var.f2429a instanceof w0.w) {
                                c0.e0.w();
                                throw null;
                            }
                            d0Var.Q(125, 1, null, null);
                            d0Var.f2445q = true;
                            if (d0Var.L) {
                                d0Var.l(yVar);
                            } else {
                                d0Var.g0();
                            }
                            c0.e0.G(d0Var, str2, w0.z.f9595s);
                            c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                            c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                            c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                            c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                            c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                            c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                            c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                            c0.e0.G(d0Var, list2, w0.h0.f9514s);
                            eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                            d0Var.q(true);
                            d0Var.q(false);
                            f23 = f19;
                            f24 = f22;
                            f25 = f20;
                            f26 = f21;
                            f27 = f17;
                            list3 = list2;
                            f28 = f18;
                            f29 = f16;
                        } else {
                            d0Var.R();
                            if ((i9 & 1) != 0) {
                                if (i26 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i27 != 0) {
                                    f18 = 0.0f;
                                } else {
                                    f18 = f9;
                                }
                                if (i12 != 0) {
                                    f19 = 0.0f;
                                } else {
                                    f19 = f10;
                                }
                                if (i14 != 0) {
                                    f16 = 0.0f;
                                }
                                if (i16 != 0) {
                                    f17 = 1.0f;
                                }
                                if (i18 == 0) {
                                }
                                if (i20 != 0) {
                                    f21 = 0.0f;
                                } else {
                                    f21 = f14;
                                }
                                if (i22 == 0) {
                                }
                                if (i24 != 0) {
                                    int i215 = w0.b1.f9434a;
                                    list2 = z6.q.f11103s;
                                    i11 &= -234881025;
                                } else {
                                    list2 = list;
                                }
                            } else {
                                if (i26 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i27 != 0) {
                                    f18 = 0.0f;
                                } else {
                                    f18 = f9;
                                }
                                if (i12 != 0) {
                                    f19 = 0.0f;
                                } else {
                                    f19 = f10;
                                }
                                if (i14 != 0) {
                                    f16 = 0.0f;
                                }
                                if (i16 != 0) {
                                    f17 = 1.0f;
                                }
                                if (i18 == 0) {
                                }
                                if (i20 != 0) {
                                    f21 = 0.0f;
                                } else {
                                    f21 = f14;
                                }
                                if (i22 == 0) {
                                }
                                if (i24 != 0) {
                                    int i216 = w0.b1.f9434a;
                                    list2 = z6.q.f11103s;
                                    i11 &= -234881025;
                                } else {
                                    list2 = list;
                                }
                            }
                            d0Var.r();
                            yVar = w0.y.f9587s;
                            d0Var.U(-548224868);
                            if (d0Var.f2429a instanceof w0.w) {
                                c0.e0.w();
                                throw null;
                            }
                            d0Var.Q(125, 1, null, null);
                            d0Var.f2445q = true;
                            if (d0Var.L) {
                                d0Var.l(yVar);
                            } else {
                                d0Var.g0();
                            }
                            c0.e0.G(d0Var, str2, w0.z.f9595s);
                            c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                            c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                            c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                            c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                            c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                            c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                            c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                            c0.e0.G(d0Var, list2, w0.h0.f9514s);
                            eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                            d0Var.q(true);
                            d0Var.q(false);
                            f23 = f19;
                            f24 = f22;
                            f25 = f20;
                            f26 = f21;
                            f27 = f17;
                            list3 = list2;
                            f28 = f18;
                            f29 = f16;
                        }
                        u1VarS = d0Var.s();
                        if (u1VarS == null) {
                            return;
                        }
                        u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
                    }
                    i25 = 805306368;
                    i11 |= i25;
                    if (i24 != 256) {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i217 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        } else {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i218 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        }
                        d0Var.r();
                        yVar = w0.y.f9587s;
                        d0Var.U(-548224868);
                        if (d0Var.f2429a instanceof w0.w) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.Q(125, 1, null, null);
                        d0Var.f2445q = true;
                        if (d0Var.L) {
                            d0Var.l(yVar);
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, str2, w0.z.f9595s);
                        c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                        c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                        c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                        c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                        c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                        c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                        c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                        c0.e0.G(d0Var, list2, w0.h0.f9514s);
                        eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                        d0Var.q(true);
                        d0Var.q(false);
                        f23 = f19;
                        f24 = f22;
                        f25 = f20;
                        f26 = f21;
                        f27 = f17;
                        list3 = list2;
                        f28 = f18;
                        f29 = f16;
                    } else {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i219 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        } else {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i2110 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        }
                        d0Var.r();
                        yVar = w0.y.f9587s;
                        d0Var.U(-548224868);
                        if (d0Var.f2429a instanceof w0.w) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.Q(125, 1, null, null);
                        d0Var.f2445q = true;
                        if (d0Var.L) {
                            d0Var.l(yVar);
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, str2, w0.z.f9595s);
                        c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                        c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                        c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                        c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                        c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                        c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                        c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                        c0.e0.G(d0Var, list2, w0.h0.f9514s);
                        eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                        d0Var.q(true);
                        d0Var.q(false);
                        f23 = f19;
                        f24 = f22;
                        f25 = f20;
                        f26 = f21;
                        f27 = f17;
                        list3 = list2;
                        f28 = f18;
                        f29 = f16;
                    }
                    u1VarS = d0Var.s();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
                }
                i11 |= 3072;
                f16 = f11;
                i16 = i10 & 16;
                if (i16 != 0) {
                    if ((57344 & i9) == 0) {
                        f17 = f12;
                        if (d0Var.b(f17)) {
                            i17 = 16384;
                        } else {
                            i17 = 8192;
                        }
                        i11 |= i17;
                    }
                    i18 = i10 & 32;
                    if (i18 != 0) {
                        i11 |= 196608;
                    } else if ((i9 & 458752) == 0) {
                        if (d0Var.b(f13)) {
                            i19 = 131072;
                        } else {
                            i19 = 65536;
                        }
                        i11 |= i19;
                    }
                    i20 = i10 & 64;
                    if (i20 != 0) {
                        i11 |= 1572864;
                    } else if ((i9 & 3670016) == 0) {
                        if (d0Var.b(f14)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i11 |= i21;
                    }
                    i22 = i10 & 128;
                    if (i22 != 0) {
                        i11 |= 12582912;
                    } else if ((i9 & 29360128) == 0) {
                        if (d0Var.b(f15)) {
                            i23 = 8388608;
                        } else {
                            i23 = 4194304;
                        }
                        i11 |= i23;
                    }
                    i24 = i10 & 256;
                    if (i24 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i9) == 0) {
                            if (d0Var.g(eVar)) {
                                i25 = 536870912;
                            } else {
                                i25 = 268435456;
                            }
                        }
                        if (i24 != 256) {
                            d0Var.R();
                            if ((i9 & 1) != 0) {
                                if (i26 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i27 != 0) {
                                    f18 = 0.0f;
                                } else {
                                    f18 = f9;
                                }
                                if (i12 != 0) {
                                    f19 = 0.0f;
                                } else {
                                    f19 = f10;
                                }
                                if (i14 != 0) {
                                    f16 = 0.0f;
                                }
                                if (i16 != 0) {
                                    f17 = 1.0f;
                                }
                                if (i18 == 0) {
                                }
                                if (i20 != 0) {
                                    f21 = 0.0f;
                                } else {
                                    f21 = f14;
                                }
                                if (i22 == 0) {
                                }
                                if (i24 != 0) {
                                    int i2111 = w0.b1.f9434a;
                                    list2 = z6.q.f11103s;
                                    i11 &= -234881025;
                                } else {
                                    list2 = list;
                                }
                            } else {
                                if (i26 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i27 != 0) {
                                    f18 = 0.0f;
                                } else {
                                    f18 = f9;
                                }
                                if (i12 != 0) {
                                    f19 = 0.0f;
                                } else {
                                    f19 = f10;
                                }
                                if (i14 != 0) {
                                    f16 = 0.0f;
                                }
                                if (i16 != 0) {
                                    f17 = 1.0f;
                                }
                                if (i18 == 0) {
                                }
                                if (i20 != 0) {
                                    f21 = 0.0f;
                                } else {
                                    f21 = f14;
                                }
                                if (i22 == 0) {
                                }
                                if (i24 != 0) {
                                    int i2112 = w0.b1.f9434a;
                                    list2 = z6.q.f11103s;
                                    i11 &= -234881025;
                                } else {
                                    list2 = list;
                                }
                            }
                            d0Var.r();
                            yVar = w0.y.f9587s;
                            d0Var.U(-548224868);
                            if (d0Var.f2429a instanceof w0.w) {
                                c0.e0.w();
                                throw null;
                            }
                            d0Var.Q(125, 1, null, null);
                            d0Var.f2445q = true;
                            if (d0Var.L) {
                                d0Var.l(yVar);
                            } else {
                                d0Var.g0();
                            }
                            c0.e0.G(d0Var, str2, w0.z.f9595s);
                            c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                            c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                            c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                            c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                            c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                            c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                            c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                            c0.e0.G(d0Var, list2, w0.h0.f9514s);
                            eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                            d0Var.q(true);
                            d0Var.q(false);
                            f23 = f19;
                            f24 = f22;
                            f25 = f20;
                            f26 = f21;
                            f27 = f17;
                            list3 = list2;
                            f28 = f18;
                            f29 = f16;
                        } else {
                            d0Var.R();
                            if ((i9 & 1) != 0) {
                                if (i26 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i27 != 0) {
                                    f18 = 0.0f;
                                } else {
                                    f18 = f9;
                                }
                                if (i12 != 0) {
                                    f19 = 0.0f;
                                } else {
                                    f19 = f10;
                                }
                                if (i14 != 0) {
                                    f16 = 0.0f;
                                }
                                if (i16 != 0) {
                                    f17 = 1.0f;
                                }
                                if (i18 == 0) {
                                }
                                if (i20 != 0) {
                                    f21 = 0.0f;
                                } else {
                                    f21 = f14;
                                }
                                if (i22 == 0) {
                                }
                                if (i24 != 0) {
                                    int i2113 = w0.b1.f9434a;
                                    list2 = z6.q.f11103s;
                                    i11 &= -234881025;
                                } else {
                                    list2 = list;
                                }
                            } else {
                                if (i26 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i27 != 0) {
                                    f18 = 0.0f;
                                } else {
                                    f18 = f9;
                                }
                                if (i12 != 0) {
                                    f19 = 0.0f;
                                } else {
                                    f19 = f10;
                                }
                                if (i14 != 0) {
                                    f16 = 0.0f;
                                }
                                if (i16 != 0) {
                                    f17 = 1.0f;
                                }
                                if (i18 == 0) {
                                }
                                if (i20 != 0) {
                                    f21 = 0.0f;
                                } else {
                                    f21 = f14;
                                }
                                if (i22 == 0) {
                                }
                                if (i24 != 0) {
                                    int i2114 = w0.b1.f9434a;
                                    list2 = z6.q.f11103s;
                                    i11 &= -234881025;
                                } else {
                                    list2 = list;
                                }
                            }
                            d0Var.r();
                            yVar = w0.y.f9587s;
                            d0Var.U(-548224868);
                            if (d0Var.f2429a instanceof w0.w) {
                                c0.e0.w();
                                throw null;
                            }
                            d0Var.Q(125, 1, null, null);
                            d0Var.f2445q = true;
                            if (d0Var.L) {
                                d0Var.l(yVar);
                            } else {
                                d0Var.g0();
                            }
                            c0.e0.G(d0Var, str2, w0.z.f9595s);
                            c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                            c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                            c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                            c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                            c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                            c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                            c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                            c0.e0.G(d0Var, list2, w0.h0.f9514s);
                            eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                            d0Var.q(true);
                            d0Var.q(false);
                            f23 = f19;
                            f24 = f22;
                            f25 = f20;
                            f26 = f21;
                            f27 = f17;
                            list3 = list2;
                            f28 = f18;
                            f29 = f16;
                        }
                        u1VarS = d0Var.s();
                        if (u1VarS == null) {
                            return;
                        }
                        u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
                    }
                    i25 = 805306368;
                    i11 |= i25;
                    if (i24 != 256) {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i2115 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        } else {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i2116 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        }
                        d0Var.r();
                        yVar = w0.y.f9587s;
                        d0Var.U(-548224868);
                        if (d0Var.f2429a instanceof w0.w) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.Q(125, 1, null, null);
                        d0Var.f2445q = true;
                        if (d0Var.L) {
                            d0Var.l(yVar);
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, str2, w0.z.f9595s);
                        c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                        c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                        c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                        c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                        c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                        c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                        c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                        c0.e0.G(d0Var, list2, w0.h0.f9514s);
                        eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                        d0Var.q(true);
                        d0Var.q(false);
                        f23 = f19;
                        f24 = f22;
                        f25 = f20;
                        f26 = f21;
                        f27 = f17;
                        list3 = list2;
                        f28 = f18;
                        f29 = f16;
                    } else {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i2117 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        } else {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i2118 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        }
                        d0Var.r();
                        yVar = w0.y.f9587s;
                        d0Var.U(-548224868);
                        if (d0Var.f2429a instanceof w0.w) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.Q(125, 1, null, null);
                        d0Var.f2445q = true;
                        if (d0Var.L) {
                            d0Var.l(yVar);
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, str2, w0.z.f9595s);
                        c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                        c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                        c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                        c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                        c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                        c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                        c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                        c0.e0.G(d0Var, list2, w0.h0.f9514s);
                        eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                        d0Var.q(true);
                        d0Var.q(false);
                        f23 = f19;
                        f24 = f22;
                        f25 = f20;
                        f26 = f21;
                        f27 = f17;
                        list3 = list2;
                        f28 = f18;
                        f29 = f16;
                    }
                    u1VarS = d0Var.s();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
                }
                i11 |= 24576;
                f17 = f12;
                i18 = i10 & 32;
                if (i18 != 0) {
                    i11 |= 196608;
                } else if ((i9 & 458752) == 0) {
                    if (d0Var.b(f13)) {
                        i19 = 131072;
                    } else {
                        i19 = 65536;
                    }
                    i11 |= i19;
                }
                i20 = i10 & 64;
                if (i20 != 0) {
                    i11 |= 1572864;
                } else if ((i9 & 3670016) == 0) {
                    if (d0Var.b(f14)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i11 |= i21;
                }
                i22 = i10 & 128;
                if (i22 != 0) {
                    i11 |= 12582912;
                } else if ((i9 & 29360128) == 0) {
                    if (d0Var.b(f15)) {
                        i23 = 8388608;
                    } else {
                        i23 = 4194304;
                    }
                    i11 |= i23;
                }
                i24 = i10 & 256;
                if (i24 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i9) == 0) {
                        if (d0Var.g(eVar)) {
                            i25 = 536870912;
                        } else {
                            i25 = 268435456;
                        }
                    }
                    if (i24 != 256) {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i2119 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        } else {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i21110 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        }
                        d0Var.r();
                        yVar = w0.y.f9587s;
                        d0Var.U(-548224868);
                        if (d0Var.f2429a instanceof w0.w) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.Q(125, 1, null, null);
                        d0Var.f2445q = true;
                        if (d0Var.L) {
                            d0Var.l(yVar);
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, str2, w0.z.f9595s);
                        c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                        c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                        c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                        c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                        c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                        c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                        c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                        c0.e0.G(d0Var, list2, w0.h0.f9514s);
                        eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                        d0Var.q(true);
                        d0Var.q(false);
                        f23 = f19;
                        f24 = f22;
                        f25 = f20;
                        f26 = f21;
                        f27 = f17;
                        list3 = list2;
                        f28 = f18;
                        f29 = f16;
                    } else {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i21111 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        } else {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i21112 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        }
                        d0Var.r();
                        yVar = w0.y.f9587s;
                        d0Var.U(-548224868);
                        if (d0Var.f2429a instanceof w0.w) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.Q(125, 1, null, null);
                        d0Var.f2445q = true;
                        if (d0Var.L) {
                            d0Var.l(yVar);
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, str2, w0.z.f9595s);
                        c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                        c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                        c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                        c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                        c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                        c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                        c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                        c0.e0.G(d0Var, list2, w0.h0.f9514s);
                        eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                        d0Var.q(true);
                        d0Var.q(false);
                        f23 = f19;
                        f24 = f22;
                        f25 = f20;
                        f26 = f21;
                        f27 = f17;
                        list3 = list2;
                        f28 = f18;
                        f29 = f16;
                    }
                    u1VarS = d0Var.s();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
                }
                i25 = 805306368;
                i11 |= i25;
                if (i24 != 256) {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i21113 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    } else {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i21114 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    }
                    d0Var.r();
                    yVar = w0.y.f9587s;
                    d0Var.U(-548224868);
                    if (d0Var.f2429a instanceof w0.w) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.Q(125, 1, null, null);
                    d0Var.f2445q = true;
                    if (d0Var.L) {
                        d0Var.l(yVar);
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, str2, w0.z.f9595s);
                    c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                    c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                    c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                    c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                    c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                    c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                    c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                    c0.e0.G(d0Var, list2, w0.h0.f9514s);
                    eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                    d0Var.q(true);
                    d0Var.q(false);
                    f23 = f19;
                    f24 = f22;
                    f25 = f20;
                    f26 = f21;
                    f27 = f17;
                    list3 = list2;
                    f28 = f18;
                    f29 = f16;
                } else {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i21115 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    } else {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i21116 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    }
                    d0Var.r();
                    yVar = w0.y.f9587s;
                    d0Var.U(-548224868);
                    if (d0Var.f2429a instanceof w0.w) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.Q(125, 1, null, null);
                    d0Var.f2445q = true;
                    if (d0Var.L) {
                        d0Var.l(yVar);
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, str2, w0.z.f9595s);
                    c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                    c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                    c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                    c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                    c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                    c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                    c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                    c0.e0.G(d0Var, list2, w0.h0.f9514s);
                    eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                    d0Var.q(true);
                    d0Var.q(false);
                    f23 = f19;
                    f24 = f22;
                    f25 = f20;
                    f26 = f21;
                    f27 = f17;
                    list3 = list2;
                    f28 = f18;
                    f29 = f16;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
            }
            i11 |= 384;
            i14 = i10 & 8;
            if (i14 != 0) {
                if ((i9 & 7168) == 0) {
                    f16 = f11;
                    if (d0Var.b(f16)) {
                        i15 = 2048;
                    } else {
                        i15 = 1024;
                    }
                    i11 |= i15;
                }
                i16 = i10 & 16;
                if (i16 != 0) {
                    if ((57344 & i9) == 0) {
                        f17 = f12;
                        if (d0Var.b(f17)) {
                            i17 = 16384;
                        } else {
                            i17 = 8192;
                        }
                        i11 |= i17;
                    }
                    i18 = i10 & 32;
                    if (i18 != 0) {
                        i11 |= 196608;
                    } else if ((i9 & 458752) == 0) {
                        if (d0Var.b(f13)) {
                            i19 = 131072;
                        } else {
                            i19 = 65536;
                        }
                        i11 |= i19;
                    }
                    i20 = i10 & 64;
                    if (i20 != 0) {
                        i11 |= 1572864;
                    } else if ((i9 & 3670016) == 0) {
                        if (d0Var.b(f14)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i11 |= i21;
                    }
                    i22 = i10 & 128;
                    if (i22 != 0) {
                        i11 |= 12582912;
                    } else if ((i9 & 29360128) == 0) {
                        if (d0Var.b(f15)) {
                            i23 = 8388608;
                        } else {
                            i23 = 4194304;
                        }
                        i11 |= i23;
                    }
                    i24 = i10 & 256;
                    if (i24 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i9) == 0) {
                            if (d0Var.g(eVar)) {
                                i25 = 536870912;
                            } else {
                                i25 = 268435456;
                            }
                        }
                        if (i24 != 256) {
                            d0Var.R();
                            if ((i9 & 1) != 0) {
                                if (i26 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i27 != 0) {
                                    f18 = 0.0f;
                                } else {
                                    f18 = f9;
                                }
                                if (i12 != 0) {
                                    f19 = 0.0f;
                                } else {
                                    f19 = f10;
                                }
                                if (i14 != 0) {
                                    f16 = 0.0f;
                                }
                                if (i16 != 0) {
                                    f17 = 1.0f;
                                }
                                if (i18 == 0) {
                                }
                                if (i20 != 0) {
                                    f21 = 0.0f;
                                } else {
                                    f21 = f14;
                                }
                                if (i22 == 0) {
                                }
                                if (i24 != 0) {
                                    int i21117 = w0.b1.f9434a;
                                    list2 = z6.q.f11103s;
                                    i11 &= -234881025;
                                } else {
                                    list2 = list;
                                }
                            } else {
                                if (i26 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i27 != 0) {
                                    f18 = 0.0f;
                                } else {
                                    f18 = f9;
                                }
                                if (i12 != 0) {
                                    f19 = 0.0f;
                                } else {
                                    f19 = f10;
                                }
                                if (i14 != 0) {
                                    f16 = 0.0f;
                                }
                                if (i16 != 0) {
                                    f17 = 1.0f;
                                }
                                if (i18 == 0) {
                                }
                                if (i20 != 0) {
                                    f21 = 0.0f;
                                } else {
                                    f21 = f14;
                                }
                                if (i22 == 0) {
                                }
                                if (i24 != 0) {
                                    int i21118 = w0.b1.f9434a;
                                    list2 = z6.q.f11103s;
                                    i11 &= -234881025;
                                } else {
                                    list2 = list;
                                }
                            }
                            d0Var.r();
                            yVar = w0.y.f9587s;
                            d0Var.U(-548224868);
                            if (d0Var.f2429a instanceof w0.w) {
                                c0.e0.w();
                                throw null;
                            }
                            d0Var.Q(125, 1, null, null);
                            d0Var.f2445q = true;
                            if (d0Var.L) {
                                d0Var.l(yVar);
                            } else {
                                d0Var.g0();
                            }
                            c0.e0.G(d0Var, str2, w0.z.f9595s);
                            c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                            c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                            c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                            c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                            c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                            c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                            c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                            c0.e0.G(d0Var, list2, w0.h0.f9514s);
                            eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                            d0Var.q(true);
                            d0Var.q(false);
                            f23 = f19;
                            f24 = f22;
                            f25 = f20;
                            f26 = f21;
                            f27 = f17;
                            list3 = list2;
                            f28 = f18;
                            f29 = f16;
                        } else {
                            d0Var.R();
                            if ((i9 & 1) != 0) {
                                if (i26 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i27 != 0) {
                                    f18 = 0.0f;
                                } else {
                                    f18 = f9;
                                }
                                if (i12 != 0) {
                                    f19 = 0.0f;
                                } else {
                                    f19 = f10;
                                }
                                if (i14 != 0) {
                                    f16 = 0.0f;
                                }
                                if (i16 != 0) {
                                    f17 = 1.0f;
                                }
                                if (i18 == 0) {
                                }
                                if (i20 != 0) {
                                    f21 = 0.0f;
                                } else {
                                    f21 = f14;
                                }
                                if (i22 == 0) {
                                }
                                if (i24 != 0) {
                                    int i21119 = w0.b1.f9434a;
                                    list2 = z6.q.f11103s;
                                    i11 &= -234881025;
                                } else {
                                    list2 = list;
                                }
                            } else {
                                if (i26 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i27 != 0) {
                                    f18 = 0.0f;
                                } else {
                                    f18 = f9;
                                }
                                if (i12 != 0) {
                                    f19 = 0.0f;
                                } else {
                                    f19 = f10;
                                }
                                if (i14 != 0) {
                                    f16 = 0.0f;
                                }
                                if (i16 != 0) {
                                    f17 = 1.0f;
                                }
                                if (i18 == 0) {
                                }
                                if (i20 != 0) {
                                    f21 = 0.0f;
                                } else {
                                    f21 = f14;
                                }
                                if (i22 == 0) {
                                }
                                if (i24 != 0) {
                                    int i211110 = w0.b1.f9434a;
                                    list2 = z6.q.f11103s;
                                    i11 &= -234881025;
                                } else {
                                    list2 = list;
                                }
                            }
                            d0Var.r();
                            yVar = w0.y.f9587s;
                            d0Var.U(-548224868);
                            if (d0Var.f2429a instanceof w0.w) {
                                c0.e0.w();
                                throw null;
                            }
                            d0Var.Q(125, 1, null, null);
                            d0Var.f2445q = true;
                            if (d0Var.L) {
                                d0Var.l(yVar);
                            } else {
                                d0Var.g0();
                            }
                            c0.e0.G(d0Var, str2, w0.z.f9595s);
                            c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                            c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                            c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                            c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                            c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                            c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                            c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                            c0.e0.G(d0Var, list2, w0.h0.f9514s);
                            eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                            d0Var.q(true);
                            d0Var.q(false);
                            f23 = f19;
                            f24 = f22;
                            f25 = f20;
                            f26 = f21;
                            f27 = f17;
                            list3 = list2;
                            f28 = f18;
                            f29 = f16;
                        }
                        u1VarS = d0Var.s();
                        if (u1VarS == null) {
                            return;
                        }
                        u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
                    }
                    i25 = 805306368;
                    i11 |= i25;
                    if (i24 != 256) {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i211111 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        } else {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i211112 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        }
                        d0Var.r();
                        yVar = w0.y.f9587s;
                        d0Var.U(-548224868);
                        if (d0Var.f2429a instanceof w0.w) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.Q(125, 1, null, null);
                        d0Var.f2445q = true;
                        if (d0Var.L) {
                            d0Var.l(yVar);
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, str2, w0.z.f9595s);
                        c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                        c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                        c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                        c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                        c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                        c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                        c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                        c0.e0.G(d0Var, list2, w0.h0.f9514s);
                        eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                        d0Var.q(true);
                        d0Var.q(false);
                        f23 = f19;
                        f24 = f22;
                        f25 = f20;
                        f26 = f21;
                        f27 = f17;
                        list3 = list2;
                        f28 = f18;
                        f29 = f16;
                    } else {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i211113 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        } else {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i211114 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        }
                        d0Var.r();
                        yVar = w0.y.f9587s;
                        d0Var.U(-548224868);
                        if (d0Var.f2429a instanceof w0.w) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.Q(125, 1, null, null);
                        d0Var.f2445q = true;
                        if (d0Var.L) {
                            d0Var.l(yVar);
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, str2, w0.z.f9595s);
                        c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                        c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                        c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                        c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                        c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                        c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                        c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                        c0.e0.G(d0Var, list2, w0.h0.f9514s);
                        eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                        d0Var.q(true);
                        d0Var.q(false);
                        f23 = f19;
                        f24 = f22;
                        f25 = f20;
                        f26 = f21;
                        f27 = f17;
                        list3 = list2;
                        f28 = f18;
                        f29 = f16;
                    }
                    u1VarS = d0Var.s();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
                }
                i11 |= 24576;
                f17 = f12;
                i18 = i10 & 32;
                if (i18 != 0) {
                    i11 |= 196608;
                } else if ((i9 & 458752) == 0) {
                    if (d0Var.b(f13)) {
                        i19 = 131072;
                    } else {
                        i19 = 65536;
                    }
                    i11 |= i19;
                }
                i20 = i10 & 64;
                if (i20 != 0) {
                    i11 |= 1572864;
                } else if ((i9 & 3670016) == 0) {
                    if (d0Var.b(f14)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i11 |= i21;
                }
                i22 = i10 & 128;
                if (i22 != 0) {
                    i11 |= 12582912;
                } else if ((i9 & 29360128) == 0) {
                    if (d0Var.b(f15)) {
                        i23 = 8388608;
                    } else {
                        i23 = 4194304;
                    }
                    i11 |= i23;
                }
                i24 = i10 & 256;
                if (i24 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i9) == 0) {
                        if (d0Var.g(eVar)) {
                            i25 = 536870912;
                        } else {
                            i25 = 268435456;
                        }
                    }
                    if (i24 != 256) {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i211115 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        } else {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i211116 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        }
                        d0Var.r();
                        yVar = w0.y.f9587s;
                        d0Var.U(-548224868);
                        if (d0Var.f2429a instanceof w0.w) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.Q(125, 1, null, null);
                        d0Var.f2445q = true;
                        if (d0Var.L) {
                            d0Var.l(yVar);
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, str2, w0.z.f9595s);
                        c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                        c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                        c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                        c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                        c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                        c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                        c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                        c0.e0.G(d0Var, list2, w0.h0.f9514s);
                        eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                        d0Var.q(true);
                        d0Var.q(false);
                        f23 = f19;
                        f24 = f22;
                        f25 = f20;
                        f26 = f21;
                        f27 = f17;
                        list3 = list2;
                        f28 = f18;
                        f29 = f16;
                    } else {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i211117 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        } else {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i211118 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        }
                        d0Var.r();
                        yVar = w0.y.f9587s;
                        d0Var.U(-548224868);
                        if (d0Var.f2429a instanceof w0.w) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.Q(125, 1, null, null);
                        d0Var.f2445q = true;
                        if (d0Var.L) {
                            d0Var.l(yVar);
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, str2, w0.z.f9595s);
                        c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                        c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                        c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                        c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                        c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                        c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                        c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                        c0.e0.G(d0Var, list2, w0.h0.f9514s);
                        eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                        d0Var.q(true);
                        d0Var.q(false);
                        f23 = f19;
                        f24 = f22;
                        f25 = f20;
                        f26 = f21;
                        f27 = f17;
                        list3 = list2;
                        f28 = f18;
                        f29 = f16;
                    }
                    u1VarS = d0Var.s();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
                }
                i25 = 805306368;
                i11 |= i25;
                if (i24 != 256) {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i211119 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    } else {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i2111110 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    }
                    d0Var.r();
                    yVar = w0.y.f9587s;
                    d0Var.U(-548224868);
                    if (d0Var.f2429a instanceof w0.w) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.Q(125, 1, null, null);
                    d0Var.f2445q = true;
                    if (d0Var.L) {
                        d0Var.l(yVar);
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, str2, w0.z.f9595s);
                    c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                    c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                    c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                    c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                    c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                    c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                    c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                    c0.e0.G(d0Var, list2, w0.h0.f9514s);
                    eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                    d0Var.q(true);
                    d0Var.q(false);
                    f23 = f19;
                    f24 = f22;
                    f25 = f20;
                    f26 = f21;
                    f27 = f17;
                    list3 = list2;
                    f28 = f18;
                    f29 = f16;
                } else {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i2111111 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    } else {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i2111112 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    }
                    d0Var.r();
                    yVar = w0.y.f9587s;
                    d0Var.U(-548224868);
                    if (d0Var.f2429a instanceof w0.w) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.Q(125, 1, null, null);
                    d0Var.f2445q = true;
                    if (d0Var.L) {
                        d0Var.l(yVar);
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, str2, w0.z.f9595s);
                    c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                    c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                    c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                    c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                    c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                    c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                    c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                    c0.e0.G(d0Var, list2, w0.h0.f9514s);
                    eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                    d0Var.q(true);
                    d0Var.q(false);
                    f23 = f19;
                    f24 = f22;
                    f25 = f20;
                    f26 = f21;
                    f27 = f17;
                    list3 = list2;
                    f28 = f18;
                    f29 = f16;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
            }
            i11 |= 3072;
            f16 = f11;
            i16 = i10 & 16;
            if (i16 != 0) {
                if ((57344 & i9) == 0) {
                    f17 = f12;
                    if (d0Var.b(f17)) {
                        i17 = 16384;
                    } else {
                        i17 = 8192;
                    }
                    i11 |= i17;
                }
                i18 = i10 & 32;
                if (i18 != 0) {
                    i11 |= 196608;
                } else if ((i9 & 458752) == 0) {
                    if (d0Var.b(f13)) {
                        i19 = 131072;
                    } else {
                        i19 = 65536;
                    }
                    i11 |= i19;
                }
                i20 = i10 & 64;
                if (i20 != 0) {
                    i11 |= 1572864;
                } else if ((i9 & 3670016) == 0) {
                    if (d0Var.b(f14)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i11 |= i21;
                }
                i22 = i10 & 128;
                if (i22 != 0) {
                    i11 |= 12582912;
                } else if ((i9 & 29360128) == 0) {
                    if (d0Var.b(f15)) {
                        i23 = 8388608;
                    } else {
                        i23 = 4194304;
                    }
                    i11 |= i23;
                }
                i24 = i10 & 256;
                if (i24 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i9) == 0) {
                        if (d0Var.g(eVar)) {
                            i25 = 536870912;
                        } else {
                            i25 = 268435456;
                        }
                    }
                    if (i24 != 256) {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i2111113 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        } else {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i2111114 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        }
                        d0Var.r();
                        yVar = w0.y.f9587s;
                        d0Var.U(-548224868);
                        if (d0Var.f2429a instanceof w0.w) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.Q(125, 1, null, null);
                        d0Var.f2445q = true;
                        if (d0Var.L) {
                            d0Var.l(yVar);
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, str2, w0.z.f9595s);
                        c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                        c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                        c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                        c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                        c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                        c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                        c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                        c0.e0.G(d0Var, list2, w0.h0.f9514s);
                        eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                        d0Var.q(true);
                        d0Var.q(false);
                        f23 = f19;
                        f24 = f22;
                        f25 = f20;
                        f26 = f21;
                        f27 = f17;
                        list3 = list2;
                        f28 = f18;
                        f29 = f16;
                    } else {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i2111115 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        } else {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i2111116 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        }
                        d0Var.r();
                        yVar = w0.y.f9587s;
                        d0Var.U(-548224868);
                        if (d0Var.f2429a instanceof w0.w) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.Q(125, 1, null, null);
                        d0Var.f2445q = true;
                        if (d0Var.L) {
                            d0Var.l(yVar);
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, str2, w0.z.f9595s);
                        c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                        c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                        c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                        c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                        c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                        c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                        c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                        c0.e0.G(d0Var, list2, w0.h0.f9514s);
                        eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                        d0Var.q(true);
                        d0Var.q(false);
                        f23 = f19;
                        f24 = f22;
                        f25 = f20;
                        f26 = f21;
                        f27 = f17;
                        list3 = list2;
                        f28 = f18;
                        f29 = f16;
                    }
                    u1VarS = d0Var.s();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
                }
                i25 = 805306368;
                i11 |= i25;
                if (i24 != 256) {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i2111117 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    } else {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i2111118 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    }
                    d0Var.r();
                    yVar = w0.y.f9587s;
                    d0Var.U(-548224868);
                    if (d0Var.f2429a instanceof w0.w) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.Q(125, 1, null, null);
                    d0Var.f2445q = true;
                    if (d0Var.L) {
                        d0Var.l(yVar);
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, str2, w0.z.f9595s);
                    c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                    c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                    c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                    c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                    c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                    c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                    c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                    c0.e0.G(d0Var, list2, w0.h0.f9514s);
                    eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                    d0Var.q(true);
                    d0Var.q(false);
                    f23 = f19;
                    f24 = f22;
                    f25 = f20;
                    f26 = f21;
                    f27 = f17;
                    list3 = list2;
                    f28 = f18;
                    f29 = f16;
                } else {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i2111119 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    } else {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i21111110 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    }
                    d0Var.r();
                    yVar = w0.y.f9587s;
                    d0Var.U(-548224868);
                    if (d0Var.f2429a instanceof w0.w) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.Q(125, 1, null, null);
                    d0Var.f2445q = true;
                    if (d0Var.L) {
                        d0Var.l(yVar);
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, str2, w0.z.f9595s);
                    c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                    c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                    c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                    c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                    c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                    c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                    c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                    c0.e0.G(d0Var, list2, w0.h0.f9514s);
                    eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                    d0Var.q(true);
                    d0Var.q(false);
                    f23 = f19;
                    f24 = f22;
                    f25 = f20;
                    f26 = f21;
                    f27 = f17;
                    list3 = list2;
                    f28 = f18;
                    f29 = f16;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
            }
            i11 |= 24576;
            f17 = f12;
            i18 = i10 & 32;
            if (i18 != 0) {
                i11 |= 196608;
            } else if ((i9 & 458752) == 0) {
                if (d0Var.b(f13)) {
                    i19 = 131072;
                } else {
                    i19 = 65536;
                }
                i11 |= i19;
            }
            i20 = i10 & 64;
            if (i20 != 0) {
                i11 |= 1572864;
            } else if ((i9 & 3670016) == 0) {
                if (d0Var.b(f14)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i11 |= i21;
            }
            i22 = i10 & 128;
            if (i22 != 0) {
                i11 |= 12582912;
            } else if ((i9 & 29360128) == 0) {
                if (d0Var.b(f15)) {
                    i23 = 8388608;
                } else {
                    i23 = 4194304;
                }
                i11 |= i23;
            }
            i24 = i10 & 256;
            if (i24 != 0) {
                i11 |= 33554432;
            }
            if ((i10 & 512) != 0) {
                if ((1879048192 & i9) == 0) {
                    if (d0Var.g(eVar)) {
                        i25 = 536870912;
                    } else {
                        i25 = 268435456;
                    }
                }
                if (i24 != 256) {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i21111111 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    } else {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i21111112 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    }
                    d0Var.r();
                    yVar = w0.y.f9587s;
                    d0Var.U(-548224868);
                    if (d0Var.f2429a instanceof w0.w) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.Q(125, 1, null, null);
                    d0Var.f2445q = true;
                    if (d0Var.L) {
                        d0Var.l(yVar);
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, str2, w0.z.f9595s);
                    c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                    c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                    c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                    c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                    c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                    c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                    c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                    c0.e0.G(d0Var, list2, w0.h0.f9514s);
                    eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                    d0Var.q(true);
                    d0Var.q(false);
                    f23 = f19;
                    f24 = f22;
                    f25 = f20;
                    f26 = f21;
                    f27 = f17;
                    list3 = list2;
                    f28 = f18;
                    f29 = f16;
                } else {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i21111113 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    } else {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i21111114 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    }
                    d0Var.r();
                    yVar = w0.y.f9587s;
                    d0Var.U(-548224868);
                    if (d0Var.f2429a instanceof w0.w) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.Q(125, 1, null, null);
                    d0Var.f2445q = true;
                    if (d0Var.L) {
                        d0Var.l(yVar);
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, str2, w0.z.f9595s);
                    c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                    c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                    c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                    c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                    c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                    c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                    c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                    c0.e0.G(d0Var, list2, w0.h0.f9514s);
                    eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                    d0Var.q(true);
                    d0Var.q(false);
                    f23 = f19;
                    f24 = f22;
                    f25 = f20;
                    f26 = f21;
                    f27 = f17;
                    list3 = list2;
                    f28 = f18;
                    f29 = f16;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
            }
            i25 = 805306368;
            i11 |= i25;
            if (i24 != 256) {
                d0Var.R();
                if ((i9 & 1) != 0) {
                    if (i26 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i27 != 0) {
                        f18 = 0.0f;
                    } else {
                        f18 = f9;
                    }
                    if (i12 != 0) {
                        f19 = 0.0f;
                    } else {
                        f19 = f10;
                    }
                    if (i14 != 0) {
                        f16 = 0.0f;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    }
                    if (i18 == 0) {
                    }
                    if (i20 != 0) {
                        f21 = 0.0f;
                    } else {
                        f21 = f14;
                    }
                    if (i22 == 0) {
                    }
                    if (i24 != 0) {
                        int i21111115 = w0.b1.f9434a;
                        list2 = z6.q.f11103s;
                        i11 &= -234881025;
                    } else {
                        list2 = list;
                    }
                } else {
                    if (i26 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i27 != 0) {
                        f18 = 0.0f;
                    } else {
                        f18 = f9;
                    }
                    if (i12 != 0) {
                        f19 = 0.0f;
                    } else {
                        f19 = f10;
                    }
                    if (i14 != 0) {
                        f16 = 0.0f;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    }
                    if (i18 == 0) {
                    }
                    if (i20 != 0) {
                        f21 = 0.0f;
                    } else {
                        f21 = f14;
                    }
                    if (i22 == 0) {
                    }
                    if (i24 != 0) {
                        int i21111116 = w0.b1.f9434a;
                        list2 = z6.q.f11103s;
                        i11 &= -234881025;
                    } else {
                        list2 = list;
                    }
                }
                d0Var.r();
                yVar = w0.y.f9587s;
                d0Var.U(-548224868);
                if (d0Var.f2429a instanceof w0.w) {
                    c0.e0.w();
                    throw null;
                }
                d0Var.Q(125, 1, null, null);
                d0Var.f2445q = true;
                if (d0Var.L) {
                    d0Var.l(yVar);
                } else {
                    d0Var.g0();
                }
                c0.e0.G(d0Var, str2, w0.z.f9595s);
                c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                c0.e0.G(d0Var, list2, w0.h0.f9514s);
                eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                d0Var.q(true);
                d0Var.q(false);
                f23 = f19;
                f24 = f22;
                f25 = f20;
                f26 = f21;
                f27 = f17;
                list3 = list2;
                f28 = f18;
                f29 = f16;
            } else {
                d0Var.R();
                if ((i9 & 1) != 0) {
                    if (i26 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i27 != 0) {
                        f18 = 0.0f;
                    } else {
                        f18 = f9;
                    }
                    if (i12 != 0) {
                        f19 = 0.0f;
                    } else {
                        f19 = f10;
                    }
                    if (i14 != 0) {
                        f16 = 0.0f;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    }
                    if (i18 == 0) {
                    }
                    if (i20 != 0) {
                        f21 = 0.0f;
                    } else {
                        f21 = f14;
                    }
                    if (i22 == 0) {
                    }
                    if (i24 != 0) {
                        int i21111117 = w0.b1.f9434a;
                        list2 = z6.q.f11103s;
                        i11 &= -234881025;
                    } else {
                        list2 = list;
                    }
                } else {
                    if (i26 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i27 != 0) {
                        f18 = 0.0f;
                    } else {
                        f18 = f9;
                    }
                    if (i12 != 0) {
                        f19 = 0.0f;
                    } else {
                        f19 = f10;
                    }
                    if (i14 != 0) {
                        f16 = 0.0f;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    }
                    if (i18 == 0) {
                    }
                    if (i20 != 0) {
                        f21 = 0.0f;
                    } else {
                        f21 = f14;
                    }
                    if (i22 == 0) {
                    }
                    if (i24 != 0) {
                        int i21111118 = w0.b1.f9434a;
                        list2 = z6.q.f11103s;
                        i11 &= -234881025;
                    } else {
                        list2 = list;
                    }
                }
                d0Var.r();
                yVar = w0.y.f9587s;
                d0Var.U(-548224868);
                if (d0Var.f2429a instanceof w0.w) {
                    c0.e0.w();
                    throw null;
                }
                d0Var.Q(125, 1, null, null);
                d0Var.f2445q = true;
                if (d0Var.L) {
                    d0Var.l(yVar);
                } else {
                    d0Var.g0();
                }
                c0.e0.G(d0Var, str2, w0.z.f9595s);
                c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                c0.e0.G(d0Var, list2, w0.h0.f9514s);
                eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                d0Var.q(true);
                d0Var.q(false);
                f23 = f19;
                f24 = f22;
                f25 = f20;
                f26 = f21;
                f27 = f17;
                list3 = list2;
                f28 = f18;
                f29 = f16;
            }
            u1VarS = d0Var.s();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
        }
        i11 |= 48;
        i12 = i10 & 4;
        if (i12 != 0) {
            if ((i9 & 896) == 0) {
                if (d0Var.b(f10)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i11 |= i13;
            }
            i14 = i10 & 8;
            if (i14 != 0) {
                if ((i9 & 7168) == 0) {
                    f16 = f11;
                    if (d0Var.b(f16)) {
                        i15 = 2048;
                    } else {
                        i15 = 1024;
                    }
                    i11 |= i15;
                }
                i16 = i10 & 16;
                if (i16 != 0) {
                    if ((57344 & i9) == 0) {
                        f17 = f12;
                        if (d0Var.b(f17)) {
                            i17 = 16384;
                        } else {
                            i17 = 8192;
                        }
                        i11 |= i17;
                    }
                    i18 = i10 & 32;
                    if (i18 != 0) {
                        i11 |= 196608;
                    } else if ((i9 & 458752) == 0) {
                        if (d0Var.b(f13)) {
                            i19 = 131072;
                        } else {
                            i19 = 65536;
                        }
                        i11 |= i19;
                    }
                    i20 = i10 & 64;
                    if (i20 != 0) {
                        i11 |= 1572864;
                    } else if ((i9 & 3670016) == 0) {
                        if (d0Var.b(f14)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i11 |= i21;
                    }
                    i22 = i10 & 128;
                    if (i22 != 0) {
                        i11 |= 12582912;
                    } else if ((i9 & 29360128) == 0) {
                        if (d0Var.b(f15)) {
                            i23 = 8388608;
                        } else {
                            i23 = 4194304;
                        }
                        i11 |= i23;
                    }
                    i24 = i10 & 256;
                    if (i24 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i9) == 0) {
                            if (d0Var.g(eVar)) {
                                i25 = 536870912;
                            } else {
                                i25 = 268435456;
                            }
                        }
                        if (i24 != 256) {
                            d0Var.R();
                            if ((i9 & 1) != 0) {
                                if (i26 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i27 != 0) {
                                    f18 = 0.0f;
                                } else {
                                    f18 = f9;
                                }
                                if (i12 != 0) {
                                    f19 = 0.0f;
                                } else {
                                    f19 = f10;
                                }
                                if (i14 != 0) {
                                    f16 = 0.0f;
                                }
                                if (i16 != 0) {
                                    f17 = 1.0f;
                                }
                                if (i18 == 0) {
                                }
                                if (i20 != 0) {
                                    f21 = 0.0f;
                                } else {
                                    f21 = f14;
                                }
                                if (i22 == 0) {
                                }
                                if (i24 != 0) {
                                    int i21111119 = w0.b1.f9434a;
                                    list2 = z6.q.f11103s;
                                    i11 &= -234881025;
                                } else {
                                    list2 = list;
                                }
                            } else {
                                if (i26 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i27 != 0) {
                                    f18 = 0.0f;
                                } else {
                                    f18 = f9;
                                }
                                if (i12 != 0) {
                                    f19 = 0.0f;
                                } else {
                                    f19 = f10;
                                }
                                if (i14 != 0) {
                                    f16 = 0.0f;
                                }
                                if (i16 != 0) {
                                    f17 = 1.0f;
                                }
                                if (i18 == 0) {
                                }
                                if (i20 != 0) {
                                    f21 = 0.0f;
                                } else {
                                    f21 = f14;
                                }
                                if (i22 == 0) {
                                }
                                if (i24 != 0) {
                                    int i211111110 = w0.b1.f9434a;
                                    list2 = z6.q.f11103s;
                                    i11 &= -234881025;
                                } else {
                                    list2 = list;
                                }
                            }
                            d0Var.r();
                            yVar = w0.y.f9587s;
                            d0Var.U(-548224868);
                            if (d0Var.f2429a instanceof w0.w) {
                                c0.e0.w();
                                throw null;
                            }
                            d0Var.Q(125, 1, null, null);
                            d0Var.f2445q = true;
                            if (d0Var.L) {
                                d0Var.l(yVar);
                            } else {
                                d0Var.g0();
                            }
                            c0.e0.G(d0Var, str2, w0.z.f9595s);
                            c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                            c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                            c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                            c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                            c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                            c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                            c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                            c0.e0.G(d0Var, list2, w0.h0.f9514s);
                            eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                            d0Var.q(true);
                            d0Var.q(false);
                            f23 = f19;
                            f24 = f22;
                            f25 = f20;
                            f26 = f21;
                            f27 = f17;
                            list3 = list2;
                            f28 = f18;
                            f29 = f16;
                        } else {
                            d0Var.R();
                            if ((i9 & 1) != 0) {
                                if (i26 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i27 != 0) {
                                    f18 = 0.0f;
                                } else {
                                    f18 = f9;
                                }
                                if (i12 != 0) {
                                    f19 = 0.0f;
                                } else {
                                    f19 = f10;
                                }
                                if (i14 != 0) {
                                    f16 = 0.0f;
                                }
                                if (i16 != 0) {
                                    f17 = 1.0f;
                                }
                                if (i18 == 0) {
                                }
                                if (i20 != 0) {
                                    f21 = 0.0f;
                                } else {
                                    f21 = f14;
                                }
                                if (i22 == 0) {
                                }
                                if (i24 != 0) {
                                    int i211111111 = w0.b1.f9434a;
                                    list2 = z6.q.f11103s;
                                    i11 &= -234881025;
                                } else {
                                    list2 = list;
                                }
                            } else {
                                if (i26 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i27 != 0) {
                                    f18 = 0.0f;
                                } else {
                                    f18 = f9;
                                }
                                if (i12 != 0) {
                                    f19 = 0.0f;
                                } else {
                                    f19 = f10;
                                }
                                if (i14 != 0) {
                                    f16 = 0.0f;
                                }
                                if (i16 != 0) {
                                    f17 = 1.0f;
                                }
                                if (i18 == 0) {
                                }
                                if (i20 != 0) {
                                    f21 = 0.0f;
                                } else {
                                    f21 = f14;
                                }
                                if (i22 == 0) {
                                }
                                if (i24 != 0) {
                                    int i211111112 = w0.b1.f9434a;
                                    list2 = z6.q.f11103s;
                                    i11 &= -234881025;
                                } else {
                                    list2 = list;
                                }
                            }
                            d0Var.r();
                            yVar = w0.y.f9587s;
                            d0Var.U(-548224868);
                            if (d0Var.f2429a instanceof w0.w) {
                                c0.e0.w();
                                throw null;
                            }
                            d0Var.Q(125, 1, null, null);
                            d0Var.f2445q = true;
                            if (d0Var.L) {
                                d0Var.l(yVar);
                            } else {
                                d0Var.g0();
                            }
                            c0.e0.G(d0Var, str2, w0.z.f9595s);
                            c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                            c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                            c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                            c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                            c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                            c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                            c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                            c0.e0.G(d0Var, list2, w0.h0.f9514s);
                            eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                            d0Var.q(true);
                            d0Var.q(false);
                            f23 = f19;
                            f24 = f22;
                            f25 = f20;
                            f26 = f21;
                            f27 = f17;
                            list3 = list2;
                            f28 = f18;
                            f29 = f16;
                        }
                        u1VarS = d0Var.s();
                        if (u1VarS == null) {
                            return;
                        }
                        u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
                    }
                    i25 = 805306368;
                    i11 |= i25;
                    if (i24 != 256) {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i211111113 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        } else {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i211111114 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        }
                        d0Var.r();
                        yVar = w0.y.f9587s;
                        d0Var.U(-548224868);
                        if (d0Var.f2429a instanceof w0.w) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.Q(125, 1, null, null);
                        d0Var.f2445q = true;
                        if (d0Var.L) {
                            d0Var.l(yVar);
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, str2, w0.z.f9595s);
                        c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                        c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                        c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                        c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                        c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                        c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                        c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                        c0.e0.G(d0Var, list2, w0.h0.f9514s);
                        eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                        d0Var.q(true);
                        d0Var.q(false);
                        f23 = f19;
                        f24 = f22;
                        f25 = f20;
                        f26 = f21;
                        f27 = f17;
                        list3 = list2;
                        f28 = f18;
                        f29 = f16;
                    } else {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i211111115 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        } else {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i211111116 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        }
                        d0Var.r();
                        yVar = w0.y.f9587s;
                        d0Var.U(-548224868);
                        if (d0Var.f2429a instanceof w0.w) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.Q(125, 1, null, null);
                        d0Var.f2445q = true;
                        if (d0Var.L) {
                            d0Var.l(yVar);
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, str2, w0.z.f9595s);
                        c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                        c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                        c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                        c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                        c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                        c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                        c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                        c0.e0.G(d0Var, list2, w0.h0.f9514s);
                        eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                        d0Var.q(true);
                        d0Var.q(false);
                        f23 = f19;
                        f24 = f22;
                        f25 = f20;
                        f26 = f21;
                        f27 = f17;
                        list3 = list2;
                        f28 = f18;
                        f29 = f16;
                    }
                    u1VarS = d0Var.s();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
                }
                i11 |= 24576;
                f17 = f12;
                i18 = i10 & 32;
                if (i18 != 0) {
                    i11 |= 196608;
                } else if ((i9 & 458752) == 0) {
                    if (d0Var.b(f13)) {
                        i19 = 131072;
                    } else {
                        i19 = 65536;
                    }
                    i11 |= i19;
                }
                i20 = i10 & 64;
                if (i20 != 0) {
                    i11 |= 1572864;
                } else if ((i9 & 3670016) == 0) {
                    if (d0Var.b(f14)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i11 |= i21;
                }
                i22 = i10 & 128;
                if (i22 != 0) {
                    i11 |= 12582912;
                } else if ((i9 & 29360128) == 0) {
                    if (d0Var.b(f15)) {
                        i23 = 8388608;
                    } else {
                        i23 = 4194304;
                    }
                    i11 |= i23;
                }
                i24 = i10 & 256;
                if (i24 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i9) == 0) {
                        if (d0Var.g(eVar)) {
                            i25 = 536870912;
                        } else {
                            i25 = 268435456;
                        }
                    }
                    if (i24 != 256) {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i211111117 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        } else {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i211111118 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        }
                        d0Var.r();
                        yVar = w0.y.f9587s;
                        d0Var.U(-548224868);
                        if (d0Var.f2429a instanceof w0.w) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.Q(125, 1, null, null);
                        d0Var.f2445q = true;
                        if (d0Var.L) {
                            d0Var.l(yVar);
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, str2, w0.z.f9595s);
                        c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                        c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                        c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                        c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                        c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                        c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                        c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                        c0.e0.G(d0Var, list2, w0.h0.f9514s);
                        eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                        d0Var.q(true);
                        d0Var.q(false);
                        f23 = f19;
                        f24 = f22;
                        f25 = f20;
                        f26 = f21;
                        f27 = f17;
                        list3 = list2;
                        f28 = f18;
                        f29 = f16;
                    } else {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i211111119 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        } else {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i2111111110 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        }
                        d0Var.r();
                        yVar = w0.y.f9587s;
                        d0Var.U(-548224868);
                        if (d0Var.f2429a instanceof w0.w) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.Q(125, 1, null, null);
                        d0Var.f2445q = true;
                        if (d0Var.L) {
                            d0Var.l(yVar);
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, str2, w0.z.f9595s);
                        c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                        c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                        c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                        c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                        c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                        c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                        c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                        c0.e0.G(d0Var, list2, w0.h0.f9514s);
                        eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                        d0Var.q(true);
                        d0Var.q(false);
                        f23 = f19;
                        f24 = f22;
                        f25 = f20;
                        f26 = f21;
                        f27 = f17;
                        list3 = list2;
                        f28 = f18;
                        f29 = f16;
                    }
                    u1VarS = d0Var.s();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
                }
                i25 = 805306368;
                i11 |= i25;
                if (i24 != 256) {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i2111111111 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    } else {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i2111111112 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    }
                    d0Var.r();
                    yVar = w0.y.f9587s;
                    d0Var.U(-548224868);
                    if (d0Var.f2429a instanceof w0.w) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.Q(125, 1, null, null);
                    d0Var.f2445q = true;
                    if (d0Var.L) {
                        d0Var.l(yVar);
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, str2, w0.z.f9595s);
                    c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                    c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                    c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                    c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                    c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                    c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                    c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                    c0.e0.G(d0Var, list2, w0.h0.f9514s);
                    eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                    d0Var.q(true);
                    d0Var.q(false);
                    f23 = f19;
                    f24 = f22;
                    f25 = f20;
                    f26 = f21;
                    f27 = f17;
                    list3 = list2;
                    f28 = f18;
                    f29 = f16;
                } else {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i2111111113 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    } else {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i2111111114 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    }
                    d0Var.r();
                    yVar = w0.y.f9587s;
                    d0Var.U(-548224868);
                    if (d0Var.f2429a instanceof w0.w) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.Q(125, 1, null, null);
                    d0Var.f2445q = true;
                    if (d0Var.L) {
                        d0Var.l(yVar);
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, str2, w0.z.f9595s);
                    c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                    c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                    c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                    c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                    c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                    c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                    c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                    c0.e0.G(d0Var, list2, w0.h0.f9514s);
                    eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                    d0Var.q(true);
                    d0Var.q(false);
                    f23 = f19;
                    f24 = f22;
                    f25 = f20;
                    f26 = f21;
                    f27 = f17;
                    list3 = list2;
                    f28 = f18;
                    f29 = f16;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
            }
            i11 |= 3072;
            f16 = f11;
            i16 = i10 & 16;
            if (i16 != 0) {
                if ((57344 & i9) == 0) {
                    f17 = f12;
                    if (d0Var.b(f17)) {
                        i17 = 16384;
                    } else {
                        i17 = 8192;
                    }
                    i11 |= i17;
                }
                i18 = i10 & 32;
                if (i18 != 0) {
                    i11 |= 196608;
                } else if ((i9 & 458752) == 0) {
                    if (d0Var.b(f13)) {
                        i19 = 131072;
                    } else {
                        i19 = 65536;
                    }
                    i11 |= i19;
                }
                i20 = i10 & 64;
                if (i20 != 0) {
                    i11 |= 1572864;
                } else if ((i9 & 3670016) == 0) {
                    if (d0Var.b(f14)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i11 |= i21;
                }
                i22 = i10 & 128;
                if (i22 != 0) {
                    i11 |= 12582912;
                } else if ((i9 & 29360128) == 0) {
                    if (d0Var.b(f15)) {
                        i23 = 8388608;
                    } else {
                        i23 = 4194304;
                    }
                    i11 |= i23;
                }
                i24 = i10 & 256;
                if (i24 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i9) == 0) {
                        if (d0Var.g(eVar)) {
                            i25 = 536870912;
                        } else {
                            i25 = 268435456;
                        }
                    }
                    if (i24 != 256) {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i2111111115 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        } else {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i2111111116 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        }
                        d0Var.r();
                        yVar = w0.y.f9587s;
                        d0Var.U(-548224868);
                        if (d0Var.f2429a instanceof w0.w) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.Q(125, 1, null, null);
                        d0Var.f2445q = true;
                        if (d0Var.L) {
                            d0Var.l(yVar);
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, str2, w0.z.f9595s);
                        c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                        c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                        c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                        c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                        c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                        c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                        c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                        c0.e0.G(d0Var, list2, w0.h0.f9514s);
                        eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                        d0Var.q(true);
                        d0Var.q(false);
                        f23 = f19;
                        f24 = f22;
                        f25 = f20;
                        f26 = f21;
                        f27 = f17;
                        list3 = list2;
                        f28 = f18;
                        f29 = f16;
                    } else {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i2111111117 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        } else {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i2111111118 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        }
                        d0Var.r();
                        yVar = w0.y.f9587s;
                        d0Var.U(-548224868);
                        if (d0Var.f2429a instanceof w0.w) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.Q(125, 1, null, null);
                        d0Var.f2445q = true;
                        if (d0Var.L) {
                            d0Var.l(yVar);
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, str2, w0.z.f9595s);
                        c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                        c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                        c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                        c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                        c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                        c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                        c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                        c0.e0.G(d0Var, list2, w0.h0.f9514s);
                        eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                        d0Var.q(true);
                        d0Var.q(false);
                        f23 = f19;
                        f24 = f22;
                        f25 = f20;
                        f26 = f21;
                        f27 = f17;
                        list3 = list2;
                        f28 = f18;
                        f29 = f16;
                    }
                    u1VarS = d0Var.s();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
                }
                i25 = 805306368;
                i11 |= i25;
                if (i24 != 256) {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i2111111119 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    } else {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i21111111110 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    }
                    d0Var.r();
                    yVar = w0.y.f9587s;
                    d0Var.U(-548224868);
                    if (d0Var.f2429a instanceof w0.w) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.Q(125, 1, null, null);
                    d0Var.f2445q = true;
                    if (d0Var.L) {
                        d0Var.l(yVar);
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, str2, w0.z.f9595s);
                    c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                    c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                    c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                    c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                    c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                    c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                    c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                    c0.e0.G(d0Var, list2, w0.h0.f9514s);
                    eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                    d0Var.q(true);
                    d0Var.q(false);
                    f23 = f19;
                    f24 = f22;
                    f25 = f20;
                    f26 = f21;
                    f27 = f17;
                    list3 = list2;
                    f28 = f18;
                    f29 = f16;
                } else {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i21111111111 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    } else {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i21111111112 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    }
                    d0Var.r();
                    yVar = w0.y.f9587s;
                    d0Var.U(-548224868);
                    if (d0Var.f2429a instanceof w0.w) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.Q(125, 1, null, null);
                    d0Var.f2445q = true;
                    if (d0Var.L) {
                        d0Var.l(yVar);
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, str2, w0.z.f9595s);
                    c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                    c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                    c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                    c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                    c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                    c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                    c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                    c0.e0.G(d0Var, list2, w0.h0.f9514s);
                    eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                    d0Var.q(true);
                    d0Var.q(false);
                    f23 = f19;
                    f24 = f22;
                    f25 = f20;
                    f26 = f21;
                    f27 = f17;
                    list3 = list2;
                    f28 = f18;
                    f29 = f16;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
            }
            i11 |= 24576;
            f17 = f12;
            i18 = i10 & 32;
            if (i18 != 0) {
                i11 |= 196608;
            } else if ((i9 & 458752) == 0) {
                if (d0Var.b(f13)) {
                    i19 = 131072;
                } else {
                    i19 = 65536;
                }
                i11 |= i19;
            }
            i20 = i10 & 64;
            if (i20 != 0) {
                i11 |= 1572864;
            } else if ((i9 & 3670016) == 0) {
                if (d0Var.b(f14)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i11 |= i21;
            }
            i22 = i10 & 128;
            if (i22 != 0) {
                i11 |= 12582912;
            } else if ((i9 & 29360128) == 0) {
                if (d0Var.b(f15)) {
                    i23 = 8388608;
                } else {
                    i23 = 4194304;
                }
                i11 |= i23;
            }
            i24 = i10 & 256;
            if (i24 != 0) {
                i11 |= 33554432;
            }
            if ((i10 & 512) != 0) {
                if ((1879048192 & i9) == 0) {
                    if (d0Var.g(eVar)) {
                        i25 = 536870912;
                    } else {
                        i25 = 268435456;
                    }
                }
                if (i24 != 256) {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i21111111113 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    } else {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i21111111114 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    }
                    d0Var.r();
                    yVar = w0.y.f9587s;
                    d0Var.U(-548224868);
                    if (d0Var.f2429a instanceof w0.w) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.Q(125, 1, null, null);
                    d0Var.f2445q = true;
                    if (d0Var.L) {
                        d0Var.l(yVar);
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, str2, w0.z.f9595s);
                    c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                    c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                    c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                    c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                    c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                    c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                    c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                    c0.e0.G(d0Var, list2, w0.h0.f9514s);
                    eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                    d0Var.q(true);
                    d0Var.q(false);
                    f23 = f19;
                    f24 = f22;
                    f25 = f20;
                    f26 = f21;
                    f27 = f17;
                    list3 = list2;
                    f28 = f18;
                    f29 = f16;
                } else {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i21111111115 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    } else {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i21111111116 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    }
                    d0Var.r();
                    yVar = w0.y.f9587s;
                    d0Var.U(-548224868);
                    if (d0Var.f2429a instanceof w0.w) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.Q(125, 1, null, null);
                    d0Var.f2445q = true;
                    if (d0Var.L) {
                        d0Var.l(yVar);
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, str2, w0.z.f9595s);
                    c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                    c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                    c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                    c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                    c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                    c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                    c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                    c0.e0.G(d0Var, list2, w0.h0.f9514s);
                    eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                    d0Var.q(true);
                    d0Var.q(false);
                    f23 = f19;
                    f24 = f22;
                    f25 = f20;
                    f26 = f21;
                    f27 = f17;
                    list3 = list2;
                    f28 = f18;
                    f29 = f16;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
            }
            i25 = 805306368;
            i11 |= i25;
            if (i24 != 256) {
                d0Var.R();
                if ((i9 & 1) != 0) {
                    if (i26 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i27 != 0) {
                        f18 = 0.0f;
                    } else {
                        f18 = f9;
                    }
                    if (i12 != 0) {
                        f19 = 0.0f;
                    } else {
                        f19 = f10;
                    }
                    if (i14 != 0) {
                        f16 = 0.0f;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    }
                    if (i18 == 0) {
                    }
                    if (i20 != 0) {
                        f21 = 0.0f;
                    } else {
                        f21 = f14;
                    }
                    if (i22 == 0) {
                    }
                    if (i24 != 0) {
                        int i21111111117 = w0.b1.f9434a;
                        list2 = z6.q.f11103s;
                        i11 &= -234881025;
                    } else {
                        list2 = list;
                    }
                } else {
                    if (i26 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i27 != 0) {
                        f18 = 0.0f;
                    } else {
                        f18 = f9;
                    }
                    if (i12 != 0) {
                        f19 = 0.0f;
                    } else {
                        f19 = f10;
                    }
                    if (i14 != 0) {
                        f16 = 0.0f;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    }
                    if (i18 == 0) {
                    }
                    if (i20 != 0) {
                        f21 = 0.0f;
                    } else {
                        f21 = f14;
                    }
                    if (i22 == 0) {
                    }
                    if (i24 != 0) {
                        int i21111111118 = w0.b1.f9434a;
                        list2 = z6.q.f11103s;
                        i11 &= -234881025;
                    } else {
                        list2 = list;
                    }
                }
                d0Var.r();
                yVar = w0.y.f9587s;
                d0Var.U(-548224868);
                if (d0Var.f2429a instanceof w0.w) {
                    c0.e0.w();
                    throw null;
                }
                d0Var.Q(125, 1, null, null);
                d0Var.f2445q = true;
                if (d0Var.L) {
                    d0Var.l(yVar);
                } else {
                    d0Var.g0();
                }
                c0.e0.G(d0Var, str2, w0.z.f9595s);
                c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                c0.e0.G(d0Var, list2, w0.h0.f9514s);
                eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                d0Var.q(true);
                d0Var.q(false);
                f23 = f19;
                f24 = f22;
                f25 = f20;
                f26 = f21;
                f27 = f17;
                list3 = list2;
                f28 = f18;
                f29 = f16;
            } else {
                d0Var.R();
                if ((i9 & 1) != 0) {
                    if (i26 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i27 != 0) {
                        f18 = 0.0f;
                    } else {
                        f18 = f9;
                    }
                    if (i12 != 0) {
                        f19 = 0.0f;
                    } else {
                        f19 = f10;
                    }
                    if (i14 != 0) {
                        f16 = 0.0f;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    }
                    if (i18 == 0) {
                    }
                    if (i20 != 0) {
                        f21 = 0.0f;
                    } else {
                        f21 = f14;
                    }
                    if (i22 == 0) {
                    }
                    if (i24 != 0) {
                        int i21111111119 = w0.b1.f9434a;
                        list2 = z6.q.f11103s;
                        i11 &= -234881025;
                    } else {
                        list2 = list;
                    }
                } else {
                    if (i26 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i27 != 0) {
                        f18 = 0.0f;
                    } else {
                        f18 = f9;
                    }
                    if (i12 != 0) {
                        f19 = 0.0f;
                    } else {
                        f19 = f10;
                    }
                    if (i14 != 0) {
                        f16 = 0.0f;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    }
                    if (i18 == 0) {
                    }
                    if (i20 != 0) {
                        f21 = 0.0f;
                    } else {
                        f21 = f14;
                    }
                    if (i22 == 0) {
                    }
                    if (i24 != 0) {
                        int i211111111110 = w0.b1.f9434a;
                        list2 = z6.q.f11103s;
                        i11 &= -234881025;
                    } else {
                        list2 = list;
                    }
                }
                d0Var.r();
                yVar = w0.y.f9587s;
                d0Var.U(-548224868);
                if (d0Var.f2429a instanceof w0.w) {
                    c0.e0.w();
                    throw null;
                }
                d0Var.Q(125, 1, null, null);
                d0Var.f2445q = true;
                if (d0Var.L) {
                    d0Var.l(yVar);
                } else {
                    d0Var.g0();
                }
                c0.e0.G(d0Var, str2, w0.z.f9595s);
                c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                c0.e0.G(d0Var, list2, w0.h0.f9514s);
                eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                d0Var.q(true);
                d0Var.q(false);
                f23 = f19;
                f24 = f22;
                f25 = f20;
                f26 = f21;
                f27 = f17;
                list3 = list2;
                f28 = f18;
                f29 = f16;
            }
            u1VarS = d0Var.s();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
        }
        i11 |= 384;
        i14 = i10 & 8;
        if (i14 != 0) {
            if ((i9 & 7168) == 0) {
                f16 = f11;
                if (d0Var.b(f16)) {
                    i15 = 2048;
                } else {
                    i15 = 1024;
                }
                i11 |= i15;
            }
            i16 = i10 & 16;
            if (i16 != 0) {
                if ((57344 & i9) == 0) {
                    f17 = f12;
                    if (d0Var.b(f17)) {
                        i17 = 16384;
                    } else {
                        i17 = 8192;
                    }
                    i11 |= i17;
                }
                i18 = i10 & 32;
                if (i18 != 0) {
                    i11 |= 196608;
                } else if ((i9 & 458752) == 0) {
                    if (d0Var.b(f13)) {
                        i19 = 131072;
                    } else {
                        i19 = 65536;
                    }
                    i11 |= i19;
                }
                i20 = i10 & 64;
                if (i20 != 0) {
                    i11 |= 1572864;
                } else if ((i9 & 3670016) == 0) {
                    if (d0Var.b(f14)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i11 |= i21;
                }
                i22 = i10 & 128;
                if (i22 != 0) {
                    i11 |= 12582912;
                } else if ((i9 & 29360128) == 0) {
                    if (d0Var.b(f15)) {
                        i23 = 8388608;
                    } else {
                        i23 = 4194304;
                    }
                    i11 |= i23;
                }
                i24 = i10 & 256;
                if (i24 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i9) == 0) {
                        if (d0Var.g(eVar)) {
                            i25 = 536870912;
                        } else {
                            i25 = 268435456;
                        }
                    }
                    if (i24 != 256) {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i211111111111 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        } else {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i211111111112 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        }
                        d0Var.r();
                        yVar = w0.y.f9587s;
                        d0Var.U(-548224868);
                        if (d0Var.f2429a instanceof w0.w) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.Q(125, 1, null, null);
                        d0Var.f2445q = true;
                        if (d0Var.L) {
                            d0Var.l(yVar);
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, str2, w0.z.f9595s);
                        c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                        c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                        c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                        c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                        c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                        c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                        c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                        c0.e0.G(d0Var, list2, w0.h0.f9514s);
                        eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                        d0Var.q(true);
                        d0Var.q(false);
                        f23 = f19;
                        f24 = f22;
                        f25 = f20;
                        f26 = f21;
                        f27 = f17;
                        list3 = list2;
                        f28 = f18;
                        f29 = f16;
                    } else {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i211111111113 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        } else {
                            if (i26 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i27 != 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = f9;
                            }
                            if (i12 != 0) {
                                f19 = 0.0f;
                            } else {
                                f19 = f10;
                            }
                            if (i14 != 0) {
                                f16 = 0.0f;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            }
                            if (i18 == 0) {
                            }
                            if (i20 != 0) {
                                f21 = 0.0f;
                            } else {
                                f21 = f14;
                            }
                            if (i22 == 0) {
                            }
                            if (i24 != 0) {
                                int i211111111114 = w0.b1.f9434a;
                                list2 = z6.q.f11103s;
                                i11 &= -234881025;
                            } else {
                                list2 = list;
                            }
                        }
                        d0Var.r();
                        yVar = w0.y.f9587s;
                        d0Var.U(-548224868);
                        if (d0Var.f2429a instanceof w0.w) {
                            c0.e0.w();
                            throw null;
                        }
                        d0Var.Q(125, 1, null, null);
                        d0Var.f2445q = true;
                        if (d0Var.L) {
                            d0Var.l(yVar);
                        } else {
                            d0Var.g0();
                        }
                        c0.e0.G(d0Var, str2, w0.z.f9595s);
                        c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                        c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                        c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                        c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                        c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                        c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                        c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                        c0.e0.G(d0Var, list2, w0.h0.f9514s);
                        eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                        d0Var.q(true);
                        d0Var.q(false);
                        f23 = f19;
                        f24 = f22;
                        f25 = f20;
                        f26 = f21;
                        f27 = f17;
                        list3 = list2;
                        f28 = f18;
                        f29 = f16;
                    }
                    u1VarS = d0Var.s();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
                }
                i25 = 805306368;
                i11 |= i25;
                if (i24 != 256) {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i211111111115 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    } else {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i211111111116 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    }
                    d0Var.r();
                    yVar = w0.y.f9587s;
                    d0Var.U(-548224868);
                    if (d0Var.f2429a instanceof w0.w) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.Q(125, 1, null, null);
                    d0Var.f2445q = true;
                    if (d0Var.L) {
                        d0Var.l(yVar);
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, str2, w0.z.f9595s);
                    c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                    c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                    c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                    c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                    c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                    c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                    c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                    c0.e0.G(d0Var, list2, w0.h0.f9514s);
                    eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                    d0Var.q(true);
                    d0Var.q(false);
                    f23 = f19;
                    f24 = f22;
                    f25 = f20;
                    f26 = f21;
                    f27 = f17;
                    list3 = list2;
                    f28 = f18;
                    f29 = f16;
                } else {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i211111111117 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    } else {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i211111111118 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    }
                    d0Var.r();
                    yVar = w0.y.f9587s;
                    d0Var.U(-548224868);
                    if (d0Var.f2429a instanceof w0.w) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.Q(125, 1, null, null);
                    d0Var.f2445q = true;
                    if (d0Var.L) {
                        d0Var.l(yVar);
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, str2, w0.z.f9595s);
                    c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                    c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                    c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                    c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                    c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                    c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                    c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                    c0.e0.G(d0Var, list2, w0.h0.f9514s);
                    eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                    d0Var.q(true);
                    d0Var.q(false);
                    f23 = f19;
                    f24 = f22;
                    f25 = f20;
                    f26 = f21;
                    f27 = f17;
                    list3 = list2;
                    f28 = f18;
                    f29 = f16;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
            }
            i11 |= 24576;
            f17 = f12;
            i18 = i10 & 32;
            if (i18 != 0) {
                i11 |= 196608;
            } else if ((i9 & 458752) == 0) {
                if (d0Var.b(f13)) {
                    i19 = 131072;
                } else {
                    i19 = 65536;
                }
                i11 |= i19;
            }
            i20 = i10 & 64;
            if (i20 != 0) {
                i11 |= 1572864;
            } else if ((i9 & 3670016) == 0) {
                if (d0Var.b(f14)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i11 |= i21;
            }
            i22 = i10 & 128;
            if (i22 != 0) {
                i11 |= 12582912;
            } else if ((i9 & 29360128) == 0) {
                if (d0Var.b(f15)) {
                    i23 = 8388608;
                } else {
                    i23 = 4194304;
                }
                i11 |= i23;
            }
            i24 = i10 & 256;
            if (i24 != 0) {
                i11 |= 33554432;
            }
            if ((i10 & 512) != 0) {
                if ((1879048192 & i9) == 0) {
                    if (d0Var.g(eVar)) {
                        i25 = 536870912;
                    } else {
                        i25 = 268435456;
                    }
                }
                if (i24 != 256) {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i211111111119 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    } else {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i2111111111110 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    }
                    d0Var.r();
                    yVar = w0.y.f9587s;
                    d0Var.U(-548224868);
                    if (d0Var.f2429a instanceof w0.w) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.Q(125, 1, null, null);
                    d0Var.f2445q = true;
                    if (d0Var.L) {
                        d0Var.l(yVar);
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, str2, w0.z.f9595s);
                    c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                    c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                    c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                    c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                    c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                    c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                    c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                    c0.e0.G(d0Var, list2, w0.h0.f9514s);
                    eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                    d0Var.q(true);
                    d0Var.q(false);
                    f23 = f19;
                    f24 = f22;
                    f25 = f20;
                    f26 = f21;
                    f27 = f17;
                    list3 = list2;
                    f28 = f18;
                    f29 = f16;
                } else {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i2111111111111 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    } else {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i2111111111112 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    }
                    d0Var.r();
                    yVar = w0.y.f9587s;
                    d0Var.U(-548224868);
                    if (d0Var.f2429a instanceof w0.w) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.Q(125, 1, null, null);
                    d0Var.f2445q = true;
                    if (d0Var.L) {
                        d0Var.l(yVar);
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, str2, w0.z.f9595s);
                    c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                    c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                    c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                    c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                    c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                    c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                    c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                    c0.e0.G(d0Var, list2, w0.h0.f9514s);
                    eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                    d0Var.q(true);
                    d0Var.q(false);
                    f23 = f19;
                    f24 = f22;
                    f25 = f20;
                    f26 = f21;
                    f27 = f17;
                    list3 = list2;
                    f28 = f18;
                    f29 = f16;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
            }
            i25 = 805306368;
            i11 |= i25;
            if (i24 != 256) {
                d0Var.R();
                if ((i9 & 1) != 0) {
                    if (i26 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i27 != 0) {
                        f18 = 0.0f;
                    } else {
                        f18 = f9;
                    }
                    if (i12 != 0) {
                        f19 = 0.0f;
                    } else {
                        f19 = f10;
                    }
                    if (i14 != 0) {
                        f16 = 0.0f;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    }
                    if (i18 == 0) {
                    }
                    if (i20 != 0) {
                        f21 = 0.0f;
                    } else {
                        f21 = f14;
                    }
                    if (i22 == 0) {
                    }
                    if (i24 != 0) {
                        int i2111111111113 = w0.b1.f9434a;
                        list2 = z6.q.f11103s;
                        i11 &= -234881025;
                    } else {
                        list2 = list;
                    }
                } else {
                    if (i26 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i27 != 0) {
                        f18 = 0.0f;
                    } else {
                        f18 = f9;
                    }
                    if (i12 != 0) {
                        f19 = 0.0f;
                    } else {
                        f19 = f10;
                    }
                    if (i14 != 0) {
                        f16 = 0.0f;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    }
                    if (i18 == 0) {
                    }
                    if (i20 != 0) {
                        f21 = 0.0f;
                    } else {
                        f21 = f14;
                    }
                    if (i22 == 0) {
                    }
                    if (i24 != 0) {
                        int i2111111111114 = w0.b1.f9434a;
                        list2 = z6.q.f11103s;
                        i11 &= -234881025;
                    } else {
                        list2 = list;
                    }
                }
                d0Var.r();
                yVar = w0.y.f9587s;
                d0Var.U(-548224868);
                if (d0Var.f2429a instanceof w0.w) {
                    c0.e0.w();
                    throw null;
                }
                d0Var.Q(125, 1, null, null);
                d0Var.f2445q = true;
                if (d0Var.L) {
                    d0Var.l(yVar);
                } else {
                    d0Var.g0();
                }
                c0.e0.G(d0Var, str2, w0.z.f9595s);
                c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                c0.e0.G(d0Var, list2, w0.h0.f9514s);
                eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                d0Var.q(true);
                d0Var.q(false);
                f23 = f19;
                f24 = f22;
                f25 = f20;
                f26 = f21;
                f27 = f17;
                list3 = list2;
                f28 = f18;
                f29 = f16;
            } else {
                d0Var.R();
                if ((i9 & 1) != 0) {
                    if (i26 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i27 != 0) {
                        f18 = 0.0f;
                    } else {
                        f18 = f9;
                    }
                    if (i12 != 0) {
                        f19 = 0.0f;
                    } else {
                        f19 = f10;
                    }
                    if (i14 != 0) {
                        f16 = 0.0f;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    }
                    if (i18 == 0) {
                    }
                    if (i20 != 0) {
                        f21 = 0.0f;
                    } else {
                        f21 = f14;
                    }
                    if (i22 == 0) {
                    }
                    if (i24 != 0) {
                        int i2111111111115 = w0.b1.f9434a;
                        list2 = z6.q.f11103s;
                        i11 &= -234881025;
                    } else {
                        list2 = list;
                    }
                } else {
                    if (i26 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i27 != 0) {
                        f18 = 0.0f;
                    } else {
                        f18 = f9;
                    }
                    if (i12 != 0) {
                        f19 = 0.0f;
                    } else {
                        f19 = f10;
                    }
                    if (i14 != 0) {
                        f16 = 0.0f;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    }
                    if (i18 == 0) {
                    }
                    if (i20 != 0) {
                        f21 = 0.0f;
                    } else {
                        f21 = f14;
                    }
                    if (i22 == 0) {
                    }
                    if (i24 != 0) {
                        int i2111111111116 = w0.b1.f9434a;
                        list2 = z6.q.f11103s;
                        i11 &= -234881025;
                    } else {
                        list2 = list;
                    }
                }
                d0Var.r();
                yVar = w0.y.f9587s;
                d0Var.U(-548224868);
                if (d0Var.f2429a instanceof w0.w) {
                    c0.e0.w();
                    throw null;
                }
                d0Var.Q(125, 1, null, null);
                d0Var.f2445q = true;
                if (d0Var.L) {
                    d0Var.l(yVar);
                } else {
                    d0Var.g0();
                }
                c0.e0.G(d0Var, str2, w0.z.f9595s);
                c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                c0.e0.G(d0Var, list2, w0.h0.f9514s);
                eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                d0Var.q(true);
                d0Var.q(false);
                f23 = f19;
                f24 = f22;
                f25 = f20;
                f26 = f21;
                f27 = f17;
                list3 = list2;
                f28 = f18;
                f29 = f16;
            }
            u1VarS = d0Var.s();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
        }
        i11 |= 3072;
        f16 = f11;
        i16 = i10 & 16;
        if (i16 != 0) {
            if ((57344 & i9) == 0) {
                f17 = f12;
                if (d0Var.b(f17)) {
                    i17 = 16384;
                } else {
                    i17 = 8192;
                }
                i11 |= i17;
            }
            i18 = i10 & 32;
            if (i18 != 0) {
                i11 |= 196608;
            } else if ((i9 & 458752) == 0) {
                if (d0Var.b(f13)) {
                    i19 = 131072;
                } else {
                    i19 = 65536;
                }
                i11 |= i19;
            }
            i20 = i10 & 64;
            if (i20 != 0) {
                i11 |= 1572864;
            } else if ((i9 & 3670016) == 0) {
                if (d0Var.b(f14)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i11 |= i21;
            }
            i22 = i10 & 128;
            if (i22 != 0) {
                i11 |= 12582912;
            } else if ((i9 & 29360128) == 0) {
                if (d0Var.b(f15)) {
                    i23 = 8388608;
                } else {
                    i23 = 4194304;
                }
                i11 |= i23;
            }
            i24 = i10 & 256;
            if (i24 != 0) {
                i11 |= 33554432;
            }
            if ((i10 & 512) != 0) {
                if ((1879048192 & i9) == 0) {
                    if (d0Var.g(eVar)) {
                        i25 = 536870912;
                    } else {
                        i25 = 268435456;
                    }
                }
                if (i24 != 256) {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i2111111111117 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    } else {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i2111111111118 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    }
                    d0Var.r();
                    yVar = w0.y.f9587s;
                    d0Var.U(-548224868);
                    if (d0Var.f2429a instanceof w0.w) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.Q(125, 1, null, null);
                    d0Var.f2445q = true;
                    if (d0Var.L) {
                        d0Var.l(yVar);
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, str2, w0.z.f9595s);
                    c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                    c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                    c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                    c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                    c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                    c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                    c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                    c0.e0.G(d0Var, list2, w0.h0.f9514s);
                    eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                    d0Var.q(true);
                    d0Var.q(false);
                    f23 = f19;
                    f24 = f22;
                    f25 = f20;
                    f26 = f21;
                    f27 = f17;
                    list3 = list2;
                    f28 = f18;
                    f29 = f16;
                } else {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i2111111111119 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    } else {
                        if (i26 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i27 != 0) {
                            f18 = 0.0f;
                        } else {
                            f18 = f9;
                        }
                        if (i12 != 0) {
                            f19 = 0.0f;
                        } else {
                            f19 = f10;
                        }
                        if (i14 != 0) {
                            f16 = 0.0f;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        }
                        if (i18 == 0) {
                        }
                        if (i20 != 0) {
                            f21 = 0.0f;
                        } else {
                            f21 = f14;
                        }
                        if (i22 == 0) {
                        }
                        if (i24 != 0) {
                            int i21111111111110 = w0.b1.f9434a;
                            list2 = z6.q.f11103s;
                            i11 &= -234881025;
                        } else {
                            list2 = list;
                        }
                    }
                    d0Var.r();
                    yVar = w0.y.f9587s;
                    d0Var.U(-548224868);
                    if (d0Var.f2429a instanceof w0.w) {
                        c0.e0.w();
                        throw null;
                    }
                    d0Var.Q(125, 1, null, null);
                    d0Var.f2445q = true;
                    if (d0Var.L) {
                        d0Var.l(yVar);
                    } else {
                        d0Var.g0();
                    }
                    c0.e0.G(d0Var, str2, w0.z.f9595s);
                    c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                    c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                    c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                    c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                    c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                    c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                    c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                    c0.e0.G(d0Var, list2, w0.h0.f9514s);
                    eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                    d0Var.q(true);
                    d0Var.q(false);
                    f23 = f19;
                    f24 = f22;
                    f25 = f20;
                    f26 = f21;
                    f27 = f17;
                    list3 = list2;
                    f28 = f18;
                    f29 = f16;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
            }
            i25 = 805306368;
            i11 |= i25;
            if (i24 != 256) {
                d0Var.R();
                if ((i9 & 1) != 0) {
                    if (i26 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i27 != 0) {
                        f18 = 0.0f;
                    } else {
                        f18 = f9;
                    }
                    if (i12 != 0) {
                        f19 = 0.0f;
                    } else {
                        f19 = f10;
                    }
                    if (i14 != 0) {
                        f16 = 0.0f;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    }
                    if (i18 == 0) {
                    }
                    if (i20 != 0) {
                        f21 = 0.0f;
                    } else {
                        f21 = f14;
                    }
                    if (i22 == 0) {
                    }
                    if (i24 != 0) {
                        int i21111111111111 = w0.b1.f9434a;
                        list2 = z6.q.f11103s;
                        i11 &= -234881025;
                    } else {
                        list2 = list;
                    }
                } else {
                    if (i26 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i27 != 0) {
                        f18 = 0.0f;
                    } else {
                        f18 = f9;
                    }
                    if (i12 != 0) {
                        f19 = 0.0f;
                    } else {
                        f19 = f10;
                    }
                    if (i14 != 0) {
                        f16 = 0.0f;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    }
                    if (i18 == 0) {
                    }
                    if (i20 != 0) {
                        f21 = 0.0f;
                    } else {
                        f21 = f14;
                    }
                    if (i22 == 0) {
                    }
                    if (i24 != 0) {
                        int i21111111111112 = w0.b1.f9434a;
                        list2 = z6.q.f11103s;
                        i11 &= -234881025;
                    } else {
                        list2 = list;
                    }
                }
                d0Var.r();
                yVar = w0.y.f9587s;
                d0Var.U(-548224868);
                if (d0Var.f2429a instanceof w0.w) {
                    c0.e0.w();
                    throw null;
                }
                d0Var.Q(125, 1, null, null);
                d0Var.f2445q = true;
                if (d0Var.L) {
                    d0Var.l(yVar);
                } else {
                    d0Var.g0();
                }
                c0.e0.G(d0Var, str2, w0.z.f9595s);
                c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                c0.e0.G(d0Var, list2, w0.h0.f9514s);
                eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                d0Var.q(true);
                d0Var.q(false);
                f23 = f19;
                f24 = f22;
                f25 = f20;
                f26 = f21;
                f27 = f17;
                list3 = list2;
                f28 = f18;
                f29 = f16;
            } else {
                d0Var.R();
                if ((i9 & 1) != 0) {
                    if (i26 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i27 != 0) {
                        f18 = 0.0f;
                    } else {
                        f18 = f9;
                    }
                    if (i12 != 0) {
                        f19 = 0.0f;
                    } else {
                        f19 = f10;
                    }
                    if (i14 != 0) {
                        f16 = 0.0f;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    }
                    if (i18 == 0) {
                    }
                    if (i20 != 0) {
                        f21 = 0.0f;
                    } else {
                        f21 = f14;
                    }
                    if (i22 == 0) {
                    }
                    if (i24 != 0) {
                        int i21111111111113 = w0.b1.f9434a;
                        list2 = z6.q.f11103s;
                        i11 &= -234881025;
                    } else {
                        list2 = list;
                    }
                } else {
                    if (i26 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i27 != 0) {
                        f18 = 0.0f;
                    } else {
                        f18 = f9;
                    }
                    if (i12 != 0) {
                        f19 = 0.0f;
                    } else {
                        f19 = f10;
                    }
                    if (i14 != 0) {
                        f16 = 0.0f;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    }
                    if (i18 == 0) {
                    }
                    if (i20 != 0) {
                        f21 = 0.0f;
                    } else {
                        f21 = f14;
                    }
                    if (i22 == 0) {
                    }
                    if (i24 != 0) {
                        int i21111111111114 = w0.b1.f9434a;
                        list2 = z6.q.f11103s;
                        i11 &= -234881025;
                    } else {
                        list2 = list;
                    }
                }
                d0Var.r();
                yVar = w0.y.f9587s;
                d0Var.U(-548224868);
                if (d0Var.f2429a instanceof w0.w) {
                    c0.e0.w();
                    throw null;
                }
                d0Var.Q(125, 1, null, null);
                d0Var.f2445q = true;
                if (d0Var.L) {
                    d0Var.l(yVar);
                } else {
                    d0Var.g0();
                }
                c0.e0.G(d0Var, str2, w0.z.f9595s);
                c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                c0.e0.G(d0Var, list2, w0.h0.f9514s);
                eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                d0Var.q(true);
                d0Var.q(false);
                f23 = f19;
                f24 = f22;
                f25 = f20;
                f26 = f21;
                f27 = f17;
                list3 = list2;
                f28 = f18;
                f29 = f16;
            }
            u1VarS = d0Var.s();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
        }
        i11 |= 24576;
        f17 = f12;
        i18 = i10 & 32;
        if (i18 != 0) {
            i11 |= 196608;
        } else if ((i9 & 458752) == 0) {
            if (d0Var.b(f13)) {
                i19 = 131072;
            } else {
                i19 = 65536;
            }
            i11 |= i19;
        }
        i20 = i10 & 64;
        if (i20 != 0) {
            i11 |= 1572864;
        } else if ((i9 & 3670016) == 0) {
            if (d0Var.b(f14)) {
                i21 = 1048576;
            } else {
                i21 = 524288;
            }
            i11 |= i21;
        }
        i22 = i10 & 128;
        if (i22 != 0) {
            i11 |= 12582912;
        } else if ((i9 & 29360128) == 0) {
            if (d0Var.b(f15)) {
                i23 = 8388608;
            } else {
                i23 = 4194304;
            }
            i11 |= i23;
        }
        i24 = i10 & 256;
        if (i24 != 0) {
            i11 |= 33554432;
        }
        if ((i10 & 512) != 0) {
            if ((1879048192 & i9) == 0) {
                if (d0Var.g(eVar)) {
                    i25 = 536870912;
                } else {
                    i25 = 268435456;
                }
            }
            if (i24 != 256) {
                d0Var.R();
                if ((i9 & 1) != 0) {
                    if (i26 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i27 != 0) {
                        f18 = 0.0f;
                    } else {
                        f18 = f9;
                    }
                    if (i12 != 0) {
                        f19 = 0.0f;
                    } else {
                        f19 = f10;
                    }
                    if (i14 != 0) {
                        f16 = 0.0f;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    }
                    if (i18 == 0) {
                    }
                    if (i20 != 0) {
                        f21 = 0.0f;
                    } else {
                        f21 = f14;
                    }
                    if (i22 == 0) {
                    }
                    if (i24 != 0) {
                        int i21111111111115 = w0.b1.f9434a;
                        list2 = z6.q.f11103s;
                        i11 &= -234881025;
                    } else {
                        list2 = list;
                    }
                } else {
                    if (i26 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i27 != 0) {
                        f18 = 0.0f;
                    } else {
                        f18 = f9;
                    }
                    if (i12 != 0) {
                        f19 = 0.0f;
                    } else {
                        f19 = f10;
                    }
                    if (i14 != 0) {
                        f16 = 0.0f;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    }
                    if (i18 == 0) {
                    }
                    if (i20 != 0) {
                        f21 = 0.0f;
                    } else {
                        f21 = f14;
                    }
                    if (i22 == 0) {
                    }
                    if (i24 != 0) {
                        int i21111111111116 = w0.b1.f9434a;
                        list2 = z6.q.f11103s;
                        i11 &= -234881025;
                    } else {
                        list2 = list;
                    }
                }
                d0Var.r();
                yVar = w0.y.f9587s;
                d0Var.U(-548224868);
                if (d0Var.f2429a instanceof w0.w) {
                    c0.e0.w();
                    throw null;
                }
                d0Var.Q(125, 1, null, null);
                d0Var.f2445q = true;
                if (d0Var.L) {
                    d0Var.l(yVar);
                } else {
                    d0Var.g0();
                }
                c0.e0.G(d0Var, str2, w0.z.f9595s);
                c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                c0.e0.G(d0Var, list2, w0.h0.f9514s);
                eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                d0Var.q(true);
                d0Var.q(false);
                f23 = f19;
                f24 = f22;
                f25 = f20;
                f26 = f21;
                f27 = f17;
                list3 = list2;
                f28 = f18;
                f29 = f16;
            } else {
                d0Var.R();
                if ((i9 & 1) != 0) {
                    if (i26 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i27 != 0) {
                        f18 = 0.0f;
                    } else {
                        f18 = f9;
                    }
                    if (i12 != 0) {
                        f19 = 0.0f;
                    } else {
                        f19 = f10;
                    }
                    if (i14 != 0) {
                        f16 = 0.0f;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    }
                    if (i18 == 0) {
                    }
                    if (i20 != 0) {
                        f21 = 0.0f;
                    } else {
                        f21 = f14;
                    }
                    if (i22 == 0) {
                    }
                    if (i24 != 0) {
                        int i21111111111117 = w0.b1.f9434a;
                        list2 = z6.q.f11103s;
                        i11 &= -234881025;
                    } else {
                        list2 = list;
                    }
                } else {
                    if (i26 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i27 != 0) {
                        f18 = 0.0f;
                    } else {
                        f18 = f9;
                    }
                    if (i12 != 0) {
                        f19 = 0.0f;
                    } else {
                        f19 = f10;
                    }
                    if (i14 != 0) {
                        f16 = 0.0f;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    }
                    if (i18 == 0) {
                    }
                    if (i20 != 0) {
                        f21 = 0.0f;
                    } else {
                        f21 = f14;
                    }
                    if (i22 == 0) {
                    }
                    if (i24 != 0) {
                        int i21111111111118 = w0.b1.f9434a;
                        list2 = z6.q.f11103s;
                        i11 &= -234881025;
                    } else {
                        list2 = list;
                    }
                }
                d0Var.r();
                yVar = w0.y.f9587s;
                d0Var.U(-548224868);
                if (d0Var.f2429a instanceof w0.w) {
                    c0.e0.w();
                    throw null;
                }
                d0Var.Q(125, 1, null, null);
                d0Var.f2445q = true;
                if (d0Var.L) {
                    d0Var.l(yVar);
                } else {
                    d0Var.g0();
                }
                c0.e0.G(d0Var, str2, w0.z.f9595s);
                c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
                c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
                c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
                c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
                c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
                c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
                c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
                c0.e0.G(d0Var, list2, w0.h0.f9514s);
                eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
                d0Var.q(true);
                d0Var.q(false);
                f23 = f19;
                f24 = f22;
                f25 = f20;
                f26 = f21;
                f27 = f17;
                list3 = list2;
                f28 = f18;
                f29 = f16;
            }
            u1VarS = d0Var.s();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
        }
        i25 = 805306368;
        i11 |= i25;
        if (i24 != 256) {
            d0Var.R();
            if ((i9 & 1) != 0) {
                if (i26 != 0) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (i27 != 0) {
                    f18 = 0.0f;
                } else {
                    f18 = f9;
                }
                if (i12 != 0) {
                    f19 = 0.0f;
                } else {
                    f19 = f10;
                }
                if (i14 != 0) {
                    f16 = 0.0f;
                }
                if (i16 != 0) {
                    f17 = 1.0f;
                }
                if (i18 == 0) {
                }
                if (i20 != 0) {
                    f21 = 0.0f;
                } else {
                    f21 = f14;
                }
                if (i22 == 0) {
                }
                if (i24 != 0) {
                    int i21111111111119 = w0.b1.f9434a;
                    list2 = z6.q.f11103s;
                    i11 &= -234881025;
                } else {
                    list2 = list;
                }
            } else {
                if (i26 != 0) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (i27 != 0) {
                    f18 = 0.0f;
                } else {
                    f18 = f9;
                }
                if (i12 != 0) {
                    f19 = 0.0f;
                } else {
                    f19 = f10;
                }
                if (i14 != 0) {
                    f16 = 0.0f;
                }
                if (i16 != 0) {
                    f17 = 1.0f;
                }
                if (i18 == 0) {
                }
                if (i20 != 0) {
                    f21 = 0.0f;
                } else {
                    f21 = f14;
                }
                if (i22 == 0) {
                }
                if (i24 != 0) {
                    int i211111111111110 = w0.b1.f9434a;
                    list2 = z6.q.f11103s;
                    i11 &= -234881025;
                } else {
                    list2 = list;
                }
            }
            d0Var.r();
            yVar = w0.y.f9587s;
            d0Var.U(-548224868);
            if (d0Var.f2429a instanceof w0.w) {
                c0.e0.w();
                throw null;
            }
            d0Var.Q(125, 1, null, null);
            d0Var.f2445q = true;
            if (d0Var.L) {
                d0Var.l(yVar);
            } else {
                d0Var.g0();
            }
            c0.e0.G(d0Var, str2, w0.z.f9595s);
            c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
            c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
            c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
            c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
            c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
            c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
            c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
            c0.e0.G(d0Var, list2, w0.h0.f9514s);
            eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
            d0Var.q(true);
            d0Var.q(false);
            f23 = f19;
            f24 = f22;
            f25 = f20;
            f26 = f21;
            f27 = f17;
            list3 = list2;
            f28 = f18;
            f29 = f16;
        } else {
            d0Var.R();
            if ((i9 & 1) != 0) {
                if (i26 != 0) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (i27 != 0) {
                    f18 = 0.0f;
                } else {
                    f18 = f9;
                }
                if (i12 != 0) {
                    f19 = 0.0f;
                } else {
                    f19 = f10;
                }
                if (i14 != 0) {
                    f16 = 0.0f;
                }
                if (i16 != 0) {
                    f17 = 1.0f;
                }
                if (i18 == 0) {
                }
                if (i20 != 0) {
                    f21 = 0.0f;
                } else {
                    f21 = f14;
                }
                if (i22 == 0) {
                }
                if (i24 != 0) {
                    int i211111111111111 = w0.b1.f9434a;
                    list2 = z6.q.f11103s;
                    i11 &= -234881025;
                } else {
                    list2 = list;
                }
            } else {
                if (i26 != 0) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (i27 != 0) {
                    f18 = 0.0f;
                } else {
                    f18 = f9;
                }
                if (i12 != 0) {
                    f19 = 0.0f;
                } else {
                    f19 = f10;
                }
                if (i14 != 0) {
                    f16 = 0.0f;
                }
                if (i16 != 0) {
                    f17 = 1.0f;
                }
                if (i18 == 0) {
                }
                if (i20 != 0) {
                    f21 = 0.0f;
                } else {
                    f21 = f14;
                }
                if (i22 == 0) {
                }
                if (i24 != 0) {
                    int i211111111111112 = w0.b1.f9434a;
                    list2 = z6.q.f11103s;
                    i11 &= -234881025;
                } else {
                    list2 = list;
                }
            }
            d0Var.r();
            yVar = w0.y.f9587s;
            d0Var.U(-548224868);
            if (d0Var.f2429a instanceof w0.w) {
                c0.e0.w();
                throw null;
            }
            d0Var.Q(125, 1, null, null);
            d0Var.f2445q = true;
            if (d0Var.L) {
                d0Var.l(yVar);
            } else {
                d0Var.g0();
            }
            c0.e0.G(d0Var, str2, w0.z.f9595s);
            c0.e0.G(d0Var, Float.valueOf(f18), w0.a0.f9409s);
            c0.e0.G(d0Var, Float.valueOf(f19), w0.b0.f9433s);
            c0.e0.G(d0Var, Float.valueOf(f16), w0.c0.f9445s);
            c0.e0.G(d0Var, Float.valueOf(f17), w0.d0.f9457s);
            c0.e0.G(d0Var, Float.valueOf(f20), w0.e0.f9473s);
            c0.e0.G(d0Var, Float.valueOf(f21), w0.f0.f9484s);
            c0.e0.G(d0Var, Float.valueOf(f22), w0.g0.f9510s);
            c0.e0.G(d0Var, list2, w0.h0.f9514s);
            eVar.invoke(d0Var, Integer.valueOf((i11 >> 27) & 14));
            d0Var.q(true);
            d0Var.q(false);
            f23 = f19;
            f24 = f22;
            f25 = f20;
            f26 = f21;
            f27 = f17;
            list3 = list2;
            f28 = f18;
            f29 = f16;
        }
        u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new w0.i0(str2, f28, f23, f29, f27, f25, f26, f24, list3, eVar, i9, i10);
    }

    public static final long f(float f9, float f10) {
        long jFloatToIntBits = (((long) Float.floatToIntBits(f10)) & 4294967295L) | (Float.floatToIntBits(f9) << 32);
        int i9 = r0.c.f7786e;
        return jFloatToIntBits;
    }

    public static final void g(List list, int i9, String str, s0.n nVar, float f9, s0.n nVar2, float f10, float f11, int i10, int i11, float f12, float f13, float f14, float f15, c0.m mVar, int i12, int i13, int i14) {
        int i15;
        int i16;
        int i17;
        v4.d.m(list, "pathData");
        c0.d0 d0Var = (c0.d0) mVar;
        d0Var.V(-1478270750);
        if ((i14 & 2) != 0) {
            int i18 = w0.b1.f9434a;
            i15 = 0;
        } else {
            i15 = i9;
        }
        String str2 = (i14 & 4) != 0 ? "" : str;
        s0.n nVar3 = (i14 & 8) != 0 ? null : nVar;
        float f16 = (i14 & 16) != 0 ? 1.0f : f9;
        s0.n nVar4 = (i14 & 32) != 0 ? null : nVar2;
        float f17 = (i14 & 64) != 0 ? 1.0f : f10;
        float f18 = (i14 & 128) != 0 ? 0.0f : f11;
        if ((i14 & 256) != 0) {
            int i19 = w0.b1.f9434a;
            i16 = 0;
        } else {
            i16 = i10;
        }
        if ((i14 & 512) != 0) {
            int i20 = w0.b1.f9434a;
            i17 = 0;
        } else {
            i17 = i11;
        }
        float f19 = (i14 & 1024) != 0 ? 4.0f : f12;
        float f20 = (i14 & 2048) != 0 ? 0.0f : f13;
        float f21 = (i14 & 4096) != 0 ? 1.0f : f14;
        float f22 = (i14 & 8192) != 0 ? 0.0f : f15;
        w0.j0 j0Var = w0.j0.f9536s;
        d0Var.U(1886828752);
        if (!(d0Var.f2429a instanceof w0.w)) {
            c0.e0.w();
            throw null;
        }
        d0Var.Q(125, 1, null, null);
        d0Var.f2445q = true;
        if (d0Var.L) {
            d0Var.l(new r.e0(j0Var, 2));
        } else {
            d0Var.g0();
        }
        c0.e0.G(d0Var, str2, w0.p0.f9559s);
        c0.e0.G(d0Var, list, w0.q0.f9564s);
        c0.e0.G(d0Var, new s0.y(i15), w0.r0.f9566s);
        c0.e0.G(d0Var, nVar3, w0.s0.f9568s);
        c0.e0.G(d0Var, Float.valueOf(f16), w0.t0.f9570s);
        c0.e0.G(d0Var, nVar4, w0.u0.f9573s);
        c0.e0.G(d0Var, Float.valueOf(f17), w0.v0.f9575s);
        c0.e0.G(d0Var, Float.valueOf(f18), w0.w0.f9576s);
        c0.e0.G(d0Var, new s0.i0(i17), w0.x0.f9586s);
        c0.e0.G(d0Var, new s0.h0(i16), w0.k0.f9539s);
        c0.e0.G(d0Var, Float.valueOf(f19), w0.l0.f9542s);
        c0.e0.G(d0Var, Float.valueOf(f20), w0.m0.f9547s);
        c0.e0.G(d0Var, Float.valueOf(f21), w0.n0.f9554s);
        c0.e0.G(d0Var, Float.valueOf(f22), w0.o0.f9556s);
        d0Var.q(true);
        d0Var.q(false);
        c0.u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new w0.y0(list, i15, str2, nVar3, f16, nVar4, f17, f18, i16, i17, f19, f20, f21, f22, i12, i13, i14);
    }

    public static final void h(t.m mVar, c0.j1 j1Var, Map map, c0.m mVar2, int i9) {
        v4.d.m(mVar, "interactionSource");
        v4.d.m(j1Var, "pressedInteraction");
        v4.d.m(map, "currentKeyPressInteractions");
        c0.d0 d0Var = (c0.d0) mVar2;
        d0Var.V(1297229208);
        c0.e0.b(mVar, new p.v(j1Var, map, mVar, 1), d0Var);
        c0.u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new r.u(mVar, j1Var, map, i9, 0);
    }

    public static final long i(float f9, float f10) {
        long jFloatToIntBits = (((long) Float.floatToIntBits(f10)) & 4294967295L) | (Float.floatToIntBits(f9) << 32);
        int i9 = r0.f.f7803d;
        return jFloatToIntBits;
    }

    public static final void j(d8.a aVar, d8.c cVar, String str) {
        d8.f.f4043j.getClass();
        Logger logger = d8.f.f4042i;
        StringBuilder sb = new StringBuilder();
        sb.append(cVar.f4038f);
        sb.append(' ');
        String str2 = String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        v4.d.l(str2, "java.lang.String.format(format, *args)");
        sb.append(str2);
        sb.append(": ");
        sb.append(aVar.f4029c);
        logger.fine(sb.toString());
    }

    public static final int k(long j5) {
        int i9;
        if ((4294967295L & j5) == 0) {
            i9 = 32;
            j5 >>= 32;
        } else {
            i9 = 0;
        }
        if ((65535 & j5) == 0) {
            i9 += 16;
            j5 >>= 16;
        }
        if ((255 & j5) == 0) {
            i9 += 8;
            j5 >>= 8;
        }
        if ((15 & j5) == 0) {
            i9 += 4;
            j5 >>= 4;
        }
        if ((1 & j5) != 0) {
            return i9;
        }
        if ((2 & j5) != 0) {
            return i9 + 1;
        }
        if ((4 & j5) != 0) {
            return i9 + 2;
        }
        if ((j5 & 8) != 0) {
            return i9 + 3;
        }
        return -1;
    }

    public static final boolean l(int i9, int i10, int i11, byte[] bArr, byte[] bArr2) {
        v4.d.m(bArr, "a");
        v4.d.m(bArr2, "b");
        for (int i12 = 0; i12 < i11; i12++) {
            if (bArr[i12 + i9] != bArr2[i12 + i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0072  */
    /* JADX WARN: Code duplicated, block: B:31:0x007d A[LOOP:0: B:27:0x0070->B:31:0x007d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x005a A[EDGE_INSN: B:35:0x005a->B:23:0x005a BREAK  A[LOOP:0: B:27:0x0070->B:31:0x007d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0064 -> B:26:0x0067). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static final java.lang.Object m(b1.c0 r7, c7.e r8) {
        /*
            boolean r0 = r8 instanceof s.n0
            if (r0 == 0) goto L13
            r0 = r8
            s.n0 r0 = (s.n0) r0
            int r1 = r0.f8179u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f8179u = r1
            goto L18
        L13:
            s.n0 r0 = new s.n0
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f8178t
            d7.a r1 = d7.a.f4017s
            int r2 = r0.f8179u
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            b1.c0 r7 = r0.f8177s
            w4.c6.w(r8)
            goto L67
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            w4.c6.w(r8)
            java.lang.String r8 = "<this>"
            v4.d.m(r7, r8)
            b1.d0 r8 = r7.f2159x
            b1.i r8 = r8.f2166v
            java.util.List r8 = r8.f2199a
            int r2 = r8.size()
            r5 = 0
        L45:
            if (r5 >= r2) goto L56
            java.lang.Object r6 = r8.get(r5)
            b1.q r6 = (b1.q) r6
            boolean r6 = r6.f2217d
            if (r6 == 0) goto L53
            r8 = 1
            goto L57
        L53:
            int r5 = r5 + 1
            goto L45
        L56:
            r8 = 0
        L57:
            r8 = r8 ^ r3
            if (r8 != 0) goto L80
        L5a:
            b1.j r8 = b1.j.f2203u
            r0.f8177s = r7
            r0.f8179u = r3
            java.lang.Object r8 = r7.a(r8, r0)
            if (r8 != r1) goto L67
            return r1
        L67:
            b1.i r8 = (b1.i) r8
            java.util.List r8 = r8.f2199a
            int r2 = r8.size()
            r5 = 0
        L70:
            if (r5 >= r2) goto L80
            java.lang.Object r6 = r8.get(r5)
            b1.q r6 = (b1.q) r6
            boolean r6 = r6.f2217d
            if (r6 == 0) goto L7d
            goto L5a
        L7d:
            int r5 = r5 + 1
            goto L70
        L80:
            y6.l r7 = y6.l.f10897a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: s7.z.m(b1.c0, c7.e):java.lang.Object");
    }

    public static final Object n(b1.w wVar, i7.e eVar, c7.e eVar2) {
        Object objI = ((b1.d0) wVar).i(new s.o0(eVar2.getContext(), eVar, null), eVar2);
        return objI == d7.a.f4017s ? objI : y6.l.f10897a;
    }

    public static final int o(int[] iArr, int i9) {
        int length = iArr.length - 1;
        int i10 = 0;
        while (i10 <= length) {
            int i11 = (i10 + length) >>> 1;
            int i12 = iArr[i11];
            if (i9 > i12) {
                i10 = i11 + 1;
            } else {
                if (i9 >= i12) {
                    return i11;
                }
                length = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static final p.v p(i7.c cVar, Object obj, c7.j jVar) {
        return new p.v(cVar, obj, jVar, 10);
    }

    public static final n0.o q(n0.o oVar, float f9, long j5, w.e eVar) {
        v4.d.m(oVar, "$this$border");
        return j7.h.m(oVar, androidx.compose.ui.platform.t.M, new r.m(f9, new s0.g0(j5), eVar));
    }

    public static final androidx.fragment.app.q r(i7.c cVar, Object obj, androidx.fragment.app.q qVar) {
        try {
            cVar.invoke(obj);
        } catch (Throwable th) {
            if (qVar == null || qVar.getCause() == th) {
                return new androidx.fragment.app.q("Exception in undelivered element handler for " + obj, th);
            }
            i8.d.b(qVar, th);
        }
        return qVar;
    }

    public static final void s(c7.j jVar, CancellationException cancellationException) {
        x0 x0Var = (x0) jVar.f(v.f8670t);
        if (x0Var != null) {
            x0Var.a(cancellationException);
        }
    }

    public static final int t(float f9) {
        return i8.d.X((float) Math.ceil(f9));
    }

    public static final void u(long j5, long j9, long j10) {
        if ((j9 | j10) < 0 || j9 > j5 || j5 - j9 < j10) {
            throw new ArrayIndexOutOfBoundsException("size=" + j5 + " offset=" + j9 + " byteCount=" + j10);
        }
    }

    public static n0.o v(n0.o oVar, t.m mVar, a0.e eVar, boolean z, i1.c cVar, i7.a aVar, int i9) {
        boolean z8 = (i9 & 4) != 0 ? true : z;
        if ((i9 & 16) != 0) {
            cVar = null;
        }
        v4.d.m(oVar, "$this$clickable");
        v4.d.m(mVar, "interactionSource");
        v4.d.m(aVar, "onClick");
        return j7.h.m(oVar, androidx.compose.ui.platform.t.M, new r.b0(eVar, mVar, cVar, null, aVar, z8));
    }

    public static n0.o w(n0.o oVar, i7.a aVar) {
        v4.d.m(oVar, "$this$clickable");
        v4.d.m(aVar, "onClick");
        return j7.h.m(oVar, androidx.compose.ui.platform.t.M, new r.v(true, null, null, aVar));
    }

    public static final Object x(long j5, c7.e eVar) {
        y6.l lVar = y6.l.f10897a;
        if (j5 <= 0) {
            return lVar;
        }
        h hVar = new h(1, v4.d.N(eVar));
        hVar.q();
        if (j5 < Long.MAX_VALUE) {
            A(hVar.f8625w).k(j5, hVar);
        }
        Object objP = hVar.p();
        return objP == d7.a.f4017s ? objP : lVar;
    }

    public static final void y(c7.j jVar) {
        x0 x0Var = (x0) jVar.f(v.f8670t);
        if (x0Var != null && !x0Var.b()) {
            throw ((g1) x0Var).E();
        }
    }

    public static final String z(long j5) {
        StringBuilder sb;
        long j9;
        long j10;
        long j11;
        if (j5 > -999500000) {
            if (j5 > -999500) {
                if (j5 <= 0) {
                    sb = new StringBuilder();
                    j11 = j5 - ((long) 500);
                } else if (j5 < 999500) {
                    sb = new StringBuilder();
                    j11 = j5 + ((long) 500);
                } else if (j5 < 999500000) {
                    sb = new StringBuilder();
                    j10 = j5 + ((long) 500000);
                } else {
                    sb = new StringBuilder();
                    j9 = j5 + ((long) 500000000);
                }
                sb.append(j11 / ((long) 1000));
                sb.append(" µs");
                String str = String.format("%6s", Arrays.copyOf(new Object[]{sb.toString()}, 1));
                v4.d.l(str, "java.lang.String.format(format, *args)");
                return str;
            }
            sb = new StringBuilder();
            j10 = j5 - ((long) 500000);
            sb.append(j10 / ((long) 1000000));
            sb.append(" ms");
            String str2 = String.format("%6s", Arrays.copyOf(new Object[]{sb.toString()}, 1));
            v4.d.l(str2, "java.lang.String.format(format, *args)");
            return str2;
        }
        sb = new StringBuilder();
        j9 = j5 - ((long) 500000000);
        sb.append(j9 / ((long) 1000000000));
        sb.append(" s ");
        String str3 = String.format("%6s", Arrays.copyOf(new Object[]{sb.toString()}, 1));
        v4.d.l(str3, "java.lang.String.format(format, *args)");
        return str3;
    }
}
