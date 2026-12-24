package v1;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9097a;

    public static final boolean a(int i9, int i10) {
        return i9 == i10;
    }

    public static String b(int i9) {
        if (a(i9, 1)) {
            return "Strategy.Simple";
        }
        if (a(i9, 2)) {
            return "Strategy.HighQuality";
        }
        return a(i9, 3) ? "Strategy.Balanced" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f9097a == ((e) obj).f9097a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f9097a;
    }

    public final String toString() {
        return b(this.f9097a);
    }
}
