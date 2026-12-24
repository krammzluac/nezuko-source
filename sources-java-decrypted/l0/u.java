package l0;

/* JADX INFO: loaded from: classes.dex */
public final class u extends f0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e0.e f6225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6226d;

    public u(e0.e eVar) {
        v4.d.m(eVar, "map");
        this.f6225c = eVar;
    }

    @Override // l0.f0
    public final void a(f0 f0Var) {
        v4.d.m(f0Var, "value");
        u uVar = (u) f0Var;
        synchronized (w.f6231a) {
            this.f6225c = uVar.f6225c;
            this.f6226d = uVar.f6226d;
        }
    }

    @Override // l0.f0
    public final f0 b() {
        return new u(this.f6225c);
    }

    public final void c(g0.c cVar) {
        v4.d.m(cVar, "<set-?>");
        this.f6225c = cVar;
    }
}
