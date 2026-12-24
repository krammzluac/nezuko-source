package h8;

/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f4926b = new int[10];

    public final int a() {
        if ((this.f4925a & 128) != 0) {
            return this.f4926b[7];
        }
        return 65535;
    }

    public final void b(f0 f0Var) {
        v4.d.m(f0Var, "other");
        for (int i9 = 0; i9 < 10; i9++) {
            if (((1 << i9) & f0Var.f4925a) != 0) {
                c(i9, f0Var.f4926b[i9]);
            }
        }
    }

    public final void c(int i9, int i10) {
        if (i9 >= 0) {
            int[] iArr = this.f4926b;
            if (i9 >= iArr.length) {
                return;
            }
            this.f4925a = (1 << i9) | this.f4925a;
            iArr[i9] = i10;
        }
    }
}
