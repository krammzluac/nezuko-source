package v7;

/* JADX INFO: loaded from: classes.dex */
public final class x implements n0, e, w7.q {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ n0 f9393s;

    public x(p0 p0Var) {
        this.f9393s = p0Var;
    }

    @Override // v7.e
    public final Object c(f fVar, c7.e eVar) {
        return this.f9393s.c(fVar, eVar);
    }

    @Override // w7.q
    public final e d(c7.j jVar, int i9, u7.a aVar) {
        return (((i9 < 0 || i9 >= 2) && i9 != -2) || aVar != u7.a.f9017t) ? c0.d(this, jVar, i9, aVar) : this;
    }

    @Override // v7.n0
    public final Object getValue() {
        return this.f9393s.getValue();
    }
}
