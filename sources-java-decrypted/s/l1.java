package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class l1 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8164s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ c0.s2 f8165t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ long f8166u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(c0.s2 s2Var, long j5, c7.e eVar) {
        super(2, eVar);
        this.f8165t = s2Var;
        this.f8166u = j5;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new l1(this.f8165t, this.f8166u, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((l1) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f8164s;
        if (i9 == 0) {
            c6.w(obj);
            x1 x1Var = (x1) this.f8165t.getValue();
            this.f8164s = 1;
            if (x1Var.c(this.f8166u, this) == aVar) {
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
