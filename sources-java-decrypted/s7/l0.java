package s7;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends m0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final g f8636u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ o0 f8637v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(o0 o0Var, long j5, h hVar) {
        super(j5);
        this.f8637v = o0Var;
        this.f8636u = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8636u.x(this.f8637v);
    }

    @Override // s7.m0
    public final String toString() {
        return super.toString() + this.f8636u;
    }
}
