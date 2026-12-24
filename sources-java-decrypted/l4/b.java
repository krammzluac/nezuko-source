package l4;

import a6.e;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final b f6335w = new b();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final AtomicBoolean f6336s = new AtomicBoolean();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AtomicBoolean f6337t = new AtomicBoolean();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ArrayList f6338u = new ArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f6339v = false;

    public final void a(e eVar) {
        synchronized (f6335w) {
            this.f6338u.add(eVar);
        }
    }

    public final void b(boolean z) {
        synchronized (f6335w) {
            try {
                Iterator it = this.f6338u.iterator();
                while (it.hasNext()) {
                    ((e) ((a) it.next())).b(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        AtomicBoolean atomicBoolean = this.f6337t;
        boolean zCompareAndSet = this.f6336s.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            b(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AtomicBoolean atomicBoolean = this.f6337t;
        boolean zCompareAndSet = this.f6336s.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            b(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i9) {
        if (i9 == 20 && this.f6336s.compareAndSet(false, true)) {
            this.f6337t.set(true);
            b(true);
        }
    }
}
