package x5;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class h implements f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile f f10594s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile boolean f10595t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Object f10596u;

    @Override // x5.f
    public final Object get() {
        if (!this.f10595t) {
            synchronized (this) {
                try {
                    if (!this.f10595t) {
                        f fVar = this.f10594s;
                        Objects.requireNonNull(fVar);
                        Object obj = fVar.get();
                        this.f10596u = obj;
                        this.f10595t = true;
                        this.f10594s = null;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f10596u;
    }

    public final String toString() {
        Object string = this.f10594s;
        if (string == null) {
            String strValueOf = String.valueOf(this.f10596u);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 25);
            sb.append("<supplier that returned ");
            sb.append(strValueOf);
            sb.append(">");
            string = sb.toString();
        }
        String strValueOf2 = String.valueOf(string);
        StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 19);
        sb2.append("Suppliers.memoize(");
        sb2.append(strValueOf2);
        sb2.append(")");
        return sb2.toString();
    }
}
