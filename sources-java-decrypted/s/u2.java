package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class u2 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8264s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f8265t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ b1.w f8266u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ i7.f f8267v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ i7.c f8268w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ i7.c f8269x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ i7.c f8270y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(b1.w wVar, c7.e eVar, i7.c cVar, i7.c cVar2, i7.c cVar3, i7.f fVar) {
        super(2, eVar);
        this.f8266u = wVar;
        this.f8267v = fVar;
        this.f8268w = cVar;
        this.f8269x = cVar2;
        this.f8270y = cVar3;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        u2 u2Var = new u2(this.f8266u, eVar, this.f8268w, this.f8269x, this.f8270y, this.f8267v);
        u2Var.f8265t = obj;
        return u2Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((u2) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f8264s;
        if (i9 == 0) {
            c6.w(obj);
            s7.y yVar = (s7.y) this.f8265t;
            b1.w wVar = this.f8266u;
            t2 t2Var = new t2(yVar, this.f8267v, this.f8268w, this.f8269x, this.f8270y, new x0(wVar), null);
            this.f8264s = 1;
            if (s7.z.n(wVar, t2Var, this) == aVar) {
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
