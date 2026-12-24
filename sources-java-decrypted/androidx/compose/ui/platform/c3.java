package androidx.compose.ui.platform;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class c3 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f941s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ WrappedComposition f942t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(WrappedComposition wrappedComposition, c7.e eVar) {
        super(2, eVar);
        this.f942t = wrappedComposition;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new c3(this.f942t, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((c3) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f941s;
        y6.l lVar = y6.l.f10897a;
        if (i9 == 0) {
            c6.w(obj);
            AndroidComposeView androidComposeView = this.f942t.f897s;
            this.f941s = 1;
            Object objK = androidComposeView.C.k(this);
            if (objK != aVar) {
                objK = lVar;
            }
            if (objK == aVar) {
                return aVar;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w(obj);
        }
        return lVar;
    }
}
