package q;

/* JADX INFO: loaded from: classes.dex */
public final class m1 implements j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k1 f7251a;

    public m1(float f9, float f10, q qVar) {
        this.f7251a = new k1(qVar != null ? new i1(f9, f10, qVar) : new i1(f9, f10));
    }

    @Override // q.j1
    public final void a() {
        this.f7251a.getClass();
    }

    @Override // q.j1
    public final q b(long j5, q qVar, q qVar2, q qVar3) {
        v4.d.m(qVar, "initialValue");
        v4.d.m(qVar2, "targetValue");
        v4.d.m(qVar3, "initialVelocity");
        return this.f7251a.b(j5, qVar, qVar2, qVar3);
    }

    @Override // q.j1
    public final q c(long j5, q qVar, q qVar2, q qVar3) {
        v4.d.m(qVar, "initialValue");
        v4.d.m(qVar2, "targetValue");
        v4.d.m(qVar3, "initialVelocity");
        return this.f7251a.c(j5, qVar, qVar2, qVar3);
    }

    @Override // q.j1
    public final long d(q qVar, q qVar2, q qVar3) {
        v4.d.m(qVar, "initialValue");
        v4.d.m(qVar2, "targetValue");
        v4.d.m(qVar3, "initialVelocity");
        return this.f7251a.d(qVar, qVar2, qVar3);
    }

    @Override // q.j1
    public final q e(q qVar, q qVar2, q qVar3) {
        v4.d.m(qVar, "initialValue");
        v4.d.m(qVar2, "targetValue");
        return this.f7251a.e(qVar, qVar2, qVar3);
    }
}
