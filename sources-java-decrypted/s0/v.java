package s0;

/* JADX INFO: loaded from: classes.dex */
public final class v extends z {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r0.d f8410h;

    public v(r0.d dVar) {
        this.f8410h = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v) {
            return v4.d.c(this.f8410h, ((v) obj).f8410h);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8410h.hashCode();
    }
}
