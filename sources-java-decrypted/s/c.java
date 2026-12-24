package s;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i7.a f8029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s7.g f8030b;

    public c(v.k kVar, s7.h hVar) {
        this.f8029a = kVar;
        this.f8030b = hVar;
    }

    public final String toString() {
        s7.g gVar = this.f8030b;
        q.i.d(gVar.getContext().f(s7.x.f8675t));
        StringBuilder sb = new StringBuilder("Request@");
        int iHashCode = hashCode();
        v4.d.q(16);
        String string = Integer.toString(iHashCode, 16);
        v4.d.l(string, "toString(this, checkRadix(radix))");
        sb.append(string);
        sb.append("(currentBounds()=");
        sb.append(this.f8029a.invoke());
        sb.append(", continuation=");
        sb.append(gVar);
        sb.append(')');
        return sb.toString();
    }
}
