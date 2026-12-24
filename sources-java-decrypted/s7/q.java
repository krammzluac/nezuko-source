package s7;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i7.c f8654b;

    public q(Object obj, i7.c cVar) {
        this.f8653a = obj;
        this.f8654b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return v4.d.c(this.f8653a, qVar.f8653a) && v4.d.c(this.f8654b, qVar.f8654b);
    }

    public final int hashCode() {
        Object obj = this.f8653a;
        return this.f8654b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "CompletedWithCancellation(result=" + this.f8653a + ", onCancellation=" + this.f8654b + ')';
    }
}
