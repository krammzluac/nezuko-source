package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class k2 extends e7.h implements i7.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f8151t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f8152u;

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        k2 k2Var = new k2(eVar);
        k2Var.f8152u = obj;
        return k2Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((k2) create((b1.c0) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f8151t;
        if (i9 == 0) {
            c6.w(obj);
            b1.c0 c0Var = (b1.c0) this.f8152u;
            this.f8151t = 1;
            obj = w2.d(c0Var, b1.j.f2202t, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w(obj);
        }
        return obj;
    }
}
