package r;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class e2 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7557s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ boolean f7558t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ j2 f7559u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ float f7560v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ float f7561w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(boolean z, j2 j2Var, float f9, float f10, c7.e eVar) {
        super(2, eVar);
        this.f7558t = z;
        this.f7559u = j2Var;
        this.f7560v = f9;
        this.f7561w = f10;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new e2(this.f7558t, this.f7559u, this.f7560v, this.f7561w, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((e2) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f7557s;
        if (i9 == 0) {
            c6.w(obj);
            boolean z = this.f7558t;
            j2 j2Var = this.f7559u;
            if (z) {
                v4.d.k(j2Var, "null cannot be cast to non-null type androidx.compose.foundation.gestures.ScrollableState");
                this.f7557s = 1;
                if (q4.a.l(j2Var, this.f7560v, i8.d.Y(0.0f, null, 7), this) == aVar) {
                    return aVar;
                }
            } else {
                v4.d.k(j2Var, "null cannot be cast to non-null type androidx.compose.foundation.gestures.ScrollableState");
                this.f7557s = 2;
                if (q4.a.l(j2Var, this.f7561w, i8.d.Y(0.0f, null, 7), this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i9 != 1 && i9 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w(obj);
        }
        return y6.l.f10897a;
    }
}
