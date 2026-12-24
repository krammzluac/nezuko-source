package g1;

/* JADX INFO: loaded from: classes.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n0.n f4601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d0.h f4603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d0.h f4604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x0 f4605e;

    public w0(x0 x0Var, n0.n nVar, int i9, d0.h hVar, d0.h hVar2) {
        v4.d.m(nVar, "node");
        this.f4605e = x0Var;
        this.f4601a = nVar;
        this.f4602b = i9;
        this.f4603c = hVar;
        this.f4604d = hVar2;
    }

    public final void a(int i9) {
        n0.n nVar = this.f4601a;
        n0.m mVar = (n0.m) this.f4604d.f3807s[i9];
        this.f4605e.getClass();
        n0.n nVarB = x0.b(mVar, nVar);
        this.f4601a = nVarB;
        if (!(!nVarB.B)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        nVarB.z = true;
        int i10 = this.f4602b | nVarB.f6640t;
        this.f4602b = i10;
        nVarB.f6641u = i10;
    }
}
