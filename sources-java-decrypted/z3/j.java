package z3;

import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
public final class j extends m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d0.b f11017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11018f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d0.b f11019g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f11020h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11021i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f11022j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f11023k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f11024l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Paint.Cap f11025m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Paint.Join f11026n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f11027o;

    @Override // z3.l
    public final boolean a() {
        return this.f11019g.d() || this.f11017e.d();
    }

    @Override // z3.l
    public final boolean b(int[] iArr) {
        return this.f11017e.e(iArr) | this.f11019g.e(iArr);
    }

    public float getFillAlpha() {
        return this.f11021i;
    }

    public int getFillColor() {
        return this.f11019g.f3792a;
    }

    public float getStrokeAlpha() {
        return this.f11020h;
    }

    public int getStrokeColor() {
        return this.f11017e.f3792a;
    }

    public float getStrokeWidth() {
        return this.f11018f;
    }

    public float getTrimPathEnd() {
        return this.f11023k;
    }

    public float getTrimPathOffset() {
        return this.f11024l;
    }

    public float getTrimPathStart() {
        return this.f11022j;
    }

    public void setFillAlpha(float f9) {
        this.f11021i = f9;
    }

    public void setFillColor(int i9) {
        this.f11019g.f3792a = i9;
    }

    public void setStrokeAlpha(float f9) {
        this.f11020h = f9;
    }

    public void setStrokeColor(int i9) {
        this.f11017e.f3792a = i9;
    }

    public void setStrokeWidth(float f9) {
        this.f11018f = f9;
    }

    public void setTrimPathEnd(float f9) {
        this.f11023k = f9;
    }

    public void setTrimPathOffset(float f9) {
        this.f11024l = f9;
    }

    public void setTrimPathStart(float f9) {
        this.f11022j = f9;
    }
}
