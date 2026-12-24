package l0;

/* JADX INFO: loaded from: classes.dex */
public final class r extends f0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e0.d f6221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6222d;

    public r(e0.d dVar) {
        v4.d.m(dVar, "list");
        this.f6221c = dVar;
    }

    @Override // l0.f0
    public final void a(f0 f0Var) {
        v4.d.m(f0Var, "value");
        synchronized (t.f6224a) {
            this.f6221c = ((r) f0Var).f6221c;
            this.f6222d = ((r) f0Var).f6222d;
        }
    }

    @Override // l0.f0
    public final f0 b() {
        return new r(this.f6221c);
    }

    public final void c(e0.d dVar) {
        v4.d.m(dVar, "<set-?>");
        this.f6221c = dVar;
    }
}
