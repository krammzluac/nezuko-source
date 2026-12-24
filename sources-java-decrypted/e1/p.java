package e1;

import java.util.Map;
import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class p implements y {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public w1.i f4132s = w1.i.f9614t;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f4133t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f4134u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ s f4135v;

    public p(s sVar) {
        this.f4135v = sVar;
    }

    @Override // w1.b
    public final float D(int i9) {
        return i9 / this.f4133t;
    }

    @Override // w1.b
    public final float E(float f9) {
        return f9 / this.f4133t;
    }

    @Override // e1.y
    public final x f(int i9, int i10, Map map, i7.c cVar) {
        v4.d.m(map, "alignmentLines");
        return new x(i9, i10, this, map, cVar);
    }

    @Override // w1.b
    public final /* synthetic */ int g(float f9) {
        return y1.b(f9, this);
    }

    @Override // w1.b
    public final float getDensity() {
        return this.f4133t;
    }

    @Override // e1.y
    public final w1.i getLayoutDirection() {
        return this.f4132s;
    }

    @Override // w1.b
    public final float k() {
        return this.f4134u;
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
