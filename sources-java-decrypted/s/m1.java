package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class m1 extends e7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public /* synthetic */ long f8172s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ c0.j1 f8173t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ c0.s2 f8174u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(c0.j1 j1Var, c0.s2 s2Var, c7.e eVar) {
        super(3, eVar);
        this.f8173t = j1Var;
        this.f8174u = s2Var;
    }

    @Override // i7.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j5 = ((w1.l) obj2).f9622a;
        m1 m1Var = new m1(this.f8173t, this.f8174u, (c7.e) obj3);
        m1Var.f8172s = j5;
        y6.l lVar = y6.l.f10897a;
        m1Var.invokeSuspend(lVar);
        return lVar;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        c6.w(obj);
        long j5 = this.f8172s;
        s7.y yVar = (s7.y) ((a1.d) ((c0.n2) this.f8173t).getValue()).f118a.invoke();
        if (yVar == null) {
            throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        }
        j7.v.o(yVar, null, 0, new l1(this.f8174u, j5, null), 3);
        return y6.l.f10897a;
    }
}
