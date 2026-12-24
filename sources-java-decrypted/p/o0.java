package p;

/* JADX INFO: loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0 f6959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f6960b;

    public o0(f0 f0Var, m mVar) {
        this.f6959a = f0Var;
        this.f6960b = mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return v4.d.c(this.f6959a, o0Var.f6959a) && v4.d.c(null, null) && v4.d.c(this.f6960b, o0Var.f6960b) && v4.d.c(null, null);
    }

    public final int hashCode() {
        f0 f0Var = this.f6959a;
        int iHashCode = (f0Var == null ? 0 : f0Var.hashCode()) * 961;
        m mVar = this.f6960b;
        return (iHashCode + (mVar != null ? mVar.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "TransitionData(fade=" + this.f6959a + ", slide=null, changeSize=" + this.f6960b + ", scale=null)";
    }

    public /* synthetic */ o0(f0 f0Var, m mVar, int i9) {
        this((i9 & 1) != 0 ? null : f0Var, (i9 & 4) != 0 ? null : mVar);
    }
}
