package p;

import q.x0;

/* JADX INFO: loaded from: classes.dex */
public final class w extends j7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6987s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ z f6988t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ a0 f6989u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(z zVar, a0 a0Var, int i9) {
        super(3);
        this.f6987s = i9;
        this.f6988t = zVar;
        this.f6989u = a0Var;
    }

    public final q.z a(x0 x0Var, c0.m mVar) {
        f0 f0Var;
        q.z zVar;
        f0 f0Var2;
        o0 o0Var;
        t tVar = t.f6975u;
        t tVar2 = t.f6974t;
        t tVar3 = t.f6973s;
        int i9 = this.f6987s;
        a0 a0Var = this.f6989u;
        z zVar2 = this.f6988t;
        switch (i9) {
            case 0:
                v4.d.m(x0Var, "$this$animateFloat");
                c0.d0 d0Var = (c0.d0) mVar;
                d0Var.U(-57153604);
                if (!x0Var.a(tVar3, tVar2) ? !x0Var.a(tVar2, tVar) || (f0Var = a0Var.f6887a.f6959a) == null || (zVar = f0Var.f6913b) == null : (f0Var2 = zVar2.f7001a.f6959a) == null || (zVar = f0Var2.f6913b) == null) {
                    zVar = y.f6997c;
                }
                d0Var.q(false);
                return zVar;
            default:
                v4.d.m(x0Var, "$this$animateFloat");
                c0.d0 d0Var2 = (c0.d0) mVar;
                d0Var2.U(-53984035);
                if (!x0Var.a(tVar3, tVar2)) {
                    if (x0Var.a(tVar2, tVar)) {
                        o0Var = a0Var.f6887a;
                    }
                    q.m0 m0Var = y.f6997c;
                    d0Var2.q(false);
                    return m0Var;
                }
                o0Var = zVar2.f7001a;
                o0Var.getClass();
                q.m0 m0Var2 = y.f6997c;
                d0Var2.q(false);
                return m0Var2;
        }
    }

    @Override // i7.f
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f6987s) {
            case 0:
                ((Number) obj3).intValue();
                break;
            default:
                ((Number) obj3).intValue();
                break;
        }
        return a((x0) obj, (c0.m) obj2);
    }
}
