package androidx.compose.material3;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f787d;

    public j(long j5, long j9, long j10, long j11) {
        this.f784a = j5;
        this.f785b = j9;
        this.f786c = j10;
        this.f787d = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return s0.r.c(this.f784a, jVar.f784a) && s0.r.c(this.f785b, jVar.f785b) && s0.r.c(this.f786c, jVar.f786c) && s0.r.c(this.f787d, jVar.f787d);
    }

    public final int hashCode() {
        int i9 = s0.r.f8403h;
        return y6.j.a(this.f787d) + ((y6.j.a(this.f786c) + ((y6.j.a(this.f785b) + (y6.j.a(this.f784a) * 31)) * 31)) * 31);
    }
}
