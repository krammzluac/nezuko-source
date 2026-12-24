package s0;

/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8384a;

    public static final boolean a(int i9, int i10) {
        return i9 == i10;
    }

    public static String b(int i9) {
        if (a(i9, 0)) {
            return "Butt";
        }
        if (a(i9, 1)) {
            return "Round";
        }
        return a(i9, 2) ? "Square" : "Unknown";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h0) {
            return this.f8384a == ((h0) obj).f8384a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f8384a;
    }

    public final String toString() {
        return b(this.f8384a);
    }
}
