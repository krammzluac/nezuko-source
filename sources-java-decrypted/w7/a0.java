package w7;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f10445s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f10446t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ v7.f f10447u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(v7.f fVar, c7.e eVar) {
        super(2, eVar);
        this.f10447u = fVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        a0 a0Var = new a0(this.f10447u, eVar);
        a0Var.f10446t = obj;
        return a0Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((a0) create(obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f10445s;
        if (i9 == 0) {
            c6.w(obj);
            Object obj2 = this.f10446t;
            this.f10445s = 1;
            if (this.f10447u.e(obj2, this) == aVar) {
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
