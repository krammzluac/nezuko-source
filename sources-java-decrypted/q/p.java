package q;

/* JADX INFO: loaded from: classes.dex */
public final class p extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f7268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f7269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f7270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f7271d;

    public p(float f9, float f10, float f11, float f12) {
        this.f7268a = f9;
        this.f7269b = f10;
        this.f7270c = f11;
        this.f7271d = f12;
    }

    @Override // q.q
    public final float a(int i9) {
        if (i9 == 0) {
            return this.f7268a;
        }
        if (i9 == 1) {
            return this.f7269b;
        }
        if (i9 == 2) {
            return this.f7270c;
        }
        if (i9 != 3) {
            return 0.0f;
        }
        return this.f7271d;
    }

    @Override // q.q
    public final int b() {
        return 4;
    }

    @Override // q.q
    public final q c() {
        return new p(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // q.q
    public final void d() {
        this.f7268a = 0.0f;
        this.f7269b = 0.0f;
        this.f7270c = 0.0f;
        this.f7271d = 0.0f;
    }

    @Override // q.q
    public final void e(int i9, float f9) {
        if (i9 == 0) {
            this.f7268a = f9;
            return;
        }
        if (i9 == 1) {
            this.f7269b = f9;
        } else if (i9 == 2) {
            this.f7270c = f9;
        } else {
            if (i9 != 3) {
                return;
            }
            this.f7271d = f9;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (pVar.f7268a == this.f7268a && pVar.f7269b == this.f7269b && pVar.f7270c == this.f7270c && pVar.f7271d == this.f7271d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f7271d) + a2.a.i(this.f7270c, a2.a.i(this.f7269b, Float.floatToIntBits(this.f7268a) * 31, 31), 31);
    }

    public final String toString() {
        return "AnimationVector4D: v1 = " + this.f7268a + ", v2 = " + this.f7269b + ", v3 = " + this.f7270c + ", v4 = " + this.f7271d;
    }
}
