package q;

/* JADX INFO: loaded from: classes.dex */
public final class n extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f7252a;

    public n(float f9) {
        this.f7252a = f9;
    }

    @Override // q.q
    public final float a(int i9) {
        if (i9 == 0) {
            return this.f7252a;
        }
        return 0.0f;
    }

    @Override // q.q
    public final int b() {
        return 1;
    }

    @Override // q.q
    public final q c() {
        return new n(0.0f);
    }

    @Override // q.q
    public final void d() {
        this.f7252a = 0.0f;
    }

    @Override // q.q
    public final void e(int i9, float f9) {
        if (i9 == 0) {
            this.f7252a = f9;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof n) && ((n) obj).f7252a == this.f7252a;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f7252a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.f7252a;
    }
}
