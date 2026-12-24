package b1;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2144s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ long f2145t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ c0 f2146u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(long j5, c0 c0Var, c7.e eVar) {
        super(2, eVar);
        this.f2145t = j5;
        this.f2146u = c0Var;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new a0(this.f2145t, this.f2146u, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((a0) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        s7.g gVar;
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f2144s;
        long j5 = this.f2145t;
        if (i9 != 0) {
            if (i9 == 1) {
                c6.w(obj);
            } else {
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6.w(obj);
            }
            gVar = this.f2146u.f2156u;
            if (gVar != null) {
                gVar.resumeWith(c6.i(new k(j5)));
            }
            return y6.l.f10897a;
        }
        c6.w(obj);
        this.f2144s = 1;
        if (s7.z.x(j5 - 1, this) == aVar) {
            return aVar;
        }
        this.f2144s = 2;
        if (s7.z.x(1L, this) == aVar) {
            return aVar;
        }
        gVar = this.f2146u.f2156u;
        if (gVar != null) {
            gVar.resumeWith(c6.i(new k(j5)));
        }
        return y6.l.f10897a;
    }
}
