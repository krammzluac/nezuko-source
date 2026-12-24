package u;

/* JADX INFO: loaded from: classes.dex */
public final class s implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w1.b f8923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8924b;

    public s(w1.b bVar, long j5) {
        this.f8923a = bVar;
        this.f8924b = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return v4.d.c(this.f8923a, sVar.f8923a) && w1.a.b(this.f8924b, sVar.f8924b);
    }

    public final int hashCode() {
        int iHashCode = this.f8923a.hashCode() * 31;
        long j5 = this.f8924b;
        return ((int) (j5 ^ (j5 >>> 32))) + iHashCode;
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.f8923a + ", constraints=" + ((Object) w1.a.i(this.f8924b)) + ')';
    }
}
