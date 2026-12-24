package p;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a0 f6886b = new a0(new o0(null, null, 15));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o0 f6887a;

    public a0(o0 o0Var) {
        this.f6887a = o0Var;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final boolean equals(Object obj) {
        return (obj instanceof a0) && v4.d.c(((a0) obj).f6887a, this.f6887a);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final String toString() {
        if (v4.d.c(this, f6886b)) {
            return "ExitTransition.None";
        }
        StringBuilder sb = new StringBuilder("ExitTransition: \nFade - ");
        o0 o0Var = this.f6887a;
        f0 f0Var = o0Var.f6959a;
        sb.append(f0Var != null ? f0Var.toString() : null);
        sb.append(",\nSlide - ");
        sb.append((String) null);
        sb.append(",\nShrink - ");
        m mVar = o0Var.f6960b;
        sb.append(mVar != null ? mVar.toString() : null);
        sb.append(",\nScale - ");
        sb.append((String) null);
        return sb.toString();
    }

    public final int hashCode() {
        return this.f6887a.hashCode();
    }
}
