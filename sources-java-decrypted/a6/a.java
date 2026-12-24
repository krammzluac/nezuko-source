package a6;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f330c;

    public a(long j5, long j9, long j10) {
        this.f328a = j5;
        this.f329b = j9;
        this.f330c = j10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f328a == aVar.f328a && this.f329b == aVar.f329b && this.f330c == aVar.f330c;
    }

    public final int hashCode() {
        long j5 = this.f328a;
        long j9 = this.f329b;
        int i9 = (((((int) (j5 ^ (j5 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003;
        long j10 = this.f330c;
        return ((int) ((j10 >>> 32) ^ j10)) ^ i9;
    }

    public final String toString() {
        return "StartupTime{epochMillis=" + this.f328a + ", elapsedRealtime=" + this.f329b + ", uptimeMillis=" + this.f330c + "}";
    }
}
