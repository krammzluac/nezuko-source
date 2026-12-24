package j8;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: loaded from: classes.dex */
public final class j implements m {
    @Override // j8.m
    public final boolean a(SSLSocket sSLSocket) {
        boolean z = i8.h.f5248d;
        return i8.f.b() && Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // j8.m
    public final o b(SSLSocket sSLSocket) {
        return new l();
    }
}
