package v1;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9112a;

    public static final boolean a(int i9, int i10) {
        return i9 == i10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            return this.f9112a == ((m) obj).f9112a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f9112a;
    }

    public final String toString() {
        int i9 = this.f9112a;
        if (a(i9, 1)) {
            return "Ltr";
        }
        if (a(i9, 2)) {
            return "Rtl";
        }
        if (a(i9, 3)) {
            return "Content";
        }
        if (a(i9, 4)) {
            return "ContentOrLtr";
        }
        return a(i9, 5) ? "ContentOrRtl" : "Invalid";
    }
}
