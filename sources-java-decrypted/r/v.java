package r;

/* JADX INFO: loaded from: classes.dex */
public final class v extends j7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ boolean f7735s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ String f7736t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ i1.c f7737u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ i7.a f7738v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(boolean z, String str, i1.c cVar, i7.a aVar) {
        super(3);
        this.f7735s = z;
        this.f7736t = str;
        this.f7737u = cVar;
        this.f7738v = aVar;
    }

    @Override // i7.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj3).intValue();
        v4.d.m((n0.o) obj, "$this$composed");
        c0.d0 d0Var = (c0.d0) ((c0.m) obj2);
        d0Var.U(-756081143);
        n0.l lVar = n0.l.f6638s;
        n1 n1Var = (n1) d0Var.k(q1.f7696a);
        d0Var.U(-492369756);
        Object objA = d0Var.A();
        if (objA == c0.l.f2533s) {
            objA = new t.m();
            d0Var.e0(objA);
        }
        d0Var.q(false);
        t.m mVar = (t.m) objA;
        boolean z = this.f7735s;
        String str = this.f7736t;
        i1.c cVar = this.f7737u;
        v4.d.m(mVar, "interactionSource");
        i7.a aVar = this.f7738v;
        v4.d.m(aVar, "onClick");
        n0.o oVarM = j7.h.m(lVar, androidx.compose.ui.platform.t.M, new b0(n1Var, mVar, cVar, str, aVar, z));
        d0Var.q(false);
        return oVarM;
    }
}
