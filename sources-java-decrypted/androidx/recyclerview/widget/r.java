package androidx.recyclerview.widget;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1882b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f1884d;

    public r(int i9, int i10, int i11, int[] iArr) {
        this.f1881a = i9;
        this.f1883c = i11;
        this.f1884d = iArr;
    }

    public void a(int i9, int i10) {
        if (i9 < 0) {
            throw new IllegalArgumentException("Layout positions must be non-negative");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("Pixel distance must be non-negative");
        }
        int i11 = this.f1883c;
        int i12 = i11 * 2;
        int[] iArr = this.f1884d;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.f1884d = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i12 >= iArr.length) {
            int[] iArr3 = new int[i11 * 4];
            this.f1884d = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = this.f1884d;
        iArr4[i12] = i9;
        iArr4[i12 + 1] = i10;
        this.f1883c++;
    }

    public void b(RecyclerView recyclerView, boolean z) {
        this.f1883c = 0;
        int[] iArr = this.f1884d;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        r0 r0Var = recyclerView.E;
        if (recyclerView.D == null || r0Var == null || !r0Var.f1893i) {
            return;
        }
        if (z) {
            if (!recyclerView.f1656v.g()) {
                r0Var.i(recyclerView.D.getItemCount(), this);
            }
        } else if (!recyclerView.L()) {
            r0Var.h(this.f1881a, this.f1882b, recyclerView.f1659w0, this);
        }
        int i9 = this.f1883c;
        if (i9 > r0Var.f1894j) {
            r0Var.f1894j = i9;
            r0Var.f1895k = z;
            recyclerView.f1652t.k();
        }
    }
}
