package k1;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5777a;

    public static String a(int i9) {
        if (i9 == 0) {
            return "EmojiSupportMatch.Default";
        }
        if (i9 == 1) {
            return "EmojiSupportMatch.None";
        }
        return "Invalid(value=" + i9 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f5777a == ((f) obj).f5777a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5777a;
    }

    public final String toString() {
        return a(this.f5777a);
    }
}
