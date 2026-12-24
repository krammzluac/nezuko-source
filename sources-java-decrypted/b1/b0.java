package b1;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object f2149s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ c0 f2150t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f2151u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(c0 c0Var, c7.e eVar) {
        super(eVar);
        this.f2150t = c0Var;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f2149s = obj;
        this.f2151u |= Integer.MIN_VALUE;
        return this.f2150t.i(0L, null, this);
    }
}
