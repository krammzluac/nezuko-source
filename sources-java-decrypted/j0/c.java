package j0;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f5615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f5616c;

    public c(int i9, long[] jArr, Object[] objArr) {
        this.f5614a = i9;
        this.f5615b = jArr;
        this.f5616c = objArr;
    }

    public final int a(long j5) {
        int i9 = this.f5614a - 1;
        if (i9 == -1) {
            return -1;
        }
        long[] jArr = this.f5615b;
        int i10 = 0;
        if (i9 == 0) {
            long j9 = jArr[0];
            if (j9 == j5) {
                return 0;
            }
            return j9 > j5 ? -2 : -1;
        }
        while (i10 <= i9) {
            int i11 = (i10 + i9) >>> 1;
            long j10 = jArr[i11] - j5;
            if (j10 < 0) {
                i10 = i11 + 1;
            } else {
                if (j10 <= 0) {
                    return i11;
                }
                i9 = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public final c b(long j5, Object obj) {
        long[] jArr;
        int i9;
        Object[] objArr = this.f5616c;
        int i10 = 0;
        int i11 = 0;
        for (Object obj2 : objArr) {
            if (obj2 != null) {
                i11++;
            }
        }
        int i12 = i11 + 1;
        long[] jArr2 = new long[i12];
        Object[] objArr2 = new Object[i12];
        if (i12 > 1) {
            int i13 = 0;
            while (true) {
                jArr = this.f5615b;
                i9 = this.f5614a;
                if (i10 >= i12 || i13 >= i9) {
                    break;
                }
                long j9 = jArr[i13];
                Object obj3 = objArr[i13];
                if (j9 > j5) {
                    jArr2[i10] = j5;
                    objArr2[i10] = obj;
                    i10++;
                    break;
                }
                if (obj3 != null) {
                    jArr2[i10] = j9;
                    objArr2[i10] = obj3;
                    i10++;
                }
                i13++;
            }
            if (i13 == i9) {
                jArr2[i11] = j5;
                objArr2[i11] = obj;
            } else {
                while (i10 < i12) {
                    long j10 = jArr[i13];
                    Object obj4 = objArr[i13];
                    if (obj4 != null) {
                        jArr2[i10] = j10;
                        objArr2[i10] = obj4;
                        i10++;
                    }
                    i13++;
                }
            }
        } else {
            jArr2[0] = j5;
            objArr2[0] = obj;
        }
        return new c(i12, jArr2, objArr2);
    }
}
