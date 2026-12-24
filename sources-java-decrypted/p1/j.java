package p1;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7028a;

    public static final boolean a(int i9, int i10) {
        return i9 == i10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f7028a == ((j) obj).f7028a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f7028a;
    }

    public final String toString() {
        int i9 = this.f7028a;
        if (a(i9, 0)) {
            return "Normal";
        }
        return a(i9, 1) ? "Italic" : "Invalid";
    }
}
