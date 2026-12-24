package g1;

/* JADX INFO: loaded from: classes.dex */
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0.z f4544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f4545b = g.L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f4546c = g.M;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f4547d = g.H;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f4548e = g.I;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f4549f = g.J;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f4550g = g.K;

    public l1(androidx.compose.ui.platform.s sVar) {
        this.f4544a = new l0.z(sVar);
    }

    public final void a(k1 k1Var, i7.c cVar, i7.a aVar) {
        Object obj;
        l0.y yVar;
        v4.d.m(k1Var, "target");
        v4.d.m(cVar, "onChanged");
        l0.z zVar = this.f4544a;
        zVar.getClass();
        synchronized (zVar.f6251f) {
            d0.h hVar = zVar.f6251f;
            int i9 = hVar.f3809u;
            if (i9 <= 0) {
                obj = null;
                break;
            }
            Object[] objArr = hVar.f3807s;
            int i10 = 0;
            while (true) {
                obj = objArr[i10];
                if (((l0.y) obj).f6234a == cVar) {
                    break;
                }
                i10++;
                if (i10 >= i9) {
                    obj = null;
                    break;
                }
            }
            yVar = (l0.y) obj;
            if (yVar == null) {
                j7.v.e(1, cVar);
                yVar = new l0.y(cVar);
                hVar.b(yVar);
            }
        }
        boolean z = zVar.f6253h;
        l0.y yVar2 = zVar.f6254i;
        try {
            zVar.f6253h = false;
            zVar.f6254i = yVar;
            Object obj2 = yVar.f6235b;
            d0.a aVar2 = yVar.f6236c;
            int i11 = yVar.f6237d;
            yVar.f6235b = k1Var;
            yVar.f6236c = (d0.a) yVar.f6239f.c(k1Var);
            if (yVar.f6237d == -1) {
                yVar.f6237d = l0.o.i().d();
            }
            c0.e0.A(yVar.f6241h, yVar.f6242i, new r.x(zVar, 5, aVar));
            Object obj3 = yVar.f6235b;
            v4.d.j(obj3);
            l0.y.a(yVar, obj3);
            yVar.f6235b = obj2;
            yVar.f6236c = aVar2;
            yVar.f6237d = i11;
        } finally {
            zVar.f6254i = yVar2;
            zVar.f6253h = z;
        }
    }
}
