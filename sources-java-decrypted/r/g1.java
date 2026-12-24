package r;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class g1 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7579s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ boolean f7580t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ c0.j1 f7581u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ t.m f7582v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(boolean z, c0.j1 j1Var, t.m mVar, c7.e eVar) {
        super(2, eVar);
        this.f7580t = z;
        this.f7581u = j1Var;
        this.f7582v = mVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new g1(this.f7580t, this.f7581u, this.f7582v, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((g1) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f7579s;
        if (i9 == 0) {
            c6.w(obj);
            if (!this.f7580t) {
                this.f7579s = 1;
                if (y0.b(this.f7582v, this.f7581u, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w(obj);
        }
        return y6.l.f10897a;
    }
}
