package i1;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5149a;

    public static final boolean a(int i9, int i10) {
        return i9 == i10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.f5149a == ((c) obj).f5149a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5149a;
    }

    public final String toString() {
        int i9 = this.f5149a;
        if (a(i9, 0)) {
            return "Button";
        }
        if (a(i9, 1)) {
            return "Checkbox";
        }
        if (a(i9, 2)) {
            return "Switch";
        }
        if (a(i9, 3)) {
            return "RadioButton";
        }
        if (a(i9, 4)) {
            return "Tab";
        }
        if (a(i9, 5)) {
            return "Image";
        }
        return a(i9, 6) ? "DropdownList" : "Unknown";
    }
}
