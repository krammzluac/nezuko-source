package j;

import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
public final class t3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f5505c = new SparseIntArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f5506d = new SparseIntArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5503a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5504b = false;

    public final int a(int i9, int i10) {
        if (!this.f5504b) {
            return c(i9, i10);
        }
        int i11 = ((SparseIntArray) this.f5506d).get(i9, -1);
        if (i11 != -1) {
            return i11;
        }
        int iC = c(i9, i10);
        ((SparseIntArray) this.f5506d).put(i9, iC);
        return iC;
    }

    public final int b(int i9, int i10) {
        if (!this.f5503a) {
            return i9 % i10;
        }
        int i11 = ((SparseIntArray) this.f5505c).get(i9, -1);
        if (i11 != -1) {
            return i11;
        }
        int i12 = i9 % i10;
        ((SparseIntArray) this.f5505c).put(i9, i12);
        return i12;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0049  */
    public final int c(int i9, int i10) {
        int iB;
        int i11;
        int i12;
        if (this.f5504b) {
            SparseIntArray sparseIntArray = (SparseIntArray) this.f5506d;
            int size = sparseIntArray.size() - 1;
            int i13 = 0;
            while (i13 <= size) {
                int i14 = (i13 + size) >>> 1;
                if (sparseIntArray.keyAt(i14) < i9) {
                    i13 = i14 + 1;
                } else {
                    size = i14 - 1;
                }
            }
            int i15 = i13 - 1;
            int iKeyAt = (i15 < 0 || i15 >= sparseIntArray.size()) ? -1 : sparseIntArray.keyAt(i15);
            if (iKeyAt != -1) {
                i11 = ((SparseIntArray) this.f5506d).get(iKeyAt);
                i12 = iKeyAt + 1;
                iB = b(iKeyAt, i10) + 1;
                if (iB == i10) {
                    i11++;
                    iB = 0;
                }
            } else {
                iB = 0;
                i11 = 0;
                i12 = 0;
            }
        } else {
            iB = 0;
            i11 = 0;
            i12 = 0;
        }
        while (i12 < i9) {
            iB++;
            if (iB == i10) {
                i11++;
                iB = 0;
            } else if (iB > i10) {
                i11++;
                iB = 1;
            }
            i12++;
        }
        return iB + 1 > i10 ? i11 + 1 : i11;
    }

    public final void d() {
        ((SparseIntArray) this.f5505c).clear();
    }
}
