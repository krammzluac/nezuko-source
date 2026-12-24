package w7;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class h extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f10464s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f10465t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ i f10466u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, c7.e eVar) {
        super(2, eVar);
        this.f10466u = iVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        h hVar = new h(this.f10466u, eVar);
        hVar.f10465t = obj;
        return hVar;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((h) create((v7.f) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f10464s;
        if (i9 == 0) {
            c6.w(obj);
            v7.f fVar = (v7.f) this.f10465t;
            this.f10464s = 1;
            if (this.f10466u.g(fVar, this) == aVar) {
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
