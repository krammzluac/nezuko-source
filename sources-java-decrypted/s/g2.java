package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class g2 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8088s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f8089t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ b1.w f8090u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ i7.f f8091v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ i7.c f8092w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ x0 f8093x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(b1.w wVar, i7.f fVar, i7.c cVar, x0 x0Var, c7.e eVar) {
        super(2, eVar);
        this.f8090u = wVar;
        this.f8091v = fVar;
        this.f8092w = cVar;
        this.f8093x = x0Var;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        g2 g2Var = new g2(this.f8090u, this.f8091v, this.f8092w, this.f8093x, eVar);
        g2Var.f8089t = obj;
        return g2Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((g2) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f8088s;
        if (i9 == 0) {
            c6.w(obj);
            f2 f2Var = new f2((s7.y) this.f8089t, this.f8091v, this.f8092w, this.f8093x, null);
            this.f8088s = 1;
            if (s7.z.n(this.f8090u, f2Var, this) == aVar) {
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
