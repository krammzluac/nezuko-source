package a0;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f86a = 10;

    public static final float a(w1.b bVar, boolean z, long j5) {
        v4.d.m(bVar, "$this$getRippleEndRadius");
        float fB = r0.c.b(s7.z.f(r0.f.d(j5), r0.f.b(j5))) / 2.0f;
        return z ? fB + bVar.r(f86a) : fB;
    }
}
