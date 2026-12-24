package x5;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class i implements f, Serializable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Object f10597s;

    public i(Object obj) {
        this.f10597s = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return i8.d.w(this.f10597s, ((i) obj).f10597s);
        }
        return false;
    }

    @Override // x5.f
    public final Object get() {
        return this.f10597s;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10597s});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f10597s);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 22);
        sb.append("Suppliers.ofInstance(");
        sb.append(strValueOf);
        sb.append(")");
        return sb.toString();
    }
}
