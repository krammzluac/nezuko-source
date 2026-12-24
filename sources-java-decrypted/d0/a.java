package d0;

import z6.k;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f3790b = new Object[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f3791c = new int[4];

    public final int a(int i9, Object obj) {
        int i10;
        v4.d.m(obj, "key");
        int i11 = this.f3789a;
        if (i11 > 0) {
            int i12 = i11 - 1;
            int iIdentityHashCode = System.identityHashCode(obj);
            int i13 = 0;
            while (true) {
                if (i13 <= i12) {
                    i10 = (i13 + i12) >>> 1;
                    Object obj2 = this.f3790b[i10];
                    int iIdentityHashCode2 = System.identityHashCode(obj2);
                    if (iIdentityHashCode2 >= iIdentityHashCode) {
                        if (iIdentityHashCode2 <= iIdentityHashCode) {
                            if (obj2 == obj) {
                                break;
                            }
                            int i14 = i10 - 1;
                            while (true) {
                                if (-1 < i14) {
                                    Object obj3 = this.f3790b[i14];
                                    if (obj3 != obj) {
                                        if (System.identityHashCode(obj3) == iIdentityHashCode) {
                                            i14--;
                                        }
                                    }
                                    i10 = i14;
                                    break;
                                }
                                i10++;
                                int i15 = this.f3789a;
                                while (true) {
                                    if (i10 >= i15) {
                                        i14 = -(this.f3789a + 1);
                                    } else {
                                        Object obj4 = this.f3790b[i10];
                                        if (obj4 == obj) {
                                            break;
                                        }
                                        i10++;
                                        if (System.identityHashCode(obj4) != iIdentityHashCode) {
                                            i14 = -i10;
                                        }
                                    }
                                    i10 = i14;
                                    break;
                                }
                            }
                        }
                        i12 = i10 - 1;
                    } else {
                        i13 = i10 + 1;
                    }
                } else {
                    i10 = -(i13 + 1);
                    break;
                }
            }
            if (i10 >= 0) {
                int[] iArr = this.f3791c;
                int i16 = iArr[i10];
                iArr[i10] = i9;
                return i16;
            }
        } else {
            i10 = -1;
        }
        int i17 = -(i10 + 1);
        int i18 = this.f3789a;
        Object[] objArr = this.f3790b;
        if (i18 == objArr.length) {
            Object[] objArr2 = new Object[objArr.length * 2];
            int[] iArr2 = new int[objArr.length * 2];
            int i19 = i17 + 1;
            k.D(i19, i17, i18, objArr, objArr2);
            k.C(i19, i17, this.f3789a, this.f3791c, iArr2);
            k.F(this.f3790b, objArr2, 0, i17, 6);
            k.E(this.f3791c, iArr2, i17, 6);
            this.f3790b = objArr2;
            this.f3791c = iArr2;
        } else {
            int i20 = i17 + 1;
            k.D(i20, i17, i18, objArr, objArr);
            int[] iArr3 = this.f3791c;
            k.C(i20, i17, this.f3789a, iArr3, iArr3);
        }
        this.f3790b[i17] = obj;
        this.f3791c[i17] = i9;
        this.f3789a++;
        return -1;
    }
}
