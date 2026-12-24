package k3;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5957e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5958f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5959g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5960h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f5961i;

    public c0(boolean z, boolean z8, int i9, boolean z9, boolean z10, int i10, int i11, int i12, int i13) {
        this.f5953a = z;
        this.f5954b = z8;
        this.f5955c = i9;
        this.f5956d = z9;
        this.f5957e = z10;
        this.f5958f = i10;
        this.f5959g = i11;
        this.f5960h = i12;
        this.f5961i = i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !v4.d.c(c0.class, obj.getClass())) {
            return false;
        }
        c0 c0Var = (c0) obj;
        if (this.f5953a == c0Var.f5953a && this.f5954b == c0Var.f5954b && this.f5955c == c0Var.f5955c) {
            c0Var.getClass();
            if (v4.d.c(null, null) && this.f5956d == c0Var.f5956d && this.f5957e == c0Var.f5957e && this.f5958f == c0Var.f5958f && this.f5959g == c0Var.f5959g && this.f5960h == c0Var.f5960h && this.f5961i == c0Var.f5961i) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((((((this.f5953a ? 1 : 0) * 31) + (this.f5954b ? 1 : 0)) * 31) + this.f5955c) * 31) + 0) * 31) + (this.f5956d ? 1 : 0)) * 31) + (this.f5957e ? 1 : 0)) * 31) + this.f5958f) * 31) + this.f5959g) * 31) + this.f5960h) * 31) + this.f5961i;
    }
}
