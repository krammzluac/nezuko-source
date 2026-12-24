package s;

/* JADX INFO: loaded from: classes.dex */
public final class x extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public a0 f8301s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public s7.y f8302t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f8303u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ a0 f8304v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f8305w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(a0 a0Var, c7.e eVar) {
        super(eVar);
        this.f8304v = a0Var;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f8303u = obj;
        this.f8305w |= Integer.MIN_VALUE;
        return this.f8304v.a(null, this);
    }
}
