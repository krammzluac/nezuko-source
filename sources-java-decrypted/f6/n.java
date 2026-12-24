package f6;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class n implements i6.b, i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f4396a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayDeque f4397b = new ArrayDeque();

    public final synchronized void a() {
        c6.c cVar = c6.c.f2733s;
        c6.b bVar = c6.b.f2732b;
        synchronized (this) {
            try {
                if (!this.f4396a.containsKey(a6.b.class)) {
                    this.f4396a.put(a6.b.class, new ConcurrentHashMap());
                }
                ((ConcurrentHashMap) this.f4396a.get(a6.b.class)).put(bVar, cVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
