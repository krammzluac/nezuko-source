package i8;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import j8.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public final class a extends n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f5233d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f5234c;

    static {
        f5233d = j6.d.g() && Build.VERSION.SDK_INT >= 29;
    }

    public a() {
        o[] oVarArr = new o[4];
        oVarArr[0] = (!j6.d.g() || Build.VERSION.SDK_INT < 29) ? null : new j8.b();
        oVarArr[1] = new j8.n(j8.g.f5723f);
        oVarArr[2] = new j8.n(j8.l.f5730a);
        oVarArr[3] = new j8.n(j8.i.f5729a);
        ArrayList arrayListI = z6.k.I(oVarArr);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListI) {
            if (((o) obj).c()) {
                arrayList.add(obj);
            }
        }
        this.f5234c = arrayList;
    }

    @Override // i8.n
    public final s4.h b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        j8.c cVar = x509TrustManagerExtensions != null ? new j8.c(x509TrustManager, x509TrustManagerExtensions) : null;
        return cVar != null ? cVar : new l8.a(c(x509TrustManager));
    }

    @Override // i8.n
    public final void d(SSLSocket sSLSocket, String str, List list) {
        Object next;
        v4.d.m(list, "protocols");
        Iterator it = this.f5234c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((o) next).a(sSLSocket));
        o oVar = (o) next;
        if (oVar != null) {
            oVar.d(sSLSocket, str, list);
        }
    }

    @Override // i8.n
    public final String f(SSLSocket sSLSocket) {
        Object next;
        Iterator it = this.f5234c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((o) next).a(sSLSocket));
        o oVar = (o) next;
        if (oVar != null) {
            return oVar.b(sSLSocket);
        }
        return null;
    }

    @Override // i8.n
    public final boolean h(String str) {
        v4.d.m(str, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }
}
