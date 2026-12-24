package r;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class h1 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7592s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ t.m f7593t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ c0.j1 f7594u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(t.m mVar, c0.j1 j1Var, c7.e eVar) {
        super(2, eVar);
        this.f7593t = mVar;
        this.f7594u = j1Var;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new h1(this.f7593t, this.f7594u, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((h1) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f7592s;
        if (i9 == 0) {
            c6.w(obj);
            this.f7592s = 1;
            if (y0.a(this.f7593t, this.f7594u, this) == aVar) {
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
