package o;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Cloneable {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Object f6806w = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f6807s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int[] f6808t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Object[] f6809u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f6810v;

    public l() {
        int i9;
        int i10 = 4;
        while (true) {
            i9 = 40;
            if (i10 >= 32) {
                break;
            }
            int i11 = (1 << i10) - 12;
            if (40 <= i11) {
                i9 = i11;
                break;
            }
            i10++;
        }
        int i12 = i9 / 4;
        this.f6808t = new int[i12];
        this.f6809u = new Object[i12];
    }

    public final void a(int i9, Object obj) {
        int i10 = this.f6810v;
        if (i10 != 0 && i9 <= this.f6808t[i10 - 1]) {
            g(i9, obj);
            return;
        }
        if (this.f6807s && i10 >= this.f6808t.length) {
            d();
        }
        int i11 = this.f6810v;
        if (i11 >= this.f6808t.length) {
            int i12 = (i11 + 1) * 4;
            for (int i13 = 4; i13 < 32; i13++) {
                int i14 = (1 << i13) - 12;
                if (i12 <= i14) {
                    i12 = i14;
                    break;
                }
            }
            int i15 = i12 / 4;
            int[] iArr = new int[i15];
            Object[] objArr = new Object[i15];
            int[] iArr2 = this.f6808t;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f6809u;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f6808t = iArr;
            this.f6809u = objArr;
        }
        this.f6808t[i11] = i9;
        this.f6809u[i11] = obj;
        this.f6810v = i11 + 1;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final l clone() {
        try {
            l lVar = (l) super.clone();
            lVar.f6808t = (int[]) this.f6808t.clone();
            lVar.f6809u = (Object[]) this.f6809u.clone();
            return lVar;
        } catch (CloneNotSupportedException e9) {
            throw new AssertionError(e9);
        }
    }

    public final boolean c(int i9) {
        if (this.f6807s) {
            d();
        }
        return d.a(this.f6810v, i9, this.f6808t) >= 0;
    }

    public final void d() {
        int i9 = this.f6810v;
        int[] iArr = this.f6808t;
        Object[] objArr = this.f6809u;
        int i10 = 0;
        for (int i11 = 0; i11 < i9; i11++) {
            Object obj = objArr[i11];
            if (obj != f6806w) {
                if (i11 != i10) {
                    iArr[i10] = iArr[i11];
                    objArr[i10] = obj;
                    objArr[i11] = null;
                }
                i10++;
            }
        }
        this.f6807s = false;
        this.f6810v = i10;
    }

    public final Object e(int i9, Integer num) {
        Object obj;
        int iA = d.a(this.f6810v, i9, this.f6808t);
        return (iA < 0 || (obj = this.f6809u[iA]) == f6806w) ? num : obj;
    }

    public final int f(int i9) {
        if (this.f6807s) {
            d();
        }
        return this.f6808t[i9];
    }

    public final void g(int i9, Object obj) {
        int iA = d.a(this.f6810v, i9, this.f6808t);
        if (iA >= 0) {
            this.f6809u[iA] = obj;
            return;
        }
        int i10 = ~iA;
        int i11 = this.f6810v;
        if (i10 < i11) {
            Object[] objArr = this.f6809u;
            if (objArr[i10] == f6806w) {
                this.f6808t[i10] = i9;
                objArr[i10] = obj;
                return;
            }
        }
        if (this.f6807s && i11 >= this.f6808t.length) {
            d();
            i10 = ~d.a(this.f6810v, i9, this.f6808t);
        }
        int i12 = this.f6810v;
        if (i12 >= this.f6808t.length) {
            int i13 = (i12 + 1) * 4;
            for (int i14 = 4; i14 < 32; i14++) {
                int i15 = (1 << i14) - 12;
                if (i13 <= i15) {
                    i13 = i15;
                    break;
                }
            }
            int i16 = i13 / 4;
            int[] iArr = new int[i16];
            Object[] objArr2 = new Object[i16];
            int[] iArr2 = this.f6808t;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f6809u;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f6808t = iArr;
            this.f6809u = objArr2;
        }
        int i17 = this.f6810v - i10;
        if (i17 != 0) {
            int[] iArr3 = this.f6808t;
            int i18 = i10 + 1;
            System.arraycopy(iArr3, i10, iArr3, i18, i17);
            Object[] objArr4 = this.f6809u;
            System.arraycopy(objArr4, i10, objArr4, i18, this.f6810v - i10);
        }
        this.f6808t[i10] = i9;
        this.f6809u[i10] = obj;
        this.f6810v++;
    }

    public final int h() {
        if (this.f6807s) {
            d();
        }
        return this.f6810v;
    }

    public final Object i(int i9) {
        if (this.f6807s) {
            d();
        }
        return this.f6809u[i9];
    }

    public final String toString() {
        if (h() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f6810v * 28);
        sb.append('{');
        for (int i9 = 0; i9 < this.f6810v; i9++) {
            if (i9 > 0) {
                sb.append(", ");
            }
            sb.append(f(i9));
            sb.append('=');
            Object objI = i(i9);
            if (objI != this) {
                sb.append(objI);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
