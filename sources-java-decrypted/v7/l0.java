package v7;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object f9349s;

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        l0 l0Var = new l0(2, eVar);
        l0Var.f9349s = obj;
        return l0Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((l0) create((e0) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        c6.w(obj);
        return Boolean.valueOf(((e0) this.f9349s) != e0.f9315s);
    }
}
