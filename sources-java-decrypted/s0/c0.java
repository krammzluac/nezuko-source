package s0;

import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c0 f8367d = new c0(androidx.compose.ui.graphics.a.b(4278190080L), r0.c.f7783b, 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8370c;

    public c0(long j5, long j9, float f9) {
        this.f8368a = j5;
        this.f8369b = j9;
        this.f8370c = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return r.c(this.f8368a, c0Var.f8368a) && r0.c.a(this.f8369b, c0Var.f8369b) && this.f8370c == c0Var.f8370c;
    }

    public final int hashCode() {
        int i9 = r.f8403h;
        int iA = y6.j.a(this.f8368a) * 31;
        long j5 = this.f8369b;
        return Float.floatToIntBits(this.f8370c) + ((((int) (j5 ^ (j5 >>> 32))) + iA) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shadow(color=");
        y1.n(this.f8368a, sb, ", offset=");
        sb.append((Object) r0.c.h(this.f8369b));
        sb.append(", blurRadius=");
        return a2.a.p(sb, this.f8370c, ')');
    }
}
