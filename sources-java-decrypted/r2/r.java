package r2;

import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f7887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f7888b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f7889c = new HashMap();

    public r(androidx.activity.b bVar) {
        this.f7887a = bVar;
    }

    public final boolean a() {
        Iterator it = this.f7888b.iterator();
        while (it.hasNext()) {
            if (((androidx.fragment.app.c0) ((t) it.next())).f1317a.o()) {
                return true;
            }
        }
        return false;
    }

    public final void b(t tVar) {
        this.f7888b.remove(tVar);
        q qVar = (q) this.f7889c.remove(tVar);
        if (qVar != null) {
            qVar.f7885a.b(qVar.f7886b);
            qVar.f7886b = null;
        }
        this.f7887a.run();
    }
}
