package i1;

import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f5145d = new b(new o7.a(0.0f, 0.0f));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o7.b f5147b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5146a = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5148c = 0;

    public b(o7.a aVar) {
        this.f5147b = aVar;
        if (!(!Float.isNaN(0.0f))) {
            throw new IllegalArgumentException("current must not be NaN".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f5146a == bVar.f5146a && v4.d.c(this.f5147b, bVar.f5147b) && this.f5148c == bVar.f5148c;
    }

    public final int hashCode() {
        return ((this.f5147b.hashCode() + (Float.floatToIntBits(this.f5146a) * 31)) * 31) + this.f5148c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressBarRangeInfo(current=");
        sb.append(this.f5146a);
        sb.append(", range=");
        sb.append(this.f5147b);
        sb.append(", steps=");
        return y1.i(sb, this.f5148c, ')');
    }
}
