package w7;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class n extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f10481s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f10482t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ o f10483u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ v7.f f10484v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, v7.f fVar, c7.e eVar) {
        super(2, eVar);
        this.f10483u = oVar;
        this.f10484v = fVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        n nVar = new n(this.f10483u, this.f10484v, eVar);
        nVar.f10482t = obj;
        return nVar;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((n) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f10481s;
        if (i9 == 0) {
            c6.w(obj);
            s7.y yVar = (s7.y) this.f10482t;
            j7.s sVar = new j7.s();
            o oVar = this.f10483u;
            v7.e eVar = oVar.f10467v;
            m mVar = new m(sVar, yVar, oVar, this.f10484v);
            this.f10481s = 1;
            if (eVar.c(mVar, this) == aVar) {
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
