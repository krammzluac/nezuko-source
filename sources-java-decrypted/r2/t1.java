package r2;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f7896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Interpolator f7897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7898d;

    public t1(int i9, DecelerateInterpolator decelerateInterpolator, long j5) {
        this.f7895a = i9;
        this.f7897c = decelerateInterpolator;
        this.f7898d = j5;
    }

    public long a() {
        return this.f7898d;
    }

    public float b() {
        Interpolator interpolator = this.f7897c;
        return interpolator != null ? interpolator.getInterpolation(this.f7896b) : this.f7896b;
    }

    public int c() {
        return this.f7895a;
    }

    public void d(float f9) {
        this.f7896b = f9;
    }
}
