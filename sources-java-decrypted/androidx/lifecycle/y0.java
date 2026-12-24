package androidx.lifecycle;

import java.io.Closeable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f1616a = new LinkedHashMap();

    public final void a() {
        for (t0 t0Var : this.f1616a.values()) {
            t0Var.f1598c = true;
            HashMap map = t0Var.f1596a;
            if (map != null) {
                synchronized (map) {
                    try {
                        Iterator it = t0Var.f1596a.values().iterator();
                        while (it.hasNext()) {
                            t0.a(it.next());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            LinkedHashSet linkedHashSet = t0Var.f1597b;
            if (linkedHashSet != null) {
                synchronized (linkedHashSet) {
                    try {
                        Iterator it2 = t0Var.f1597b.iterator();
                        while (it2.hasNext()) {
                            t0.a((Closeable) it2.next());
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            t0Var.b();
        }
        this.f1616a.clear();
    }
}
