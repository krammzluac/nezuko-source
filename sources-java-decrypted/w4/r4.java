package w4;

import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class r4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f10131d;

    public r4(List list) {
        v4.d.m(list, "connectionSpecs");
        this.f10131d = list;
    }

    public final a8.i a(SSLSocket sSLSocket) throws UnknownServiceException {
        a8.i iVar;
        int i9;
        boolean z;
        int i10 = this.f10128a;
        List list = (List) this.f10131d;
        int size = list.size();
        while (true) {
            if (i10 >= size) {
                iVar = null;
                break;
            }
            iVar = (a8.i) list.get(i10);
            if (iVar.b(sSLSocket)) {
                this.f10128a = i10 + 1;
                break;
            }
            i10++;
        }
        if (iVar == null) {
            StringBuilder sb = new StringBuilder("Unable to find acceptable protocols. isFallback=");
            sb.append(this.f10130c);
            sb.append(", modes=");
            sb.append(list);
            sb.append(", supported protocols=");
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            v4.d.j(enabledProtocols);
            String string = Arrays.toString(enabledProtocols);
            v4.d.l(string, "java.util.Arrays.toString(this)");
            sb.append(string);
            throw new UnknownServiceException(sb.toString());
        }
        int i11 = this.f10128a;
        int size2 = list.size();
        while (true) {
            i9 = 0;
            if (i11 >= size2) {
                z = false;
                break;
            }
            if (((a8.i) list.get(i11)).b(sSLSocket)) {
                z = true;
                break;
            }
            i11++;
        }
        this.f10129b = z;
        boolean z8 = this.f10130c;
        String[] strArr = iVar.f436c;
        String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        if (strArr != null) {
            v4.d.l(enabledCipherSuites, "sslSocket.enabledCipherSuites");
            enabledCipherSuites = b8.c.n(enabledCipherSuites, strArr, a8.g.f408b);
        }
        String[] strArr2 = iVar.f437d;
        String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
        if (strArr2 != null) {
            v4.d.l(enabledProtocols2, "sslSocket.enabledProtocols");
            enabledProtocols2 = b8.c.n(enabledProtocols2, strArr2, b7.b.f2341a);
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        v4.d.l(supportedCipherSuites, "supportedCipherSuites");
        c0.v vVar = a8.g.f408b;
        byte[] bArr = b8.c.f2346a;
        int length = supportedCipherSuites.length;
        while (true) {
            if (i9 >= length) {
                i9 = -1;
                break;
            }
            if (vVar.compare(supportedCipherSuites[i9], "TLS_FALLBACK_SCSV") == 0) {
                break;
            }
            i9++;
        }
        if (z8 && i9 != -1) {
            v4.d.l(enabledCipherSuites, "cipherSuitesIntersection");
            String str = supportedCipherSuites[i9];
            v4.d.l(str, "supportedCipherSuites[indexOfFallbackScsv]");
            Object[] objArrCopyOf = Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length + 1);
            v4.d.l(objArrCopyOf, "java.util.Arrays.copyOf(this, newSize)");
            enabledCipherSuites = (String[]) objArrCopyOf;
            enabledCipherSuites[enabledCipherSuites.length - 1] = str;
        }
        a8.h hVar = new a8.h();
        hVar.f428a = iVar.f434a;
        hVar.f429b = strArr;
        hVar.f430c = strArr2;
        hVar.f431d = iVar.f435b;
        v4.d.l(enabledCipherSuites, "cipherSuitesIntersection");
        hVar.c((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
        v4.d.l(enabledProtocols2, "tlsVersionsIntersection");
        hVar.f((String[]) Arrays.copyOf(enabledProtocols2, enabledProtocols2.length));
        a8.i iVarA = hVar.a();
        if (iVarA.c() != null) {
            sSLSocket.setEnabledProtocols(iVarA.f437d);
        }
        if (iVarA.a() != null) {
            sSLSocket.setEnabledCipherSuites(iVarA.f436c);
        }
        return iVar;
    }

    public final void b(Object obj, Object obj2, String str) {
        ((p4) this.f10131d).v(this.f10128a, this.f10129b, this.f10130c, str, obj, obj2, null);
    }

    public final void c(Object obj, String str) {
        ((p4) this.f10131d).v(this.f10128a, this.f10129b, this.f10130c, str, obj, null, null);
    }

    public final void d(String str) {
        ((p4) this.f10131d).v(this.f10128a, this.f10129b, this.f10130c, str, null, null, null);
    }

    public final void e(String str, Object obj, Object obj2, Object obj3) {
        ((p4) this.f10131d).v(this.f10128a, this.f10129b, this.f10130c, str, obj, obj2, obj3);
    }

    public r4(p4 p4Var, int i9, boolean z, boolean z8) {
        this.f10131d = p4Var;
        this.f10128a = i9;
        this.f10129b = z;
        this.f10130c = z8;
    }
}
