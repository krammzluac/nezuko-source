package a8;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import r.e0;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y6.i f454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c0 f455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f457d;

    public n(c0 c0Var, g gVar, List list, i7.a aVar) {
        v4.d.m(c0Var, "tlsVersion");
        v4.d.m(gVar, "cipherSuite");
        v4.d.m(list, "localCertificates");
        this.f455b = c0Var;
        this.f456c = gVar;
        this.f457d = list;
        this.f454a = v4.d.S(new e0(aVar, 4));
    }

    public final List a() {
        return (List) this.f454a.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (nVar.f455b == this.f455b && v4.d.c(nVar.f456c, this.f456c) && v4.d.c(nVar.a(), a()) && v4.d.c(nVar.f457d, this.f457d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f457d.hashCode() + ((a().hashCode() + ((this.f456c.hashCode() + ((this.f455b.hashCode() + 527) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String type;
        String type2;
        List<Certificate> listA = a();
        ArrayList arrayList = new ArrayList(r7.e.y0(listA));
        for (Certificate certificate : listA) {
            if (certificate instanceof X509Certificate) {
                type2 = ((X509Certificate) certificate).getSubjectDN().toString();
            } else {
                type2 = certificate.getType();
                v4.d.l(type2, "type");
            }
            arrayList.add(type2);
        }
        String string = arrayList.toString();
        StringBuilder sb = new StringBuilder("Handshake{tlsVersion=");
        sb.append(this.f455b);
        sb.append(" cipherSuite=");
        sb.append(this.f456c);
        sb.append(" peerCertificates=");
        sb.append(string);
        sb.append(" localCertificates=");
        List<Certificate> list = this.f457d;
        ArrayList arrayList2 = new ArrayList(r7.e.y0(list));
        for (Certificate certificate2 : list) {
            if (certificate2 instanceof X509Certificate) {
                type = ((X509Certificate) certificate2).getSubjectDN().toString();
            } else {
                type = certificate2.getType();
                v4.d.l(type, "type");
            }
            arrayList2.add(type);
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }
}
