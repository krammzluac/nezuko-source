package c7;

import java.io.Serializable;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class d implements j, Serializable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final j f2740s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final h f2741t;

    public d(h hVar, j jVar) {
        v4.d.m(jVar, "left");
        v4.d.m(hVar, "element");
        this.f2740s = jVar;
        this.f2741t = hVar;
    }

    @Override // c7.j
    public final j H(j jVar) {
        return c6.u(this, jVar);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                dVar.getClass();
                int i9 = 2;
                d dVar2 = dVar;
                int i10 = 2;
                while (true) {
                    j jVar = dVar2.f2740s;
                    dVar2 = jVar instanceof d ? (d) jVar : null;
                    if (dVar2 == null) {
                        break;
                    }
                    i10++;
                }
                d dVar3 = this;
                while (true) {
                    j jVar2 = dVar3.f2740s;
                    dVar3 = jVar2 instanceof d ? (d) jVar2 : null;
                    if (dVar3 == null) {
                        break;
                    }
                    i9++;
                }
                if (i10 == i9) {
                    d dVar4 = this;
                    while (true) {
                        h hVar = dVar4.f2741t;
                        if (!v4.d.c(dVar.f(hVar.getKey()), hVar)) {
                            break;
                        }
                        j jVar3 = dVar4.f2740s;
                        if (jVar3 instanceof d) {
                            dVar4 = (d) jVar3;
                        } else {
                            v4.d.k(jVar3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                            h hVar2 = (h) jVar3;
                            if (v4.d.c(dVar.f(hVar2.getKey()), hVar2)) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // c7.j
    public final h f(i iVar) {
        v4.d.m(iVar, "key");
        d dVar = this;
        while (true) {
            h hVarF = dVar.f2741t.f(iVar);
            if (hVarF != null) {
                return hVarF;
            }
            j jVar = dVar.f2740s;
            if (!(jVar instanceof d)) {
                return jVar.f(iVar);
            }
            dVar = (d) jVar;
        }
    }

    public final int hashCode() {
        return this.f2741t.hashCode() + this.f2740s.hashCode();
    }

    @Override // c7.j
    public final j q(i iVar) {
        v4.d.m(iVar, "key");
        h hVar = this.f2741t;
        h hVarF = hVar.f(iVar);
        j jVar = this.f2740s;
        if (hVarF != null) {
            return jVar;
        }
        j jVarQ = jVar.q(iVar);
        if (jVarQ == jVar) {
            return this;
        }
        return jVarQ == k.f2744s ? hVar : new d(hVar, jVarQ);
    }

    public final String toString() {
        return "[" + ((String) y("", c.f2737t)) + ']';
    }

    @Override // c7.j
    public final Object y(Object obj, i7.e eVar) {
        return eVar.invoke(this.f2740s.y(obj, eVar), this.f2741t);
    }
}
