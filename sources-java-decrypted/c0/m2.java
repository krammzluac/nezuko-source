package c0;

/* JADX INFO: loaded from: classes.dex */
public final class m2 extends l0.f0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f2559c;

    public m2(Object obj) {
        this.f2559c = obj;
    }

    @Override // l0.f0
    public final void a(l0.f0 f0Var) {
        v4.d.m(f0Var, "value");
        this.f2559c = ((m2) f0Var).f2559c;
    }

    @Override // l0.f0
    public final l0.f0 b() {
        return new m2(this.f2559c);
    }
}
