package y5;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Map.Entry {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Object f10854s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f10855t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ g f10856u;

    public e(g gVar, int i9) {
        this.f10856u = gVar;
        Object obj = g.B;
        this.f10854s = gVar.i()[i9];
        this.f10855t = i9;
    }

    @Override // java.util.Map.Entry
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return i8.d.w(this.f10854s, entry.getKey()) && i8.d.w(getValue(), entry.getValue());
    }

    @Override // java.util.Map.Entry
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final int hashCode() {
        Object value = getValue();
        Object obj = this.f10854s;
        return (obj == null ? 0 : obj.hashCode()) ^ (value != null ? value.hashCode() : 0);
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final String toString() {
        String strValueOf = String.valueOf(this.f10854s);
        String strValueOf2 = String.valueOf(getValue());
        StringBuilder sb = new StringBuilder(strValueOf2.length() + strValueOf.length() + 1);
        sb.append(strValueOf);
        sb.append("=");
        sb.append(strValueOf2);
        return sb.toString();
    }

    public final void d() {
        int i9 = this.f10855t;
        Object obj = this.f10854s;
        g gVar = this.f10856u;
        if (i9 != -1 && i9 < gVar.size()) {
            if (i8.d.w(obj, gVar.i()[this.f10855t])) {
                return;
            }
        }
        Object obj2 = g.B;
        this.f10855t = gVar.d(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f10854s;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        g gVar = this.f10856u;
        Map mapB = gVar.b();
        if (mapB != null) {
            return mapB.get(this.f10854s);
        }
        d();
        int i9 = this.f10855t;
        if (i9 == -1) {
            return null;
        }
        return gVar.j()[i9];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        g gVar = this.f10856u;
        Map mapB = gVar.b();
        Object obj2 = this.f10854s;
        if (mapB != null) {
            return mapB.put(obj2, obj);
        }
        d();
        int i9 = this.f10855t;
        if (i9 == -1) {
            gVar.put(obj2, obj);
            return null;
        }
        Object obj3 = gVar.j()[i9];
        gVar.j()[this.f10855t] = obj;
        return obj3;
    }
}
