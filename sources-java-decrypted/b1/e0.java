package b1;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2176s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f2177t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ d0 f2178u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ i7.e f2179v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(d0 d0Var, i7.e eVar, c7.e eVar2) {
        super(2, eVar2);
        this.f2178u = d0Var;
        this.f2179v = eVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        e0 e0Var = new e0(this.f2178u, this.f2179v, eVar);
        e0Var.f2177t = obj;
        return e0Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((e0) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f2176s;
        if (i9 == 0) {
            c6.w(obj);
            s7.y yVar = (s7.y) this.f2177t;
            d0 d0Var = this.f2178u;
            d0Var.getClass();
            v4.d.m(yVar, "<set-?>");
            d0Var.A = yVar;
            this.f2176s = 1;
            if (this.f2179v.invoke(d0Var, this) == aVar) {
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
