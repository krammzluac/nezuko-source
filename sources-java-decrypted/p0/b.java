package p0;

import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class b implements w1.b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public a f7002s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public f f7003t;

    @Override // w1.b
    public final float D(int i9) {
        return i9 / getDensity();
    }

    @Override // w1.b
    public final float E(float f9) {
        return f9 / getDensity();
    }

    @Override // w1.b
    public final /* synthetic */ int g(float f9) {
        return y1.b(f9, this);
    }

    @Override // w1.b
    public final float getDensity() {
        return this.f7002s.getDensity().getDensity();
    }

    @Override // w1.b
    public final float k() {
        return this.f7002s.getDensity().k();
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
