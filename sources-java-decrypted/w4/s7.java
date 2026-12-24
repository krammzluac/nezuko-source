package w4;

/* JADX INFO: loaded from: classes.dex */
public abstract class s7 extends t7 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10184c;

    public s7(y7 y7Var) {
        super(y7Var);
        this.f10203b.f10398r++;
    }

    public final void s() {
        if (!this.f10184c) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void t() {
        if (this.f10184c) {
            throw new IllegalStateException("Can't initialize twice");
        }
        u();
        this.f10203b.f10399s++;
        this.f10184c = true;
    }

    public abstract boolean u();
}
