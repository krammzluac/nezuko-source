package w7;

/* JADX INFO: loaded from: classes.dex */
public final class l extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public m f10472s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Object f10473t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f10474u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ m f10475v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f10476w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, c7.e eVar) {
        super(eVar);
        this.f10475v = mVar;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f10474u = obj;
        this.f10476w |= Integer.MIN_VALUE;
        return this.f10475v.e(null, this);
    }
}
