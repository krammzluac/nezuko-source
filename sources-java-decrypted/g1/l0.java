package g1;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends j7.i implements i7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f4541s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ p0 f4542t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ long f4543u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l0(p0 p0Var, long j5, int i9) {
        super(0);
        this.f4541s = i9;
        this.f4542t = p0Var;
        this.f4543u = j5;
    }

    @Override // i7.a
    public final /* bridge */ /* synthetic */ Object invoke() {
        y6.l lVar = y6.l.f10897a;
        switch (this.f4541s) {
            case 0:
                m54invoke();
                break;
            case 1:
                m54invoke();
                break;
            default:
                m54invoke();
                break;
        }
        return lVar;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m54invoke() {
        int i9 = this.f4541s;
        long j5 = this.f4543u;
        p0 p0Var = this.f4542t;
        switch (i9) {
            case 0:
                r0 r0Var = p0Var.a().I;
                v4.d.j(r0Var);
                e1.h0.b(r0Var, j5, 0.0f);
                break;
            case 1:
                r0 r0Var2 = p0Var.a().I;
                v4.d.j(r0Var2);
                r0Var2.a(j5);
                break;
            default:
                p0Var.a().a(j5);
                break;
        }
    }
}
