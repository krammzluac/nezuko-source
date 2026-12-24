package p;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z f7000b = new z(new o0(null, null, 15));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o0 f7001a;

    public z(o0 o0Var) {
        this.f7001a = o0Var;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final boolean equals(Object obj) {
        return (obj instanceof z) && v4.d.c(((z) obj).f7001a, this.f7001a);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final String toString() {
        if (v4.d.c(this, f7000b)) {
            return "EnterTransition.None";
        }
        StringBuilder sb = new StringBuilder("EnterTransition: \nFade - ");
        o0 o0Var = this.f7001a;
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
        return this.f7001a.hashCode();
    }
}
