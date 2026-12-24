package y5;

import com.google.android.gms.internal.measurement.q7;
import com.google.android.gms.internal.measurement.r7;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class c extends AbstractSet {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f10848s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ AbstractMap f10849t;

    public /* synthetic */ c(AbstractMap abstractMap, int i9) {
        this.f10848s = i9;
        this.f10849t = abstractMap;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* synthetic */ boolean add(Object obj) {
        switch (this.f10848s) {
            case 2:
                Map.Entry entry = (Map.Entry) obj;
                if (contains(entry)) {
                    return false;
                }
                ((q7) this.f10849t).e((Comparable) entry.getKey(), entry.getValue());
                return true;
            default:
                return super.add(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        int i9 = this.f10848s;
        AbstractMap abstractMap = this.f10849t;
        switch (i9) {
            case 0:
                ((g) abstractMap).clear();
                break;
            case 1:
                ((g) abstractMap).clear();
                break;
            default:
                ((q7) abstractMap).a();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int i9 = this.f10848s;
        AbstractMap abstractMap = this.f10849t;
        switch (i9) {
            case 0:
                g gVar = (g) abstractMap;
                Map mapB = gVar.b();
                if (mapB != null) {
                    return mapB.entrySet().contains(obj);
                }
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                int iD = gVar.d(entry.getKey());
                return iD != -1 && i8.d.w(gVar.j()[iD], entry.getValue());
            case 1:
                return ((g) abstractMap).containsKey(obj);
            default:
                Map.Entry entry2 = (Map.Entry) obj;
                Object objB = ((q7) abstractMap).b(entry2.getKey());
                Object value = entry2.getValue();
                if (objB != value) {
                    return objB != null && objB.equals(value);
                }
                return true;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        int i9 = this.f10848s;
        AbstractMap abstractMap = this.f10849t;
        switch (i9) {
            case 0:
                g gVar = (g) abstractMap;
                Map mapB = gVar.b();
                return mapB != null ? mapB.entrySet().iterator() : new b(gVar, 1);
            case 1:
                g gVar2 = (g) abstractMap;
                Map mapB2 = gVar2.b();
                return mapB2 != null ? mapB2.keySet().iterator() : new b(gVar2, 0);
            default:
                return new r7((q7) abstractMap);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i9 = this.f10848s;
        AbstractMap abstractMap = this.f10849t;
        switch (i9) {
            case 0:
                g gVar = (g) abstractMap;
                Map mapB = gVar.b();
                if (mapB != null) {
                    return mapB.entrySet().remove(obj);
                }
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (gVar.f()) {
                    return false;
                }
                int iC = gVar.c();
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = gVar.f10858s;
                Objects.requireNonNull(obj2);
                int iR0 = q4.a.r0(key, value, iC, obj2, gVar.h(), gVar.i(), gVar.j());
                if (iR0 == -1) {
                    return false;
                }
                gVar.e(iR0, iC);
                gVar.f10863x--;
                gVar.f10862w += 32;
                return true;
            case 1:
                g gVar2 = (g) abstractMap;
                Map mapB2 = gVar2.b();
                if (mapB2 != null) {
                    return mapB2.keySet().remove(obj);
                }
                return gVar2.g(obj) != g.B;
            default:
                Map.Entry entry2 = (Map.Entry) obj;
                if (!contains(entry2)) {
                    return false;
                }
                ((q7) abstractMap).c(entry2.getKey());
                return true;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i9 = this.f10848s;
        AbstractMap abstractMap = this.f10849t;
        switch (i9) {
            case 0:
                return ((g) abstractMap).size();
            case 1:
                return ((g) abstractMap).size();
            default:
                return ((q7) abstractMap).d();
        }
    }
}
