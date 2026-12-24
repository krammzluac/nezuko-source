package c0;

/* JADX INFO: loaded from: classes.dex */
public final class g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f2485a;

    public /* synthetic */ g2(m mVar) {
        this.f2485a = mVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g2) {
            return v4.d.c(this.f2485a, ((g2) obj).f2485a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2485a.hashCode();
    }

    public final String toString() {
        return "SkippableUpdater(composer=" + this.f2485a + ')';
    }
}
