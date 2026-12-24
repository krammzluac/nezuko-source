/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a2.a
 *  a8.a
 *  a8.b0
 *  a8.c0
 *  a8.f
 *  a8.g
 *  a8.i
 *  a8.m
 *  a8.n
 *  a8.o
 *  a8.p
 *  a8.r
 *  a8.u
 *  a8.v
 *  a8.w
 *  a8.x
 *  a8.y
 *  androidx.fragment.app.n0
 *  b8.c
 *  d8.a
 *  d8.b
 *  d8.f
 *  e8.i
 *  e8.j
 *  e8.m
 *  e8.n
 *  f8.d
 *  f8.f
 *  g8.h
 *  h8.a0
 *  h8.b
 *  h8.b0
 *  h8.f0
 *  h8.g
 *  h8.i
 *  h8.k
 *  h8.u
 *  h8.v
 *  i7.a
 *  i8.d
 *  i8.l
 *  i8.n
 *  j8.k
 *  l8.c
 *  m8.f
 *  m8.g
 *  m8.h
 *  m8.n
 *  m8.o
 *  m8.s
 *  m8.t
 *  m8.v
 *  q4.a
 *  v.o
 *  v4.d
 *  w4.r4
 *  z6.o
 */
package e8;

import a8.c0;
import a8.p;
import a8.r;
import a8.w;
import a8.x;
import a8.y;
import androidx.fragment.app.n0;
import b8.c;
import d8.b;
import e8.i;
import e8.j;
import e8.m;
import e8.n;
import f8.d;
import f8.f;
import g8.h;
import h8.a0;
import h8.b0;
import h8.f0;
import h8.g;
import h8.u;
import i8.l;
import j7.v;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.MessageDigest;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import m8.s;
import m8.t;
import q4.a;
import r.j0;
import v.o;
import w4.r4;

public final class k
extends h8.k {
    public Socket b;
    public Socket c;
    public a8.n d;
    public a8.v e;
    public u f;
    public m8.o g;
    public m8.n h;
    public boolean i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public int n;
    public final ArrayList o;
    public long p;
    public final a8.b0 q;

    public k(m m2, a8.b0 b02) {
        v4.d.m((Object)m2, (String)"connectionPool");
        v4.d.m((Object)b02, (String)"route");
        this.q = b02;
        this.n = 1;
        this.o = new ArrayList();
        this.p = Long.MAX_VALUE;
    }

    public static void d(a8.u u2, a8.b0 b02, IOException iOException) {
        v4.d.m((Object)u2, (String)"client");
        v4.d.m((Object)b02, (String)"failedRoute");
        v4.d.m((Object)iOException, (String)"failure");
        if (b02.b.type() != Proxy.Type.DIRECT) {
            a8.a a2 = b02.a;
            a2.k.connectFailed(a2.a.g(), b02.b.address(), iOException);
        }
        u2 = u2.Q;
        synchronized (u2) {
            u2.a.add(b02);
            return;
        }
    }

    public final void a(u u2, f0 f02) {
        synchronized (this) {
            v4.d.m((Object)u2, (String)"connection");
            v4.d.m((Object)f02, (String)"settings");
            int n2 = (f02.a & 0x10) != 0 ? f02.b[4] : Integer.MAX_VALUE;
            this.n = n2;
            return;
        }
    }

    public final void b(a0 a02) {
        v4.d.m((Object)a02, (String)"stream");
        a02.c(h8.b.x, null);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final void c(int var1_1, int var2_2, int var3_3, boolean var4_4, i var5_5, a8.m var6_6) {
        block15: {
            block19: {
                block18: {
                    block16: {
                        block17: {
                            v4.d.m((Object)var5_5, (String)"call");
                            v4.d.m((Object)var6_6, (String)"eventListener");
                            if (this.e != null) break block15;
                            var7_7 = this.q.a.c;
                            var9_8 = new r4(var7_7);
                            var8_9 = this.q.a;
                            if (var8_9.f != null) break block16;
                            if (!var7_7.contains(a8.i.f)) break block17;
                            var8_9 = this.q.a.a.e;
                            var7_7 = i8.n.a;
                            if (!i8.n.a.h((String)var8_9)) {
                                throw new n((IOException)new UnknownServiceException(a2.a.o((String)"CLEARTEXT communication to ", (String)var8_9, (String)" not permitted by network security policy")));
                            }
                            break block18;
                        }
                        throw new n((IOException)new UnknownServiceException("CLEARTEXT communication not enabled for client"));
                    }
                    if (var8_9.b.contains(a8.v.x)) break block19;
                }
                var7_7 = null;
                do {
                    block14: {
                        block13: {
                            block12: {
                                try {
                                    var8_9 = this.q;
                                    if (var8_9.a.f == null || var8_9.b.type() != Proxy.Type.HTTP) break block12;
                                    this.f(var1_1, var2_2, var3_3, var5_5, var6_6);
                                    var8_9 = this.b;
                                    if (var8_9 == null) {
                                        break block13;
                                    }
                                    ** GOTO lbl34
                                }
                                catch (IOException var8_10) {
                                    break block14;
                                }
                            }
                            try {
                                this.e(var1_1, var2_2, var5_5, var6_6);
lbl34:
                                // 2 sources

                                this.g(var9_8, var5_5, var6_6);
                                var10_12 = this.q;
                                var8_9 = var10_12.c;
                                var10_12 = var10_12.b;
                                v4.d.m((Object)var8_9, (String)"inetSocketAddress");
                                v4.d.m((Object)var10_12, (String)"proxy");
                            }
                            catch (IOException var8_11) {
                                // empty catch block
                            }
                        }
                        var5_5 = this.q;
                        if (var5_5.a.f != null && var5_5.b.type() == Proxy.Type.HTTP && this.b == null) {
                            throw new n((IOException)new ProtocolException("Too many tunnel connections attempted: 21"));
                        }
                        this.p = System.nanoTime();
                        return;
                    }
                    var10_12 = this.c;
                    if (var10_12 != null) {
                        b8.c.c((Socket)var10_12);
                    }
                    if ((var10_12 = this.b) != null) {
                        b8.c.c((Socket)var10_12);
                    }
                    this.c = null;
                    this.b = null;
                    this.g = null;
                    this.h = null;
                    this.d = null;
                    this.e = null;
                    this.f = null;
                    this.n = 1;
                    var11_13 /* !! */  = this.q;
                    var10_12 = var11_13 /* !! */ .c;
                    var11_13 /* !! */  = var11_13 /* !! */ .b;
                    v4.d.m((Object)var10_12, (String)"inetSocketAddress");
                    v4.d.m((Object)var11_13 /* !! */ , (String)"proxy");
                    if (var7_7 == null) {
                        var7_7 = new n((IOException)var8_9);
                    } else {
                        i8.d.b((Throwable)var7_7.t, (Throwable)var8_9);
                        var7_7.s = var8_9;
                    }
                    if (!var4_4) break;
                    var9_8.c = true;
                } while (var9_8.b && !(var8_9 instanceof ProtocolException) && !(var8_9 instanceof InterruptedIOException) && (!(var8_9 instanceof SSLHandshakeException) || !(var8_9.getCause() instanceof CertificateException)) && !(var8_9 instanceof SSLPeerUnverifiedException) && var8_9 instanceof SSLException);
                throw var7_7;
            }
            throw new n((IOException)new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        throw new IllegalStateException("already connected".toString());
    }

    public final void e(int n2, int n3, i i2, a8.m object) {
        NullPointerException nullPointerException2;
        block6: {
            int n4;
            Object object2 = this.q;
            Object object3 = object2.b;
            object2 = object2.a;
            Proxy.Type type = ((Proxy)object3).type();
            if (type == null || (n4 = e8.j.a[type.ordinal()]) != 1 && n4 != 2) {
                object3 = new Socket((Proxy)object3);
            } else {
                object3 = object2.e.createSocket();
                v4.d.j((Object)object3);
            }
            this.b = object3;
            object2 = this.q.c;
            object.getClass();
            v4.d.m((Object)i2, (String)"call");
            v4.d.m((Object)object2, (String)"inetSocketAddress");
            ((Socket)object3).setSoTimeout(n3);
            try {
                i2 = i8.n.a;
                i8.n.a.e((Socket)object3, this.q.c, n2);
            }
            catch (ConnectException connectException) {
                object = new StringBuilder("Failed to connect to ");
                ((StringBuilder)object).append(this.q.c);
                object = new ConnectException(((StringBuilder)object).toString());
                ((Throwable)object).initCause(connectException);
                throw object;
            }
            try {
                i2 = v.u((Socket)object3);
                object = new m8.o((t)i2);
                this.g = object;
                object = v.t((Socket)object3);
                i2 = new m8.n((s)object);
                this.h = i2;
            }
            catch (NullPointerException nullPointerException2) {
                if (v4.d.c((Object)((Throwable)nullPointerException2).getMessage(), (Object)"throw with null exception")) break block6;
            }
            return;
        }
        throw new IOException(nullPointerException2);
    }

    public final void f(int n2, int n3, int n4, i object, a8.m m2) {
        w w2 = new w();
        a8.b0 b02 = this.q;
        r r2 = b02.a.a;
        v4.d.m((Object)r2, (String)"url");
        w2.a = r2;
        w2.c("CONNECT", null);
        b02 = b02.a;
        w2.b("Host", b8.c.t((r)b02.a, (boolean)true));
        w2.b("Proxy-Connection", "Keep-Alive");
        w2.b("User-Agent", "okhttp/4.9.1");
        w2 = w2.a();
        r2 = new x();
        r2.a = w2;
        r2.b = a8.v.u;
        r2.c = 407;
        r2.d = "Preemptive Authenticate";
        r2.g = b8.c.c;
        r2.k = -1L;
        r2.l = -1L;
        a8.o o2 = r2.f;
        o2.getClass();
        a.q((String)"Proxy-Authenticate");
        a.y((String)"OkHttp-Preemptive", (String)"Proxy-Authenticate");
        o2.c("Proxy-Authenticate");
        o2.a("Proxy-Authenticate", "OkHttp-Preemptive");
        r2.a();
        ((a8.m)b02.i).getClass();
        r2 = (r)w2.c;
        this.e(n2, n3, (i)object, m2);
        object = new StringBuilder("CONNECT ");
        object.append(b8.c.t((r)r2, (boolean)true));
        object.append(" HTTP/1.1");
        String string = object.toString();
        r2 = this.g;
        v4.d.j((Object)r2);
        m2 = this.h;
        v4.d.j((Object)m2);
        o2 = new h(null, this, (m8.g)r2, (m8.f)m2);
        m8.v v2 = r2.u.c();
        long l = n3;
        object = TimeUnit.MILLISECONDS;
        v2.g(l, (TimeUnit)((Object)object));
        m2.u.c().g((long)n4, (TimeUnit)((Object)object));
        o2.j((p)w2.e, string);
        o2.c();
        string = o2.f(false);
        v4.d.j((Object)string);
        ((x)string).a = w2;
        w2 = string.a();
        l = b8.c.i((y)w2);
        if (l != -1L) {
            o2 = o2.i(l);
            b8.c.r((t)o2, (int)Integer.MAX_VALUE, (TimeUnit)((Object)object));
            o2.close();
        }
        n2 = w2.v;
        if (n2 != 200) {
            if (n2 == 407) {
                ((a8.m)b02.i).getClass();
                throw new IOException("Failed to authenticate with proxy");
            }
            throw new IOException(a2.a.k((String)"Unexpected response code for CONNECT: ", (int)n2));
        }
        if (r2.s.A() && m2.s.A()) {
            return;
        }
        throw new IOException("TLS tunnel buffered too many bytes!");
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void g(r4 object, i object2, a8.m object3) {
        void var2_5;
        block17: {
            Object object4;
            block15: {
                a8.n n2;
                Object object5;
                Object object6;
                Object object7;
                Object object8;
                block16: {
                    object8 = this.q.a;
                    object4 = object8.f;
                    object7 = a8.v.u;
                    if (object4 == null) {
                        object = object8.b;
                        object2 = a8.v.x;
                        if (object.contains(object2)) {
                            this.c = this.b;
                            this.e = object2;
                            this.m();
                            return;
                        }
                        this.c = this.b;
                        this.e = object7;
                        return;
                    }
                    object3.getClass();
                    v4.d.m((Object)object2, (String)"call");
                    object8 = this.q.a;
                    object3 = object8.f;
                    object4 = null;
                    object2 = null;
                    v4.d.j((Object)object3);
                    object6 = this.b;
                    object5 = object8.a;
                    object3 = ((SSLSocketFactory)object3).createSocket((Socket)object6, ((r)object5).e, ((r)object5).f, true);
                    if (object3 == null) break block15;
                    object3 = (SSLSocket)object3;
                    try {
                        object4 = object.a((SSLSocket)object3);
                        if (!((a8.i)object4).b) break block16;
                        object = i8.n.a;
                        i8.n.a.d((SSLSocket)object3, object8.a.e, object8.b);
                    }
                    catch (Throwable throwable) {
                        object = object3;
                        break block17;
                    }
                }
                ((SSLSocket)object3).startHandshake();
                object6 = ((SSLSocket)object3).getSession();
                v4.d.l((Object)object6, (String)"sslSocketSession");
                object = i8.l.j((SSLSession)object6);
                object5 = object8.g;
                v4.d.j((Object)object5);
                if (!object5.verify(object8.a.e, (SSLSession)object6)) {
                    if (!(((Collection)(object = object.a())).isEmpty() ^ true)) {
                        object2 = new StringBuilder("Hostname ");
                        ((StringBuilder)object2).append(object8.a.e);
                        ((StringBuilder)object2).append(" not verified (no certificates)");
                        object = new SSLPeerUnverifiedException(((StringBuilder)object2).toString());
                        throw object;
                    }
                    if ((object = object.get(0)) == null) {
                        object = new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                        throw object;
                    }
                    object7 = (X509Certificate)object;
                    object = new StringBuilder("\n              |Hostname ");
                    ((StringBuilder)object).append(object8.a.e);
                    ((StringBuilder)object).append(" not verified:\n              |    certificate: ");
                    object4 = a8.f.c;
                    object4 = m8.h.v;
                    object4 = ((Certificate)object7).getPublicKey();
                    v4.d.l((Object)object4, (String)"publicKey");
                    object4 = object4.getEncoded();
                    v4.d.l((Object)object4, (String)"publicKey.encoded");
                    object8 = j8.k.d((byte[])object4);
                    object8 = MessageDigest.getInstance("SHA-256").digest(object8.u);
                    v4.d.l((Object)object8, (String)"MessageDigest.getInstance(algorithm).digest(data)");
                    object4 = new m8.h((byte[])object8);
                    ((StringBuilder)object).append("sha256/".concat(object4.a()));
                    ((StringBuilder)object).append("\n              |    DN: ");
                    object4 = ((X509Certificate)object7).getSubjectDN();
                    v4.d.l((Object)object4, (String)"cert.subjectDN");
                    ((StringBuilder)object).append(object4.getName());
                    ((StringBuilder)object).append("\n              |    subjectAltNames: ");
                    object4 = l8.c.a((X509Certificate)object7, (int)7);
                    object7 = l8.c.a((X509Certificate)object7, (int)2);
                    object4 = (Collection)object4;
                    ((StringBuilder)object).append(z6.o.M0((Iterable)((Iterable)object7), (Collection)object4));
                    ((StringBuilder)object).append("\n              ");
                    object2 = new SSLPeerUnverifiedException(v4.d.t0((String)((StringBuilder)object).toString()));
                    throw object2;
                }
                object5 = object8.h;
                v4.d.j((Object)object5);
                c0 c02 = ((a8.n)object).b;
                a8.g g2 = ((a8.n)object).c;
                object6 = ((a8.n)object).d;
                o o2 = new o(object5, object, object8, 6);
                this.d = n2 = new a8.n(c02, g2, (List)object6, (i7.a)o2);
                object = object8.a.e;
                object8 = new j0(27, (Object)this);
                object5.a((String)object, (i7.a)object8);
                object = object2;
                if (((a8.i)object4).b) {
                    object = i8.n.a;
                    object = i8.n.a.f((SSLSocket)object3);
                }
                this.c = object3;
                object2 = v.u((Socket)object3);
                object4 = new m8.o((t)object2);
                this.g = object4;
                object2 = v.t((Socket)object3);
                object4 = new m8.n((s)object2);
                this.h = object4;
                object2 = object7;
                if (object != null) {
                    object2 = n0.m((String)object);
                }
                this.e = object2;
                object = i8.n.a;
                i8.n.a.a((SSLSocket)object3);
                if (this.e == a8.v.w) {
                    this.m();
                }
                return;
            }
            try {
                object = new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");
                throw object;
            }
            catch (Throwable throwable) {
                object = object4;
            }
        }
        if (object != null) {
            object3 = i8.n.a;
            i8.n.a.a((SSLSocket)object);
        }
        if (object != null) {
            b8.c.c((Socket)object);
        }
        throw var2_5;
    }

    public final void h() {
        synchronized (this) {
            ++this.l;
            return;
        }
    }

    public final boolean i(a8.a a2, List object) {
        v4.d.m((Object)a2, (String)"address");
        Object object2 = b8.c.a;
        if (this.o.size() < this.n && !this.i) {
            a8.b0 b02 = this.q;
            if (!b02.a.a(a2)) {
                return false;
            }
            object2 = a2.a;
            Object object3 = object2.e;
            Object object4 = b02.a;
            if (v4.d.c((Object)object3, (Object)object4.a.e)) {
                return true;
            }
            if (this.f == null) {
                return false;
            }
            if (!(object == null || (object = (Iterable)object) instanceof Collection && ((Collection)object).isEmpty())) {
                object = object.iterator();
                while (object.hasNext()) {
                    Proxy.Type type;
                    object3 = (a8.b0)object.next();
                    Proxy.Type type2 = ((a8.b0)object3).b.type();
                    if (type2 != (type = Proxy.Type.DIRECT) || b02.b.type() != type || !v4.d.c((Object)b02.c, (Object)(object3 = ((a8.b0)object3).c))) continue;
                    object = l8.c.a;
                    if (a2.g != object) {
                        return false;
                    }
                    object = b8.c.a;
                    object = object4.a;
                    int n2 = ((r)object).f;
                    if (object2.f != n2) break;
                    object = object2.e;
                    object4 = ((r)object).e;
                    if (!v4.d.c((Object)object, (Object)object4)) {
                        if (this.j || (object2 = (Object)this.d) == null || !(((Collection)(object2 = (Object)object2.a())).isEmpty() ^ true)) break;
                        if ((object2 = object2.get(0)) != null) {
                            if (!l8.c.b((String)object, (X509Certificate)((X509Certificate)object2))) break;
                        }
                    } else {
                        try {
                            a2 = a2.h;
                            v4.d.j((Object)a2);
                            object2 = this.d;
                            v4.d.j((Object)object2);
                            object2 = object2.a();
                            v4.d.m((Object)object, (String)"hostname");
                            v4.d.m((Object)object2, (String)"peerCertificates");
                            object4 = new o((Object)a2, object2, object, 5);
                            a2.a((String)object, (i7.a)object4);
                            return true;
                        }
                        catch (SSLPeerUnverifiedException sSLPeerUnverifiedException) {
                            return false;
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                }
            }
        }
        return false;
    }

    /*
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean j(boolean bl) {
        Object object = b8.c.a;
        long l2 = System.nanoTime();
        Socket socket = this.b;
        v4.d.j((Object)socket);
        object = this.c;
        v4.d.j((Object)object);
        m8.o o2 = this.g;
        v4.d.j((Object)o2);
        boolean bl2 = socket.isClosed();
        boolean bl3 = false;
        if (bl2) return false;
        if (((Socket)object).isClosed()) return false;
        if (((Socket)object).isInputShutdown()) return false;
        if (((Socket)object).isOutputShutdown()) return false;
        socket = this.f;
        if (socket != null) {
            return socket.f(l2);
        }
        synchronized (this) {
            long l3 = this.p;
            // MONITOREXIT @DISABLED, blocks:[0, 5] lbl21 : MonitorExitStatement: MONITOREXIT : this
            if (l2 - l3 < 10000000000L) return true;
            if (!bl) return true;
        }
        int n2 = ((Socket)object).getSoTimeout();
        ((Socket)object).setSoTimeout(1);
        bl = o2.A();
        ((Socket)object).setSoTimeout(n2);
        bl ^= true;
        return bl;
        catch (Throwable throwable) {
            try {
                ((Socket)object).setSoTimeout(n2);
                throw throwable;
            }
            catch (SocketTimeoutException socketTimeoutException) {
                return true;
            }
        }
        {
            catch (Throwable throwable) {
                throw throwable;
            }
        }
        {
            catch (IOException iOException) {
                return bl3;
            }
        }
    }

    public final d k(a8.u u2, f f2) {
        Object object = this.c;
        v4.d.j((Object)object);
        m8.o o2 = this.g;
        v4.d.j((Object)o2);
        m8.n n2 = this.h;
        v4.d.j((Object)n2);
        u u3 = this.f;
        if (u3 != null) {
            u2 = new h8.v(u2, this, f2, u3);
        } else {
            int n3 = f2.h;
            object.setSoTimeout(n3);
            u3 = o2.u.c();
            long l2 = n3;
            object = TimeUnit.MILLISECONDS;
            u3.g(l2, (TimeUnit)((Object)object));
            n2.u.c().g((long)f2.i, (TimeUnit)((Object)object));
            u2 = new h(u2, this, (m8.g)o2, (m8.f)n2);
        }
        return u2;
    }

    public final void l() {
        synchronized (this) {
            this.i = true;
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void m() {
        Object object;
        block9: {
            int n2;
            Object object2;
            m8.n n3;
            block10: {
                Object object3 = this.c;
                v4.d.j((Object)object3);
                Object object4 = this.g;
                v4.d.j((Object)object4);
                n3 = this.h;
                v4.d.j((Object)n3);
                ((Socket)object3).setSoTimeout(0);
                object2 = d8.f.h;
                Object object5 = new h8.i(object2);
                object = this.q.a.a.e;
                v4.d.m((Object)object, (String)"peerName");
                ((h8.i)object5).a = object3;
                if (((h8.i)object5).h) {
                    object3 = new StringBuilder();
                    ((StringBuilder)object3).append(b8.c.g);
                    ((StringBuilder)object3).append(' ');
                    ((StringBuilder)object3).append((String)object);
                    object = ((StringBuilder)object3).toString();
                } else {
                    object = "MockWebServer ".concat((String)object);
                }
                ((h8.i)object5).b = object;
                ((h8.i)object5).c = object4;
                ((h8.i)object5).d = n3;
                ((h8.i)object5).e = this;
                ((h8.i)object5).g = 0;
                object = new u((h8.i)object5);
                this.f = object;
                n3 = u.T;
                n2 = (n3.a & 0x10) != 0 ? n3.b[4] : Integer.MAX_VALUE;
                this.n = n2;
                n3 = ((u)object).Q;
                // MONITORENTER : n3
                if (n3.u) break block9;
                boolean bl = n3.x;
                if (!bl) break block10;
                object5 = b0.y;
                if (((Logger)object5).isLoggable(Level.FINE)) {
                    object4 = new StringBuilder(">> CONNECTION ");
                    ((StringBuilder)object4).append(h8.g.a.c());
                    ((Logger)object5).fine(b8.c.g((String)((StringBuilder)object4).toString(), (Object[])new Object[0]));
                }
                n3.w.o(h8.g.a);
                n3.w.flush();
            }
            // MONITOREXIT : n3
            ((u)object).Q.t(((u)object).J);
            n2 = ((u)object).J.a();
            if (n2 != 65535) {
                ((u)object).Q.y((long)(n2 - 65535), 0);
            }
            n3 = object2.f();
            object2 = ((u)object).v;
            n3.c((d8.a)new b(((u)object).R, (String)object2), 0L);
            return;
        }
        object = new IOException("closed");
        throw object;
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder("Connection{");
        Object object = this.q;
        stringBuilder.append(object.a.a.e);
        stringBuilder.append(':');
        stringBuilder.append(object.a.a.f);
        stringBuilder.append(", proxy=");
        stringBuilder.append(object.b);
        stringBuilder.append(" hostAddress=");
        stringBuilder.append(object.c);
        stringBuilder.append(" cipherSuite=");
        object = this.d;
        if (object == null || (object = object.c) == null) {
            object = "none";
        }
        stringBuilder.append(object);
        stringBuilder.append(" protocol=");
        stringBuilder.append(this.e);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
