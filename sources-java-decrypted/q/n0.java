package q;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7253s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f7254t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f7255u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n0(Object obj, int i9, Object obj2) {
        super(1);
        this.f7253s = i9;
        this.f7254t = obj;
        this.f7255u = obj2;
    }

    public final c0.v0 a(c0.w0 w0Var) {
        int i9 = this.f7253s;
        Object obj = this.f7255u;
        Object obj2 = this.f7254t;
        switch (i9) {
            case 1:
                v4.d.m(w0Var, "$this$DisposableEffect");
                c1 c1Var = (c1) obj2;
                c1 c1Var2 = (c1) obj;
                c1Var.getClass();
                v4.d.m(c1Var2, "transition");
                c1Var.f7145i.add(c1Var2);
                return new d1(c1Var, 0, c1Var2);
            case 2:
                v4.d.m(w0Var, "$this$DisposableEffect");
                return new d1((c1) obj2, 1, (w0) obj);
            default:
                v4.d.m(w0Var, "$this$DisposableEffect");
                c1 c1Var3 = (c1) obj2;
                y0 y0Var = (y0) obj;
                c1Var3.getClass();
                v4.d.m(y0Var, "animation");
                c1Var3.f7144h.add(y0Var);
                return new d1(c1Var3, 2, y0Var);
        }
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        switch (this.f7253s) {
            case 0:
                k kVar = (k) obj;
                v4.d.m(kVar, "$this$animate");
                ((i7.e) this.f7254t).invoke(kVar.f7217e.getValue(), ((g1) this.f7255u).f7188b.invoke(kVar.f7218f));
                return y6.l.f10897a;
            case 1:
                return a((c0.w0) obj);
            case 2:
                return a((c0.w0) obj);
            default:
                return a((c0.w0) obj);
        }
    }
}
