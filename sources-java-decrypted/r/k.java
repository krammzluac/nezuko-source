package r;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s0.d f7635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s0.p f7636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u0.c f7637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s0.x f7638d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return v4.d.c(this.f7635a, kVar.f7635a) && v4.d.c(this.f7636b, kVar.f7636b) && v4.d.c(this.f7637c, kVar.f7637c) && v4.d.c(this.f7638d, kVar.f7638d);
    }

    public final int hashCode() {
        s0.d dVar = this.f7635a;
        int iHashCode = (dVar == null ? 0 : dVar.hashCode()) * 31;
        s0.p pVar = this.f7636b;
        int iHashCode2 = (iHashCode + (pVar == null ? 0 : pVar.hashCode())) * 31;
        u0.c cVar = this.f7637c;
        int iHashCode3 = (iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        s0.x xVar = this.f7638d;
        return iHashCode3 + (xVar != null ? xVar.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.f7635a + ", canvas=" + this.f7636b + ", canvasDrawScope=" + this.f7637c + ", borderPath=" + this.f7638d + ')';
    }
}
