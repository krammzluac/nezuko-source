package d2;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f3875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f3876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f3878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f3879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3880f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f3881g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String[] f3882h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3883i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f3884j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean[] f3885k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3886l;

    public final void a(int i9, float f9) {
        int i10 = this.f3880f;
        int[] iArr = this.f3878d;
        if (i10 >= iArr.length) {
            this.f3878d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f3879e;
            this.f3879e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f3878d;
        int i11 = this.f3880f;
        iArr2[i11] = i9;
        float[] fArr2 = this.f3879e;
        this.f3880f = i11 + 1;
        fArr2[i11] = f9;
    }

    public final void b(int i9, int i10) {
        int i11 = this.f3877c;
        int[] iArr = this.f3875a;
        if (i11 >= iArr.length) {
            this.f3875a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.f3876b;
            this.f3876b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f3875a;
        int i12 = this.f3877c;
        iArr3[i12] = i9;
        int[] iArr4 = this.f3876b;
        this.f3877c = i12 + 1;
        iArr4[i12] = i10;
    }

    public final void c(int i9, String str) {
        int i10 = this.f3883i;
        int[] iArr = this.f3881g;
        if (i10 >= iArr.length) {
            this.f3881g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f3882h;
            this.f3882h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.f3881g;
        int i11 = this.f3883i;
        iArr2[i11] = i9;
        String[] strArr2 = this.f3882h;
        this.f3883i = i11 + 1;
        strArr2[i11] = str;
    }

    public final void d(int i9, boolean z) {
        int i10 = this.f3886l;
        int[] iArr = this.f3884j;
        if (i10 >= iArr.length) {
            this.f3884j = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.f3885k;
            this.f3885k = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.f3884j;
        int i11 = this.f3886l;
        iArr2[i11] = i9;
        boolean[] zArr2 = this.f3885k;
        this.f3886l = i11 + 1;
        zArr2[i11] = z;
    }
}
