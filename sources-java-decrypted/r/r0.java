package r;

/* JADX INFO: loaded from: classes.dex */
public final class r0 extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7704s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ c0.j1 f7705t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ t.m f7706u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r0(c0.j1 j1Var, t.m mVar, int i9) {
        super(1);
        this.f7704s = i9;
        this.f7705t = j1Var;
        this.f7706u = mVar;
    }

    public final c0.v0 a(c0.w0 w0Var) {
        int i9 = this.f7704s;
        t.m mVar = this.f7706u;
        c0.j1 j1Var = this.f7705t;
        switch (i9) {
            case 0:
                v4.d.m(w0Var, "$this$DisposableEffect");
                return new q0(j1Var, mVar, 0);
            case 1:
                v4.d.m(w0Var, "$this$DisposableEffect");
                return new q0(j1Var, mVar, 1);
            default:
                v4.d.m(w0Var, "$this$DisposableEffect");
                return new q0(j1Var, mVar, 2);
        }
    }

    @Override // i7.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.f7704s) {
            case 0:
                break;
            case 1:
                break;
        }
        return a((c0.w0) obj);
    }
}
