package g0;

import androidx.recyclerview.widget.p0;

/* JADX INFO: loaded from: classes.dex */
public final class c extends z6.e implements e0.e {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final c f4432u = new c(n.f4456e, 0);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final n f4433s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f4434t;

    public c(n nVar, int i9) {
        v4.d.m(nVar, "node");
        this.f4433s = nVar;
        this.f4434t = i9;
    }

    public final c a(Object obj, h0.a aVar) {
        p0 p0VarU = this.f4433s.u(obj != null ? obj.hashCode() : 0, 0, obj, aVar);
        if (p0VarU == null) {
            return this;
        }
        return new c((n) p0VarU.f1840t, this.f4434t + p0VarU.f1839s);
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f4433s.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.f4433s.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }
}
