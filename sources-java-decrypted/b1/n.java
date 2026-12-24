package b1;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class n extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2209s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f2210t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ boolean f2211u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ o f2212v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(boolean z, o oVar, l lVar, c7.e eVar) {
        super(2, eVar);
        this.f2211u = z;
        this.f2212v = oVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        n nVar = new n(this.f2211u, this.f2212v, null, eVar);
        nVar.f2210t = obj;
        return nVar;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((n) create((w) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f2209s;
        if (i9 == 0) {
            c6.w(obj);
            w wVar = (w) this.f2210t;
            m mVar = new m(this.f2211u, this.f2212v, null, null);
            this.f2209s = 1;
            if (((d0) wVar).i(mVar, this) == aVar) {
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
