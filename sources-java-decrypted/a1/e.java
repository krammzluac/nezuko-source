package a1;

/* JADX INFO: loaded from: classes.dex */
public final class e extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public g f121s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f122t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f123u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public /* synthetic */ Object f124v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ g f125w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f126x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, c7.e eVar) {
        super(eVar);
        this.f125w = gVar;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f124v = obj;
        this.f126x |= Integer.MIN_VALUE;
        return this.f125w.f(0L, 0L, this);
    }
}
