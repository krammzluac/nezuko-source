package o1;

import java.util.Map;
import v4.d;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f6829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f6830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6831c;

    public final Object a(Object obj) {
        int iC = obj == null ? c() : b(obj.hashCode(), obj);
        if (iC >= 0) {
            return this.f6830b[(iC << 1) + 1];
        }
        return null;
    }

    public final int b(int i9, Object obj) {
        d.m(obj, "key");
        int i10 = this.f6831c;
        if (i10 == 0) {
            return -1;
        }
        int iA = a.a(i10, i9, this.f6829a);
        if (iA < 0 || d.c(obj, this.f6830b[iA << 1])) {
            return iA;
        }
        int i11 = iA + 1;
        while (i11 < i10 && this.f6829a[i11] == i9) {
            if (d.c(obj, this.f6830b[i11 << 1])) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iA - 1; i12 >= 0 && this.f6829a[i12] == i9; i12--) {
            if (d.c(obj, this.f6830b[i12 << 1])) {
                return i12;
            }
        }
        return ~i11;
    }

    public final int c() {
        int i9 = this.f6831c;
        if (i9 == 0) {
            return -1;
        }
        int iA = a.a(i9, 0, this.f6829a);
        if (iA < 0 || this.f6830b[iA << 1] == null) {
            return iA;
        }
        int i10 = iA + 1;
        while (i10 < i9 && this.f6829a[i10] == 0) {
            if (this.f6830b[i10 << 1] == null) {
                return i10;
            }
            i10++;
        }
        for (int i11 = iA - 1; i11 >= 0 && this.f6829a[i11] == 0; i11--) {
            if (this.f6830b[i11 << 1] == null) {
                return i11;
            }
        }
        return ~i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof c) {
                c cVar = (c) obj;
                int i9 = this.f6831c;
                if (i9 != cVar.f6831c) {
                    return false;
                }
                for (int i10 = 0; i10 < i9; i10++) {
                    Object[] objArr = this.f6830b;
                    int i11 = i10 << 1;
                    Object obj2 = objArr[i11];
                    Object obj3 = objArr[i11 + 1];
                    Object objA = cVar.a(obj2);
                    if (obj3 == null) {
                        if (objA == null) {
                            if ((obj2 == null ? cVar.c() : cVar.b(obj2.hashCode(), obj2)) >= 0) {
                            }
                        }
                        return false;
                    }
                    if (!d.c(obj3, objA)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f6831c != ((Map) obj).size()) {
                return false;
            }
            int i12 = this.f6831c;
            for (int i13 = 0; i13 < i12; i13++) {
                Object[] objArr2 = this.f6830b;
                int i14 = i13 << 1;
                Object obj4 = objArr2[i14];
                Object obj5 = objArr2[i14 + 1];
                Object obj6 = ((Map) obj).get(obj4);
                if (obj5 == null) {
                    if (obj6 != null || !((Map) obj).containsKey(obj4)) {
                        return false;
                    }
                } else if (!d.c(obj5, obj6)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.f6829a;
        Object[] objArr = this.f6830b;
        int i9 = this.f6831c;
        int i10 = 1;
        int i11 = 0;
        int iHashCode = 0;
        while (i11 < i9) {
            Object obj = objArr[i10];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i11];
            i11++;
            i10 += 2;
        }
        return iHashCode;
    }

    public final String toString() {
        int i9 = this.f6831c;
        if (i9 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i9 * 28);
        sb.append('{');
        int i10 = this.f6831c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb.append(", ");
            }
            int i12 = i11 << 1;
            Object obj = this.f6830b[i12];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object obj2 = this.f6830b[i12 + 1];
            if (obj2 != this) {
                sb.append(obj2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        d.l(string, "buffer.toString()");
        return string;
    }
}
