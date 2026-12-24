package f0;

import androidx.recyclerview.widget.p0;
import java.util.Arrays;
import java.util.ListIterator;
import z6.k;

/* JADX INFO: loaded from: classes.dex */
public final class e extends c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Object[] f4302s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object[] f4303t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f4304u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f4305v;

    public e(int i9, int i10, Object[] objArr, Object[] objArr2) {
        v4.d.m(objArr, "root");
        v4.d.m(objArr2, "tail");
        this.f4302s = objArr;
        this.f4303t = objArr2;
        this.f4304u = i9;
        this.f4305v = i10;
        if (b() > 32) {
            return;
        }
        throw new IllegalArgumentException(("Trie-based persistent vector should have at least 33 elements, got " + b()).toString());
    }

    public static Object[] f(Object[] objArr, int i9, int i10, Object obj, p0 p0Var) {
        Object[] objArrCopyOf;
        int iZ = q4.a.Z(i10, i9);
        if (i9 == 0) {
            if (iZ == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                v4.d.l(objArrCopyOf, "copyOf(this, newSize)");
            }
            k.D(iZ + 1, iZ, 31, objArr, objArrCopyOf);
            p0Var.f1840t = objArr[31];
            objArrCopyOf[iZ] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        v4.d.l(objArrCopyOf2, "copyOf(this, newSize)");
        int i11 = i9 - 5;
        Object obj2 = objArr[iZ];
        v4.d.k(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iZ] = f((Object[]) obj2, i11, i10, obj, p0Var);
        while (true) {
            iZ++;
            if (iZ >= 32 || objArrCopyOf2[iZ] == null) {
                break;
            }
            Object obj3 = objArr[iZ];
            v4.d.k(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf2[iZ] = f((Object[]) obj3, i11, 0, p0Var.g(), p0Var);
        }
        return objArrCopyOf2;
    }

    public static Object[] h(Object[] objArr, int i9, int i10, p0 p0Var) {
        Object[] objArrH;
        int iZ = q4.a.Z(i10, i9);
        if (i9 == 5) {
            p0Var.f1840t = objArr[iZ];
            objArrH = null;
        } else {
            Object obj = objArr[iZ];
            v4.d.k(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrH = h((Object[]) obj, i9 - 5, i10, p0Var);
        }
        if (objArrH == null && iZ == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        v4.d.l(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[iZ] = objArrH;
        return objArrCopyOf;
    }

    public static Object[] s(int i9, int i10, Object obj, Object[] objArr) {
        int iZ = q4.a.Z(i10, i9);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        v4.d.l(objArrCopyOf, "copyOf(this, newSize)");
        if (i9 == 0) {
            objArrCopyOf[iZ] = obj;
        } else {
            Object obj2 = objArrCopyOf[iZ];
            v4.d.k(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf[iZ] = s(i9 - 5, i10, obj, (Object[]) obj2);
        }
        return objArrCopyOf;
    }

    @Override // java.util.List, e0.d
    public final e0.d add(int i9, Object obj) {
        int i10 = this.f4304u;
        v4.d.o(i9, i10);
        if (i9 == i10) {
            return add(obj);
        }
        int iR = r();
        Object[] objArr = this.f4302s;
        if (i9 >= iR) {
            return g(i9 - iR, obj, objArr);
        }
        p0 p0Var = new p0(1, (Object) null);
        return g(0, p0Var.g(), f(objArr, this.f4305v, i9, obj, p0Var));
    }

    @Override // z6.a
    public final int b() {
        return this.f4304u;
    }

    @Override // e0.d
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final f m() {
        return new f(this, this.f4302s, this.f4303t, this.f4305v);
    }

    public final e g(int i9, Object obj, Object[] objArr) {
        int iR = r();
        int i10 = this.f4304u;
        int i11 = i10 - iR;
        Object[] objArr2 = this.f4303t;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        v4.d.l(objArrCopyOf, "copyOf(this, newSize)");
        if (i11 < 32) {
            k.D(i9 + 1, i9, i11, objArr2, objArrCopyOf);
            objArrCopyOf[i9] = obj;
            return new e(i10 + 1, this.f4305v, objArr, objArrCopyOf);
        }
        Object obj2 = objArr2[31];
        k.D(i9 + 1, i9, i11 - 1, objArr2, objArrCopyOf);
        objArrCopyOf[i9] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return n(objArr, objArrCopyOf, objArr3);
    }

    @Override // java.util.List
    public final Object get(int i9) {
        Object[] objArr;
        v4.d.i(i9, this.f4304u);
        if (r() <= i9) {
            objArr = this.f4303t;
        } else {
            objArr = this.f4302s;
            for (int i10 = this.f4305v; i10 > 0; i10 -= 5) {
                Object obj = objArr[q4.a.Z(i9, i10)];
                v4.d.k(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr = (Object[]) obj;
            }
        }
        return objArr[i9 & 31];
    }

    @Override // e0.d
    public final e0.d k(b bVar) {
        f fVarM = m();
        fVarM.G(bVar);
        return fVarM.f();
    }

    @Override // e0.d
    public final e0.d l(int i9) {
        v4.d.i(i9, this.f4304u);
        int iR = r();
        Object[] objArr = this.f4302s;
        int i10 = this.f4305v;
        if (i9 >= iR) {
            return q(objArr, iR, i10, i9 - iR);
        }
        return q(p(objArr, i10, i9, new p0(1, this.f4303t[0])), iR, i10, 0);
    }

    @Override // z6.d, java.util.List
    public final ListIterator listIterator(int i9) {
        v4.d.o(i9, b());
        return new g(i9, b(), (this.f4305v / 5) + 1, this.f4302s, this.f4303t);
    }

    public final e n(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i9 = this.f4304u;
        int i10 = i9 >> 5;
        int i11 = this.f4305v;
        if (i10 <= (1 << i11)) {
            return new e(i9 + 1, i11, o(i11, objArr, objArr2), objArr3);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i12 = i11 + 5;
        return new e(i9 + 1, i12, o(i12, objArr4, objArr2), objArr3);
    }

    public final Object[] o(int i9, Object[] objArr, Object[] objArr2) {
        Object[] objArrCopyOf;
        int iZ = q4.a.Z(b() - 1, i9);
        if (objArr != null) {
            objArrCopyOf = Arrays.copyOf(objArr, 32);
            v4.d.l(objArrCopyOf, "copyOf(this, newSize)");
        } else {
            objArrCopyOf = new Object[32];
        }
        if (i9 == 5) {
            objArrCopyOf[iZ] = objArr2;
        } else {
            objArrCopyOf[iZ] = o(i9 - 5, (Object[]) objArrCopyOf[iZ], objArr2);
        }
        return objArrCopyOf;
    }

    public final Object[] p(Object[] objArr, int i9, int i10, p0 p0Var) {
        Object[] objArrCopyOf;
        int iZ = q4.a.Z(i10, i9);
        if (i9 == 0) {
            if (iZ == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                v4.d.l(objArrCopyOf, "copyOf(this, newSize)");
            }
            k.D(iZ, iZ + 1, 32, objArr, objArrCopyOf);
            objArrCopyOf[31] = p0Var.g();
            p0Var.f1840t = objArr[iZ];
            return objArrCopyOf;
        }
        int iZ2 = objArr[31] == null ? q4.a.Z(r() - 1, i9) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        v4.d.l(objArrCopyOf2, "copyOf(this, newSize)");
        int i11 = i9 - 5;
        int i12 = iZ + 1;
        if (i12 <= iZ2) {
            while (true) {
                Object obj = objArrCopyOf2[iZ2];
                v4.d.k(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrCopyOf2[iZ2] = p((Object[]) obj, i11, 0, p0Var);
                if (iZ2 == i12) {
                    break;
                }
                iZ2--;
            }
        }
        Object obj2 = objArrCopyOf2[iZ];
        v4.d.k(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iZ] = p((Object[]) obj2, i11, i10, p0Var);
        return objArrCopyOf2;
    }

    public final c q(Object[] objArr, int i9, int i10, int i11) {
        e eVar;
        int i12 = this.f4304u - i9;
        int i13 = 1;
        Object obj = null;
        if (i12 != 1) {
            Object[] objArr2 = this.f4303t;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            v4.d.l(objArrCopyOf, "copyOf(this, newSize)");
            int i14 = i12 - 1;
            if (i11 < i14) {
                k.D(i11, i11 + 1, i12, objArr2, objArrCopyOf);
            }
            objArrCopyOf[i14] = null;
            return new e((i9 + i12) - 1, i10, objArr, objArrCopyOf);
        }
        if (i10 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
                v4.d.l(objArr, "copyOf(this, newSize)");
            }
            return new i(objArr);
        }
        p0 p0Var = new p0(i13, obj);
        Object[] objArrH = h(objArr, i10, i9 - 1, p0Var);
        v4.d.j(objArrH);
        Object objG = p0Var.g();
        v4.d.k(objG, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr3 = (Object[]) objG;
        if (objArrH[1] == null) {
            Object obj2 = objArrH[0];
            v4.d.k(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            eVar = new e(i9, i10 - 5, (Object[]) obj2, objArr3);
        } else {
            eVar = new e(i9, i10, objArrH, objArr3);
        }
        return eVar;
    }

    public final int r() {
        return (this.f4304u - 1) & (-32);
    }

    @Override // z6.d, java.util.List, e0.d
    public final e0.d set(int i9, Object obj) {
        int i10 = this.f4304u;
        v4.d.i(i9, i10);
        int iR = r();
        Object[] objArr = this.f4302s;
        Object[] objArr2 = this.f4303t;
        int i11 = this.f4305v;
        if (iR > i9) {
            return new e(i10, i11, s(i11, i9, obj, objArr), objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        v4.d.l(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[i9 & 31] = obj;
        return new e(i10, i11, objArr, objArrCopyOf);
    }

    @Override // java.util.Collection, java.util.List, e0.d
    public final e0.d add(Object obj) {
        int iR = r();
        int i9 = this.f4304u;
        int i10 = i9 - iR;
        Object[] objArr = this.f4302s;
        Object[] objArr2 = this.f4303t;
        if (i10 >= 32) {
            Object[] objArr3 = new Object[32];
            objArr3[0] = obj;
            return n(objArr, objArr2, objArr3);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        v4.d.l(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[i10] = obj;
        return new e(i9 + 1, this.f4305v, objArr, objArrCopyOf);
    }
}
