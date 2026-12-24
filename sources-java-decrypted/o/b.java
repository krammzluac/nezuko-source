package o;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class b extends k implements Map {
    public a z;

    public b(int i9) {
        if (i9 == 0) {
            this.f6803s = d.f6775a;
            this.f6804t = d.f6776b;
        } else {
            a(i9);
        }
        this.f6805u = 0;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        int i9 = 0;
        if (this.z == null) {
            this.z = new a(0, this);
        }
        a aVar = this.z;
        if (((h) aVar.f5034a) == null) {
            aVar.f5034a = new h(aVar, i9);
        }
        return (h) aVar.f5034a;
    }

    @Override // java.util.Map
    public final Set keySet() {
        if (this.z == null) {
            this.z = new a(0, this);
        }
        a aVar = this.z;
        if (((h) aVar.f5035b) == null) {
            aVar.f5035b = new h(aVar, 1);
        }
        return (h) aVar.f5035b;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.f6805u);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        if (this.z == null) {
            this.z = new a(0, this);
        }
        a aVar = this.z;
        if (((j) aVar.f5036c) == null) {
            aVar.f5036c = new j(aVar);
        }
        return (j) aVar.f5036c;
    }

    public b(b bVar) {
        if (bVar != null) {
            int i9 = bVar.f6805u;
            b(i9);
            if (this.f6805u != 0) {
                for (int i10 = 0; i10 < i9; i10++) {
                    put(bVar.h(i10), bVar.j(i10));
                }
            } else if (i9 > 0) {
                System.arraycopy(bVar.f6803s, 0, this.f6803s, 0, i9);
                System.arraycopy(bVar.f6804t, 0, this.f6804t, 0, i9 << 1);
                this.f6805u = i9;
            }
        }
    }
}
