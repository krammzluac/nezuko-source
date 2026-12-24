package v7;

/* JADX INFO: loaded from: classes.dex */
public final class a extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public w7.u f9286s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f9287t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ g f9288u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f9289v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, c7.e eVar) {
        super(eVar);
        this.f9288u = gVar;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f9287t = obj;
        this.f9289v |= Integer.MIN_VALUE;
        return this.f9288u.c(null, this);
    }
}
