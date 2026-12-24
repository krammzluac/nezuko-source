package r;

/* JADX INFO: loaded from: classes.dex */
public final class b1 extends j7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7510s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ i7.c f7511t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b1(i7.c cVar, int i9) {
        super(3);
        this.f7510s = i9;
        this.f7511t = cVar;
    }

    public final n0.o a(n0.o oVar, c0.m mVar) {
        s5.e eVar = c0.l.f2533s;
        int i9 = this.f7510s;
        i7.c cVar = this.f7511t;
        switch (i9) {
            case 0:
                v4.d.m(oVar, "$this$composed");
                c0.d0 d0Var = (c0.d0) mVar;
                d0Var.U(1176407768);
                d0Var.U(1157296644);
                boolean zE = d0Var.e(cVar);
                Object objA = d0Var.A();
                if (zE || objA == eVar) {
                    objA = new e1(cVar);
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                e1 e1Var = (e1) objA;
                d0Var.q(false);
                return e1Var;
            default:
                v4.d.m(oVar, "$this$composed");
                c0.d0 d0Var2 = (c0.d0) mVar;
                d0Var2.U(-1689569019);
                d0Var2.U(-492369756);
                Object objA2 = d0Var2.A();
                Object obj = objA2;
                if (objA2 == eVar) {
                    p0.b bVar = new p0.b();
                    bVar.f7002s = p0.g.f7007s;
                    d0Var2.e0(bVar);
                    obj = bVar;
                }
                d0Var2.q(false);
                n0.o oVarC = oVar.c(new p0.d((p0.b) obj, cVar));
                d0Var2.q(false);
                return oVarC;
        }
    }

    @Override // i7.f
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f7510s) {
            case 0:
                ((Number) obj3).intValue();
                break;
            default:
                ((Number) obj3).intValue();
                break;
        }
        return a((n0.o) obj, (c0.m) obj2);
    }
}
