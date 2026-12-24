package i8;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public final class b implements l8.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X509TrustManager f5235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f5236b;

    public b(X509TrustManager x509TrustManager, Method method) {
        this.f5235a = x509TrustManager;
        this.f5236b = method;
    }

    @Override // l8.d
    public final X509Certificate a(X509Certificate x509Certificate) {
        try {
            Object objInvoke = this.f5236b.invoke(this.f5235a, x509Certificate);
            if (objInvoke != null) {
                return ((TrustAnchor) objInvoke).getTrustedCert();
            }
            throw new NullPointerException("null cannot be cast to non-null type java.security.cert.TrustAnchor");
        } catch (IllegalAccessException e9) {
            throw new AssertionError("unable to get issues and signature", e9);
        } catch (InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return v4.d.c(this.f5235a, bVar.f5235a) && v4.d.c(this.f5236b, bVar.f5236b);
    }

    public final int hashCode() {
        X509TrustManager x509TrustManager = this.f5235a;
        int iHashCode = (x509TrustManager != null ? x509TrustManager.hashCode() : 0) * 31;
        Method method = this.f5236b;
        return iHashCode + (method != null ? method.hashCode() : 0);
    }

    public final String toString() {
        return "CustomTrustRootIndex(trustManager=" + this.f5235a + ", findByIssuerAndSignatureMethod=" + this.f5236b + ")";
    }
}
