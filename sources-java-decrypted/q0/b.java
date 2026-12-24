package q0;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7338a;

    public static final boolean a(int i9, int i10) {
        return i9 == i10;
    }

    public static String b(int i9) {
        if (a(i9, 1)) {
            return "Next";
        }
        if (a(i9, 2)) {
            return "Previous";
        }
        if (a(i9, 3)) {
            return "Left";
        }
        if (a(i9, 4)) {
            return "Right";
        }
        if (a(i9, 5)) {
            return "Up";
        }
        if (a(i9, 6)) {
            return "Down";
        }
        if (a(i9, 7)) {
            return "Enter";
        }
        return a(i9, 8) ? "Exit" : "Invalid FocusDirection";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f7338a == ((b) obj).f7338a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f7338a;
    }

    public final String toString() {
        return b(this.f7338a);
    }
}
