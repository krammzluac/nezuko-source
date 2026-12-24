package j8;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class n implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f5731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f5732b;

    public n(m mVar) {
        this.f5732b = mVar;
    }

    @Override // j8.o
    public final boolean a(SSLSocket sSLSocket) {
        return this.f5732b.a(sSLSocket);
    }

    @Override // j8.o
    public final String b(SSLSocket sSLSocket) {
        o oVarE = e(sSLSocket);
        if (oVarE != null) {
            return oVarE.b(sSLSocket);
        }
        return null;
    }

    @Override // j8.o
    public final boolean c() {
        return true;
    }

    @Override // j8.o
    public final void d(SSLSocket sSLSocket, String str, List list) {
        v4.d.m(list, "protocols");
        o oVarE = e(sSLSocket);
        if (oVarE != null) {
            oVarE.d(sSLSocket, str, list);
        }
    }

    public final synchronized o e(SSLSocket sSLSocket) {
        try {
            if (this.f5731a == null && this.f5732b.a(sSLSocket)) {
                this.f5731a = this.f5732b.b(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f5731a;
    }
}
