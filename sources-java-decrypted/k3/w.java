package k3;

import android.content.Context;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {
    public static final /* synthetic */ int B = 0;
    public String A;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f6061s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public y f6062t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f6063u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public CharSequence f6064v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ArrayList f6065w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final o.l f6066x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final LinkedHashMap f6067y;
    public int z;

    static {
        new LinkedHashMap();
    }

    public w(n0 n0Var) {
        v4.d.m(n0Var, "navigator");
        LinkedHashMap linkedHashMap = o0.f6024b;
        this.f6061s = v1.s.o(n0Var.getClass());
        this.f6065w = new ArrayList();
        this.f6066x = new o.l();
        this.f6067y = new LinkedHashMap();
    }

    public final void b(u uVar) {
        Map mapN = z6.k.N(this.f6067y);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapN.entrySet()) {
            g gVar = (g) entry.getValue();
            if (!gVar.f5974b && !gVar.f5975c) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            String str = (String) obj;
            ArrayList arrayList2 = uVar.f6047d;
            Collection collectionValues = uVar.f6048e.values();
            ArrayList arrayList3 = new ArrayList();
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                z6.m.A0(((s) it.next()).f6040b, arrayList3);
            }
            if (!z6.o.M0(arrayList3, arrayList2).contains(str)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            this.f6065w.add(uVar);
            return;
        }
        throw new IllegalArgumentException(("Deep link " + uVar.f6044a + " can't be used to open destination " + this + ".\nFollowing required arguments are missing: " + arrayList).toString());
    }

    public final Bundle d(Bundle bundle) {
        LinkedHashMap linkedHashMap = this.f6067y;
        if (bundle == null && (linkedHashMap == null || linkedHashMap.isEmpty())) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            g gVar = (g) entry.getValue();
            gVar.getClass();
            v4.d.m(str, "name");
            if (gVar.f5975c) {
                gVar.f5973a.d(bundle2, str, gVar.f5976d);
            }
        }
        if (bundle != null) {
            bundle2.putAll(bundle);
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str2 = (String) entry2.getKey();
                g gVar2 = (g) entry2.getValue();
                gVar2.getClass();
                v4.d.m(str2, "name");
                boolean z = gVar2.f5974b;
                k0 k0Var = gVar2.f5973a;
                if (z || !bundle2.containsKey(str2) || bundle2.get(str2) != null) {
                    try {
                        k0Var.a(str2, bundle2);
                    } catch (ClassCastException unused) {
                    }
                }
                throw new IllegalArgumentException(("Wrong argument type for '" + str2 + "' in argument bundle. " + k0Var.b() + " expected.").toString());
            }
        }
        return bundle2;
    }

    public boolean equals(Object obj) {
        boolean z;
        boolean z8;
        if (obj == null || !(obj instanceof w)) {
            return false;
        }
        ArrayList arrayList = this.f6065w;
        w wVar = (w) obj;
        ArrayList arrayList2 = wVar.f6065w;
        v4.d.m(arrayList, "<this>");
        v4.d.m(arrayList2, "other");
        LinkedHashSet linkedHashSet = new LinkedHashSet(arrayList);
        linkedHashSet.retainAll(arrayList2);
        boolean z9 = linkedHashSet.size() == arrayList.size();
        o.l lVar = this.f6066x;
        int iH = lVar.h();
        o.l lVar2 = wVar.f6066x;
        if (iH != lVar2.h()) {
            z = false;
            break;
        }
        Iterator it = q7.j.x(s7.z.N(lVar)).iterator();
        loop0: while (true) {
            if (!it.hasNext()) {
                Iterator it2 = q7.j.x(s7.z.N(lVar2)).iterator();
                loop2: while (true) {
                    if (!it2.hasNext()) {
                        z = true;
                        break;
                    }
                    f fVar = (f) it2.next();
                    if (lVar.f6807s) {
                        lVar.d();
                    }
                    int i9 = 0;
                    while (true) {
                        if (i9 < lVar.f6810v) {
                            if (lVar.f6809u[i9] != fVar) {
                                i9++;
                            } else if (i9 >= 0) {
                            }
                        }
                    }
                }
            } else {
                f fVar2 = (f) it.next();
                if (lVar2.f6807s) {
                    lVar2.d();
                }
                int i10 = 0;
                while (true) {
                    if (i10 < lVar2.f6810v) {
                        if (lVar2.f6809u[i10] != fVar2) {
                            i10++;
                        } else if (i10 >= 0) {
                        }
                    }
                }
            }
            z = false;
            break;
        }
        LinkedHashMap linkedHashMap = this.f6067y;
        int size = z6.k.N(linkedHashMap).size();
        LinkedHashMap linkedHashMap2 = wVar.f6067y;
        if (size != z6.k.N(linkedHashMap2).size()) {
            z8 = false;
            break;
        }
        Set setEntrySet = z6.k.N(linkedHashMap).entrySet();
        v4.d.m(setEntrySet, "<this>");
        Iterator it3 = setEntrySet.iterator();
        while (true) {
            if (!it3.hasNext()) {
                Set setEntrySet2 = z6.k.N(linkedHashMap2).entrySet();
                v4.d.m(setEntrySet2, "<this>");
                Iterator it4 = setEntrySet2.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        z8 = true;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it4.next();
                    if (!z6.k.N(linkedHashMap).containsKey(entry.getKey()) || !v4.d.c(z6.k.N(linkedHashMap).get(entry.getKey()), entry.getValue())) {
                    }
                }
            } else {
                Map.Entry entry2 = (Map.Entry) it3.next();
                if (!z6.k.N(linkedHashMap2).containsKey(entry2.getKey()) || !v4.d.c(z6.k.N(linkedHashMap2).get(entry2.getKey()), entry2.getValue())) {
                }
            }
            z8 = false;
            break;
        }
        return this.z == wVar.z && v4.d.c(this.A, wVar.A) && z9 && z && z8;
    }

    public final f f(int i9) {
        o.l lVar = this.f6066x;
        f fVar = lVar.h() == 0 ? null : (f) lVar.e(i9, null);
        if (fVar != null) {
            return fVar;
        }
        y yVar = this.f6062t;
        if (yVar != null) {
            return yVar.f(i9);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:141:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:153:0x031a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0170  */
    /* JADX WARN: Multi-variable type inference failed */
    public v g(d.e eVar) {
        Bundle bundle;
        int i9;
        int i10;
        List listT;
        List listP0;
        List listT2;
        Matcher matcher;
        Bundle bundle2;
        g gVar;
        Matcher matcher2;
        Uri uri;
        LinkedHashMap linkedHashMap;
        Iterator it;
        String strGroup;
        Matcher matcher3;
        w wVar = this;
        ArrayList<u> arrayList = wVar.f6065w;
        Bundle bundle3 = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        v vVar = null;
        for (u uVar : arrayList) {
            Uri uri2 = (Uri) eVar.f3639t;
            if (uri2 != null) {
                Map mapN = z6.k.N(wVar.f6067y);
                uVar.getClass();
                Pattern pattern = (Pattern) uVar.f6050g.getValue();
                if (pattern != null) {
                    matcher3 = pattern.matcher(uri2.toString());
                } else {
                    matcher = bundle3;
                }
                if (matcher != 0 && matcher.matches()) {
                    bundle2 = new Bundle();
                    ArrayList arrayList2 = uVar.f6047d;
                    int size = arrayList2.size();
                    int i11 = 0;
                    while (i11 < size) {
                        matcher = matcher3;
                        String str = (String) arrayList2.get(i11);
                        i11++;
                        String strDecode = Uri.decode(matcher.group(i11));
                        g gVar2 = (g) mapN.get(str);
                        try {
                            v4.d.l(strDecode, "value");
                            u.b(bundle2, str, strDecode, gVar2);
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                    matcher = matcher3;
                    if (uVar.f6051h) {
                        LinkedHashMap linkedHashMap2 = uVar.f6048e;
                        Iterator it2 = linkedHashMap2.keySet().iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                String str2 = (String) it2.next();
                                s sVar = (s) linkedHashMap2.get(str2);
                                String queryParameter = uri2.getQueryParameter(str2);
                                if (uVar.f6052i) {
                                    String string = uri2.toString();
                                    v4.d.l(string, "deepLink.toString()");
                                    String strW0 = r7.i.W0(string, '?');
                                    if (!v4.d.c(strW0, string)) {
                                        queryParameter = strW0;
                                    }
                                }
                                if (queryParameter != null) {
                                    v4.d.j(sVar);
                                    matcher2 = Pattern.compile(sVar.f6039a, 32).matcher(queryParameter);
                                    if (!matcher2.matches()) {
                                    }
                                } else {
                                    matcher2 = null;
                                }
                                Bundle bundle4 = new Bundle();
                                try {
                                    v4.d.j(sVar);
                                    ArrayList arrayList3 = sVar.f6040b;
                                    int size2 = arrayList3.size();
                                    int i12 = 0;
                                    while (i12 < size2) {
                                        if (matcher2 != null) {
                                            try {
                                                strGroup = matcher2.group(i12 + 1);
                                                if (strGroup == null) {
                                                    strGroup = "";
                                                }
                                            } catch (IllegalArgumentException unused2) {
                                                uri = uri2;
                                                linkedHashMap = linkedHashMap2;
                                                it = it2;
                                            }
                                        } else {
                                            strGroup = null;
                                        }
                                        uri = uri2;
                                        try {
                                            String str3 = (String) arrayList3.get(i12);
                                            linkedHashMap = linkedHashMap2;
                                            try {
                                                g gVar3 = (g) mapN.get(str3);
                                                if (strGroup != null) {
                                                    it = it2;
                                                    try {
                                                        if (!v4.d.c(strGroup, '{' + str3 + '}')) {
                                                            u.b(bundle4, str3, strGroup, gVar3);
                                                        }
                                                    } catch (IllegalArgumentException unused3) {
                                                        it2 = it;
                                                        uri2 = uri;
                                                        linkedHashMap2 = linkedHashMap;
                                                    }
                                                } else {
                                                    it = it2;
                                                }
                                                i12++;
                                                it2 = it;
                                                uri2 = uri;
                                                linkedHashMap2 = linkedHashMap;
                                            } catch (IllegalArgumentException unused4) {
                                                it = it2;
                                                it2 = it;
                                                uri2 = uri;
                                                linkedHashMap2 = linkedHashMap;
                                            }
                                        } catch (IllegalArgumentException unused5) {
                                            linkedHashMap = linkedHashMap2;
                                            it = it2;
                                            it2 = it;
                                            uri2 = uri;
                                            linkedHashMap2 = linkedHashMap;
                                        }
                                    }
                                    uri = uri2;
                                    linkedHashMap = linkedHashMap2;
                                    it = it2;
                                    bundle2.putAll(bundle4);
                                } catch (IllegalArgumentException unused6) {
                                    uri = uri2;
                                }
                                it2 = it;
                                uri2 = uri;
                                linkedHashMap2 = linkedHashMap;
                            } else {
                                for (Map.Entry entry : mapN.entrySet()) {
                                    String str4 = (String) entry.getKey();
                                    gVar = (g) entry.getValue();
                                    if (gVar != null || gVar.f5974b || gVar.f5975c || bundle2.containsKey(str4)) {
                                    }
                                }
                            }
                            bundle2 = null;
                            break;
                        }
                    }
                    while (r1.hasNext()) {
                        String str5 = (String) entry.getKey();
                        gVar = (g) entry.getValue();
                        if (gVar != null) {
                        }
                    }
                } else {
                    matcher = matcher3;
                    matcher = matcher3;
                    bundle2 = bundle3;
                }
                bundle = bundle2;
            } else {
                bundle = null;
            }
            String str6 = (String) eVar.f3640u;
            boolean z = str6 != null && v4.d.c(str6, uVar.f6045b);
            String str7 = (String) eVar.f3641v;
            if (str7 != null) {
                uVar.getClass();
                String str8 = uVar.f6046c;
                if (str8 != null) {
                    Pattern pattern2 = (Pattern) uVar.f6054k.getValue();
                    v4.d.j(pattern2);
                    if (pattern2.matcher(str7).matches()) {
                        Pattern patternCompile = Pattern.compile("/");
                        v4.d.l(patternCompile, "compile(pattern)");
                        r7.i.R0(0);
                        Matcher matcher4 = patternCompile.matcher(str8);
                        if (matcher4.find()) {
                            ArrayList arrayList4 = new ArrayList(10);
                            int iEnd = 0;
                            do {
                                arrayList4.add(str8.subSequence(iEnd, matcher4.start()).toString());
                                iEnd = matcher4.end();
                            } while (matcher4.find());
                            arrayList4.add(str8.subSequence(iEnd, str8.length()).toString());
                            listT = arrayList4;
                        } else {
                            listT = v4.d.T(str8.toString());
                        }
                        boolean zIsEmpty = listT.isEmpty();
                        List listP1 = z6.q.f11103s;
                        if (zIsEmpty) {
                            listP0 = listP1;
                            break;
                        }
                        ListIterator listIterator = listT.listIterator(listT.size());
                        while (true) {
                            if (!listIterator.hasPrevious()) {
                                listP0 = listP1;
                                break;
                            }
                            if (((String) listIterator.previous()).length() != 0) {
                                listP0 = z6.o.P0(listT, listIterator.nextIndex() + 1);
                                break;
                            }
                        }
                        String str9 = (String) listP0.get(0);
                        String str10 = (String) listP0.get(1);
                        Pattern patternCompile2 = Pattern.compile("/");
                        v4.d.l(patternCompile2, "compile(pattern)");
                        r7.i.R0(0);
                        Matcher matcher5 = patternCompile2.matcher(str7);
                        if (matcher5.find()) {
                            ArrayList arrayList5 = new ArrayList(10);
                            int iEnd2 = 0;
                            do {
                                arrayList5.add(str7.subSequence(iEnd2, matcher5.start()).toString());
                                iEnd2 = matcher5.end();
                            } while (matcher5.find());
                            arrayList5.add(str7.subSequence(iEnd2, str7.length()).toString());
                            listT2 = arrayList5;
                        } else {
                            listT2 = v4.d.T(str7.toString());
                        }
                        if (!listT2.isEmpty()) {
                            ListIterator listIterator2 = listT2.listIterator(listT2.size());
                            while (listIterator2.hasPrevious()) {
                                if (((String) listIterator2.previous()).length() != 0) {
                                    listP1 = z6.o.P0(listT2, listIterator2.nextIndex() + 1);
                                    break;
                                }
                            }
                        }
                        List list = listP1;
                        String str11 = (String) list.get(0);
                        String str12 = (String) list.get(1);
                        i10 = v4.d.c(str9, str11) ? 2 : 0;
                        if (v4.d.c(str10, str12)) {
                            i10++;
                        }
                    } else {
                        i10 = -1;
                    }
                } else {
                    i10 = -1;
                }
                i9 = i10;
            } else {
                i9 = -1;
            }
            if (bundle != null || z || i9 > -1) {
                v vVar2 = new v(this, bundle, uVar.f6055l, z, i9);
                if (vVar == null || vVar2.compareTo(vVar) > 0) {
                    bundle3 = null;
                    vVar = vVar2;
                } else {
                    bundle3 = null;
                }
            } else {
                bundle3 = null;
            }
            wVar = this;
        }
        return vVar;
    }

    public void h(Context context, AttributeSet attributeSet) {
        Object next;
        String str;
        String str2;
        v4.d.m(context, "context");
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, l3.a.f6334e);
        v4.d.l(typedArrayObtainAttributes, "context.resources.obtain…s, R.styleable.Navigator)");
        String string = typedArrayObtainAttributes.getString(2);
        if (string == null) {
            this.z = 0;
            this.f6063u = null;
        } else {
            if (!(!r7.i.J0(string))) {
                throw new IllegalArgumentException("Cannot have an empty route".toString());
            }
            String strConcat = "android-app://androidx.navigation/".concat(string);
            this.z = strConcat.hashCode();
            this.f6063u = null;
            b(new u(strConcat, null, null));
        }
        ArrayList arrayList = this.f6065w;
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                str = ((u) next).f6044a;
                str2 = this.A;
            }
        } while (!v4.d.c(str, str2 != null ? "android-app://androidx.navigation/".concat(str2) : ""));
        j7.v.b(arrayList);
        arrayList.remove(next);
        this.A = string;
        if (typedArrayObtainAttributes.hasValue(1)) {
            int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
            this.z = resourceId;
            this.f6063u = null;
            this.f6063u = v1.s.m(context, resourceId);
        }
        this.f6064v = typedArrayObtainAttributes.getText(0);
        typedArrayObtainAttributes.recycle();
    }

    public int hashCode() {
        Set<String> setKeySet;
        int i9 = this.z * 31;
        String str = this.A;
        int iHashCode = i9 + (str != null ? str.hashCode() : 0);
        for (u uVar : this.f6065w) {
            int i10 = iHashCode * 31;
            String str2 = uVar.f6044a;
            int iHashCode2 = (i10 + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = uVar.f6045b;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = uVar.f6046c;
            iHashCode = iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }
        o.m mVarN = s7.z.N(this.f6066x);
        while (mVarN.hasNext()) {
            f fVar = (f) mVarN.next();
            int i11 = ((iHashCode * 31) + fVar.f5969a) * 31;
            c0 c0Var = fVar.f5970b;
            iHashCode = i11 + (c0Var != null ? c0Var.hashCode() : 0);
            Bundle bundle = fVar.f5971c;
            if (bundle != null && (setKeySet = bundle.keySet()) != null) {
                for (String str5 : setKeySet) {
                    int i12 = iHashCode * 31;
                    Bundle bundle2 = fVar.f5971c;
                    v4.d.j(bundle2);
                    Object obj = bundle2.get(str5);
                    iHashCode = i12 + (obj != null ? obj.hashCode() : 0);
                }
            }
        }
        LinkedHashMap linkedHashMap = this.f6067y;
        for (String str6 : z6.k.N(linkedHashMap).keySet()) {
            int iHashCode4 = (str6.hashCode() + (iHashCode * 31)) * 31;
            Object obj2 = z6.k.N(linkedHashMap).get(str6);
            iHashCode = (obj2 != null ? obj2.hashCode() : 0) + iHashCode4;
        }
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        String hexString = this.f6063u;
        if (hexString == null) {
            sb.append("0x");
            hexString = Integer.toHexString(this.z);
        }
        sb.append(hexString);
        sb.append(")");
        String str = this.A;
        if (str != null && !r7.i.J0(str)) {
            sb.append(" route=");
            sb.append(this.A);
        }
        if (this.f6064v != null) {
            sb.append(" label=");
            sb.append(this.f6064v);
        }
        String string = sb.toString();
        v4.d.l(string, "sb.toString()");
        return string;
    }
}
