package v7;

/* JADX INFO: loaded from: classes.dex */
public final class d implements e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final e f9310s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final i7.c f9311t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final i7.e f9312u;

    public d(e eVar) {
        j jVar = j.f9334s;
        i iVar = i.f9330s;
        this.f9310s = eVar;
        this.f9311t = jVar;
        this.f9312u = iVar;
    }

    @Override // v7.e
    public final Object c(f fVar, c7.e eVar) {
        j7.s sVar = new j7.s();
        sVar.f5715s = w7.c.f10453b;
        Object objC = this.f9310s.c(new c(this, sVar, fVar), eVar);
        return objC == d7.a.f4017s ? objC : y6.l.f10897a;
    }
}
