package r;

import c0.s2;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class y extends e7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7761s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ s.t0 f7762t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ long f7763u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ boolean f7764v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ t.m f7765w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ c0.j1 f7766x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ s2 f7767y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(boolean z, t.m mVar, c0.j1 j1Var, s2 s2Var, c7.e eVar) {
        super(3, eVar);
        this.f7764v = z;
        this.f7765w = mVar;
        this.f7766x = j1Var;
        this.f7767y = s2Var;
    }

    @Override // i7.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j5 = ((r0.c) obj2).f7787a;
        y yVar = new y(this.f7764v, this.f7765w, this.f7766x, this.f7767y, (c7.e) obj3);
        yVar.f7762t = (s.t0) obj;
        yVar.f7763u = j5;
        return yVar.invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f7761s;
        y6.l lVar = y6.l.f10897a;
        if (i9 == 0) {
            c6.w(obj);
            s.t0 t0Var = this.f7762t;
            long j5 = this.f7763u;
            if (this.f7764v) {
                t.m mVar = this.f7765w;
                c0.j1 j1Var = this.f7766x;
                s2 s2Var = this.f7767y;
                this.f7761s = 1;
                Object objH = j7.v.h(new i0(t0Var, j5, mVar, j1Var, s2Var, null), this);
                if (objH != aVar) {
                    objH = lVar;
                }
                if (objH == aVar) {
                    return aVar;
                }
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
