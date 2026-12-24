package w7;

/* JADX INFO: loaded from: classes.dex */
public final class o extends i {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final i7.f f10485w;

    public o(i7.f fVar, v7.e eVar, c7.j jVar, int i9, u7.a aVar) {
        super(i9, jVar, aVar, eVar);
        this.f10485w = fVar;
    }

    @Override // w7.g
    public final g e(c7.j jVar, int i9, u7.a aVar) {
        return new o(this.f10485w, this.f10467v, jVar, i9, aVar);
    }

    @Override // w7.i
    public final Object g(v7.f fVar, c7.e eVar) {
        Object objH = j7.v.h(new n(this, fVar, null), eVar);
        return objH == d7.a.f4017s ? objH : y6.l.f10897a;
    }
}
