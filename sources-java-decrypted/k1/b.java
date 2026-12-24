package k1;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5763d;

    public b(int i9, int i10, Object obj) {
        this(obj, i9, i10, "");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return v4.d.c(this.f5760a, bVar.f5760a) && this.f5761b == bVar.f5761b && this.f5762c == bVar.f5762c && v4.d.c(this.f5763d, bVar.f5763d);
    }

    public final int hashCode() {
        Object obj = this.f5760a;
        return this.f5763d.hashCode() + ((((((obj == null ? 0 : obj.hashCode()) * 31) + this.f5761b) * 31) + this.f5762c) * 31);
    }

    public final String toString() {
        return "Range(item=" + this.f5760a + ", start=" + this.f5761b + ", end=" + this.f5762c + ", tag=" + this.f5763d + ')';
    }

    public b(Object obj, int i9, int i10, String str) {
        v4.d.m(str, "tag");
        this.f5760a = obj;
        this.f5761b = i9;
        this.f5762c = i10;
        this.f5763d = str;
        if (i9 > i10) {
            throw new IllegalArgumentException("Reversed range is not supported".toString());
        }
    }
}
