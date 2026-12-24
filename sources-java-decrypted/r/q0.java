package r;

import c0.n2;

/* JADX INFO: loaded from: classes.dex */
public final class q0 implements c0.v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0.j1 f7694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t.m f7695c;

    public /* synthetic */ q0(c0.j1 j1Var, t.m mVar, int i9) {
        this.f7693a = i9;
        this.f7694b = j1Var;
        this.f7695c = mVar;
    }

    @Override // c0.v0
    public final void a() {
        int i9 = this.f7693a;
        t.m mVar = this.f7695c;
        c0.j1 j1Var = this.f7694b;
        switch (i9) {
            case 0:
                n2 n2Var = (n2) j1Var;
                t.d dVar = (t.d) n2Var.getValue();
                if (dVar != null) {
                    t.e eVar = new t.e(dVar);
                    if (mVar != null) {
                        mVar.f8701a.b(eVar);
                    }
                    n2Var.a(null);
                }
                break;
            case 1:
                n2 n2Var2 = (n2) j1Var;
                t.h hVar = (t.h) n2Var2.getValue();
                if (hVar != null) {
                    mVar.f8701a.b(new t.i(hVar));
                    n2Var2.a(null);
                }
                break;
            default:
                n2 n2Var3 = (n2) j1Var;
                t.b bVar = (t.b) n2Var3.getValue();
                if (bVar != null) {
                    if (mVar != null) {
                        mVar.f8701a.b(new t.a(bVar));
                    }
                    n2Var3.a(null);
                }
                break;
        }
    }
}
