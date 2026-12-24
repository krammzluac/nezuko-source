package f0;

import androidx.recyclerview.widget.p0;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import o.m;
import z6.k;

/* JADX INFO: loaded from: classes.dex */
public final class f extends z6.f implements Collection, k7.b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public e0.d f4306s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Object[] f4307t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Object[] f4308u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4309v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public s5.e f4310w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Object[] f4311x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Object[] f4312y;
    public int z;

    public f(e0.d dVar, Object[] objArr, Object[] objArr2, int i9) {
        v4.d.m(dVar, "vector");
        v4.d.m(objArr2, "vectorTail");
        this.f4306s = dVar;
        this.f4307t = objArr;
        this.f4308u = objArr2;
        this.f4309v = i9;
        this.f4310w = new s5.e(12);
        this.f4311x = objArr;
        this.f4312y = objArr2;
        this.z = dVar.size();
    }

    public static void g(Object[] objArr, int i9, Iterator it) {
        while (i9 < 32 && it.hasNext()) {
            objArr[i9] = it.next();
            i9++;
        }
    }

    public final Object[] A(Object[] objArr, int i9, Object[][] objArr2) {
        m mVar = new m(objArr2);
        int i10 = i9 >> 5;
        int i11 = this.f4309v;
        Object[] objArrZ = i10 < (1 << i11) ? z(objArr, i9, i11, mVar) : s(objArr);
        while (mVar.hasNext()) {
            this.f4309v += 5;
            objArrZ = v(objArrZ);
            int i12 = this.f4309v;
            z(objArrZ, 1 << i12, i12, mVar);
        }
        return objArrZ;
    }

    public final void B(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i9 = this.z;
        int i10 = i9 >> 5;
        int i11 = this.f4309v;
        if (i10 > (1 << i11)) {
            this.f4311x = C(this.f4309v + 5, v(objArr), objArr2);
            this.f4312y = objArr3;
            this.f4309v += 5;
        } else {
            if (objArr == null) {
                this.f4311x = objArr2;
                this.f4312y = objArr3;
                this.z = i9 + 1;
                return;
            }
            this.f4311x = C(i11, objArr, objArr2);
            this.f4312y = objArr3;
        }
        this.z++;
    }

    public final Object[] C(int i9, Object[] objArr, Object[] objArr2) {
        int iZ = q4.a.Z(b() - 1, i9);
        Object[] objArrS = s(objArr);
        if (i9 == 5) {
            objArrS[iZ] = objArr2;
        } else {
            objArrS[iZ] = C(i9 - 5, (Object[]) objArrS[iZ], objArr2);
        }
        return objArrS;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int D(b bVar, Object[] objArr, int i9, int i10, p0 p0Var, ArrayList arrayList, ArrayList arrayList2) {
        if (q(objArr)) {
            arrayList.add(objArr);
        }
        Object objG = p0Var.g();
        v4.d.k(objG, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) objG;
        Object[] objArrU = objArr2;
        for (int i11 = 0; i11 < i9; i11++) {
            Object obj = objArr[i11];
            if (!((Boolean) bVar.invoke(obj)).booleanValue()) {
                if (i10 == 32) {
                    objArrU = arrayList.isEmpty() ^ true ? (Object[]) arrayList.remove(arrayList.size() - 1) : u();
                    i10 = 0;
                }
                objArrU[i10] = obj;
                i10++;
            }
        }
        p0Var.f1840t = objArrU;
        if (objArr2 != p0Var.g()) {
            arrayList2.add(objArr2);
        }
        return i10;
    }

    public final int E(b bVar, Object[] objArr, int i9, p0 p0Var) {
        Object[] objArrS = objArr;
        int i10 = i9;
        boolean z = false;
        for (int i11 = 0; i11 < i9; i11++) {
            Object obj = objArr[i11];
            if (((Boolean) bVar.invoke(obj)).booleanValue()) {
                if (!z) {
                    objArrS = s(objArr);
                    z = true;
                    i10 = i11;
                }
            } else if (z) {
                objArrS[i10] = obj;
                i10++;
            }
        }
        p0Var.f1840t = objArrS;
        return i10;
    }

    public final int F(b bVar, int i9, p0 p0Var) {
        int iE = E(bVar, this.f4312y, i9, p0Var);
        if (iE == i9) {
            return i9;
        }
        Object objG = p0Var.g();
        v4.d.k(objG, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) objG;
        Arrays.fill(objArr, iE, i9, (Object) null);
        this.f4312y = objArr;
        this.z -= i9 - iE;
        return iE;
    }

    public final boolean G(b bVar) {
        Object[] objArrZ;
        int i9;
        int iM = M();
        Object[] objArrW = null;
        p0 p0Var = new p0(1, objArrW);
        boolean z = false;
        if (this.f4311x != null) {
            a aVarR = r(0);
            int iE = 32;
            while (iE == 32 && aVarR.hasNext()) {
                iE = E(bVar, (Object[]) aVarR.next(), 32, p0Var);
            }
            if (iE == 32) {
                int iF = F(bVar, iM, p0Var);
                if (iF == 0) {
                    y(this.z, this.f4309v, this.f4311x);
                }
                if (iF != iM) {
                }
            } else {
                int i10 = (aVarR.f4296s - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iD = iE;
                while (aVarR.hasNext()) {
                    iD = D(bVar, (Object[]) aVarR.next(), 32, iD, p0Var, arrayList2, arrayList);
                    i10 = i10;
                }
                int i11 = i10;
                int iD2 = D(bVar, this.f4312y, iM, iD, p0Var, arrayList2, arrayList);
                Object objG = p0Var.g();
                v4.d.k(objG, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                Object[] objArr = (Object[]) objG;
                Arrays.fill(objArr, iD2, 32, (Object) null);
                if (arrayList.isEmpty()) {
                    objArrZ = this.f4311x;
                    v4.d.j(objArrZ);
                } else {
                    objArrZ = z(this.f4311x, i11, this.f4309v, arrayList.iterator());
                }
                int size = i11 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (size == 0) {
                    this.f4309v = 0;
                } else {
                    int i12 = size - 1;
                    while (true) {
                        i9 = this.f4309v;
                        if ((i12 >> i9) != 0) {
                            break;
                        }
                        this.f4309v = i9 - 5;
                        Object[] objArr2 = objArrZ[0];
                        v4.d.k(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                        objArrZ = objArr2;
                    }
                    objArrW = w(i12, i9, objArrZ);
                }
                this.f4311x = objArrW;
                this.f4312y = objArr;
                this.z = size + iD2;
            }
            z = true;
        } else if (F(bVar, iM, p0Var) != iM) {
            z = true;
        }
        if (z) {
            ((AbstractList) this).modCount++;
        }
        return z;
    }

    public final Object[] H(Object[] objArr, int i9, int i10, p0 p0Var) {
        int iZ = q4.a.Z(i10, i9);
        if (i9 == 0) {
            Object obj = objArr[iZ];
            Object[] objArrS = s(objArr);
            k.D(iZ, iZ + 1, 32, objArr, objArrS);
            objArrS[31] = p0Var.g();
            p0Var.f1840t = obj;
            return objArrS;
        }
        int iZ2 = objArr[31] == null ? q4.a.Z(J() - 1, i9) : 31;
        Object[] objArrS2 = s(objArr);
        int i11 = i9 - 5;
        int i12 = iZ + 1;
        if (i12 <= iZ2) {
            while (true) {
                Object obj2 = objArrS2[iZ2];
                v4.d.k(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrS2[iZ2] = H((Object[]) obj2, i11, 0, p0Var);
                if (iZ2 == i12) {
                    break;
                }
                iZ2--;
            }
        }
        Object obj3 = objArrS2[iZ];
        v4.d.k(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrS2[iZ] = H((Object[]) obj3, i11, i10, p0Var);
        return objArrS2;
    }

    public final Object I(Object[] objArr, int i9, int i10, int i11) {
        int i12 = this.z - i9;
        if (i12 == 1) {
            Object obj = this.f4312y[0];
            y(i9, i10, objArr);
            return obj;
        }
        Object[] objArr2 = this.f4312y;
        Object obj2 = objArr2[i11];
        Object[] objArrS = s(objArr2);
        k.D(i11, i11 + 1, i12, objArr2, objArrS);
        objArrS[i12 - 1] = null;
        this.f4311x = objArr;
        this.f4312y = objArrS;
        this.z = (i9 + i12) - 1;
        this.f4309v = i10;
        return obj2;
    }

    public final int J() {
        int i9 = this.z;
        if (i9 <= 32) {
            return 0;
        }
        return (i9 - 1) & (-32);
    }

    public final Object[] K(Object[] objArr, int i9, int i10, Object obj, p0 p0Var) {
        int iZ = q4.a.Z(i10, i9);
        Object[] objArrS = s(objArr);
        if (i9 != 0) {
            Object obj2 = objArrS[iZ];
            v4.d.k(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrS[iZ] = K((Object[]) obj2, i9 - 5, i10, obj, p0Var);
            return objArrS;
        }
        if (objArrS != objArr) {
            ((AbstractList) this).modCount++;
        }
        p0Var.f1840t = objArrS[iZ];
        objArrS[iZ] = obj;
        return objArrS;
    }

    public final void L(Collection collection, int i9, Object[] objArr, int i10, Object[][] objArr2, int i11, Object[] objArr3) {
        Object[] objArrU;
        if (i11 < 1) {
            throw new IllegalStateException("Check failed.".toString());
        }
        Object[] objArrS = s(objArr);
        objArr2[0] = objArrS;
        int i12 = i9 & 31;
        int size = ((collection.size() + i9) - 1) & 31;
        int i13 = (i10 - i12) + size;
        if (i13 < 32) {
            k.D(size + 1, i12, i10, objArrS, objArr3);
        } else {
            int i14 = i13 - 31;
            if (i11 == 1) {
                objArrU = objArrS;
            } else {
                objArrU = u();
                i11--;
                objArr2[i11] = objArrU;
            }
            int i15 = i10 - i14;
            k.D(0, i15, i10, objArrS, objArr3);
            k.D(size + 1, i12, i15, objArrS, objArrU);
            objArr3 = objArrU;
        }
        Iterator it = collection.iterator();
        g(objArrS, i12, it);
        for (int i16 = 1; i16 < i11; i16++) {
            Object[] objArrU2 = u();
            g(objArrU2, 0, it);
            objArr2[i16] = objArrU2;
        }
        g(objArr3, 0, it);
    }

    public final int M() {
        int i9 = this.z;
        return i9 <= 32 ? i9 : i9 - ((i9 - 1) & (-32));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i9, Object obj) {
        v4.d.o(i9, this.z);
        if (i9 == this.z) {
            add(obj);
            return;
        }
        int i10 = 1;
        ((AbstractList) this).modCount++;
        int iJ = J();
        if (i9 >= iJ) {
            p(i9 - iJ, obj, this.f4311x);
            return;
        }
        p0 p0Var = new p0(i10, (Object) null);
        Object[] objArr = this.f4311x;
        v4.d.j(objArr);
        p(0, p0Var.g(), o(objArr, this.f4309v, i9, obj, p0Var));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i9, Collection collection) {
        Object[] objArrU;
        v4.d.m(collection, "elements");
        v4.d.o(i9, this.z);
        if (i9 == this.z) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i10 = (i9 >> 5) << 5;
        int size = ((collection.size() + (this.z - i10)) - 1) / 32;
        if (size == 0) {
            int i11 = i9 & 31;
            int size2 = ((collection.size() + i9) - 1) & 31;
            Object[] objArr = this.f4312y;
            Object[] objArrS = s(objArr);
            k.D(size2 + 1, i11, M(), objArr, objArrS);
            g(objArrS, i11, collection.iterator());
            this.f4312y = objArrS;
        } else {
            Object[][] objArr2 = new Object[size][];
            int iM = M();
            int size3 = collection.size() + this.z;
            if (size3 > 32) {
                size3 -= (size3 - 1) & (-32);
            }
            if (i9 >= J()) {
                objArrU = u();
                L(collection, i9, this.f4312y, iM, objArr2, size, objArrU);
            } else if (size3 > iM) {
                int i12 = size3 - iM;
                objArrU = t(i12, this.f4312y);
                n(collection, i9, i12, objArr2, size, objArrU);
            } else {
                Object[] objArr3 = this.f4312y;
                objArrU = u();
                int i13 = iM - size3;
                k.D(0, i13, iM, objArr3, objArrU);
                int i14 = 32 - i13;
                Object[] objArrT = t(i14, this.f4312y);
                int i15 = size - 1;
                objArr2[i15] = objArrT;
                n(collection, i9, i14, objArr2, i15, objArrT);
            }
            this.f4311x = A(this.f4311x, i10, objArr2);
            this.f4312y = objArrU;
        }
        this.z = collection.size() + this.z;
        return true;
    }

    @Override // z6.f
    public final int b() {
        return this.z;
    }

    @Override // z6.f
    public final Object d(int i9) {
        v4.d.i(i9, this.z);
        int i10 = 1;
        ((AbstractList) this).modCount++;
        int iJ = J();
        if (i9 >= iJ) {
            return I(this.f4311x, iJ, this.f4309v, i9 - iJ);
        }
        p0 p0Var = new p0(i10, this.f4312y[0]);
        Object[] objArr = this.f4311x;
        v4.d.j(objArr);
        I(H(objArr, this.f4309v, i9, p0Var), iJ, this.f4309v, 0);
        return p0Var.g();
    }

    public final e0.d f() {
        e0.d eVar;
        Object[] objArr = this.f4311x;
        if (objArr == this.f4307t && this.f4312y == this.f4308u) {
            eVar = this.f4306s;
        } else {
            this.f4310w = new s5.e(12);
            this.f4307t = objArr;
            Object[] objArr2 = this.f4312y;
            this.f4308u = objArr2;
            if (objArr != null) {
                v4.d.j(objArr);
                eVar = new e(this.z, this.f4309v, objArr, this.f4312y);
            } else if (objArr2.length == 0) {
                eVar = i.f4319t;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr2, this.z);
                v4.d.l(objArrCopyOf, "copyOf(this, newSize)");
                eVar = new i(objArrCopyOf);
            }
        }
        this.f4306s = eVar;
        return eVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i9) {
        Object[] objArr;
        v4.d.i(i9, this.z);
        if (J() <= i9) {
            objArr = this.f4312y;
        } else {
            objArr = this.f4311x;
            v4.d.j(objArr);
            for (int i10 = this.f4309v; i10 > 0; i10 -= 5) {
                Object obj = objArr[q4.a.Z(i9, i10)];
                v4.d.k(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr = (Object[]) obj;
            }
        }
        return objArr[i9 & 31];
    }

    public final int h() {
        return ((AbstractList) this).modCount;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public final void n(Collection collection, int i9, int i10, Object[][] objArr, int i11, Object[] objArr2) {
        if (this.f4311x == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        int i12 = i9 >> 5;
        a aVarR = r(J() >> 5);
        int i13 = i11;
        Object[] objArrT = objArr2;
        while (aVarR.f4296s - 1 != i12) {
            Object[] objArr3 = (Object[]) aVarR.previous();
            k.D(0, 32 - i10, 32, objArr3, objArrT);
            objArrT = t(i10, objArr3);
            i13--;
            objArr[i13] = objArrT;
        }
        Object[] objArr4 = (Object[]) aVarR.previous();
        int iJ = i11 - (((J() >> 5) - 1) - i12);
        if (iJ < i11) {
            objArr2 = objArr[iJ];
            v4.d.j(objArr2);
        }
        L(collection, i9, objArr4, 32, objArr, iJ, objArr2);
    }

    public final Object[] o(Object[] objArr, int i9, int i10, Object obj, p0 p0Var) {
        Object obj2;
        int iZ = q4.a.Z(i10, i9);
        if (i9 == 0) {
            p0Var.f1840t = objArr[31];
            Object[] objArrS = s(objArr);
            k.D(iZ + 1, iZ, 31, objArr, objArrS);
            objArrS[iZ] = obj;
            return objArrS;
        }
        Object[] objArrS2 = s(objArr);
        int i11 = i9 - 5;
        Object obj3 = objArrS2[iZ];
        v4.d.k(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrS2[iZ] = o((Object[]) obj3, i11, i10, obj, p0Var);
        while (true) {
            iZ++;
            if (iZ >= 32 || (obj2 = objArrS2[iZ]) == null) {
                break;
            }
            objArrS2[iZ] = o((Object[]) obj2, i11, 0, p0Var.g(), p0Var);
        }
        return objArrS2;
    }

    public final void p(int i9, Object obj, Object[] objArr) {
        int iM = M();
        Object[] objArrS = s(this.f4312y);
        if (iM >= 32) {
            Object[] objArr2 = this.f4312y;
            Object obj2 = objArr2[31];
            k.D(i9 + 1, i9, 31, objArr2, objArrS);
            objArrS[i9] = obj;
            B(objArr, objArrS, v(obj2));
            return;
        }
        k.D(i9 + 1, i9, iM, this.f4312y, objArrS);
        objArrS[i9] = obj;
        this.f4311x = objArr;
        this.f4312y = objArrS;
        this.z++;
    }

    public final boolean q(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f4310w;
    }

    public final a r(int i9) {
        if (this.f4311x == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        int iJ = J() >> 5;
        v4.d.o(i9, iJ);
        int i10 = this.f4309v;
        if (i10 == 0) {
            Object[] objArr = this.f4311x;
            v4.d.j(objArr);
            return new d(i9, objArr);
        }
        Object[] objArr2 = this.f4311x;
        v4.d.j(objArr2);
        return new j(objArr2, i9, iJ, i10 / 5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        v4.d.m(collection, "elements");
        return G(new b(1, collection));
    }

    public final Object[] s(Object[] objArr) {
        if (objArr == null) {
            return u();
        }
        if (q(objArr)) {
            return objArr;
        }
        Object[] objArrU = u();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        k.F(objArr, objArrU, 0, length, 6);
        return objArrU;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i9, Object obj) {
        v4.d.i(i9, this.z);
        int i10 = 1;
        if (J() > i9) {
            p0 p0Var = new p0(i10, (Object) null);
            Object[] objArr = this.f4311x;
            v4.d.j(objArr);
            this.f4311x = K(objArr, this.f4309v, i9, obj, p0Var);
            return p0Var.g();
        }
        Object[] objArrS = s(this.f4312y);
        if (objArrS != this.f4312y) {
            ((AbstractList) this).modCount++;
        }
        int i11 = i9 & 31;
        Object obj2 = objArrS[i11];
        objArrS[i11] = obj;
        this.f4312y = objArrS;
        return obj2;
    }

    public final Object[] t(int i9, Object[] objArr) {
        if (q(objArr)) {
            k.D(i9, 0, 32 - i9, objArr, objArr);
            return objArr;
        }
        Object[] objArrU = u();
        k.D(i9, 0, 32 - i9, objArr, objArrU);
        return objArrU;
    }

    public final Object[] u() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f4310w;
        return objArr;
    }

    public final Object[] v(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f4310w;
        return objArr;
    }

    public final Object[] w(int i9, int i10, Object[] objArr) {
        if (i10 < 0) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (i10 == 0) {
            return objArr;
        }
        int iZ = q4.a.Z(i9, i10);
        Object obj = objArr[iZ];
        v4.d.k(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object objW = w(i9, i10 - 5, (Object[]) obj);
        if (iZ < 31) {
            int i11 = iZ + 1;
            if (objArr[i11] != null) {
                if (q(objArr)) {
                    Arrays.fill(objArr, i11, 32, (Object) null);
                }
                Object[] objArrU = u();
                k.D(0, 0, i11, objArr, objArrU);
                objArr = objArrU;
            }
        }
        if (objW == objArr[iZ]) {
            return objArr;
        }
        Object[] objArrS = s(objArr);
        objArrS[iZ] = objW;
        return objArrS;
    }

    public final Object[] x(Object[] objArr, int i9, int i10, p0 p0Var) {
        Object[] objArrX;
        int iZ = q4.a.Z(i10 - 1, i9);
        if (i9 == 5) {
            p0Var.f1840t = objArr[iZ];
            objArrX = null;
        } else {
            Object obj = objArr[iZ];
            v4.d.k(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrX = x((Object[]) obj, i9 - 5, i10, p0Var);
        }
        if (objArrX == null && iZ == 0) {
            return null;
        }
        Object[] objArrS = s(objArr);
        objArrS[iZ] = objArrX;
        return objArrS;
    }

    public final void y(int i9, int i10, Object[] objArr) {
        Object obj = null;
        if (i10 == 0) {
            this.f4311x = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.f4312y = objArr;
            this.z = i9;
            this.f4309v = i10;
            return;
        }
        p0 p0Var = new p0(1, obj);
        v4.d.j(objArr);
        Object[] objArrX = x(objArr, i10, i9, p0Var);
        v4.d.j(objArrX);
        Object objG = p0Var.g();
        v4.d.k(objG, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.f4312y = (Object[]) objG;
        this.z = i9;
        if (objArrX[1] == null) {
            this.f4311x = (Object[]) objArrX[0];
            i10 -= 5;
        } else {
            this.f4311x = objArrX;
        }
        this.f4309v = i10;
    }

    public final Object[] z(Object[] objArr, int i9, int i10, Iterator it) {
        if (!it.hasNext()) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (i10 < 0) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (i10 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrS = s(objArr);
        int iZ = q4.a.Z(i9, i10);
        int i11 = i10 - 5;
        objArrS[iZ] = z((Object[]) objArrS[iZ], i9, i11, it);
        while (true) {
            iZ++;
            if (iZ >= 32 || !it.hasNext()) {
                break;
            }
            objArrS[iZ] = z((Object[]) objArrS[iZ], 0, i11, it);
        }
        return objArrS;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iM = M();
        if (iM < 32) {
            Object[] objArrS = s(this.f4312y);
            objArrS[iM] = obj;
            this.f4312y = objArrS;
            this.z = b() + 1;
        } else {
            B(this.f4311x, this.f4312y, v(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        v4.d.m(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iM = M();
        Iterator it = collection.iterator();
        if (32 - iM >= collection.size()) {
            Object[] objArrS = s(this.f4312y);
            g(objArrS, iM, it);
            this.f4312y = objArrS;
        } else {
            int size = ((collection.size() + iM) - 1) / 32;
            Object[][] objArr = new Object[size][];
            Object[] objArrS2 = s(this.f4312y);
            g(objArrS2, iM, it);
            objArr[0] = objArrS2;
            for (int i9 = 1; i9 < size; i9++) {
                Object[] objArrU = u();
                g(objArrU, 0, it);
                objArr[i9] = objArrU;
            }
            this.f4311x = A(this.f4311x, J(), objArr);
            Object[] objArrU2 = u();
            g(objArrU2, 0, it);
            this.f4312y = objArrU2;
        }
        this.z = collection.size() + this.z;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i9) {
        v4.d.o(i9, b());
        return new h(this, i9);
    }
}
