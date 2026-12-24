package p0;

import g1.k0;
import n0.o;

/* JADX INFO: loaded from: classes.dex */
public final class d implements e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final b f7004s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final i7.c f7005t;

    public d(b bVar, i7.c cVar) {
        v4.d.m(bVar, "cacheDrawScope");
        v4.d.m(cVar, "onBuildDrawCache");
        this.f7004s = bVar;
        this.f7005t = cVar;
    }

    @Override // p0.e
    public final void a(k0 k0Var) {
        v4.d.m(k0Var, "<this>");
        f fVar = this.f7004s.f7003t;
        v4.d.j(fVar);
        fVar.f7006a.invoke(k0Var);
    }

    @Override // n0.o
    public final /* synthetic */ o c(o oVar) {
        return a2.a.b(this, oVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return v4.d.c(this.f7004s, dVar.f7004s) && v4.d.c(this.f7005t, dVar.f7005t);
    }

    @Override // n0.o
    public final Object h(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }

    public final int hashCode() {
        return this.f7005t.hashCode() + (this.f7004s.hashCode() * 31);
    }

    @Override // n0.o
    public final /* synthetic */ boolean n(i7.c cVar) {
        return a2.a.a(this, cVar);
    }

    public final String toString() {
        return "DrawContentCacheModifier(cacheDrawScope=" + this.f7004s + ", onBuildDrawCache=" + this.f7005t + ')';
    }
}
