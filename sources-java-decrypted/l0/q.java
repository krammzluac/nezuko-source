package l0;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class q implements Set, k7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final v f6220s;

    public q(v vVar) {
        v4.d.m(vVar, "map");
        this.f6220s = vVar;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f6220s.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f6220s.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f6220s.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return j7.h.v(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        v4.d.m(objArr, "array");
        return j7.h.w(this, objArr);
    }
}
