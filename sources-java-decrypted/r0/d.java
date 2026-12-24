package r0;

import s7.z;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f7788e = new d(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f7789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f7790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7792d;

    public d(float f9, float f10, float f11, float f12) {
        this.f7789a = f9;
        this.f7790b = f10;
        this.f7791c = f11;
        this.f7792d = f12;
    }

    public final long a() {
        return z.f((c() / 2.0f) + this.f7789a, (b() / 2.0f) + this.f7790b);
    }

    public final float b() {
        return this.f7792d - this.f7790b;
    }

    public final float c() {
        return this.f7791c - this.f7789a;
    }

    public final d d(d dVar) {
        return new d(Math.max(this.f7789a, dVar.f7789a), Math.max(this.f7790b, dVar.f7790b), Math.min(this.f7791c, dVar.f7791c), Math.min(this.f7792d, dVar.f7792d));
    }

    public final d e(float f9, float f10) {
        return new d(this.f7789a + f9, this.f7790b + f10, this.f7791c + f9, this.f7792d + f10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.f7789a, dVar.f7789a) == 0 && Float.compare(this.f7790b, dVar.f7790b) == 0 && Float.compare(this.f7791c, dVar.f7791c) == 0 && Float.compare(this.f7792d, dVar.f7792d) == 0;
    }

    public final d f(long j5) {
        return new d(c.c(j5) + this.f7789a, c.d(j5) + this.f7790b, c.c(j5) + this.f7791c, c.d(j5) + this.f7792d);
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f7792d) + a2.a.i(this.f7791c, a2.a.i(this.f7790b, Float.floatToIntBits(this.f7789a) * 31, 31), 31);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + q4.a.H0(this.f7789a) + ", " + q4.a.H0(this.f7790b) + ", " + q4.a.H0(this.f7791c) + ", " + q4.a.H0(this.f7792d) + ')';
    }
}
