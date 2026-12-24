package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8043s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f8044t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ f f8045u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ s7.x0 f8046v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, s7.x0 x0Var, c7.e eVar) {
        super(2, eVar);
        this.f8045u = fVar;
        this.f8046v = x0Var;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        d dVar = new d(this.f8045u, this.f8046v, eVar);
        dVar.f8044t = obj;
        return dVar;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((d) create((d1) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f8043s;
        if (i9 == 0) {
            c6.w(obj);
            d1 d1Var = (d1) this.f8044t;
            f fVar = this.f8045u;
            fVar.D.f8341d = f.d(fVar);
            p.v vVar = new p.v(fVar, d1Var, this.f8046v, 3);
            r.j0 j0Var = new r.j0(1, fVar);
            this.f8043s = 1;
            if (fVar.D.a(vVar, j0Var, this) == aVar) {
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
