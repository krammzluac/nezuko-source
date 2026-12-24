package androidx.compose.material3;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f717e;

    public b(float f9, float f10, float f11, float f12, float f13, float f14) {
        this.f713a = f9;
        this.f714b = f10;
        this.f715c = f11;
        this.f716d = f12;
        this.f717e = f14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return w1.d.a(this.f713a, bVar.f713a) && w1.d.a(this.f714b, bVar.f714b) && w1.d.a(this.f715c, bVar.f715c) && w1.d.a(this.f716d, bVar.f716d) && w1.d.a(this.f717e, bVar.f717e);
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f717e) + a2.a.i(this.f716d, a2.a.i(this.f715c, a2.a.i(this.f714b, Float.floatToIntBits(this.f713a) * 31, 31), 31), 31);
    }
}
