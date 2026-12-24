package e1;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class x implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f4161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f4163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i7.c f4164f;

    public x(int i9, int i10, y yVar, Map map, i7.c cVar) {
        this.f4162d = i9;
        this.f4163e = yVar;
        this.f4164f = cVar;
        this.f4159a = i9;
        this.f4160b = i10;
        this.f4161c = map;
    }

    @Override // e1.w
    public final int a() {
        return this.f4159a;
    }

    @Override // e1.w
    public final int b() {
        return this.f4160b;
    }

    @Override // e1.w
    public final Map c() {
        return this.f4161c;
    }

    @Override // e1.w
    public final void d() {
        g0 g0Var = h0.f4103a;
        y yVar = this.f4163e;
        w1.i layoutDirection = yVar.getLayoutDirection();
        g1.q0 q0Var = yVar instanceof g1.q0 ? (g1.q0) yVar : null;
        int i9 = h0.f4105c;
        w1.i iVar = h0.f4104b;
        h0.f4105c = this.f4162d;
        h0.f4104b = layoutDirection;
        boolean zG = g0.g(q0Var);
        this.f4164f.invoke(g0Var);
        if (q0Var != null) {
            q0Var.f4580x = zG;
        }
        h0.f4105c = i9;
        h0.f4104b = iVar;
    }
}
