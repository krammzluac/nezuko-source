package l6;

import x4.h;
import y3.z;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f6356a;

    public d(z zVar) {
        this.f6356a = zVar;
    }

    public final boolean a(m6.a aVar) {
        m6.c cVar = m6.c.f6541u;
        m6.c cVar2 = aVar.f6530b;
        if (cVar2 != cVar && cVar2 != m6.c.f6542v && cVar2 != m6.c.f6543w) {
            return false;
        }
        z zVar = this.f6356a;
        String str = aVar.f6529a;
        h hVar = (h) zVar.f10818t;
        synchronized (hVar.f10581a) {
            try {
                if (!hVar.f10583c) {
                    hVar.f10583c = true;
                    hVar.f10584d = str;
                    hVar.f10582b.d(hVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }
}
