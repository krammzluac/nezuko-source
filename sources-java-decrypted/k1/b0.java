package k1;

/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5764a;

    public b0(String str) {
        v4.d.m(str, "url");
        this.f5764a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b0) {
            return v4.d.c(this.f5764a, ((b0) obj).f5764a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5764a.hashCode();
    }

    public final String toString() {
        return "UrlAnnotation(url=" + this.f5764a + ')';
    }
}
