package k0;

import androidx.compose.ui.platform.t;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i7.c f5744a = t.L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f5745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f5746c;

    public f(LinkedHashMap linkedHashMap) {
        this.f5745b = linkedHashMap != null ? new LinkedHashMap(linkedHashMap) : new LinkedHashMap();
        this.f5746c = new LinkedHashMap();
    }

    @Override // k0.d
    public final boolean a(Object obj) {
        return ((Boolean) this.f5744a.invoke(obj)).booleanValue();
    }

    @Override // k0.d
    public final Map b() {
        LinkedHashMap linkedHashMap = this.f5745b;
        v4.d.m(linkedHashMap, "<this>");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        for (Map.Entry entry : this.f5746c.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() == 1) {
                Object objInvoke = ((i7.a) list.get(0)).invoke();
                if (objInvoke == null) {
                    continue;
                } else {
                    if (!a(objInvoke)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    linkedHashMap2.put(str, v4.d.d(objInvoke));
                }
            } else {
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i9 = 0; i9 < size; i9++) {
                    Object objInvoke2 = ((i7.a) list.get(i9)).invoke();
                    if (objInvoke2 != null && !a(objInvoke2)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    arrayList.add(objInvoke2);
                }
                linkedHashMap2.put(str, arrayList);
            }
        }
        return linkedHashMap2;
    }

    @Override // k0.d
    public final Object c(String str) {
        v4.d.m(str, "key");
        LinkedHashMap linkedHashMap = this.f5745b;
        List list = (List) linkedHashMap.remove(str);
        if (list == null || !(!list.isEmpty())) {
            return null;
        }
        if (list.size() > 1) {
            linkedHashMap.put(str, list.subList(1, list.size()));
        }
        return list.get(0);
    }

    @Override // k0.d
    public final e d(String str, c cVar) {
        v4.d.m(str, "key");
        if (!(!r7.i.J0(str))) {
            throw new IllegalArgumentException("Registered key is empty or blank".toString());
        }
        LinkedHashMap linkedHashMap = this.f5746c;
        Object arrayList = linkedHashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(str, arrayList);
        }
        ((List) arrayList).add(cVar);
        return new e(this, str, cVar);
    }
}
