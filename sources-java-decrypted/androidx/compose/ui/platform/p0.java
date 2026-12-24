package androidx.compose.ui.platform;

import android.view.Choreographer;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class p0 extends e7.i implements i7.e {
    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new p0(2, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((p0) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        c6.w(obj);
        return Choreographer.getInstance();
    }
}
