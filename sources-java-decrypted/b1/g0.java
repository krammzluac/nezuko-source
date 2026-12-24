package b1;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2193s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f2194t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ d0 f2195u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ i7.e f2196v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(d0 d0Var, i7.e eVar, c7.e eVar2) {
        super(2, eVar2);
        this.f2195u = d0Var;
        this.f2196v = eVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        g0 g0Var = new g0(this.f2195u, this.f2196v, eVar);
        g0Var.f2194t = obj;
        return g0Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((g0) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f2193s;
        if (i9 == 0) {
            c6.w(obj);
            s7.y yVar = (s7.y) this.f2194t;
            d0 d0Var = this.f2195u;
            d0Var.getClass();
            v4.d.m(yVar, "<set-?>");
            d0Var.A = yVar;
            this.f2193s = 1;
            if (this.f2196v.invoke(d0Var, this) == aVar) {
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
