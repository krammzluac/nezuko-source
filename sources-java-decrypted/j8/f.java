package j8;

import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class f implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f5722a = "com.google.android.gms.org.conscrypt";

    @Override // j8.m
    public final boolean a(SSLSocket sSLSocket) {
        return r7.i.U0(sSLSocket.getClass().getName(), this.f5722a + '.', false);
    }

    @Override // j8.m
    public final o b(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> superclass = cls;
        while (!v4.d.c(superclass.getSimpleName(), "OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
            }
        }
        return new g(superclass);
    }
}
