package o;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Cloneable {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Object f6777w = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f6778s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long[] f6779t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Object[] f6780u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f6781v;

    public e() {
        int i9;
        int i10 = 4;
        while (true) {
            i9 = 80;
            if (i10 >= 32) {
                break;
            }
            int i11 = (1 << i10) - 12;
            if (80 <= i11) {
                i9 = i11;
                break;
            }
            i10++;
        }
        int i12 = i9 / 8;
        this.f6779t = new long[i12];
        this.f6780u = new Object[i12];
    }

    public final void a(long j5, Long l9) {
        int i9 = this.f6781v;
        if (i9 != 0 && j5 <= this.f6779t[i9 - 1]) {
            f(j5, l9);
            return;
        }
        if (this.f6778s && i9 >= this.f6779t.length) {
            d();
        }
        int i10 = this.f6781v;
        if (i10 >= this.f6779t.length) {
            int i11 = (i10 + 1) * 8;
            for (int i12 = 4; i12 < 32; i12++) {
                int i13 = (1 << i12) - 12;
                if (i11 <= i13) {
                    i11 = i13;
                    break;
                }
            }
            int i14 = i11 / 8;
            long[] jArr = new long[i14];
            Object[] objArr = new Object[i14];
            long[] jArr2 = this.f6779t;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.f6780u;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f6779t = jArr;
            this.f6780u = objArr;
        }
        this.f6779t[i10] = j5;
        this.f6780u[i10] = l9;
        this.f6781v = i10 + 1;
    }

    public final void b() {
        int i9 = this.f6781v;
        Object[] objArr = this.f6780u;
        for (int i10 = 0; i10 < i9; i10++) {
            objArr[i10] = null;
        }
        this.f6781v = 0;
        this.f6778s = false;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final e clone() {
        try {
            e eVar = (e) super.clone();
            eVar.f6779t = (long[]) this.f6779t.clone();
            eVar.f6780u = (Object[]) this.f6780u.clone();
            return eVar;
        } catch (CloneNotSupportedException e9) {
            throw new AssertionError(e9);
        }
    }

    public final void d() {
        int i9 = this.f6781v;
        long[] jArr = this.f6779t;
        Object[] objArr = this.f6780u;
        int i10 = 0;
        for (int i11 = 0; i11 < i9; i11++) {
            Object obj = objArr[i11];
            if (obj != f6777w) {
                if (i11 != i10) {
                    jArr[i10] = jArr[i11];
                    objArr[i10] = obj;
                    objArr[i11] = null;
                }
                i10++;
            }
        }
        this.f6778s = false;
        this.f6781v = i10;
    }

    public final Object e(long j5, Long l9) {
        Object obj;
        int iB = d.b(this.f6779t, this.f6781v, j5);
        return (iB < 0 || (obj = this.f6780u[iB]) == f6777w) ? l9 : obj;
    }

    public final void f(long j5, Object obj) {
        int iB = d.b(this.f6779t, this.f6781v, j5);
        if (iB >= 0) {
            this.f6780u[iB] = obj;
            return;
        }
        int i9 = ~iB;
        int i10 = this.f6781v;
        if (i9 < i10) {
            Object[] objArr = this.f6780u;
            if (objArr[i9] == f6777w) {
                this.f6779t[i9] = j5;
                objArr[i9] = obj;
                return;
            }
        }
        if (this.f6778s && i10 >= this.f6779t.length) {
            d();
            i9 = ~d.b(this.f6779t, this.f6781v, j5);
        }
        int i11 = this.f6781v;
        if (i11 >= this.f6779t.length) {
            int i12 = (i11 + 1) * 8;
            for (int i13 = 4; i13 < 32; i13++) {
                int i14 = (1 << i13) - 12;
                if (i12 <= i14) {
                    i12 = i14;
                    break;
                }
            }
            int i15 = i12 / 8;
            long[] jArr = new long[i15];
            Object[] objArr2 = new Object[i15];
            long[] jArr2 = this.f6779t;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f6780u;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f6779t = jArr;
            this.f6780u = objArr2;
        }
        int i16 = this.f6781v - i9;
        if (i16 != 0) {
            long[] jArr3 = this.f6779t;
            int i17 = i9 + 1;
            System.arraycopy(jArr3, i9, jArr3, i17, i16);
            Object[] objArr4 = this.f6780u;
            System.arraycopy(objArr4, i9, objArr4, i17, this.f6781v - i9);
        }
        this.f6779t[i9] = j5;
        this.f6780u[i9] = obj;
        this.f6781v++;
    }

    public final int g() {
        if (this.f6778s) {
            d();
        }
        return this.f6781v;
    }

    public final Object h(int i9) {
        if (this.f6778s) {
            d();
        }
        return this.f6780u[i9];
    }

    public final String toString() {
        if (g() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f6781v * 28);
        sb.append('{');
        for (int i9 = 0; i9 < this.f6781v; i9++) {
            if (i9 > 0) {
                sb.append(", ");
            }
            if (this.f6778s) {
                d();
            }
            sb.append(this.f6779t[i9]);
            sb.append('=');
            Object objH = h(i9);
            if (objH != this) {
                sb.append(objH);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
