package e1;

/* JADX INFO: loaded from: classes.dex */
public final class o0 extends j7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f4130s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ p0 f4131t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o0(p0 p0Var, int i9) {
        super(2);
        this.f4130s = i9;
        this.f4131t = p0Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        y6.l lVar = y6.l.f10897a;
        int i9 = this.f4130s;
        p0 p0Var = this.f4131t;
        switch (i9) {
            case 0:
                c0.g0 g0Var = (c0.g0) obj2;
                v4.d.m((g1.i0) obj, "$this$null");
                v4.d.m(g0Var, "it");
                p0Var.a().f4147b = g0Var;
                break;
            case 1:
                g1.i0 i0Var = (g1.i0) obj;
                i7.e eVar = (i7.e) obj2;
                v4.d.m(i0Var, "$this$null");
                v4.d.m(eVar, "it");
                s sVarA = p0Var.a();
                i0Var.L(new r(sVarA, eVar, sVarA.f4157l));
                break;
            default:
                g1.i0 i0Var2 = (g1.i0) obj;
                v4.d.m(i0Var2, "$this$null");
                v4.d.m((p0) obj2, "it");
                s sVar = i0Var2.S;
                i iVar = i.f4107b;
                if (sVar == null) {
                    p0Var.getClass();
                    sVar = new s(i0Var2);
                    i0Var2.S = sVar;
                }
                p0Var.f4136a = sVar;
                p0Var.a().b();
                s sVarA2 = p0Var.a();
                if (sVarA2.f4148c != iVar) {
                    sVarA2.f4148c = iVar;
                    sVarA2.a(0);
                }
                break;
        }
        return lVar;
    }
}
