package d7;

import c7.j;
import i7.e;
import j7.v;
import v4.d;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class c extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4024s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ e f4025t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f4026u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(c7.e eVar, j jVar, e eVar2, Object obj) {
        super(eVar, jVar);
        this.f4025t = eVar2;
        this.f4026u = obj;
        d.k(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        int i9 = this.f4024s;
        if (i9 != 0) {
            if (i9 != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.f4024s = 2;
            c6.w(obj);
            return obj;
        }
        this.f4024s = 1;
        c6.w(obj);
        e eVar = this.f4025t;
        d.k(eVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
        v.e(2, eVar);
        return eVar.invoke(this.f4026u, this);
    }
}
