package a0;

/* JADX INFO: loaded from: classes.dex */
public final class i extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public p f58s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f59t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ p f60u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f61v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(p pVar, c7.e eVar) {
        super(eVar);
        this.f60u = pVar;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f59t = obj;
        this.f61v |= Integer.MIN_VALUE;
        return this.f60u.a(this);
    }
}
