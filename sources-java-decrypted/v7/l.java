package v7;

/* JADX INFO: loaded from: classes.dex */
public final class l extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public m f9344s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Object f9345t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f9346u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ m f9347v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f9348w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, c7.e eVar) {
        super(eVar);
        this.f9347v = mVar;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f9346u = obj;
        this.f9348w |= Integer.MIN_VALUE;
        return this.f9347v.e(null, this);
    }
}
