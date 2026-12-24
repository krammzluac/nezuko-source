package r;

/* JADX INFO: loaded from: classes.dex */
public final class d2 extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ boolean f7531s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ boolean f7532t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ boolean f7533u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ j2 f7534v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Object f7535w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(boolean z, boolean z8, boolean z9, j2 j2Var, s7.y yVar) {
        super(1);
        this.f7531s = z;
        this.f7532t = z8;
        this.f7533u = z9;
        this.f7534v = j2Var;
        this.f7535w = yVar;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        i1.r rVar = (i1.r) obj;
        v4.d.m(rVar, "$this$semantics");
        j2 j2Var = this.f7534v;
        i1.d dVar = new i1.d(new g2(j2Var, 0), new g2(j2Var, 1), this.f7531s);
        boolean z = this.f7532t;
        if (z) {
            p7.e[] eVarArr = i1.p.f5220a;
            i1.n.f5209o.a(rVar, i1.p.f5220a[7], dVar);
        } else {
            p7.e[] eVarArr2 = i1.p.f5220a;
            i1.n.f5208n.a(rVar, i1.p.f5220a[6], dVar);
        }
        if (this.f7533u) {
            i1.f fVar = (i1.f) rVar;
            fVar.f(i1.e.f5156d, new i1.a(null, new f2((s7.y) this.f7535w, z, j2Var)));
        }
        return y6.l.f10897a;
    }
}
