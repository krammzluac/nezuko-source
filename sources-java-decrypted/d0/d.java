package d0;

import c7.j;
import java.io.Serializable;
import java.util.Arrays;
import z6.k;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f3798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Serializable f3799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3800d;

    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Serializable, java.lang.Object[]] */
    public d() {
        int[] iArr = new int[50];
        for (int i9 = 0; i9 < 50; i9++) {
            iArr[i9] = i9;
        }
        this.f3798b = iArr;
        this.f3799c = new Object[50];
        this.f3800d = new c[50];
    }

    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.Serializable, java.lang.Object, java.lang.Object[]] */
    public final void a(Object obj, Object obj2) {
        int iD;
        c cVarG;
        v4.d.m(obj, "value");
        v4.d.m(obj2, "scope");
        if (this.f3797a > 0) {
            iD = d(obj);
            if (iD >= 0) {
                cVarG = g(iD);
            }
            cVarG.add(obj2);
        }
        iD = -1;
        int i9 = -(iD + 1);
        int i10 = this.f3797a;
        int[] iArr = (int[]) this.f3798b;
        if (i10 < iArr.length) {
            int i11 = iArr[i10];
            ((Object[]) this.f3799c)[i11] = obj;
            c[] cVarArr = (c[]) this.f3800d;
            c cVar = cVarArr[i11];
            if (cVar == null) {
                cVar = new c();
                cVarArr[i11] = cVar;
            }
            cVarG = cVar;
            if (i9 < i10) {
                k.C(i9 + 1, i9, i10, iArr, iArr);
            }
            ((int[]) this.f3798b)[i9] = i11;
            this.f3797a++;
        } else {
            int length = iArr.length * 2;
            Object[] objArrCopyOf = Arrays.copyOf((c[]) this.f3800d, length);
            v4.d.l(objArrCopyOf, "copyOf(this, newSize)");
            c[] cVarArr2 = (c[]) objArrCopyOf;
            this.f3800d = cVarArr2;
            c cVar2 = new c();
            cVarArr2[i10] = cVar2;
            ?? CopyOf = Arrays.copyOf((Object[]) this.f3799c, length);
            v4.d.l(CopyOf, "copyOf(this, newSize)");
            this.f3799c = CopyOf;
            CopyOf[i10] = obj;
            int[] iArr2 = new int[length];
            int i12 = this.f3797a;
            while (true) {
                i12++;
                if (i12 >= length) {
                    break;
                } else {
                    iArr2[i12] = i12;
                }
            }
            int i13 = this.f3797a;
            if (i9 < i13) {
                k.C(i9 + 1, i9, i13, (int[]) this.f3798b, iArr2);
            }
            iArr2[i9] = i10;
            if (i9 > 0) {
                k.E((int[]) this.f3798b, iArr2, i9, 6);
            }
            this.f3798b = iArr2;
            this.f3797a++;
            cVarG = cVar2;
        }
        cVarG.add(obj2);
    }

    public final void b() {
        int length = ((c[]) this.f3800d).length;
        for (int i9 = 0; i9 < length; i9++) {
            c cVar = ((c[]) this.f3800d)[i9];
            if (cVar != null) {
                cVar.clear();
            }
            ((int[]) this.f3798b)[i9] = i9;
            ((Object[]) this.f3799c)[i9] = null;
        }
        this.f3797a = 0;
    }

    public final boolean c(Object obj) {
        v4.d.m(obj, "element");
        return d(obj) >= 0;
    }

    public final int d(Object obj) {
        int iIdentityHashCode = System.identityHashCode(obj);
        int i9 = this.f3797a - 1;
        int i10 = 0;
        while (i10 <= i9) {
            int i11 = (i10 + i9) >>> 1;
            Object obj2 = ((Object[]) this.f3799c)[((int[]) this.f3798b)[i11]];
            v4.d.j(obj2);
            int iIdentityHashCode2 = System.identityHashCode(obj2);
            if (iIdentityHashCode2 < iIdentityHashCode) {
                i10 = i11 + 1;
            } else {
                if (iIdentityHashCode2 <= iIdentityHashCode) {
                    if (obj == obj2) {
                        return i11;
                    }
                    for (int i12 = i11 - 1; -1 < i12; i12--) {
                        Object obj3 = ((Object[]) this.f3799c)[((int[]) this.f3798b)[i12]];
                        v4.d.j(obj3);
                        if (obj3 == obj) {
                            return i12;
                        }
                        if (System.identityHashCode(obj3) != iIdentityHashCode) {
                            break;
                        }
                    }
                    int i13 = i11 + 1;
                    int i14 = this.f3797a;
                    while (i13 < i14) {
                        Object obj4 = ((Object[]) this.f3799c)[((int[]) this.f3798b)[i13]];
                        v4.d.j(obj4);
                        if (obj4 == obj) {
                            return i13;
                        }
                        i13++;
                        if (System.identityHashCode(obj4) != iIdentityHashCode) {
                            return -i13;
                        }
                    }
                    return -(this.f3797a + 1);
                }
                i9 = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public final boolean e(Object obj, Object obj2) {
        int i9;
        c cVar;
        v4.d.m(obj, "value");
        int iD = d(obj);
        if (iD < 0 || (cVar = ((c[]) this.f3800d)[(i9 = ((int[]) this.f3798b)[iD])]) == null) {
            return false;
        }
        boolean zRemove = cVar.remove(obj2);
        if (cVar.f3795s == 0) {
            int i10 = iD + 1;
            int i11 = this.f3797a;
            if (i10 < i11) {
                int[] iArr = (int[]) this.f3798b;
                k.C(iD, i10, i11, iArr, iArr);
            }
            int[] iArr2 = (int[]) this.f3798b;
            int i12 = this.f3797a;
            iArr2[i12 - 1] = i9;
            ((Object[]) this.f3799c)[i9] = null;
            this.f3797a = i12 - 1;
        }
        return zRemove;
    }

    public final void f(Object obj) {
        v4.d.m(obj, "scope");
        int i9 = this.f3797a;
        int i10 = 0;
        for (int i11 = 0; i11 < i9; i11++) {
            int i12 = ((int[]) this.f3798b)[i11];
            c cVar = ((c[]) this.f3800d)[i12];
            v4.d.j(cVar);
            cVar.remove(obj);
            if (cVar.f3795s > 0) {
                if (i10 != i11) {
                    int[] iArr = (int[]) this.f3798b;
                    int i13 = iArr[i10];
                    iArr[i10] = i12;
                    iArr[i11] = i13;
                }
                i10++;
            }
        }
        int i14 = this.f3797a;
        for (int i15 = i10; i15 < i14; i15++) {
            ((Object[]) this.f3799c)[((int[]) this.f3798b)[i15]] = null;
        }
        this.f3797a = i10;
    }

    public final c g(int i9) {
        c cVar = ((c[]) this.f3800d)[((int[]) this.f3798b)[i9]];
        v4.d.j(cVar);
        return cVar;
    }

    public d(int i9, j jVar, u7.a aVar, v7.e eVar) {
        this.f3798b = eVar;
        this.f3797a = i9;
        this.f3799c = aVar;
        this.f3800d = jVar;
    }
}
