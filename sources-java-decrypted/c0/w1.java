package c0;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class w1 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object f2653s;

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        w1 w1Var = new w1(2, eVar);
        w1Var.f2653s = obj;
        return w1Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((w1) create((v1) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        c6.w(obj);
        return Boolean.valueOf(((v1) this.f2653s) == v1.f2638s);
    }
}
