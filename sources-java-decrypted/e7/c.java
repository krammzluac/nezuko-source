package e7;

import c7.j;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s7.u;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends a {
    private final j _context;
    private transient c7.e intercepted;

    public c(c7.e eVar) {
        this(eVar, eVar != null ? eVar.getContext() : null);
    }

    @Override // c7.e
    public j getContext() {
        j jVar = this._context;
        v4.d.j(jVar);
        return jVar;
    }

    public final c7.e intercepted() {
        c7.e hVar = this.intercepted;
        if (hVar == null) {
            c7.g gVar = (c7.g) getContext().f(c7.f.f2742s);
            hVar = gVar != null ? new x7.h((u) gVar, this) : this;
            this.intercepted = hVar;
        }
        return hVar;
    }

    @Override // e7.a
    public void releaseIntercepted() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        c7.e eVar = this.intercepted;
        if (eVar != null && eVar != this) {
            c7.h hVarF = getContext().f(c7.f.f2742s);
            v4.d.j(hVarF);
            x7.h hVar = (x7.h) eVar;
            do {
                atomicReferenceFieldUpdater = x7.h.z;
            } while (atomicReferenceFieldUpdater.get(hVar) == x7.a.f10637d);
            Object obj = atomicReferenceFieldUpdater.get(hVar);
            s7.h hVar2 = obj instanceof s7.h ? (s7.h) obj : null;
            if (hVar2 != null) {
                hVar2.l();
            }
        }
        this.intercepted = b.f4213s;
    }

    public c(c7.e eVar, j jVar) {
        super(eVar);
        this._context = jVar;
    }
}
