package x5;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class g implements f, Serializable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final f f10591s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile transient boolean f10592t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public transient Object f10593u;

    public g(f fVar) {
        this.f10591s = fVar;
    }

    @Override // x5.f
    public final Object get() {
        if (!this.f10592t) {
            synchronized (this) {
                try {
                    if (!this.f10592t) {
                        Object obj = this.f10591s.get();
                        this.f10593u = obj;
                        this.f10592t = true;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f10593u;
    }

    public final String toString() {
        Object string;
        if (this.f10592t) {
            String strValueOf = String.valueOf(this.f10593u);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 25);
            sb.append("<supplier that returned ");
            sb.append(strValueOf);
            sb.append(">");
            string = sb.toString();
        } else {
            string = this.f10591s;
        }
        String strValueOf2 = String.valueOf(string);
        StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 19);
        sb2.append("Suppliers.memoize(");
        sb2.append(strValueOf2);
        sb2.append(")");
        return sb2.toString();
    }
}
