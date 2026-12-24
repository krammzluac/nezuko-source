package e8;

import a8.b0;
import a8.r;
import androidx.recyclerview.widget.p0;
import h8.g0;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p0 f4237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o f4238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b0 f4242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m f4243g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a8.a f4244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i f4245i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a8.m f4246j;

    public e(m mVar, a8.a aVar, i iVar, a8.m mVar2) {
        v4.d.m(mVar, "connectionPool");
        v4.d.m(mVar2, "eventListener");
        this.f4243g = mVar;
        this.f4244h = aVar;
        this.f4245i = iVar;
        this.f4246j = mVar2;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x01c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x006a  */
    /* JADX WARN: Code duplicated, block: B:33:0x007e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0082  */
    /* JADX WARN: Code duplicated, block: B:37:0x0087  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:61:0x0140  */
    /* JADX WARN: Code duplicated, block: B:62:0x0160  */
    /* JADX WARN: Code duplicated, block: B:98:0x0161 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final k a(int i9, int i10, int i11, boolean z, boolean z8) throws IOException {
        b0 b0Var;
        p0 p0Var;
        o oVar;
        p0 p0VarB;
        List list;
        i iVar;
        k kVar;
        p0 p0Var2;
        o oVar2;
        Socket socketI;
        while (!this.f4245i.E) {
            k kVar2 = this.f4245i.f4259y;
            if (kVar2 != null) {
                synchronized (kVar2) {
                    try {
                        socketI = (kVar2.f4268i || !b(kVar2.f4276q.f381a.f369a)) ? this.f4245i.i() : null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (this.f4245i.f4259y == null) {
                    if (socketI != null) {
                        b8.c.c(socketI);
                    }
                    a8.m mVar = this.f4246j;
                    i iVar2 = this.f4245i;
                    mVar.getClass();
                    v4.d.m(iVar2, "call");
                    this.f4239c = 0;
                    this.f4240d = 0;
                    this.f4241e = 0;
                    if (this.f4243g.a(this.f4244h, this.f4245i, null, false)) {
                        kVar2 = this.f4245i.f4259y;
                        v4.d.j(kVar2);
                        a8.m mVar2 = this.f4246j;
                        iVar = this.f4245i;
                        mVar2.getClass();
                    } else {
                        b0Var = this.f4242f;
                        try {
                            if (b0Var != null) {
                                this.f4242f = null;
                            } else {
                                p0Var = this.f4237a;
                                if (p0Var == null && p0Var.h()) {
                                    p0 p0Var3 = this.f4237a;
                                    v4.d.j(p0Var3);
                                    if (!p0Var3.h()) {
                                        throw new NoSuchElementException();
                                    }
                                    List list2 = (List) p0Var3.f1840t;
                                    int i12 = p0Var3.f1839s;
                                    p0Var3.f1839s = i12 + 1;
                                    b0Var = (b0) list2.get(i12);
                                } else {
                                    oVar = this.f4238b;
                                    if (oVar == null) {
                                        a8.a aVar = this.f4244h;
                                        i iVar3 = this.f4245i;
                                        oVar = new o(aVar, iVar3.H.Q, iVar3, this.f4246j);
                                        this.f4238b = oVar;
                                    }
                                    p0VarB = oVar.b();
                                    this.f4237a = p0VarB;
                                    list = (List) p0VarB.f1840t;
                                    if (!this.f4245i.E) {
                                        throw new IOException("Canceled");
                                    }
                                    if (this.f4243g.a(this.f4244h, this.f4245i, list, false)) {
                                        kVar2 = this.f4245i.f4259y;
                                        v4.d.j(kVar2);
                                        a8.m mVar3 = this.f4246j;
                                        iVar = this.f4245i;
                                        mVar3.getClass();
                                    } else {
                                        if (p0VarB.h()) {
                                            throw new NoSuchElementException();
                                        }
                                        List list3 = (List) p0VarB.f1840t;
                                        int i13 = p0VarB.f1839s;
                                        p0VarB.f1839s = i13 + 1;
                                        b0Var = (b0) list3.get(i13);
                                    }
                                }
                                kVar = new k(this.f4243g, b0Var);
                                this.f4245i.G = kVar;
                                kVar.c(i9, i10, i11, z, this.f4245i, this.f4246j);
                                this.f4245i.G = null;
                                this.f4245i.H.Q.a(kVar.f4276q);
                                if (this.f4243g.a(this.f4244h, this.f4245i, list, true)) {
                                    k kVar3 = this.f4245i.f4259y;
                                    v4.d.j(kVar3);
                                    this.f4242f = b0Var;
                                    Socket socket = kVar.f4262c;
                                    v4.d.j(socket);
                                    b8.c.c(socket);
                                    a8.m mVar4 = this.f4246j;
                                    i iVar4 = this.f4245i;
                                    mVar4.getClass();
                                    v4.d.m(iVar4, "call");
                                    kVar2 = kVar3;
                                } else {
                                    synchronized (kVar) {
                                        m mVar5 = this.f4243g;
                                        mVar5.getClass();
                                        byte[] bArr = b8.c.f2346a;
                                        mVar5.f4281d.add(kVar);
                                        mVar5.f4279b.c(mVar5.f4280c, 0L);
                                        this.f4245i.b(kVar);
                                    }
                                    a8.m mVar6 = this.f4246j;
                                    i iVar5 = this.f4245i;
                                    mVar6.getClass();
                                    v4.d.m(iVar5, "call");
                                    kVar2 = kVar;
                                }
                            }
                            kVar.c(i9, i10, i11, z, this.f4245i, this.f4246j);
                            this.f4245i.G = null;
                            this.f4245i.H.Q.a(kVar.f4276q);
                            if (this.f4243g.a(this.f4244h, this.f4245i, list, true)) {
                                k kVar4 = this.f4245i.f4259y;
                                v4.d.j(kVar4);
                                this.f4242f = b0Var;
                                Socket socket2 = kVar.f4262c;
                                v4.d.j(socket2);
                                b8.c.c(socket2);
                                a8.m mVar7 = this.f4246j;
                                i iVar6 = this.f4245i;
                                mVar7.getClass();
                                v4.d.m(iVar6, "call");
                                kVar2 = kVar4;
                            } else {
                                synchronized (kVar) {
                                    m mVar8 = this.f4243g;
                                    mVar8.getClass();
                                    byte[] bArr2 = b8.c.f2346a;
                                    mVar8.f4281d.add(kVar);
                                    mVar8.f4279b.c(mVar8.f4280c, 0L);
                                    this.f4245i.b(kVar);
                                    a8.m mVar9 = this.f4246j;
                                    i iVar7 = this.f4245i;
                                    mVar9.getClass();
                                    v4.d.m(iVar7, "call");
                                    kVar2 = kVar;
                                }
                            }
                        } catch (Throwable th2) {
                            this.f4245i.G = null;
                            throw th2;
                        }
                        list = null;
                        kVar = new k(this.f4243g, b0Var);
                        this.f4245i.G = kVar;
                    }
                    v4.d.m(iVar, "call");
                } else if (socketI != null) {
                    throw new IllegalStateException("Check failed.".toString());
                }
            } else {
                this.f4239c = 0;
                this.f4240d = 0;
                this.f4241e = 0;
                if (this.f4243g.a(this.f4244h, this.f4245i, null, false)) {
                    kVar2 = this.f4245i.f4259y;
                    v4.d.j(kVar2);
                    a8.m mVar10 = this.f4246j;
                    iVar = this.f4245i;
                    mVar10.getClass();
                } else {
                    b0Var = this.f4242f;
                    if (b0Var != null) {
                        this.f4242f = null;
                    } else {
                        p0Var = this.f4237a;
                        if (p0Var == null) {
                        }
                        oVar = this.f4238b;
                        if (oVar == null) {
                            a8.a aVar2 = this.f4244h;
                            i iVar8 = this.f4245i;
                            oVar = new o(aVar2, iVar8.H.Q, iVar8, this.f4246j);
                            this.f4238b = oVar;
                        }
                        p0VarB = oVar.b();
                        this.f4237a = p0VarB;
                        list = (List) p0VarB.f1840t;
                        if (!this.f4245i.E) {
                            throw new IOException("Canceled");
                        }
                        if (this.f4243g.a(this.f4244h, this.f4245i, list, false)) {
                            kVar2 = this.f4245i.f4259y;
                            v4.d.j(kVar2);
                            a8.m mVar11 = this.f4246j;
                            iVar = this.f4245i;
                            mVar11.getClass();
                        } else {
                            if (p0VarB.h()) {
                                throw new NoSuchElementException();
                            }
                            List list4 = (List) p0VarB.f1840t;
                            int i14 = p0VarB.f1839s;
                            p0VarB.f1839s = i14 + 1;
                            b0Var = (b0) list4.get(i14);
                            kVar = new k(this.f4243g, b0Var);
                            this.f4245i.G = kVar;
                            kVar.c(i9, i10, i11, z, this.f4245i, this.f4246j);
                            this.f4245i.G = null;
                            this.f4245i.H.Q.a(kVar.f4276q);
                            if (this.f4243g.a(this.f4244h, this.f4245i, list, true)) {
                                k kVar5 = this.f4245i.f4259y;
                                v4.d.j(kVar5);
                                this.f4242f = b0Var;
                                Socket socket3 = kVar.f4262c;
                                v4.d.j(socket3);
                                b8.c.c(socket3);
                                a8.m mVar12 = this.f4246j;
                                i iVar9 = this.f4245i;
                                mVar12.getClass();
                                v4.d.m(iVar9, "call");
                                kVar2 = kVar5;
                            } else {
                                synchronized (kVar) {
                                    m mVar13 = this.f4243g;
                                    mVar13.getClass();
                                    byte[] bArr3 = b8.c.f2346a;
                                    mVar13.f4281d.add(kVar);
                                    mVar13.f4279b.c(mVar13.f4280c, 0L);
                                    this.f4245i.b(kVar);
                                    a8.m mVar14 = this.f4246j;
                                    i iVar10 = this.f4245i;
                                    mVar14.getClass();
                                    v4.d.m(iVar10, "call");
                                    kVar2 = kVar;
                                }
                            }
                        }
                    }
                    list = null;
                    kVar = new k(this.f4243g, b0Var);
                    this.f4245i.G = kVar;
                    kVar.c(i9, i10, i11, z, this.f4245i, this.f4246j);
                    this.f4245i.G = null;
                    this.f4245i.H.Q.a(kVar.f4276q);
                    if (this.f4243g.a(this.f4244h, this.f4245i, list, true)) {
                        k kVar6 = this.f4245i.f4259y;
                        v4.d.j(kVar6);
                        this.f4242f = b0Var;
                        Socket socket4 = kVar.f4262c;
                        v4.d.j(socket4);
                        b8.c.c(socket4);
                        a8.m mVar15 = this.f4246j;
                        i iVar11 = this.f4245i;
                        mVar15.getClass();
                        v4.d.m(iVar11, "call");
                        kVar2 = kVar6;
                    } else {
                        synchronized (kVar) {
                            m mVar16 = this.f4243g;
                            mVar16.getClass();
                            byte[] bArr4 = b8.c.f2346a;
                            mVar16.f4281d.add(kVar);
                            mVar16.f4279b.c(mVar16.f4280c, 0L);
                            this.f4245i.b(kVar);
                            a8.m mVar17 = this.f4246j;
                            i iVar12 = this.f4245i;
                            mVar17.getClass();
                            v4.d.m(iVar12, "call");
                            kVar2 = kVar;
                        }
                    }
                }
                v4.d.m(iVar, "call");
            }
            if (kVar2.j(z8)) {
                return kVar2;
            }
            kVar2.l();
            if (this.f4242f == null && (p0Var2 = this.f4237a) != null && !p0Var2.h() && (oVar2 = this.f4238b) != null && !oVar2.a()) {
                throw new IOException("exhausted all routes");
            }
        }
        throw new IOException("Canceled");
    }

    public final boolean b(r rVar) {
        v4.d.m(rVar, "url");
        r rVar2 = this.f4244h.f369a;
        return rVar.f474f == rVar2.f474f && v4.d.c(rVar.f473e, rVar2.f473e);
    }

    public final void c(IOException iOException) {
        v4.d.m(iOException, "e");
        this.f4242f = null;
        if (iOException instanceof g0) {
            if (((g0) iOException).f4931s == h8.b.f4880x) {
                this.f4239c++;
                return;
            }
        }
        if (iOException instanceof h8.a) {
            this.f4240d++;
        } else {
            this.f4241e++;
        }
    }
}
