package d7;

import e7.g;
import i7.e;
import j7.v;
import v4.d;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class b extends g {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4021s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ e f4022t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f4023u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Object obj, c7.e eVar, e eVar2) {
        super(eVar);
        this.f4022t = eVar2;
        this.f4023u = obj;
        d.k(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        int i9 = this.f4021s;
        if (i9 != 0) {
            if (i9 != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.f4021s = 2;
            c6.w(obj);
            return obj;
        }
        this.f4021s = 1;
        c6.w(obj);
        e eVar = this.f4022t;
        d.k(eVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
        v.e(2, eVar);
        return eVar.invoke(this.f4023u, this);
    }
}
