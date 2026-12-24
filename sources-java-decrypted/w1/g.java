package w1;

import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f9609b = a6.b.c(0, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f9610c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9611a;

    public /* synthetic */ g(long j5) {
        this.f9611a = j5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f9611a == ((g) obj).f9611a;
        }
        return false;
    }

    public final int hashCode() {
        long j5 = this.f9611a;
        return (int) (j5 ^ (j5 >>> 32));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        long j5 = this.f9611a;
        sb.append((int) (j5 >> 32));
        sb.append(", ");
        return y1.i(sb, (int) (j5 & 4294967295L), ')');
    }
}
