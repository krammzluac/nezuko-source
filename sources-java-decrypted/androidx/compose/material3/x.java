package androidx.compose.material3;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class x extends e7.i implements i7.e {
    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new x(2, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        x xVar = (x) create((b1.w) obj, (c7.e) obj2);
        y6.l lVar = y6.l.f10897a;
        xVar.invokeSuspend(lVar);
        return lVar;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        c6.w(obj);
        return y6.l.f10897a;
    }
}
