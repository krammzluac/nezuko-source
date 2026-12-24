package s0;

import android.graphics.PathMeasure;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PathMeasure f8383a;

    public h(PathMeasure pathMeasure) {
        this.f8383a = pathMeasure;
    }

    public final void a(float f9, float f10, g gVar) {
        v4.d.m(gVar, "destination");
        this.f8383a.getSegment(f9, f10, gVar.f8379a, true);
    }
}
