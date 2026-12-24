package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class g1 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f2893s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f2894t;

    public /* synthetic */ g1(int i9, Object obj) {
        this.f2893s = i9;
        this.f2894t = obj;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        int i9 = this.f2893s;
        Object obj = this.f2894t;
        switch (i9) {
            case 0:
                ((h1) obj).b(new p1(this, bundle, activity));
                return;
            default:
                try {
                    try {
                        ((w4.e6) obj).e().f10090n.d("onActivityCreated");
                        Intent intent = activity.getIntent();
                        if (intent != null) {
                            Uri data = intent.getData();
                            if (data == null || !data.isHierarchical()) {
                                Bundle extras = intent.getExtras();
                                if (extras != null) {
                                    String string = extras.getString("com.android.vending.referral_url");
                                    if (TextUtils.isEmpty(string)) {
                                        data = null;
                                    } else {
                                        data = Uri.parse(string);
                                    }
                                } else {
                                    data = null;
                                }
                            }
                            Uri uri = data;
                            if (uri != null && uri.isHierarchical()) {
                                ((w4.e6) obj).n();
                                ((w4.e6) obj).f().x(new androidx.fragment.app.f(this, bundle == null, uri, w4.g8.V(intent) ? "gs" : "auto", uri.getQueryParameter("referrer")));
                            }
                        }
                        break;
                    } catch (RuntimeException e9) {
                        ((w4.e6) obj).e().f10082f.c(e9, "Throwable caught in onActivityCreated");
                        break;
                    }
                    return;
                } finally {
                    ((w4.e6) obj).s().A(activity, bundle);
                }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        switch (this.f2893s) {
            case 0:
                ((h1) this.f2894t).b(new r1(this, activity, 4));
                return;
            default:
                w4.w6 w6VarS = ((w4.e6) this.f2894t).s();
                synchronized (w6VarS.f10274l) {
                    try {
                        if (activity == w6VarS.f10269g) {
                            w6VarS.f10269g = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                if (w6VarS.k().D()) {
                    w6VarS.f10268f.remove(activity);
                    return;
                }
                return;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        int i9;
        int i10 = 1;
        switch (this.f2893s) {
            case 0:
                ((h1) this.f2894t).b(new r1(this, activity, 1));
                return;
            default:
                w4.w6 w6VarS = ((w4.e6) this.f2894t).s();
                synchronized (w6VarS.f10274l) {
                    i9 = 0;
                    w6VarS.f10273k = false;
                    w6VarS.f10270h = true;
                    break;
                }
                ((p4.b) w6VarS.g()).getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (w6VarS.k().D()) {
                    w4.v6 v6VarE = w6VarS.E(activity);
                    w6VarS.f10266d = w6VarS.f10265c;
                    w6VarS.f10265c = null;
                    w6VarS.f().x(new w4.i6(w6VarS, v6VarE, jElapsedRealtime));
                } else {
                    w6VarS.f10265c = null;
                    w6VarS.f().x(new w4.r2(w6VarS, jElapsedRealtime, i10));
                }
                w4.j7 j7VarU = ((w4.e6) this.f2894t).u();
                ((p4.b) j7VarU.g()).getClass();
                j7VarU.f().x(new w4.l7(j7VarU, SystemClock.elapsedRealtime(), i9));
                return;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        int i9;
        switch (this.f2893s) {
            case 0:
                ((h1) this.f2894t).b(new r1(this, activity, 2));
                return;
            default:
                w4.j7 j7VarU = ((w4.e6) this.f2894t).u();
                ((p4.b) j7VarU.g()).getClass();
                int i10 = 1;
                j7VarU.f().x(new w4.l7(j7VarU, SystemClock.elapsedRealtime(), i10));
                w4.w6 w6VarS = ((w4.e6) this.f2894t).s();
                synchronized (w6VarS.f10274l) {
                    w6VarS.f10273k = true;
                    i9 = 0;
                    if (activity != w6VarS.f10269g) {
                        synchronized (w6VarS.f10274l) {
                            w6VarS.f10269g = activity;
                            w6VarS.f10270h = false;
                            break;
                        }
                        if (w6VarS.k().D()) {
                            w6VarS.f10271i = null;
                            w6VarS.f().x(new w4.x6(w6VarS, i10));
                        }
                    }
                }
                if (!w6VarS.k().D()) {
                    w6VarS.f10265c = w6VarS.f10271i;
                    w6VarS.f().x(new w4.x6(w6VarS, i9));
                    return;
                }
                w6VarS.B(activity, w6VarS.E(activity), false);
                w4.b bVarN = ((w4.o5) w6VarS.f7062a).n();
                ((p4.b) bVarN.g()).getClass();
                bVarN.f().x(new w4.r2(bVarN, SystemClock.elapsedRealtime(), i9));
                return;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        w4.v6 v6Var;
        int i9 = this.f2893s;
        Object obj = this.f2894t;
        switch (i9) {
            case 0:
                t0 t0Var = new t0();
                ((h1) obj).b(new p1(this, activity, t0Var));
                Bundle bundleU = t0Var.u(50L);
                if (bundleU != null) {
                    bundle.putAll(bundleU);
                }
                break;
            default:
                w4.w6 w6VarS = ((w4.e6) obj).s();
                if (w6VarS.k().D() && bundle != null && (v6Var = (w4.v6) w6VarS.f10268f.get(activity)) != null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("id", v6Var.f10247c);
                    bundle2.putString("name", v6Var.f10245a);
                    bundle2.putString("referrer_name", v6Var.f10246b);
                    bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        switch (this.f2893s) {
            case 0:
                ((h1) this.f2894t).b(new r1(this, activity, 0));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        switch (this.f2893s) {
            case 0:
                ((h1) this.f2894t).b(new r1(this, activity, 3));
                break;
        }
    }
}
