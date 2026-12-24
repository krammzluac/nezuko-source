package l0;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final v f6165s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Iterator f6166t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f6167u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map.Entry f6168v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Map.Entry f6169w;

    public d0(v vVar, Iterator it) {
        v4.d.m(vVar, "map");
        v4.d.m(it, "iterator");
        this.f6165s = vVar;
        this.f6166t = it;
        this.f6167u = vVar.a().f6226d;
        a();
    }

    public final void a() {
        this.f6168v = this.f6169w;
        Iterator it = this.f6166t;
        this.f6169w = it.hasNext() ? (Map.Entry) it.next() : null;
    }

    public final boolean hasNext() {
        return this.f6169w != null;
    }

    public final void remove() {
        v vVar = this.f6165s;
        if (vVar.a().f6226d != this.f6167u) {
            throw new ConcurrentModificationException();
        }
        Map.Entry entry = this.f6168v;
        if (entry == null) {
            throw new IllegalStateException();
        }
        vVar.remove(entry.getKey());
        this.f6168v = null;
        this.f6167u = vVar.a().f6226d;
    }
}
