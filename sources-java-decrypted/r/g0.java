package r;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7576s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ t.m f7577t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ t.o f7578u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(t.m mVar, t.o oVar, c7.e eVar) {
        super(2, eVar);
        this.f7577t = mVar;
        this.f7578u = oVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new g0(this.f7577t, this.f7578u, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((g0) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f7576s;
        if (i9 == 0) {
            c6.w(obj);
            t.p pVar = new t.p(this.f7578u);
            this.f7576s = 1;
            if (this.f7577t.a(pVar, this) == aVar) {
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
