package s;

/* JADX INFO: loaded from: classes.dex */
public final class y extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public a0 f8324s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public s7.y f8325t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public o f8326u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public t.b f8327v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public /* synthetic */ Object f8328w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ a0 f8329x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f8330y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(a0 a0Var, c7.e eVar) {
        super(eVar);
        this.f8329x = a0Var;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f8328w = obj;
        this.f8330y |= Integer.MIN_VALUE;
        return this.f8329x.b(null, null, this);
    }
}
