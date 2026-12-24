package k3;

/* JADX INFO: loaded from: classes.dex */
public final class o extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ j7.o f6019s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ j7.o f6020t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ a0 f6021u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ boolean f6022v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ z6.j f6023w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(j7.o oVar, j7.o oVar2, a0 a0Var, boolean z, z6.j jVar) {
        super(1);
        this.f6019s = oVar;
        this.f6020t = oVar2;
        this.f6021u = a0Var;
        this.f6022v = z;
        this.f6023w = jVar;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        k kVar = (k) obj;
        v4.d.m(kVar, "entry");
        this.f6019s.f5711s = true;
        this.f6020t.f5711s = true;
        this.f6021u.j(kVar, this.f6022v, this.f6023w);
        return y6.l.f10897a;
    }
}
