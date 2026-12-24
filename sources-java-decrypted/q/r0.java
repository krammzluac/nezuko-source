package q;

/* JADX INFO: loaded from: classes.dex */
public final class r0 extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ j7.s f7281s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f7282t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ h f7283u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ q f7284v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ m f7285w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ float f7286x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ i7.c f7287y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(j7.s sVar, Object obj, h hVar, q qVar, m mVar, float f9, i7.c cVar) {
        super(1);
        this.f7281s = sVar;
        this.f7282t = obj;
        this.f7283u = hVar;
        this.f7284v = qVar;
        this.f7285w = mVar;
        this.f7286x = f9;
        this.f7287y = cVar;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        Object obj2 = this.f7282t;
        h hVar = this.f7283u;
        k kVar = new k(obj2, hVar.d(), this.f7284v, jLongValue, hVar.e(), jLongValue, new q0(this.f7285w, 0));
        i8.d.v(kVar, jLongValue, this.f7286x, this.f7283u, this.f7285w, this.f7287y);
        this.f7281s.f5715s = kVar;
        return y6.l.f10897a;
    }
}
