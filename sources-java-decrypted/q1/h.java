package q1;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7393a;

    public static final boolean a(int i9, int i10) {
        return i9 == i10;
    }

    public static String b(int i9) {
        if (a(i9, 0)) {
            return "None";
        }
        if (a(i9, 1)) {
            return "Default";
        }
        if (a(i9, 2)) {
            return "Go";
        }
        if (a(i9, 3)) {
            return "Search";
        }
        if (a(i9, 4)) {
            return "Send";
        }
        if (a(i9, 5)) {
            return "Previous";
        }
        if (a(i9, 6)) {
            return "Next";
        }
        return a(i9, 7) ? "Done" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f7393a == ((h) obj).f7393a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f7393a;
    }

    public final String toString() {
        return b(this.f7393a);
    }
}
