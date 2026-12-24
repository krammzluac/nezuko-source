package a0;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class g extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f50s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f51t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ t.l f52u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ t f53v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(t.l lVar, t tVar, c7.e eVar) {
        super(2, eVar);
        this.f52u = lVar;
        this.f53v = tVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        g gVar = new g(this.f52u, this.f53v, eVar);
        gVar.f51t = obj;
        return gVar;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f50s;
        if (i9 == 0) {
            c6.w(obj);
            s7.y yVar = (s7.y) this.f51t;
            v7.b0 b0Var = ((t.m) this.f52u).f8701a;
            f fVar = new f(this.f53v, 0, yVar);
            this.f50s = 1;
            b0Var.getClass();
            if (v7.b0.m(b0Var, fVar, this) == aVar) {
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
