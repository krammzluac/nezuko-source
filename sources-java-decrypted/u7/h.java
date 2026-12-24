package u7;

/* JADX INFO: loaded from: classes.dex */
public final class h extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f9052a;

    public h(Throwable th) {
        this.f9052a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            if (v4.d.c(this.f9052a, ((h) obj).f9052a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f9052a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // u7.i
    public final String toString() {
        return "Closed(" + this.f9052a + ')';
    }
}
