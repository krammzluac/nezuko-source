package a0;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f27s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ p f28t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ c f29u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ t.o f30v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(p pVar, c cVar, t.o oVar, c7.e eVar) {
        super(2, eVar);
        this.f28t = pVar;
        this.f29u = cVar;
        this.f30v = oVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new b(this.f28t, this.f29u, this.f30v, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f27s;
        t.o oVar = this.f30v;
        c cVar = this.f29u;
        try {
            if (i9 == 0) {
                c6.w(obj);
                p pVar = this.f28t;
                this.f27s = 1;
                if (pVar.a(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6.w(obj);
            }
            cVar.f35f.remove(oVar);
            return y6.l.f10897a;
        } catch (Throwable th) {
            cVar.f35f.remove(oVar);
            throw th;
        }
    }
}
