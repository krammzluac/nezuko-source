package r2;

import android.view.WindowInsetsAnimation;

/* JADX INFO: loaded from: classes.dex */
public final class s1 extends t1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WindowInsetsAnimation f7894e;

    public s1(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.f7894e = windowInsetsAnimation;
    }

    @Override // r2.t1
    public final long a() {
        return this.f7894e.getDurationMillis();
    }

    @Override // r2.t1
    public final float b() {
        return this.f7894e.getInterpolatedFraction();
    }

    @Override // r2.t1
    public final int c() {
        return this.f7894e.getTypeMask();
    }

    @Override // r2.t1
    public final void d(float f9) {
        this.f7894e.setFraction(f9);
    }
}
