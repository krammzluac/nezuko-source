package w4;

/* JADX INFO: loaded from: classes.dex */
public abstract class w5 extends p2.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10264b;

    public w5(o5 o5Var) {
        q4.a.v(o5Var);
        this.f7062a = o5Var;
        o5Var.E++;
    }

    public final void p() {
        if (!this.f10264b) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void q() {
        if (this.f10264b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (r()) {
            return;
        }
        ((o5) this.f7062a).G.incrementAndGet();
        this.f10264b = true;
    }

    public abstract boolean r();
}
