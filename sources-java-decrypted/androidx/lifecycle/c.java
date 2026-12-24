package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f1542a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f1543b;

    public c(HashMap map) {
        this.f1543b = map;
        for (Map.Entry entry : map.entrySet()) {
            n nVar = (n) entry.getValue();
            List arrayList = (List) this.f1542a.get(nVar);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f1542a.put(nVar, arrayList);
            }
            arrayList.add((d) entry.getKey());
        }
    }

    public static void a(List list, v vVar, n nVar, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                d dVar = (d) list.get(size);
                dVar.getClass();
                try {
                    int i9 = dVar.f1544a;
                    Method method = dVar.f1545b;
                    if (i9 == 0) {
                        method.invoke(obj, new Object[0]);
                    } else if (i9 == 1) {
                        method.invoke(obj, vVar);
                    } else if (i9 == 2) {
                        method.invoke(obj, vVar, nVar);
                    }
                } catch (IllegalAccessException e9) {
                    throw new RuntimeException(e9);
                } catch (InvocationTargetException e10) {
                    throw new RuntimeException("Failed to call observer method", e10.getCause());
                }
            }
        }
    }
}
