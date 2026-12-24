package v;

/* JADX INFO: loaded from: classes.dex */
public final class g extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public r0.d f9064s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Object[] f9065t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f9066u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f9067v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public /* synthetic */ Object f9068w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ h f9069x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f9070y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, c7.e eVar) {
        super(eVar);
        this.f9069x = hVar;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f9068w = obj;
        this.f9070y |= Integer.MIN_VALUE;
        return this.f9069x.a(null, this);
    }
}
