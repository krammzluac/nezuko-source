package a0;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class z extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f109s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ a0 f110t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ q.l f111u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(a0 a0Var, q.l lVar, c7.e eVar) {
        super(2, eVar);
        this.f110t = a0Var;
        this.f111u = lVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new z(this.f110t, this.f111u, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((z) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f109s;
        if (i9 == 0) {
            c6.w(obj);
            q.c cVar = (q.c) this.f110t.f24c;
            Float f9 = new Float(0.0f);
            this.f109s = 1;
            if (q.c.b(cVar, f9, this.f111u, this) == aVar) {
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
