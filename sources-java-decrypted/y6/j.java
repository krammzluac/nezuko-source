package y6;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Comparable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f10895s;

    public static int a(long j5) {
        return (int) (j5 ^ (j5 >>> 32));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j5 = ((j) obj).f10895s;
        long j9 = this.f10895s ^ Long.MIN_VALUE;
        long j10 = j5 ^ Long.MIN_VALUE;
        if (j9 < j10) {
            return -1;
        }
        return j9 == j10 ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f10895s == ((j) obj).f10895s;
        }
        return false;
    }

    public final int hashCode() {
        return a(this.f10895s);
    }

    public final String toString() {
        long j5 = this.f10895s;
        if (j5 >= 0) {
            v4.d.q(10);
            String string = Long.toString(j5, 10);
            v4.d.l(string, "toString(this, checkRadix(radix))");
            return string;
        }
        long j9 = 10;
        long j10 = ((j5 >>> 1) / j9) << 1;
        long j11 = j5 - (j10 * j9);
        if (j11 >= j9) {
            j11 -= j9;
            j10++;
        }
        v4.d.q(10);
        String string2 = Long.toString(j10, 10);
        v4.d.l(string2, "toString(this, checkRadix(radix))");
        v4.d.q(10);
        String string3 = Long.toString(j11, 10);
        v4.d.l(string3, "toString(this, checkRadix(radix))");
        return string2.concat(string3);
    }
}
