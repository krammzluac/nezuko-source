package a8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f405c = new f(z6.o.V0(new ArrayList()), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s4.h f407b;

    public f(Set set, s4.h hVar) {
        v4.d.m(set, "pins");
        this.f406a = set;
        this.f407b = hVar;
    }

    public final void a(String str, i7.a aVar) {
        v4.d.m(str, "hostname");
        Iterator it = this.f406a.iterator();
        if (it.hasNext()) {
            a2.a.v(it.next());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (v4.d.c(fVar.f406a, this.f406a) && v4.d.c(fVar.f407b, this.f407b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f406a.hashCode() + 1517) * 41;
        s4.h hVar = this.f407b;
        return iHashCode + (hVar != null ? hVar.hashCode() : 0);
    }
}
