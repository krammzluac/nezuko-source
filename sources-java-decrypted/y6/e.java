package y6;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Serializable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Object f10885s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f10886t;

    public e(Object obj, Object obj2) {
        this.f10885s = obj;
        this.f10886t = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return v4.d.c(this.f10885s, eVar.f10885s) && v4.d.c(this.f10886t, eVar.f10886t);
    }

    public final int hashCode() {
        Object obj = this.f10885s;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f10886t;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f10885s + ", " + this.f10886t + ')';
    }
}
