package r;

/* JADX INFO: loaded from: classes.dex */
public final class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u.f0 f7776b;

    public z1() {
        long jB = androidx.compose.ui.graphics.a.b(4284900966L);
        float f9 = 0;
        u.f0 f0Var = new u.f0(f9, f9, f9, f9);
        this.f7775a = jB;
        this.f7776b = f0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!v4.d.c(z1.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        v4.d.k(obj, "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration");
        z1 z1Var = (z1) obj;
        return s0.r.c(this.f7775a, z1Var.f7775a) && v4.d.c(this.f7776b, z1Var.f7776b);
    }

    public final int hashCode() {
        int i9 = s0.r.f8403h;
        return this.f7776b.hashCode() + (y6.j.a(this.f7775a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverscrollConfiguration(glowColor=");
        y1.n(this.f7775a, sb, ", drawPadding=");
        sb.append(this.f7776b);
        sb.append(')');
        return sb.toString();
    }
}
