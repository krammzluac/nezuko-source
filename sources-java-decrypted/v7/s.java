package v7;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class s extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public /* synthetic */ int f9382s;

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        s sVar = new s(2, eVar);
        sVar.f9382s = ((Number) obj).intValue();
        return sVar;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((s) create(Integer.valueOf(((Number) obj).intValue()), (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        c6.w(obj);
        return Boolean.valueOf(this.f9382s > 0);
    }
}
