package androidx.recyclerview.widget;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n0 f1699d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y1.e f1696a = new y1.e(30, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f1697b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f1698c = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1701f = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p0 f1700e = new p0(2, this);

    public b(n0 n0Var) {
        this.f1699d = n0Var;
    }

    public final boolean a(int i9) {
        ArrayList arrayList = this.f1698c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = (a) arrayList.get(i10);
            int i11 = aVar.f1675a;
            if (i11 == 8) {
                if (f(aVar.f1678d, i10 + 1) == i9) {
                    return true;
                }
            } else if (i11 == 1) {
                int i12 = aVar.f1676b;
                int i13 = aVar.f1678d + i12;
                while (i12 < i13) {
                    if (f(i12, i10 + 1) == i9) {
                        return true;
                    }
                    i12++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public final void b() {
        ArrayList arrayList = this.f1698c;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            this.f1699d.a((a) arrayList.get(i9));
        }
        l(arrayList);
        this.f1701f = 0;
    }

    public final void c() {
        b();
        ArrayList arrayList = this.f1697b;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            a aVar = (a) arrayList.get(i9);
            int i10 = aVar.f1675a;
            n0 n0Var = this.f1699d;
            if (i10 == 1) {
                n0Var.a(aVar);
                n0Var.d(aVar.f1676b, aVar.f1678d);
            } else if (i10 == 2) {
                n0Var.a(aVar);
                int i11 = aVar.f1676b;
                int i12 = aVar.f1678d;
                RecyclerView recyclerView = n0Var.f1823a;
                recyclerView.P(i11, i12, true);
                recyclerView.f1664z0 = true;
                recyclerView.f1659w0.f1731c += i12;
            } else if (i10 == 4) {
                n0Var.a(aVar);
                n0Var.c(aVar.f1676b, aVar.f1678d, aVar.f1677c);
            } else if (i10 == 8) {
                n0Var.a(aVar);
                n0Var.e(aVar.f1676b, aVar.f1678d);
            }
        }
        l(arrayList);
        this.f1701f = 0;
    }

    public final void d(a aVar) {
        int i9;
        int i10 = aVar.f1675a;
        if (i10 == 1 || i10 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iM = m(aVar.f1676b, i10);
        int i11 = aVar.f1676b;
        int i12 = aVar.f1675a;
        if (i12 == 2) {
            i9 = 0;
        } else {
            if (i12 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + aVar);
            }
            i9 = 1;
        }
        int i13 = 1;
        for (int i14 = 1; i14 < aVar.f1678d; i14++) {
            int iM2 = m((i9 * i14) + aVar.f1676b, aVar.f1675a);
            int i15 = aVar.f1675a;
            if (i15 == 2 ? iM2 != iM : !(i15 == 4 && iM2 == iM + 1)) {
                a aVarH = h(aVar.f1677c, i15, iM, i13);
                e(aVarH, i11);
                k(aVarH);
                if (aVar.f1675a == 4) {
                    i11 += i13;
                }
                iM = iM2;
                i13 = 1;
            } else {
                i13++;
            }
        }
        Object obj = aVar.f1677c;
        k(aVar);
        if (i13 > 0) {
            a aVarH2 = h(obj, aVar.f1675a, iM, i13);
            e(aVarH2, i11);
            k(aVarH2);
        }
    }

    public final void e(a aVar, int i9) {
        n0 n0Var = this.f1699d;
        n0Var.a(aVar);
        int i10 = aVar.f1675a;
        if (i10 != 2) {
            if (i10 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            n0Var.c(i9, aVar.f1678d, aVar.f1677c);
        } else {
            int i11 = aVar.f1678d;
            RecyclerView recyclerView = n0Var.f1823a;
            recyclerView.P(i9, i11, true);
            recyclerView.f1664z0 = true;
            recyclerView.f1659w0.f1731c += i11;
        }
    }

    public final int f(int i9, int i10) {
        ArrayList arrayList = this.f1698c;
        int size = arrayList.size();
        while (i10 < size) {
            a aVar = (a) arrayList.get(i10);
            int i11 = aVar.f1675a;
            if (i11 == 8) {
                int i12 = aVar.f1676b;
                if (i12 == i9) {
                    i9 = aVar.f1678d;
                } else {
                    if (i12 < i9) {
                        i9--;
                    }
                    if (aVar.f1678d <= i9) {
                        i9++;
                    }
                }
            } else {
                int i13 = aVar.f1676b;
                if (i13 > i9) {
                    continue;
                } else if (i11 == 2) {
                    int i14 = aVar.f1678d;
                    if (i9 < i13 + i14) {
                        return -1;
                    }
                    i9 -= i14;
                } else if (i11 == 1) {
                    i9 += aVar.f1678d;
                }
            }
            i10++;
        }
        return i9;
    }

    public final boolean g() {
        return this.f1697b.size() > 0;
    }

    public final a h(Object obj, int i9, int i10, int i11) {
        a aVar = (a) this.f1696a.a();
        if (aVar != null) {
            aVar.f1675a = i9;
            aVar.f1676b = i10;
            aVar.f1678d = i11;
            aVar.f1677c = obj;
            return aVar;
        }
        a aVar2 = new a();
        aVar2.f1675a = i9;
        aVar2.f1676b = i10;
        aVar2.f1678d = i11;
        aVar2.f1677c = obj;
        return aVar2;
    }

    public final void i(a aVar) {
        this.f1698c.add(aVar);
        int i9 = aVar.f1675a;
        n0 n0Var = this.f1699d;
        if (i9 == 1) {
            n0Var.d(aVar.f1676b, aVar.f1678d);
            return;
        }
        if (i9 == 2) {
            int i10 = aVar.f1676b;
            int i11 = aVar.f1678d;
            RecyclerView recyclerView = n0Var.f1823a;
            recyclerView.P(i10, i11, false);
            recyclerView.f1664z0 = true;
            return;
        }
        if (i9 == 4) {
            n0Var.c(aVar.f1676b, aVar.f1678d, aVar.f1677c);
        } else if (i9 == 8) {
            n0Var.e(aVar.f1676b, aVar.f1678d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:182:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x006c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0071  */
    /* JADX WARN: Code duplicated, block: B:33:0x0076  */
    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0092  */
    /* JADX WARN: Code duplicated, block: B:39:0x009c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0148 A[PHI: r4
      0x0148: PHI (r4v16 int) = (r4v9 int), (r4v19 int) binds: [B:98:0x0175, B:85:0x0146] A[DONT_GENERATE, DONT_INLINE]] */
    public final void j() {
        byte b9;
        boolean z;
        byte b10;
        a aVarH;
        int i9;
        int i10;
        int i11;
        boolean z8;
        boolean z9;
        int i12;
        ArrayList arrayList = this.f1697b;
        p0 p0Var = this.f1700e;
        p0Var.getClass();
        while (true) {
            int size = arrayList.size() - 1;
            boolean z10 = false;
            while (true) {
                b9 = -1;
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (((a) arrayList.get(size)).f1675a != 8) {
                    z10 = true;
                } else if (z10) {
                    break;
                }
                size--;
            }
            a aVarH2 = null;
            if (size == -1) {
                break;
            }
            int i13 = size + 1;
            a aVar = (a) arrayList.get(size);
            a aVar2 = (a) arrayList.get(i13);
            int i14 = aVar2.f1675a;
            if (i14 != 1) {
                Object obj = p0Var.f1840t;
                if (i14 == 2) {
                    int i15 = aVar.f1676b;
                    int i16 = aVar.f1678d;
                    int i17 = aVar2.f1676b;
                    if (i15 < i16) {
                        z8 = i17 == i15 && aVar2.f1678d == i16 - i15;
                        z9 = false;
                    } else {
                        z8 = i17 == i16 + 1 && aVar2.f1678d == i15 - i16;
                        z9 = true;
                    }
                    int i18 = aVar2.f1676b;
                    if (i16 < i18) {
                        aVar2.f1676b = i18 - 1;
                    } else {
                        int i19 = aVar2.f1678d;
                        if (i16 < i18 + i19) {
                            aVar2.f1678d = i19 - 1;
                            aVar.f1675a = 2;
                            aVar.f1678d = 1;
                            if (aVar2.f1678d == 0) {
                                arrayList.remove(i13);
                                ((b) obj).k(aVar2);
                            }
                        }
                    }
                    int i20 = aVar.f1676b;
                    int i21 = aVar2.f1676b;
                    if (i20 <= i21) {
                        aVar2.f1676b = i21 + 1;
                    } else {
                        int i22 = i21 + aVar2.f1678d;
                        if (i20 < i22) {
                            aVarH2 = ((b) obj).h(null, 2, i20 + 1, i22 - i20);
                            aVar2.f1678d = aVar.f1676b - aVar2.f1676b;
                        }
                    }
                    if (z8) {
                        arrayList.set(size, aVar2);
                        arrayList.remove(i13);
                        ((b) obj).k(aVar);
                    } else {
                        if (z9) {
                            if (aVarH2 != null) {
                                int i23 = aVar.f1676b;
                                if (i23 > aVarH2.f1676b) {
                                    aVar.f1676b = i23 - aVarH2.f1678d;
                                }
                                int i24 = aVar.f1678d;
                                if (i24 > aVarH2.f1676b) {
                                    aVar.f1678d = i24 - aVarH2.f1678d;
                                }
                            }
                            int i25 = aVar.f1676b;
                            if (i25 > aVar2.f1676b) {
                                aVar.f1676b = i25 - aVar2.f1678d;
                            }
                            i12 = aVar.f1678d;
                            if (i12 > aVar2.f1676b) {
                                aVar.f1678d = i12 - aVar2.f1678d;
                            }
                        } else {
                            if (aVarH2 != null) {
                                int i26 = aVar.f1676b;
                                if (i26 >= aVarH2.f1676b) {
                                    aVar.f1676b = i26 - aVarH2.f1678d;
                                }
                                int i27 = aVar.f1678d;
                                if (i27 >= aVarH2.f1676b) {
                                    aVar.f1678d = i27 - aVarH2.f1678d;
                                }
                            }
                            int i28 = aVar.f1676b;
                            if (i28 >= aVar2.f1676b) {
                                aVar.f1676b = i28 - aVar2.f1678d;
                            }
                            i12 = aVar.f1678d;
                            if (i12 >= aVar2.f1676b) {
                                aVar.f1678d = i12 - aVar2.f1678d;
                            }
                        }
                        arrayList.set(size, aVar2);
                        if (aVar.f1676b != aVar.f1678d) {
                            arrayList.set(i13, aVar);
                        } else {
                            arrayList.remove(i13);
                        }
                        if (aVarH2 != null) {
                            arrayList.add(size, aVarH2);
                        }
                    }
                } else if (i14 == 4) {
                    int i29 = aVar.f1678d;
                    int i30 = aVar2.f1676b;
                    if (i29 < i30) {
                        aVar2.f1676b = i30 - 1;
                    } else {
                        int i31 = aVar2.f1678d;
                        if (i29 < i30 + i31) {
                            aVar2.f1678d = i31 - 1;
                            aVarH = ((b) obj).h(aVar2.f1677c, 4, aVar.f1676b, 1);
                        }
                        i9 = aVar.f1676b;
                        i10 = aVar2.f1676b;
                        if (i9 <= i10) {
                            aVar2.f1676b = i10 + 1;
                        } else {
                            i11 = i10 + aVar2.f1678d;
                            if (i9 < i11) {
                                int i32 = i11 - i9;
                                aVarH2 = ((b) obj).h(aVar2.f1677c, 4, i9 + 1, i32);
                                aVar2.f1678d -= i32;
                            }
                        }
                        arrayList.set(i13, aVar);
                        if (aVar2.f1678d > 0) {
                            arrayList.set(size, aVar2);
                        } else {
                            arrayList.remove(size);
                            ((b) obj).k(aVar2);
                        }
                        if (aVarH != null) {
                            arrayList.add(size, aVarH);
                        }
                        if (aVarH2 != null) {
                            arrayList.add(size, aVarH2);
                        }
                    }
                    aVarH = null;
                    i9 = aVar.f1676b;
                    i10 = aVar2.f1676b;
                    if (i9 <= i10) {
                        aVar2.f1676b = i10 + 1;
                    } else {
                        i11 = i10 + aVar2.f1678d;
                        if (i9 < i11) {
                            int i33 = i11 - i9;
                            aVarH2 = ((b) obj).h(aVar2.f1677c, 4, i9 + 1, i33);
                            aVar2.f1678d -= i33;
                        }
                    }
                    arrayList.set(i13, aVar);
                    if (aVar2.f1678d > 0) {
                        arrayList.set(size, aVar2);
                    } else {
                        arrayList.remove(size);
                        ((b) obj).k(aVar2);
                    }
                    if (aVarH != null) {
                        arrayList.add(size, aVarH);
                    }
                    if (aVarH2 != null) {
                        arrayList.add(size, aVarH2);
                    }
                }
            } else {
                int i34 = aVar.f1678d;
                int i35 = aVar2.f1676b;
                int i36 = i34 < i35 ? -1 : 0;
                int i37 = aVar.f1676b;
                if (i37 < i35) {
                    i36++;
                }
                if (i35 <= i37) {
                    aVar.f1676b = i37 + aVar2.f1678d;
                }
                int i38 = aVar2.f1676b;
                if (i38 <= i34) {
                    aVar.f1678d = i34 + aVar2.f1678d;
                }
                aVar2.f1676b = i38 + i36;
                arrayList.set(size, aVar2);
                arrayList.set(i13, aVar);
            }
        }
        int size2 = arrayList.size();
        int i39 = 0;
        while (i39 < size2) {
            a aVarH3 = (a) arrayList.get(i39);
            int i40 = aVarH3.f1675a;
            if (i40 != 1) {
                n0 n0Var = this.f1699d;
                if (i40 == 2) {
                    int i41 = aVarH3.f1676b;
                    int i42 = aVarH3.f1678d + i41;
                    int i43 = i41;
                    int i44 = 0;
                    byte b11 = -1;
                    while (i43 < i42) {
                        if (n0Var.b(i43) != null || a(i43)) {
                            if (b11 == 0) {
                                d(h(null, 2, i41, i44));
                                z = true;
                            } else {
                                z = false;
                            }
                            b10 = 1;
                        } else {
                            if (b11 == 1) {
                                i(h(null, 2, i41, i44));
                                z = true;
                            } else {
                                z = false;
                            }
                            b10 = 0;
                        }
                        if (z) {
                            i43 -= i44;
                            i42 -= i44;
                            i44 = 1;
                        } else {
                            i44++;
                        }
                        i43++;
                        b11 = b10;
                    }
                    if (i44 != aVarH3.f1678d) {
                        k(aVarH3);
                        aVarH3 = h(null, 2, i41, i44);
                    }
                    if (b11 == 0) {
                        d(aVarH3);
                    } else {
                        i(aVarH3);
                    }
                } else if (i40 == 4) {
                    int i45 = aVarH3.f1676b;
                    int i46 = aVarH3.f1678d + i45;
                    int i47 = i45;
                    int i48 = 0;
                    while (i45 < i46) {
                        if (n0Var.b(i45) != null || a(i45)) {
                            if (b9 == 0) {
                                d(h(aVarH3.f1677c, 4, i47, i48));
                                i47 = i45;
                                i48 = 0;
                            }
                            b9 = 1;
                        } else {
                            if (b9 == 1) {
                                i(h(aVarH3.f1677c, 4, i47, i48));
                                i47 = i45;
                                i48 = 0;
                            }
                            b9 = 0;
                        }
                        i48++;
                        i45++;
                    }
                    if (i48 != aVarH3.f1678d) {
                        Object obj2 = aVarH3.f1677c;
                        k(aVarH3);
                        aVarH3 = h(obj2, 4, i47, i48);
                    }
                    if (b9 == 0) {
                        d(aVarH3);
                    } else {
                        i(aVarH3);
                    }
                } else if (i40 == 8) {
                    i(aVarH3);
                }
            } else {
                i(aVarH3);
            }
            i39++;
            b9 = -1;
        }
        arrayList.clear();
    }

    public final void k(a aVar) {
        aVar.f1677c = null;
        this.f1696a.b(aVar);
    }

    public final void l(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            k((a) arrayList.get(i9));
        }
        arrayList.clear();
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0094  */
    public final int m(int i9, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        ArrayList arrayList = this.f1698c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a aVar = (a) arrayList.get(size);
            int i17 = aVar.f1675a;
            if (i17 == 8) {
                int i18 = aVar.f1676b;
                int i19 = aVar.f1678d;
                if (i18 < i19) {
                    i13 = i18;
                    i12 = i19;
                } else {
                    i12 = i18;
                    i13 = i19;
                }
                if (i9 < i13 || i9 > i12) {
                    if (i9 < i18) {
                        if (i10 == 1) {
                            aVar.f1676b = i18 + 1;
                            i14 = i19 + 1;
                        } else if (i10 == 2) {
                            aVar.f1676b = i18 - 1;
                            i14 = i19 - 1;
                        }
                        aVar.f1678d = i14;
                    }
                } else if (i13 == i18) {
                    if (i10 == 1) {
                        i16 = i19 + 1;
                    } else {
                        if (i10 == 2) {
                            i16 = i19 - 1;
                        }
                        i9++;
                    }
                    aVar.f1678d = i16;
                    i9++;
                } else {
                    if (i10 == 1) {
                        i15 = i18 + 1;
                    } else {
                        if (i10 == 2) {
                            i15 = i18 - 1;
                        }
                        i9--;
                    }
                    aVar.f1676b = i15;
                    i9--;
                }
            } else {
                int i20 = aVar.f1676b;
                if (i20 > i9) {
                    if (i10 == 1) {
                        i11 = i20 + 1;
                    } else if (i10 == 2) {
                        i11 = i20 - 1;
                    }
                    aVar.f1676b = i11;
                } else if (i17 == 1) {
                    i9 -= aVar.f1678d;
                } else if (i17 == 2) {
                    i9 += aVar.f1678d;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            a aVar2 = (a) arrayList.get(size2);
            if (aVar2.f1675a == 8) {
                int i21 = aVar2.f1678d;
                if (i21 == aVar2.f1676b || i21 < 0) {
                    arrayList.remove(size2);
                    k(aVar2);
                }
            } else if (aVar2.f1678d <= 0) {
                arrayList.remove(size2);
                k(aVar2);
            }
        }
        return i9;
    }
}
