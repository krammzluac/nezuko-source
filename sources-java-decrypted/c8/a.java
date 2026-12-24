package c8;

import a8.x;
import a8.y;
import r7.i;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final y a(y yVar) {
        if ((yVar != null ? yVar.f519y : null) == null) {
            return yVar;
        }
        x xVarB = yVar.b();
        xVarB.f506g = null;
        return xVarB.a();
    }

    public static boolean b(String str) {
        return (i.C0("Connection", str) || i.C0("Keep-Alive", str) || i.C0("Proxy-Authenticate", str) || i.C0("Proxy-Authorization", str) || i.C0("TE", str) || i.C0("Trailers", str) || i.C0("Transfer-Encoding", str) || i.C0("Upgrade", str)) ? false : true;
    }
}
