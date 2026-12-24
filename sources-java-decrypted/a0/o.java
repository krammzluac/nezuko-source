package a0;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class o extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object f72s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ p f73t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, c7.e eVar) {
        super(2, eVar);
        this.f73t = pVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        o oVar = new o(this.f73t, eVar);
        oVar.f72s = obj;
        return oVar;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((o) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        c6.w(obj);
        return j7.v.o((s7.y) this.f72s, null, 0, new n(this.f73t, null), 3);
    }
}
