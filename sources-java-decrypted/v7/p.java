package v7;

/* JADX INFO: loaded from: classes.dex */
public final class p extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public q f9367s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f9368t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f9369u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ q f9370v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Object f9371w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, c7.e eVar) {
        super(eVar);
        this.f9370v = qVar;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f9368t = obj;
        this.f9369u |= Integer.MIN_VALUE;
        return this.f9370v.e(null, this);
    }
}
