package a0;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class y extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f105s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ a0 f106t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ float f107u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ q.l f108v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(a0 a0Var, float f9, q.l lVar, c7.e eVar) {
        super(2, eVar);
        this.f106t = a0Var;
        this.f107u = f9;
        this.f108v = lVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new y(this.f106t, this.f107u, this.f108v, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((y) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f105s;
        if (i9 == 0) {
            c6.w(obj);
            q.c cVar = (q.c) this.f106t.f24c;
            Float f9 = new Float(this.f107u);
            this.f105s = 1;
            if (q.c.b(cVar, f9, this.f108v, this) == aVar) {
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
