package androidx.compose.material3;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f711d;

    public a(long j5, long j9, long j10, long j11) {
        this.f708a = j5;
        this.f709b = j9;
        this.f710c = j10;
        this.f711d = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return s0.r.c(this.f708a, aVar.f708a) && s0.r.c(this.f709b, aVar.f709b) && s0.r.c(this.f710c, aVar.f710c) && s0.r.c(this.f711d, aVar.f711d);
    }

    public final int hashCode() {
        int i9 = s0.r.f8403h;
        return y6.j.a(this.f711d) + ((y6.j.a(this.f710c) + ((y6.j.a(this.f709b) + (y6.j.a(this.f708a) * 31)) * 31)) * 31);
    }
}
