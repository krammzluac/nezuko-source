package l;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class g implements Iterable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c f6141s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public c f6142t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final WeakHashMap f6143u = new WeakHashMap();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f6144v = 0;

    public c b(Object obj) {
        c cVar = this.f6141s;
        while (cVar != null && !cVar.f6132s.equals(obj)) {
            cVar = cVar.f6134u;
        }
        return cVar;
    }

    public Object d(Object obj) {
        c cVarB = b(obj);
        if (cVarB == null) {
            return null;
        }
        this.f6144v--;
        WeakHashMap weakHashMap = this.f6143u;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((f) it.next()).a(cVarB);
            }
        }
        c cVar = cVarB.f6135v;
        c cVar2 = cVarB.f6134u;
        if (cVar != null) {
            cVar.f6134u = cVar2;
        } else {
            this.f6141s = cVar2;
        }
        c cVar3 = cVarB.f6134u;
        if (cVar3 != null) {
            cVar3.f6135v = cVar;
        } else {
            this.f6142t = cVar;
        }
        cVarB.f6134u = null;
        cVarB.f6135v = null;
        return cVarB.f6133t;
    }

    public final boolean equals(Object obj) {
        e eVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f6144v != gVar.f6144v) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = gVar.iterator();
        while (true) {
            eVar = (e) it;
            if (!eVar.hasNext()) {
                break;
            }
            e eVar2 = (e) it2;
            if (!eVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) eVar.next();
            Object next = eVar2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (eVar.hasNext() || ((e) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) eVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        b bVar = new b(this.f6141s, this.f6142t, 0);
        this.f6143u.put(bVar, Boolean.FALSE);
        return bVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) eVar.next()).toString());
            if (eVar.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
