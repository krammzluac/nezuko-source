package h8;

import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class x implements Closeable {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Logger f4991w;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final w f4992s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final d f4993t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final m8.g f4994u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f4995v;

    static {
        Logger logger = Logger.getLogger(g.class.getName());
        v4.d.l(logger, "Logger.getLogger(Http2::class.java.name)");
        f4991w = logger;
    }

    public x(m8.g gVar, boolean z) {
        this.f4994u = gVar;
        this.f4995v = z;
        w wVar = new w(gVar);
        this.f4992s = wVar;
        this.f4993t = new d(wVar);
    }

    public final boolean a(boolean z, p pVar) throws IOException {
        b bVar;
        int iR;
        v4.d.m(pVar, "handler");
        int i9 = 0;
        try {
            this.f4994u.w(9L);
            int iQ = b8.c.q(this.f4994u);
            if (iQ > 16384) {
                throw new IOException(a2.a.k("FRAME_SIZE_ERROR: ", iQ));
            }
            int iF = this.f4994u.F() & 255;
            byte bF = this.f4994u.F();
            int i10 = bF & 255;
            int iR2 = this.f4994u.r();
            int i11 = iR2 & Integer.MAX_VALUE;
            Logger logger = f4991w;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(g.a(true, i11, iQ, iF, i10));
            }
            if (z && iF != 4) {
                StringBuilder sb = new StringBuilder("Expected a SETTINGS frame but was ");
                String[] strArr = g.f4928b;
                sb.append(iF < strArr.length ? strArr[iF] : b8.c.g("0x%02x", Integer.valueOf(iF)));
                throw new IOException(sb.toString());
            }
            switch (iF) {
                case 0:
                    e(pVar, iQ, i10, i11);
                    return true;
                case 1:
                    k(pVar, iQ, i10, i11);
                    return true;
                case 2:
                    if (iQ != 5) {
                        throw new IOException(a2.a.l("TYPE_PRIORITY length: ", iQ, " != 5"));
                    }
                    if (i11 == 0) {
                        throw new IOException("TYPE_PRIORITY streamId == 0");
                    }
                    m8.g gVar = this.f4994u;
                    gVar.r();
                    gVar.F();
                    return true;
                case 3:
                    if (iQ != 4) {
                        throw new IOException(a2.a.l("TYPE_RST_STREAM length: ", iQ, " != 4"));
                    }
                    if (i11 == 0) {
                        throw new IOException("TYPE_RST_STREAM streamId == 0");
                    }
                    int iR3 = this.f4994u.r();
                    b[] bVarArrValues = b.values();
                    int length = bVarArrValues.length;
                    while (true) {
                        if (i9 < length) {
                            b bVar2 = bVarArrValues[i9];
                            if (bVar2.f4882s == iR3) {
                                bVar = bVar2;
                            } else {
                                i9++;
                            }
                        } else {
                            bVar = null;
                        }
                    }
                    if (bVar == null) {
                        throw new IOException(a2.a.k("TYPE_RST_STREAM unexpected error code: ", iR3));
                    }
                    u uVar = pVar.f4955t;
                    uVar.getClass();
                    if (i11 == 0 || (iR2 & 1) != 0) {
                        a0 a0VarG = uVar.g(i11);
                        if (a0VarG == null) {
                            return true;
                        }
                        a0VarG.k(bVar);
                        return true;
                    }
                    uVar.B.c(new s(uVar.f4973v + '[' + i11 + "] onReset", uVar, i11, bVar, 0), 0L);
                    return true;
                case 4:
                    if (i11 != 0) {
                        throw new IOException("TYPE_SETTINGS streamId != 0");
                    }
                    if ((bF & 1) == 0) {
                        if (iQ % 6 != 0) {
                            throw new IOException(a2.a.k("TYPE_SETTINGS length % 6 != 0: ", iQ));
                        }
                        f0 f0Var = new f0();
                        o7.c cVarM0 = v4.d.m0(v4.d.v0(0, iQ), 6);
                        int i12 = cVarM0.f6869s;
                        int i13 = cVarM0.f6870t;
                        int i14 = cVarM0.f6871u;
                        if (i14 < 0 ? i12 >= i13 : i12 <= i13) {
                            while (true) {
                                m8.g gVar2 = this.f4994u;
                                short sM = gVar2.m();
                                byte[] bArr = b8.c.f2346a;
                                int i15 = sM & 65535;
                                iR = gVar2.r();
                                if (i15 != 2) {
                                    if (i15 == 3) {
                                        i15 = 4;
                                    } else if (i15 == 4) {
                                        if (iR < 0) {
                                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                        }
                                        i15 = 7;
                                    } else if (i15 == 5 && (iR < 16384 || iR > 16777215)) {
                                    }
                                } else if (iR != 0 && iR != 1) {
                                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                                }
                                f0Var.c(i15, iR);
                                if (i12 != i13) {
                                    i12 += i14;
                                }
                            }
                            throw new IOException(a2.a.k("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: ", iR));
                        }
                        u uVar2 = pVar.f4955t;
                        uVar2.A.c(new o(a2.a.q(new StringBuilder(), uVar2.f4973v, " applyAndAckSettings"), pVar, f0Var), 0L);
                    } else if (iQ != 0) {
                        throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
                    }
                    return true;
                case 5:
                    t(pVar, iQ, i10, i11);
                    return true;
                case 6:
                    q(pVar, iQ, i10, i11);
                    return true;
                case 7:
                    f(pVar, iQ, i11);
                    return true;
                case NezukoMenu.$stable /* 8 */:
                    if (iQ != 4) {
                        throw new IOException(a2.a.k("TYPE_WINDOW_UPDATE length !=4: ", iQ));
                    }
                    long jR = ((long) this.f4994u.r()) & 2147483647L;
                    if (jR == 0) {
                        throw new IOException("windowSizeIncrement was 0");
                    }
                    if (i11 != 0) {
                        a0 a0VarE = pVar.f4955t.e(i11);
                        if (a0VarE != null) {
                            synchronized (a0VarE) {
                                a0VarE.f4865d += jR;
                                if (jR > 0) {
                                    a0VarE.notifyAll();
                                }
                            }
                        }
                        break;
                    } else {
                        synchronized (pVar.f4955t) {
                            u uVar3 = pVar.f4955t;
                            uVar3.O += jR;
                            uVar3.notifyAll();
                        }
                    }
                    return true;
                default:
                    this.f4994u.l(iQ);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    public final void b(p pVar) throws IOException {
        v4.d.m(pVar, "handler");
        if (this.f4995v) {
            if (!a(true, pVar)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        m8.h hVar = g.f4927a;
        m8.h hVarI = this.f4994u.i(hVar.f6566u.length);
        Level level = Level.FINE;
        Logger logger = f4991w;
        if (logger.isLoggable(level)) {
            logger.fine(b8.c.g("<< CONNECTION " + hVarI.c(), new Object[0]));
        }
        if (!v4.d.c(hVar, hVarI)) {
            throw new IOException("Expected a connection header but was ".concat(hVarI.i()));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f4994u.close();
    }

    public final void e(p pVar, int i9, int i10, int i11) throws IOException {
        int i12;
        boolean z;
        boolean z8;
        long j5;
        if (i11 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z9 = (i10 & 1) != 0;
        if ((i10 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        if ((i10 & 8) != 0) {
            byte bF = this.f4994u.F();
            byte[] bArr = b8.c.f2346a;
            i12 = bF & 255;
        } else {
            i12 = 0;
        }
        int iB = s4.j.b(i9, i10, i12);
        m8.g gVar = this.f4994u;
        pVar.getClass();
        v4.d.m(gVar, "source");
        pVar.f4955t.getClass();
        if (i11 != 0 && (i11 & 1) == 0) {
            u uVar = pVar.f4955t;
            uVar.getClass();
            m8.e eVar = new m8.e();
            long j9 = iB;
            gVar.w(j9);
            gVar.C(eVar, j9);
            uVar.B.c(new q(uVar.f4973v + '[' + i11 + "] onData", uVar, i11, eVar, iB, z9), 0L);
        } else {
            a0 a0VarE = pVar.f4955t.e(i11);
            if (a0VarE == null) {
                pVar.f4955t.y(i11, b.f4877u);
                long j10 = iB;
                pVar.f4955t.q(j10);
                gVar.l(j10);
            } else {
                byte[] bArr2 = b8.c.f2346a;
                z zVar = a0VarE.f4868g;
                long j11 = iB;
                zVar.getClass();
                for (long j12 = 0; j11 > j12; j12 = 0) {
                    synchronized (zVar.f5005x) {
                        z = zVar.f5004w;
                        z8 = zVar.f5001t.f6562t + j11 > zVar.f5003v;
                    }
                    if (z8) {
                        gVar.l(j11);
                        zVar.f5005x.e(b.f4879w);
                        break;
                    }
                    if (z) {
                        gVar.l(j11);
                        break;
                    }
                    long jC = gVar.C(zVar.f5000s, j11);
                    if (jC == -1) {
                        throw new EOFException();
                    }
                    j11 -= jC;
                    synchronized (zVar.f5005x) {
                        try {
                            if (zVar.f5002u) {
                                m8.e eVar2 = zVar.f5000s;
                                j5 = eVar2.f6562t;
                                eVar2.l(j5);
                            } else {
                                m8.e eVar3 = zVar.f5001t;
                                boolean z10 = eVar3.f6562t == 0;
                                eVar3.G(zVar.f5000s);
                                if (z10) {
                                    a0 a0Var = zVar.f5005x;
                                    if (a0Var == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                                    }
                                    a0Var.notifyAll();
                                }
                                j5 = 0;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (j5 > 0) {
                        zVar.a(j5);
                    }
                }
                if (z9) {
                    a0VarE.j(b8.c.f2347b, true);
                }
            }
        }
        this.f4994u.l(i12);
    }

    public final void f(p pVar, int i9, int i10) throws IOException {
        b bVar;
        a0[] a0VarArr;
        if (i9 < 8) {
            throw new IOException(a2.a.k("TYPE_GOAWAY length < 8: ", i9));
        }
        if (i10 != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        int iR = this.f4994u.r();
        int iR2 = this.f4994u.r();
        int i11 = i9 - 8;
        b[] bVarArrValues = b.values();
        int length = bVarArrValues.length;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                bVar = null;
                break;
            }
            bVar = bVarArrValues[i12];
            if (bVar.f4882s == iR2) {
                break;
            } else {
                i12++;
            }
        }
        if (bVar == null) {
            throw new IOException(a2.a.k("TYPE_GOAWAY unexpected error code: ", iR2));
        }
        m8.h hVarI = m8.h.f6563v;
        if (i11 > 0) {
            hVarI = this.f4994u.i(i11);
        }
        pVar.getClass();
        v4.d.m(hVarI, "debugData");
        hVarI.b();
        synchronized (pVar.f4955t) {
            Object[] array = pVar.f4955t.f4972u.values().toArray(new a0[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            a0VarArr = (a0[]) array;
            pVar.f4955t.f4976y = true;
        }
        for (a0 a0Var : a0VarArr) {
            if (a0Var.f4874m > iR && a0Var.h()) {
                a0Var.k(b.f4880x);
                pVar.f4955t.g(a0Var.f4874m);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003f  */
    /* JADX WARN: Code duplicated, block: B:17:0x004a  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0055 A[SYNTHETIC] */
    public final List g(int i9, int i10, int i11, int i12) throws IOException {
        int length;
        c[] cVarArr;
        c cVar;
        w wVar = this.f4992s;
        wVar.f4988v = i9;
        wVar.f4985s = i9;
        wVar.f4989w = i10;
        wVar.f4986t = i11;
        wVar.f4987u = i12;
        while (true) {
            d dVar = this.f4993t;
            m8.o oVar = dVar.f4903b;
            boolean zA = oVar.A();
            ArrayList arrayList = dVar.f4902a;
            if (zA) {
                List listS0 = z6.o.S0(arrayList);
                arrayList.clear();
                return listS0;
            }
            byte bF = oVar.F();
            byte[] bArr = b8.c.f2346a;
            int i13 = bF & 255;
            if (i13 == 128) {
                throw new IOException("index == 0");
            }
            if ((bF & 128) == 128) {
                int iE = dVar.e(i13, 127);
                int i14 = iE - 1;
                if (i14 < 0) {
                    length = dVar.f4905d + 1 + (i14 - f.f4923a.length);
                    if (length >= 0) {
                        cVarArr = dVar.f4904c;
                        if (length < cVarArr.length) {
                            cVar = cVarArr[length];
                            v4.d.j(cVar);
                        }
                    }
                    throw new IOException(a2.a.k("Header index too large ", iE));
                }
                c[] cVarArr2 = f.f4923a;
                if (i14 > cVarArr2.length - 1) {
                    length = dVar.f4905d + 1 + (i14 - f.f4923a.length);
                    if (length >= 0) {
                        cVarArr = dVar.f4904c;
                        if (length < cVarArr.length) {
                            cVar = cVarArr[length];
                            v4.d.j(cVar);
                        }
                    }
                    throw new IOException(a2.a.k("Header index too large ", iE));
                }
                cVar = cVarArr2[i14];
                arrayList.add(cVar);
            } else if (i13 == 64) {
                c[] cVarArr3 = f.f4923a;
                m8.h hVarD = dVar.d();
                f.a(hVarD);
                dVar.c(new c(hVarD, dVar.d()));
            } else if ((bF & 64) == 64) {
                dVar.c(new c(dVar.b(dVar.e(i13, 63) - 1), dVar.d()));
            } else if ((bF & 32) == 32) {
                int iE2 = dVar.e(i13, 31);
                dVar.f4909h = iE2;
                if (iE2 < 0 || iE2 > dVar.f4908g) {
                    throw new IOException("Invalid dynamic table size update " + dVar.f4909h);
                }
                int i15 = dVar.f4907f;
                if (iE2 < i15) {
                    if (iE2 == 0) {
                        z6.k.H(dVar.f4904c);
                        dVar.f4905d = dVar.f4904c.length - 1;
                        dVar.f4906e = 0;
                        dVar.f4907f = 0;
                    } else {
                        dVar.a(i15 - iE2);
                    }
                }
            } else if (i13 == 16 || i13 == 0) {
                c[] cVarArr4 = f.f4923a;
                m8.h hVarD2 = dVar.d();
                f.a(hVarD2);
                arrayList.add(new c(hVarD2, dVar.d()));
            } else {
                arrayList.add(new c(dVar.b(dVar.e(i13, 15) - 1), dVar.d()));
            }
        }
    }

    public final void k(p pVar, int i9, int i10, int i11) throws IOException {
        int i12;
        if (i11 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z = false;
        boolean z8 = (i10 & 1) != 0;
        if ((i10 & 8) != 0) {
            byte bF = this.f4994u.F();
            byte[] bArr = b8.c.f2346a;
            i12 = bF & 255;
        } else {
            i12 = 0;
        }
        if ((i10 & 32) != 0) {
            m8.g gVar = this.f4994u;
            gVar.r();
            gVar.F();
            byte[] bArr2 = b8.c.f2346a;
            pVar.getClass();
            i9 -= 5;
        }
        List listG = g(s4.j.b(i9, i10, i12), i12, i10, i11);
        pVar.getClass();
        pVar.f4955t.getClass();
        if (i11 != 0 && (i11 & 1) == 0) {
            z = true;
        }
        if (z) {
            u uVar = pVar.f4955t;
            uVar.getClass();
            uVar.B.c(new r(uVar.f4973v + '[' + i11 + "] onHeaders", uVar, i11, listG, z8), 0L);
            return;
        }
        synchronized (pVar.f4955t) {
            a0 a0VarE = pVar.f4955t.e(i11);
            if (a0VarE != null) {
                a0VarE.j(b8.c.s(listG), z8);
                return;
            }
            u uVar2 = pVar.f4955t;
            if (!uVar2.f4976y && i11 > uVar2.f4974w && i11 % 2 != uVar2.f4975x % 2) {
                a0 a0Var = new a0(i11, pVar.f4955t, false, z8, b8.c.s(listG));
                u uVar3 = pVar.f4955t;
                uVar3.f4974w = i11;
                uVar3.f4972u.put(Integer.valueOf(i11), a0Var);
                pVar.f4955t.z.f().c(new m(pVar.f4955t.f4973v + '[' + i11 + "] onStream", a0Var, pVar), 0L);
            }
        }
    }

    public final void q(p pVar, int i9, int i10, int i11) throws IOException {
        if (i9 != 8) {
            throw new IOException(a2.a.k("TYPE_PING length != 8: ", i9));
        }
        if (i11 != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        }
        int iR = this.f4994u.r();
        int iR2 = this.f4994u.r();
        if ((i10 & 1) == 0) {
            pVar.f4955t.A.c(new n(a2.a.q(new StringBuilder(), pVar.f4955t.f4973v, " ping"), pVar, iR, iR2), 0L);
            return;
        }
        synchronized (pVar.f4955t) {
            try {
                if (iR == 1) {
                    pVar.f4955t.F++;
                } else if (iR == 2) {
                    pVar.f4955t.H++;
                } else if (iR == 3) {
                    u uVar = pVar.f4955t;
                    uVar.getClass();
                    uVar.notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void t(p pVar, int i9, int i10, int i11) throws IOException {
        int i12;
        if (i11 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        if ((i10 & 8) != 0) {
            byte bF = this.f4994u.F();
            byte[] bArr = b8.c.f2346a;
            i12 = bF & 255;
        } else {
            i12 = 0;
        }
        int iR = this.f4994u.r() & Integer.MAX_VALUE;
        List listG = g(s4.j.b(i9 - 4, i10, i12), i12, i10, i11);
        pVar.getClass();
        u uVar = pVar.f4955t;
        uVar.getClass();
        synchronized (uVar) {
            if (uVar.S.contains(Integer.valueOf(iR))) {
                uVar.y(iR, b.f4877u);
                return;
            }
            uVar.S.add(Integer.valueOf(iR));
            uVar.B.c(new s(uVar.f4973v + '[' + iR + "] onRequest", uVar, iR, listG, 2), 0L);
        }
    }
}
