package q;

/* JADX INFO: loaded from: classes.dex */
public final class o extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f7259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f7260b;

    public o(float f9, float f10) {
        this.f7259a = f9;
        this.f7260b = f10;
    }

    @Override // q.q
    public final float a(int i9) {
        if (i9 == 0) {
            return this.f7259a;
        }
        if (i9 != 1) {
            return 0.0f;
        }
        return this.f7260b;
    }

    @Override // q.q
    public final int b() {
        return 2;
    }

    @Override // q.q
    public final q c() {
        return new o(0.0f, 0.0f);
    }

    @Override // q.q
    public final void d() {
        this.f7259a = 0.0f;
        this.f7260b = 0.0f;
    }

    @Override // q.q
    public final void e(int i9, float f9) {
        if (i9 == 0) {
            this.f7259a = f9;
        } else {
            if (i9 != 1) {
                return;
            }
            this.f7260b = f9;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (oVar.f7259a == this.f7259a && oVar.f7260b == this.f7260b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f7260b) + (Float.floatToIntBits(this.f7259a) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.f7259a + ", v2 = " + this.f7260b;
    }
}
