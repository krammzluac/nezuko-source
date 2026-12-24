package v7;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object f9297s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ c f9298t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f9299u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, c7.e eVar) {
        super(eVar);
        this.f9298t = cVar;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f9297s = obj;
        this.f9299u |= Integer.MIN_VALUE;
        return this.f9298t.e(null, this);
    }
}
