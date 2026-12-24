package androidx.compose.ui.platform;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class x2 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1139s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ v7.n0 f1140t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ s1 f1141u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(v7.n0 n0Var, s1 s1Var, c7.e eVar) {
        super(2, eVar);
        this.f1140t = n0Var;
        this.f1141u = s1Var;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new x2(this.f1140t, this.f1141u, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        ((x2) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
        return d7.a.f4017s;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f1139s;
        if (i9 == 0) {
            c6.w(obj);
            p.f fVar = new p.f(2, this.f1141u);
            this.f1139s = 1;
            if (this.f1140t.c(fVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w(obj);
        }
        throw new androidx.fragment.app.q();
    }
}
