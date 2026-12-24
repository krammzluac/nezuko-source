package w4;

/* JADX INFO: loaded from: classes.dex */
public abstract class o4 extends q1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10040b;

    public o4(o5 o5Var) {
        q4.a.v(o5Var);
        this.f7062a = o5Var;
        o5Var.E++;
    }

    public final void v() {
        if (!this.f10040b) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void w() {
        if (this.f10040b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (x()) {
            return;
        }
        ((o5) this.f7062a).G.incrementAndGet();
        this.f10040b = true;
    }

    public abstract boolean x();
}
