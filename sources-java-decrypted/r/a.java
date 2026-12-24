package r;

/* JADX INFO: loaded from: classes.dex */
public final class a extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public e f7484s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f7485t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f7486u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ e f7487v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f7488w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(e eVar, c7.e eVar2) {
        super(eVar2);
        this.f7487v = eVar;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f7486u = obj;
        this.f7488w |= Integer.MIN_VALUE;
        return this.f7487v.a(0L, null, this);
    }
}
