package s;

/* JADX INFO: loaded from: classes.dex */
public final class w0 extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public x0 f8292s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f8293t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ x0 f8294u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f8295v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(x0 x0Var, c7.e eVar) {
        super(eVar);
        this.f8294u = x0Var;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f8293t = obj;
        this.f8295v |= Integer.MIN_VALUE;
        return this.f8294u.c(this);
    }
}
