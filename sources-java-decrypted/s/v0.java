package s;

/* JADX INFO: loaded from: classes.dex */
public final class v0 extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public x0 f8277s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f8278t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ x0 f8279u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f8280v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(x0 x0Var, c7.e eVar) {
        super(eVar);
        this.f8279u = x0Var;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f8278t = obj;
        this.f8280v |= Integer.MIN_VALUE;
        return this.f8279u.b(this);
    }
}
