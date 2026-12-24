package w7;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class k extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f10468s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ o f10469t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ v7.f f10470u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Object f10471v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(o oVar, v7.f fVar, Object obj, c7.e eVar) {
        super(2, eVar);
        this.f10469t = oVar;
        this.f10470u = fVar;
        this.f10471v = obj;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new k(this.f10469t, this.f10470u, this.f10471v, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((k) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f10468s;
        if (i9 == 0) {
            c6.w(obj);
            i7.f fVar = this.f10469t.f10485w;
            this.f10468s = 1;
            if (fVar.invoke(this.f10470u, this.f10471v, this) == aVar) {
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
