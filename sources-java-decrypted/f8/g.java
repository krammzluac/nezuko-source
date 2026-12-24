package f8;

import a8.a0;
import a8.b0;
import a8.r;
import a8.s;
import a8.u;
import a8.x;
import a8.y;
import androidx.recyclerview.widget.p0;
import e8.i;
import e8.k;
import e8.m;
import e8.n;
import j.w;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import z6.o;
import z6.q;

/* JADX INFO: loaded from: classes.dex */
public final class g implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f4423a;

    public g(u uVar) {
        v4.d.m(uVar, "client");
        this.f4423a = uVar;
    }

    public static int d(y yVar, int i9) {
        String strA = y.a(yVar, "Retry-After");
        if (strA == null) {
            return i9;
        }
        Pattern patternCompile = Pattern.compile("\\d+");
        v4.d.l(patternCompile, "compile(pattern)");
        if (!patternCompile.matcher(strA).matches()) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strA);
        v4.d.l(numValueOf, "Integer.valueOf(header)");
        return numValueOf.intValue();
    }

    @Override // a8.s
    public final y a(f fVar) {
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        a8.f fVar2;
        w wVar = fVar.f4419f;
        i iVar = fVar.f4415b;
        boolean z = true;
        List listN0 = q.f11103s;
        y yVar = null;
        int i9 = 0;
        w wVarB = wVar;
        boolean z8 = true;
        while (true) {
            iVar.getClass();
            v4.d.m(wVarB, "request");
            if (iVar.A != null) {
                throw new IllegalStateException("Check failed.".toString());
            }
            synchronized (iVar) {
                try {
                    if (!(iVar.C ^ z)) {
                        throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()".toString());
                    }
                    if (!(iVar.B ^ z)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z8) {
                m mVar = iVar.f4253s;
                r rVar = (r) wVarB.f5544c;
                boolean z9 = rVar.f469a;
                u uVar = iVar.H;
                if (z9) {
                    SSLSocketFactory sSLSocketFactory2 = uVar.G;
                    if (sSLSocketFactory2 == null) {
                        throw new IllegalStateException("CLEARTEXT-only client");
                    }
                    HostnameVerifier hostnameVerifier2 = uVar.K;
                    fVar2 = uVar.L;
                    sSLSocketFactory = sSLSocketFactory2;
                    hostnameVerifier = hostnameVerifier2;
                } else {
                    sSLSocketFactory = null;
                    hostnameVerifier = null;
                    fVar2 = null;
                }
                iVar.f4258x = new e8.e(mVar, new a8.a(rVar.f473e, rVar.f474f, uVar.C, uVar.F, sSLSocketFactory, hostnameVerifier, fVar2, uVar.E, uVar.J, uVar.I, uVar.D), iVar, iVar.f4254t);
            }
            try {
                if (iVar.E) {
                    throw new IOException("Canceled");
                }
                try {
                    try {
                        y yVarB = fVar.b(wVarB);
                        if (yVar != null) {
                            x xVarB = yVarB.b();
                            x xVarB2 = yVar.b();
                            xVarB2.f506g = null;
                            y yVarA = xVarB2.a();
                            if (yVarA.f519y != null) {
                                throw new IllegalArgumentException("priorResponse.body != null".toString());
                            }
                            xVarB.f509j = yVarA;
                            yVarB = xVarB.a();
                        }
                        yVar = yVarB;
                        e8.d dVar = iVar.A;
                        wVarB = b(yVar, dVar);
                        if (wVarB == null) {
                            if (dVar != null && dVar.f4231a) {
                                if (!(!iVar.z)) {
                                    throw new IllegalStateException("Check failed.".toString());
                                }
                                iVar.z = true;
                                iVar.f4255u.i();
                            }
                            iVar.e(false);
                            return yVar;
                        }
                        a0 a0Var = yVar.f519y;
                        if (a0Var != null) {
                            b8.c.b(a0Var);
                        }
                        i9++;
                        if (i9 > 20) {
                            throw new ProtocolException("Too many follow-up requests: " + i9);
                        }
                        iVar.e(true);
                        listN0 = listN0;
                        z8 = true;
                        z = true;
                    } catch (n e9) {
                        List list = listN0;
                        if (!c(e9.f4283s, iVar, wVarB, false)) {
                            IOException iOException = e9.f4284t;
                            b8.c.x(iOException, list);
                            throw iOException;
                        }
                        listN0 = o.N0(list, e9.f4284t);
                        iVar.e(true);
                        i9 = i9;
                        z8 = false;
                    }
                } catch (IOException e10) {
                    if (!c(e10, iVar, wVarB, !(e10 instanceof h8.a))) {
                        b8.c.x(e10, listN0);
                        throw e10;
                    }
                    listN0 = o.N0(listN0, e10);
                    iVar.e(true);
                    i9 = i9;
                    z8 = false;
                }
            } catch (Throwable th2) {
                iVar.e(true);
                throw th2;
            }
        }
    }

    public final w b(y yVar, e8.d dVar) throws ProtocolException {
        String strA;
        a8.q qVar;
        k kVar;
        b0 b0Var = (dVar == null || (kVar = dVar.f4232b) == null) ? null : kVar.f4276q;
        int i9 = yVar.f516v;
        String str = (String) yVar.f513s.f5545d;
        if (i9 != 307 && i9 != 308) {
            if (i9 == 401) {
                ((a8.m) this.f4423a.f488y).getClass();
                return null;
            }
            if (i9 == 421) {
                if (dVar == null || !(!v4.d.c(dVar.f4235e.f4244h.f369a.f473e, dVar.f4232b.f4276q.f381a.f369a.f473e))) {
                    return null;
                }
                k kVar2 = dVar.f4232b;
                synchronized (kVar2) {
                    kVar2.f4269j = true;
                }
                return yVar.f513s;
            }
            if (i9 == 503) {
                y yVar2 = yVar.B;
                if ((yVar2 == null || yVar2.f516v != 503) && d(yVar, Integer.MAX_VALUE) == 0) {
                    return yVar.f513s;
                }
                return null;
            }
            if (i9 == 407) {
                v4.d.j(b0Var);
                if (b0Var.f382b.type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                ((a8.m) this.f4423a.E).getClass();
                return null;
            }
            if (i9 == 408) {
                if (!this.f4423a.f487x) {
                    return null;
                }
                y yVar3 = yVar.B;
                if ((yVar3 == null || yVar3.f516v != 408) && d(yVar, 0) <= 0) {
                    return yVar.f513s;
                }
                return null;
            }
            switch (i9) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        u uVar = this.f4423a;
        if (!uVar.z || (strA = y.a(yVar, "Location")) == null) {
            return null;
        }
        w wVar = yVar.f513s;
        r rVar = (r) wVar.f5544c;
        rVar.getClass();
        try {
            qVar = new a8.q();
            qVar.c(rVar, strA);
        } catch (IllegalArgumentException unused) {
            qVar = null;
        }
        r rVarA = qVar != null ? qVar.a() : null;
        if (rVarA == null) {
            return null;
        }
        if (!v4.d.c(rVarA.f470b, ((r) wVar.f5544c).f470b) && !uVar.A) {
            return null;
        }
        a8.w wVarE = wVar.e();
        if (s4.h.V(str)) {
            boolean zC = v4.d.c(str, "PROPFIND");
            int i10 = yVar.f516v;
            boolean z = zC || i10 == 308 || i10 == 307;
            if (!(true ^ v4.d.c(str, "PROPFIND")) || i10 == 308 || i10 == 307) {
                wVarE.c(str, z ? (v4.d) wVar.f5547f : null);
            } else {
                wVarE.c("GET", null);
            }
            if (!z) {
                wVarE.f498c.c("Transfer-Encoding");
                wVarE.f498c.c("Content-Length");
                wVarE.f498c.c("Content-Type");
            }
        }
        if (!b8.c.a((r) wVar.f5544c, rVarA)) {
            wVarE.f498c.c("Authorization");
        }
        wVarE.f496a = rVarA;
        return wVarE.a();
    }

    public final boolean c(IOException iOException, i iVar, w wVar, boolean z) {
        e8.o oVar;
        k kVar;
        if (!this.f4423a.f487x) {
            return false;
        }
        if ((z && (iOException instanceof FileNotFoundException)) || (iOException instanceof ProtocolException) || (!(iOException instanceof InterruptedIOException) ? !(((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) : (iOException instanceof SocketTimeoutException) && !z)) {
            return false;
        }
        e8.e eVar = iVar.f4258x;
        v4.d.j(eVar);
        int i9 = eVar.f4239c;
        if (i9 != 0 || eVar.f4240d != 0 || eVar.f4241e != 0) {
            if (eVar.f4242f == null) {
                b0 b0Var = null;
                if (i9 <= 1 && eVar.f4240d <= 1 && eVar.f4241e <= 0 && (kVar = eVar.f4245i.f4259y) != null) {
                    synchronized (kVar) {
                        if (kVar.f4270k == 0 && b8.c.a(kVar.f4276q.f381a.f369a, eVar.f4244h.f369a)) {
                            b0Var = kVar.f4276q;
                        }
                    }
                }
                if (b0Var != null) {
                    eVar.f4242f = b0Var;
                } else {
                    p0 p0Var = eVar.f4237a;
                    if ((p0Var == null || !p0Var.h()) && (oVar = eVar.f4238b) != null && !oVar.a()) {
                    }
                }
            }
            return true;
        }
        return false;
    }
}
