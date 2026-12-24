package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class c2 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8039s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ i7.f f8040t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ x0 f8041u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ b1.q f8042v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(i7.f fVar, x0 x0Var, b1.q qVar, c7.e eVar) {
        super(2, eVar);
        this.f8040t = fVar;
        this.f8041u = x0Var;
        this.f8042v = qVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new c2(this.f8040t, this.f8041u, this.f8042v, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((c2) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f8039s;
        if (i9 == 0) {
            c6.w(obj);
            r0.c cVar = new r0.c(this.f8042v.f2216c);
            this.f8039s = 1;
            if (this.f8040t.invoke(this.f8041u, cVar, this) == aVar) {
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
