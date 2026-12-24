package s;

/* JADX INFO: loaded from: classes.dex */
public final class z extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public a0 f8342s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public s7.y f8343t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public p f8344u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public /* synthetic */ Object f8345v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ a0 f8346w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f8347x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(a0 a0Var, c7.e eVar) {
        super(eVar);
        this.f8346w = a0Var;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f8345v = obj;
        this.f8347x |= Integer.MIN_VALUE;
        return this.f8346w.c(null, null, this);
    }
}
