package l8;

import java.security.GeneralSecurityException;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import s4.h;

/* JADX INFO: loaded from: classes.dex */
public final class a extends h {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final d f6363m;

    public a(d dVar) {
        v4.d.m(dVar, "trustRootIndex");
        this.f6363m = dVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof a) && v4.d.c(((a) obj).f6363m, this.f6363m);
    }

    public final int hashCode() {
        return this.f6363m.hashCode();
    }

    @Override // s4.h
    public final List p(String str, List list) throws SSLPeerUnverifiedException {
        v4.d.m(list, "chain");
        v4.d.m(str, "hostname");
        ArrayDeque arrayDeque = new ArrayDeque(list);
        ArrayList arrayList = new ArrayList();
        Object objRemoveFirst = arrayDeque.removeFirst();
        v4.d.l(objRemoveFirst, "queue.removeFirst()");
        arrayList.add(objRemoveFirst);
        boolean z = false;
        for (int i9 = 0; i9 < 9; i9++) {
            Object obj = arrayList.get(arrayList.size() - 1);
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
            }
            X509Certificate x509Certificate = (X509Certificate) obj;
            X509Certificate x509CertificateA = this.f6363m.a(x509Certificate);
            if (x509CertificateA != null) {
                if (arrayList.size() > 1 || (!v4.d.c(x509Certificate, x509CertificateA))) {
                    arrayList.add(x509CertificateA);
                }
                if (!(!v4.d.c(x509CertificateA.getIssuerDN(), x509CertificateA.getSubjectDN()))) {
                    try {
                        x509CertificateA.verify(x509CertificateA.getPublicKey());
                        return arrayList;
                    } catch (GeneralSecurityException unused) {
                    }
                }
                z = true;
            } else {
                Iterator it = arrayDeque.iterator();
                v4.d.l(it, "queue.iterator()");
                while (true) {
                    if (!it.hasNext()) {
                        if (z) {
                            return arrayList;
                        }
                        throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + x509Certificate);
                    }
                    Object next = it.next();
                    if (next == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                    }
                    X509Certificate x509Certificate2 = (X509Certificate) next;
                    if (!(!v4.d.c(x509Certificate.getIssuerDN(), x509Certificate2.getSubjectDN()))) {
                        try {
                            x509Certificate.verify(x509Certificate2.getPublicKey());
                            it.remove();
                            arrayList.add(x509Certificate2);
                            break;
                        } catch (GeneralSecurityException unused2) {
                        }
                    }
                }
            }
        }
        throw new SSLPeerUnverifiedException("Certificate chain too long: " + arrayList);
    }
}
