package y5;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f extends AbstractCollection {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ g f10857s;

    public f(g gVar) {
        this.f10857s = gVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f10857s.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        g gVar = this.f10857s;
        Map mapB = gVar.b();
        return mapB != null ? mapB.values().iterator() : new b(gVar, 2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f10857s.size();
    }
}
