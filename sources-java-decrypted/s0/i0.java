package s0;

/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8385a;

    public static final boolean a(int i9, int i10) {
        return i9 == i10;
    }

    public static String b(int i9) {
        if (a(i9, 0)) {
            return "Miter";
        }
        if (a(i9, 1)) {
            return "Round";
        }
        return a(i9, 2) ? "Bevel" : "Unknown";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i0) {
            return this.f8385a == ((i0) obj).f8385a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f8385a;
    }

    public final String toString() {
        return b(this.f8385a);
    }
}
