package a6;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class e implements l4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReference f337a = new AtomicReference();

    public static void a(Context context) {
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference = f337a;
            if (atomicReference.get() == null) {
                e eVar = new e();
                while (!atomicReference.compareAndSet(null, eVar)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                l4.b bVar = l4.b.f6335w;
                synchronized (bVar) {
                    try {
                        if (!bVar.f6339v) {
                            application.registerActivityLifecycleCallbacks(bVar);
                            application.registerComponentCallbacks(bVar);
                            bVar.f6339v = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                bVar.a(eVar);
            }
        }
    }

    public final void b(boolean z) {
        synchronized (g.f340j) {
            try {
                for (g gVar : new ArrayList(g.f341k.values())) {
                    if (gVar.f346e.get()) {
                        Log.d("FirebaseApp", "Notifying background state change listeners.");
                        Iterator it = gVar.f350i.iterator();
                        while (it.hasNext()) {
                            g gVar2 = ((d) it.next()).f336a;
                            if (z) {
                                gVar2.getClass();
                            } else {
                                ((j6.c) gVar2.f349h.get()).b();
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
