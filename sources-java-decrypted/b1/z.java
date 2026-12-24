package b1;

import s7.n1;

/* JADX INFO: loaded from: classes.dex */
public final class z extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public n1 f2243s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f2244t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ c0 f2245u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f2246v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(c0 c0Var, c7.e eVar) {
        super(eVar);
        this.f2245u = c0Var;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f2244t = obj;
        this.f2246v |= Integer.MIN_VALUE;
        return this.f2245u.h(0L, null, this);
    }
}
