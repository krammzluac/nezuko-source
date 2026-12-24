package g0;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class k extends z6.h implements e0.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f4453s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final c f4454t;

    public k(c cVar, int i9) {
        this.f4453s = i9;
        if (i9 != 1) {
            v4.d.m(cVar, "map");
            this.f4454t = cVar;
        } else {
            v4.d.m(cVar, "map");
            this.f4454t = cVar;
        }
    }

    @Override // z6.a
    public final int b() {
        int i9 = this.f4453s;
        c cVar = this.f4454t;
        switch (i9) {
            case 0:
                cVar.getClass();
                break;
            default:
                cVar.getClass();
                break;
        }
        return cVar.f4434t;
    }

    @Override // z6.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        int i9 = this.f4453s;
        c cVar = this.f4454t;
        switch (i9) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                v4.d.m(entry, "element");
                Object obj2 = cVar.get(entry.getKey());
                if (obj2 != null) {
                    return v4.d.c(obj2, entry.getValue());
                }
                return entry.getValue() == null && cVar.containsKey(entry.getKey());
            default:
                return cVar.containsKey(obj);
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i9 = this.f4453s;
        c cVar = this.f4454t;
        switch (i9) {
            case 0:
                return new l(cVar.f4433s, 0);
            default:
                return new l(cVar.f4433s, 1);
        }
    }
}
