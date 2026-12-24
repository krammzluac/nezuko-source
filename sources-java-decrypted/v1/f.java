package v1;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9098a;

    public static final boolean a(int i9, int i10) {
        return i9 == i10;
    }

    public static String b(int i9) {
        if (a(i9, 1)) {
            return "Strictness.None";
        }
        if (a(i9, 2)) {
            return "Strictness.Loose";
        }
        if (a(i9, 3)) {
            return "Strictness.Normal";
        }
        return a(i9, 4) ? "Strictness.Strict" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f9098a == ((f) obj).f9098a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f9098a;
    }

    public final String toString() {
        return b(this.f9098a);
    }
}
