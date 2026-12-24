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
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.MessageDigest;
import java.security.Principal;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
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

    public k(m r8, b0 r9) {
        v4.d.m(r8, "connectionPool");
        v4.d.m(r9, "route");
        this.f4276q = r9;
        this.f4273n = 1;
        this.f4274o = new ArrayList();
        this.f4275p = Long.MAX_VALUE;
    }

    public static void d(a8.u r8, b0 r9, IOException r10) {
        v4.d.m(r8, "client");
        v4.d.m(r9, "failedRoute");
        v4.d.m(r10, "failure");
        if (r9.f382b.type() == Proxy.Type.DIRECT) goto L5;
        a8.a r11 = r9.f381a;
        r11.f379k.connectFailed(r11.f369a.g(), r9.f382b.address(), r10);
    L5:
        q6.c r12 = r8.Q;
        monitor-enter(r12);
        r12.f7458a.add(r9);     // Catch: Throwable -> L10
        monitor-exit(r12);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // h8.k
    public final synchronized void a(u r8, f0 r9) {
        monitor-enter(this);
        v4.d.m(r8, "connection");     // Catch: Throwable -> L10
        v4.d.m(r9, "settings");     // Catch: Throwable -> L10
        if ((r9.f4925a & 16) == 0) goto L6;
        int r10 = r9.f4926b[4];     // Catch: Throwable -> L10
    L7:
        this.f4273n = r10;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L6:
        r10 = Integer.MAX_VALUE;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // h8.k
    public final void b(a0 r8) {
        v4.d.m(r8, "stream");
        r8.c(h8.b.f4880x, null);
    }

    public final void c(int r16, int r17, int r18, boolean r19, i r20, a8.m r21) {
        v4.d.m(r20, "call");
        v4.d.m(r21, "eventListener");
        if (this.f4264e != null) goto L73;
        List r8 = this.f4276q.f381a.f371c;
        r4 r12 = new r4(r8);
        a8.a r9 = this.f4276q.f381a;
        if (r9.f374f != null) goto L16;
        if (r8.contains(a8.i.f433f) == false) goto L14;
        String r10 = this.f4276q.f381a.f369a.f473e;
        i8.n r11 = i8.n.f5268a;
        if (i8.n.f5268a.h(r10) == false) goto L12;
    L17:
        n r14 = null;
    L76:
        b0 r13 = this.f4276q;     // Catch: IOException -> L26
        if (r13.f381a.f374f == null) goto L74;
        if (r13.f382b.type() != Proxy.Type.HTTP) goto L74;
        f(r16, r17, r18, r20, r21);     // Catch: IOException -> L26
        if (this.f4261b == null) goto L31;
    L30:
        g(r12, r20, r21);     // Catch: IOException -> L42
        b0 r15 = this.f4276q;     // Catch: IOException -> L42
        InetSocketAddress r22 = r15.f383c;     // Catch: IOException -> L42
        Proxy r23 = r15.f382b;     // Catch: IOException -> L42
        v4.d.m(r22, "inetSocketAddress");     // Catch: IOException -> L42
        v4.d.m(r23, "proxy");     // Catch: IOException -> L42
    L42:
        e = e;
    L43:
        Socket r24 = this.f4262c;
        if (r24 == null) goto L46;
        b8.c.c(r24);
    L46:
        Socket r25 = this.f4261b;
        if (r25 == null) goto L49;
        b8.c.c(r25);
    L49:
        this.f4262c = null;
        this.f4261b = null;
        this.f4266g = null;
        this.f4267h = null;
        this.f4263d = null;
        this.f4264e = null;
        this.f4265f = null;
        this.f4273n = 1;
        b0 r26 = this.f4276q;
        InetSocketAddress r27 = r26.f383c;
        Proxy r28 = r26.f382b;
        v4.d.m(r27, "inetSocketAddress");
        v4.d.m(r28, "proxy");
        if (r14 != null) goto L52;
        r14 = new n(e);
    L53:
        if (r19 == false) goto L89;
        r12.f10130c = true;
        if (r12.f10129b == false) goto L90;
        if ((e instanceof ProtocolException) == true) goto L91;
        if ((e instanceof InterruptedIOException) == true) goto L92;
        if ((e instanceof SSLHandshakeException) == false) goto L65;
        if ((e.getCause() instanceof CertificateException) == false) goto L65;
        throw r14;
    L65:
        if ((e instanceof SSLPeerUnverifiedException) == true) goto L69;
        if ((e instanceof SSLException) == true) goto L76;
        throw r14;
    L69:
        throw r14;
    L92:
        throw r14;
    L91:
        throw r14;
    L90:
        throw r14;
    L89:
        throw r14;
    L52:
        i8.d.b(r14.f4284t, e);
        r14.f4283s = e;
    L31:
        b0 r29 = this.f4276q;
        if (r29.f381a.f374f != null) goto L34;
    L40:
        this.f4275p = System.nanoTime();
        return;
    L34:
        if (r29.f382b.type() != Proxy.Type.HTTP) goto L40;
        if (this.f4261b != null) goto L40;
        throw new n(new ProtocolException("Too many tunnel connections attempted: 21"));
    L74:
        e(r16, r17, r20, r21);     // Catch: IOException -> L42
    L26:
        e = e;
        goto L43
    L12:
        throw new n(new UnknownServiceException(a2.a.o("CLEARTEXT communication to ", r10, " not permitted by network security policy")));
    L14:
        throw new n(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
    L16:
        if (r9.f370b.contains(v.f493x) == false) goto L17;
        throw new n(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
    L73:
        throw new IllegalStateException("already connected".toString());
    }

    public final void e(int r8, int r9, i r10, a8.m r11) {
        b0 r12 = this.f4276q;
        Proxy r13 = r12.f382b;
        a8.a r14 = r12.f381a;
        Proxy.Type r15 = r13.type();
        if (r15 == null) goto L9;
        int r16 = j.f4260a[r15.ordinal()];
        if (r16 != 1) goto L8;
    L10:
        Socket r17 = r14.f373e.createSocket();
        v4.d.j(r17);
    L11:
        this.f4261b = r17;
        InetSocketAddress r18 = this.f4276q.f383c;
        r11.getClass();
        v4.d.m(r10, "call");
        v4.d.m(r18, "inetSocketAddress");
        r17.setSoTimeout(r9);
        i8.n r19 = i8.n.f5268a;     // Catch: ConnectException -> L21
        i8.n.f5268a.e(r17, this.f4276q.f383c, r8);     // Catch: ConnectException -> L21
        this.f4266g = new m8.o(j7.v.u(r17));     // Catch: NullPointerException -> L15
        this.f4267h = new m8.n(j7.v.t(r17));     // Catch: NullPointerException -> L15
        return;
    L15:
        e = move-exception;
        if (v4.d.c(e.getMessage(), "throw with null exception") == true) goto L20;
        return;
    L20:
        throw new IOException(e);
    L21:
        e = move-exception;
        ConnectException r20 = new ConnectException("Failed to connect to " + this.f4276q.f383c);
        r20.initCause(e);
        throw r20;
    L8:
        if (r16 == 2) goto L10;
    L9:
        r17 = new Socket(r13);
        goto L11
    }

    public final void f(int r15, int r16, int r17, i r18, a8.m r19) {
        w r8 = new w();
        b0 r9 = this.f4276q;
        r r10 = r9.f381a.f369a;
        v4.d.m(r10, "url");
        r8.f496a = r10;
        r8.c("CONNECT", null);
        a8.a r11 = r9.f381a;
        r8.b("Host", b8.c.t(r11.f369a, true));
        r8.b("Proxy-Connection", "Keep-Alive");
        r8.b("User-Agent", "okhttp/4.9.1");
        j.w r12 = r8.a();
        x r13 = new x();
        r13.f500a = r12;
        r13.f501b = v.f490u;
        r13.f502c = 407;
        r13.f503d = "Preemptive Authenticate";
        r13.f506g = b8.c.f2348c;
        r13.f510k = -1;
        r13.f511l = -1;
        a8.o r14 = r13.f505f;
        r14.getClass();
        q4.a.q("Proxy-Authenticate");
        q4.a.y("OkHttp-Preemptive", "Proxy-Authenticate");
        r14.c("Proxy-Authenticate");
        r14.a("Proxy-Authenticate", "OkHttp-Preemptive");
        r13.a();
        ((a8.m) r11.f377i).getClass();
        r r20 = (r) r12.f5544c;
        e(r15, r16, r18, r19);
        String r21 = "CONNECT " + b8.c.t(r20, true) + " HTTP/1.1";
        m8.o r22 = this.f4266g;
        v4.d.j(r22);
        m8.n r110 = this.f4267h;
        v4.d.j(r110);
        g8.h r111 = new g8.h(null, this, r22, r110);
        TimeUnit r23 = TimeUnit.MILLISECONDS;
        r22.f6585u.c().g(r16, r23);
        r110.f6582u.c().g(r17, r23);
        r111.j((p) r12.f5546e, r21);
        r111.c();
        x r24 = r111.f(false);
        v4.d.j(r24);
        r24.f500a = r12;
        y r25 = r24.a();
        long r26 = b8.c.i(r25);
        if (r26 == (-1)) goto L6;
        g8.e r27 = r111.i(r26);
        b8.c.r(r27, Integer.MAX_VALUE, r23);
        r27.close();
    L6:
        int r28 = r25.f516v;
        if (r28 == 200) goto L14;
        if (r28 != 407) goto L12;
        ((a8.m) r11.f377i).getClass();
        throw new IOException("Failed to authenticate with proxy");
    L12:
        throw new IOException(a2.a.k("Unexpected response code for CONNECT: ", r28));
    L14:
        if (r22.f6583s.A() == false) goto L19;
        if (r110.f6580s.A() == false) goto L19;
        return;
    L19:
        throw new IOException("TLS tunnel buffered too many bytes!");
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
    public final void g(r4 r11, i r12, a8.m r13) {
        a8.a r8 = this.f4276q.f381a;
        SSLSocketFactory r9 = r8.f374f;
        v r10 = v.f490u;
        if (r9 != null) goto L10;
        List r14 = r8.f370b;
        v r15 = v.f493x;
        if (r14.contains(r15) == false) goto L8;
        this.f4262c = this.f4261b;
        this.f4264e = r15;
        m();
        return;
    L8:
        this.f4262c = this.f4261b;
        this.f4264e = r10;
        return;
    L10:
        r13.getClass();
        v4.d.m(r12, "call");
        a8.a r16 = this.f4276q.f381a;
        SSLSocketFactory r17 = r16.f374f;
        SSLSocket r18 = null;
        String r19 = null;
        v4.d.j(r17);     // Catch: Throwable -> L42
        Socket r20 = this.f4261b;     // Catch: Throwable -> L42
        r r21 = r16.f369a;     // Catch: Throwable -> L42
        Socket r22 = r17.createSocket(r20, r21.f473e, r21.f474f, true);     // Catch: Throwable -> L42
        if (r22 == null) goto L45;
        SSLSocket r23 = (SSLSocket) r22;     // Catch: Throwable -> L42
        a8.i r110 = r11.a(r23);     // Catch: Throwable -> L17
        if (r110.f435b == false) goto L19;
        i8.n r24 = i8.n.f5268a;     // Catch: Throwable -> L17
        i8.n.f5268a.d(r23, r16.f369a.f473e, r16.f370b);     // Catch: Throwable -> L17
    L19:
        r23.startHandshake();     // Catch: Throwable -> L17
        SSLSession r25 = r23.getSession();     // Catch: Throwable -> L17
        v4.d.l(r25, "sslSocketSession");     // Catch: Throwable -> L17
        a8.n r26 = i8.l.j(r25);     // Catch: Throwable -> L17
        HostnameVerifier r27 = r16.f375g;     // Catch: Throwable -> L17
        v4.d.j(r27);     // Catch: Throwable -> L17
        if (r27.verify(r16.f369a.f473e, r25) == true) goto L31;
        List r111 = r26.a();     // Catch: Throwable -> L17
        if ((!r111.isEmpty()) == false) goto L30;
        Object r112 = r111.get(0);     // Catch: Throwable -> L17
        if (r112 == null) goto L26;
        X509Certificate r113 = (X509Certificate) r112;     // Catch: Throwable -> L17
        StringBuilder r28 = new StringBuilder("\n              |Hostname ");     // Catch: Throwable -> L17
        r28.append(r16.f369a.f473e);     // Catch: Throwable -> L17
        r28.append(" not verified:\n              |    certificate: ");     // Catch: Throwable -> L17
        a8.f r114 = a8.f.f405c;     // Catch: Throwable -> L17
        m8.h r115 = m8.h.f6563v;     // Catch: Throwable -> L17
        PublicKey r116 = r113.getPublicKey();     // Catch: Throwable -> L17
        v4.d.l(r116, "publicKey");     // Catch: Throwable -> L17
        byte[] r117 = r116.getEncoded();     // Catch: Throwable -> L17
        v4.d.l(r117, "publicKey.encoded");     // Catch: Throwable -> L17
        byte[] r118 = MessageDigest.getInstance("SHA-256").digest(j8.k.d(r117).f6566u);     // Catch: Throwable -> L17
        v4.d.l(r118, "MessageDigest.getInstance(algorithm).digest(data)");     // Catch: Throwable -> L17
        r28.append("sha256/".concat(new m8.h(r118).a()));     // Catch: Throwable -> L17
        r28.append("\n              |    DN: ");     // Catch: Throwable -> L17
        Principal r119 = r113.getSubjectDN();     // Catch: Throwable -> L17
        v4.d.l(r119, "cert.subjectDN");     // Catch: Throwable -> L17
        r28.append(r119.getName());     // Catch: Throwable -> L17
        r28.append("\n              |    subjectAltNames: ");     // Catch: Throwable -> L17
        List r120 = l8.c.a(r113, 7);     // Catch: Throwable -> L17
        r28.append(z6.o.M0(l8.c.a(r113, 2), r120));     // Catch: Throwable -> L17
        r28.append("\n              ");     // Catch: Throwable -> L17
        throw new SSLPeerUnverifiedException(v4.d.t0(r28.toString()));     // Catch: Throwable -> L17
    L26:
        throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");     // Catch: Throwable -> L17
    L30:
        throw new SSLPeerUnverifiedException("Hostname " + r16.f369a.f473e + " not verified (no certificates)");     // Catch: Throwable -> L17
    L31:
        a8.f r121 = r16.f376h;     // Catch: Throwable -> L17
        v4.d.j(r121);     // Catch: Throwable -> L17
        this.f4263d = new a8.n(r26.f455b, r26.f456c, r26.f457d, new v.o(r121, r26, r16, 6));     // Catch: Throwable -> L17
        r121.a(r16.f369a.f473e, new j0(27, this));     // Catch: Throwable -> L17
        if (r110.f435b == false) goto L34;
        i8.n r122 = i8.n.f5268a;     // Catch: Throwable -> L17
        r19 = i8.n.f5268a.f(r23);     // Catch: Throwable -> L17
    L34:
        this.f4262c = r23;     // Catch: Throwable -> L17
        this.f4266g = new m8.o(j7.v.u(r23));     // Catch: Throwable -> L17
        this.f4267h = new m8.n(j7.v.t(r23));     // Catch: Throwable -> L17
        if (r19 == null) goto L37;
        r10 = n0.m(r19);     // Catch: Throwable -> L17
    L37:
        this.f4264e = r10;     // Catch: Throwable -> L17
        i8.n r123 = i8.n.f5268a;
        i8.n.f5268a.a(r23);
        if (this.f4264e != v.f492w) goto L53;
        m();
        return;
    L53:
        return;
    L17:
        th = th;
        r18 = r23;
    L46:
        if (r18 == null) goto L48;
        i8.n r124 = i8.n.f5268a;
        i8.n.f5268a.a(r18);
    L48:
        if (r18 == null) goto L50;
        b8.c.c(r18);
    L50:
        throw th;
    L45:
        throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");     // Catch: Throwable -> L42
    L42:
        th = th;
        goto L46
    }

    public final synchronized void h() {
        monitor-enter(this);
        this.f4271l++;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final boolean i(a8.a r9, List r10) {
        v4.d.m(r9, "address");
        byte[] r8 = b8.c.f2346a;
        if (this.f4274o.size() < this.f4273n) goto L5;
    L55:
        return false;
    L5:
        if (this.f4268i == true) goto L55;
        b0 r11 = this.f4276q;
        if (r11.f381a.a(r9) == true) goto L10;
        return false;
    L10:
        r r12 = r9.f369a;
        String r13 = r12.f473e;
        a8.a r14 = r11.f381a;
        if (v4.d.c(r13, r14.f369a.f473e) == false) goto L14;
        return true;
    L14:
        if (this.f4265f != null) goto L16;
        return false;
    L16:
        if (r10 == null) goto L55;
        List r15 = r10;
        if ((r15 instanceof Collection) == true) goto L20;
    L22:
        Iterator r16 = r15.iterator();
    L24:
        if (r16.hasNext() == false) goto L55;
        b0 r17 = (b0) r16.next();
        Proxy.Type r18 = r17.f382b.type();
        Proxy.Type r19 = Proxy.Type.DIRECT;
        if (r18 != r19) goto L24;
        if (r11.f382b.type() != r19) goto L24;
        if (v4.d.c(r11.f383c, r17.f383c) == false) goto L24;
        if (r9.f375g == l8.c.f6365a) goto L34;
        return false;
    L34:
        byte[] r110 = b8.c.f2346a;
        r r111 = r14.f369a;
        if (r12.f474f != r111.f474f) goto L55;
        String r112 = r111.f473e;
        String r20 = r12.f473e;
        if (v4.d.c(r20, r112) == false) goto L41;
    L56:
        a8.f r21 = r9.f376h;     // Catch: SSLPeerUnverifiedException -> L52
        v4.d.j(r21);     // Catch: SSLPeerUnverifiedException -> L52
        a8.n r113 = this.f4263d;     // Catch: SSLPeerUnverifiedException -> L52
        v4.d.j(r113);     // Catch: SSLPeerUnverifiedException -> L52
        List r114 = r113.a();     // Catch: SSLPeerUnverifiedException -> L52
        v4.d.m(r20, "hostname");     // Catch: SSLPeerUnverifiedException -> L52
        v4.d.m(r114, "peerCertificates");     // Catch: SSLPeerUnverifiedException -> L52
        r21.a(r20, new v.o(r21, r114, r20, 5));     // Catch: SSLPeerUnverifiedException -> L52
        return true;
    L52:
        return false;
    L41:
        if (this.f4269j == true) goto L55;
        a8.n r115 = this.f4263d;
        if (r115 == null) goto L55;
        List r116 = r115.a();
        if ((!r116.isEmpty()) == false) goto L55;
        Object r117 = r116.get(0);
        if (r117 == null) goto L54;
        if (l8.c.b(r20, (X509Certificate) r117) == false) goto L55;
    L54:
        throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
    L20:
        if (r15.isEmpty() == false) goto L22;
        goto L22
    }

    public final boolean j(boolean r10) {
        byte[] r8 = b8.c.f2346a;
        long r9 = System.nanoTime();
        Socket r11 = this.f4261b;
        v4.d.j(r11);
        Socket r12 = this.f4262c;
        v4.d.j(r12);
        m8.o r13 = this.f4266g;
        v4.d.j(r13);
        if (r11.isClosed() == false) goto L5;
    L35:
        return false;
    L5:
        if (r12.isClosed() == true) goto L35;
        if (r12.isInputShutdown() == true) goto L35;
        if (r12.isOutputShutdown() == true) goto L35;
        u r14 = this.f4265f;
        if (r14 != null) goto L14;
        monitor-enter(this);
        long r15 = r9 - this.f4275p;
        monitor-exit(this);
        if (r15 < 10000000000L) goto L31;
        if (r10 == false) goto L31;
        int r16 = r12.getSoTimeout();     // Catch: SocketTimeoutException -> L29 IOException -> L36
        r12.setSoTimeout(1);     // Catch: Throwable -> L26
        boolean r17 = !r13.A();
        r12.setSoTimeout(r16);     // Catch: SocketTimeoutException -> L29 IOException -> L36
        return r17;
    L26:
        th = move-exception;
        r12.setSoTimeout(r16);     // Catch: SocketTimeoutException -> L29 IOException -> L36
        throw th;     // Catch: SocketTimeoutException -> L29 IOException -> L36
    L29:
        return true;
    L43:
        return false;
    L31:
        return true;
    L32:
        th = move-exception;
        throw th;
    L14:
        return r14.f(r9);
    }

    public final f8.d k(a8.u r8, f8.f r9) {
        Socket r10 = this.f4262c;
        v4.d.j(r10);
        m8.o r11 = this.f4266g;
        v4.d.j(r11);
        m8.n r12 = this.f4267h;
        v4.d.j(r12);
        u r13 = this.f4265f;
        if (r13 != null) goto L7;
        int r14 = r9.f4421h;
        r10.setSoTimeout(r14);
        TimeUnit r15 = TimeUnit.MILLISECONDS;
        r11.f6585u.c().g(r14, r15);
        r12.f6582u.c().g(r9.f4422i, r15);
        return new g8.h(r8, this, r11, r12);
    L7:
        return new h8.v(r8, this, r9, r13);
    }

    public final synchronized void l() {
        monitor-enter(this);
        this.f4268i = true;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void m() {
        Socket r8 = this.f4262c;
        v4.d.j(r8);
        m8.o r9 = this.f4266g;
        v4.d.j(r9);
        m8.n r10 = this.f4267h;
        v4.d.j(r10);
        r8.setSoTimeout(0);
        d8.f r11 = d8.f.f4041h;
        h8.i r12 = new h8.i(r11);
        String r13 = this.f4276q.f381a.f369a.f473e;
        v4.d.m(r13, "peerName");
        r12.f4934a = r8;
        if (r12.f4941h == false) goto L5;
        String r14 = b8.c.f2352g + ' ' + r13;
    L6:
        r12.f4935b = r14;
        r12.f4936c = r9;
        r12.f4937d = r10;
        r12.f4938e = this;
        r12.f4940g = 0;
        u r15 = new u(r12);
        this.f4265f = r15;
        f0 r16 = u.T;
        if ((r16.f4925a & 16) == 0) goto L9;
        int r17 = r16.f4926b[4];
    L10:
        this.f4273n = r17;
        h8.b0 r18 = r15.Q;
        monitor-enter(r18);
    L21:
        th = move-exception;
        throw th;
    L13:
        if (r18.f4886u == true) goto L31;
        if (r18.f4889x == true) goto L18;
    L16:
        monitor-exit(r18);
        r15.Q.t(r15.J);
        int r19 = r15.J.a();
        if (r19 == 65535) goto L28;
        r15.Q.y(r19 - 65535, 0);
    L28:
        r11.f().c(new d8.b(r15.R, r15.f4973v), 0);
        return;
    L18:
        Logger r20 = h8.b0.f4883y;     // Catch: Throwable -> L21
        if (r20.isLoggable(Level.FINE) == false) goto L23;
        r20.fine(b8.c.g(">> CONNECTION " + h8.g.f4927a.c(), new Object[0]));     // Catch: Throwable -> L21
    L23:
        r18.f4888w.o(h8.g.f4927a);     // Catch: Throwable -> L21
        r18.f4888w.flush();     // Catch: Throwable -> L21
        goto L16
    L31:
        throw new IOException("closed");     // Catch: Throwable -> L21
    L9:
        r17 = Integer.MAX_VALUE;
        goto L10
    L5:
        r14 = "MockWebServer ".concat(r13);
        goto L6
    }

    public final String toString() {
        StringBuilder r8 = new StringBuilder("Connection{");
        b0 r9 = this.f4276q;
        r8.append(r9.f381a.f369a.f473e);
        r8.append(':');
        r8.append(r9.f381a.f369a.f474f);
        r8.append(", proxy=");
        r8.append(r9.f382b);
        r8.append(" hostAddress=");
        r8.append(r9.f383c);
        r8.append(" cipherSuite=");
        a8.n r10 = this.f4263d;
        if (r10 == null) goto L7;
        Object r11 = r10.f456c;
        if (r11 == null) goto L7;
    L8:
        r8.append(r11);
        r8.append(" protocol=");
        r8.append(this.f4264e);
        r8.append('}');
        return r8.toString();
    L7:
        r11 = "none";
        goto L8
    }
}
