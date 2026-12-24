package s0;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8413a;

    public final boolean equals(Object obj) {
        if (obj instanceof y) {
            return this.f8413a == ((y) obj).f8413a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f8413a;
    }

    public final String toString() {
        int i9 = this.f8413a;
        if (i9 == 0) {
            return "NonZero";
        }
        return i9 == 1 ? "EvenOdd" : "Unknown";
    }
}
