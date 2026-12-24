package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class l2 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ x0 f8167s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(x0 x0Var, c7.e eVar) {
        super(2, eVar);
        this.f8167s = x0Var;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new l2(this.f8167s, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        l2 l2Var = (l2) create((s7.y) obj, (c7.e) obj2);
        y6.l lVar = y6.l.f10897a;
        l2Var.invokeSuspend(lVar);
        return lVar;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        c6.w(obj);
        x0 x0Var = this.f8167s;
        x0Var.f8308u = true;
        x0Var.f8309v.e(null);
        return y6.l.f10897a;
    }
}
