package o;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Iterator, Map.Entry {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f6794s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ i.d f6797v;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f6796u = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f6795t = -1;

    public i(i.d dVar) {
        this.f6797v = dVar;
        this.f6794s = dVar.g() - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f6796u) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i9 = this.f6795t;
        i.d dVar = this.f6797v;
        Object objE = dVar.e(i9, 0);
        if (key != objE && (key == null || !key.equals(objE))) {
            return false;
        }
        Object value = entry.getValue();
        Object objE2 = dVar.e(this.f6795t, 1);
        return value == objE2 || (value != null && value.equals(objE2));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (!this.f6796u) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.f6797v.e(this.f6795t, 0);
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (!this.f6796u) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.f6797v.e(this.f6795t, 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6795t < this.f6794s;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f6796u) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i9 = this.f6795t;
        i.d dVar = this.f6797v;
        Object objE = dVar.e(i9, 0);
        Object objE2 = dVar.e(this.f6795t, 1);
        return (objE == null ? 0 : objE.hashCode()) ^ (objE2 != null ? objE2.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f6795t++;
        this.f6796u = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f6796u) {
            throw new IllegalStateException();
        }
        this.f6797v.k(this.f6795t);
        this.f6795t--;
        this.f6794s--;
        this.f6796u = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f6796u) {
            return this.f6797v.l(this.f6795t, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
