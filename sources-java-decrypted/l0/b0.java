package l0;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements Map.Entry, k7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Object f6152s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Object f6153t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ c0 f6154u;

    public b0(c0 c0Var) {
        this.f6154u = c0Var;
        Map.Entry entry = c0Var.f6168v;
        v4.d.j(entry);
        this.f6152s = entry.getKey();
        Map.Entry entry2 = c0Var.f6168v;
        v4.d.j(entry2);
        this.f6153t = entry2.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f6152s;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f6153t;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        c0 c0Var = this.f6154u;
        if (c0Var.f6165s.a().f6226d != c0Var.f6167u) {
            throw new ConcurrentModificationException();
        }
        Object obj2 = this.f6153t;
        c0Var.f6165s.put(this.f6152s, obj);
        this.f6153t = obj;
        return obj2;
    }
}
