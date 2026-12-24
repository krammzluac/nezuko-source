package r;

import c0.n2;

/* JADX INFO: loaded from: classes.dex */
public final class x extends j7.i implements i7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7751s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f7752t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f7753u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x(Object obj, int i9, Object obj2) {
        super(0);
        this.f7751s = i9;
        this.f7752t = obj;
        this.f7753u = obj2;
    }

    public final Boolean a() {
        int i9 = this.f7751s;
        Object obj = this.f7752t;
        Object obj2 = this.f7753u;
        switch (i9) {
            case 0:
                return Boolean.valueOf(((Boolean) ((n2) ((c0.j1) obj)).getValue()).booleanValue() || ((Boolean) ((i7.a) obj2).invoke()).booleanValue());
            default:
                ((q0.l) obj2).a(q0.f.f7347w);
                return Boolean.valueOf(((Boolean) ((n2) ((c0.j1) obj)).getValue()).booleanValue());
        }
    }

    @Override // i7.a
    public final Object invoke() {
        y6.l lVar = y6.l.f10897a;
        switch (this.f7751s) {
            case 0:
                return a();
            case 1:
                return a();
            case 2:
                r0.d dVar = (r0.d) this.f7752t;
                if (dVar != null) {
                    return dVar;
                }
                e1.l lVarE = ((v.i) this.f7753u).e();
                if (lVarE == null) {
                    return null;
                }
                return q4.a.g(r0.c.f7783b, q4.a.G0(lVarE.v()));
            case 3:
                m56invoke();
                return lVar;
            case 4:
                m56invoke();
                return lVar;
            case 5:
                m56invoke();
                return lVar;
            case 6:
                m56invoke();
                return lVar;
            case 7:
                m56invoke();
                return lVar;
            default:
                m56invoke();
                return lVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(q0.l lVar, c0.j1 j1Var) {
        super(0);
        this.f7751s = 1;
        this.f7753u = lVar;
        this.f7752t = j1Var;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m56invoke() {
        int i9 = this.f7751s;
        Object obj = this.f7752t;
        Object obj2 = this.f7753u;
        switch (i9) {
            case 3:
                a2.a.v(obj2);
                throw null;
            case 4:
                d0.c cVar = (d0.c) obj;
                c0.n0 n0Var = (c0.n0) obj2;
                int i10 = cVar.f3795s;
                for (int i11 = 0; i11 < i10; i11++) {
                    ((c0.j0) n0Var).w(cVar.get(i11));
                }
                return;
            case 5:
                j6.d.h(((l0.z) obj).f6250e, (i7.a) obj2);
                return;
            case 6:
                ((j7.s) obj).f5715s = ((q0.q) obj2).n();
                return;
            case 7:
                p0.d dVar = (p0.d) ((n0.m) obj);
                g1.e eVar = (g1.e) obj2;
                dVar.getClass();
                v4.d.m(eVar, "params");
                p0.b bVar = dVar.f7004s;
                bVar.getClass();
                bVar.f7002s = eVar;
                bVar.f7003t = null;
                dVar.f7005t.invoke(bVar);
                if (bVar.f7003t == null) {
                    throw new IllegalStateException("DrawResult not defined, did you forget to call onDraw?".toString());
                }
                return;
            default:
                s0.b0 b0Var = g1.c1.R;
                ((g1.c1) obj).g0((s0.p) obj2);
                return;
        }
    }
}
