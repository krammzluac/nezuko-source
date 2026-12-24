package c0;

/* JADX INFO: loaded from: classes.dex */
public final class n1 extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public o1 f2561s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public i7.c f2562t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f2563u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ o1 f2564v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f2565w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(o1 o1Var, c7.e eVar) {
        super(eVar);
        this.f2564v = o1Var;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f2563u = obj;
        this.f2565w |= Integer.MIN_VALUE;
        return this.f2564v.G(null, this);
    }
}
