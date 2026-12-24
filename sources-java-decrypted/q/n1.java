package q;

/* JADX INFO: loaded from: classes.dex */
public final class n1 implements j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k1 f7258c;

    public n1(int i9, int i10, w wVar) {
        v4.d.m(wVar, "easing");
        this.f7256a = i9;
        this.f7257b = i10;
        this.f7258c = new k1(new d0(i9, i10, wVar));
    }

    @Override // q.j1
    public final /* synthetic */ void a() {
    }

    @Override // q.j1
    public final q b(long j5, q qVar, q qVar2, q qVar3) {
        v4.d.m(qVar, "initialValue");
        v4.d.m(qVar2, "targetValue");
        v4.d.m(qVar3, "initialVelocity");
        return this.f7258c.b(j5, qVar, qVar2, qVar3);
    }

    @Override // q.j1
    public final q c(long j5, q qVar, q qVar2, q qVar3) {
        v4.d.m(qVar, "initialValue");
        v4.d.m(qVar2, "targetValue");
        v4.d.m(qVar3, "initialVelocity");
        return this.f7258c.c(j5, qVar, qVar2, qVar3);
    }

    @Override // q.j1
    public final long d(q qVar, q qVar2, q qVar3) {
        v4.d.m(qVar, "initialValue");
        v4.d.m(qVar2, "targetValue");
        return ((long) (this.f7257b + this.f7256a)) * 1000000;
    }

    @Override // q.j1
    public final q e(q qVar, q qVar2, q qVar3) {
        v4.d.m(qVar, "initialValue");
        v4.d.m(qVar2, "targetValue");
        return c(d(qVar, qVar2, qVar3), qVar, qVar2, qVar3);
    }
}
