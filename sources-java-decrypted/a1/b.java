package a1;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object f112s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ d f113t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f114u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, c7.e eVar) {
        super(eVar);
        this.f113t = dVar;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f112s = obj;
        this.f114u |= Integer.MIN_VALUE;
        return this.f113t.a(0L, 0L, this);
    }
}
