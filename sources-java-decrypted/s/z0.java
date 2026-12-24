package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class z0 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8348s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f8349t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ a1 f8350u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ i7.e f8351v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(a1 a1Var, i7.e eVar, c7.e eVar2) {
        super(2, eVar2);
        this.f8350u = a1Var;
        this.f8351v = eVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        z0 z0Var = new z0(this.f8350u, this.f8351v, eVar);
        z0Var.f8349t = obj;
        return z0Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((z0) create((d1) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f8348s;
        if (i9 == 0) {
            c6.w(obj);
            d1 d1Var = (d1) this.f8349t;
            a1 a1Var = this.f8350u;
            a1Var.getClass();
            v4.d.m(d1Var, "<set-?>");
            a1Var.f8012b = d1Var;
            this.f8348s = 1;
            if (this.f8351v.invoke(a1Var, this) == aVar) {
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
