package f6;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class q implements k6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Set f4401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Set f4402b;

    public final synchronized void a() {
        try {
            Iterator it = this.f4401a.iterator();
            while (it.hasNext()) {
                this.f4402b.add(((k6.a) it.next()).get());
            }
            this.f4401a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // k6.a
    public final Object get() {
        if (this.f4402b == null) {
            synchronized (this) {
                try {
                    if (this.f4402b == null) {
                        this.f4402b = Collections.newSetFromMap(new ConcurrentHashMap());
                        a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Collections.unmodifiableSet(this.f4402b);
    }
}
