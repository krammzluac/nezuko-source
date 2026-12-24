package a8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Iterable, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String[] f459s;

    public p(String[] strArr) {
        this.f459s = strArr;
    }

    public final String b(String str) {
        v4.d.m(str, "name");
        String[] strArr = this.f459s;
        o7.c cVarM0 = v4.d.m0(new o7.c(strArr.length - 2, 0, -1), 2);
        int i9 = cVarM0.f6869s;
        int i10 = cVarM0.f6870t;
        int i11 = cVarM0.f6871u;
        if (i11 < 0 ? i9 >= i10 : i9 <= i10) {
            while (!r7.i.C0(str, strArr[i9])) {
                if (i9 != i10) {
                    i9 += i11;
                }
            }
            return strArr[i9 + 1];
        }
        return null;
    }

    public final String d(int i9) {
        return this.f459s[i9 * 2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            if (Arrays.equals(this.f459s, ((p) obj).f459s)) {
                return true;
            }
        }
        return false;
    }

    public final o f() {
        o oVar = new o();
        ArrayList arrayList = oVar.f458a;
        v4.d.m(arrayList, "<this>");
        String[] strArr = this.f459s;
        v4.d.m(strArr, "elements");
        arrayList.addAll(z6.k.A(strArr));
        return oVar;
    }

    public final String g(int i9) {
        return this.f459s[(i9 * 2) + 1];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f459s);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        y6.e[] eVarArr = new y6.e[size];
        for (int i9 = 0; i9 < size; i9++) {
            eVarArr[i9] = new y6.e(d(i9), g(i9));
        }
        return new o.m(eVarArr);
    }

    public final int size() {
        return this.f459s.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            sb.append(d(i9));
            sb.append(": ");
            sb.append(g(i9));
            sb.append("\n");
        }
        String string = sb.toString();
        v4.d.l(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
