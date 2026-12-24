package v7;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object f9331s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ a0.f f9332t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f9333u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(a0.f fVar, c7.e eVar) {
        super(eVar);
        this.f9332t = fVar;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f9331s = obj;
        this.f9333u |= Integer.MIN_VALUE;
        return this.f9332t.c(0, this);
    }
}
