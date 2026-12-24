package a3;

import p.g0;
import p.h0;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f267b;

    public f(float f9, w1.b bVar) {
        this.f266a = f9;
        float density = bVar.getDensity();
        float f10 = h0.f6927a;
        this.f267b = density * 386.0878f * 160.0f * 0.84f;
    }

    public g0 a(float f9) {
        double dB = b(f9);
        double d9 = h0.f6927a;
        double d10 = d9 - 1.0d;
        return new g0(f9, (float) (Math.exp((d9 / d10) * dB) * ((double) (this.f266a * this.f267b))), (long) (Math.exp(dB / d10) * 1000.0d));
    }

    public double b(float f9) {
        float[] fArr = p.b.f6888a;
        return Math.log(((double) (Math.abs(f9) * 0.35f)) / ((double) (this.f266a * this.f267b)));
    }
}
