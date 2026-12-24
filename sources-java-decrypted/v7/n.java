package v7;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class n extends e7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f9355s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ f f9356t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f9357u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ i7.e f9358v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(i7.e eVar, c7.e eVar2) {
        super(3, eVar2);
        this.f9358v = eVar;
    }

    @Override // i7.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        n nVar = new n(this.f9358v, (c7.e) obj3);
        nVar.f9356t = (f) obj;
        nVar.f9357u = obj2;
        return nVar.invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        f fVar;
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f9355s;
        if (i9 != 0) {
            if (i9 == 1) {
                fVar = this.f9356t;
                c6.w(obj);
            } else {
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6.w(obj);
            }
            return y6.l.f10897a;
        }
        c6.w(obj);
        fVar = this.f9356t;
        Object obj2 = this.f9357u;
        this.f9356t = fVar;
        this.f9355s = 1;
        obj = this.f9358v.invoke(obj2, this);
        if (obj == aVar) {
            return aVar;
        }
        this.f9356t = null;
        this.f9355s = 2;
        if (fVar.e(obj, this) == aVar) {
            return aVar;
        }
        return y6.l.f10897a;
    }
}
