package u;

/* JADX INFO: loaded from: classes.dex */
public final class y extends q4.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f8932n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f8933o;

    public y() {
        n0.e eVar = n0.a.z;
        this.f8932n = 0;
        this.f8933o = eVar;
    }

    @Override // q4.a
    public final int k(int i9, w1.i iVar, e1.i0 i0Var) {
        int i10 = this.f8932n;
        Object obj = this.f8933o;
        switch (i10) {
            case 0:
                v4.d.m(iVar, "layoutDirection");
                return ((n0.e) ((n0.b) obj)).a(i9, iVar);
            default:
                v4.d.m(iVar, "layoutDirection");
                return i8.d.X((1 + ((n0.f) ((n0.c) obj)).f6630a) * (i9 / 2.0f));
        }
    }

    public y(n0.f fVar) {
        this.f8932n = 1;
        this.f8933o = fVar;
    }
}
