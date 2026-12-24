package e8;

import a8.b0;
import a8.r;
import androidx.recyclerview.widget.p0;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import z6.q;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f4285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f4287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f4288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a8.a f4289e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q6.c f4290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a8.d f4291g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a8.m f4292h;

    public o(a8.a aVar, q6.c cVar, i iVar, a8.m mVar) {
        v4.d.m(aVar, "address");
        v4.d.m(cVar, "routeDatabase");
        v4.d.m(iVar, "call");
        v4.d.m(mVar, "eventListener");
        this.f4289e = aVar;
        this.f4290f = cVar;
        this.f4291g = iVar;
        this.f4292h = mVar;
        q qVar = q.f11103s;
        this.f4285a = qVar;
        this.f4287c = qVar;
        this.f4288d = new ArrayList();
        Proxy proxy = aVar.f378j;
        r rVar = aVar.f369a;
        v.o oVar = new v.o(this, proxy, rVar, 7);
        v4.d.m(rVar, "url");
        List listA = oVar.a();
        this.f4285a = listA;
        this.f4286b = 0;
        v4.d.m(listA, "proxies");
    }

    public final boolean a() {
        return (this.f4286b < this.f4285a.size()) || (this.f4288d.isEmpty() ^ true);
    }

    public final p0 b() {
        String hostName;
        int port;
        boolean zContains;
        String str;
        if (!a()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (this.f4286b < this.f4285a.size()) {
            boolean z = this.f4286b < this.f4285a.size();
            a8.a aVar = this.f4289e;
            if (!z) {
                throw new SocketException("No route to " + aVar.f369a.f473e + "; exhausted proxy configurations: " + this.f4285a);
            }
            List list = this.f4285a;
            int i9 = this.f4286b;
            this.f4286b = i9 + 1;
            Proxy proxy = (Proxy) list.get(i9);
            ArrayList arrayList2 = new ArrayList();
            this.f4287c = arrayList2;
            if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                r rVar = aVar.f369a;
                hostName = rVar.f473e;
                port = rVar.f474f;
            } else {
                SocketAddress socketAddressAddress = proxy.address();
                if (!(socketAddressAddress instanceof InetSocketAddress)) {
                    throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass()).toString());
                }
                InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                v4.d.m(inetSocketAddress, "$this$socketHost");
                InetAddress address = inetSocketAddress.getAddress();
                if (address != null) {
                    hostName = address.getHostAddress();
                    str = "address.hostAddress";
                } else {
                    hostName = inetSocketAddress.getHostName();
                    str = "hostName";
                }
                v4.d.l(hostName, str);
                port = inetSocketAddress.getPort();
            }
            if (1 > port || 65535 < port) {
                throw new SocketException("No route to " + hostName + ':' + port + "; port is out of range");
            }
            if (proxy.type() == Proxy.Type.SOCKS) {
                arrayList2.add(InetSocketAddress.createUnresolved(hostName, port));
            } else {
                this.f4292h.getClass();
                v4.d.m(this.f4291g, "call");
                v4.d.m(hostName, "domainName");
                List listF = ((a8.m) aVar.f372d).f(hostName);
                if (listF.isEmpty()) {
                    throw new UnknownHostException(aVar.f372d + " returned no addresses for " + hostName);
                }
                Iterator it = listF.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new InetSocketAddress((InetAddress) it.next(), port));
                }
            }
            Iterator it2 = this.f4287c.iterator();
            while (it2.hasNext()) {
                b0 b0Var = new b0(this.f4289e, proxy, (InetSocketAddress) it2.next());
                q6.c cVar = this.f4290f;
                synchronized (cVar) {
                    zContains = cVar.f7458a.contains(b0Var);
                }
                if (zContains) {
                    this.f4288d.add(b0Var);
                } else {
                    arrayList.add(b0Var);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            z6.m.A0(this.f4288d, arrayList);
            this.f4288d.clear();
        }
        p0 p0Var = new p0();
        p0Var.f1840t = arrayList;
        return p0Var;
    }
}
