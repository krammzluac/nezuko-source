package c0;

/* JADX INFO: loaded from: classes.dex */
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2536a;

    public l1(String str) {
        this.f2536a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l1) && v4.d.c(this.f2536a, ((l1) obj).f2536a);
    }

    public final int hashCode() {
        return this.f2536a.hashCode();
    }

    public final String toString() {
        return "OpaqueKey(key=" + this.f2536a + ')';
    }
}
