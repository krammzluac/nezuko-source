package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class j1 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8134s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f8135t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ y0 f8136u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ c0.s2 f8137v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(y0 y0Var, c0.s2 s2Var, c7.e eVar) {
        super(2, eVar);
        this.f8136u = y0Var;
        this.f8137v = s2Var;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        j1 j1Var = new j1(this.f8136u, this.f8137v, eVar);
        j1Var.f8135t = obj;
        return j1Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((j1) create((b1.w) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f8134s;
        if (i9 == 0) {
            c6.w(obj);
            b1.w wVar = (b1.w) this.f8135t;
            i1 i1Var = new i1(this.f8136u, this.f8137v, null);
            this.f8134s = 1;
            if (((b1.d0) wVar).i(i1Var, this) == aVar) {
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
