package androidx.recyclerview.widget;

import android.view.View;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1921c;

    public t1(int i9) {
        this.f1919a = i9;
        if (i9 != 1) {
            this.f1920b = new o.k();
            this.f1921c = new o.e();
        }
    }

    public final void a(h1 h1Var) {
        s1 s1VarA = (s1) ((o.k) this.f1920b).getOrDefault(h1Var, null);
        if (s1VarA == null) {
            s1VarA = s1.a();
            ((o.k) this.f1920b).put(h1Var, s1VarA);
        }
        s1VarA.f1910a |= 1;
    }

    public final void b(h1 h1Var, l0 l0Var) {
        s1 s1VarA = (s1) ((o.k) this.f1920b).getOrDefault(h1Var, null);
        if (s1VarA == null) {
            s1VarA = s1.a();
            ((o.k) this.f1920b).put(h1Var, s1VarA);
        }
        s1VarA.f1912c = l0Var;
        s1VarA.f1910a |= 8;
    }

    public final void c(h1 h1Var, l0 l0Var) {
        s1 s1VarA = (s1) ((o.k) this.f1920b).getOrDefault(h1Var, null);
        if (s1VarA == null) {
            s1VarA = s1.a();
            ((o.k) this.f1920b).put(h1Var, s1VarA);
        }
        s1VarA.f1911b = l0Var;
        s1VarA.f1910a |= 4;
    }

    public final void d() {
        switch (this.f1919a) {
            case 0:
                ((o.k) this.f1920b).clear();
                ((o.e) this.f1921c).b();
                break;
            default:
                int[] iArr = (int[]) this.f1920b;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                this.f1921c = null;
                break;
        }
    }

    public final void e(int i9) {
        Object obj = this.f1920b;
        if (((int[]) obj) == null) {
            int[] iArr = new int[Math.max(i9, 10) + 1];
            this.f1920b = iArr;
            Arrays.fill(iArr, -1);
        } else if (i9 >= ((int[]) obj).length) {
            int[] iArr2 = (int[]) obj;
            int length = ((int[]) obj).length;
            while (length <= i9) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.f1920b = iArr3;
            System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
            Object obj2 = this.f1920b;
            Arrays.fill((int[]) obj2, iArr2.length, ((int[]) obj2).length, -1);
        }
    }

    public final View f(int i9, int i10, int i11, int i12) {
        int iC;
        int i13;
        int iD;
        View viewU;
        p0 p0Var = (p0) ((r1) this.f1920b);
        int i14 = p0Var.f1839s;
        Object obj = p0Var.f1840t;
        switch (i14) {
            case 0:
                iC = ((r0) obj).C();
                break;
            default:
                iC = ((r0) obj).E();
                break;
        }
        p0 p0Var2 = (p0) ((r1) this.f1920b);
        int i15 = p0Var2.f1839s;
        Object obj2 = p0Var2.f1840t;
        switch (i15) {
            case 0:
                r0 r0Var = (r0) obj2;
                i13 = r0Var.f1898n;
                iD = r0Var.D();
                break;
            default:
                r0 r0Var2 = (r0) obj2;
                i13 = r0Var2.f1899o;
                iD = r0Var2.B();
                break;
        }
        int i16 = i13 - iD;
        int i17 = i10 > i9 ? 1 : -1;
        View view = null;
        while (i9 != i10) {
            p0 p0Var3 = (p0) ((r1) this.f1920b);
            int i18 = p0Var3.f1839s;
            Object obj3 = p0Var3.f1840t;
            switch (i18) {
                case 0:
                    viewU = ((r0) obj3).u(i9);
                    break;
                default:
                    viewU = ((r0) obj3).u(i9);
                    break;
            }
            int iF = ((p0) ((r1) this.f1920b)).f(viewU);
            int iE = ((p0) ((r1) this.f1920b)).e(viewU);
            Object obj4 = this.f1921c;
            q1 q1Var = (q1) obj4;
            q1Var.f1877b = iC;
            q1Var.f1878c = i16;
            q1Var.f1879d = iF;
            q1Var.f1880e = iE;
            if (i11 != 0) {
                ((q1) obj4).f1876a = i11;
                if (((q1) obj4).a()) {
                    return viewU;
                }
            }
            if (i12 != 0) {
                Object obj5 = this.f1921c;
                ((q1) obj5).f1876a = i12;
                if (((q1) obj5).a()) {
                    view = viewU;
                }
            }
            i9 += i17;
        }
        return view;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013  */
    public final int g(int i9) {
        int i10;
        int[] iArr = (int[]) this.f1920b;
        if (iArr == null || i9 >= iArr.length) {
            return -1;
        }
        Object obj = this.f1921c;
        if (((List) obj) == null) {
            i10 = -1;
        } else {
            List list = (List) obj;
            n1 n1Var = null;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    n1 n1Var2 = (n1) ((List) this.f1921c).get(size);
                    if (n1Var2.f1824s == i9) {
                        n1Var = n1Var2;
                        break;
                    }
                }
            }
            if (n1Var != null) {
                ((List) this.f1921c).remove(n1Var);
            }
            int size2 = ((List) this.f1921c).size();
            int i11 = 0;
            while (true) {
                if (i11 >= size2) {
                    i11 = -1;
                    break;
                }
                if (((n1) ((List) this.f1921c).get(i11)).f1824s >= i9) {
                    break;
                }
                i11++;
            }
            if (i11 != -1) {
                n1 n1Var3 = (n1) ((List) this.f1921c).get(i11);
                ((List) this.f1921c).remove(i11);
                i10 = n1Var3.f1824s;
            } else {
                i10 = -1;
            }
        }
        if (i10 == -1) {
            int[] iArr2 = (int[]) this.f1920b;
            Arrays.fill(iArr2, i9, iArr2.length, -1);
            return ((int[]) this.f1920b).length;
        }
        int i12 = i10 + 1;
        Arrays.fill((int[]) this.f1920b, i9, i12, -1);
        return i12;
    }

    public final boolean h(View view) {
        int iC;
        int i9;
        int iD;
        q1 q1Var = (q1) this.f1921c;
        p0 p0Var = (p0) ((r1) this.f1920b);
        int i10 = p0Var.f1839s;
        Object obj = p0Var.f1840t;
        switch (i10) {
            case 0:
                iC = ((r0) obj).C();
                break;
            default:
                iC = ((r0) obj).E();
                break;
        }
        p0 p0Var2 = (p0) ((r1) this.f1920b);
        int i11 = p0Var2.f1839s;
        Object obj2 = p0Var2.f1840t;
        switch (i11) {
            case 0:
                r0 r0Var = (r0) obj2;
                i9 = r0Var.f1898n;
                iD = r0Var.D();
                break;
            default:
                r0 r0Var2 = (r0) obj2;
                i9 = r0Var2.f1899o;
                iD = r0Var2.B();
                break;
        }
        int i12 = i9 - iD;
        int iF = ((p0) ((r1) this.f1920b)).f(view);
        int iE = ((p0) ((r1) this.f1920b)).e(view);
        q1Var.f1877b = iC;
        q1Var.f1878c = i12;
        q1Var.f1879d = iF;
        q1Var.f1880e = iE;
        Object obj3 = this.f1921c;
        ((q1) obj3).f1876a = 24579;
        return ((q1) obj3).a();
    }

    public final void i(int i9, int i10) {
        int[] iArr = (int[]) this.f1920b;
        if (iArr == null || i9 >= iArr.length) {
            return;
        }
        int i11 = i9 + i10;
        e(i11);
        int[] iArr2 = (int[]) this.f1920b;
        System.arraycopy(iArr2, i9, iArr2, i11, (iArr2.length - i9) - i10);
        Arrays.fill((int[]) this.f1920b, i9, i11, -1);
        List list = (List) this.f1921c;
        if (list == null) {
            return;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            n1 n1Var = (n1) ((List) this.f1921c).get(size);
            int i12 = n1Var.f1824s;
            if (i12 >= i9) {
                n1Var.f1824s = i12 + i10;
            }
        }
    }

    public final void j(int i9, int i10) {
        int[] iArr = (int[]) this.f1920b;
        if (iArr == null || i9 >= iArr.length) {
            return;
        }
        int i11 = i9 + i10;
        e(i11);
        int[] iArr2 = (int[]) this.f1920b;
        System.arraycopy(iArr2, i11, iArr2, i9, (iArr2.length - i9) - i10);
        int[] iArr3 = (int[]) this.f1920b;
        Arrays.fill(iArr3, iArr3.length - i10, iArr3.length, -1);
        List list = (List) this.f1921c;
        if (list == null) {
            return;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            n1 n1Var = (n1) ((List) this.f1921c).get(size);
            int i12 = n1Var.f1824s;
            if (i12 >= i9) {
                if (i12 < i11) {
                    ((List) this.f1921c).remove(size);
                } else {
                    n1Var.f1824s = i12 - i10;
                }
            }
        }
    }

    public final l0 k(h1 h1Var, int i9) {
        s1 s1Var;
        l0 l0Var;
        int iE = ((o.k) this.f1920b).e(h1Var);
        if (iE >= 0 && (s1Var = (s1) ((o.k) this.f1920b).j(iE)) != null) {
            int i10 = s1Var.f1910a;
            if ((i10 & i9) != 0) {
                int i11 = i10 & (~i9);
                s1Var.f1910a = i11;
                if (i9 == 4) {
                    l0Var = s1Var.f1911b;
                } else {
                    if (i9 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    l0Var = s1Var.f1912c;
                }
                if ((i11 & 12) == 0) {
                    ((o.k) this.f1920b).i(iE);
                    s1Var.f1910a = 0;
                    s1Var.f1911b = null;
                    s1Var.f1912c = null;
                    s1.f1909d.b(s1Var);
                }
                return l0Var;
            }
        }
        return null;
    }

    public final void l(h1 h1Var) {
        s1 s1Var = (s1) ((o.k) this.f1920b).getOrDefault(h1Var, null);
        if (s1Var == null) {
            return;
        }
        s1Var.f1910a &= -2;
    }

    public final void m(h1 h1Var) {
        for (int iG = ((o.e) this.f1921c).g() - 1; iG >= 0; iG--) {
            if (h1Var == ((o.e) this.f1921c).h(iG)) {
                o.e eVar = (o.e) this.f1921c;
                Object[] objArr = eVar.f6780u;
                Object obj = objArr[iG];
                Object obj2 = o.e.f6777w;
                if (obj == obj2) {
                    break;
                }
                objArr[iG] = obj2;
                eVar.f6778s = true;
                break;
            }
        }
        s1 s1Var = (s1) ((o.k) this.f1920b).remove(h1Var);
        if (s1Var != null) {
            s1Var.f1910a = 0;
            s1Var.f1911b = null;
            s1Var.f1912c = null;
            s1.f1909d.b(s1Var);
        }
    }

    public t1(p0 p0Var) {
        this.f1919a = 2;
        this.f1920b = p0Var;
        q1 q1Var = new q1();
        q1Var.f1876a = 0;
        this.f1921c = q1Var;
    }
}
