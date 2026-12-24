// [reconstructed] Original obfuscated name: i8.n
// [reconstructed] Recovered name: okhttp3.internal.platform.Platform (confidence: Tinggi)
// [reconstructed] Evidence: string `Conscrypt`, `OpenJSSE`, `org.eclipse.jetty.alpn.ALPN`, `No System TLS:`; singleton `n.f5268a`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package okhttp3.internal.platform;

import okhttp3.OkHttpClient;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public class Platform {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile n f5268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Logger f5269b;

    /* JADX WARN: Code duplicated, block: B:27:0x0078 A[PHI: r1
      0x0078: PHI (r1v3 okhttp3.internal.platform.Platform) = (r1v1 okhttp3.internal.platform.Platform), (r1v4 okhttp3.internal.platform.Platform) binds: [B:67:0x016c, B:26:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00da  */
    /* JADX WARN: Code duplicated, block: B:48:0x00de  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:63:0x0110  */
    /* JADX WARN: Code duplicated, block: B:69:0x0170  */
    static {
        Provider provider;
        Provider provider2;
        n nVar;
        String property;
        n jVar = null;
        if (j6.d.g()) {
            for (Map.Entry entry : j8.d.f5720b.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                Logger logger = Logger.getLogger(str);
                if (j8.d.f5719a.add(logger)) {
                    recovered.v4.DiDalamnyaXLong.l(logger, "logger");
                    loggeandroidx.compose.foundation.BorderStrokeetUseParentHandlers(false);
                    loggeandroidx.compose.foundation.BorderStrokeetLevel(Log.isLoggable(str2, 3) ? Level.FINE : Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING);
                    logger.addHandler(j8.e.f5721a);
                }
            }
            nVar = a.f5233d ? new a() : null;
            if (nVar == null) {
                jVar = c.f5237e ? new c() : null;
                recovered.v4.DiDalamnyaXLong.j(jVar);
                nVar = jVar;
            }
        } else {
            Provider provider3 = Security.getProviders()[0];
            recovered.v4.DiDalamnyaXLong.l(provider3, "Security.getProviders()[0]");
            if (recovered.v4.DiDalamnyaXLong.c("Conscrypt", provider3.getName())) {
                nVar = h.f5248d ? new h() : null;
                if (nVar == null) {
                    provider = Security.getProviders()[0];
                    recovered.v4.DiDalamnyaXLong.l(provider, "Security.getProviders()[0]");
                    if (recovered.v4.DiDalamnyaXLong.c("BC", provider.getName())) {
                        if (e.f5245d) {
                            nVar = new e();
                        } else {
                            nVar = null;
                        }
                        if (nVar == null) {
                            provider2 = Security.getProviders()[0];
                            recovered.v4.DiDalamnyaXLong.l(provider2, "Security.getProviders()[0]");
                            if (recovered.v4.DiDalamnyaXLong.c("OpenJSSE", provider2.getName())) {
                                if (m.f5266d) {
                                    nVar = new m();
                                } else {
                                    nVar = null;
                                }
                                if (nVar == null) {
                                    if (k.f5258c) {
                                        nVar = new k();
                                    } else {
                                        nVar = null;
                                    }
                                    if (nVar == null) {
                                        property = System.getProperty("java.specification.version", "unknown");
                                        recovered.v4.DiDalamnyaXLong.l(property, "jvmVersion");
                                        if (Integer.parseInt(property) < 9) {
                                            Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                            Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                            Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                            Class<?> cls4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                            Method method = cls.getMethod("put", SSLSocket.class, cls2);
                                            Method method2 = cls.getMethod("get", SSLSocket.class);
                                            Method method3 = cls.getMethod("remove", SSLSocket.class);
                                            recovered.v4.DiDalamnyaXLong.l(method, "putMethod");
                                            recovered.v4.DiDalamnyaXLong.l(method2, "getMethod");
                                            recovered.v4.DiDalamnyaXLong.l(method3, "removeMethod");
                                            recovered.v4.DiDalamnyaXLong.l(cls3, "clientProviderClass");
                                            recovered.v4.DiDalamnyaXLong.l(cls4, "serverProviderClass");
                                            jVar = new j(method, method2, method3, cls3, cls4);
                                        }
                                        if (jVar != null) {
                                            nVar = jVar;
                                        } else {
                                            nVar = new Platform();
                                        }
                                    }
                                }
                            } else {
                                if (k.f5258c) {
                                    nVar = new k();
                                } else {
                                    nVar = null;
                                }
                                if (nVar == null) {
                                    property = System.getProperty("java.specification.version", "unknown");
                                    recovered.v4.DiDalamnyaXLong.l(property, "jvmVersion");
                                    if (Integer.parseInt(property) < 9) {
                                        Class<?> cls5 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                        Class<?> cls6 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                        Class<?> cls7 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                        Class<?> cls8 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                        Method method4 = cls5.getMethod("put", SSLSocket.class, cls6);
                                        Method method5 = cls5.getMethod("get", SSLSocket.class);
                                        Method method6 = cls5.getMethod("remove", SSLSocket.class);
                                        recovered.v4.DiDalamnyaXLong.l(method4, "putMethod");
                                        recovered.v4.DiDalamnyaXLong.l(method5, "getMethod");
                                        recovered.v4.DiDalamnyaXLong.l(method6, "removeMethod");
                                        recovered.v4.DiDalamnyaXLong.l(cls7, "clientProviderClass");
                                        recovered.v4.DiDalamnyaXLong.l(cls8, "serverProviderClass");
                                        jVar = new j(method4, method5, method6, cls7, cls8);
                                    }
                                    if (jVar != null) {
                                        nVar = jVar;
                                    } else {
                                        nVar = new Platform();
                                    }
                                }
                            }
                        }
                    } else {
                        provider2 = Security.getProviders()[0];
                        recovered.v4.DiDalamnyaXLong.l(provider2, "Security.getProviders()[0]");
                        if (recovered.v4.DiDalamnyaXLong.c("OpenJSSE", provider2.getName())) {
                            if (k.f5258c) {
                                nVar = new k();
                            } else {
                                nVar = null;
                            }
                            if (nVar == null) {
                                property = System.getProperty("java.specification.version", "unknown");
                                recovered.v4.DiDalamnyaXLong.l(property, "jvmVersion");
                                if (Integer.parseInt(property) < 9) {
                                    Class<?> cls9 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                    Class<?> cls10 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                    Class<?> cls11 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                    Class<?> cls12 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                    Method method7 = cls9.getMethod("put", SSLSocket.class, cls10);
                                    Method method8 = cls9.getMethod("get", SSLSocket.class);
                                    Method method9 = cls9.getMethod("remove", SSLSocket.class);
                                    recovered.v4.DiDalamnyaXLong.l(method7, "putMethod");
                                    recovered.v4.DiDalamnyaXLong.l(method8, "getMethod");
                                    recovered.v4.DiDalamnyaXLong.l(method9, "removeMethod");
                                    recovered.v4.DiDalamnyaXLong.l(cls11, "clientProviderClass");
                                    recovered.v4.DiDalamnyaXLong.l(cls12, "serverProviderClass");
                                    jVar = new j(method7, method8, method9, cls11, cls12);
                                }
                                if (jVar != null) {
                                    nVar = jVar;
                                } else {
                                    nVar = new Platform();
                                }
                            }
                        } else {
                            if (m.f5266d) {
                                nVar = new m();
                            } else {
                                nVar = null;
                            }
                            if (nVar == null) {
                                if (k.f5258c) {
                                    nVar = new k();
                                } else {
                                    nVar = null;
                                }
                                if (nVar == null) {
                                    property = System.getProperty("java.specification.version", "unknown");
                                    recovered.v4.DiDalamnyaXLong.l(property, "jvmVersion");
                                    if (Integer.parseInt(property) < 9) {
                                        Class<?> cls13 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                        Class<?> cls14 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                        Class<?> cls15 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                        Class<?> cls16 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                        Method method10 = cls13.getMethod("put", SSLSocket.class, cls14);
                                        Method method11 = cls13.getMethod("get", SSLSocket.class);
                                        Method method12 = cls13.getMethod("remove", SSLSocket.class);
                                        recovered.v4.DiDalamnyaXLong.l(method10, "putMethod");
                                        recovered.v4.DiDalamnyaXLong.l(method11, "getMethod");
                                        recovered.v4.DiDalamnyaXLong.l(method12, "removeMethod");
                                        recovered.v4.DiDalamnyaXLong.l(cls15, "clientProviderClass");
                                        recovered.v4.DiDalamnyaXLong.l(cls16, "serverProviderClass");
                                        jVar = new j(method10, method11, method12, cls15, cls16);
                                    }
                                    if (jVar != null) {
                                        nVar = jVar;
                                    } else {
                                        nVar = new Platform();
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                provider = Security.getProviders()[0];
                recovered.v4.DiDalamnyaXLong.l(provider, "Security.getProviders()[0]");
                if (recovered.v4.DiDalamnyaXLong.c("BC", provider.getName())) {
                    provider2 = Security.getProviders()[0];
                    recovered.v4.DiDalamnyaXLong.l(provider2, "Security.getProviders()[0]");
                    if (recovered.v4.DiDalamnyaXLong.c("OpenJSSE", provider2.getName())) {
                        if (k.f5258c) {
                            nVar = new k();
                        } else {
                            nVar = null;
                        }
                        if (nVar == null) {
                            property = System.getProperty("java.specification.version", "unknown");
                            try {
                                recovered.v4.DiDalamnyaXLong.l(property, "jvmVersion");
                                if (Integer.parseInt(property) < 9) {
                                    try {
                                        Class<?> cls17 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                        Class<?> cls18 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                        Class<?> cls19 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                        Class<?> cls110 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                        Method method13 = cls17.getMethod("put", SSLSocket.class, cls18);
                                        Method method14 = cls17.getMethod("get", SSLSocket.class);
                                        Method method15 = cls17.getMethod("remove", SSLSocket.class);
                                        recovered.v4.DiDalamnyaXLong.l(method13, "putMethod");
                                        recovered.v4.DiDalamnyaXLong.l(method14, "getMethod");
                                        recovered.v4.DiDalamnyaXLong.l(method15, "removeMethod");
                                        recovered.v4.DiDalamnyaXLong.l(cls19, "clientProviderClass");
                                        recovered.v4.DiDalamnyaXLong.l(cls110, "serverProviderClass");
                                        jVar = new j(method13, method14, method15, cls19, cls110);
                                    } catch (ClassNotFoundException | NoSuchMethodException unused) {
                                    }
                                }
                            } catch (NumberFormatException unused2) {
                            }
                            if (jVar != null) {
                                nVar = jVar;
                            } else {
                                nVar = new Platform();
                            }
                        }
                    } else {
                        if (m.f5266d) {
                            nVar = new m();
                        } else {
                            nVar = null;
                        }
                        if (nVar == null) {
                            if (k.f5258c) {
                                nVar = new k();
                            } else {
                                nVar = null;
                            }
                            if (nVar == null) {
                                property = System.getProperty("java.specification.version", "unknown");
                                recovered.v4.DiDalamnyaXLong.l(property, "jvmVersion");
                                if (Integer.parseInt(property) < 9) {
                                    Class<?> cls111 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                    Class<?> cls112 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                    Class<?> cls113 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                    Class<?> cls114 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                    Method method16 = cls111.getMethod("put", SSLSocket.class, cls112);
                                    Method method17 = cls111.getMethod("get", SSLSocket.class);
                                    Method method18 = cls111.getMethod("remove", SSLSocket.class);
                                    recovered.v4.DiDalamnyaXLong.l(method16, "putMethod");
                                    recovered.v4.DiDalamnyaXLong.l(method17, "getMethod");
                                    recovered.v4.DiDalamnyaXLong.l(method18, "removeMethod");
                                    recovered.v4.DiDalamnyaXLong.l(cls113, "clientProviderClass");
                                    recovered.v4.DiDalamnyaXLong.l(cls114, "serverProviderClass");
                                    jVar = new j(method16, method17, method18, cls113, cls114);
                                }
                                if (jVar != null) {
                                    nVar = jVar;
                                } else {
                                    nVar = new Platform();
                                }
                            }
                        }
                    }
                } else {
                    if (e.f5245d) {
                        nVar = new e();
                    } else {
                        nVar = null;
                    }
                    if (nVar == null) {
                        provider2 = Security.getProviders()[0];
                        recovered.v4.DiDalamnyaXLong.l(provider2, "Security.getProviders()[0]");
                        if (recovered.v4.DiDalamnyaXLong.c("OpenJSSE", provider2.getName())) {
                            if (k.f5258c) {
                                nVar = new k();
                            } else {
                                nVar = null;
                            }
                            if (nVar == null) {
                                property = System.getProperty("java.specification.version", "unknown");
                                recovered.v4.DiDalamnyaXLong.l(property, "jvmVersion");
                                if (Integer.parseInt(property) < 9) {
                                    Class<?> cls115 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                    Class<?> cls116 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                    Class<?> cls117 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                    Class<?> cls118 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                    Method method19 = cls115.getMethod("put", SSLSocket.class, cls116);
                                    Method method110 = cls115.getMethod("get", SSLSocket.class);
                                    Method method111 = cls115.getMethod("remove", SSLSocket.class);
                                    recovered.v4.DiDalamnyaXLong.l(method19, "putMethod");
                                    recovered.v4.DiDalamnyaXLong.l(method110, "getMethod");
                                    recovered.v4.DiDalamnyaXLong.l(method111, "removeMethod");
                                    recovered.v4.DiDalamnyaXLong.l(cls117, "clientProviderClass");
                                    recovered.v4.DiDalamnyaXLong.l(cls118, "serverProviderClass");
                                    jVar = new j(method19, method110, method111, cls117, cls118);
                                }
                                if (jVar != null) {
                                    nVar = jVar;
                                } else {
                                    nVar = new Platform();
                                }
                            }
                        } else {
                            if (m.f5266d) {
                                nVar = new m();
                            } else {
                                nVar = null;
                            }
                            if (nVar == null) {
                                if (k.f5258c) {
                                    nVar = new k();
                                } else {
                                    nVar = null;
                                }
                                if (nVar == null) {
                                    property = System.getProperty("java.specification.version", "unknown");
                                    recovered.v4.DiDalamnyaXLong.l(property, "jvmVersion");
                                    if (Integer.parseInt(property) < 9) {
                                        Class<?> cls119 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                        Class<?> cls1110 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                        Class<?> cls1111 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                        Class<?> cls1112 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                        Method method112 = cls119.getMethod("put", SSLSocket.class, cls1110);
                                        Method method113 = cls119.getMethod("get", SSLSocket.class);
                                        Method method114 = cls119.getMethod("remove", SSLSocket.class);
                                        recovered.v4.DiDalamnyaXLong.l(method112, "putMethod");
                                        recovered.v4.DiDalamnyaXLong.l(method113, "getMethod");
                                        recovered.v4.DiDalamnyaXLong.l(method114, "removeMethod");
                                        recovered.v4.DiDalamnyaXLong.l(cls1111, "clientProviderClass");
                                        recovered.v4.DiDalamnyaXLong.l(cls1112, "serverProviderClass");
                                        jVar = new j(method112, method113, method114, cls1111, cls1112);
                                    }
                                    if (jVar != null) {
                                        nVar = jVar;
                                    } else {
                                        nVar = new Platform();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        f5268a = nVar;
        f5269b = Logger.getLogger(recovered.u.ArrangementStartlass.getName());
    }

    public static void i(String str, int i9, Throwable th) {
        recovered.v4.DiDalamnyaXLong.m(str, "message");
        f5269b.log(i9 == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    public void a(SSLSocket sSLSocket) {
    }

    public recovered.s4.ComposeUnitParcelFirebase b(X509TrustManager x509TrustManager) {
        return new l8.a(c(x509TrustManager));
    }

    public l8.d c(X509TrustManager x509TrustManager) {
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        recovered.v4.DiDalamnyaXLong.l(acceptedIssuers, "trustManager.acceptedIssuers");
        return new l8.b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public void d(SSLSocket sSLSocket, String str, List list) {
        recovered.v4.DiDalamnyaXLong.m(list, "protocols");
    }

    public void e(Socket socket, InetSocketAddress inetSocketAddress, int i9) throws IOException {
        recovered.v4.DiDalamnyaXLong.m(inetSocketAddress, "address");
        socket.connect(inetSocketAddress, i9);
    }

    public String f(SSLSocket sSLSocket) {
        return null;
    }

    public Object g() {
        if (f5269b.isLoggable(Level.FINE)) {
            return new Throwable("response.body().close()");
        }
        return null;
    }

    public boolean h(String str) {
        recovered.v4.DiDalamnyaXLong.m(str, "hostname");
        return true;
    }

    public void j(Object obj, String str) {
        recovered.v4.DiDalamnyaXLong.m(str, "message");
        if (obj == null) {
            str = str.concat(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        i(str, 5, (Throwable) obj);
    }

    public SSLContext k() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        recovered.v4.DiDalamnyaXLong.l(sSLContext, "SSLContext.getInstance(\"TLS\")");
        return sSLContext;
    }

    public SSLSocketFactory l(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContextK = k();
            sSLContextK.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = sSLContextK.getSocketFactory();
            recovered.v4.DiDalamnyaXLong.l(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e9) {
            throw new AssertionError("No System TLS: " + e9, e9);
        }
    }

    public X509TrustManager m() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        recovered.v4.DiDalamnyaXLong.j(trustManagers);
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                if (trustManager != null) {
                    return (X509TrustManager) trustManager;
                }
                throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
            }
        }
        String string = Arrays.toString(trustManagers);
        recovered.v4.DiDalamnyaXLong.l(string, "java.util.Arrays.toString(this)");
        throw new IllegalStateException("Unexpected default trust managers: ".concat(string).toString());
    }

    public final String toString() {
        return getClass().getSimpleName();
    }
}
