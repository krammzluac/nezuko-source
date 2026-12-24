package e1;

/* JADX INFO: loaded from: classes.dex */
public final class t implements l {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final g1.r0 f4158s;

    public t(g1.r0 r0Var) {
        v4.d.m(r0Var, "lookaheadDelegate");
        this.f4158s = r0Var;
    }

    @Override // e1.l
    public final boolean m() {
        return this.f4158s.f4584y.m();
    }

    @Override // e1.l
    public final long v() {
        return this.f4158s.f4584y.f4110u;
    }

    @Override // e1.l
    public final r0.d w(l lVar, boolean z) {
        v4.d.m(lVar, "sourceCoordinates");
        return this.f4158s.f4584y.w(lVar, z);
    }

    @Override // e1.l
    public final long x(long j5) {
        return this.f4158s.f4584y.x(j5);
    }
}
