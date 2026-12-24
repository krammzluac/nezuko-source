package q;

/* JADX INFO: loaded from: classes.dex */
public final class m0 implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f7248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f7249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f7250c;

    public m0(float f9, float f10, Object obj) {
        this.f7248a = f9;
        this.f7249b = f10;
        this.f7250c = obj;
    }

    @Override // q.l
    public final j1 d(g1 g1Var) {
        v4.d.m(g1Var, "converter");
        Object obj = this.f7250c;
        return new m1(this.f7248a, this.f7249b, obj == null ? null : (q) g1Var.f7187a.invoke(obj));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return m0Var.f7248a == this.f7248a && m0Var.f7249b == this.f7249b && v4.d.c(m0Var.f7250c, this.f7250c);
    }

    public final int hashCode() {
        Object obj = this.f7250c;
        return Float.floatToIntBits(this.f7249b) + a2.a.i(this.f7248a, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }
}
