package k1;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f5818a;

    public p(o oVar) {
        this.f5818a = oVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        if (!v4.d.c(this.f5818a, pVar.f5818a)) {
            return false;
        }
        pVar.getClass();
        return v4.d.c(null, null);
    }

    public final int hashCode() {
        o oVar = this.f5818a;
        if (oVar != null) {
            return oVar.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=null, paragraphSyle=" + this.f5818a + ')';
    }
}
