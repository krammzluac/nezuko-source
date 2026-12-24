package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Class[] f1563f = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f1564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f1566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f1567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l0 f1568e;

    public m0() {
        this.f1564a = new LinkedHashMap();
        this.f1565b = new LinkedHashMap();
        this.f1566c = new LinkedHashMap();
        this.f1567d = new LinkedHashMap();
        this.f1568e = new l0(this, 1);
    }

    public static Bundle a(m0 m0Var) {
        v4.d.m(m0Var, "this$0");
        Iterator it = z6.k.N(m0Var.f1565b).entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            LinkedHashMap linkedHashMap = m0Var.f1564a;
            int i9 = 0;
            if (!zHasNext) {
                Set<String> setKeySet = linkedHashMap.keySet();
                ArrayList arrayList = new ArrayList(setKeySet.size());
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                for (String str : setKeySet) {
                    arrayList.add(str);
                    arrayList2.add(linkedHashMap.get(str));
                }
                return s4.h.h(new y6.e("keys", arrayList), new y6.e("values", arrayList2));
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str2 = (String) entry.getKey();
            Bundle bundleA = ((t3.b) entry.getValue()).a();
            v4.d.m(str2, "key");
            if (bundleA != null) {
                Class[] clsArr = f1563f;
                while (true) {
                    if (i9 >= 29) {
                        throw new IllegalArgumentException("Can't put value with type " + bundleA.getClass() + " into saved state");
                    }
                    Class cls = clsArr[i9];
                    v4.d.j(cls);
                    if (cls.isInstance(bundleA)) {
                        break;
                    }
                    i9++;
                }
            }
            Object obj = m0Var.f1566c.get(str2);
            b0 b0Var = obj instanceof b0 ? (b0) obj : null;
            if (b0Var != null) {
                b0Var.e(bundleA);
            } else {
                linkedHashMap.put(str2, bundleA);
            }
            v7.w wVar = (v7.w) m0Var.f1567d.get(str2);
            if (wVar != null) {
                ((v7.p0) wVar).k(bundleA);
            }
        }
    }

    public m0(HashMap map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f1564a = linkedHashMap;
        this.f1565b = new LinkedHashMap();
        this.f1566c = new LinkedHashMap();
        this.f1567d = new LinkedHashMap();
        this.f1568e = new l0(this, 0);
        linkedHashMap.putAll(map);
    }
}
