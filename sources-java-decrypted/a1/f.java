package a1;

/* JADX INFO: loaded from: classes.dex */
public final class f extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public g f127s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f128t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f129u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ g f130v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f131w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, c7.e eVar) {
        super(eVar);
        this.f130v = gVar;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f129u = obj;
        this.f131w |= Integer.MIN_VALUE;
        return this.f130v.d(0L, this);
    }
}
