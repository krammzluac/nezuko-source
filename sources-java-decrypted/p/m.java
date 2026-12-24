package p;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0.d f6945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i7.c f6946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q.z f6947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f6948d;

    public m(q.z zVar, n0.d dVar, i7.c cVar, boolean z) {
        this.f6945a = dVar;
        this.f6946b = cVar;
        this.f6947c = zVar;
        this.f6948d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return v4.d.c(this.f6945a, mVar.f6945a) && v4.d.c(this.f6946b, mVar.f6946b) && v4.d.c(this.f6947c, mVar.f6947c) && this.f6948d == mVar.f6948d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public final int hashCode() {
        int iHashCode = (this.f6947c.hashCode() + ((this.f6946b.hashCode() + (this.f6945a.hashCode() * 31)) * 31)) * 31;
        boolean z = this.f6948d;
        ?? r8 = z;
        if (z) {
            r8 = 1;
        }
        return iHashCode + r8;
    }

    public final String toString() {
        return "ChangeSize(alignment=" + this.f6945a + ", size=" + this.f6946b + ", animationSpec=" + this.f6947c + ", clip=" + this.f6948d + ')';
    }
}
