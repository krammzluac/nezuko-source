package p1;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7029a;

    public static final boolean a(int i9, int i10) {
        return i9 == i10;
    }

    public static String b(int i9) {
        if (a(i9, 0)) {
            return "None";
        }
        if (a(i9, 1)) {
            return "All";
        }
        if (a(i9, 2)) {
            return "Weight";
        }
        return a(i9, 3) ? "Style" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f7029a == ((k) obj).f7029a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f7029a;
    }

    public final String toString() {
        return b(this.f7029a);
    }
}
