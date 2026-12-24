package v7;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f9335s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f9336t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ n0 f9337u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(n0 n0Var, c7.e eVar) {
        super(2, eVar);
        this.f9337u = n0Var;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        j0 j0Var = new j0(this.f9337u, eVar);
        j0Var.f9336t = obj;
        return j0Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        ((j0) create((f) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
        return d7.a.f4017s;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f9335s;
        int i10 = 1;
        if (i9 == 0) {
            c6.w(obj);
            a0.f fVar = new a0.f(new j7.o(), i10, (f) this.f9336t);
            this.f9335s = 1;
            if (this.f9337u.c(fVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w(obj);
        }
        throw new androidx.fragment.app.q();
    }
}
