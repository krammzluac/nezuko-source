package v1;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r f9119c = new r(s4.h.L(0), s4.h.L(0));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9121b;

    public r(long j5, long j9) {
        this.f9120a = j5;
        this.f9121b = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return w1.j.a(this.f9120a, rVar.f9120a) && w1.j.a(this.f9121b, rVar.f9121b);
    }

    public final int hashCode() {
        return w1.j.d(this.f9121b) + (w1.j.d(this.f9120a) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) w1.j.e(this.f9120a)) + ", restLine=" + ((Object) w1.j.e(this.f9121b)) + ')';
    }
}
