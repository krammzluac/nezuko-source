package i1;

import androidx.compose.ui.platform.j1;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f implements r, Iterable, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final LinkedHashMap f5172s = new LinkedHashMap();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f5173t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f5174u;

    public final boolean b(q qVar) {
        v4.d.m(qVar, "key");
        return this.f5172s.containsKey(qVar);
    }

    public final Object d(q qVar) {
        v4.d.m(qVar, "key");
        Object obj = this.f5172s.get(qVar);
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("Key not present: " + qVar + " - consider getOrElse or getOrNull");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return v4.d.c(this.f5172s, fVar.f5172s) && this.f5173t == fVar.f5173t && this.f5174u == fVar.f5174u;
    }

    public final void f(q qVar, Object obj) {
        v4.d.m(qVar, "key");
        this.f5172s.put(qVar, obj);
    }

    public final int hashCode() {
        return (((this.f5172s.hashCode() * 31) + (this.f5173t ? 1231 : 1237)) * 31) + (this.f5174u ? 1231 : 1237);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f5172s.entrySet().iterator();
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.f5173t) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.f5174u) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        for (Map.Entry entry : this.f5172s.entrySet()) {
            q qVar = (q) entry.getKey();
            Object value = entry.getValue();
            sb.append(str);
            sb.append(qVar.f5221a);
            sb.append(" : ");
            sb.append(value);
            str = ", ";
        }
        return j1.s(this) + "{ " + ((Object) sb) + " }";
    }
}
