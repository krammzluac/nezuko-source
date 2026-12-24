package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public abstract class a0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final d.g0 f1528s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f1529t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1530u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ b0 f1531v;

    public a0(b0 b0Var, d.g0 g0Var) {
        this.f1531v = b0Var;
        this.f1528s = g0Var;
    }

    public final void a(boolean z) {
        if (z == this.f1529t) {
            return;
        }
        this.f1529t = z;
        int i9 = z ? 1 : -1;
        b0 b0Var = this.f1531v;
        int i10 = b0Var.f1535c;
        b0Var.f1535c = i9 + i10;
        if (!b0Var.f1536d) {
            b0Var.f1536d = true;
            while (true) {
                try {
                    int i11 = b0Var.f1535c;
                    if (i10 == i11) {
                        break;
                    } else {
                        i10 = i11;
                    }
                } catch (Throwable th) {
                    b0Var.f1536d = false;
                    throw th;
                }
            }
            b0Var.f1536d = false;
        }
        if (this.f1529t) {
            b0Var.c(this);
        }
    }

    public void e() {
    }

    public abstract boolean g();
}
