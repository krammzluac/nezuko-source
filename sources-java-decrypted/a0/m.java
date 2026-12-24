package a0;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class m extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object f68s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ p f69t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p pVar, c7.e eVar) {
        super(2, eVar);
        this.f69t = pVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        m mVar = new m(this.f69t, eVar);
        mVar.f68s = obj;
        return mVar;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((m) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        c6.w(obj);
        s7.y yVar = (s7.y) this.f68s;
        p pVar = this.f69t;
        j7.v.o(yVar, null, 0, new j(pVar, null), 3);
        j7.v.o(yVar, null, 0, new k(pVar, null), 3);
        return j7.v.o(yVar, null, 0, new l(pVar, null), 3);
    }
}
