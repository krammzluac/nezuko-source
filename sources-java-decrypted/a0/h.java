package a0;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f54a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f55b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f56c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f57d;

    public h(float f9, float f10, float f11, float f12) {
        this.f54a = f9;
        this.f55b = f10;
        this.f56c = f11;
        this.f57d = f12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f54a == hVar.f54a && this.f55b == hVar.f55b && this.f56c == hVar.f56c && this.f57d == hVar.f57d;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f57d) + a2.a.i(this.f56c, a2.a.i(this.f55b, Float.floatToIntBits(this.f54a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RippleAlpha(draggedAlpha=");
        sb.append(this.f54a);
        sb.append(", focusedAlpha=");
        sb.append(this.f55b);
        sb.append(", hoveredAlpha=");
        sb.append(this.f56c);
        sb.append(", pressedAlpha=");
        return a2.a.p(sb, this.f57d, ')');
    }
}
