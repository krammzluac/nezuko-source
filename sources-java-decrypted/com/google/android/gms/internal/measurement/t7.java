package com.google.android.gms.internal.measurement;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class t7 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final t7 f3153f = new t7(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f3155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f3156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3157d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3158e;

    public t7(int i9, int[] iArr, Object[] objArr, boolean z) {
        this.f3154a = i9;
        this.f3155b = iArr;
        this.f3156c = objArr;
        this.f3158e = z;
    }

    public static void d(int i9, Object obj, y3.z zVar) {
        int i10 = i9 >>> 3;
        int i11 = i9 & 7;
        if (i11 == 0) {
            zVar.C(((Long) obj).longValue(), i10);
            return;
        }
        if (i11 == 1) {
            zVar.t(((Long) obj).longValue(), i10);
            return;
        }
        if (i11 == 2) {
            zVar.p(i10, (p5) obj);
            return;
        }
        if (i11 != 3) {
            if (i11 == 5) {
                zVar.z(i10, ((Integer) obj).intValue());
                return;
            } else {
                int i12 = j6.f2968s;
                throw new RuntimeException(new m6("Protocol message tag had invalid wire type."));
            }
        }
        if (zVar.j() == 1) {
            ((s5) zVar.f10818t).F(i10, 3);
            ((t7) obj).e(zVar);
            ((s5) zVar.f10818t).F(i10, 4);
        } else {
            ((s5) zVar.f10818t).F(i10, 4);
            ((t7) obj).e(zVar);
            ((s5) zVar.f10818t).F(i10, 3);
        }
    }

    public static t7 f() {
        return new t7(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iX;
        int i9 = this.f3157d;
        if (i9 != -1) {
            return i9;
        }
        int iA = 0;
        for (int i10 = 0; i10 < this.f3154a; i10++) {
            int i11 = this.f3155b[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 == 0) {
                iX = s5.x(((Long) this.f3156c[i10]).longValue(), i12);
            } else if (i13 == 1) {
                ((Long) this.f3156c[i10]).longValue();
                iX = s5.j(i12);
            } else if (i13 != 2) {
                if (i13 == 3) {
                    iA = ((t7) this.f3156c[i10]).a() + (s5.y(i12) << 1) + iA;
                } else {
                    if (i13 != 5) {
                        int i14 = j6.f2968s;
                        throw new IllegalStateException(new m6("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.f3156c[i10]).intValue();
                    iX = s5.m(i12);
                }
            } else {
                iX = s5.d(i12, (p5) this.f3156c[i10]);
            }
            iA = iX + iA;
        }
        this.f3157d = iA;
        return iA;
    }

    public final void b(int i9) {
        int[] iArr = this.f3155b;
        if (i9 > iArr.length) {
            int i10 = this.f3154a;
            int i11 = (i10 / 2) + i10;
            if (i11 >= i9) {
                i9 = i11;
            }
            if (i9 < 8) {
                i9 = 8;
            }
            this.f3155b = Arrays.copyOf(iArr, i9);
            this.f3156c = Arrays.copyOf(this.f3156c, i9);
        }
    }

    public final void c(int i9, Object obj) {
        if (!this.f3158e) {
            throw new UnsupportedOperationException();
        }
        b(this.f3154a + 1);
        int[] iArr = this.f3155b;
        int i10 = this.f3154a;
        iArr[i10] = i9;
        this.f3156c[i10] = obj;
        this.f3154a = i10 + 1;
    }

    public final void e(y3.z zVar) {
        if (this.f3154a == 0) {
            return;
        }
        if (zVar.j() == 1) {
            for (int i9 = 0; i9 < this.f3154a; i9++) {
                d(this.f3155b[i9], this.f3156c[i9], zVar);
            }
            return;
        }
        for (int i10 = this.f3154a - 1; i10 >= 0; i10--) {
            d(this.f3155b[i10], this.f3156c[i10], zVar);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof t7)) {
            return false;
        }
        t7 t7Var = (t7) obj;
        int i9 = this.f3154a;
        if (i9 == t7Var.f3154a) {
            int[] iArr = this.f3155b;
            int[] iArr2 = t7Var.f3155b;
            for (int i10 = 0; i10 < i9; i10++) {
                if (iArr[i10] == iArr2[i10]) {
                }
            }
            Object[] objArr = this.f3156c;
            Object[] objArr2 = t7Var.f3156c;
            int i11 = this.f3154a;
            for (int i12 = 0; i12 < i11; i12++) {
                if (objArr[i12].equals(objArr2[i12])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i9 = this.f3154a;
        int i10 = (i9 + 527) * 31;
        int[] iArr = this.f3155b;
        int iHashCode = 17;
        int i11 = 17;
        for (int i12 = 0; i12 < i9; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        int i13 = (i10 + i11) * 31;
        Object[] objArr = this.f3156c;
        int i14 = this.f3154a;
        for (int i15 = 0; i15 < i14; i15++) {
            iHashCode = (iHashCode * 31) + objArr[i15].hashCode();
        }
        return i13 + iHashCode;
    }
}
