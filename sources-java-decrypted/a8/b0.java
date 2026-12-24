package a8;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Proxy f382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InetSocketAddress f383c;

    public b0(a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        v4.d.m(aVar, "address");
        v4.d.m(inetSocketAddress, "socketAddress");
        this.f381a = aVar;
        this.f382b = proxy;
        this.f383c = inetSocketAddress;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b0) {
            b0 b0Var = (b0) obj;
            if (v4.d.c(b0Var.f381a, this.f381a) && v4.d.c(b0Var.f382b, this.f382b) && v4.d.c(b0Var.f383c, this.f383c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f383c.hashCode() + ((this.f382b.hashCode() + ((this.f381a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Route{" + this.f383c + '}';
    }
}
