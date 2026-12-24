package r;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class i1 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7608s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ c0.j1 f7609t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ t.m f7610u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(t.m mVar, c0.j1 j1Var, c7.e eVar) {
        super(2, eVar);
        this.f7609t = j1Var;
        this.f7610u = mVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new i1(this.f7610u, this.f7609t, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((i1) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f7608s;
        if (i9 == 0) {
            c6.w(obj);
            this.f7608s = 1;
            if (y0.b(this.f7610u, this.f7609t, this) == aVar) {
                return aVar;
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
