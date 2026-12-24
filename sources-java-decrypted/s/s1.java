package s;

/* JADX INFO: loaded from: classes.dex */
public final class s1 extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public j7.r f8228s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f8229t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ x1 f8230u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f8231v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(x1 x1Var, c7.e eVar) {
        super(eVar);
        this.f8230u = x1Var;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f8229t = obj;
        this.f8231v |= Integer.MIN_VALUE;
        return this.f8230u.b(0L, this);
    }
}
