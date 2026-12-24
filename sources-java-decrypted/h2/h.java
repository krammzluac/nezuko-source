package h2;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Object f4795s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Activity f4796t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f4797u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f4798v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f4799w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f4800x = false;

    public h(Activity activity) {
        this.f4796t = activity;
        this.f4797u = activity.hashCode();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.f4796t == activity) {
            this.f4796t = null;
            this.f4799w = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (!this.f4799w || this.f4800x || this.f4798v) {
            return;
        }
        Object obj = this.f4795s;
        try {
            Object obj2 = i.f4803c.get(activity);
            if (obj2 == obj && activity.hashCode() == this.f4797u) {
                i.f4807g.postAtFrontOfQueue(new j.j(i.f4802b.get(activity), obj2, 3));
                this.f4800x = true;
                this.f4795s = null;
            }
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (this.f4796t == activity) {
            this.f4798v = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
