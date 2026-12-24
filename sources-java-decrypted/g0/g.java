package g0;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class g extends z6.g {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f4448s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final e f4449t;

    public g(int i9, e eVar) {
        this.f4448s = i9;
        if (i9 != 1) {
            v4.d.m(eVar, "builder");
            this.f4449t = eVar;
        } else {
            v4.d.m(eVar, "builder");
            this.f4449t = eVar;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f4448s) {
            case 0:
                v4.d.m((Map.Entry) obj, "element");
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final boolean b(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        v4.d.m(entry, "element");
        Object key = entry.getKey();
        e eVar = this.f4449t;
        Object obj2 = eVar.get(key);
        if (obj2 != null) {
            return v4.d.c(obj2, entry.getValue());
        }
        return entry.getValue() == null && eVar.containsKey(entry.getKey());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        int i9 = this.f4448s;
        e eVar = this.f4449t;
        switch (i9) {
            case 0:
                eVar.clear();
                break;
            default:
                eVar.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f4448s) {
            case 0:
                return b(obj);
            default:
                return this.f4449t.containsKey(obj);
        }
    }

    public final boolean d(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        v4.d.m(entry, "element");
        return this.f4449t.remove(entry.getKey(), entry.getValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i9 = this.f4448s;
        e eVar = this.f4449t;
        switch (i9) {
            case 0:
                return new h(eVar);
            default:
                return new i(0, eVar);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f4448s) {
            case 0:
                return d(obj);
            default:
                e eVar = this.f4449t;
                if (!eVar.containsKey(obj)) {
                    return false;
                }
                eVar.remove(obj);
                return true;
        }
    }
}
