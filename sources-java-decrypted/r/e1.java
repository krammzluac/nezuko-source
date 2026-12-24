package r;

/* JADX INFO: loaded from: classes.dex */
public final class e1 implements f1.d, f1.g, i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final i7.c f7555s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public i7.c f7556t;

    public e1(i7.c cVar) {
        v4.d.m(cVar, "handler");
        this.f7555s = cVar;
    }

    @Override // n0.o
    public final /* synthetic */ n0.o c(n0.o oVar) {
        return a2.a.b(this, oVar);
    }

    @Override // f1.g
    public final f1.i getKey() {
        return c1.f7522a;
    }

    @Override // f1.g
    public final Object getValue() {
        return this;
    }

    @Override // n0.o
    public final Object h(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        e1.l lVar = (e1.l) obj;
        this.f7555s.invoke(lVar);
        i7.c cVar = this.f7556t;
        if (cVar != null) {
            cVar.invoke(lVar);
        }
        return y6.l.f10897a;
    }

    @Override // f1.d
    public final void j(f1.h hVar) {
        v4.d.m(hVar, "scope");
        i7.c cVar = (i7.c) hVar.g(c1.f7522a);
        if (v4.d.c(cVar, this.f7556t)) {
            return;
        }
        this.f7556t = cVar;
    }

    @Override // n0.o
    public final /* synthetic */ boolean n(i7.c cVar) {
        return a2.a.a(this, cVar);
    }
}
