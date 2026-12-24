package x1;

/* JADX INFO: loaded from: classes.dex */
public final class f extends i8.d {
    @Override // i8.d
    public final void S(g gVar, g gVar2) {
        gVar.f10560b = gVar2;
    }

    @Override // i8.d
    public final void T(g gVar, Thread thread) {
        gVar.f10559a = thread;
    }

    @Override // i8.d
    public final boolean i(h hVar, d dVar, d dVar2) {
        synchronized (hVar) {
            try {
                if (hVar.f10566t != dVar) {
                    return false;
                }
                hVar.f10566t = dVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // i8.d
    public final boolean j(h hVar, Object obj, Object obj2) {
        synchronized (hVar) {
            try {
                if (hVar.f10565s != obj) {
                    return false;
                }
                hVar.f10565s = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // i8.d
    public final boolean k(h hVar, g gVar, g gVar2) {
        synchronized (hVar) {
            try {
                if (hVar.f10567u != gVar) {
                    return false;
                }
                hVar.f10567u = gVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
