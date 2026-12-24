package v1;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9099a;

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f9099a == ((g) obj).f9099a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f9099a;
    }

    public final String toString() {
        int i9 = this.f9099a;
        if (i9 == 1) {
            return "WordBreak.None";
        }
        return i9 == 2 ? "WordBreak.Phrase" : "Invalid";
    }
}
