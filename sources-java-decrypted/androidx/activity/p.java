package androidx.activity;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f560b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f559a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f561c = new ArrayList();

    public p(l lVar, c cVar) {
    }

    public final void a() {
        synchronized (this.f559a) {
            try {
                this.f560b = true;
                Iterator it = this.f561c.iterator();
                while (it.hasNext()) {
                    ((i7.a) it.next()).invoke();
                }
                this.f561c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
