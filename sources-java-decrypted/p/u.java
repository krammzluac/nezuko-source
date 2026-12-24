package p;

import q.x0;

/* JADX INFO: loaded from: classes.dex */
public final class u extends j7.i implements i7.c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final u f6977t = new u(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final u f6978u = new u(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final u f6979v = new u(2);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final u f6980w = new u(3);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final u f6981x = new u(4);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6982s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(int i9) {
        super(1);
        this.f6982s = i9;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        int i9 = this.f6982s;
        long jE = q4.a.e(0, 0);
        switch (i9) {
            case 0:
                long j5 = ((s0.j0) obj).f8388a;
                return new q.o(Float.intBitsToFloat((int) (j5 >> 32)), Float.intBitsToFloat((int) (4294967295L & j5)));
            case 1:
                q.o oVar = (q.o) obj;
                v4.d.m(oVar, "it");
                float f9 = oVar.f7259a;
                return new s0.j0((((long) Float.floatToIntBits(oVar.f7260b)) & 4294967295L) | (Float.floatToIntBits(f9) << 32));
            case 2:
                long j9 = ((w1.h) obj).f9612a;
                return new w1.h(jE);
            case 3:
                long j10 = ((w1.h) obj).f9612a;
                return new w1.h(jE);
            default:
                v4.d.m((x0) obj, "$this$animate");
                return y.f6998d;
        }
    }
}
