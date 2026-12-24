package k1;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c implements CharSequence {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f5765s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final List f5766t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final List f5767u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final List f5768v;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(String str) {
        this(str, null, null, null);
        v4.d.m(str, "text");
    }

    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final c subSequence(int i9, int i10) {
        if (i9 > i10) {
            throw new IllegalArgumentException(("start (" + i9 + ") should be less or equal to end (" + i10 + ')').toString());
        }
        String str = this.f5765s;
        if (i9 == 0 && i10 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i9, i10);
        v4.d.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return new c(strSubstring, d.a(i9, i10, this.f5766t), d.a(i9, i10, this.f5767u), d.a(i9, i10, this.f5768v));
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i9) {
        return this.f5765s.charAt(i9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return v4.d.c(this.f5765s, cVar.f5765s) && v4.d.c(this.f5766t, cVar.f5766t) && v4.d.c(this.f5767u, cVar.f5767u) && v4.d.c(this.f5768v, cVar.f5768v);
    }

    public final int hashCode() {
        int iHashCode = this.f5765s.hashCode() * 31;
        List list = this.f5766t;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        List list2 = this.f5767u;
        int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List list3 = this.f5768v;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f5765s.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f5765s;
    }

    public c(String str, List list, List list2, List list3) {
        List listA;
        v4.d.m(str, "text");
        this.f5765s = str;
        this.f5766t = list;
        this.f5767u = list2;
        this.f5768v = list3;
        if (list2 != null) {
            List list4 = list2;
            c0.v vVar = new c0.v(2);
            int i9 = 0;
            if (list4 instanceof Collection) {
                List list5 = list4;
                if (list5.size() <= 1) {
                    listA = z6.o.S0(list4);
                } else {
                    Object[] array = list5.toArray(new Object[0]);
                    v4.d.m(array, "<this>");
                    if (array.length > 1) {
                        Arrays.sort(array, vVar);
                    }
                    listA = z6.k.A(array);
                }
            } else {
                List listU0 = z6.o.U0(list4);
                z6.l.z0(listU0, vVar);
                listA = listU0;
            }
            int size = listA.size();
            int i10 = -1;
            while (i9 < size) {
                b bVar = (b) listA.get(i9);
                if (bVar.f5761b < i10) {
                    throw new IllegalArgumentException("ParagraphStyle should not overlap".toString());
                }
                int length = this.f5765s.length();
                int i11 = bVar.f5762c;
                if (i11 > length) {
                    throw new IllegalArgumentException(("ParagraphStyle range [" + bVar.f5761b + ", " + i11 + ") is out of boundary").toString());
                }
                i9++;
                i10 = i11;
            }
        }
    }
}
