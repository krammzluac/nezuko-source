package l0;

import java.util.ArrayList;
import q.t0;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {
    public b(int i9, m mVar) {
        i7.c cVar;
        synchronized (o.f6211b) {
            try {
                ArrayList arrayList = o.f6216g;
                int i10 = 1;
                ArrayList arrayListT0 = arrayList.isEmpty() ^ true ? z6.o.T0(arrayList) : null;
                if (arrayListT0 != null) {
                    cVar = (i7.c) (arrayListT0.size() == 1 ? arrayListT0.get(0) : null);
                    if (cVar == null) {
                        cVar = new p.c(i10, arrayListT0);
                    }
                } else {
                    cVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        super(i9, mVar, null, cVar);
    }

    @Override // l0.c, l0.i
    public final void c() {
        synchronized (o.f6211b) {
            int i9 = this.f6187d;
            if (i9 >= 0) {
                o.s(i9);
                this.f6187d = -1;
            }
        }
    }

    @Override // l0.c, l0.i
    public final void j(i iVar) {
        v4.d.m(iVar, "snapshot");
        w.a();
        throw null;
    }

    @Override // l0.c, l0.i
    public final void k(i iVar) {
        v4.d.m(iVar, "snapshot");
        w.a();
        throw null;
    }

    @Override // l0.c, l0.i
    public final void l() {
        o.a();
    }

    @Override // l0.c, l0.i
    public final i r(i7.c cVar) {
        return (i) o.f(new t0(new t0(cVar, 2), 3));
    }

    @Override // l0.c
    public final q4.a t() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot".toString());
    }

    @Override // l0.c
    public final c z(i7.c cVar, i7.c cVar2) {
        return (c) ((i) o.f(new t0(new a(cVar, cVar2, 0), 3)));
    }
}
