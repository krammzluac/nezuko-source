package v7;

import s7.x0;

/* JADX INFO: loaded from: classes.dex */
public final class o0 extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public p0 f9360s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public f f9361t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public q0 f9362u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public x0 f9363v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Object f9364w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public /* synthetic */ Object f9365x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ p0 f9366y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(p0 p0Var, c7.e eVar) {
        super(eVar);
        this.f9366y = p0Var;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f9365x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.f9366y.c(null, this);
    }
}
