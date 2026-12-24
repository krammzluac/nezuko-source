package v1;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9096a;

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f9096a == ((d) obj).f9096a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f9096a;
    }

    public final String toString() {
        int i9 = this.f9096a;
        if (i9 == 1) {
            return "Hyphens.None";
        }
        return i9 == 2 ? "Hyphens.Auto" : "Invalid";
    }
}
