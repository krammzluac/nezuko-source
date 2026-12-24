package p;

import c0.j1;
import c0.q2;
import q.c1;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class g extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f6914s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ c1 f6915t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ j1 f6916u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(c1 c1Var, j1 j1Var, c7.e eVar) {
        super(2, eVar);
        this.f6915t = c1Var;
        this.f6916u = j1Var;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new g(this.f6915t, this.f6916u, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f6914s;
        if (i9 == 0) {
            c6.w(obj);
            v7.g gVar = new v7.g(new q2(new e(this.f6915t, 0), null));
            f fVar = new f(0, this.f6916u);
            this.f6914s = 1;
            if (gVar.c(fVar, this) == aVar) {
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
