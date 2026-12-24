package v;

import j7.v;
import s7.y;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class n extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object f9079s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ p f9080t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ e1.l f9081u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ i7.a f9082v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ i7.a f9083w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, e1.l lVar, i7.a aVar, i7.a aVar2, c7.e eVar) {
        super(2, eVar);
        this.f9080t = pVar;
        this.f9081u = lVar;
        this.f9082v = aVar;
        this.f9083w = aVar2;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        n nVar = new n(this.f9080t, this.f9081u, this.f9082v, this.f9083w, eVar);
        nVar.f9079s = obj;
        return nVar;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((n) create((y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        c6.w(obj);
        y yVar = (y) this.f9079s;
        p pVar = this.f9080t;
        v.o(yVar, null, 0, new l(pVar, this.f9081u, this.f9082v, null), 3);
        return v.o(yVar, null, 0, new m(pVar, this.f9083w, null), 3);
    }
}
