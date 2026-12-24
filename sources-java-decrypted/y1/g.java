package y1;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Comparable {
    public int D;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f10735s;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f10739w;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f10736t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f10737u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f10738v = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f10740x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float[] f10741y = new float[9];
    public final float[] z = new float[9];
    public c[] A = new c[16];
    public int B = 0;
    public int C = 0;

    public g(int i9) {
        this.D = i9;
    }

    public final void a(c cVar) {
        int i9 = 0;
        while (true) {
            int i10 = this.B;
            if (i9 >= i10) {
                c[] cVarArr = this.A;
                if (i10 >= cVarArr.length) {
                    this.A = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
                }
                c[] cVarArr2 = this.A;
                int i11 = this.B;
                cVarArr2[i11] = cVar;
                this.B = i11 + 1;
                return;
            }
            if (this.A[i9] == cVar) {
                return;
            } else {
                i9++;
            }
        }
    }

    public final void b(c cVar) {
        int i9 = this.B;
        int i10 = 0;
        while (i10 < i9) {
            if (this.A[i10] == cVar) {
                while (i10 < i9 - 1) {
                    c[] cVarArr = this.A;
                    int i11 = i10 + 1;
                    cVarArr[i10] = cVarArr[i11];
                    i10 = i11;
                }
                this.B--;
                return;
            }
            i10++;
        }
    }

    public final void c() {
        this.D = 5;
        this.f10738v = 0;
        this.f10736t = -1;
        this.f10737u = -1;
        this.f10739w = 0.0f;
        this.f10740x = false;
        int i9 = this.B;
        for (int i10 = 0; i10 < i9; i10++) {
            this.A[i10] = null;
        }
        this.B = 0;
        this.C = 0;
        this.f10735s = false;
        Arrays.fill(this.z, 0.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f10736t - ((g) obj).f10736t;
    }

    public final void d(d dVar, float f9) {
        this.f10739w = f9;
        this.f10740x = true;
        int i9 = this.B;
        this.f10737u = -1;
        for (int i10 = 0; i10 < i9; i10++) {
            this.A[i10].h(dVar, this, false);
        }
        this.B = 0;
    }

    public final void e(d dVar, c cVar) {
        int i9 = this.B;
        for (int i10 = 0; i10 < i9; i10++) {
            this.A[i10].i(dVar, cVar, false);
        }
        this.B = 0;
    }

    public final String toString() {
        return "" + this.f10736t;
    }
}
