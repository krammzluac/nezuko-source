package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class o2 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8198s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ x0 f8199t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(x0 x0Var, c7.e eVar) {
        super(2, eVar);
        this.f8199t = x0Var;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new o2(this.f8199t, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((o2) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f8198s;
        if (i9 == 0) {
            c6.w(obj);
            this.f8198s = 1;
            if (this.f8199t.b(this) == aVar) {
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
