package z6;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import p.d0;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public abstract class o extends m {
    public static boolean C0(Iterable iterable, Serializable serializable) {
        int iIndexOf;
        v4.d.m(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(serializable);
        }
        if (!(iterable instanceof List)) {
            int i9 = 0;
            for (Object obj : iterable) {
                if (i9 < 0) {
                    v4.d.p0();
                    throw null;
                }
                if (v4.d.c(serializable, obj)) {
                    iIndexOf = i9;
                } else {
                    i9++;
                }
            }
            return false;
        }
        iIndexOf = ((List) iterable).indexOf(serializable);
        return iIndexOf >= 0;
    }

    public static Object D0(Iterable iterable) {
        v4.d.m(iterable, "<this>");
        if (iterable instanceof List) {
            return E0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static Object E0(List list) {
        v4.d.m(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static Object F0(List list) {
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static final void G0(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i9, CharSequence charSequence4, i7.c cVar) {
        v4.d.m(iterable, "<this>");
        v4.d.m(charSequence, "separator");
        v4.d.m(charSequence2, "prefix");
        v4.d.m(charSequence3, "postfix");
        v4.d.m(charSequence4, "truncated");
        sb.append(charSequence2);
        int i10 = 0;
        for (Object obj : iterable) {
            i10++;
            if (i10 > 1) {
                sb.append(charSequence);
            }
            if (i9 >= 0 && i10 > i9) {
                break;
            } else {
                v4.d.a(sb, obj, cVar);
            }
        }
        if (i9 >= 0 && i10 > i9) {
            sb.append(charSequence4);
        }
        sb.append(charSequence3);
    }

    public static String I0(Iterable iterable, String str, String str2, String str3, d0 d0Var, int i9) {
        if ((i9 & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i9 & 2) != 0 ? "" : str2;
        String str6 = (i9 & 4) != 0 ? "" : str3;
        int i10 = (i9 & 8) != 0 ? -1 : 0;
        CharSequence charSequence = (i9 & 16) != 0 ? "..." : null;
        d0 d0Var2 = (i9 & 32) != 0 ? null : d0Var;
        v4.d.m(iterable, "<this>");
        v4.d.m(str4, "separator");
        v4.d.m(str5, "prefix");
        v4.d.m(str6, "postfix");
        v4.d.m(charSequence, "truncated");
        StringBuilder sb = new StringBuilder();
        G0(iterable, sb, str4, str5, str6, i10, charSequence, d0Var2);
        String string = sb.toString();
        v4.d.l(string, "joinTo(StringBuilder(), …ed, transform).toString()");
        return string;
    }

    public static Object J0(List list) {
        v4.d.m(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(v4.d.K(list));
    }

    public static Object K0(List list) {
        v4.d.m(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static Comparable L0(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static ArrayList M0(Iterable iterable, Collection collection) {
        v4.d.m(collection, "<this>");
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            m.A0(iterable, arrayList);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static ArrayList N0(Collection collection, Object obj) {
        v4.d.m(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static List O0(Iterable iterable) {
        v4.d.m(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return S0(iterable);
        }
        List listU0 = U0(iterable);
        Collections.reverse(listU0);
        return listU0;
    }

    public static List P0(Iterable iterable, int i9) {
        if (i9 < 0) {
            throw new IllegalArgumentException(a2.a.l("Requested element count ", i9, " is less than zero.").toString());
        }
        if (i9 == 0) {
            return q.f11103s;
        }
        if (iterable instanceof Collection) {
            if (i9 >= ((Collection) iterable).size()) {
                return S0(iterable);
            }
            if (i9 == 1) {
                return v4.d.T(D0(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i9);
        Iterator it = iterable.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i10++;
            if (i10 == i9) {
                break;
            }
        }
        return v4.d.Y(arrayList);
    }

    public static final void Q0(Iterable iterable, AbstractCollection abstractCollection) {
        v4.d.m(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static int[] R0(ArrayList arrayList) {
        int[] iArr = new int[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            iArr[i9] = ((Number) it.next()).intValue();
            i9++;
        }
        return iArr;
    }

    public static List S0(Iterable iterable) {
        v4.d.m(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return v4.d.Y(U0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return q.f11103s;
        }
        if (size != 1) {
            return T0(collection);
        }
        return v4.d.T(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    public static ArrayList T0(Collection collection) {
        v4.d.m(collection, "<this>");
        return new ArrayList(collection);
    }

    public static final List U0(Iterable iterable) {
        v4.d.m(iterable, "<this>");
        if (iterable instanceof Collection) {
            return T0((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        Q0(iterable, arrayList);
        return arrayList;
    }

    public static Set V0(Iterable iterable) {
        v4.d.m(iterable, "<this>");
        boolean z = iterable instanceof Collection;
        s sVar = s.f11105s;
        if (!z) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Q0(iterable, linkedHashSet);
            int size = linkedHashSet.size();
            if (size == 0) {
                return sVar;
            }
            if (size != 1) {
                return linkedHashSet;
            }
            Set setSingleton = Collections.singleton(linkedHashSet.iterator().next());
            v4.d.l(setSingleton, "singleton(element)");
            return setSingleton;
        }
        Collection collection = (Collection) iterable;
        int size2 = collection.size();
        if (size2 == 0) {
            return sVar;
        }
        if (size2 != 1) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(c6.s(collection.size()));
            Q0(iterable, linkedHashSet2);
            return linkedHashSet2;
        }
        Set setSingleton2 = Collections.singleton(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        v4.d.l(setSingleton2, "singleton(element)");
        return setSingleton2;
    }
}
