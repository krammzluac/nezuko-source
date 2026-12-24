package r;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class k1 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7641s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f7642t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ s7.y f7643u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ t.m f7644v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ c0.j1 f7645w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(s7.y yVar, t.m mVar, c0.j1 j1Var, c7.e eVar) {
        super(2, eVar);
        this.f7643u = yVar;
        this.f7644v = mVar;
        this.f7645w = j1Var;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        k1 k1Var = new k1(this.f7643u, this.f7644v, this.f7645w, eVar);
        k1Var.f7642t = obj;
        return k1Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((k1) create((b1.w) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f7641s;
        if (i9 == 0) {
            c6.w(obj);
            b1.w wVar = (b1.w) this.f7642t;
            j1 j1Var = new j1(getContext(), this.f7643u, this.f7644v, this.f7645w, null);
            this.f7641s = 1;
            if (((b1.d0) wVar).i(j1Var, this) == aVar) {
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
