package n0;

/* JADX INFO: loaded from: classes.dex */
public final class i implements o {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final o f6634s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final o f6635t;

    public i(o oVar, o oVar2) {
        v4.d.m(oVar, "outer");
        v4.d.m(oVar2, "inner");
        this.f6634s = oVar;
        this.f6635t = oVar2;
    }

    @Override // n0.o
    public final /* synthetic */ o c(o oVar) {
        return a2.a.b(this, oVar);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (v4.d.c(this.f6634s, iVar.f6634s) && v4.d.c(this.f6635t, iVar.f6635t)) {
                return true;
            }
        }
        return false;
    }

    @Override // n0.o
    public final Object h(Object obj, i7.e eVar) {
        return this.f6635t.h(this.f6634s.h(obj, eVar), eVar);
    }

    public final int hashCode() {
        return (this.f6635t.hashCode() * 31) + this.f6634s.hashCode();
    }

    @Override // n0.o
    public final boolean n(i7.c cVar) {
        return this.f6634s.n(cVar) && this.f6635t.n(cVar);
    }

    public final String toString() {
        return "[" + ((String) h("", h.f6633s)) + ']';
    }
}
