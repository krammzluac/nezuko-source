package j8;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public final class c extends s4.h {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final X509TrustManager f5717m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final X509TrustManagerExtensions f5718n;

    public c(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        this.f5717m = x509TrustManager;
        this.f5718n = x509TrustManagerExtensions;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof c) && ((c) obj).f5717m == this.f5717m;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f5717m);
    }

    @Override // s4.h
    public final List p(String str, List list) throws SSLPeerUnverifiedException {
        v4.d.m(list, "chain");
        v4.d.m(str, "hostname");
        Object[] array = list.toArray(new X509Certificate[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        try {
            List<X509Certificate> listCheckServerTrusted = this.f5718n.checkServerTrusted((X509Certificate[]) array, "RSA", str);
            v4.d.l(listCheckServerTrusted, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");
            return listCheckServerTrusted;
        } catch (CertificateException e9) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e9.getMessage());
            sSLPeerUnverifiedException.initCause(e9);
            throw sSLPeerUnverifiedException;
        }
    }
}
