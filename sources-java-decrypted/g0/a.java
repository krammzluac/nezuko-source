package g0;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a implements Map.Entry, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Object f4428s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f4429t;

    public a(Object obj, Object obj2) {
        this.f4428s = obj;
        this.f4429t = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
        return entry != null && v4.d.c(entry.getKey(), this.f4428s) && v4.d.c(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f4428s;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f4429t;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f4428s;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        Object value = getValue();
        return (value != null ? value.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4428s);
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
