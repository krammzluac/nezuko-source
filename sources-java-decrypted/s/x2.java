package s;

/* JADX INFO: loaded from: classes.dex */
public final class x2 extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public y2 f8317s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public y6.a f8318t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public i7.a f8319u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f8320v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public /* synthetic */ Object f8321w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ y2 f8322x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f8323y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(y2 y2Var, c7.e eVar) {
        super(eVar);
        this.f8322x = y2Var;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f8321w = obj;
        this.f8323y |= Integer.MIN_VALUE;
        return this.f8322x.a(null, null, this);
    }
}
