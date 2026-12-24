package z6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends c6 {
    public static List A(Object[] objArr) {
        v4.d.m(objArr, "<this>");
        List listAsList = Arrays.asList(objArr);
        v4.d.l(listAsList, "asList(this)");
        return listAsList;
    }

    public static void B(int i9, int i10, int i11, byte[] bArr, byte[] bArr2) {
        v4.d.m(bArr, "<this>");
        v4.d.m(bArr2, "destination");
        System.arraycopy(bArr, i10, bArr2, i9, i11 - i10);
    }

    public static void C(int i9, int i10, int i11, int[] iArr, int[] iArr2) {
        v4.d.m(iArr, "<this>");
        v4.d.m(iArr2, "destination");
        System.arraycopy(iArr, i10, iArr2, i9, i11 - i10);
    }

    public static void D(int i9, int i10, int i11, Object[] objArr, Object[] objArr2) {
        v4.d.m(objArr, "<this>");
        v4.d.m(objArr2, "destination");
        System.arraycopy(objArr, i10, objArr2, i9, i11 - i10);
    }

    public static /* synthetic */ void E(int[] iArr, int[] iArr2, int i9, int i10) {
        if ((i10 & 8) != 0) {
            i9 = iArr.length;
        }
        C(0, 0, i9, iArr, iArr2);
    }

    public static /* synthetic */ void F(Object[] objArr, Object[] objArr2, int i9, int i10, int i11) {
        if ((i11 & 4) != 0) {
            i9 = 0;
        }
        if ((i11 & 8) != 0) {
            i10 = objArr.length;
        }
        D(0, i9, i10, objArr, objArr2);
    }

    public static void G(int i9, int i10, Object[] objArr) {
        v4.d.m(objArr, "<this>");
        Arrays.fill(objArr, i9, i10, (Object) null);
    }

    public static void H(Object[] objArr) {
        int length = objArr.length;
        v4.d.m(objArr, "<this>");
        Arrays.fill(objArr, 0, length, (Object) null);
    }

    public static ArrayList I(Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static int J(Object[] objArr, Object obj) {
        v4.d.m(objArr, "<this>");
        int i9 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i9 < length) {
                if (objArr[i9] == null) {
                    return i9;
                }
                i9++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i9 < length2) {
            if (v4.d.c(obj, objArr[i9])) {
                return i9;
            }
            i9++;
        }
        return -1;
    }

    public static final void K(HashMap map, y6.e[] eVarArr) {
        for (y6.e eVar : eVarArr) {
            map.put(eVar.f10885s, eVar.f10886t);
        }
    }

    public static char L(char[] cArr) {
        v4.d.m(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static Map M(ArrayList arrayList) {
        r rVar = r.f11104s;
        int size = arrayList.size();
        if (size == 0) {
            return rVar;
        }
        if (size != 1) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(c6.s(arrayList.size()));
            O(arrayList, linkedHashMap);
            return linkedHashMap;
        }
        y6.e eVar = (y6.e) arrayList.get(0);
        v4.d.m(eVar, "pair");
        Map mapSingletonMap = Collections.singletonMap(eVar.f10885s, eVar.f10886t);
        v4.d.l(mapSingletonMap, "singletonMap(pair.first, pair.second)");
        return mapSingletonMap;
    }

    public static Map N(LinkedHashMap linkedHashMap) {
        v4.d.m(linkedHashMap, "<this>");
        int size = linkedHashMap.size();
        if (size != 0) {
            return size != 1 ? new LinkedHashMap(linkedHashMap) : c6.x(linkedHashMap);
        }
        return r.f11104s;
    }

    public static final void O(ArrayList arrayList, LinkedHashMap linkedHashMap) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            y6.e eVar = (y6.e) it.next();
            linkedHashMap.put(eVar.f10885s, eVar.f10886t);
        }
    }

    public static ArrayList P(int[] iArr) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i9 : iArr) {
            arrayList.add(Integer.valueOf(i9));
        }
        return arrayList;
    }
}
