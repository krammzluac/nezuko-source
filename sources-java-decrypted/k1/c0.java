package k1;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5769a;

    public c0(String str) {
        v4.d.m(str, "verbatim");
        this.f5769a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c0) {
            return v4.d.c(this.f5769a, ((c0) obj).f5769a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5769a.hashCode();
    }

    public final String toString() {
        return "VerbatimTtsAnnotation(verbatim=" + this.f5769a + ')';
    }
}
