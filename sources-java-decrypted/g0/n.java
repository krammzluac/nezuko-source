package g0;

import androidx.recyclerview.widget.p0;
import d.g0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n f4456e = new n(0, 0, new Object[0], null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s5.e f4459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f4460d;

    public n(int i9, int i10, Object[] objArr, s5.e eVar) {
        this.f4457a = i9;
        this.f4458b = i10;
        this.f4459c = eVar;
        this.f4460d = objArr;
    }

    public static n j(int i9, Object obj, Object obj2, int i10, Object obj3, Object obj4, int i11, s5.e eVar) {
        if (i11 > 30) {
            return new n(0, 0, new Object[]{obj, obj2, obj3, obj4}, eVar);
        }
        int iP = j7.h.p(i9, i11);
        int iP2 = j7.h.p(i10, i11);
        if (iP == iP2) {
            return new n(0, 1 << iP, new Object[]{j(i9, obj, obj2, i10, obj3, obj4, i11 + 5, eVar)}, eVar);
        }
        Object[] objArr = new Object[4];
        if (iP < iP2) {
            objArr[0] = obj;
            objArr[1] = obj2;
            objArr[2] = obj3;
            objArr[3] = obj4;
        } else {
            objArr[0] = obj3;
            objArr[1] = obj4;
            objArr[2] = obj;
            objArr[3] = obj2;
        }
        return new n((1 << iP) | (1 << iP2), 0, objArr, eVar);
    }

    public final Object[] a(int i9, int i10, int i11, Object obj, Object obj2, int i12, s5.e eVar) {
        Object obj3 = this.f4460d[i9];
        n nVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i9), i11, obj, obj2, i12 + 5, eVar);
        int iT = t(i10);
        int i13 = iT + 1;
        Object[] objArr = this.f4460d;
        Object[] objArr2 = new Object[objArr.length - 1];
        z6.k.F(objArr, objArr2, 0, i9, 6);
        z6.k.D(i9, i9 + 2, i13, objArr, objArr2);
        objArr2[iT - 1] = nVarJ;
        z6.k.D(iT, i13, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public final int b() {
        if (this.f4458b == 0) {
            return this.f4460d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.f4457a);
        int length = this.f4460d.length;
        for (int i9 = iBitCount * 2; i9 < length; i9++) {
            iBitCount += s(i9).b();
        }
        return iBitCount;
    }

    public final boolean c(Object obj) {
        o7.c cVarM0 = v4.d.m0(v4.d.v0(0, this.f4460d.length), 2);
        int i9 = cVarM0.f6869s;
        int i10 = cVarM0.f6870t;
        int i11 = cVarM0.f6871u;
        if ((i11 > 0 && i9 <= i10) || (i11 < 0 && i10 <= i9)) {
            while (!v4.d.c(obj, this.f4460d[i9])) {
                if (i9 != i10) {
                    i9 += i11;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(int i9, int i10, Object obj) {
        int iP = 1 << j7.h.p(i9, i10);
        if (h(iP)) {
            return v4.d.c(obj, this.f4460d[f(iP)]);
        }
        if (!i(iP)) {
            return false;
        }
        n nVarS = s(t(iP));
        return i10 == 30 ? nVarS.c(obj) : nVarS.d(i9, i10 + 5, obj);
    }

    public final boolean e(n nVar) {
        if (this == nVar) {
            return true;
        }
        if (this.f4458b != nVar.f4458b || this.f4457a != nVar.f4457a) {
            return false;
        }
        int length = this.f4460d.length;
        for (int i9 = 0; i9 < length; i9++) {
            if (this.f4460d[i9] != nVar.f4460d[i9]) {
                return false;
            }
        }
        return true;
    }

    public final int f(int i9) {
        return Integer.bitCount((i9 - 1) & this.f4457a) * 2;
    }

    public final Object g(int i9, int i10, Object obj) {
        int iP = 1 << j7.h.p(i9, i10);
        if (h(iP)) {
            int iF = f(iP);
            if (v4.d.c(obj, this.f4460d[iF])) {
                return x(iF);
            }
            return null;
        }
        if (!i(iP)) {
            return null;
        }
        n nVarS = s(t(iP));
        if (i10 != 30) {
            return nVarS.g(i9, i10 + 5, obj);
        }
        o7.c cVarM0 = v4.d.m0(v4.d.v0(0, nVarS.f4460d.length), 2);
        int i11 = cVarM0.f6869s;
        int i12 = cVarM0.f6870t;
        int i13 = cVarM0.f6871u;
        if ((i13 <= 0 || i11 > i12) && (i13 >= 0 || i12 > i11)) {
            return null;
        }
        while (!v4.d.c(obj, nVarS.f4460d[i11])) {
            if (i11 == i12) {
                return null;
            }
            i11 += i13;
        }
        return nVarS.x(i11);
    }

    public final boolean h(int i9) {
        return (i9 & this.f4457a) != 0;
    }

    public final boolean i(int i9) {
        return (i9 & this.f4458b) != 0;
    }

    public final n k(int i9, e eVar) {
        eVar.d(eVar.f4443x - 1);
        eVar.f4441v = x(i9);
        Object[] objArr = this.f4460d;
        if (objArr.length == 2) {
            return null;
        }
        s5.e eVar2 = eVar.f4439t;
        s5.e eVar3 = this.f4459c;
        Object[] objArrJ = j7.h.j(i9, objArr);
        if (eVar3 != eVar2) {
            return new n(0, 0, objArrJ, eVar.f4439t);
        }
        this.f4460d = objArrJ;
        return this;
    }

    public final n l(int i9, Object obj, Object obj2, int i10, e eVar) {
        n nVarL;
        v4.d.m(eVar, "mutator");
        int iP = 1 << j7.h.p(i9, i10);
        boolean zH = h(iP);
        s5.e eVar2 = this.f4459c;
        if (zH) {
            int iF = f(iP);
            if (!v4.d.c(obj, this.f4460d[iF])) {
                eVar.d(eVar.f4443x + 1);
                s5.e eVar3 = eVar.f4439t;
                if (eVar2 != eVar3) {
                    return new n(this.f4457a ^ iP, this.f4458b | iP, a(iF, iP, i9, obj, obj2, i10, eVar3), eVar3);
                }
                this.f4460d = a(iF, iP, i9, obj, obj2, i10, eVar3);
                this.f4457a ^= iP;
                this.f4458b |= iP;
                return this;
            }
            eVar.f4441v = x(iF);
            if (x(iF) == obj2) {
                return this;
            }
            if (eVar2 == eVar.f4439t) {
                this.f4460d[iF + 1] = obj2;
                return this;
            }
            eVar.f4442w++;
            Object[] objArr = this.f4460d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            v4.d.l(objArrCopyOf, "copyOf(this, size)");
            objArrCopyOf[iF + 1] = obj2;
            return new n(this.f4457a, this.f4458b, objArrCopyOf, eVar.f4439t);
        }
        if (!i(iP)) {
            eVar.d(eVar.f4443x + 1);
            s5.e eVar4 = eVar.f4439t;
            int iF2 = f(iP);
            if (eVar2 != eVar4) {
                return new n(this.f4457a | iP, this.f4458b, j7.h.i(this.f4460d, iF2, obj, obj2), eVar4);
            }
            this.f4460d = j7.h.i(this.f4460d, iF2, obj, obj2);
            this.f4457a |= iP;
            return this;
        }
        int iT = t(iP);
        n nVarS = s(iT);
        if (i10 == 30) {
            o7.c cVarM0 = v4.d.m0(v4.d.v0(0, nVarS.f4460d.length), 2);
            int i11 = cVarM0.f6869s;
            int i12 = cVarM0.f6870t;
            int i13 = cVarM0.f6871u;
            if ((i13 <= 0 || i11 > i12) && (i13 >= 0 || i12 > i11)) {
                eVar.d(eVar.f4443x + 1);
                nVarL = new n(0, 0, j7.h.i(nVarS.f4460d, 0, obj, obj2), eVar.f4439t);
            } else {
                while (true) {
                    if (!v4.d.c(obj, nVarS.f4460d[i11])) {
                        if (i11 == i12) {
                            break;
                        }
                        i11 += i13;
                    } else {
                        eVar.f4441v = nVarS.x(i11);
                        if (nVarS.f4459c == eVar.f4439t) {
                            nVarS.f4460d[i11 + 1] = obj2;
                            nVarL = nVarS;
                        } else {
                            eVar.f4442w++;
                            Object[] objArr2 = nVarS.f4460d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                            v4.d.l(objArrCopyOf2, "copyOf(this, size)");
                            objArrCopyOf2[i11 + 1] = obj2;
                            nVarL = new n(0, 0, objArrCopyOf2, eVar.f4439t);
                        }
                    }
                }
                eVar.d(eVar.f4443x + 1);
                nVarL = new n(0, 0, j7.h.i(nVarS.f4460d, 0, obj, obj2), eVar.f4439t);
            }
        } else {
            nVarL = nVarS.l(i9, obj, obj2, i10 + 5, eVar);
        }
        return nVarS == nVarL ? this : r(iT, nVarL, eVar.f4439t);
    }

    public final n m(n nVar, int i9, i0.a aVar, e eVar) {
        n nVar2;
        Object[] objArr;
        int i10;
        int i11;
        n nVarJ;
        int i12;
        v4.d.m(eVar, "mutator");
        if (this == nVar) {
            aVar.f5141a += b();
            return this;
        }
        if (i9 > 30) {
            s5.e eVar2 = eVar.f4439t;
            Object[] objArr2 = this.f4460d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + nVar.f4460d.length);
            v4.d.l(objArrCopyOf, "copyOf(this, newSize)");
            int length = this.f4460d.length;
            o7.c cVarM0 = v4.d.m0(v4.d.v0(0, nVar.f4460d.length), 2);
            int i13 = cVarM0.f6869s;
            int i14 = cVarM0.f6870t;
            int i15 = cVarM0.f6871u;
            if ((i15 > 0 && i13 <= i14) || (i15 < 0 && i14 <= i13)) {
                while (true) {
                    if (c(nVar.f4460d[i13])) {
                        aVar.f5141a++;
                    } else {
                        Object[] objArr3 = nVar.f4460d;
                        objArrCopyOf[length] = objArr3[i13];
                        objArrCopyOf[length + 1] = objArr3[i13 + 1];
                        length += 2;
                    }
                    if (i13 == i14) {
                        break;
                    }
                    i13 += i15;
                }
            }
            if (length == this.f4460d.length) {
                return this;
            }
            if (length == nVar.f4460d.length) {
                return nVar;
            }
            if (length == objArrCopyOf.length) {
                return new n(0, 0, objArrCopyOf, eVar2);
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
            v4.d.l(objArrCopyOf2, "copyOf(this, newSize)");
            return new n(0, 0, objArrCopyOf2, eVar2);
        }
        int i16 = this.f4458b | nVar.f4458b;
        int i17 = this.f4457a;
        int i18 = nVar.f4457a;
        int i19 = (i17 ^ i18) & (~i16);
        int i20 = i17 & i18;
        int i21 = i19;
        while (i20 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i20);
            if (v4.d.c(this.f4460d[f(iLowestOneBit)], nVar.f4460d[nVar.f(iLowestOneBit)])) {
                i21 |= iLowestOneBit;
            } else {
                i16 |= iLowestOneBit;
            }
            i20 ^= iLowestOneBit;
        }
        if ((i16 & i21) != 0) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (v4.d.c(this.f4459c, eVar.f4439t) && this.f4457a == i21 && this.f4458b == i16) {
            nVar2 = this;
        } else {
            nVar2 = new n(i21, i16, new Object[Integer.bitCount(i16) + (Integer.bitCount(i21) * 2)], null);
        }
        int i22 = i16;
        int i23 = 0;
        while (i22 != 0) {
            int iLowestOneBit2 = Integer.lowestOneBit(i22);
            Object[] objArr4 = nVar2.f4460d;
            int length2 = (objArr4.length - 1) - i23;
            if (i(iLowestOneBit2)) {
                nVarJ = s(t(iLowestOneBit2));
                if (nVar.i(iLowestOneBit2)) {
                    nVarJ = nVarJ.m(nVar.s(nVar.t(iLowestOneBit2)), i9 + 5, aVar, eVar);
                } else if (nVar.h(iLowestOneBit2)) {
                    int iF = nVar.f(iLowestOneBit2);
                    Object obj = nVar.f4460d[iF];
                    Object objX = nVar.x(iF);
                    int i24 = eVar.f4443x;
                    objArr = objArr4;
                    i10 = i21;
                    i11 = iLowestOneBit2;
                    nVarJ = nVarJ.l(obj != null ? obj.hashCode() : 0, obj, objX, i9 + 5, eVar);
                    if (eVar.f4443x == i24) {
                        i12 = aVar.f5141a;
                        aVar.f5141a = i12 + 1;
                    }
                }
                objArr = objArr4;
                i10 = i21;
                i11 = iLowestOneBit2;
            } else {
                objArr = objArr4;
                i10 = i21;
                i11 = iLowestOneBit2;
                if (nVar.i(i11)) {
                    nVarJ = nVar.s(nVar.t(i11));
                    if (h(i11)) {
                        int iF2 = f(i11);
                        Object obj2 = this.f4460d[iF2];
                        int i25 = i9 + 5;
                        if (nVarJ.d(obj2 != null ? obj2.hashCode() : 0, i25, obj2)) {
                            i12 = aVar.f5141a;
                            aVar.f5141a = i12 + 1;
                        } else {
                            nVarJ = nVarJ.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(iF2), i25, eVar);
                        }
                    }
                } else {
                    int iF3 = f(i11);
                    Object obj3 = this.f4460d[iF3];
                    Object objX2 = x(iF3);
                    int iF4 = nVar.f(i11);
                    Object obj4 = nVar.f4460d[iF4];
                    nVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, objX2, obj4 != null ? obj4.hashCode() : 0, obj4, nVar.x(iF4), i9 + 5, eVar.f4439t);
                }
            }
            objArr[length2] = nVarJ;
            i23++;
            i22 ^= i11;
            i21 = i10;
        }
        int i26 = 0;
        while (i21 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i21);
            int i27 = i26 * 2;
            if (nVar.h(iLowestOneBit3)) {
                int iF5 = nVar.f(iLowestOneBit3);
                Object[] objArr5 = nVar2.f4460d;
                objArr5[i27] = nVar.f4460d[iF5];
                objArr5[i27 + 1] = nVar.x(iF5);
                if (h(iLowestOneBit3)) {
                    aVar.f5141a++;
                }
            } else {
                int iF6 = f(iLowestOneBit3);
                Object[] objArr6 = nVar2.f4460d;
                objArr6[i27] = this.f4460d[iF6];
                objArr6[i27 + 1] = x(iF6);
            }
            i26++;
            i21 ^= iLowestOneBit3;
        }
        if (e(nVar2)) {
            return this;
        }
        return nVar.e(nVar2) ? nVar : nVar2;
    }

    public final n n(int i9, Object obj, int i10, e eVar) {
        n nVarN;
        v4.d.m(eVar, "mutator");
        int iP = 1 << j7.h.p(i9, i10);
        if (h(iP)) {
            int iF = f(iP);
            return v4.d.c(obj, this.f4460d[iF]) ? p(iF, iP, eVar) : this;
        }
        if (!i(iP)) {
            return this;
        }
        int iT = t(iP);
        n nVarS = s(iT);
        if (i10 == 30) {
            o7.c cVarM0 = v4.d.m0(v4.d.v0(0, nVarS.f4460d.length), 2);
            int i11 = cVarM0.f6869s;
            int i12 = cVarM0.f6870t;
            int i13 = cVarM0.f6871u;
            if ((i13 > 0 && i11 <= i12) || (i13 < 0 && i12 <= i11)) {
                while (true) {
                    if (!v4.d.c(obj, nVarS.f4460d[i11])) {
                        if (i11 == i12) {
                            nVarN = nVarS;
                            break;
                        }
                        i11 += i13;
                    } else {
                        nVarN = nVarS.k(i11, eVar);
                        break;
                    }
                }
            } else {
                nVarN = nVarS;
                break;
            }
        } else {
            nVarN = nVarS.n(i9, obj, i10 + 5, eVar);
        }
        return q(nVarS, nVarN, iT, iP, eVar.f4439t);
    }

    public final n o(int i9, Object obj, Object obj2, int i10, e eVar) {
        n nVarO;
        v4.d.m(eVar, "mutator");
        int iP = 1 << j7.h.p(i9, i10);
        if (h(iP)) {
            int iF = f(iP);
            return (v4.d.c(obj, this.f4460d[iF]) && v4.d.c(obj2, x(iF))) ? p(iF, iP, eVar) : this;
        }
        if (!i(iP)) {
            return this;
        }
        int iT = t(iP);
        n nVarS = s(iT);
        if (i10 == 30) {
            o7.c cVarM0 = v4.d.m0(v4.d.v0(0, nVarS.f4460d.length), 2);
            int i11 = cVarM0.f6869s;
            int i12 = cVarM0.f6870t;
            int i13 = cVarM0.f6871u;
            if ((i13 > 0 && i11 <= i12) || (i13 < 0 && i12 <= i11)) {
                while (true) {
                    if (!v4.d.c(obj, nVarS.f4460d[i11]) || !v4.d.c(obj2, nVarS.x(i11))) {
                        if (i11 == i12) {
                            nVarO = nVarS;
                            break;
                        }
                        i11 += i13;
                    } else {
                        nVarO = nVarS.k(i11, eVar);
                        break;
                    }
                }
            } else {
                nVarO = nVarS;
                break;
            }
        } else {
            nVarO = nVarS.o(i9, obj, obj2, i10 + 5, eVar);
        }
        return q(nVarS, nVarO, iT, iP, eVar.f4439t);
    }

    public final n p(int i9, int i10, e eVar) {
        eVar.d(eVar.f4443x - 1);
        eVar.f4441v = x(i9);
        Object[] objArr = this.f4460d;
        if (objArr.length == 2) {
            return null;
        }
        s5.e eVar2 = eVar.f4439t;
        s5.e eVar3 = this.f4459c;
        Object[] objArrJ = j7.h.j(i9, objArr);
        if (eVar3 != eVar2) {
            return new n(i10 ^ this.f4457a, this.f4458b, objArrJ, eVar.f4439t);
        }
        this.f4460d = objArrJ;
        this.f4457a ^= i10;
        return this;
    }

    public final n q(n nVar, n nVar2, int i9, int i10, s5.e eVar) {
        s5.e eVar2 = this.f4459c;
        if (nVar2 == null) {
            Object[] objArr = this.f4460d;
            if (objArr.length == 1) {
                return null;
            }
            Object[] objArrK = j7.h.k(i9, objArr);
            if (eVar2 != eVar) {
                return new n(this.f4457a, i10 ^ this.f4458b, objArrK, eVar);
            }
            this.f4460d = objArrK;
            this.f4458b ^= i10;
        } else if (eVar2 == eVar || nVar != nVar2) {
            return r(i9, nVar2, eVar);
        }
        return this;
    }

    public final n r(int i9, n nVar, s5.e eVar) {
        Object[] objArr = this.f4460d;
        if (objArr.length == 1 && nVar.f4460d.length == 2 && nVar.f4458b == 0) {
            nVar.f4457a = this.f4458b;
            return nVar;
        }
        if (this.f4459c == eVar) {
            objArr[i9] = nVar;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        v4.d.l(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i9] = nVar;
        return new n(this.f4457a, this.f4458b, objArrCopyOf, eVar);
    }

    public final n s(int i9) {
        Object obj = this.f4460d[i9];
        v4.d.k(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (n) obj;
    }

    public final int t(int i9) {
        return (this.f4460d.length - 1) - Integer.bitCount((i9 - 1) & this.f4458b);
    }

    public final p0 u(int i9, int i10, Object obj, h0.a aVar) {
        p0 p0VarU;
        int iP = 1 << j7.h.p(i9, i10);
        if (h(iP)) {
            int iF = f(iP);
            if (!v4.d.c(obj, this.f4460d[iF])) {
                return new p0(new n(this.f4457a ^ iP, this.f4458b | iP, a(iF, iP, i9, obj, aVar, i10, null), null), 1);
            }
            if (x(iF) == aVar) {
                return null;
            }
            Object[] objArr = this.f4460d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            v4.d.l(objArrCopyOf, "copyOf(this, size)");
            objArrCopyOf[iF + 1] = aVar;
            return new p0(new n(this.f4457a, this.f4458b, objArrCopyOf, null), 0);
        }
        if (!i(iP)) {
            return new p0(new n(this.f4457a | iP, this.f4458b, j7.h.i(this.f4460d, f(iP), obj, aVar), null), 1);
        }
        int iT = t(iP);
        n nVarS = s(iT);
        if (i10 == 30) {
            o7.c cVarM0 = v4.d.m0(v4.d.v0(0, nVarS.f4460d.length), 2);
            int i11 = cVarM0.f6869s;
            int i12 = cVarM0.f6870t;
            int i13 = cVarM0.f6871u;
            if ((i13 > 0 && i11 <= i12) || (i13 < 0 && i12 <= i11)) {
                while (true) {
                    if (!v4.d.c(obj, nVarS.f4460d[i11])) {
                        if (i11 == i12) {
                            p0VarU = new p0(new n(0, 0, j7.h.i(nVarS.f4460d, 0, obj, aVar), null), 1);
                            break;
                        }
                        i11 += i13;
                    } else {
                        if (aVar != nVarS.x(i11)) {
                            Object[] objArr2 = nVarS.f4460d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                            v4.d.l(objArrCopyOf2, "copyOf(this, size)");
                            objArrCopyOf2[i11 + 1] = aVar;
                            p0VarU = new p0(new n(0, 0, objArrCopyOf2, null), 0);
                            break;
                        }
                        p0VarU = null;
                        break;
                    }
                }
            } else {
                p0VarU = new p0(new n(0, 0, j7.h.i(nVarS.f4460d, 0, obj, aVar), null), 1);
                break;
            }
            if (p0VarU == null) {
                return null;
            }
        } else {
            p0VarU = nVarS.u(i9, i10 + 5, obj, aVar);
            if (p0VarU == null) {
                return null;
            }
        }
        p0VarU.f1840t = w(iT, iP, (n) p0VarU.f1840t);
        return p0VarU;
    }

    public final n v(int i9, int i10, g0 g0Var) {
        n nVarV;
        int iP = 1 << j7.h.p(i9, i10);
        if (h(iP)) {
            int iF = f(iP);
            if (!v4.d.c(g0Var, this.f4460d[iF])) {
                return this;
            }
            Object[] objArr = this.f4460d;
            if (objArr.length == 2) {
                return null;
            }
            return new n(this.f4457a ^ iP, this.f4458b, j7.h.j(iF, objArr), null);
        }
        if (!i(iP)) {
            return this;
        }
        int iT = t(iP);
        n nVarS = s(iT);
        if (i10 == 30) {
            o7.c cVarM0 = v4.d.m0(v4.d.v0(0, nVarS.f4460d.length), 2);
            int i11 = cVarM0.f6869s;
            int i12 = cVarM0.f6870t;
            int i13 = cVarM0.f6871u;
            if ((i13 > 0 && i11 <= i12) || (i13 < 0 && i12 <= i11)) {
                while (true) {
                    if (!v4.d.c(g0Var, nVarS.f4460d[i11])) {
                        if (i11 == i12) {
                            nVarV = nVarS;
                            break;
                        }
                        i11 += i13;
                    } else {
                        Object[] objArr2 = nVarS.f4460d;
                        if (objArr2.length != 2) {
                            nVarV = new n(0, 0, j7.h.j(i11, objArr2), null);
                            break;
                        }
                        nVarV = null;
                        break;
                    }
                }
            } else {
                nVarV = nVarS;
                break;
            }
        } else {
            nVarV = nVarS.v(i9, i10 + 5, g0Var);
        }
        if (nVarV != null) {
            return nVarS != nVarV ? w(iT, iP, nVarV) : this;
        }
        Object[] objArr3 = this.f4460d;
        if (objArr3.length == 1) {
            return null;
        }
        return new n(this.f4457a, iP ^ this.f4458b, j7.h.k(iT, objArr3), null);
    }

    public final n w(int i9, int i10, n nVar) {
        Object[] objArr = nVar.f4460d;
        if (objArr.length != 2 || nVar.f4458b != 0) {
            Object[] objArr2 = this.f4460d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            v4.d.l(objArrCopyOf, "copyOf(this, newSize)");
            objArrCopyOf[i9] = nVar;
            return new n(this.f4457a, this.f4458b, objArrCopyOf, null);
        }
        if (this.f4460d.length == 1) {
            nVar.f4457a = this.f4458b;
            return nVar;
        }
        int iF = f(i10);
        Object[] objArr3 = this.f4460d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        v4.d.l(objArrCopyOf2, "copyOf(this, newSize)");
        z6.k.D(i9 + 2, i9 + 1, objArr3.length, objArrCopyOf2, objArrCopyOf2);
        z6.k.D(iF + 2, iF, i9, objArrCopyOf2, objArrCopyOf2);
        objArrCopyOf2[iF] = obj;
        objArrCopyOf2[iF + 1] = obj2;
        return new n(this.f4457a ^ i10, i10 ^ this.f4458b, objArrCopyOf2, null);
    }

    public final Object x(int i9) {
        return this.f4460d[i9 + 1];
    }
}
