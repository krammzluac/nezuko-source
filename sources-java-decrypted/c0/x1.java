package c0;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class x1 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2657s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f2658t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ i7.f f2659u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ h1 f2660v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(i7.f fVar, h1 h1Var, c7.e eVar) {
        super(2, eVar);
        this.f2659u = fVar;
        this.f2660v = h1Var;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        x1 x1Var = new x1(this.f2659u, this.f2660v, eVar);
        x1Var.f2658t = obj;
        return x1Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((x1) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f2657s;
        if (i9 == 0) {
            c6.w(obj);
            s7.y yVar = (s7.y) this.f2658t;
            this.f2657s = 1;
            if (this.f2659u.invoke(yVar, this.f2660v, this) == aVar) {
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
