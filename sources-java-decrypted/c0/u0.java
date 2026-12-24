package c0;

/* JADX INFO: loaded from: classes.dex */
public final class u0 implements d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i7.c f2627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v0 f2628b;

    public u0(i7.c cVar) {
        v4.d.m(cVar, "effect");
        this.f2627a = cVar;
    }

    @Override // c0.d2
    public final void a() {
        v0 v0Var = this.f2628b;
        if (v0Var != null) {
            v0Var.a();
        }
        this.f2628b = null;
    }

    @Override // c0.d2
    public final void b() {
        this.f2628b = (v0) this.f2627a.invoke(e0.f2464g);
    }

    @Override // c0.d2
    public final void c() {
    }
}
