package c0;

/* JADX INFO: loaded from: classes.dex */
public final class q extends j7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ i7.a f2585s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ d f2586t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f2587u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(i7.a aVar, d dVar, int i9) {
        super(3);
        this.f2585s = aVar;
        this.f2586t = dVar;
        this.f2587u = i9;
    }

    @Override // i7.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        e eVar = (e) obj;
        l2 l2Var = (l2) obj2;
        v4.d.m(eVar, "applier");
        v4.d.m(l2Var, "slots");
        v4.d.m((i0) obj3, "<anonymous parameter 2>");
        Object objInvoke = this.f2585s.invoke();
        d dVar = this.f2586t;
        v4.d.m(dVar, "anchor");
        l2Var.N(l2Var.c(dVar), objInvoke);
        eVar.f(this.f2587u, objInvoke);
        eVar.c(objInvoke);
        return y6.l.f10897a;
    }
}
