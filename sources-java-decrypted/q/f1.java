package q;

/* JADX INFO: loaded from: classes.dex */
public final class f1 implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f7178c;

    public f1(int i9, int i10, w wVar) {
        v4.d.m(wVar, "easing");
        this.f7176a = i9;
        this.f7177b = i10;
        this.f7178c = wVar;
    }

    @Override // q.l
    public final j1 d(g1 g1Var) {
        v4.d.m(g1Var, "converter");
        return new n1(this.f7176a, this.f7177b, this.f7178c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        return f1Var.f7176a == this.f7176a && f1Var.f7177b == this.f7177b && v4.d.c(f1Var.f7178c, this.f7178c);
    }

    public final int hashCode() {
        return ((this.f7178c.hashCode() + (this.f7176a * 31)) * 31) + this.f7177b;
    }
}
