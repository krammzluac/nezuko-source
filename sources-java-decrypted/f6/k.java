package f6;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f4391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4392b;

    public k(t tVar, boolean z) {
        this.f4391a = tVar;
        this.f4392b = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kVar.f4391a.equals(this.f4391a) && kVar.f4392b == this.f4392b;
    }

    public final int hashCode() {
        return ((this.f4391a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f4392b).hashCode();
    }
}
