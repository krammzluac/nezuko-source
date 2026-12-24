package s;

/* JADX INFO: loaded from: classes.dex */
public final class o1 extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public p1 f8193s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f8194t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f8195u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ p1 f8196v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f8197w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(p1 p1Var, c7.e eVar) {
        super(eVar);
        this.f8196v = p1Var;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f8195u = obj;
        this.f8197w |= Integer.MIN_VALUE;
        return this.f8196v.f(0L, 0L, this);
    }
}
