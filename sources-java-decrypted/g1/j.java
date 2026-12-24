package g1;

import androidx.compose.ui.platform.h2;

/* JADX INFO: loaded from: classes.dex */
public final class j extends j7.i implements i7.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final j f4521t = new j(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final j f4522u = new j(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final j f4523v = new j(2);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final j f4524w = new j(3);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final j f4525x = new j(4);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f4526s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(int i9) {
        super(2);
        this.f4526s = i9;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f4526s) {
            case 0:
                m mVar = (m) obj;
                w1.b bVar = (w1.b) obj2;
                v4.d.m(mVar, "$this$null");
                v4.d.m(bVar, "it");
                i0 i0Var = (i0) mVar;
                if (!v4.d.c(i0Var.G, bVar)) {
                    i0Var.G = bVar;
                    i0Var.s();
                    i0 i0VarK = i0Var.k();
                    if (i0VarK != null) {
                        i0VarK.p();
                    }
                    i0Var.r();
                }
                break;
            case 1:
                m mVar2 = (m) obj;
                w1.i iVar = (w1.i) obj2;
                v4.d.m(mVar2, "$this$null");
                v4.d.m(iVar, "it");
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.I != iVar) {
                    i0Var2.I = iVar;
                    i0Var2.s();
                    i0 i0VarK2 = i0Var2.k();
                    if (i0VarK2 != null) {
                        i0VarK2.p();
                    }
                    i0Var2.r();
                }
                break;
            case 2:
                m mVar3 = (m) obj;
                e1.v vVar = (e1.v) obj2;
                v4.d.m(mVar3, "$this$null");
                v4.d.m(vVar, "it");
                ((i0) mVar3).L(vVar);
                break;
            case 3:
                m mVar4 = (m) obj;
                n0.o oVar = (n0.o) obj2;
                v4.d.m(mVar4, "$this$null");
                v4.d.m(oVar, "it");
                ((i0) mVar4).M(oVar);
                break;
            default:
                m mVar5 = (m) obj;
                h2 h2Var = (h2) obj2;
                v4.d.m(mVar5, "$this$null");
                v4.d.m(h2Var, "it");
                ((i0) mVar5).J = h2Var;
                break;
        }
        return lVar;
    }
}
