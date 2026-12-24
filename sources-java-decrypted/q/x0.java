package q;

/* JADX INFO: loaded from: classes.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7326b;

    public x0(Object obj, Object obj2) {
        this.f7325a = obj;
        this.f7326b = obj2;
    }

    public final boolean a(p.t tVar, p.t tVar2) {
        return v4.d.c(tVar, this.f7325a) && v4.d.c(tVar2, this.f7326b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x0) {
            x0 x0Var = (x0) obj;
            if (v4.d.c(this.f7325a, x0Var.f7325a)) {
                if (v4.d.c(this.f7326b, x0Var.f7326b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f7325a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f7326b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }
}
