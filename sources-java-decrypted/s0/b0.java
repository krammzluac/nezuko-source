package s0;

import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements w1.b {
    public float A;
    public float B;
    public float C;
    public float D;
    public long E;
    public d0 F;
    public boolean G;
    public int H;
    public w1.b I;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f8359s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f8360t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f8361u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f8362v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f8363w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f8364x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f8365y;
    public long z;

    @Override // w1.b
    public final float D(int i9) {
        return i9 / this.I.getDensity();
    }

    @Override // w1.b
    public final float E(float f9) {
        return f9 / this.I.getDensity();
    }

    @Override // w1.b
    public final /* synthetic */ int g(float f9) {
        return y1.b(f9, this);
    }

    @Override // w1.b
    public final float getDensity() {
        return this.I.getDensity();
    }

    @Override // w1.b
    public final float k() {
        return this.I.k();
    }

    @Override // w1.b
    public final /* synthetic */ long p(long j5) {
        return y1.e(j5, this);
    }

    @Override // w1.b
    public final float r(float f9) {
        return getDensity() * f9;
    }

    @Override // w1.b
    public final /* synthetic */ float s(long j5) {
        return y1.d(j5, this);
    }
}
