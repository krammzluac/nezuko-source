package r;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class c extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7512s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f7513t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ e f7514u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, c7.e eVar2) {
        super(2, eVar2);
        this.f7514u = eVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        c cVar = new c(this.f7514u, eVar);
        cVar.f7513t = obj;
        return cVar;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((c) create((b1.w) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f7512s;
        if (i9 == 0) {
            c6.w(obj);
            b1.w wVar = (b1.w) this.f7513t;
            b bVar = new b(this.f7514u, null);
            this.f7512s = 1;
            if (s7.z.n(wVar, bVar, this) == aVar) {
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
