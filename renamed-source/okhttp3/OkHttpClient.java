// [reconstructed] Original obfuscated name: a8.u
// [reconstructed] Recovered name: okhttp3.OkHttpClient (confidence: Tinggi)
// [reconstructed] Evidence: field dispatcher/proxySelector/socketFactory/sslSocketFactory/trustManager/interceptors/timeout; string `Null interceptor:`, `certificateChainCleaner == null`; `new u()` di UpdateService
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package okhttp3;

import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public final class OkHttpClient implements Cloneable {
    public static final List R = b8.c.j(v.HTTP_2, v.HTTP_1_1);
    public static final List S = b8.c.j(i.f432e, i.f433f);
    public final boolean A;
    public final k B;
    public final l C;
    public final ProxySelector D;
    public final b E;
    public final SocketFactory F;
    public final SSLSocketFactory G;
    public final X509TrustManager H;
    public final List I;
    public final List J;
    public final HostnameVerifier K;
    public final f L;
    public final recovered.s4.ComposeUnitParcelFirebase M;
    public final int N;
    public final int O;
    public final int P;
    public final q6.c Q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final recovered.f6.Okhttp3DispatcherBucketTercampur f482s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final recovered.y3.GMSFirebasePRDownloaderDB f483t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final List f484u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final List f485v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final b8.a f486w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f487x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final b f488y;
    public final boolean z;

    public u() throws NoSuchAlgorithmException, KeyStoreException {
        recovered.f6.Okhttp3DispatcherBucketTercampur bVar = new recovered.f6.Okhttp3DispatcherBucketTercampur();
        recovered.y3.GMSFirebasePRDownloaderDB zVar = new recovered.y3.GMSFirebasePRDownloaderDB(24);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        byte[] bArr = b8.c.f2346a;
        b8.a aVar = new b8.a();
        m mVar = b.f380a;
        m mVar2 = k.f451b;
        m mVar3 = l.f452c;
        SocketFactory socketFactory = SocketFactory.getDefault();
        recovered.v4.DiDalamnyaXLong.l(socketFactory, "SocketFactory.getDefault()");
        List list = S;
        List list2 = R;
        l8.c cVar = l8.c.f6365a;
        f fVar = f.f405c;
        this.f482s = bVar;
        this.f483t = zVar;
        this.f484u = b8.c.u(arrayList);
        this.f485v = b8.c.u(arrayList2);
        this.f486w = aVar;
        this.f487x = true;
        this.f488y = mVar;
        this.z = true;
        this.A = true;
        this.B = mVar2;
        this.C = mVar3;
        ProxySelector proxySelector = ProxySelector.getDefault();
        this.D = proxySelector == null ? k8.a.f6129a : proxySelector;
        this.E = mVar;
        this.F = socketFactory;
        this.I = list;
        this.J = list2;
        this.K = cVar;
        this.N = 10000;
        this.O = 10000;
        this.P = 10000;
        this.Q = new q6.c(1);
        List list3 = list;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator it = list3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    this.G = null;
                    this.M = null;
                    this.H = null;
                    this.L = f.f405c;
                    break;
                }
                if (((i) it.next()).f434a) {
                    okhttp3.internal.platform.Platform nVar = okhttp3.internal.platform.Platform.f5268a;
                    X509TrustManager x509TrustManagerM = okhttp3.internal.platform.Platform.f5268a.m();
                    this.H = x509TrustManagerM;
                    okhttp3.internal.platform.Platform nVar2 = okhttp3.internal.platform.Platform.f5268a;
                    recovered.v4.DiDalamnyaXLong.j(x509TrustManagerM);
                    this.G = nVar2.l(x509TrustManagerM);
                    recovered.s4.ComposeUnitParcelFirebase hVarB = okhttp3.internal.platform.Platform.f5268a.b(x509TrustManagerM);
                    this.M = hVarB;
                    recovered.v4.DiDalamnyaXLong.j(hVarB);
                    this.L = recovered.v4.DiDalamnyaXLong.c(fVar.f407b, hVarB) ? fVar : new f(fVar.f406a, hVarB);
                    break;
                }
            }
        } else {
            this.G = null;
            this.M = null;
            this.H = null;
            this.L = f.f405c;
            break;
        }
        List list4 = this.f484u;
        if (list4 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        }
        if (!(!list4.contains(null))) {
            throw new IllegalStateException(("Null interceptor: " + list4).toString());
        }
        List list5 = this.f485v;
        if (list5 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        }
        if (!(!list5.contains(null))) {
            throw new IllegalStateException(("Null network interceptor: " + list5).toString());
        }
        List list6 = this.I;
        boolean z = list6 instanceof Collection;
        X509TrustManager x509TrustManager = this.H;
        recovered.s4.ComposeUnitParcelFirebase hVar = this.M;
        SSLSocketFactory sSLSocketFactory = this.G;
        if (!z || !list6.isEmpty()) {
            Iterator it2 = list6.iterator();
            while (it2.hasNext()) {
                if (((i) it2.next()).f434a) {
                    if (sSLSocketFactory == null) {
                        throw new IllegalStateException("sslSocketFactory == null".toString());
                    }
                    if (hVar == null) {
                        throw new IllegalStateException("certificateChainCleaner == null".toString());
                    }
                    if (x509TrustManager == null) {
                        throw new IllegalStateException("x509TrustManager == null".toString());
                    }
                    return;
                }
            }
        }
        if (!(sSLSocketFactory == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (hVar != null) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (x509TrustManager != null) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!recovered.v4.DiDalamnyaXLong.c(this.L, f.f405c)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    public final Object clone() {
        return super.clone();
    }
}
