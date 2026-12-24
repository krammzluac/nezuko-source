package e1;

/* JADX INFO: loaded from: classes.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0 f4103a = new g0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static w1.i f4104b = w1.i.f9613s;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f4105c;

    public static void a(h0 h0Var, i0 i0Var, int i9, int i10) {
        h0Var.getClass();
        v4.d.m(i0Var, "<this>");
        long jC = a6.b.c(i9, i10);
        long jH = i0Var.H();
        int i11 = w1.g.f9610c;
        i0Var.K(a6.b.c(((int) (jC >> 32)) + ((int) (jH >> 32)), ((int) (jC & 4294967295L)) + ((int) (jH & 4294967295L))), 0.0f, null);
    }

    public static void b(i0 i0Var, long j5, float f9) {
        v4.d.m(i0Var, "$this$place");
        long jH = i0Var.H();
        int i9 = w1.g.f9610c;
        i0Var.K(a6.b.c(((int) (j5 >> 32)) + ((int) (jH >> 32)), ((int) (j5 & 4294967295L)) + ((int) (jH & 4294967295L))), f9, null);
    }

    public static void c(h0 h0Var, i0 i0Var, int i9, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        h0Var.getClass();
        v4.d.m(i0Var, "<this>");
        long jC = a6.b.c(i9, i10);
        if (f4104b == w1.i.f9613s || (i14 = f4105c) == 0) {
            long jH = i0Var.H();
            int i15 = w1.g.f9610c;
            i11 = ((int) (jC >> 32)) + ((int) (jH >> 32));
            i12 = (int) (jC & 4294967295L);
            i13 = (int) (4294967295L & jH);
        } else {
            int i16 = i14 - i0Var.f4108s;
            int i17 = w1.g.f9610c;
            long jC2 = a6.b.c(i16 - ((int) (jC >> 32)), (int) (jC & 4294967295L));
            long jH2 = i0Var.H();
            i11 = ((int) (jC2 >> 32)) + ((int) (jH2 >> 32));
            i12 = (int) (jC2 & 4294967295L);
            i13 = (int) (4294967295L & jH2);
        }
        i0Var.K(a6.b.c(i11, i12 + i13), 0.0f, null);
    }

    public static void d(h0 h0Var, i0 i0Var, int i9, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15 = k0.f4116b;
        j0 j0Var = j0.f4112t;
        h0Var.getClass();
        v4.d.m(i0Var, "<this>");
        long jC = a6.b.c(i9, i10);
        if (f4104b == w1.i.f9613s || (i14 = f4105c) == 0) {
            long jH = i0Var.H();
            int i16 = w1.g.f9610c;
            i11 = ((int) (jC >> 32)) + ((int) (jH >> 32));
            i12 = (int) (jC & 4294967295L);
            i13 = (int) (4294967295L & jH);
        } else {
            int i17 = i14 - i0Var.f4108s;
            int i18 = w1.g.f9610c;
            long jC2 = a6.b.c(i17 - ((int) (jC >> 32)), (int) (jC & 4294967295L));
            long jH2 = i0Var.H();
            i11 = ((int) (jC2 >> 32)) + ((int) (jH2 >> 32));
            i12 = (int) (jC2 & 4294967295L);
            i13 = (int) (4294967295L & jH2);
        }
        i0Var.K(a6.b.c(i11, i12 + i13), 0.0f, j0Var);
    }

    public static void e(h0 h0Var, i0 i0Var, int i9, int i10, i7.c cVar, int i11) {
        if ((i11 & 8) != 0) {
            int i12 = k0.f4116b;
            cVar = j0.f4112t;
        }
        h0Var.getClass();
        v4.d.m(i0Var, "<this>");
        v4.d.m(cVar, "layerBlock");
        long jC = a6.b.c(i9, i10);
        long jH = i0Var.H();
        int i13 = w1.g.f9610c;
        i0Var.K(a6.b.c(((int) (jC >> 32)) + ((int) (jH >> 32)), ((int) (jC & 4294967295L)) + ((int) (jH & 4294967295L))), 0.0f, cVar);
    }

    public static void f(i0 i0Var, long j5, float f9, i7.c cVar) {
        v4.d.m(i0Var, "$this$placeWithLayer");
        v4.d.m(cVar, "layerBlock");
        long jH = i0Var.H();
        int i9 = w1.g.f9610c;
        i0Var.K(a6.b.c(((int) (j5 >> 32)) + ((int) (jH >> 32)), ((int) (j5 & 4294967295L)) + ((int) (jH & 4294967295L))), f9, cVar);
    }
}
