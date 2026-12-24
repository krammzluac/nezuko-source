package k1;

import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f5889b = s4.h.d(0, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f5890c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5891a;

    public /* synthetic */ y(long j5) {
        this.f5891a = j5;
    }

    public static final int a(long j5) {
        int i9 = (int) (j5 >> 32);
        int i10 = (int) (j5 & 4294967295L);
        return i9 > i10 ? i9 : i10;
    }

    public static final int b(long j5) {
        int i9 = (int) (j5 >> 32);
        int i10 = (int) (j5 & 4294967295L);
        return i9 > i10 ? i10 : i9;
    }

    public static String c(long j5) {
        StringBuilder sb = new StringBuilder("TextRange(");
        sb.append((int) (j5 >> 32));
        sb.append(", ");
        return y1.i(sb, (int) (j5 & 4294967295L), ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y) {
            return this.f5891a == ((y) obj).f5891a;
        }
        return false;
    }

    public final int hashCode() {
        long j5 = this.f5891a;
        return (int) (j5 ^ (j5 >>> 32));
    }

    public final String toString() {
        return c(this.f5891a);
    }
}
