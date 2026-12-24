package s;

/* JADX INFO: loaded from: classes.dex */
public final class v1 extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public x1 f8281s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f8282t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ x1 f8283u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f8284v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(x1 x1Var, c7.e eVar) {
        super(eVar);
        this.f8283u = x1Var;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f8282t = obj;
        this.f8284v |= Integer.MIN_VALUE;
        return this.f8283u.c(0L, this);
    }
}
