package t0;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8717c;

    public d(String str, long j5, int i9) {
        this.f8715a = str;
        this.f8716b = j5;
        this.f8717c = i9;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i9 < -1 || i9 > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }

    public abstract float a(int i9);

    public abstract float b(int i9);

    public boolean c() {
        return false;
    }

    public abstract long d(float f9, float f10, float f11);

    public abstract float e(float f9, float f10, float f11);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f8717c == dVar.f8717c && v4.d.c(this.f8715a, dVar.f8715a)) {
            return c.a(this.f8716b, dVar.f8716b);
        }
        return false;
    }

    public abstract long f(float f9, float f10, float f11, float f12, d dVar);

    public int hashCode() {
        int iHashCode = this.f8715a.hashCode() * 31;
        int i9 = c.f8714e;
        long j5 = this.f8716b;
        return ((iHashCode + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.f8717c;
    }

    public final String toString() {
        return this.f8715a + " (id=" + this.f8717c + ", model=" + ((Object) c.b(this.f8716b)) + ')';
    }
}
