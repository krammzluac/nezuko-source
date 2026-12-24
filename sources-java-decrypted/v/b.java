package v;

import e1.b0;
import g1.c1;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements f1.d, b0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final e f9059s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public e f9060t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public e1.l f9061u;

    public b(a aVar) {
        this.f9059s = aVar;
    }

    @Override // n0.o
    public final /* synthetic */ n0.o c(n0.o oVar) {
        return a2.a.b(this, oVar);
    }

    public final e1.l e() {
        e1.l lVar = this.f9061u;
        if (lVar == null || !lVar.m()) {
            return null;
        }
        return lVar;
    }

    @Override // n0.o
    public final Object h(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }

    @Override // f1.d
    public final void j(f1.h hVar) {
        v4.d.m(hVar, "scope");
        this.f9060t = (e) hVar.g(d.f9063a);
    }

    @Override // n0.o
    public final /* synthetic */ boolean n(i7.c cVar) {
        return a2.a.a(this, cVar);
    }

    @Override // e1.b0
    public final void v(c1 c1Var) {
        v4.d.m(c1Var, "coordinates");
        this.f9061u = c1Var;
    }
}
