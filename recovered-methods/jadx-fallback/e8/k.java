package e8;

/* JADX INFO: loaded from: classes.dex */
public final class k extends h8.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.net.Socket f4261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.net.Socket f4262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a8.n f4263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a8.v f4264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h8.u f4265f;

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
    public final java.util.ArrayList f4274o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f4275p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final a8.b0 f4276q;

    public k(e8.m r2, a8.b0 r3) {
            r1 = this;
            java.lang.String r0 = "connectionPool"
            v4.d.m(r2, r0)
            java.lang.String r2 = "route"
            v4.d.m(r3, r2)
            r1.<init>()
            r1.f4276q = r3
            r2 = 1
            r1.f4273n = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f4274o = r2
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r1.f4275p = r2
            return
    }

    public static void d(a8.u r3, a8.b0 r4, java.io.IOException r5) {
            java.lang.String r0 = "client"
            v4.d.m(r3, r0)
            java.lang.String r0 = "failedRoute"
            v4.d.m(r4, r0)
            java.lang.String r0 = "failure"
            v4.d.m(r5, r0)
            java.net.Proxy r0 = r4.f382b
            java.net.Proxy$Type r0 = r0.type()
            java.net.Proxy$Type r1 = java.net.Proxy.Type.DIRECT
            if (r0 == r1) goto L2c
            a8.a r0 = r4.f381a
            java.net.ProxySelector r1 = r0.f379k
            a8.r r0 = r0.f369a
            java.net.URI r0 = r0.g()
            java.net.Proxy r2 = r4.f382b
            java.net.SocketAddress r2 = r2.address()
            r1.connectFailed(r0, r2, r5)
        L2c:
            q6.c r3 = r3.Q
            monitor-enter(r3)
            java.util.HashSet r5 = r3.f7458a     // Catch: java.lang.Throwable -> L36
            r5.add(r4)     // Catch: java.lang.Throwable -> L36
            monitor-exit(r3)
            return
        L36:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
    }

    @Override // h8.k
    public final synchronized void a(h8.u r2, h8.f0 r3) {
            r1 = this;
            monitor-enter(r1)
            java.lang.String r0 = "connection"
            v4.d.m(r2, r0)     // Catch: java.lang.Throwable -> L1e
            java.lang.String r2 = "settings"
            v4.d.m(r3, r2)     // Catch: java.lang.Throwable -> L1e
            int r2 = r3.f4925a     // Catch: java.lang.Throwable -> L1e
            r2 = r2 & 16
            if (r2 == 0) goto L17
            int[] r2 = r3.f4926b     // Catch: java.lang.Throwable -> L1e
            r3 = 4
            r2 = r2[r3]     // Catch: java.lang.Throwable -> L1e
            goto L1a
        L17:
            r2 = 2147483647(0x7fffffff, float:NaN)
        L1a:
            r1.f4273n = r2     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r1)
            return
        L1e:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
    }

    @Override // h8.k
    public final void b(h8.a0 r3) {
            r2 = this;
            java.lang.String r0 = "stream"
            v4.d.m(r3, r0)
            h8.b r0 = h8.b.f4880x
            r1 = 0
            r3.c(r0, r1)
            return
    }

    public final void c(int r16, int r17, int r18, boolean r19, e8.i r20, a8.m r21) {
            r15 = this;
            r7 = r15
            r8 = r20
            r9 = r21
            java.lang.String r10 = "proxy"
            java.lang.String r11 = "inetSocketAddress"
            java.lang.String r0 = "call"
            v4.d.m(r8, r0)
            java.lang.String r0 = "eventListener"
            v4.d.m(r9, r0)
            a8.v r0 = r7.f4264e
            if (r0 != 0) goto L151
            a8.b0 r0 = r7.f4276q
            a8.a r0 = r0.f381a
            java.util.List r0 = r0.f371c
            w4.r4 r12 = new w4.r4
            r12.<init>(r0)
            a8.b0 r1 = r7.f4276q
            a8.a r1 = r1.f381a
            javax.net.ssl.SSLSocketFactory r2 = r1.f374f
            if (r2 != 0) goto L65
            a8.i r1 = a8.i.f433f
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L58
            a8.b0 r0 = r7.f4276q
            a8.a r0 = r0.f381a
            a8.r r0 = r0.f369a
            java.lang.String r0 = r0.f473e
            i8.n r1 = i8.n.f5268a
            i8.n r1 = i8.n.f5268a
            boolean r1 = r1.h(r0)
            if (r1 == 0) goto L45
            goto L6f
        L45:
            e8.n r1 = new e8.n
            java.net.UnknownServiceException r2 = new java.net.UnknownServiceException
            java.lang.String r3 = "CLEARTEXT communication to "
            java.lang.String r4 = " not permitted by network security policy"
            java.lang.String r0 = a2.a.o(r3, r0, r4)
            r2.<init>(r0)
            r1.<init>(r2)
            throw r1
        L58:
            e8.n r0 = new e8.n
            java.net.UnknownServiceException r1 = new java.net.UnknownServiceException
            java.lang.String r2 = "CLEARTEXT communication not enabled for client"
            r1.<init>(r2)
            r0.<init>(r1)
            throw r0
        L65:
            java.util.List r0 = r1.f370b
            a8.v r1 = a8.v.f493x
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L144
        L6f:
            r13 = 0
            r14 = r13
        L71:
            a8.b0 r0 = r7.f4276q     // Catch: java.io.IOException -> L9b
            a8.a r1 = r0.f381a     // Catch: java.io.IOException -> L9b
            javax.net.ssl.SSLSocketFactory r1 = r1.f374f     // Catch: java.io.IOException -> L9b
            if (r1 == 0) goto La1
            java.net.Proxy r0 = r0.f382b     // Catch: java.io.IOException -> L9b
            java.net.Proxy$Type r0 = r0.type()     // Catch: java.io.IOException -> L9b
            java.net.Proxy$Type r1 = java.net.Proxy.Type.HTTP     // Catch: java.io.IOException -> L9b
            if (r0 != r1) goto La1
            r1 = r15
            r2 = r16
            r3 = r17
            r4 = r18
            r5 = r20
            r6 = r21
            r1.f(r2, r3, r4, r5, r6)     // Catch: java.io.IOException -> L9b
            java.net.Socket r0 = r7.f4261b     // Catch: java.io.IOException -> L9b
            if (r0 != 0) goto L96
            goto Lb7
        L96:
            r1 = r16
            r2 = r17
            goto La8
        L9b:
            r0 = move-exception
            r1 = r16
            r2 = r17
            goto Le3
        La1:
            r1 = r16
            r2 = r17
            r15.e(r1, r2, r8, r9)     // Catch: java.io.IOException -> Le2
        La8:
            r15.g(r12, r8, r9)     // Catch: java.io.IOException -> Le2
            a8.b0 r0 = r7.f4276q     // Catch: java.io.IOException -> Le2
            java.net.InetSocketAddress r3 = r0.f383c     // Catch: java.io.IOException -> Le2
            java.net.Proxy r0 = r0.f382b     // Catch: java.io.IOException -> Le2
            v4.d.m(r3, r11)     // Catch: java.io.IOException -> Le2
            v4.d.m(r0, r10)     // Catch: java.io.IOException -> Le2
        Lb7:
            a8.b0 r0 = r7.f4276q
            a8.a r1 = r0.f381a
            javax.net.ssl.SSLSocketFactory r1 = r1.f374f
            if (r1 == 0) goto Ldb
            java.net.Proxy r0 = r0.f382b
            java.net.Proxy$Type r0 = r0.type()
            java.net.Proxy$Type r1 = java.net.Proxy.Type.HTTP
            if (r0 != r1) goto Ldb
            java.net.Socket r0 = r7.f4261b
            if (r0 == 0) goto Lce
            goto Ldb
        Lce:
            e8.n r0 = new e8.n
            java.net.ProtocolException r1 = new java.net.ProtocolException
            java.lang.String r2 = "Too many tunnel connections attempted: 21"
            r1.<init>(r2)
            r0.<init>(r1)
            throw r0
        Ldb:
            long r0 = java.lang.System.nanoTime()
            r7.f4275p = r0
            return
        Le2:
            r0 = move-exception
        Le3:
            java.net.Socket r3 = r7.f4262c
            if (r3 == 0) goto Lea
            b8.c.c(r3)
        Lea:
            java.net.Socket r3 = r7.f4261b
            if (r3 == 0) goto Lf1
            b8.c.c(r3)
        Lf1:
            r7.f4262c = r13
            r7.f4261b = r13
            r7.f4266g = r13
            r7.f4267h = r13
            r7.f4263d = r13
            r7.f4264e = r13
            r7.f4265f = r13
            r3 = 1
            r7.f4273n = r3
            a8.b0 r4 = r7.f4276q
            java.net.InetSocketAddress r5 = r4.f383c
            java.net.Proxy r4 = r4.f382b
            v4.d.m(r5, r11)
            v4.d.m(r4, r10)
            if (r14 != 0) goto L116
            e8.n r14 = new e8.n
            r14.<init>(r0)
            goto L11d
        L116:
            java.io.IOException r4 = r14.f4284t
            i8.d.b(r4, r0)
            r14.f4283s = r0
        L11d:
            if (r19 == 0) goto L143
            r12.f10130c = r3
            boolean r3 = r12.f10129b
            if (r3 == 0) goto L143
            boolean r3 = r0 instanceof java.net.ProtocolException
            if (r3 != 0) goto L143
            boolean r3 = r0 instanceof java.io.InterruptedIOException
            if (r3 != 0) goto L143
            boolean r3 = r0 instanceof javax.net.ssl.SSLHandshakeException
            if (r3 == 0) goto L139
            java.lang.Throwable r3 = r0.getCause()
            boolean r3 = r3 instanceof java.security.cert.CertificateException
            if (r3 != 0) goto L143
        L139:
            boolean r3 = r0 instanceof javax.net.ssl.SSLPeerUnverifiedException
            if (r3 != 0) goto L143
            boolean r0 = r0 instanceof javax.net.ssl.SSLException
            if (r0 == 0) goto L143
            goto L71
        L143:
            throw r14
        L144:
            e8.n r0 = new e8.n
            java.net.UnknownServiceException r1 = new java.net.UnknownServiceException
            java.lang.String r2 = "H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"
            r1.<init>(r2)
            r0.<init>(r1)
            throw r0
        L151:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "already connected"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public final void e(int r5, int r6, e8.i r7, a8.m r8) {
            r4 = this;
            a8.b0 r0 = r4.f4276q
            java.net.Proxy r1 = r0.f382b
            a8.a r0 = r0.f381a
            java.net.Proxy$Type r2 = r1.type()
            if (r2 != 0) goto Ld
            goto L1b
        Ld:
            int[] r3 = e8.j.f4260a
            int r2 = r2.ordinal()
            r2 = r3[r2]
            r3 = 1
            if (r2 == r3) goto L21
            r3 = 2
            if (r2 == r3) goto L21
        L1b:
            java.net.Socket r0 = new java.net.Socket
            r0.<init>(r1)
            goto L2a
        L21:
            javax.net.SocketFactory r0 = r0.f373e
            java.net.Socket r0 = r0.createSocket()
            v4.d.j(r0)
        L2a:
            r4.f4261b = r0
            a8.b0 r1 = r4.f4276q
            java.net.InetSocketAddress r1 = r1.f383c
            r8.getClass()
            java.lang.String r8 = "call"
            v4.d.m(r7, r8)
            java.lang.String r7 = "inetSocketAddress"
            v4.d.m(r1, r7)
            r0.setSoTimeout(r6)
            i8.n r6 = i8.n.f5268a     // Catch: java.net.ConnectException -> L76
            i8.n r6 = i8.n.f5268a     // Catch: java.net.ConnectException -> L76
            a8.b0 r7 = r4.f4276q     // Catch: java.net.ConnectException -> L76
            java.net.InetSocketAddress r7 = r7.f383c     // Catch: java.net.ConnectException -> L76
            r6.e(r0, r7, r5)     // Catch: java.net.ConnectException -> L76
            m8.c r5 = j7.v.u(r0)     // Catch: java.lang.NullPointerException -> L62
            m8.o r6 = new m8.o     // Catch: java.lang.NullPointerException -> L62
            r6.<init>(r5)     // Catch: java.lang.NullPointerException -> L62
            r4.f4266g = r6     // Catch: java.lang.NullPointerException -> L62
            m8.b r5 = j7.v.t(r0)     // Catch: java.lang.NullPointerException -> L62
            m8.n r6 = new m8.n     // Catch: java.lang.NullPointerException -> L62
            r6.<init>(r5)     // Catch: java.lang.NullPointerException -> L62
            r4.f4267h = r6     // Catch: java.lang.NullPointerException -> L62
            goto L6f
        L62:
            r5 = move-exception
            java.lang.String r6 = r5.getMessage()
            java.lang.String r7 = "throw with null exception"
            boolean r6 = v4.d.c(r6, r7)
            if (r6 != 0) goto L70
        L6f:
            return
        L70:
            java.io.IOException r6 = new java.io.IOException
            r6.<init>(r5)
            throw r6
        L76:
            r5 = move-exception
            java.net.ConnectException r6 = new java.net.ConnectException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Failed to connect to "
            r7.<init>(r8)
            a8.b0 r8 = r4.f4276q
            java.net.InetSocketAddress r8 = r8.f383c
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            r6.initCause(r5)
            throw r6
    }

    public final void f(int r15, int r16, int r17, e8.i r18, a8.m r19) {
            r14 = this;
            r0 = r14
            r1 = r16
            a8.w r2 = new a8.w
            r2.<init>()
            a8.b0 r3 = r0.f4276q
            a8.a r4 = r3.f381a
            a8.r r4 = r4.f369a
            java.lang.String r5 = "url"
            v4.d.m(r4, r5)
            r2.f496a = r4
            java.lang.String r4 = "CONNECT"
            r5 = 0
            r2.c(r4, r5)
            a8.a r3 = r3.f381a
            a8.r r4 = r3.f369a
            r6 = 1
            java.lang.String r4 = b8.c.t(r4, r6)
            java.lang.String r7 = "Host"
            r2.b(r7, r4)
            java.lang.String r4 = "Proxy-Connection"
            java.lang.String r7 = "Keep-Alive"
            r2.b(r4, r7)
            java.lang.String r4 = "User-Agent"
            java.lang.String r7 = "okhttp/4.9.1"
            r2.b(r4, r7)
            j.w r2 = r2.a()
            a8.x r4 = new a8.x
            r4.<init>()
            r4.f500a = r2
            a8.v r7 = a8.v.f490u
            r4.f501b = r7
            r7 = 407(0x197, float:5.7E-43)
            r4.f502c = r7
            java.lang.String r8 = "Preemptive Authenticate"
            r4.f503d = r8
            a8.z r8 = b8.c.f2348c
            r4.f506g = r8
            r8 = -1
            r4.f510k = r8
            r4.f511l = r8
            a8.o r10 = r4.f505f
            r10.getClass()
            java.lang.String r11 = "Proxy-Authenticate"
            q4.a.q(r11)
            java.lang.String r12 = "OkHttp-Preemptive"
            q4.a.y(r12, r11)
            r10.c(r11)
            r10.a(r11, r12)
            r4.a()
            a8.b r4 = r3.f377i
            a8.m r4 = (a8.m) r4
            r4.getClass()
            java.lang.Object r4 = r2.f5544c
            a8.r r4 = (a8.r) r4
            r10 = r15
            r11 = r18
            r12 = r19
            r14.e(r15, r1, r11, r12)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "CONNECT "
            r10.<init>(r11)
            java.lang.String r4 = b8.c.t(r4, r6)
            r10.append(r4)
            java.lang.String r4 = " HTTP/1.1"
            r10.append(r4)
            java.lang.String r4 = r10.toString()
            m8.o r6 = r0.f4266g
            v4.d.j(r6)
            m8.n r10 = r0.f4267h
            v4.d.j(r10)
            g8.h r11 = new g8.h
            r11.<init>(r5, r14, r6, r10)
            m8.t r5 = r6.f6585u
            m8.v r5 = r5.c()
            long r12 = (long) r1
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS
            r5.g(r12, r1)
            m8.s r5 = r10.f6582u
            m8.v r5 = r5.c()
            r12 = r17
            long r12 = (long) r12
            r5.g(r12, r1)
            java.lang.Object r5 = r2.f5546e
            a8.p r5 = (a8.p) r5
            r11.j(r5, r4)
            r11.c()
            r4 = 0
            a8.x r4 = r11.f(r4)
            v4.d.j(r4)
            r4.f500a = r2
            a8.y r2 = r4.a()
            long r4 = b8.c.i(r2)
            int r12 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r12 != 0) goto Le2
            goto Lef
        Le2:
            g8.e r4 = r11.i(r4)
            r5 = 2147483647(0x7fffffff, float:NaN)
            b8.c.r(r4, r5, r1)
            r4.close()
        Lef:
            r1 = 200(0xc8, float:2.8E-43)
            int r2 = r2.f516v
            if (r2 == r1) goto L112
            if (r2 != r7) goto L106
            a8.b r1 = r3.f377i
            a8.m r1 = (a8.m) r1
            r1.getClass()
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r2 = "Failed to authenticate with proxy"
            r1.<init>(r2)
            throw r1
        L106:
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r3 = "Unexpected response code for CONNECT: "
            java.lang.String r2 = a2.a.k(r3, r2)
            r1.<init>(r2)
            throw r1
        L112:
            m8.e r1 = r6.f6583s
            boolean r1 = r1.A()
            if (r1 == 0) goto L123
            m8.e r1 = r10.f6580s
            boolean r1 = r1.A()
            if (r1 == 0) goto L123
            return
        L123:
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r2 = "TLS tunnel buffered too many bytes!"
            r1.<init>(r2)
            throw r1
    }

    public final void g(w4.r4 r11, e8.i r12, a8.m r13) {
            r10 = this;
            java.lang.String r0 = "sha256/"
            a8.b0 r1 = r10.f4276q
            a8.a r1 = r1.f381a
            javax.net.ssl.SSLSocketFactory r2 = r1.f374f
            a8.v r3 = a8.v.f490u
            if (r2 != 0) goto L27
            java.util.List r11 = r1.f370b
            a8.v r12 = a8.v.f493x
            boolean r11 = r11.contains(r12)
            if (r11 == 0) goto L20
            java.net.Socket r11 = r10.f4261b
            r10.f4262c = r11
            r10.f4264e = r12
            r10.m()
            return
        L20:
            java.net.Socket r11 = r10.f4261b
            r10.f4262c = r11
            r10.f4264e = r3
            return
        L27:
            r13.getClass()
            java.lang.String r13 = "call"
            v4.d.m(r12, r13)
            java.lang.String r12 = "Hostname "
            java.lang.String r13 = "\n              |Hostname "
            a8.b0 r1 = r10.f4276q
            a8.a r1 = r1.f381a
            javax.net.ssl.SSLSocketFactory r2 = r1.f374f
            r4 = 0
            v4.d.j(r2)     // Catch: java.lang.Throwable -> L1b2
            java.net.Socket r5 = r10.f4261b     // Catch: java.lang.Throwable -> L1b2
            a8.r r6 = r1.f369a     // Catch: java.lang.Throwable -> L1b2
            java.lang.String r7 = r6.f473e     // Catch: java.lang.Throwable -> L1b2
            int r6 = r6.f474f     // Catch: java.lang.Throwable -> L1b2
            r8 = 1
            java.net.Socket r2 = r2.createSocket(r5, r7, r6, r8)     // Catch: java.lang.Throwable -> L1b2
            if (r2 == 0) goto L1b4
            javax.net.ssl.SSLSocket r2 = (javax.net.ssl.SSLSocket) r2     // Catch: java.lang.Throwable -> L1b2
            a8.i r11 = r11.a(r2)     // Catch: java.lang.Throwable -> L64
            boolean r5 = r11.f435b     // Catch: java.lang.Throwable -> L64
            if (r5 == 0) goto L68
            i8.n r5 = i8.n.f5268a     // Catch: java.lang.Throwable -> L64
            i8.n r5 = i8.n.f5268a     // Catch: java.lang.Throwable -> L64
            a8.r r6 = r1.f369a     // Catch: java.lang.Throwable -> L64
            java.lang.String r6 = r6.f473e     // Catch: java.lang.Throwable -> L64
            java.util.List r7 = r1.f370b     // Catch: java.lang.Throwable -> L64
            r5.d(r2, r6, r7)     // Catch: java.lang.Throwable -> L64
            goto L68
        L64:
            r11 = move-exception
            r4 = r2
            goto L1bc
        L68:
            r2.startHandshake()     // Catch: java.lang.Throwable -> L64
            javax.net.ssl.SSLSession r5 = r2.getSession()     // Catch: java.lang.Throwable -> L64
            java.lang.String r6 = "sslSocketSession"
            v4.d.l(r5, r6)     // Catch: java.lang.Throwable -> L64
            a8.n r6 = i8.l.j(r5)     // Catch: java.lang.Throwable -> L64
            javax.net.ssl.HostnameVerifier r7 = r1.f375g     // Catch: java.lang.Throwable -> L64
            v4.d.j(r7)     // Catch: java.lang.Throwable -> L64
            a8.r r9 = r1.f369a     // Catch: java.lang.Throwable -> L64
            java.lang.String r9 = r9.f473e     // Catch: java.lang.Throwable -> L64
            boolean r5 = r7.verify(r9, r5)     // Catch: java.lang.Throwable -> L64
            if (r5 != 0) goto L14f
            java.util.List r11 = r6.a()     // Catch: java.lang.Throwable -> L64
            r3 = r11
            java.util.Collection r3 = (java.util.Collection) r3     // Catch: java.lang.Throwable -> L64
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L64
            r3 = r3 ^ r8
            if (r3 == 0) goto L134
            r12 = 0
            java.lang.Object r11 = r11.get(r12)     // Catch: java.lang.Throwable -> L64
            if (r11 != 0) goto La4
            java.lang.NullPointerException r11 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> L64
            java.lang.String r12 = "null cannot be cast to non-null type java.security.cert.X509Certificate"
            r11.<init>(r12)     // Catch: java.lang.Throwable -> L64
            throw r11     // Catch: java.lang.Throwable -> L64
        La4:
            java.security.cert.X509Certificate r11 = (java.security.cert.X509Certificate) r11     // Catch: java.lang.Throwable -> L64
            javax.net.ssl.SSLPeerUnverifiedException r12 = new javax.net.ssl.SSLPeerUnverifiedException     // Catch: java.lang.Throwable -> L64
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L64
            r3.<init>(r13)     // Catch: java.lang.Throwable -> L64
            a8.r r13 = r1.f369a     // Catch: java.lang.Throwable -> L64
            java.lang.String r13 = r13.f473e     // Catch: java.lang.Throwable -> L64
            r3.append(r13)     // Catch: java.lang.Throwable -> L64
            java.lang.String r13 = " not verified:\n              |    certificate: "
            r3.append(r13)     // Catch: java.lang.Throwable -> L64
            a8.f r13 = a8.f.f405c     // Catch: java.lang.Throwable -> L64
            m8.h r13 = m8.h.f6563v     // Catch: java.lang.Throwable -> L64
            java.security.PublicKey r13 = r11.getPublicKey()     // Catch: java.lang.Throwable -> L64
            java.lang.String r1 = "publicKey"
            v4.d.l(r13, r1)     // Catch: java.lang.Throwable -> L64
            byte[] r13 = r13.getEncoded()     // Catch: java.lang.Throwable -> L64
            java.lang.String r1 = "publicKey.encoded"
            v4.d.l(r13, r1)     // Catch: java.lang.Throwable -> L64
            m8.h r13 = j8.k.d(r13)     // Catch: java.lang.Throwable -> L64
            m8.h r1 = new m8.h     // Catch: java.lang.Throwable -> L64
            java.lang.String r4 = "SHA-256"
            java.security.MessageDigest r4 = java.security.MessageDigest.getInstance(r4)     // Catch: java.lang.Throwable -> L64
            byte[] r13 = r13.f6566u     // Catch: java.lang.Throwable -> L64
            byte[] r13 = r4.digest(r13)     // Catch: java.lang.Throwable -> L64
            java.lang.String r4 = "MessageDigest.getInstance(algorithm).digest(data)"
            v4.d.l(r13, r4)     // Catch: java.lang.Throwable -> L64
            r1.<init>(r13)     // Catch: java.lang.Throwable -> L64
            java.lang.String r13 = r1.a()     // Catch: java.lang.Throwable -> L64
            java.lang.String r13 = r0.concat(r13)     // Catch: java.lang.Throwable -> L64
            r3.append(r13)     // Catch: java.lang.Throwable -> L64
            java.lang.String r13 = "\n              |    DN: "
            r3.append(r13)     // Catch: java.lang.Throwable -> L64
            java.security.Principal r13 = r11.getSubjectDN()     // Catch: java.lang.Throwable -> L64
            java.lang.String r0 = "cert.subjectDN"
            v4.d.l(r13, r0)     // Catch: java.lang.Throwable -> L64
            java.lang.String r13 = r13.getName()     // Catch: java.lang.Throwable -> L64
            r3.append(r13)     // Catch: java.lang.Throwable -> L64
            java.lang.String r13 = "\n              |    subjectAltNames: "
            r3.append(r13)     // Catch: java.lang.Throwable -> L64
            r13 = 7
            java.util.List r13 = l8.c.a(r11, r13)     // Catch: java.lang.Throwable -> L64
            r0 = 2
            java.util.List r11 = l8.c.a(r11, r0)     // Catch: java.lang.Throwable -> L64
            java.util.Collection r13 = (java.util.Collection) r13     // Catch: java.lang.Throwable -> L64
            java.lang.Iterable r11 = (java.lang.Iterable) r11     // Catch: java.lang.Throwable -> L64
            java.util.ArrayList r11 = z6.o.M0(r11, r13)     // Catch: java.lang.Throwable -> L64
            r3.append(r11)     // Catch: java.lang.Throwable -> L64
            java.lang.String r11 = "\n              "
            r3.append(r11)     // Catch: java.lang.Throwable -> L64
            java.lang.String r11 = r3.toString()     // Catch: java.lang.Throwable -> L64
            java.lang.String r11 = v4.d.t0(r11)     // Catch: java.lang.Throwable -> L64
            r12.<init>(r11)     // Catch: java.lang.Throwable -> L64
            throw r12     // Catch: java.lang.Throwable -> L64
        L134:
            javax.net.ssl.SSLPeerUnverifiedException r11 = new javax.net.ssl.SSLPeerUnverifiedException     // Catch: java.lang.Throwable -> L64
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L64
            r13.<init>(r12)     // Catch: java.lang.Throwable -> L64
            a8.r r12 = r1.f369a     // Catch: java.lang.Throwable -> L64
            java.lang.String r12 = r12.f473e     // Catch: java.lang.Throwable -> L64
            r13.append(r12)     // Catch: java.lang.Throwable -> L64
            java.lang.String r12 = " not verified (no certificates)"
            r13.append(r12)     // Catch: java.lang.Throwable -> L64
            java.lang.String r12 = r13.toString()     // Catch: java.lang.Throwable -> L64
            r11.<init>(r12)     // Catch: java.lang.Throwable -> L64
            throw r11     // Catch: java.lang.Throwable -> L64
        L14f:
            a8.f r12 = r1.f376h     // Catch: java.lang.Throwable -> L64
            v4.d.j(r12)     // Catch: java.lang.Throwable -> L64
            a8.n r13 = new a8.n     // Catch: java.lang.Throwable -> L64
            a8.c0 r0 = r6.f455b     // Catch: java.lang.Throwable -> L64
            a8.g r5 = r6.f456c     // Catch: java.lang.Throwable -> L64
            java.util.List r7 = r6.f457d     // Catch: java.lang.Throwable -> L64
            v.o r8 = new v.o     // Catch: java.lang.Throwable -> L64
            r9 = 6
            r8.<init>(r12, r6, r1, r9)     // Catch: java.lang.Throwable -> L64
            r13.<init>(r0, r5, r7, r8)     // Catch: java.lang.Throwable -> L64
            r10.f4263d = r13     // Catch: java.lang.Throwable -> L64
            a8.r r13 = r1.f369a     // Catch: java.lang.Throwable -> L64
            java.lang.String r13 = r13.f473e     // Catch: java.lang.Throwable -> L64
            r.j0 r0 = new r.j0     // Catch: java.lang.Throwable -> L64
            r1 = 27
            r0.<init>(r1, r10)     // Catch: java.lang.Throwable -> L64
            r12.a(r13, r0)     // Catch: java.lang.Throwable -> L64
            boolean r11 = r11.f435b     // Catch: java.lang.Throwable -> L64
            if (r11 == 0) goto L181
            i8.n r11 = i8.n.f5268a     // Catch: java.lang.Throwable -> L64
            i8.n r11 = i8.n.f5268a     // Catch: java.lang.Throwable -> L64
            java.lang.String r4 = r11.f(r2)     // Catch: java.lang.Throwable -> L64
        L181:
            r10.f4262c = r2     // Catch: java.lang.Throwable -> L64
            m8.c r11 = j7.v.u(r2)     // Catch: java.lang.Throwable -> L64
            m8.o r12 = new m8.o     // Catch: java.lang.Throwable -> L64
            r12.<init>(r11)     // Catch: java.lang.Throwable -> L64
            r10.f4266g = r12     // Catch: java.lang.Throwable -> L64
            m8.b r11 = j7.v.t(r2)     // Catch: java.lang.Throwable -> L64
            m8.n r12 = new m8.n     // Catch: java.lang.Throwable -> L64
            r12.<init>(r11)     // Catch: java.lang.Throwable -> L64
            r10.f4267h = r12     // Catch: java.lang.Throwable -> L64
            if (r4 == 0) goto L19f
            a8.v r3 = androidx.fragment.app.n0.m(r4)     // Catch: java.lang.Throwable -> L64
        L19f:
            r10.f4264e = r3     // Catch: java.lang.Throwable -> L64
            i8.n r11 = i8.n.f5268a
            i8.n r11 = i8.n.f5268a
            r11.a(r2)
            a8.v r11 = r10.f4264e
            a8.v r12 = a8.v.f492w
            if (r11 != r12) goto L1b1
            r10.m()
        L1b1:
            return
        L1b2:
            r11 = move-exception
            goto L1bc
        L1b4:
            java.lang.NullPointerException r11 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> L1b2
            java.lang.String r12 = "null cannot be cast to non-null type javax.net.ssl.SSLSocket"
            r11.<init>(r12)     // Catch: java.lang.Throwable -> L1b2
            throw r11     // Catch: java.lang.Throwable -> L1b2
        L1bc:
            if (r4 == 0) goto L1c5
            i8.n r12 = i8.n.f5268a
            i8.n r12 = i8.n.f5268a
            r12.a(r4)
        L1c5:
            if (r4 == 0) goto L1ca
            b8.c.c(r4)
        L1ca:
            throw r11
    }

    public final synchronized void h() {
            r1 = this;
            monitor-enter(r1)
            int r0 = r1.f4271l     // Catch: java.lang.Throwable -> L9
            int r0 = r0 + 1
            r1.f4271l = r0     // Catch: java.lang.Throwable -> L9
            monitor-exit(r1)
            return
        L9:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
    }

    public final boolean i(a8.a r9, java.util.List r10) {
            r8 = this;
            java.lang.String r0 = "address"
            v4.d.m(r9, r0)
            byte[] r0 = b8.c.f2346a
            java.util.ArrayList r0 = r8.f4274o
            int r0 = r0.size()
            int r1 = r8.f4273n
            r2 = 0
            if (r0 >= r1) goto Le5
            boolean r0 = r8.f4268i
            if (r0 == 0) goto L18
            goto Le5
        L18:
            a8.b0 r0 = r8.f4276q
            a8.a r1 = r0.f381a
            boolean r1 = r1.a(r9)
            if (r1 != 0) goto L23
            return r2
        L23:
            a8.r r1 = r9.f369a
            java.lang.String r3 = r1.f473e
            a8.a r4 = r0.f381a
            a8.r r5 = r4.f369a
            java.lang.String r5 = r5.f473e
            boolean r3 = v4.d.c(r3, r5)
            r5 = 1
            if (r3 == 0) goto L35
            return r5
        L35:
            h8.u r3 = r8.f4265f
            if (r3 != 0) goto L3a
            return r2
        L3a:
            if (r10 == 0) goto Le5
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            boolean r3 = r10 instanceof java.util.Collection
            if (r3 == 0) goto L4d
            r3 = r10
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L4d
            goto Le5
        L4d:
            java.util.Iterator r10 = r10.iterator()
        L51:
            boolean r3 = r10.hasNext()
            if (r3 == 0) goto Le5
            java.lang.Object r3 = r10.next()
            a8.b0 r3 = (a8.b0) r3
            java.net.Proxy r6 = r3.f382b
            java.net.Proxy$Type r6 = r6.type()
            java.net.Proxy$Type r7 = java.net.Proxy.Type.DIRECT
            if (r6 != r7) goto L51
            java.net.Proxy r6 = r0.f382b
            java.net.Proxy$Type r6 = r6.type()
            if (r6 != r7) goto L51
            java.net.InetSocketAddress r3 = r3.f383c
            java.net.InetSocketAddress r6 = r0.f383c
            boolean r3 = v4.d.c(r6, r3)
            if (r3 == 0) goto L51
            l8.c r10 = l8.c.f6365a
            javax.net.ssl.HostnameVerifier r0 = r9.f375g
            if (r0 == r10) goto L80
            return r2
        L80:
            byte[] r10 = b8.c.f2346a
            a8.r r10 = r4.f369a
            int r0 = r10.f474f
            int r3 = r1.f474f
            if (r3 == r0) goto L8b
            goto Le5
        L8b:
            java.lang.String r10 = r10.f473e
            java.lang.String r0 = r1.f473e
            boolean r10 = v4.d.c(r0, r10)
            if (r10 == 0) goto L96
            goto Lba
        L96:
            boolean r10 = r8.f4269j
            if (r10 != 0) goto Le5
            a8.n r10 = r8.f4263d
            if (r10 == 0) goto Le5
            java.util.List r10 = r10.a()
            r1 = r10
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r1 = r1 ^ r5
            if (r1 == 0) goto Le5
            java.lang.Object r10 = r10.get(r2)
            if (r10 == 0) goto Ldd
            java.security.cert.X509Certificate r10 = (java.security.cert.X509Certificate) r10
            boolean r10 = l8.c.b(r0, r10)
            if (r10 == 0) goto Le5
        Lba:
            a8.f r9 = r9.f376h     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ldc
            v4.d.j(r9)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ldc
            a8.n r10 = r8.f4263d     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ldc
            v4.d.j(r10)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ldc
            java.util.List r10 = r10.a()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ldc
            java.lang.String r1 = "hostname"
            v4.d.m(r0, r1)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ldc
            java.lang.String r1 = "peerCertificates"
            v4.d.m(r10, r1)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ldc
            v.o r1 = new v.o     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ldc
            r3 = 5
            r1.<init>(r9, r10, r0, r3)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ldc
            r9.a(r0, r1)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ldc
            return r5
        Ldc:
            return r2
        Ldd:
            java.lang.NullPointerException r9 = new java.lang.NullPointerException
            java.lang.String r10 = "null cannot be cast to non-null type java.security.cert.X509Certificate"
            r9.<init>(r10)
            throw r9
        Le5:
            return r2
    }

    public final boolean j(boolean r10) {
            r9 = this;
            byte[] r0 = b8.c.f2346a
            long r0 = java.lang.System.nanoTime()
            java.net.Socket r2 = r9.f4261b
            v4.d.j(r2)
            java.net.Socket r3 = r9.f4262c
            v4.d.j(r3)
            m8.o r4 = r9.f4266g
            v4.d.j(r4)
            boolean r2 = r2.isClosed()
            r5 = 0
            if (r2 != 0) goto L65
            boolean r2 = r3.isClosed()
            if (r2 != 0) goto L65
            boolean r2 = r3.isInputShutdown()
            if (r2 != 0) goto L65
            boolean r2 = r3.isOutputShutdown()
            if (r2 == 0) goto L2f
            goto L65
        L2f:
            h8.u r2 = r9.f4265f
            if (r2 == 0) goto L38
            boolean r10 = r2.f(r0)
            return r10
        L38:
            monitor-enter(r9)
            long r6 = r9.f4275p     // Catch: java.lang.Throwable -> L62
            long r0 = r0 - r6
            monitor-exit(r9)
            r6 = 10000000000(0x2540be400, double:4.9406564584E-314)
            r2 = 1
            int r8 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r8 < 0) goto L61
            if (r10 == 0) goto L61
            int r10 = r3.getSoTimeout()     // Catch: java.net.SocketTimeoutException -> L5f java.io.IOException -> L60
            r3.setSoTimeout(r2)     // Catch: java.lang.Throwable -> L5a
            boolean r0 = r4.A()     // Catch: java.lang.Throwable -> L5a
            r0 = r0 ^ r2
            r3.setSoTimeout(r10)     // Catch: java.net.SocketTimeoutException -> L5f java.io.IOException -> L60
            r5 = r0
            goto L60
        L5a:
            r0 = move-exception
            r3.setSoTimeout(r10)     // Catch: java.net.SocketTimeoutException -> L5f java.io.IOException -> L60
            throw r0     // Catch: java.net.SocketTimeoutException -> L5f java.io.IOException -> L60
        L5f:
            r5 = 1
        L60:
            return r5
        L61:
            return r2
        L62:
            r10 = move-exception
            monitor-exit(r9)
            throw r10
        L65:
            return r5
    }

    public final f8.d k(a8.u r7, f8.f r8) {
            r6 = this;
            java.net.Socket r0 = r6.f4262c
            v4.d.j(r0)
            m8.o r1 = r6.f4266g
            v4.d.j(r1)
            m8.n r2 = r6.f4267h
            v4.d.j(r2)
            h8.u r3 = r6.f4265f
            if (r3 == 0) goto L19
            h8.v r0 = new h8.v
            r0.<init>(r7, r6, r8, r3)
            goto L3b
        L19:
            int r3 = r8.f4421h
            r0.setSoTimeout(r3)
            m8.t r0 = r1.f6585u
            m8.v r0 = r0.c()
            long r3 = (long) r3
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MILLISECONDS
            r0.g(r3, r5)
            m8.s r0 = r2.f6582u
            m8.v r0 = r0.c()
            int r8 = r8.f4422i
            long r3 = (long) r8
            r0.g(r3, r5)
            g8.h r0 = new g8.h
            r0.<init>(r7, r6, r1, r2)
        L3b:
            return r0
    }

    public final synchronized void l() {
            r1 = this;
            monitor-enter(r1)
            r0 = 1
            r1.f4268i = r0     // Catch: java.lang.Throwable -> L6
            monitor-exit(r1)
            return
        L6:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
    }

    public final void m() {
            r8 = this;
            java.net.Socket r0 = r8.f4262c
            v4.d.j(r0)
            m8.o r1 = r8.f4266g
            v4.d.j(r1)
            m8.n r2 = r8.f4267h
            v4.d.j(r2)
            r3 = 0
            r0.setSoTimeout(r3)
            h8.i r4 = new h8.i
            d8.f r5 = d8.f.f4041h
            r4.<init>(r5)
            a8.b0 r6 = r8.f4276q
            a8.a r6 = r6.f381a
            a8.r r6 = r6.f369a
            java.lang.String r6 = r6.f473e
            java.lang.String r7 = "peerName"
            v4.d.m(r6, r7)
            r4.f4934a = r0
            boolean r0 = r4.f4941h
            if (r0 == 0) goto L44
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r7 = b8.c.f2352g
            r0.append(r7)
            r7 = 32
            r0.append(r7)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            goto L4a
        L44:
            java.lang.String r0 = "MockWebServer "
            java.lang.String r0 = r0.concat(r6)
        L4a:
            r4.f4935b = r0
            r4.f4936c = r1
            r4.f4937d = r2
            r4.f4938e = r8
            r4.f4940g = r3
            h8.u r0 = new h8.u
            r0.<init>(r4)
            r8.f4265f = r0
            h8.f0 r1 = h8.u.T
            int r2 = r1.f4925a
            r2 = r2 & 16
            if (r2 == 0) goto L69
            int[] r1 = r1.f4926b
            r2 = 4
            r1 = r1[r2]
            goto L6c
        L69:
            r1 = 2147483647(0x7fffffff, float:NaN)
        L6c:
            r8.f4273n = r1
            h8.b0 r1 = r0.Q
            java.lang.String r2 = ">> CONNECTION "
            monitor-enter(r1)
            boolean r4 = r1.f4886u     // Catch: java.lang.Throwable -> La3
            if (r4 != 0) goto Lde
            boolean r4 = r1.f4889x     // Catch: java.lang.Throwable -> La3
            if (r4 != 0) goto L7d
        L7b:
            monitor-exit(r1)
            goto Lb2
        L7d:
            java.util.logging.Logger r4 = h8.b0.f4883y     // Catch: java.lang.Throwable -> La3
            java.util.logging.Level r6 = java.util.logging.Level.FINE     // Catch: java.lang.Throwable -> La3
            boolean r6 = r4.isLoggable(r6)     // Catch: java.lang.Throwable -> La3
            if (r6 == 0) goto La5
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La3
            r6.<init>(r2)     // Catch: java.lang.Throwable -> La3
            m8.h r2 = h8.g.f4927a     // Catch: java.lang.Throwable -> La3
            java.lang.String r2 = r2.c()     // Catch: java.lang.Throwable -> La3
            r6.append(r2)     // Catch: java.lang.Throwable -> La3
            java.lang.String r2 = r6.toString()     // Catch: java.lang.Throwable -> La3
            java.lang.Object[] r6 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> La3
            java.lang.String r2 = b8.c.g(r2, r6)     // Catch: java.lang.Throwable -> La3
            r4.fine(r2)     // Catch: java.lang.Throwable -> La3
            goto La5
        La3:
            r0 = move-exception
            goto Le6
        La5:
            m8.f r2 = r1.f4888w     // Catch: java.lang.Throwable -> La3
            m8.h r4 = h8.g.f4927a     // Catch: java.lang.Throwable -> La3
            r2.o(r4)     // Catch: java.lang.Throwable -> La3
            m8.f r2 = r1.f4888w     // Catch: java.lang.Throwable -> La3
            r2.flush()     // Catch: java.lang.Throwable -> La3
            goto L7b
        Lb2:
            h8.b0 r1 = r0.Q
            h8.f0 r2 = r0.J
            r1.t(r2)
            h8.f0 r1 = r0.J
            int r1 = r1.a()
            r2 = 65535(0xffff, float:9.1834E-41)
            if (r1 == r2) goto Lcb
            h8.b0 r4 = r0.Q
            int r1 = r1 - r2
            long r1 = (long) r1
            r4.y(r1, r3)
        Lcb:
            d8.c r1 = r5.f()
            java.lang.String r2 = r0.f4973v
            h8.p r0 = r0.R
            d8.b r3 = new d8.b
            r3.<init>(r0, r2)
            r4 = 0
            r1.c(r3, r4)
            return
        Lde:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> La3
            java.lang.String r2 = "closed"
            r0.<init>(r2)     // Catch: java.lang.Throwable -> La3
            throw r0     // Catch: java.lang.Throwable -> La3
        Le6:
            monitor-exit(r1)
            throw r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Connection{"
            r0.<init>(r1)
            a8.b0 r1 = r3.f4276q
            a8.a r2 = r1.f381a
            a8.r r2 = r2.f369a
            java.lang.String r2 = r2.f473e
            r0.append(r2)
            r2 = 58
            r0.append(r2)
            a8.a r2 = r1.f381a
            a8.r r2 = r2.f369a
            int r2 = r2.f474f
            r0.append(r2)
            java.lang.String r2 = ", proxy="
            r0.append(r2)
            java.net.Proxy r2 = r1.f382b
            r0.append(r2)
            java.lang.String r2 = " hostAddress="
            r0.append(r2)
            java.net.InetSocketAddress r1 = r1.f383c
            r0.append(r1)
            java.lang.String r1 = " cipherSuite="
            r0.append(r1)
            a8.n r1 = r3.f4263d
            if (r1 == 0) goto L42
            a8.g r1 = r1.f456c
            if (r1 == 0) goto L42
            goto L44
        L42:
            java.lang.String r1 = "none"
        L44:
            r0.append(r1)
            java.lang.String r1 = " protocol="
            r0.append(r1)
            a8.v r1 = r3.f4264e
            r0.append(r1)
            r1 = 125(0x7d, float:1.75E-43)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
