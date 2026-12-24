package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class j extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8123s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ l f8124t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f8125u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ i7.e f8126v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar, int i9, i7.e eVar, c7.e eVar2) {
        super(2, eVar2);
        this.f8124t = lVar;
        this.f8125u = i9;
        this.f8126v = eVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new j(this.f8124t, this.f8125u, this.f8126v, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((j) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f8123s;
        if (i9 == 0) {
            c6.w(obj);
            l lVar = this.f8124t;
            r.u1 u1Var = lVar.f8155c;
            k kVar = lVar.f8154b;
            int i10 = this.f8125u;
            i iVar = new i(lVar, this.f8126v, null);
            this.f8123s = 1;
            u1Var.getClass();
            if (j7.v.h(new r.t1(i10, u1Var, iVar, kVar, null), this) == aVar) {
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
