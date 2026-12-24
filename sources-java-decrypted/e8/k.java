package e8;

import a8.b0;
import a8.p;
import a8.r;
import a8.v;
import a8.w;
import a8.x;
import a8.y;
import androidx.fragment.app.n0;
import h8.a0;
import h8.f0;
import h8.u;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.MessageDigest;
import java.security.Principal;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import r.j0;
import w4.r4;

/* JADX INFO: loaded from: classes.dex */
public final class k extends h8.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Socket f4261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Socket f4262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a8.n f4263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public v f4264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public u f4265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public m8.o f4266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public m8.n f4267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4268i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4269j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4270k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4271l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4272m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4273n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f4274o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f4275p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final b0 f4276q;

    public k(m mVar, b0 b0Var) {
        v4.d.m(mVar, "connectionPool");
        v4.d.m(b0Var, "route");
        this.f4276q = b0Var;
        this.f4273n = 1;
        this.f4274o = new ArrayList();
        this.f4275p = Long.MAX_VALUE;
    }

    public static void d(a8.u uVar, b0 b0Var, IOException iOException) {
        v4.d.m(uVar, "client");
        v4.d.m(b0Var, "failedRoute");
        v4.d.m(iOException, "failure");
        if (b0Var.f382b.type() != Proxy.Type.DIRECT) {
            a8.a aVar = b0Var.f381a;
            aVar.f379k.connectFailed(aVar.f369a.g(), b0Var.f382b.address(), iOException);
        }
        q6.c cVar = uVar.Q;
        synchronized (cVar) {
            cVar.f7458a.add(b0Var);
        }
    }

    @Override // h8.k
    public final synchronized void a(u uVar, f0 f0Var) {
        v4.d.m(uVar, "connection");
        v4.d.m(f0Var, "settings");
        this.f4273n = (f0Var.f4925a & 16) != 0 ? f0Var.f4926b[4] : Integer.MAX_VALUE;
    }

    @Override // h8.k
    public final void b(a0 a0Var) {
        v4.d.m(a0Var, "stream");
        a0Var.c(h8.b.f4880x, null);
    }

    public final void c(int i9, int i10, int i11, boolean z, i iVar, a8.m mVar) throws Throwable {
        v4.d.m(iVar, "call");
        v4.d.m(mVar, "eventListener");
        if (this.f4264e != null) {
            throw new IllegalStateException("already connected".toString());
        }
        List list = this.f4276q.f381a.f371c;
        r4 r4Var = new r4(list);
        a8.a aVar = this.f4276q.f381a;
        if (aVar.f374f == null) {
            if (!list.contains(a8.i.f433f)) {
                throw new n(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.f4276q.f381a.f369a.f473e;
            i8.n nVar = i8.n.f5268a;
            if (!i8.n.f5268a.h(str)) {
                throw new n(new UnknownServiceException(a2.a.o("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (aVar.f370b.contains(v.H2_PRIOR_KNOWLEDGE)) {
            throw new n(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        n nVar2 = null;
        while (true) {
            try {
                b0 b0Var = this.f4276q;
                if (b0Var.f381a.f374f == null || b0Var.f382b.type() != Proxy.Type.HTTP) {
                    try {
                        e(i9, i10, iVar, mVar);
                    } catch (IOException e9) {
                        e = e9;
                        Socket socket = this.f4262c;
                        if (socket != null) {
                            b8.c.c(socket);
                        }
                        Socket socket2 = this.f4261b;
                        if (socket2 != null) {
                            b8.c.c(socket2);
                        }
                        this.f4262c = null;
                        this.f4261b = null;
                        this.f4266g = null;
                        this.f4267h = null;
                        this.f4263d = null;
                        this.f4264e = null;
                        this.f4265f = null;
                        this.f4273n = 1;
                        b0 b0Var2 = this.f4276q;
                        InetSocketAddress inetSocketAddress = b0Var2.f383c;
                        Proxy proxy = b0Var2.f382b;
                        v4.d.m(inetSocketAddress, "inetSocketAddress");
                        v4.d.m(proxy, "proxy");
                        if (nVar2 == null) {
                            nVar2 = new n(e);
                        } else {
                            i8.d.b(nVar2.f4284t, e);
                            nVar2.f4283s = e;
                        }
                        if (!z) {
                            throw nVar2;
                        }
                        r4Var.f10130c = true;
                        if (!r4Var.f10129b) {
                            throw nVar2;
                        }
                        if (e instanceof ProtocolException) {
                            throw nVar2;
                        }
                        if (e instanceof InterruptedIOException) {
                            throw nVar2;
                        }
                        if ((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) {
                            throw nVar2;
                        }
                        if (e instanceof SSLPeerUnverifiedException) {
                            throw nVar2;
                        }
                        if (!(e instanceof SSLException)) {
                            throw nVar2;
                        }
                    }
                } else {
                    f(i9, i10, i11, iVar, mVar);
                    if (this.f4261b == null) {
                        break;
                    }
                }
                g(r4Var, iVar, mVar);
                b0 b0Var3 = this.f4276q;
                InetSocketAddress inetSocketAddress2 = b0Var3.f383c;
                Proxy proxy2 = b0Var3.f382b;
                v4.d.m(inetSocketAddress2, "inetSocketAddress");
                v4.d.m(proxy2, "proxy");
                break;
            } catch (IOException e10) {
                e = e10;
            }
        }
        b0 b0Var4 = this.f4276q;
        if (b0Var4.f381a.f374f != null && b0Var4.f382b.type() == Proxy.Type.HTTP && this.f4261b == null) {
            throw new n(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        this.f4275p = System.nanoTime();
    }

    public final void e(int i9, int i10, i iVar, a8.m mVar) throws IOException {
        Socket socket;
        int i11;
        b0 b0Var = this.f4276q;
        Proxy proxy = b0Var.f382b;
        a8.a aVar = b0Var.f381a;
        Proxy.Type type = proxy.type();
        if (type != null && ((i11 = j.f4260a[type.ordinal()]) == 1 || i11 == 2)) {
            socket = aVar.f373e.createSocket();
            v4.d.j(socket);
        } else {
            socket = new Socket(proxy);
        }
        this.f4261b = socket;
        InetSocketAddress inetSocketAddress = this.f4276q.f383c;
        mVar.getClass();
        v4.d.m(iVar, "call");
        v4.d.m(inetSocketAddress, "inetSocketAddress");
        socket.setSoTimeout(i10);
        try {
            i8.n nVar = i8.n.f5268a;
            i8.n.f5268a.e(socket, this.f4276q.f383c, i9);
            try {
                this.f4266g = new m8.o(j7.v.u(socket));
                this.f4267h = new m8.n(j7.v.t(socket));
            } catch (NullPointerException e9) {
                if (v4.d.c(e9.getMessage(), "throw with null exception")) {
                    throw new IOException(e9);
                }
            }
        } catch (ConnectException e10) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f4276q.f383c);
            connectException.initCause(e10);
            throw connectException;
        }
    }

    public final void f(int i9, int i10, int i11, i iVar, a8.m mVar) throws IOException {
        w wVar = new w();
        b0 b0Var = this.f4276q;
        r rVar = b0Var.f381a.f369a;
        v4.d.m(rVar, "url");
        wVar.f496a = rVar;
        wVar.c("CONNECT", null);
        a8.a aVar = b0Var.f381a;
        wVar.b("Host", b8.c.t(aVar.f369a, true));
        wVar.b("Proxy-Connection", "Keep-Alive");
        wVar.b("User-Agent", "okhttp/4.9.1");
        j.w wVarA = wVar.a();
        x xVar = new x();
        xVar.f500a = wVarA;
        xVar.f501b = v.HTTP_1_1;
        xVar.f502c = 407;
        xVar.f503d = "Preemptive Authenticate";
        xVar.f506g = b8.c.f2348c;
        xVar.f510k = -1L;
        xVar.f511l = -1L;
        a8.o oVar = xVar.f505f;
        oVar.getClass();
        q4.a.q("Proxy-Authenticate");
        q4.a.y("OkHttp-Preemptive", "Proxy-Authenticate");
        oVar.c("Proxy-Authenticate");
        oVar.a("Proxy-Authenticate", "OkHttp-Preemptive");
        xVar.a();
        ((a8.m) aVar.f377i).getClass();
        r rVar2 = (r) wVarA.f5544c;
        e(i9, i10, iVar, mVar);
        String str = "CONNECT " + b8.c.t(rVar2, true) + " HTTP/1.1";
        m8.o oVar2 = this.f4266g;
        v4.d.j(oVar2);
        m8.n nVar = this.f4267h;
        v4.d.j(nVar);
        g8.h hVar = new g8.h(null, this, oVar2, nVar);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        oVar2.f6585u.c().g(i10, timeUnit);
        nVar.f6582u.c().g(i11, timeUnit);
        hVar.j((p) wVarA.f5546e, str);
        hVar.c();
        x xVarF = hVar.f(false);
        v4.d.j(xVarF);
        xVarF.f500a = wVarA;
        y yVarA = xVarF.a();
        long jI = b8.c.i(yVarA);
        if (jI != -1) {
            g8.e eVarI = hVar.i(jI);
            b8.c.r(eVarI, Integer.MAX_VALUE, timeUnit);
            eVarI.close();
        }
        int i12 = yVarA.f516v;
        if (i12 != 200) {
            if (i12 != 407) {
                throw new IOException(a2.a.k("Unexpected response code for CONNECT: ", i12));
            }
            ((a8.m) aVar.f377i).getClass();
            throw new IOException("Failed to authenticate with proxy");
        }
        if (!oVar2.f6583s.A() || !nVar.f6580s.A()) {
            throw new IOException("TLS tunnel buffered too many bytes!");
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void g(r4 r4Var, i iVar, a8.m mVar) throws Throwable {
        a8.a aVar = this.f4276q.f381a;
        SSLSocketFactory sSLSocketFactory = aVar.f374f;
        v vVarM = v.HTTP_1_1;
        if (sSLSocketFactory == null) {
            List list = aVar.f370b;
            v vVar = v.H2_PRIOR_KNOWLEDGE;
            if (!list.contains(vVar)) {
                this.f4262c = this.f4261b;
                this.f4264e = vVarM;
                return;
            } else {
                this.f4262c = this.f4261b;
                this.f4264e = vVar;
                m();
                return;
            }
        }
        mVar.getClass();
        v4.d.m(iVar, "call");
        a8.a aVar2 = this.f4276q.f381a;
        SSLSocketFactory sSLSocketFactory2 = aVar2.f374f;
        SSLSocket sSLSocket = null;
        String strF = null;
        try {
            v4.d.j(sSLSocketFactory2);
            Socket socket = this.f4261b;
            r rVar = aVar2.f369a;
            Socket socketCreateSocket = sSLSocketFactory2.createSocket(socket, rVar.f473e, rVar.f474f, true);
            if (socketCreateSocket == null) {
                throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            }
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                a8.i iVarA = r4Var.a(sSLSocket2);
                if (iVarA.f435b) {
                    i8.n nVar = i8.n.f5268a;
                    i8.n.f5268a.d(sSLSocket2, aVar2.f369a.f473e, aVar2.f370b);
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                v4.d.l(session, "sslSocketSession");
                a8.n nVarJ = i8.l.j(session);
                HostnameVerifier hostnameVerifier = aVar2.f375g;
                v4.d.j(hostnameVerifier);
                if (hostnameVerifier.verify(aVar2.f369a.f473e, session)) {
                    a8.f fVar = aVar2.f376h;
                    v4.d.j(fVar);
                    this.f4263d = new a8.n(nVarJ.f455b, nVarJ.f456c, nVarJ.f457d, new v.o(fVar, nVarJ, aVar2, 6));
                    fVar.a(aVar2.f369a.f473e, new j0(27, this));
                    if (iVarA.f435b) {
                        i8.n nVar2 = i8.n.f5268a;
                        strF = i8.n.f5268a.f(sSLSocket2);
                    }
                    this.f4262c = sSLSocket2;
                    this.f4266g = new m8.o(j7.v.u(sSLSocket2));
                    this.f4267h = new m8.n(j7.v.t(sSLSocket2));
                    if (strF != null) {
                        vVarM = n0.m(strF);
                    }
                    this.f4264e = vVarM;
                    i8.n nVar3 = i8.n.f5268a;
                    i8.n.f5268a.a(sSLSocket2);
                    if (this.f4264e == v.HTTP_2) {
                        m();
                        return;
                    }
                    return;
                }
                List listA = nVarJ.a();
                if (!(!listA.isEmpty())) {
                    throw new SSLPeerUnverifiedException("Hostname " + aVar2.f369a.f473e + " not verified (no certificates)");
                }
                Object obj = listA.get(0);
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                }
                X509Certificate x509Certificate = (X509Certificate) obj;
                StringBuilder sb = new StringBuilder("\n              |Hostname ");
                sb.append(aVar2.f369a.f473e);
                sb.append(" not verified:\n              |    certificate: ");
                a8.f fVar2 = a8.f.f405c;
                m8.h hVar = m8.h.f6563v;
                PublicKey publicKey = x509Certificate.getPublicKey();
                v4.d.l(publicKey, "publicKey");
                byte[] encoded = publicKey.getEncoded();
                v4.d.l(encoded, "publicKey.encoded");
                byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(j8.k.d(encoded).f6566u);
                v4.d.l(bArrDigest, "MessageDigest.getInstance(algorithm).digest(data)");
                sb.append("sha256/".concat(new m8.h(bArrDigest).a()));
                sb.append("\n              |    DN: ");
                Principal subjectDN = x509Certificate.getSubjectDN();
                v4.d.l(subjectDN, "cert.subjectDN");
                sb.append(subjectDN.getName());
                sb.append("\n              |    subjectAltNames: ");
                sb.append(z6.o.M0(l8.c.a(x509Certificate, 2), l8.c.a(x509Certificate, 7)));
                sb.append("\n              ");
                throw new SSLPeerUnverifiedException(v4.d.t0(sb.toString()));
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    i8.n nVar4 = i8.n.f5268a;
                    i8.n.f5268a.a(sSLSocket);
                }
                if (sSLSocket != null) {
                    b8.c.c(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final synchronized void h() {
        this.f4271l++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b8, code lost:
    
        if (l8.c.b(r0, (java.security.cert.X509Certificate) r10) != false) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(a8.a aVar, List list) {
        a8.n nVar;
        v4.d.m(aVar, "address");
        byte[] bArr = b8.c.f2346a;
        if (this.f4274o.size() < this.f4273n && !this.f4268i) {
            b0 b0Var = this.f4276q;
            if (!b0Var.f381a.a(aVar)) {
                return false;
            }
            r rVar = aVar.f369a;
            String str = rVar.f473e;
            a8.a aVar2 = b0Var.f381a;
            if (v4.d.c(str, aVar2.f369a.f473e)) {
                return true;
            }
            if (this.f4265f != null && list != null) {
                List<b0> list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (b0 b0Var2 : list2) {
                        Proxy.Type type = b0Var2.f382b.type();
                        Proxy.Type type2 = Proxy.Type.DIRECT;
                        if (type == type2 && b0Var.f382b.type() == type2) {
                            if (v4.d.c(b0Var.f383c, b0Var2.f383c)) {
                                if (aVar.f375g == l8.c.f6365a) {
                                    byte[] bArr2 = b8.c.f2346a;
                                    r rVar2 = aVar2.f369a;
                                    if (rVar.f474f != rVar2.f474f) {
                                        break;
                                    }
                                    String str2 = rVar2.f473e;
                                    String str3 = rVar.f473e;
                                    if (!v4.d.c(str3, str2)) {
                                        if (this.f4269j || (nVar = this.f4263d) == null) {
                                            break;
                                            break;
                                        }
                                        List listA = nVar.a();
                                        if (!(!listA.isEmpty())) {
                                            break;
                                        }
                                        Object obj = listA.get(0);
                                        if (obj == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                                        }
                                    }
                                    try {
                                        a8.f fVar = aVar.f376h;
                                        v4.d.j(fVar);
                                        a8.n nVar2 = this.f4263d;
                                        v4.d.j(nVar2);
                                        List listA2 = nVar2.a();
                                        v4.d.m(str3, "hostname");
                                        v4.d.m(listA2, "peerCertificates");
                                        fVar.a(str3, new v.o(fVar, listA2, str3, 5));
                                        return true;
                                    } catch (SSLPeerUnverifiedException unused) {
                                        return false;
                                    }
                                }
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean j(boolean z) {
        long j5;
        byte[] bArr = b8.c.f2346a;
        long jNanoTime = System.nanoTime();
        Socket socket = this.f4261b;
        v4.d.j(socket);
        Socket socket2 = this.f4262c;
        v4.d.j(socket2);
        m8.o oVar = this.f4266g;
        v4.d.j(oVar);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        u uVar = this.f4265f;
        if (uVar != null) {
            return uVar.f(jNanoTime);
        }
        synchronized (this) {
            j5 = jNanoTime - this.f4275p;
        }
        if (j5 < 10000000000L || !z) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                return !oVar.A();
            } finally {
                socket2.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final f8.d k(a8.u uVar, f8.f fVar) throws SocketException {
        Socket socket = this.f4262c;
        v4.d.j(socket);
        m8.o oVar = this.f4266g;
        v4.d.j(oVar);
        m8.n nVar = this.f4267h;
        v4.d.j(nVar);
        u uVar2 = this.f4265f;
        if (uVar2 != null) {
            return new h8.v(uVar, this, fVar, uVar2);
        }
        int i9 = fVar.f4421h;
        socket.setSoTimeout(i9);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        oVar.f6585u.c().g(i9, timeUnit);
        nVar.f6582u.c().g(fVar.f4422i, timeUnit);
        return new g8.h(uVar, this, oVar, nVar);
    }

    public final synchronized void l() {
        this.f4268i = true;
    }

    public final void m() throws SocketException {
        String strConcat;
        Socket socket = this.f4262c;
        v4.d.j(socket);
        m8.o oVar = this.f4266g;
        v4.d.j(oVar);
        m8.n nVar = this.f4267h;
        v4.d.j(nVar);
        socket.setSoTimeout(0);
        d8.f fVar = d8.f.f4041h;
        h8.i iVar = new h8.i(fVar);
        String str = this.f4276q.f381a.f369a.f473e;
        v4.d.m(str, "peerName");
        iVar.f4934a = socket;
        if (iVar.f4941h) {
            strConcat = b8.c.f2352g + ' ' + str;
        } else {
            strConcat = "MockWebServer ".concat(str);
        }
        iVar.f4935b = strConcat;
        iVar.f4936c = oVar;
        iVar.f4937d = nVar;
        iVar.f4938e = this;
        iVar.f4940g = 0;
        u uVar = new u(iVar);
        this.f4265f = uVar;
        f0 f0Var = u.T;
        this.f4273n = (f0Var.f4925a & 16) != 0 ? f0Var.f4926b[4] : Integer.MAX_VALUE;
        h8.b0 b0Var = uVar.Q;
        synchronized (b0Var) {
            try {
                if (b0Var.f4886u) {
                    throw new IOException("closed");
                }
                if (b0Var.f4889x) {
                    Logger logger = h8.b0.f4883y;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(b8.c.g(">> CONNECTION " + h8.g.f4927a.c(), new Object[0]));
                    }
                    b0Var.f4888w.o(h8.g.f4927a);
                    b0Var.f4888w.flush();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        uVar.Q.t(uVar.J);
        int iA = uVar.J.a();
        if (iA != 65535) {
            uVar.Q.y(iA - 65535, 0);
        }
        fVar.f().c(new d8.b(uVar.R, uVar.f4973v), 0L);
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Connection{");
        b0 b0Var = this.f4276q;
        sb.append(b0Var.f381a.f369a.f473e);
        sb.append(':');
        sb.append(b0Var.f381a.f369a.f474f);
        sb.append(", proxy=");
        sb.append(b0Var.f382b);
        sb.append(" hostAddress=");
        sb.append(b0Var.f383c);
        sb.append(" cipherSuite=");
        a8.n nVar = this.f4263d;
        if (nVar == null || (obj = nVar.f456c) == null) {
            obj = "none";
        }
        sb.append(obj);
        sb.append(" protocol=");
        sb.append(this.f4264e);
        sb.append('}');
        return sb.toString();
    }
}
