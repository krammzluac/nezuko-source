package k3;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k0 f5973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f5976d;

    public g(k0 k0Var, boolean z, Object obj, boolean z8) {
        if (!k0Var.f6002a && z) {
            throw new IllegalArgumentException((k0Var.b() + " does not allow nullable values").toString());
        }
        if (!z && z8 && obj == null) {
            throw new IllegalArgumentException(("Argument with type " + k0Var.b() + " has null value but is not nullable.").toString());
        }
        this.f5973a = k0Var;
        this.f5974b = z;
        this.f5976d = obj;
        this.f5975c = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !v4.d.c(g.class, obj.getClass())) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f5974b != gVar.f5974b || this.f5975c != gVar.f5975c || !v4.d.c(this.f5973a, gVar.f5973a)) {
            return false;
        }
        Object obj2 = gVar.f5976d;
        Object obj3 = this.f5976d;
        if (obj3 != null) {
            return v4.d.c(obj3, obj2);
        }
        return obj2 == null;
    }

    public final int hashCode() {
        int iHashCode = ((((this.f5973a.hashCode() * 31) + (this.f5974b ? 1 : 0)) * 31) + (this.f5975c ? 1 : 0)) * 31;
        Object obj = this.f5976d;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(g.class.getSimpleName());
        sb.append(" Type: " + this.f5973a);
        sb.append(" Nullable: " + this.f5974b);
        if (this.f5975c) {
            sb.append(" DefaultValue: " + this.f5976d);
        }
        String string = sb.toString();
        v4.d.l(string, "sb.toString()");
        return string;
    }
}
