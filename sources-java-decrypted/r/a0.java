package r;

import c0.n2;
import c0.s2;
import s.w2;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7489s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f7490t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ c0.j1 f7491u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ boolean f7492v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ t.m f7493w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ c0.j1 f7494x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ s2 f7495y;
    public final /* synthetic */ s2 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(c0.j1 j1Var, boolean z, t.m mVar, c0.j1 j1Var2, s2 s2Var, s2 s2Var2, c7.e eVar) {
        super(2, eVar);
        this.f7491u = j1Var;
        this.f7492v = z;
        this.f7493w = mVar;
        this.f7494x = j1Var2;
        this.f7495y = s2Var;
        this.z = s2Var2;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        a0 a0Var = new a0(this.f7491u, this.f7492v, this.f7493w, this.f7494x, this.f7495y, this.z, eVar);
        a0Var.f7490t = obj;
        return a0Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((a0) create((b1.w) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f7489s;
        y6.l lVar = y6.l.f10897a;
        if (i9 == 0) {
            c6.w(obj);
            b1.d0 d0Var = (b1.d0) ((b1.w) this.f7490t);
            e1.l lVar2 = d0Var.f2163s;
            long jV = lVar2 != null ? lVar2.v() : 0L;
            long jC = a6.b.c(((int) (jV >> 32)) / 2, ((int) (jV & 4294967295L)) / 2);
            int i10 = w1.g.f9610c;
            ((n2) this.f7491u).a(new r0.c(s7.z.f((int) (jC >> 32), (int) (jC & 4294967295L))));
            y yVar = new y(this.f7492v, this.f7493w, this.f7494x, this.f7495y, null);
            z zVar = new z(this.f7492v, this.z);
            this.f7489s = 1;
            s.e0 e0Var = w2.f8300a;
            Object objH = j7.v.h(new s.g2(d0Var, yVar, zVar, new s.x0(d0Var), null), this);
            if (objH != aVar) {
                objH = lVar;
            }
            if (objH == aVar) {
                return aVar;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w(obj);
        }
        return lVar;
    }
}
