package c0;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class e2 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2471s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ i7.c f2472t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(i7.c cVar, c7.e eVar) {
        super(2, eVar);
        this.f2472t = cVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new e2(this.f2472t, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((e2) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f2471s;
        if (i9 == 0) {
            c6.w(obj);
            this.f2471s = 1;
            if (s7.z.x(16L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w(obj);
        }
        return this.f2472t.invoke(new Long(System.nanoTime()));
    }
}
