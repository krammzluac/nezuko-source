package j7;

/* JADX INFO: loaded from: classes.dex */
public final class l implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f5709a;

    public l(Class cls) {
        v4.d.m(cls, "jClass");
        this.f5709a = cls;
    }

    @Override // j7.c
    public final Class a() {
        return this.f5709a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            if (v4.d.c(this.f5709a, ((l) obj).f5709a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f5709a.hashCode();
    }

    public final String toString() {
        return this.f5709a.toString() + " (Kotlin reflection is not available)";
    }
}
