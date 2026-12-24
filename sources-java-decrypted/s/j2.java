package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class j2 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8138s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ i7.f f8139t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ x0 f8140u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ b1.q f8141v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(i7.f fVar, x0 x0Var, b1.q qVar, c7.e eVar) {
        super(2, eVar);
        this.f8139t = fVar;
        this.f8140u = x0Var;
        this.f8141v = qVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new j2(this.f8139t, this.f8140u, this.f8141v, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((j2) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f8138s;
        if (i9 == 0) {
            c6.w(obj);
            r0.c cVar = new r0.c(this.f8141v.f2216c);
            this.f8138s = 1;
            if (this.f8139t.invoke(this.f8140u, cVar, this) == aVar) {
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
