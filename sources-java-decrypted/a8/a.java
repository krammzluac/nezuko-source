package a8;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SocketFactory f373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SSLSocketFactory f374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HostnameVerifier f375g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f376h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f377i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Proxy f378j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ProxySelector f379k;

    public a(String str, int i9, l lVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, f fVar, b bVar, List list, List list2, ProxySelector proxySelector) {
        v4.d.m(str, "uriHost");
        v4.d.m(lVar, "dns");
        v4.d.m(socketFactory, "socketFactory");
        v4.d.m(bVar, "proxyAuthenticator");
        v4.d.m(list, "protocols");
        v4.d.m(list2, "connectionSpecs");
        v4.d.m(proxySelector, "proxySelector");
        this.f372d = lVar;
        this.f373e = socketFactory;
        this.f374f = sSLSocketFactory;
        this.f375g = hostnameVerifier;
        this.f376h = fVar;
        this.f377i = bVar;
        this.f378j = null;
        this.f379k = proxySelector;
        q qVar = new q();
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (r7.i.C0(str2, "http")) {
            qVar.f460a = "http";
        } else {
            if (!r7.i.C0(str2, "https")) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(str2));
            }
            qVar.f460a = "https";
        }
        String strR0 = v4.d.r0(m.g(str, 0, 0, false, 7));
        if (strR0 == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(str));
        }
        qVar.f463d = strR0;
        if (1 > i9 || 65535 < i9) {
            throw new IllegalArgumentException(a2.a.k("unexpected port: ", i9).toString());
        }
        qVar.f464e = i9;
        this.f369a = qVar.a();
        this.f370b = b8.c.u(list);
        this.f371c = b8.c.u(list2);
    }

    public final boolean a(a aVar) {
        v4.d.m(aVar, "that");
        return v4.d.c(this.f372d, aVar.f372d) && v4.d.c(this.f377i, aVar.f377i) && v4.d.c(this.f370b, aVar.f370b) && v4.d.c(this.f371c, aVar.f371c) && v4.d.c(this.f379k, aVar.f379k) && v4.d.c(this.f378j, aVar.f378j) && v4.d.c(this.f374f, aVar.f374f) && v4.d.c(this.f375g, aVar.f375g) && v4.d.c(this.f376h, aVar.f376h) && this.f369a.f474f == aVar.f369a.f474f;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (v4.d.c(this.f369a, aVar.f369a) && a(aVar)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f376h) + ((Objects.hashCode(this.f375g) + ((Objects.hashCode(this.f374f) + ((Objects.hashCode(this.f378j) + ((this.f379k.hashCode() + ((this.f371c.hashCode() + ((this.f370b.hashCode() + ((this.f377i.hashCode() + ((this.f372d.hashCode() + ((this.f369a.f477i.hashCode() + 527) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Address{");
        r rVar = this.f369a;
        sb.append(rVar.f473e);
        sb.append(':');
        sb.append(rVar.f474f);
        sb.append(", ");
        Proxy proxy = this.f378j;
        if (proxy != null) {
            str = "proxy=" + proxy;
        } else {
            str = "proxySelector=" + this.f379k;
        }
        return a2.a.q(sb, str, "}");
    }
}
