package g0;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class m extends z6.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final c f4455s;

    public m(c cVar) {
        v4.d.m(cVar, "map");
        this.f4455s = cVar;
    }

    @Override // z6.a
    public final int b() {
        c cVar = this.f4455s;
        cVar.getClass();
        return cVar.f4434t;
    }

    @Override // z6.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f4455s.containsValue(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new l(this.f4455s.f4433s, 2);
    }
}
