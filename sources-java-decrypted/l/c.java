package l;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Map.Entry {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Object f6132s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f6133t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public c f6134u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public c f6135v;

    public c(Object obj, Object obj2) {
        this.f6132s = obj;
        this.f6133t = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f6132s.equals(cVar.f6132s) && this.f6133t.equals(cVar.f6133t);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f6132s;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f6133t;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f6132s.hashCode() ^ this.f6133t.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f6132s + "=" + this.f6133t;
    }
}
