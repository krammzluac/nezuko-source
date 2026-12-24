package u0;

import s0.p;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w1.b f8936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public w1.i f8937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p f8938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f8939d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return v4.d.c(this.f8936a, aVar.f8936a) && this.f8937b == aVar.f8937b && v4.d.c(this.f8938c, aVar.f8938c) && r0.f.a(this.f8939d, aVar.f8939d);
    }

    public final int hashCode() {
        int iHashCode = (this.f8938c.hashCode() + ((this.f8937b.hashCode() + (this.f8936a.hashCode() * 31)) * 31)) * 31;
        long j5 = this.f8939d;
        int i9 = r0.f.f7803d;
        return ((int) (j5 ^ (j5 >>> 32))) + iHashCode;
    }

    public final String toString() {
        return "DrawParams(density=" + this.f8936a + ", layoutDirection=" + this.f8937b + ", canvas=" + this.f8938c + ", size=" + ((Object) r0.f.f(this.f8939d)) + ')';
    }
}
