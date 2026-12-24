package i8;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import j.h3;
import j8.o;
import j8.p;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public final class c extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f5237e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f5238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h3 f5239d;

    static {
        boolean z = false;
        if (j6.d.g() && Build.VERSION.SDK_INT < 30) {
            z = true;
        }
        f5237e = z;
    }

    public c() throws NoSuchMethodException {
        p pVar;
        Method method;
        Method method2;
        o[] oVarArr = new o[4];
        Method method3 = null;
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketImpl"));
            Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketFactoryImpl"));
            Class.forName("com.android.org.conscrypt".concat(".SSLParametersImpl"));
            pVar = new p(cls);
        } catch (Exception e9) {
            n.f5268a.getClass();
            n.i("unable to load android socket classes", 5, e9);
            pVar = null;
        }
        oVarArr[0] = pVar;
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
        this.f5238c = arrayList;
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls2.getMethod("get", new Class[0]);
            method2 = cls2.getMethod("open", String.class);
            method = cls2.getMethod("warnIfOpen", new Class[0]);
            method3 = method4;
        } catch (Exception unused) {
            method = null;
            method2 = null;
        }
        this.f5239d = new h3(method3, method2, method);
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
    public final l8.d c(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            v4.d.l(declaredMethod, "method");
            declaredMethod.setAccessible(true);
            return new b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.c(x509TrustManager);
        }
    }

    @Override // i8.n
    public final void d(SSLSocket sSLSocket, String str, List list) {
        Object next;
        v4.d.m(list, "protocols");
        Iterator it = this.f5238c.iterator();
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
    public final void e(Socket socket, InetSocketAddress inetSocketAddress, int i9) throws IOException {
        v4.d.m(inetSocketAddress, "address");
        try {
            socket.connect(inetSocketAddress, i9);
        } catch (ClassCastException e9) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e9;
            }
            throw new IOException("Exception in connect", e9);
        }
    }

    @Override // i8.n
    public final String f(SSLSocket sSLSocket) {
        Object next;
        Iterator it = this.f5238c.iterator();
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
    public final Object g() {
        h3 h3Var = this.f5239d;
        h3Var.getClass();
        Method method = h3Var.f5367a;
        if (method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(null, new Object[0]);
            Method method2 = h3Var.f5368b;
            v4.d.j(method2);
            method2.invoke(objInvoke, "response.body().close()");
            return objInvoke;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // i8.n
    public final boolean h(String str) {
        v4.d.m(str, "hostname");
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 24) {
            return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
        }
        if (i9 < 23) {
            return true;
        }
        NetworkSecurityPolicy networkSecurityPolicy = NetworkSecurityPolicy.getInstance();
        v4.d.l(networkSecurityPolicy, "NetworkSecurityPolicy.getInstance()");
        return networkSecurityPolicy.isCleartextTrafficPermitted();
    }

    @Override // i8.n
    public final void j(Object obj, String str) {
        v4.d.m(str, "message");
        h3 h3Var = this.f5239d;
        h3Var.getClass();
        if (obj != null) {
            try {
                Method method = h3Var.f5369c;
                v4.d.j(method);
                method.invoke(obj, new Object[0]);
                return;
            } catch (Exception unused) {
            }
        }
        n.i(str, 5, null);
    }
}
