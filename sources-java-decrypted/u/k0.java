package u;

import r.y1;

/* JADX INFO: loaded from: classes.dex */
public abstract class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f8887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a0 f8888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a0 f8889c;

    static {
        float f9 = 1.0f;
        f8887a = new a0(2, 1.0f, new d0(3, f9));
        f8888b = new a0(1, 1.0f, new d0(1, f9));
        f8889c = new a0(3, 1.0f, new d0(2, f9));
        y1.m(2, "direction");
        y1.m(2, "direction");
        y1.m(1, "direction");
        y1.m(1, "direction");
        y1.m(3, "direction");
        y1.m(3, "direction");
    }

    public static n0.o a() {
        a0 a0Var = f8889c;
        v4.d.m(a0Var, "other");
        return a0Var;
    }

    public static final n0.o b(n0.o oVar, float f9) {
        v4.d.m(oVar, "<this>");
        return oVar.c(f9 == 1.0f ? f8887a : new a0(2, f9, new d0(3, f9)));
    }

    public static final n0.o c(n0.o oVar, float f9) {
        v4.d.m(oVar, "$this$height");
        return oVar.c(new l0(0.0f, f9, 0.0f, f9, 5));
    }

    public static final n0.o d(n0.o oVar, float f9) {
        v4.d.m(oVar, "$this$size");
        return oVar.c(new l0(f9, f9, f9, f9));
    }

    public static final n0.o e(n0.o oVar, float f9) {
        v4.d.m(oVar, "$this$width");
        return oVar.c(new l0(f9, 0.0f, f9, 0.0f, 10));
    }
}
