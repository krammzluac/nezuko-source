package v1;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t f9123c = new t(2, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t f9124d = new t(1, true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9126b;

    public t(int i9, boolean z) {
        this.f9125a = i9;
        this.f9126b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f9125a == tVar.f9125a && this.f9126b == tVar.f9126b;
    }

    public final int hashCode() {
        return (this.f9125a * 31) + (this.f9126b ? 1231 : 1237);
    }

    public final String toString() {
        if (v4.d.c(this, f9123c)) {
            return "TextMotion.Static";
        }
        return v4.d.c(this, f9124d) ? "TextMotion.Animated" : "Invalid";
    }
}
