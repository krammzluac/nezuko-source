package s;

/* JADX INFO: loaded from: classes.dex */
public final class u0 extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object f8254s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ x0 f8255t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f8256u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(x0 x0Var, c7.e eVar) {
        super(eVar);
        this.f8255t = x0Var;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f8254s = obj;
        this.f8256u |= Integer.MIN_VALUE;
        return this.f8255t.a(this);
    }
}
