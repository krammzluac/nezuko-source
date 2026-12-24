package c0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f2386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2387c;

    public a1() {
        this.f2385a = 0;
        this.f2386b = new int[10];
    }

    public final int a() {
        switch (this.f2385a) {
            case 0:
                int[] iArr = this.f2386b;
                int i9 = this.f2387c - 1;
                this.f2387c = i9;
                return iArr[i9];
            default:
                int[] iArr2 = this.f2386b;
                int i10 = this.f2387c - 1;
                this.f2387c = i10;
                return iArr2[i10];
        }
    }

    public final void b(int i9) {
        int i10 = this.f2387c;
        int[] iArr = this.f2386b;
        if (i10 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            v4.d.l(iArrCopyOf, "copyOf(this, newSize)");
            this.f2386b = iArrCopyOf;
        }
        int[] iArr2 = this.f2386b;
        int i11 = this.f2387c;
        this.f2387c = i11 + 1;
        iArr2[i11] = i9;
    }

    public final void c(int i9, int i10, int i11) {
        int i12 = this.f2387c;
        int i13 = i12 + 3;
        int[] iArr = this.f2386b;
        if (i13 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            v4.d.l(iArrCopyOf, "copyOf(this, newSize)");
            this.f2386b = iArrCopyOf;
        }
        int[] iArr2 = this.f2386b;
        iArr2[i12] = i9 + i11;
        iArr2[i12 + 1] = i10 + i11;
        iArr2[i12 + 2] = i11;
        this.f2387c = i13;
    }

    public final void d(int i9, int i10, int i11, int i12) {
        int i13 = this.f2387c;
        int i14 = i13 + 4;
        int[] iArr = this.f2386b;
        if (i14 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            v4.d.l(iArrCopyOf, "copyOf(this, newSize)");
            this.f2386b = iArrCopyOf;
        }
        int[] iArr2 = this.f2386b;
        iArr2[i13] = i9;
        iArr2[i13 + 1] = i10;
        iArr2[i13 + 2] = i11;
        iArr2[i13 + 3] = i12;
        this.f2387c = i14;
    }

    public final void e(int i9, int i10) {
        if (i9 < i10) {
            int i11 = i9 - 3;
            for (int i12 = i9; i12 < i10; i12 += 3) {
                int[] iArr = this.f2386b;
                int i13 = iArr[i12];
                int i14 = iArr[i10];
                if (i13 < i14 || (i13 == i14 && iArr[i12 + 1] <= iArr[i10 + 1])) {
                    i11 += 3;
                    f(i11, i12);
                }
            }
            f(i11 + 3, i10);
            e(i9, i11);
            e(i11 + 6, i10);
        }
    }

    public final void f(int i9, int i10) {
        int[] iArr = this.f2386b;
        int i11 = iArr[i9];
        iArr[i9] = iArr[i10];
        iArr[i10] = i11;
        int i12 = i9 + 1;
        int i13 = i10 + 1;
        int i14 = iArr[i12];
        iArr[i12] = iArr[i13];
        iArr[i13] = i14;
        int i15 = i9 + 2;
        int i16 = i10 + 2;
        int i17 = iArr[i15];
        iArr[i15] = iArr[i16];
        iArr[i16] = i17;
    }

    public a1(int i9) {
        this.f2385a = 1;
        this.f2386b = new int[i9];
    }
}
