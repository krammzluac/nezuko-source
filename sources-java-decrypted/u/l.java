package u;

/* JADX INFO: loaded from: classes.dex */
public final class l extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ e1.i0 f8890s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ e1.u f8891t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ e1.y f8892u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ int f8893v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ int f8894w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ n0.d f8895x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(e1.i0 i0Var, e1.u uVar, e1.y yVar, int i9, int i10, n0.d dVar) {
        super(1);
        this.f8890s = i0Var;
        this.f8891t = uVar;
        this.f8892u = yVar;
        this.f8893v = i9;
        this.f8894w = i10;
        this.f8895x = dVar;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        v4.d.m((e1.h0) obj, "$this$layout");
        w1.i layoutDirection = this.f8892u.getLayoutDirection();
        n nVar = o.f8911a;
        this.f8891t.n();
        e1.i0 i0Var = this.f8890s;
        e1.h0.b(i0Var, ((n0.g) this.f8895x).a(q4.a.e(i0Var.f4108s, i0Var.f4109t), q4.a.e(this.f8893v, this.f8894w), layoutDirection), 0.0f);
        return y6.l.f10897a;
    }
}
