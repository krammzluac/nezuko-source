package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class c1 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8034s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f8035t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ float f8036u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ q.l f8037v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ j7.p f8038w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(float f9, q.l lVar, j7.p pVar, c7.e eVar) {
        super(2, eVar);
        this.f8036u = f9;
        this.f8037v = lVar;
        this.f8038w = pVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        c1 c1Var = new c1(this.f8036u, this.f8037v, this.f8038w, eVar);
        c1Var.f8035t = obj;
        return c1Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((c1) create((d1) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f8034s;
        y6.l lVar = y6.l.f10897a;
        int i10 = 1;
        if (i9 == 0) {
            c6.w(obj);
            d1 d1Var = (d1) this.f8035t;
            q.l lVar2 = this.f8037v;
            c0 c0Var = new c0(this.f8038w, i10, d1Var);
            this.f8034s = 1;
            q.g1 g1Var = q.h1.f7191a;
            Float f9 = new Float(0.0f);
            Float f10 = new Float(this.f8036u);
            q.q qVarO = (q.q) g1Var.f7187a.invoke(new Float(0.0f));
            if (qVarO == null) {
                qVarO = i8.d.O((q.q) g1Var.f7187a.invoke(f9));
            }
            Object objC = i8.d.c(new q.m(g1Var, f9, qVarO, 56), new q.u0(lVar2, g1Var, f9, f10, qVarO), Long.MIN_VALUE, new q.n0(c0Var, 0, g1Var), this);
            if (objC != aVar) {
                objC = lVar;
            }
            if (objC != aVar) {
                objC = lVar;
            }
            if (objC == aVar) {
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
