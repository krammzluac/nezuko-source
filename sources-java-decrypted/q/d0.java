package q;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f7153c;

    public d0(int i9, int i10, w wVar) {
        v4.d.m(wVar, "easing");
        this.f7151a = i9;
        this.f7152b = i10;
        this.f7153c = wVar;
    }

    @Override // q.a0
    public final float a(long j5, float f9, float f10, float f11) {
        long j9 = (j5 / 1000000) - ((long) this.f7152b);
        int i9 = this.f7151a;
        long j10 = i9;
        if (0 > j10) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j10 + " is less than minimum 0.");
        }
        if (j9 < 0) {
            j9 = 0;
        } else if (j9 > j10) {
            j9 = j10;
        }
        float fA = this.f7153c.a(v4.d.t(i9 == 0 ? 1.0f : j9 / i9, 0.0f, 1.0f));
        g1 g1Var = h1.f7191a;
        return (f10 * fA) + ((1 - fA) * f9);
    }

    @Override // q.a0
    public final float b(long j5, float f9, float f10, float f11) {
        long j9 = (j5 / 1000000) - ((long) this.f7152b);
        long j10 = this.f7151a;
        if (0 > j10) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j10 + " is less than minimum 0.");
        }
        if (j9 < 0) {
            j9 = 0;
        } else if (j9 > j10) {
            j9 = j10;
        }
        if (j9 < 0) {
            return 0.0f;
        }
        if (j9 == 0) {
            return f11;
        }
        return (a(j9 * 1000000, f9, f10, f11) - a((j9 - 1) * 1000000, f9, f10, f11)) * 1000.0f;
    }

    @Override // q.a0
    public final long c(float f9, float f10, float f11) {
        return ((long) (this.f7152b + this.f7151a)) * 1000000;
    }

    @Override // q.a0
    public final float e(float f9, float f10, float f11) {
        return b(c(f9, f10, f11), f9, f10, f11);
    }

    @Override // q.l
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final k1 d(g1 g1Var) {
        v4.d.m(g1Var, "converter");
        return new k1(this);
    }
}
