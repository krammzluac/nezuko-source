package y0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10694a;

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f10694a == ((a) obj).f10694a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f10694a;
    }

    public final String toString() {
        int i9 = this.f10694a;
        if (i9 == 1) {
            return "Touch";
        }
        return i9 == 2 ? "Keyboard" : "Error";
    }
}
