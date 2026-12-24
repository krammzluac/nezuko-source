package j8;

import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class h implements m {
    @Override // j8.m
    public final boolean a(SSLSocket sSLSocket) {
        boolean z = i8.e.f5245d;
        return i8.d.I() && (sSLSocket instanceof BCSSLSocket);
    }

    @Override // j8.m
    public final o b(SSLSocket sSLSocket) {
        return new i();
    }
}
